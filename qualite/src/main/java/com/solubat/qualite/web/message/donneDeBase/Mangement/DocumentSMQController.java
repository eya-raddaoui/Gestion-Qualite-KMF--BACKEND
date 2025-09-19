package com.solubat.qualite.web.message.donneDeBase.Mangement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.solubat.qualite.entity.donneDeBase.ActionQualite;
import com.solubat.qualite.entity.mangement.entity.DocumentSMQ;
import com.solubat.qualite.service.manegement.Imanegement.DocumentSMQService;
import com.solubat.qualite.web.message.Message;

@RestController
@RequestMapping("/qualite/document-SMQ")
@CrossOrigin(origins = "*")
public class DocumentSMQController {
	
	
	@Autowired
    private DocumentSMQService documentSMQservice;
	
	
	
	@GetMapping("/pages")
	public ResponseEntity<Page> chercher(
			@RequestParam(name = "page", defaultValue = "0") int page, /*
																		 * current
																		 * page
																		 */
			@RequestParam(name = "size", defaultValue = "10") int size) {

		Page p = documentSMQservice.findDocumentSMQ(page, size);

		if (p == null) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok().body(p);

	}
	
	
	
	@PostMapping("/save")
    public ResponseEntity<Message> save(@RequestBody DocumentSMQ a) {
        Message response = new Message("true");

        try {
            response = documentSMQservice.saveActionQualite(a);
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
    public ResponseEntity<Message> update(@RequestBody DocumentSMQ a) {
        Message response = new Message("true");

        try {
            response = documentSMQservice.updatedocumentSMQ(a);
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

}
