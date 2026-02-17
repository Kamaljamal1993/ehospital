package az.orient.ehospital.dto.request;

import lombok.Data;

@Data
public class ReqDoctors {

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
