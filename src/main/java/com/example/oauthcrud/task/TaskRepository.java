//package com.example.oauthcrud.task;
//
//import java.util.List;
//import java.util.Optional;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//public interface TaskRepository extends JpaRepository<Task, Long> {
//    List<Task> findAllByOwnerSubjectOrderByCreatedAtDesc(String ownerSubject);
//    Optional<Task> findByIdAndOwnerSubject(Long id, String ownerSubject);
//}
