package az.orient.ehospital.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RespDoctors {

    private Long Id;
    private String Name;
    private String Surname;
    private String Specialty;
    private String University;
    private String Phone;
    private String Salary;
    private String Gender;
    private String Age;
    private String Address;
    private String Email;
}
