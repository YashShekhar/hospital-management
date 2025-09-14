package dev.yashshekhar.hospitalmanagement.security;

import dev.yashshekhar.hospitalmanagement.entity.type.PermissionType;
import dev.yashshekhar.hospitalmanagement.entity.type.RoleType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static dev.yashshekhar.hospitalmanagement.entity.type.PermissionType.APPOINTMENT_DELETE;
import static dev.yashshekhar.hospitalmanagement.entity.type.PermissionType.APPOINTMENT_READ;
import static dev.yashshekhar.hospitalmanagement.entity.type.PermissionType.APPOINTMENT_WRITE;
import static dev.yashshekhar.hospitalmanagement.entity.type.PermissionType.PATIENT_READ;
import static dev.yashshekhar.hospitalmanagement.entity.type.PermissionType.PATIENT_WRITE;
import static dev.yashshekhar.hospitalmanagement.entity.type.PermissionType.REPORT_VIEW;
import static dev.yashshekhar.hospitalmanagement.entity.type.PermissionType.USER_MANAGE;
import static dev.yashshekhar.hospitalmanagement.entity.type.RoleType.ADMIN;
import static dev.yashshekhar.hospitalmanagement.entity.type.RoleType.DOCTOR;
import static dev.yashshekhar.hospitalmanagement.entity.type.RoleType.PATIENT;

public class RolePermissionMapping {

    private static final Map<RoleType, Set<PermissionType>> map = Map.of(
            PATIENT, Set.of(PATIENT_READ, APPOINTMENT_READ, APPOINTMENT_WRITE),
            DOCTOR, Set.of(APPOINTMENT_DELETE, APPOINTMENT_WRITE, APPOINTMENT_READ, PATIENT_READ),
            ADMIN, Set.of(PATIENT_READ, PATIENT_WRITE, APPOINTMENT_READ, APPOINTMENT_WRITE, APPOINTMENT_DELETE, USER_MANAGE, REPORT_VIEW)
    );


    public static Set<SimpleGrantedAuthority> getAuthoritiesForRole(RoleType role) {
        return map.get(role).stream()
                .map(permission -> new SimpleGrantedAuthority(permission.getPermission()))
                .collect(Collectors.toSet());
    }
}
