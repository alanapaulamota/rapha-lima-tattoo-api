//package com.example.tattoo.controller;
//
//import java.util.List;
//
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.example.tattoo.model.Address;
//import com.example.tattoo.service.AddressService;
//
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/addresses")
//public class AddressController {
//
//	private final AddressService addressService;
//
//	@PostMapping
//	public Address salvar(@Valid @RequestBody Address address) {
//		return addressService.createAddress(address);
//	}
//
//	@GetMapping
//	public List<Address> buscarTodos() {
//		return addressService.getAllAddresses();
//	}
//
//	@GetMapping("/{id}")
//	public Address buscarPorId(@PathVariable Long id) {
//		return addressService.getAddressById(id);
//	}
//
//	@PutMapping("/{id}")
//	public Address atualizarPorId(@PathVariable Long id, @Valid @RequestBody Address addressAtualizado) {
//		return addressService.updateAddressById(id, addressAtualizado);
//	}
//
//	@DeleteMapping("/{id}")
//	public void deleteAddressById(@PathVariable Long id) {
//		addressService.deleteAddressById(id);
//	}
//}
