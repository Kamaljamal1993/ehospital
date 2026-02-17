package az.orient.ehospital.controller;

import az.orient.ehospital.dto.request.ReqPatients;
import az.orient.ehospital.dto.response.RespPatients;
import az.orient.ehospital.dto.response.Response;
import az.orient.ehospital.service.Impl.PatientsService;
import az.orient.ehospital.service.Impl.PatientsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor

public class PatientsController {

    private final PatientsService patientsService;

    @GetMapping("/List")
    public Response<List<RespPatients>> getPatientsList(){
        return patientsService.getPatientsList();
    }

    @GetMapping("/byId/{id}")
    public Response<RespPatients> getPatientsById(@PathVariable("id") Long patientsId){
        return patientsService.getPatientsById(patientsId);
    }

    @PostMapping("/create")
    public Response <RespPatients> createPatients(@RequestBody ReqPatients reqPatients){
        return patientsService.createPatients(reqPatients);
    }

    @PutMapping("/update")
    public Response<RespPatients> updatePatients(@RequestBody ReqPatients reqPatients){
        return patientsService.updatePatients(reqPatients);
    }

    @DeleteMapping("/delete/{id}")
    public Response deletePatients(@PathVariable Long id){
        return patientsService.deletePatients(id);
    }


}
