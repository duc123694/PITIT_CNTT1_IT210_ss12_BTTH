package org.example.ss12_btth.model;
import jakarta.validation.constraints.*;
import lombok.*;
import org.example.ss12_btth.model.validator.PatientIdFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Patient {
    @PatientIdFormat
    private String id;

    @NotBlank(message = "Họ tên không được để trống")
    @Size(min = 5, max = 50, message = "Họ tên từ 5-50 ký tự")
    private String fullName;

    @NotNull(message = "Ngày sinh không được để trống")
    @Past(message = "Ngày sinh phải là một ngày trong quá khứ")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dob;

    @Pattern(regexp = "^0\\d{9}$", message = "Số điện thoại phải có 10 số và bắt đầu bằng số 0")
    private String phone;

    @NotBlank(message = "Địa chỉ không được để trống")
    private String address;

    @NotBlank(message = "Triệu chứng không được để trống")
    private String symptoms;

    @NotNull(message = "Ngày nhập viện không được để trống")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate admissionDate;
}
