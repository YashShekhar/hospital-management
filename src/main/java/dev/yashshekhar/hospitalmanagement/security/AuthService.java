package dev.yashshekhar.hospitalmanagement.security;

import dev.yashshekhar.hospitalmanagement.dto.LoginRequestDto;
import dev.yashshekhar.hospitalmanagement.dto.LoginResponseDto;
import dev.yashshekhar.hospitalmanagement.dto.SignupRequestDto;
import dev.yashshekhar.hospitalmanagement.dto.SignupResponseDto;
import dev.yashshekhar.hospitalmanagement.entity.Patient;
import dev.yashshekhar.hospitalmanagement.entity.User;
import dev.yashshekhar.hospitalmanagement.entity.type.AuthProviderType;
import dev.yashshekhar.hospitalmanagement.entity.type.RoleType;
import dev.yashshekhar.hospitalmanagement.repository.PatientRepository;
import dev.yashshekhar.hospitalmanagement.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final PatientRepository patientRepository;


    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );

        User user = (User) authentication.getPrincipal();

        String token = authUtil.generateAccessToken(user);

        return LoginResponseDto.builder()
                .token(token)
                .userId(user.getId())
                .build();
    }

    public User signupInternal(SignupRequestDto signupRequestDto, AuthProviderType authProviderType, String providerId) {
        userRepository.findByUsername(signupRequestDto.getUsername()).ifPresent(user -> {
            throw new IllegalArgumentException("User already exists");
        });

        User user = User.builder()
                .username(signupRequestDto.getUsername())
                .providerId(providerId)
                .providerType(authProviderType)
                .roles(signupRequestDto.getRoles()) // Don't do this on prodction
                //.roles(Set.of(RoleType.PATIENT)) // Do this on production
                .build();

        if(authProviderType == AuthProviderType.EMAIL) {
            user.setPassword(passwordEncoder.encode(signupRequestDto.getPassword()));
        }

        Patient patient = Patient.builder()
                .name(signupRequestDto.getName())
                .email(signupRequestDto.getUsername())
                .user(user)
                .build();
        user = userRepository.save(user);

        patientRepository.save(patient);

        return user;

    }

    public SignupResponseDto signup(SignupRequestDto signupRequestDto) {
        User user = signupInternal(signupRequestDto, AuthProviderType.EMAIL, null);
        return SignupResponseDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .build();
    }

    @Transactional
    public ResponseEntity<LoginResponseDto> handleOauth2LoginRequest(OAuth2User oAuth2User, String registrationId) {
        //fetch provider type and provider id
        AuthProviderType providerType = authUtil.getProviderTypeFromRegistrationId(registrationId);
        String providerId = authUtil.determineProviderIdFromOAuth2User(oAuth2User, registrationId);

        //save the provider type and provider id with user

        User user = userRepository.findByProviderIdAndProviderType(providerId, providerType).orElse(null);
        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");
        User emailUser = userRepository.findByUsername(email).orElse(null);

        if (user == null && emailUser == null) {
            // signup
            String username = authUtil.determineUsernameFromOAuth2User(oAuth2User, registrationId, providerId);
            user = signupInternal(SignupRequestDto.builder()
                    .username(username)
                    .password(null)
                    .name(name)
                    .build(), providerType, providerId);

        } else if (user != null) {
            if (email != null && !email.isBlank() && !email.equals(user.getUsername())) {
                user.setUsername(email);
                userRepository.save(user);
            }
        } else {
            throw new BadCredentialsException("This email is already registered with provider: " + emailUser.getProviderType());
        }

        LoginResponseDto loginResponseDto = LoginResponseDto.builder()
                .userId(user.getId())
                .token(authUtil.generateAccessToken(user))
                .build();

        return ResponseEntity.ok(loginResponseDto);
    }
}
