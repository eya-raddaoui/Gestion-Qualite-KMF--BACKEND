package com.solubat.qualite.web.message.donneDeBase;

import com.solubat.qualite.entity.donneDeBase.IntervenantProcessus;
import com.solubat.qualite.service.IntervenantProcessusService;
import com.solubat.qualite.web.message.Message;
import jakarta.validation.ConstraintViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/qualite/intervenant-processus")
@CrossOrigin(origins = "*")
public class IntervenantProcessusController {

    @Autowired
    private IntervenantProcessusService service;

    @GetMapping("/Pages")
    public ResponseEntity<Page<IntervenantProcessus>> pages(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(service.pages(page, size));
    }

    @GetMapping("/List")
    public ResponseEntity<List<IntervenantProcessus>> list() {
        return ResponseEntity.ok(service.list());
    }

    @PostMapping("/save")
    public ResponseEntity<Message> save(@RequestBody IntervenantProcessus ip) {
        try {
            return ResponseEntity.ok(service.save(ip));
        } catch (ConstraintViolationException | DataIntegrityViolationException | TransactionSystemException e) {
            return ResponseEntity.badRequest().body(new Message("Erreur lors de l'enregistrement"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping("/update")
    public ResponseEntity<Message> update(@RequestBody IntervenantProcessus ip) {
        try {
            return ResponseEntity.ok(service.update(ip));
        } catch (ConstraintViolationException | DataIntegrityViolationException | TransactionSystemException e) {
            return ResponseEntity.badRequest().body(new Message("Erreur lors de la mise à jour"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Message> delete(@PathVariable Long id) {
        try {
            service.deleteById(id);
            return ResponseEntity.ok(new Message("true"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}