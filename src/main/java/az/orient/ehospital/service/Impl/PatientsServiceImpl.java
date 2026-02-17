package az.orient.ehospital.service.Impl;

import az.orient.ehospital.dto.request.ReqPatients;
import az.orient.ehospital.dto.response.RespPatients;
import az.orient.ehospital.dto.response.Response;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class PatientsServiceImpl implements PatientsService{

    @Override
    public Response<List<RespPatients>> getPatientsList() {
        return null;
    }

    @Override
    public Response<RespPatients> getPatientsById(Long patientsId) {
        return null;
    }

    @Override
    public Response<RespPatients> createPatients(ReqPatients reqPatients) {
        return null;
    }

    @Override
    public Response updatePatients(ReqPatients reqPatients) {
        return null;
    }

    @Override
    public Response deletePatients(Long id) {
        return null;
    }
}
