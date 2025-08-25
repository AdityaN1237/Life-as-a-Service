package Java_Ninjas.LaaS_Project.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}