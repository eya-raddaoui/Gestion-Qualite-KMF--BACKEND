package com.solubat.qualite.web.message.donneDeBase;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.*;

import com.solubat.qualite.entity.donneDeBase.CauseNonConformite;
import com.solubat.qualite.service.CauseNonConformiteService;
import com.solubat.qualite.web.message.Message;

@RestController
@RequestMapping("/qualite/cause-non-conformite")
@CrossOrigin(origins = "*")
public class CauseNonConformiteController {

    @Autowired
    private CauseNonConformiteService service;

    @GetMapping("/pages")
    public ResponseEntity<Page<CauseNonConformite>> chercher(
        @RequestParam(name = "page", defaultValue = "0") int page,
        @RequestParam(name = "size", defaultValue = "10") int size) {

        Page<CauseNonConformite> result = service.find(page, size);
        return (result != null) ? ResponseEntity.ok(result) : ResponseEntity.notFound().build();
    }

    @PostMapping("/save")
    public ResponseEntity<Message> save(@RequestBody CauseNonConformite c) {
        Message response = new Message("true");

        try {
            response = service.save(c);
        } catch (TransactionSystemException e) {
            if (e.getRootCause() instanceof jakarta.validation.ConstraintViolationException) {
                response.setMessage("Veuillez renseigner tous les champs obligatoires");
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }

    @PutMapping("/update")
    public ResponseEntity<Message> update(@RequestBody CauseNonConformite c) {
        Message response = new Message("true");

        try {
            response = service.update(c);
        } catch (TransactionSystemException e) {
            if (e.getRootCause() instanceof jakarta.validation.ConstraintViolationException) {
                response.setMessage("Veuillez renseigner tous les champs obligatoires");
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Message> delete(@PathVariable Long id) {
        Message response = new Message("true");

        try {
            service.deleteById(id);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping("/list")
    public ResponseEntity<List<CauseNonConformite>> list() {
        List<CauseNonConformite> list = service.list();
        return (list != null) ? ResponseEntity.ok(list) : ResponseEntity.notFound().build();
    }
}
