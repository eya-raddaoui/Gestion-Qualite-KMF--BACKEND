package com.solubat.qualite.web.message.donneDeBase;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.*;

import com.solubat.qualite.entity.donneDeBase.DonneeProcessus;
import com.solubat.qualite.service.DonneeProcessusService;
import com.solubat.qualite.web.message.Message;

@RestController
@RequestMapping("/qualite/donnee-processus")
@CrossOrigin(origins = "*")
public class DonneeProcessusController {

    @Autowired
    private DonneeProcessusService donneeProcessusService;

    @GetMapping("/pages")
    public ResponseEntity<Page<DonneeProcessus>> chercher(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        Page<DonneeProcessus> p = donneeProcessusService.findDonneeProcessus(page, size);

        return p != null ? ResponseEntity.ok(p) : ResponseEntity.notFound().build();
    }

    @PostMapping("/save")
    public ResponseEntity<Message> save(@RequestBody DonneeProcessus dp) {
        Message response = new Message("true");

        try {
            response = donneeProcessusService.saveDonneeProcessus(dp);
        } catch (TransactionSystemException e) {
            if (e.getRootCause() instanceof jakarta.validation.ConstraintViolationException)
                response.setMessage("Veuillez renseigner tous les champs obligatoires");
            else
                return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }

    @PutMapping("/update")
    public ResponseEntity<Message> update(@RequestBody DonneeProcessus dp) {
        Message response = new Message("true");

        try {
            response = donneeProcessusService.updateDonneeProcessus(dp);
        } catch (TransactionSystemException e) {
            if (e.getRootCause() instanceof jakarta.validation.ConstraintViolationException)
                response.setMessage("Veuillez renseigner tous les champs obligatoires");
            else
                return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Message> delete(@PathVariable Long id) {
        try {
            donneeProcessusService.deleteById(id);
            return ResponseEntity.ok(new Message("true"));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/List")
    public ResponseEntity<List<DonneeProcessus>> list() {
        List<DonneeProcessus> list = donneeProcessusService.listDonneeProcessus();
        return list != null ? ResponseEntity.ok(list) : ResponseEntity.notFound().build();
    }
}
