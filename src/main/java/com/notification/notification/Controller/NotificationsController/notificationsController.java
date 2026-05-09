package com.notification.notification.Controller.NotificationsController;


import com.notification.notification.DataTransferLayer.NotificationsDto.notificationResponse;
import com.notification.notification.DataTransferLayer.NotificationsDto.notificationsDto;
import com.notification.notification.ServiceLayer.NotificationsService.notificationsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/notifications")
@CrossOrigin("*")
public class notificationsController {
    @Autowired
    private notificationsService notificationsservice;

    @GetMapping("/list")
    public ResponseEntity<List<notificationsDto>> list() {
        List<notificationsDto> notificationdto=notificationsservice.getall();
        return new ResponseEntity<>(notificationdto, HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<notificationResponse> save(@RequestBody notificationsDto notificationdto) {
        int resul=notificationsservice.save(notificationdto);
        notificationResponse response =new notificationResponse();

        if(resul>0) {
            response.setSuccess(true);
            response.setMessage("¡Notification Registrado Correctamente!");
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/update")
    public ResponseEntity<notificationResponse> update(@RequestBody notificationsDto notificationdto) {
        int resul=notificationsservice.update(notificationdto);
        notificationResponse response =new notificationResponse();

        if(resul>0) {

            response.setSuccess(true);
            response.setMessage("¡Notificacion Actualizado Correctamente!");

        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<notificationResponse> delete(@PathVariable int id) {
        int resul=notificationsservice.delete(id);
        notificationResponse response =new notificationResponse();
        if(resul>0) {
            response.setSuccess(true);
            response.setMessage("¡Notificacion Eliminado Correctamente!");
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }



}
