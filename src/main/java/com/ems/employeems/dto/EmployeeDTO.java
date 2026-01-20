package com.ems.employeems.dto;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {

    private Long empId;
    private String empName;
    private String empAddress;
    private String mobileNumber;
    private String email;
    private String password;
}
