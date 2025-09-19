package com.solubat.qualite.web.message.donneDeBase;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.*;

import com.solubat.qualite.entity.donneDeBase.PartieInteresseQualite;
import com.solubat.qualite.service.PartieInteresseQualiteService;
import com.solubat.qualite.web.message.Message;

import jakarta.validation.ConstraintViolationException;

@RestController
@RequestMapping("/qualite/partie-interesse-qualite")
@CrossOrigin(origins = "*")
public class PartieInterisseQualiteController {

    @Autowired
    private PartieInteresseQualiteService service;

    @GetMapping("/pages")
    public ResponseEntity<Page<PartieInteresseQualite>> chercher(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size) {

        Page<PartieInteresseQualite> result = service.pages(page, size);

        if (result == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    @GetMapping("/list")
    public ResponseEntity<List<PartieInteresseQualite>> list() {
        List<PartieInteresseQualite> list = service.list();
        if (list == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(list);
    }

    @PostMapping("/save")
    public ResponseEntity<Message> save(@RequestBody PartieInteresseQualite entity) {
        Message response = new Message("true");

        try {
            response = service.save(entity);
        } catch (DataIntegrityViolationException e) {
            e.printStackTrace();
            return ResponseEntity.notFound().build();
        } catch (TransactionSystemException e) {
            e.printStackTrace();
            if (e.getRootCause() instanceof ConstraintViolationException) {
                response.setMessage("Veuillez renseigner tous les champs obligatoires");
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }

    @PutMapping("/update")
    public ResponseEntity<Message> update(@RequestBody PartieInteresseQualite entity) {
        Message response = new Message("true");

        try {
            response = service.update(entity);
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.notFound().build();
        } catch (TransactionSystemException e) {
            if (e.getRootCause() instanceof ConstraintViolationException) {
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
}
