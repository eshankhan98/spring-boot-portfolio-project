package tech.devnity.portfolio.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tech.devnity.portfolio.dto.ContactDto;
import tech.devnity.portfolio.entity.ContactEntity;
import tech.devnity.portfolio.repositories.ContactRepository;

@Service
public class ContactServiceImpl implements ContactService {
	@Autowired
	private ContactRepository contactReopsitory;

	@Override
	public ContactEntity saveContact(ContactDto contactDto) {

		return contactRepository.save(null);
	}

}
