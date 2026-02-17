package az.orient.ehospital.repository;

import az.orient.ehospital.entity.Patients;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface PatientsRepository extends CrudRepository <Patients, Long>{
    List<Patients> findAllByActive(Integer active);
    Patients findPatientsByIdAndActive(Long id, Integer active);
}
