package az.orient.ehospital.service.Impl;

import az.orient.ehospital.dto.request.ReqPatients;
import az.orient.ehospital.dto.response.RespPatients;
import az.orient.ehospital.dto.response.Response;

import java.util.List;

public interface PatientsService {
    Response<List<RespPatients>> getPatientsList();

    Response<RespPatients> getPatientsById(Long patientsId);

    Response<RespPatients> createPatients(ReqPatients reqPatients);

    Response updatePatients(ReqPatients reqPatients);

    Response deletePatients(Long id);

}
