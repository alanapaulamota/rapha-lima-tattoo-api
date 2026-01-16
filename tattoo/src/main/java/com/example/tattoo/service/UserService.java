//package com.example.tattoo.service;
//
//import java.util.List;
//
//import org.springframework.stereotype.Service;
//
//import com.example.tattoo.exception.custom.ResourceNotFoundException;
//import com.example.tattoo.model.User;
//import com.example.tattoo.repository.UserRepository;
//
//import jakarta.persistence.EntityNotFoundException;
//import lombok.RequiredArgsConstructor;
//
//@Service
//@RequiredArgsConstructor
//public class UserService {
//
//    private final UserRepository userRepository;
//
//    public List<User> getAllUsers() {
//        return userRepository.findAll();
//    }
//
//    public User getUserById(Long id) {
//        return userRepository.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("User não encontrado com id: " + id));
//    }
//
//    public User createUser(User user) {
//        return userRepository.save(user);
//    }
//
//    public User updateUserById(Long id, User updatedUser) {
//        return userRepository.findById(id).map(u -> {
//            u.setNome(updatedUser.getNome());
//            u.setEmail(updatedUser.getEmail());
//            u.setTelefone(updatedUser.getTelefone());
//            u.setEstado(updatedUser.getEstado());
//            return userRepository.save(u);
//		}).orElseThrow(() -> new ResourceNotFoundException("User não encontrado com id: " + id));
//    }
//
//    public void deleteUserById(Long id) {
//        User user = userRepository.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("User não encontrado com id: " + id));
//        userRepository.delete(user);
//    }
//}
