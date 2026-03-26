package com.corebanking.sukuna.modules.user.dto.res;

import java.time.Instant;

import com.corebanking.sukuna.modules.user.enums.GenderEnum;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResCreateUserDTO {
    private long id;
    private String name;
    private String email;
    private int age;
    private GenderEnum gender;
    private String address;
    private Instant createdAt;
}
