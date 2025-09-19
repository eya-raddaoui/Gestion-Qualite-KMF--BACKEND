package com.solubat.qualite.web.message.donneDeBase;


import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.solubat.qualite.entity.donneDeBase.DocumentQualite;
import com.solubat.qualite.entity.donneDeBase.MethodeDeControle;
import com.solubat.qualite.service.MethodeDeControleService;
import com.solubat.qualite.web.message.Message;

@RestController
@RequestMapping("/qualite/methode-controle")
@CrossOrigin(origins = "*")
public class MethodeDeControleController {

    @Autowired
    private MethodeDeControleService methodeDeControleService;

    @GetMapping("/pages")
    public ResponseEntity<Page<MethodeDeControle>> chercher(
        @RequestParam(name = "page", defaultValue = "0") int page,
        @RequestParam(name = "size", defaultValue = "10") int size) {

        Page<MethodeDeControle> p = methodeDeControleService.findMethodeDeControle(page, size);
        return ResponseEntity.ok(p);
    }
    
    
    
    
	@PostMapping("/save")
	public ResponseEntity<Message> save(@RequestBody MethodeDeControle m) {
		Message response = new Message("true");
		Date date = Calendar.getInstance().getTime();

		try {
			
			response = methodeDeControleService.saveMethodeDeControle(m);
		} catch (DataIntegrityViolationException cont) {
			cont.printStackTrace();
			
			return ResponseEntity.notFound().build();
			
		} catch (TransactionSystemException e) {
			e.printStackTrace();

			if ((e.getRootCause() != null)
					&& (e.getRootCause() instanceof jakarta.validation.ConstraintViolationException)) {
				response.setMessage("Veuillez renseigner tous les champs obligatoires");
			} else
				return ResponseEntity.notFound().build();

		} 
		catch (Exception e) {
			e.printStackTrace();


			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok().body(response);
	}
	

    @PutMapping("/update")
    public ResponseEntity<Message> update(@RequestBody MethodeDeControle m) {
        Message response = new Message("true");

        try {
            response = methodeDeControleService.updateMethodeDeControle(m);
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
            methodeDeControleService.deleteById(id);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/list")
    public ResponseEntity<List<MethodeDeControle>> list() {
        List<MethodeDeControle> list = methodeDeControleService.listMethodeDeControle();
        return (list != null) ? ResponseEntity.ok().body(list) : ResponseEntity.notFound().build();
    }
}
