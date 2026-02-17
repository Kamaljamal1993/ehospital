package az.orient.ehospital.dto.request;

import lombok.Data;

@Data
public class ReqPatients {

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
