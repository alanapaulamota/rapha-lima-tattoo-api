//package com.example.tattoo.controller;
//
//import java.util.List;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import com.example.tattoo.model.User;
//import com.example.tattoo.service.UserService;
//
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//import jakarta.persistence.EntityNotFoundException;
//
//@RestController
//@RequestMapping("/usuarios")
//@RequiredArgsConstructor
//public class UserController {
//
//    private final UserService userService;
//
//    @GetMapping("/home")
//    public String homePrincipal() {
//        return "API funcionando";
//    }
//
//    // CREATE
//    @PostMapping
//    public ResponseEntity<User> salvar(@Valid @RequestBody User usuario) {
//        User criado = userService.createUser(usuario);
//        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
//    }
//
//    // READ ALL
//    @GetMapping
//    public ResponseEntity<List<User>> buscarTodos() {
//        List<User> usuarios = userService.getAllUsers();
//        return ResponseEntity.ok(usuarios);
//    }
//
//    // READ BY ID
//    @GetMapping("/{id}")
//    public ResponseEntity<User> buscarPorId(@PathVariable Long id) {
//        try {
//            User user = userService.getUserById(id);
//            return ResponseEntity.ok(user);
//        } catch (EntityNotFoundException e) {
//            return ResponseEntity.notFound().build();
//        }
//    }
//
//    // UPDATE
//    @PutMapping("/{id}")
//    public ResponseEntity<User> atualizarPorId(@PathVariable Long id, @Valid @RequestBody User usuarioAtualizado) {
//        try {
//            User atualizado = userService.updateUserById(id, usuarioAtualizado);
//            return ResponseEntity.ok(atualizado);
//        } catch (EntityNotFoundException e) {
//            return ResponseEntity.notFound().build();
//        }
//    }
//
//    // DELETE
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteUserById(@PathVariable Long id) {
//        try {
//            userService.deleteUserById(id);
//            return ResponseEntity.noContent().build();
//        } catch (EntityNotFoundException e) {
//            return ResponseEntity.notFound().build();
//        }
//    }
//}
