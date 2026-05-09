package com.notification.notification.Controller.SubmissionsController;

import com.notification.notification.DataTransferLayer.SubmissionsDto.submissionsDto;
import com.notification.notification.DataTransferLayer.SubmissionsDto.submissionsResponse;
import com.notification.notification.ServiceLayer.SubmissionsService.submissionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/submissions")
@CrossOrigin("*")
public class submissionsController {
    @Autowired
    private submissionsService submissionsservice;

    @GetMapping("/list")
    public ResponseEntity<List<submissionsDto>> list() {
        List<submissionsDto> submissionsdto=submissionsservice.getall();
        return new ResponseEntity<>(submissionsdto, HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<submissionsResponse> save(@RequestBody submissionsDto submissionsdto) {
        int resul=submissionsservice.save(submissionsdto);
        submissionsResponse response =new submissionsResponse();

        if(resul>0) {
            response.setSuccess(true);
            response.setMessage("¡Envio  Correctamente!");
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/update")
    public ResponseEntity<submissionsResponse> update(@RequestBody submissionsDto submissionsdto) {
        int resul=submissionsservice.update(submissionsdto);
        submissionsResponse response =new submissionsResponse();

        if(resul>0) {

            response.setSuccess(true);
            response.setMessage("¡Actualizado Correctamente!");

        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<submissionsResponse> delete(@PathVariable int id) {
        int resul=submissionsservice.delete(id);
        submissionsResponse response =new submissionsResponse();
        if(resul>0) {
            response.setSuccess(true);
            response.setMessage("¡Envio Eliminado Correctamente!");
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
