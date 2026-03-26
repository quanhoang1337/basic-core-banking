package com.corebanking.sukuna.modules.user.dto.res;

import java.time.Instant;

import com.corebanking.sukuna.modules.user.enums.GenderEnum;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResUpdateUserDTO {
    private long id;
    private String name;
    private GenderEnum gender;
    private String address;
    private int age;
    private Instant updatedAt;
}
