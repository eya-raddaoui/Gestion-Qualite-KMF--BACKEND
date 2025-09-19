package com.solubat.qualite.web.message.donneDeBase;

import com.solubat.qualite.entity.donneDeBase.TypeConstat;
import com.solubat.qualite.service.TypeConstatService;
import com.solubat.qualite.web.message.Message;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/qualite/type-constat")
@CrossOrigin(origins = "*")
public class TypeConstatController {

    @Autowired
    private TypeConstatService service;

    @GetMapping("/pages")
    public ResponseEntity<Page<TypeConstat>> getPages(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size) {
        Page<TypeConstat> p = service.findTypeConstat(page, size);
        if (p == null || p.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(p);
    }

    @PostMapping("/save")
    public ResponseEntity<Message> save(@RequestBody TypeConstat typeConstat) {
        Message response;
        try {
            response = service.saveTypeConstat(typeConstat);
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
    public ResponseEntity<Message> update(@RequestBody TypeConstat typeConstat) {
        Message response;
        try {
            response = service.updateTypeConstat(typeConstat);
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
    public ResponseEntity<List<TypeConstat>> listAll() {
        List<TypeConstat> list = service.listTypeConstatsList();
        if (list == null || list.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(list);
    }
}
