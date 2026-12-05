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

/**
 * REST API for customers. Uses the same repository (and so the same H2 data) as the Vaadin UI.
 * Errors (404, 400) are thrown as exceptions and turned into JSON by {@link GlobalExceptionHandler}.
 */
@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {

	private final CustomerRepository repository;

	// constructor injection: Spring passes the repository bean in
	public CustomerRestController(CustomerRepository repository) {
		this.repository = repository;
	}

	/** GET /api/customers and GET /api/customers?name=john -> 200 */
	@GetMapping
	public List<Customer> getAll(@RequestParam(required = false) String name) {
		if (StringUtils.hasText(name)) {
			return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
		}
		return repository.findAll();
	}

	/**
	 * GET /api/customers/statistics -> 200
	 * Added by partner (student 72920) via Pull Request #1.
	 * The literal path /statistics wins over /{id} in Spring's mapping.
	 */
	@GetMapping("/statistics")
	public Map<String, Object> statistics() {
		return Map.of(
				"totalCustomers", repository.count(),
				"contributorStudentId", "72920");
	}

	/** GET /api/customers/{id} -> 200 or 404 */
	@GetMapping("/{id}")
	public Customer getById(@PathVariable Long id) {
		return findOrThrow(id);
	}

	/** POST /api/customers -> 201 + Location header, or 400 if invalid */
	@PostMapping
	public ResponseEntity<Customer> create(@Valid @RequestBody Customer customer) {
		Customer saved = repository.save(customer);
		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(saved.getId())
				.toUri();
		return ResponseEntity.created(location).body(saved);
	}

	/** PUT /api/customers/{id} -> 200, 400 if invalid, 404 if not found */
	@PutMapping("/{id}")
	public Customer update(@PathVariable Long id, @Valid @RequestBody Customer data) {
		Customer existing = findOrThrow(id);
		existing.setFirstName(data.getFirstName());
		existing.setLastName(data.getLastName());
		existing.setEmail(data.getEmail());
		return repository.save(existing);
	}

	/** DELETE /api/customers/{id} -> 204 or 404 */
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
