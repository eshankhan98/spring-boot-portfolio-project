package tech.devnity.portfolio.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import tech.devnity.portfolio.dto.ContactDto;
import tech.devnity.portfolio.services.ContactService;

@Controller
@RequestMapping("/client")
public class MyController {

	@Autowired
	private ContactService contactService;

	@GetMapping("/home")
	public String home() {
		return "index";
	}

	@GetMapping("/about")
	public String about() {
		return "about";
	}

	@GetMapping("/contact")
	public String contact() {
		return "contact";
	}

	@GetMapping("/services")
	public String services() {
		return "services";
	}

	@PostMapping("/saveContact")
	public String saveContact(@ModelAttribute ContactDto contactDto) {
		return "contact";
	}

}
