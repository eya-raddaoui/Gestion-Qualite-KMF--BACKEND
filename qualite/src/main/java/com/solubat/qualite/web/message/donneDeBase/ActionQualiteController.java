package com.solubat.qualite.web.message.donneDeBase;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.*;

import com.solubat.qualite.entity.donneDeBase.ActionQualite;
import com.solubat.qualite.service.ActionQualiteService;
import com.solubat.qualite.web.message.Message;

@RestController
@RequestMapping("/qualite/action-qualite")
@CrossOrigin(origins = "*")
public class ActionQualiteController {

    @Autowired
    private ActionQualiteService actionQualiteService;

    @GetMapping("/Pages")
    public ResponseEntity<Page<ActionQualite>> chercher(
        @RequestParam(name = "page", defaultValue = "0") int page,
        @RequestParam(name = "size", defaultValue = "10") int size) {

        Page<ActionQualite> p = actionQualiteService.findActionQualite(page, size);

        if (p == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(p);
    }

    @PostMapping("/save")
    public ResponseEntity<Message> save(@RequestBody ActionQualite a) {
        Message response = new Message("true");

        try {
            response = actionQualiteService.saveActionQualite(a);
        } catch (DataIntegrityViolationException e) {
            e.printStackTrace();
            return ResponseEntity.notFound().build();
        } catch (TransactionSystemException e) {
            e.printStackTrace();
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
    public ResponseEntity<Message> update(@RequestBody ActionQualite a) {
        Message response = new Message("true");

        try {
            response = actionQualiteService.updateActionQualite(a);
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
            actionQualiteService.deleteById(id);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/List")
    public ResponseEntity<List<ActionQualite>> list() {
        List<ActionQualite> list = actionQualiteService.listActionQualite();
        if (list == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().body(list);
    }
}
