package az.orient.ehospital.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Entity
@Data
@Table
@NoArgsConstructor
@AllArgsConstructor
@DynamicInsert
@DynamicUpdate
@Builder

public class Patients {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    @Column(length = 50,nullable = false)
    private String Name;
    @Column(length = 50,nullable = false)
    private String Surname;
    private String Phone;
    private String Gender;
    private String Age;
    private String Address;
    private String Username;
    private String Password;
    @Column(columnDefinition = "INT DEFAULT 1",insertable = false)
    private Integer active;


}
