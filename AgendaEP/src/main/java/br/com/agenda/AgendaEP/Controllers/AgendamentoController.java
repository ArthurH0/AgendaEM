package br.com.agenda.AgendaEP.Controllers;

import br.com.agenda.AgendaEP.Models.Agendamento;
import br.com.agenda.AgendaEP.Models.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/agendamento")
public class AgendamentoController {
    @PostMapping
    ResponseEntity create(@RequestBody Agendamento user){
        throw new UnsupportedOperationException("Ainda não implementado");
    }

    @PostMapping
    ResponseEntity delete(@RequestBody Agendamento user){
        throw new UnsupportedOperationException("Ainda não implementado");
    }

    @PostMapping
    ResponseEntity update(@RequestBody Agendamento user){
        throw new UnsupportedOperationException("Ainda não implementado");
    }

    @GetMapping
    ResponseEntity find(@RequestBody Agendamento user){
        throw new UnsupportedOperationException("Ainda não implementado");
    }
}
