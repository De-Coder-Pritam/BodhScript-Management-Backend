package com.pritam.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthRequestDTO {
	@Email
    @NotBlank
    private String email;// or email, whichever you choose to authenticate by
    @NotBlank
    private String password;
}
