package com.solubat.qualite.web.message.donneDeBase;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.*;

import com.solubat.qualite.entity.donneDeBase.DecisionTraitementNonConformite;
import com.solubat.qualite.service.DecisionTraitementNonConformiteService;
import com.solubat.qualite.web.message.Message;

@RestController
@RequestMapping("/qualite/decision-traitement-non-conformite")
@CrossOrigin(origins = "*")
public class DecisionTraitementNonConformiteController {

    @Autowired
    private DecisionTraitementNonConformiteService decisionService;

    @GetMapping("/pages")

    public ResponseEntity<Page<DecisionTraitementNonConformite>> chercher(
        @RequestParam(name = "page", defaultValue = "0") int page,
        @RequestParam(name = "size", defaultValue = "10") int size) {

        Page<DecisionTraitementNonConformite> p = decisionService.findAll(page, size);

        if (p == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(p);
    }

    @PostMapping("/save")
    public ResponseEntity<Message> save(@RequestBody DecisionTraitementNonConformite d) {
        Message response = new Message("true");

        try {
            response = decisionService.save(d);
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
    public ResponseEntity<Message> update(@RequestBody DecisionTraitementNonConformite d) {
        Message response = new Message("true");

        try {
            response = decisionService.update(d);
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
            decisionService.delete(id);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/List")
    public ResponseEntity<List<DecisionTraitementNonConformite>> list() {
        List<DecisionTraitementNonConformite> list = decisionService.findAll();
        if (list == null || list.isEmpty()) {
            return ResponseEntity.noContent().build(); 
        }
        return ResponseEntity.ok().body(list);
    }

}
