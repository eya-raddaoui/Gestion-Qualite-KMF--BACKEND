package com.solubat.qualite.web.message.donneDeBase;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.*;

import com.solubat.qualite.entity.donneDeBase.ResourcesProcessus;
import com.solubat.qualite.service.RessourceProcessusService;
import com.solubat.qualite.web.message.Message;

@RestController
@RequestMapping("/qualite/ressources-processus")
@CrossOrigin(origins = "*")
public class RessourcesProcessusController {

    @Autowired
    private RessourceProcessusService ressourcesProcessusService;

    @GetMapping("/Pages")
    public ResponseEntity<Page> chercher(
        @RequestParam(name = "page", defaultValue = "0") int page,
        @RequestParam(name = "size", defaultValue = "10") int size) {

        Page p = ressourcesProcessusService.findResourcesProcessus(page, size);

        if (p == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(p);
    }

    @PostMapping("/save")
    public ResponseEntity<Message> save(@RequestBody ResourcesProcessus r) {
        Message response = new Message("true");

        try {
            response = ressourcesProcessusService.saveResourcesProcessus(r);
        } catch (DataIntegrityViolationException ex) {
            ex.printStackTrace();
            return ResponseEntity.notFound().build();
        } catch (TransactionSystemException ex) {
            if (ex.getRootCause() instanceof jakarta.validation.ConstraintViolationException) {
                response.setMessage("Veuillez renseigner tous les champs obligatoires");
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(response);
    }

    @PutMapping("/update")
    public ResponseEntity<Message> update(@RequestBody ResourcesProcessus r) {
        Message response = new Message("true");

        try {
            response = ressourcesProcessusService.updateResourcesProcessus(r);
        } catch (DataIntegrityViolationException ex) {
            return ResponseEntity.notFound().build();
        } catch (TransactionSystemException ex) {
            if (ex.getRootCause() instanceof jakarta.validation.ConstraintViolationException) {
                response.setMessage("Veuillez renseigner tous les champs obligatoires");
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception ex) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Message> delete(@PathVariable Long id) {
        Message response = new Message("true");

        try {
            ressourcesProcessusService.deleteById(id);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/List")
    public ResponseEntity<List<ResourcesProcessus>> listAll() {
        List<ResourcesProcessus> list = ressourcesProcessusService.listResourcesProcessus();
        if (list == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().body(list);
    }
    
    
    @GetMapping("/List-by-type")
    public ResponseEntity<List<ResourcesProcessus>> findBySocieteAndTypeprocessus(@RequestParam("id") Long id) {
        List<ResourcesProcessus> list = ressourcesProcessusService.findBySocieteAndTypeprocessus(id);
        if (list == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().body(list);
    }
}
