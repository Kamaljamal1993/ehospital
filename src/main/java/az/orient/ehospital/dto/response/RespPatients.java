package az.orient.ehospital.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder

public class RespPatients {
    private Long Id;
    private String Name;
    private String Surname;
    private String Phone;
    private String Gender;
    private String Age;
    private String Address;
    private String Username;
    private String Password;
}
