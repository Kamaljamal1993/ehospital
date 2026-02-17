package az.orient.ehospital.service.Impl;

import az.orient.ehospital.dto.request.ReqDoctors;
import az.orient.ehospital.dto.response.RespDoctors;
import az.orient.ehospital.dto.response.RespStatus;
import az.orient.ehospital.dto.response.Response;
import az.orient.ehospital.entity.Doctors;
import az.orient.ehospital.enums.EnumStatus;
import az.orient.ehospital.exception.ExceptionConstants;
import az.orient.ehospital.exception.HospitalException;
import az.orient.ehospital.repository.DoctorsRepository;
import az.orient.ehospital.service.DoctorsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.List;
@Service
@RequiredArgsConstructor
public class DoctorsServiceImpl implements DoctorsService {

    private final DoctorsRepository doctorsRepository;

    @Override
    public Response<List<RespDoctors>> getDoctorsList() {
        Response response = new Response<>();
        try {
            List<Doctors> doctorsList = doctorsRepository.findAllByActive(EnumStatus.ACTIVE.getValue());
            List<RespDoctors> respDoctors = doctorsList.stream().map(this::convert).toList();
            if (respDoctors.isEmpty()) {
                throw new HospitalException(ExceptionConstants.DOCTOR_NOT_FOUND, "Doctor Not Found");
            }
            response.setT(respDoctors);
            response.setStatus(RespStatus.success());
        } catch (HospitalException e) {
            e.printStackTrace();
            response.setStatus(new RespStatus(e.getCode(), e.getMessage()));
        } catch (Exception ex){
            ex.printStackTrace();
            response.setStatus(new RespStatus(ExceptionConstants.INTERNAL_EXCEPTION, "Internal Exception"));
        }


        return response;
    }

    @Override
    public Response<RespDoctors> getDoctorsById(Long doctorsId) {
        Response <RespDoctors> response = new Response<>();
        try {
            Doctors doctors = doctorsRepository.findDoctorsByIdAndActive(doctorsId, EnumStatus.ACTIVE.getValue());
            if (doctors == null) {
                throw new HospitalException(ExceptionConstants.DOCTOR_NOT_FOUND, "Doctor Not Found");
            }
            if (doctorsId == null){
                throw new HospitalException(ExceptionConstants.INVALID_REQUEST_DATA, "Invalid Request Data");
            }
            RespDoctors respDoctors = convert(doctors);
            response.setT(convert(doctors));
            response.setStatus(RespStatus.success());
        } catch (HospitalException e) {
            e.printStackTrace();
            response.setStatus(new RespStatus(e.getCode(), e.getMessage()));
        }catch (Exception ex){
            ex.printStackTrace();
            response.setStatus(new RespStatus(ExceptionConstants.INTERNAL_EXCEPTION, "Internal Exception"));
        }
        return response;
    }

    @Override
    public Response<RespDoctors> createDoctors(ReqDoctors reqDoctors) {
        Response<RespDoctors> response = new Response<>();
        try {
            String name = reqDoctors.getName();
            String surname = reqDoctors.getSurname();
            if (name==null || surname==null){
                throw new HospitalException(ExceptionConstants.INVALID_REQUEST_DATA, "Invalid Request Data");
            }
            Doctors doctors = Doctors.builder()
                    .Name(name)
                    .Surname(surname)
                    .Age(reqDoctors.getAge())
                    .Email(reqDoctors.getEmail())
                    .Phone(reqDoctors.getPhone())
                    .Address(reqDoctors.getAddress())
                    .Gender(reqDoctors.getGender())
                    .Salary(reqDoctors.getSalary())
                    .Specialty(reqDoctors.getSpecialty())
                    .University(reqDoctors.getUniversity())
                    .build();
            doctorsRepository.save(doctors);
            response.setT(convert(doctors));
            response.setStatus(RespStatus.success());
        }catch (HospitalException e){
            e.printStackTrace();
            response.setStatus(new RespStatus(e.getCode(), e.getMessage()));
        }catch (Exception ex){
            ex.printStackTrace();
            response.setStatus(new RespStatus(ExceptionConstants.INTERNAL_EXCEPTION, "Internal Exception"));
        }
        return response;
    }

    @Override
    public Response<RespDoctors> updateDoctors(ReqDoctors reqDoctors) {
        Response <RespDoctors> response = new Response<>();
        try {
            if (reqDoctors==null){
                throw new HospitalException(ExceptionConstants.INVALID_REQUEST_DATA, "Invalid Request Data");
            }
            Long id = reqDoctors.getId();
            if (id==null){
                throw new HospitalException(ExceptionConstants.INVALID_REQUEST_DATA, "Invalid Request Data");
            }
            Doctors doctors = doctorsRepository.findDoctorsByIdAndActive(id, EnumStatus.ACTIVE.getValue());
            if (doctors==null){
                throw new HospitalException(ExceptionConstants.DOCTOR_NOT_FOUND, "Doctor Not Found");
            }
             doctors = Doctors.builder()
                     .Id(reqDoctors.getId())
                    .Name(reqDoctors.getName())
                    .Surname(reqDoctors.getSurname())
                    .Age(reqDoctors.getAge())
                    .Email(reqDoctors.getEmail())
                    .Phone(reqDoctors.getPhone())
                    .Address(reqDoctors.getAddress())
                    .Gender(reqDoctors.getGender())
                    .Salary(reqDoctors.getSalary())
                    .Specialty(reqDoctors.getSpecialty())
                    .University(reqDoctors.getUniversity())
                    .build();
            doctorsRepository.save(doctors);
            response.setT(convert(doctors));
            response.setStatus(RespStatus.success());
        }catch (HospitalException e){
            e.printStackTrace();
            response.setStatus(new RespStatus(e.getCode(), e.getMessage()));
        }catch (Exception ex){
            ex.printStackTrace();
            response.setStatus(new RespStatus(ExceptionConstants.INTERNAL_EXCEPTION, "Internal Exception"));
        }
        return response;
    }

    @Override
    public Response deleteDoctors(Long id) {
        Response <RespDoctors> response = new Response<>();
        try {
            Doctors doctors = doctorsRepository.findDoctorsByIdAndActive(id,EnumStatus.ACTIVE.getValue());
            if (doctors==null){
                throw new HospitalException(ExceptionConstants.DOCTOR_NOT_FOUND, "Doctor Not Found");
            }
            doctors.setActive(EnumStatus.DEACTIVE.getValue());
            response.setStatus(RespStatus.success());
            doctorsRepository.save(doctors);
        }catch (HospitalException e){
            e.printStackTrace();
            response.setStatus(new RespStatus(e.getCode(), e.getMessage()));
        }catch(Exception ex){
            ex.printStackTrace();
            response.setStatus(new RespStatus(ExceptionConstants.INTERNAL_EXCEPTION, "Internal Exception"));
        }
        return response;
    }

    public RespDoctors convert(Doctors doctors) {
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return RespDoctors.builder()
                .Id(doctors.getId())
                .Name(doctors.getName())
                .Surname(doctors.getSurname())
                .Age(doctors.getAge())
                .Email(doctors.getEmail())
                .Phone(doctors.getPhone())
                .Address(doctors.getAddress())
                .Gender(doctors.getGender())
                .Salary(doctors.getSalary())
                .Specialty(doctors.getSpecialty())
                .University(doctors.getUniversity())
                .build();
    }



}
