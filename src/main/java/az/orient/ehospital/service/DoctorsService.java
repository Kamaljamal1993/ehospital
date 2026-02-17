package az.orient.ehospital.service;

import az.orient.ehospital.dto.request.ReqDoctors;
import az.orient.ehospital.dto.response.RespDoctors;
import az.orient.ehospital.dto.response.Response;
import az.orient.ehospital.entity.Doctors;

import java.util.List;

public interface DoctorsService {
    Response<List<RespDoctors>> getDoctorsList();

    Response<RespDoctors> getDoctorsById(Long doctorsId);

    Response<RespDoctors> createDoctors(ReqDoctors reqDoctors);

    Response<RespDoctors> updateDoctors(ReqDoctors reqDoctors);

    Response deleteDoctors(Long id);


}
