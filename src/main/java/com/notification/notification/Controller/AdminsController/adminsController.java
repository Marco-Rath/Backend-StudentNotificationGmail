package com.notification.notification.Controller.AdminsController;

import com.notification.notification.DataTransferLayer.AdminsDto.adminsDto;
import com.notification.notification.DataTransferLayer.AdminsDto.adminsResponse;
import com.notification.notification.ServiceLayer.AdminsService.adminsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/admins")
@CrossOrigin("*")
public class adminsController {
    @Autowired
    private adminsService adminsservice;

    @GetMapping("/list")
    public ResponseEntity<List<adminsDto>> list() {
        List<adminsDto> adminsdto=adminsservice.getall();
        return new ResponseEntity<>(adminsdto, HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<adminsResponse> save(@RequestBody adminsDto adminsdto) {
        int resul=adminsservice.save(adminsdto);
        adminsResponse response =new adminsResponse();

        if(resul>0) {
            response.setSuccess(true);
            response.setMessage("¡Administrador Registrado Correctamente!");
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/update")
    public ResponseEntity<adminsResponse> update(@RequestBody adminsDto adminsdto) {
        int resul=adminsservice.update(adminsdto);
        adminsResponse response =new adminsResponse();

        if(resul>0) {

            response.setSuccess(true);
            response.setMessage("¡Administrador Actualizado Correctamente!");

        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<adminsResponse> delete(@PathVariable int id) {
        int resul=adminsservice.delete(id);
        adminsResponse response =new adminsResponse();
        if(resul>0) {
            response.setSuccess(true);
            response.setMessage("¡Administrador Eliminado Correctamente!");
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<adminsResponse> login(@RequestBody adminsDto adminsdto) {
        adminsResponse adminss = new adminsResponse();
        try {
            adminsDto loggedUser = adminsservice.login(adminsdto);

            if (loggedUser != null) {
                adminss.setSuccess(true);
                adminss.setMessage("Login Correctamente, Bienvenido: " + loggedUser.getFullname());
                return new ResponseEntity<>(adminss, HttpStatus.OK);
            } else {
                adminss.setSuccess(false);
                adminss.setMessage("Credenciales inválidas");
                return new ResponseEntity<>(adminss, HttpStatus.UNAUTHORIZED);
            }

        } catch (Exception e) {
            e.printStackTrace();
            adminss.setSuccess(false);
            adminss.setMessage("Error interno del servidor: " + e.getMessage());
            return new ResponseEntity<>(adminss, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }




}
