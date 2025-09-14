package dev.yashshekhar.hospitalmanagement.dto;

import dev.yashshekhar.hospitalmanagement.entity.type.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BloodGroupCountResponseDto {

    private BloodGroupType bloodGroupType;

    private Long count;
}
