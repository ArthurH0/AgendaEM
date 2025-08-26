package br.com.agenda.AgendaEP.Controllers;

import br.com.agenda.AgendaEP.Models.Cliente;
import br.com.agenda.AgendaEP.Models.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cliente")
public class ClienteController {
    @PostMapping
    ResponseEntity create(@RequestBody Cliente user){
        throw new UnsupportedOperationException("Ainda não implementado");
    }

    @PostMapping
    ResponseEntity delete(@RequestBody Cliente user){
        throw new UnsupportedOperationException("Ainda não implementado");
    }

    @PostMapping
    ResponseEntity update(@RequestBody Cliente user){
        throw new UnsupportedOperationException("Ainda não implementado");
    }

    @GetMapping
    ResponseEntity find(@RequestBody Cliente user){
        throw new UnsupportedOperationException("Ainda não implementado");
    }
}
