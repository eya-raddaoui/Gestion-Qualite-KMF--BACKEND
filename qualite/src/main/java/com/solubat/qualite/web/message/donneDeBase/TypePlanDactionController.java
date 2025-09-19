package com.solubat.qualite.web.message.donneDeBase;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.*;

import com.solubat.qualite.entity.donneDeBase.TypePlanDaction;
import com.solubat.qualite.service.TypePlanDactionService;
import com.solubat.qualite.web.message.Message;

@RestController
@RequestMapping("/qualite/type-plan-daction")
@CrossOrigin(origins = "*")
public class TypePlanDactionController {

    @Autowired
    private TypePlanDactionService typePlanDactionService;

    @GetMapping("/Pages")
    public ResponseEntity<Page<TypePlanDaction>> chercher(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size) {

        Page<TypePlanDaction> p = typePlanDactionService.findTypePlanDaction(page, size);

        if (p == null || p.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(p);
    }

    @PostMapping("/save")
    public ResponseEntity<Message> save(@RequestBody TypePlanDaction typePlanDaction) {
        Message response = new Message("true");

        try {
            response = typePlanDactionService.saveTypePlanDaction(typePlanDaction);
        } catch (DataIntegrityViolationException e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(new Message("Contrainte d'intégrité violée"));
        } catch (TransactionSystemException e) {
            e.printStackTrace();
            if ((e.getRootCause() != null)
                    && (e.getRootCause() instanceof jakarta.validation.ConstraintViolationException)) {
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
    public ResponseEntity<Message> update(@RequestBody TypePlanDaction typePlanDaction) {
        Message response = new Message("true");

        try {
            response = typePlanDactionService.updateTypePlanDaction(typePlanDaction);
        } catch (DataIntegrityViolationException e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(new Message("Contrainte d'intégrité violée"));
        } catch (TransactionSystemException e) {
            e.printStackTrace();
            if ((e.getRootCause() != null)
                    && (e.getRootCause() instanceof jakarta.validation.ConstraintViolationException)) {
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
            typePlanDactionService.deleteById(id);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/List")
    public ResponseEntity<List<TypePlanDaction>> list() {
        List<TypePlanDaction> list = typePlanDactionService.listTypePlanDaction();

        if (list == null || list.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(list);
    }
}
