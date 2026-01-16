//package com.example.tattoo.service;
//
//import java.util.List;
//
//import org.springframework.stereotype.Service;
//
//import com.example.tattoo.model.Address;
//import com.example.tattoo.repository.AddressRepository;
//
//import jakarta.persistence.EntityNotFoundException;
//import lombok.RequiredArgsConstructor;
//
//@Service
//@RequiredArgsConstructor
//public class AddressService {
//
//    private final AddressRepository addressRepository;
//
//    // GET ALL
//    public List<Address> getAllAddresses() {
//        return addressRepository.findAll();
//    }
//
//    // GET BY ID
//    public Address getAddressById(Long id) {
//        return addressRepository.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("Address não encontrado com id: " + id));
//    }
//
//    // CREATE
//    public Address createAddress(Address address) {
//        return addressRepository.save(address);
//    }
//
//    // UPDATE
//    public Address updateAddressById(Long id, Address addressAtualizado) {
//        Address existente = addressRepository.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("Address não encontrado com id: " + id));
//
//        existente.setRua(addressAtualizado.getRua());
//        existente.setNumero(addressAtualizado.getNumero());
//        existente.setBairro(addressAtualizado.getBairro());
//        existente.setCidade(addressAtualizado.getCidade());
//        existente.setCep(addressAtualizado.getCep());
//
//        return addressRepository.save(existente);
//    }
//
//    // DELETE
//    public void deleteAddressById(Long id) {
//        if (!addressRepository.existsById(id)) {
//            throw new EntityNotFoundException("Address não encontrado com id: " + id);
//        }
//        addressRepository.deleteById(id);
//    }
//}
