package com.notification.notification.Controller.DocumentsController;

import com.notification.notification.DataTransferLayer.DocumentsDto.documentsDto;
import com.notification.notification.DataTransferLayer.DocumentsDto.documentsResponse;
import com.notification.notification.ServiceLayer.DocumentsService.documentsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/documents")
@CrossOrigin("*")
public class documentsController {
    @Autowired
    private documentsService documentsservice;

    @GetMapping("/list")
    public ResponseEntity<List<documentsDto>> list() {
        List<documentsDto> documentsdto=documentsservice.getall();
        return new ResponseEntity<>(documentsdto, HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<documentsResponse> save(@RequestBody @Valid documentsDto documentsdto) {
        int resul=documentsservice.save(documentsdto);
        documentsResponse response =new documentsResponse();

        if(resul>0) {
            response.setSuccess(true);
            response.setMessage("¡Documento Registrado Correctamente!");
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    @PostMapping("/update")
    public ResponseEntity<documentsResponse> update(@RequestBody @Valid documentsDto documentsdto) {
        int resul=documentsservice.update(documentsdto);
        documentsResponse response =new documentsResponse();

        if(resul>0) {

            response.setSuccess(true);
            response.setMessage("¡Documento Actualizado Correctamente!");

        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<documentsResponse> delete(@PathVariable int id) {
        int resul=documentsservice.delete(id);
        documentsResponse response =new documentsResponse();
        if(resul>0) {
            response.setSuccess(true);
            response.setMessage("¡Documento Eliminado Correctamente!");
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
