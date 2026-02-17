package az.orient.ehospital.controller;

import az.orient.ehospital.dto.request.ReqDoctors;
import az.orient.ehospital.dto.response.RespDoctors;
import az.orient.ehospital.dto.response.Response;
import az.orient.ehospital.entity.Doctors;

import az.orient.ehospital.service.DoctorsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorsController {

    private final DoctorsService doctorsService;

    @GetMapping("/list")
    public Response<List<RespDoctors>> getDoctorsByList() {
        return doctorsService.getDoctorsList();
    }


   @GetMapping("/byId/{id}")
    public Response<RespDoctors> getDoctorsById(@PathVariable("id") Long doctorsId) {
        return doctorsService.getDoctorsById(doctorsId);
    }

    @PostMapping("/create")
    public Response <RespDoctors> createDoctors(@RequestBody ReqDoctors reqDoctors ){
        return doctorsService.createDoctors(reqDoctors);
    }

    @PutMapping("/update")
    public Response<RespDoctors> updateDoctors(@RequestBody ReqDoctors reqDoctors){
        return doctorsService.updateDoctors(reqDoctors);
    }

    @DeleteMapping("/delete/{id}")
    public Response deleteDoctors(@PathVariable Long id){
        return doctorsService.deleteDoctors(id);
    }








}
