package com.solubat.qualite.web.message.donneDeBase;

import com.solubat.qualite.entity.donneDeBase.IndicateurDeQualite;
import com.solubat.qualite.service.IndicateurDeQualiteService;
import com.solubat.qualite.web.message.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/qualite/indicateur-de-qualite")
@CrossOrigin(origins = "*")
public class IndicateurDeQualiteController {

    @Autowired
    private IndicateurDeQualiteService service;

    @GetMapping("/pages")
    public ResponseEntity<Page<IndicateurDeQualite>> getAllPaginated(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size) {
        Page<IndicateurDeQualite> result = service.pages(page, size);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/list")
    public ResponseEntity<List<IndicateurDeQualite>> getAll() {
        List<IndicateurDeQualite> list = service.list();
        return ResponseEntity.ok(list);
    }

    @PostMapping("/save")
    public ResponseEntity<Message> save(@RequestBody IndicateurDeQualite entity) {
        try {
            Message response = service.save(entity);
            return ResponseEntity.ok(response);
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.badRequest().body(new Message("Erreur d'intégrité des données."));
        } catch (TransactionSystemException e) {
            if (e.getRootCause() instanceof jakarta.validation.ConstraintViolationException) {
                return ResponseEntity.badRequest().body(new Message("Veuillez renseigner tous les champs obligatoires."));
            } else {
                return ResponseEntity.internalServerError().build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping("/update")
    public ResponseEntity<Message> update(@RequestBody IndicateurDeQualite entity) {
        try {
            Message response = service.update(entity);
            return ResponseEntity.ok(response);
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.badRequest().body(new Message("Erreur d'intégrité des données."));
        } catch (TransactionSystemException e) {
            if (e.getRootCause() instanceof jakarta.validation.ConstraintViolationException) {
                return ResponseEntity.badRequest().body(new Message("Veuillez renseigner tous les champs obligatoires."));
            } else {
                return ResponseEntity.internalServerError().build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Message> delete(@PathVariable Long id) {
        try {
            service.deleteById(id);
            return ResponseEntity.ok().body(new Message("true"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
