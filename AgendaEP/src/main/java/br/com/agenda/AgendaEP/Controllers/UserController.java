package br.com.agenda.AgendaEP.Controllers;

import br.com.agenda.AgendaEP.Models.User;
import jdk.jshell.spi.ExecutionControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @PostMapping
    ResponseEntity create(@RequestBody User user){
        throw new UnsupportedOperationException("Ainda não implementado");
    }

    @PostMapping
    ResponseEntity delete(@RequestBody User user){
        throw new UnsupportedOperationException("Ainda não implementado");
    }

    @PostMapping
    ResponseEntity update(@RequestBody User user){
        throw new UnsupportedOperationException("Ainda não implementado");
    }

    @GetMapping
    ResponseEntity find(@RequestBody User user){
        throw new UnsupportedOperationException("Ainda não implementado");
    }
}
