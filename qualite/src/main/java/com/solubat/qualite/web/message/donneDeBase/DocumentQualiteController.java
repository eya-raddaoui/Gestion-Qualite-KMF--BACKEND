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
import com.solubat.qualite.entity.donneDeBase.VersionDocument;
import com.solubat.qualite.service.DocumentQualiteService;
import com.solubat.qualite.web.message.Message;

@RestController
@RequestMapping("/qualite/document-qualite")
@CrossOrigin(origins = "*")
public class DocumentQualiteController {
	
	
	@Autowired
	DocumentQualiteService  documentQualiteService;
	
	@GetMapping("/Pages")
	public ResponseEntity<Page> chercher(
			@RequestParam(name = "page", defaultValue = "0") int page, /*
																		 * current
																		 * page
																		 */
			@RequestParam(name = "size", defaultValue = "10") int size) {

		Page p = documentQualiteService.findDocumentQualite(page, size);

		if (p == null) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok().body(p);

	}
	
	@PostMapping("/save")
	public ResponseEntity<Message> save(@RequestBody DocumentQualite d) {
		Message response = new Message("true");
		Date date = Calendar.getInstance().getTime();

		try {
			
			response = documentQualiteService.saveDocumentQualite(d);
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
	public ResponseEntity<Message> update(@RequestBody DocumentQualite d) {

		Message response = new Message("true");

		try {	
			
		response = documentQualiteService.updateDocumentQualite(d);
		
		} catch (DataIntegrityViolationException cont) {
				return ResponseEntity.notFound().build();
		} catch (TransactionSystemException e) {
			if ((e.getRootCause() != null)
					&& (e.getRootCause() instanceof jakarta.validation.ConstraintViolationException)) {
				response.setMessage("Veuillez renseigner tous les champs obligatoires");
			} else
				return ResponseEntity.notFound().build();
		} catch (Exception e) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok().body(response);

	}	
	
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Message> delete(@PathVariable Long id){
		
		Message response = new Message("true");
		
		try {
			documentQualiteService.deleteById(id);
		}	
		catch (Exception e) {
			return ResponseEntity.notFound().build();
		}

	    return ResponseEntity.ok().body(response);
	 }
	

	@GetMapping("/List")
	public ResponseEntity <List<DocumentQualite>> listDocumentQualite(){
		
		List<DocumentQualite>  t = documentQualiteService.listDocumentQualite();
	    if (t == null) {
	    	return ResponseEntity.notFound().build();
	    }
	    return ResponseEntity.ok().body(t);
	
	} 
	@GetMapping("/List-version")
	public ResponseEntity <List<VersionDocument>> listversionByDocumentId(@RequestParam("id")Long  id){
		
		List<VersionDocument>  t = documentQualiteService.listversionByDocumentId(id);
	    if (t == null) {
	    	return ResponseEntity.notFound().build();
	    }
	    return ResponseEntity.ok().body(t);
	}


}
