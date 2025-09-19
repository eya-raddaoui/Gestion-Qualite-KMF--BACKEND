package com.solubat.qualite.service.manegement.ImpManegement;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionSystemException;

import com.solubat.qualite.dao.management.DocumentSMQRepository;
import com.solubat.qualite.entity.mangement.entity.DocumentSMQ;
import com.solubat.qualite.service.manegement.Imanegement.DocumentSMQService;
import com.solubat.qualite.web.message.Message;


@Service
public class DocumentSMQSericeImpl implements DocumentSMQService{
	
	
	
	private final DocumentSMQRepository documentSMQRepository;

	private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";
    
    
    public DocumentSMQSericeImpl(DocumentSMQRepository documentSMQRepository) {
		super();
		this.documentSMQRepository = documentSMQRepository;
	}

	@Override
	public Message saveActionQualite(DocumentSMQ documentsmq)
			throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        documentsmq.setSociete(societe);
        documentsmq.setCreatedDate(date);
        documentsmq.setCreatedBy(account);
        documentsmq.setCreatedHost(hostName);
        documentsmq.setLastModifiedDate(date);
        documentsmq.setLastModifiedBy(account);
        documentsmq.setLastModifiedHost(hostName);
        
        documentsmq.getDetails().forEach(d->{
        	
        	
        	System.out.println("_________________________data      "+d.getPersonnel());
        	System.out.println("_________________________data      "+d.getOrdre());
        	d.setDocumentSMQ(documentsmq);
        	d.setCreatedDate(date);
            d.setCreatedBy(account);
            d.setCreatedHost(hostName);
            d.setLastModifiedDate(date);
            d.setLastModifiedBy(account);
            d.setLastModifiedHost(hostName);
        });

        boolean exists = documentSMQRepository.existsBySocieteAndVersionDocument(societe, documentsmq.getVersionDocument());

        if (!exists)
        	documentSMQRepository.save(documentsmq);
        else
            response.setMessage("Le code existe déjà !");

        return response;
	}

	

	@Override
	public List<DocumentSMQ> listDocumentSMQ() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Page<DocumentSMQ> findDocumentSMQ(int page, int size) {
		
		return documentSMQRepository.findBySociete(societe, PageRequest.of(page, size));
	}

	@Override
	public void deleteById(Long id) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Message updatedocumentSMQ(DocumentSMQ documentsmq) {

        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        documentsmq.setSociete(societe);
       
        documentsmq.setLastModifiedDate(date);
        documentsmq.setLastModifiedBy(account);
        documentsmq.setLastModifiedHost(hostName);
        
        documentsmq.getDetails().forEach(d->{
        	
        	
        	System.out.println("_________________________data      "+d.getPersonnel());
        	System.out.println("_________________________data      "+d.getOrdre());
        	d.setDocumentSMQ(documentsmq);
        	d.setCreatedDate(date);
            d.setCreatedBy(account);
            d.setCreatedHost(hostName);
            d.setLastModifiedDate(date);
            d.setLastModifiedBy(account);
            d.setLastModifiedHost(hostName);
        });

      // boolean exists = documentSMQRepository.existsBySocieteAndVersionDocument(societe, documentsmq.getVersionDocument());

        //if (!exists)
        	documentSMQRepository.save(documentsmq);
       // else
         //   response.setMessage("Le code existe déjà !");

        return response;
	}

	@Override
	public Message updateActionQualite(DocumentSMQ documentsmq)
			throws Exception, DataIntegrityViolationException, TransactionSystemException {
		// TODO Auto-generated method stub
		return null;
	}

}
