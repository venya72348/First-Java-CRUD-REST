package com.example.crud.api;

import java.net.URI;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.crud.Customer;
import com.example.crud.CustomerRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {

	private final CustomerRepository repository;

	public CustomerRestController(CustomerRepository repository) {
		this.repository = repository;
	}

	@GetMapping
	public List<Customer> getAll(@RequestParam(required = false) String name) {
		if (StringUtils.hasText(name)) {
			return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
		}
		return repository.findAll();
	}

	@GetMapping("/statistics")
	public Map<String, Object> statistics() {
		return Map.of(
				"totalCustomers", repository.count(),
				"contributorStudentId", "72920");
	}

	@GetMapping("/{id}")
	public Customer getById(@PathVariable Long id) {
		return findOrThrow(id);
	}
	@PostMapping
	public ResponseEntity<Customer> create(@Valid @RequestBody Customer customer) {
		Customer saved = repository.save(customer);
		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(saved.getId())
				.toUri();
		return ResponseEntity.created(location).body(saved);
	}
	@PutMapping("/{id}")
	public Customer update(@PathVariable Long id, @Valid @RequestBody Customer data) {
		Customer existing = findOrThrow(id);
		existing.setFirstName(data.getFirstName());
		existing.setLastName(data.getLastName());
		existing.setEmail(data.getEmail());
		return repository.save(existing);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		Customer existing = findOrThrow(id);
		repository.delete(existing);
		return ResponseEntity.noContent().build();
	}

	private Customer findOrThrow(Long id) {
		return repository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
	}
}
