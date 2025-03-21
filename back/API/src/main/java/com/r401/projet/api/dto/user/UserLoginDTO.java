package com.r401.projet.api.dto.user;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserLoginDTO {
    // TODO se mettre d'accord sur le nom de la variable
    String usernameOrEmail;
    String password;
}
