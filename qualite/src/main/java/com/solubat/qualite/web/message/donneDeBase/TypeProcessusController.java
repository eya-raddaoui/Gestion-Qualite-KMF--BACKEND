package com.solubat.qualite.web.message.donneDeBase;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.*;

import com.solubat.qualite.entity.donneDeBase.TypeProcessusQualite;
import com.solubat.qualite.service.TypeProcessusService;
import com.solubat.qualite.web.message.Message;

@RestController
@RequestMapping("/qualite/type-processus")
@CrossOrigin(origins = "*")
public class TypeProcessusController {

    @Autowired
    private TypeProcessusService typeProcessusService;

    @GetMapping("/Pages")
    public ResponseEntity<Page<TypeProcessusQualite>> chercher(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size) {

        Page<TypeProcessusQualite> p = typeProcessusService.findTypeProcessusQualite(page, size);
        if (p == null || p.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(p);
    }

    @PostMapping("/save")
    public ResponseEntity<Message> save(@RequestBody TypeProcessusQualite typeProcessus) {
        Message response = new Message("true");

        try {
            response = typeProcessusService.saveTypeProcessusQualite(typeProcessus);
        } catch (DataIntegrityViolationException e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(new Message("Contrainte d'intégrité violée"));
        } catch (TransactionSystemException e) {
            e.printStackTrace();
            if (e.getRootCause() instanceof jakarta.validation.ConstraintViolationException) {
                response.setMessage("Veuillez renseigner tous les champs obligatoires");
            } else {
                return ResponseEntity.badRequest().body(new Message("Erreur système lors de la transaction"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(new Message("Erreur inconnue"));
        }

        return ResponseEntity.ok().body(response);
    }

    @PutMapping("/update")
    public ResponseEntity<Message> update(@RequestBody TypeProcessusQualite typeProcessus) {
        Message response = new Message("true");

        try {
            response = typeProcessusService.updateTypeProcessusQualite(typeProcessus);
        } catch (DataIntegrityViolationException e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(new Message("Contrainte d'intégrité violée"));
        } catch (TransactionSystemException e) {
            e.printStackTrace();
            if (e.getRootCause() instanceof jakarta.validation.ConstraintViolationException) {
                response.setMessage("Veuillez renseigner tous les champs obligatoires");
            } else {
                return ResponseEntity.badRequest().body(new Message("Erreur système lors de la transaction"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(new Message("Erreur inconnue"));
        }

        return ResponseEntity.ok().body(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Message> delete(@PathVariable Long id) {
        Message response = new Message("true");

        try {
            typeProcessusService.deleteById(id);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/List")
    public ResponseEntity<List<TypeProcessusQualite>> list() {
        List<TypeProcessusQualite> list = typeProcessusService.listTypeProcessusQualite();

        if (list == null || list.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(list);
    }
}
