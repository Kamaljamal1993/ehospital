package az.orient.ehospital.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.util.Date;

@Entity(name = "DOCTOR")
@Data
@Table
@Builder
@NoArgsConstructor
@AllArgsConstructor
@DynamicInsert
@DynamicUpdate
public class Doctors {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "DOCT_SEQ")
    @SequenceGenerator(name = "DOCT_SEQ", sequenceName = "DOCTOR_SEQ", allocationSize = 1)
    private Long Id;
    @Column(length = 50,nullable = false)
    private String Name;
    @Column(length = 50,nullable = false)
    private String Surname;
    private String Specialty;
    private String University;
    private String Phone;
    private String Salary;
    private String Gender;
    private String Age;
    private String Address;
    private String Email;

    @Column(columnDefinition = "INT DEFAULT 1", insertable = false)
    private Integer active;

}
