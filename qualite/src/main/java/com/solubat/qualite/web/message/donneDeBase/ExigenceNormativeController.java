package com.solubat.qualite.web.message.donneDeBase;

import com.solubat.qualite.entity.donneDeBase.ExigenceNormative;
import com.solubat.qualite.service.ExigeneceNormativeService;
import com.solubat.qualite.web.message.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/qualite/exigence-normative")
@CrossOrigin(origins = "*")
public class ExigenceNormativeController {

    @Autowired
    private ExigeneceNormativeService service;

    @GetMapping("/pages")
    public ResponseEntity<Page<ExigenceNormative>> getPages(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size) {
        Page<ExigenceNormative> p = service.findExigenceNormative(page, size);
        if (p == null || p.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(p);
    }

    @PostMapping("/save")
    public ResponseEntity<Message> save(@RequestBody ExigenceNormative exigence) {
        Message response;
        try {
            response = service.saveExigenceNormative(exigence);
        } catch (DataIntegrityViolationException e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(new Message("Contrainte d'intégrité violée"));
        } catch (TransactionSystemException e) {
            e.printStackTrace();
            if (e.getRootCause() instanceof jakarta.validation.ConstraintViolationException) {
                response = new Message("Veuillez renseigner tous les champs obligatoires");
            } else {
                return ResponseEntity.badRequest().body(new Message("Erreur système lors de la transaction"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(new Message("Erreur inconnue"));
        }
        return ResponseEntity.ok(response);
    }

    @PutMapping("/update")
    public ResponseEntity<Message> update(@RequestBody ExigenceNormative exigence) {
        Message response;
        try {
            response = service.updateExigenceNormative(exigence);
        } catch (DataIntegrityViolationException e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(new Message("Contrainte d'intégrité violée"));
        } catch (TransactionSystemException e) {
            e.printStackTrace();
            if (e.getRootCause() instanceof jakarta.validation.ConstraintViolationException) {
                response = new Message("Veuillez renseigner tous les champs obligatoires");
            } else {
                return ResponseEntity.badRequest().body(new Message("Erreur système lors de la transaction"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(new Message("Erreur inconnue"));
        }
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Message> delete(@PathVariable Long id) {
        try {
            service.deleteById(id);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new Message("true"));
    }

    @GetMapping("/list")
    public ResponseEntity<List<ExigenceNormative>> listAll() {
        List<ExigenceNormative> list = service.listExigenceNormative();
        if (list == null || list.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(list);
    }
}
