package com.rejs.foodlog.domain.member.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.ToString;

@Data
public class SignupRequest {
    @NotBlank(message = "이메일은 비어있어서는 안됩니다.")
    @Email(message = "올바른 이메일 형식이 아닙니다")
    private String email;

    @NotBlank(message = "비밀번호는 비어있어서는 안됩니다.")
    @Size(min = 4, message = "비밀번호는 최소 4자 이상입니다.")
    private String password;
}
