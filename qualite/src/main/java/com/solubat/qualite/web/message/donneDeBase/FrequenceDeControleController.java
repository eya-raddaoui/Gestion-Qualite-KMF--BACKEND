package com.solubat.qualite.web.message.donneDeBase;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.*;

import com.solubat.qualite.entity.donneDeBase.FrequenceDeControle;
import com.solubat.qualite.service.FrequenceDeControleService;
import com.solubat.qualite.web.message.Message;

@RestController
@RequestMapping("/qualite/frequence-controle")
@CrossOrigin(origins = "*")
public class FrequenceDeControleController {

    @Autowired
    private FrequenceDeControleService service;

    @GetMapping("/pages")
    public ResponseEntity<Page<FrequenceDeControle>> chercher(
        @RequestParam(name = "page", defaultValue = "0") int page,
        @RequestParam(name = "size", defaultValue = "10") int size) {

        Page<FrequenceDeControle> result = service.find(page, size);
        return (result != null) ? ResponseEntity.ok().body(result) : ResponseEntity.notFound().build();
    }

    @PostMapping("/save")
    public ResponseEntity<Message> save(@RequestBody FrequenceDeControle f) {
        Message response = new Message("true");

        try {
            response = service.save(f);
        } catch (TransactionSystemException e) {
            if (e.getRootCause() instanceof jakarta.validation.ConstraintViolationException) {
                response.setMessage("Veuillez renseigner tous les champs obligatoires");
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(response);
    }

    @PutMapping("/update")
    public ResponseEntity<Message> update(@RequestBody FrequenceDeControle f) {
        Message response = new Message("true");

        try {
            response = service.update(f);
        } catch (TransactionSystemException e) {
            if (e.getRootCause() instanceof jakarta.validation.ConstraintViolationException) {
                response.setMessage("Veuillez renseigner tous les champs obligatoires");
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Message> delete(@PathVariable Long id) {
        Message response = new Message("true");

        try {
            service.deleteById(id);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/list")
    public ResponseEntity<List<FrequenceDeControle>> list() {
        List<FrequenceDeControle> list = service.list();
        return (list != null) ? ResponseEntity.ok().body(list) : ResponseEntity.notFound().build();
    }
}
