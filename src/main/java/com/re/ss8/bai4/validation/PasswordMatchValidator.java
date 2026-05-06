package com.re.ss8.bai4.validation;

import com.re.ss8.bai4.dto.UserRegistrationDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchValidator implements ConstraintValidator<PasswordMatch, UserRegistrationDto> {

    @Override
    public boolean isValid(UserRegistrationDto dto, ConstraintValidatorContext context) {
        String password = dto.getPassword();
        String confirmPassword = dto.getConfirmPassword();

        // Xử lý bẫy NullPointerException
        if (password == null || confirmPassword == null) {
            return false;
        }

        boolean isValid = password.equals(confirmPassword);

        if (!isValid) {
            // Gắn lỗi vào đúng trường "confirmPassword" thay vì lỗi chung toàn Class
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                    .addPropertyNode("confirmPassword")
                    .addConstraintViolation();
        }

        return isValid;
    }
}