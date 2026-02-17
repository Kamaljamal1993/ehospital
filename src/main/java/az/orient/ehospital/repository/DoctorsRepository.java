package az.orient.ehospital.repository;

import az.orient.ehospital.entity.Doctors;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DoctorsRepository extends CrudRepository<Doctors, Integer> {
    List<Doctors> findAllByActive(Integer active);
    Doctors findDoctorsByIdAndActive(Long id, Integer active);


}
