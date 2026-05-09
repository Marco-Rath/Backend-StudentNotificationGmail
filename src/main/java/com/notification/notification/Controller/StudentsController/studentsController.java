package com.notification.notification.Controller.StudentsController;

import com.notification.notification.DataTransferLayer.StudentsDto.studentsDto;
import com.notification.notification.DataTransferLayer.StudentsDto.studentsResponse;
import com.notification.notification.ServiceLayer.StudentsService.studentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/students")
@CrossOrigin("*")
public class studentsController {
    @Autowired
    private studentService studentservice;

    @GetMapping("/list")
    public ResponseEntity<List<studentsDto>> list() {
        List<studentsDto> studentdto=studentservice.getall();
        return new ResponseEntity<>(studentdto, HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<studentsResponse> save(@RequestBody @Valid studentsDto studentdto) {
        int resul=studentservice.save(studentdto);
        studentsResponse response =new studentsResponse();

        if(resul>0) {
            response.setSuccess(true);
            response.setMessage("¡Estudiante Registrado Correctamente!");
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/update")
    public ResponseEntity<studentsResponse> update(@RequestBody @Valid studentsDto studentdto) {
        int resul=studentservice.update(studentdto);
        studentsResponse response =new studentsResponse();

        if(resul>0) {

            response.setSuccess(true);
            response.setMessage("¡Estudiante Actualizado Correctamente!");

        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<studentsResponse> delete(@PathVariable int id) {
        int resul=studentservice.delete(id);
        studentsResponse response =new studentsResponse();
        if(resul>0) {
            response.setSuccess(true);
            response.setMessage("¡Estudiante Eliminado Correctamente!");
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    @GetMapping("findbyid/{id}")
    public ResponseEntity<studentsDto> getById(@PathVariable int id) {
        studentsDto student = studentservice.getstudentbyid(id);
        if (student != null) {
            return new ResponseEntity<>(student, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }





}
