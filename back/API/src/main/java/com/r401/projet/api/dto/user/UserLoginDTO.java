package com.r401.projet.api.dto.user;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserLoginDTO {
    String usernameOrEmail;
    String password;
}
