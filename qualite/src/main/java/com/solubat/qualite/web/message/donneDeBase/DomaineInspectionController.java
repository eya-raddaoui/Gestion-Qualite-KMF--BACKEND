package com.solubat.qualite.web.message.donneDeBase;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.*;

import com.solubat.qualite.entity.donneDeBase.DomaineInspection;
import com.solubat.qualite.service.DomaineInspectionService;
import com.solubat.qualite.web.message.Message;

@RestController
@RequestMapping("/qualite/domaine-inspection")
@CrossOrigin(origins = "*") 
public class DomaineInspectionController {

    @Autowired
    private DomaineInspectionService domaineInspectionService;

    @GetMapping("/pages")

    public ResponseEntity<Page<DomaineInspection>> chercher(
        @RequestParam(name = "page", defaultValue = "0") int page,
        @RequestParam(name = "size", defaultValue = "10") int size) {

        Page<DomaineInspection> p = domaineInspectionService.findDomaineInspection(page, size);
        if (p == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(p);
    }

    @PostMapping("/save")
    public ResponseEntity<Message> save(@RequestBody DomaineInspection d) {
        Message response = new Message("true");

        try {
            response = domaineInspectionService.saveDomaineInspection(d);
        } catch (DataIntegrityViolationException e) {
            e.printStackTrace();
            return ResponseEntity.notFound().build();
        } catch (TransactionSystemException e) {
            if (e.getRootCause() instanceof jakarta.validation.ConstraintViolationException) {
                response.setMessage("Veuillez renseigner tous les champs obligatoires");
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(response);
    }

    @PutMapping("/update")
    public ResponseEntity<Message> update(@RequestBody DomaineInspection d) {
        Message response = new Message("true");

        try {
            response = domaineInspectionService.updateDomaineInspection(d);
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.notFound().build();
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
            domaineInspectionService.deleteById(id);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/list")

    public ResponseEntity<List<DomaineInspection>> list() {
        List<DomaineInspection> list = domaineInspectionService.listDomaineInspection();
        if (list == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().body(list);
    }
}
