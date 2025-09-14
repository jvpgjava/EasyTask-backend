package com.easytask.userservice.repository;

import com.easytask.userservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    /**
     * Busca usuário por email
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Verifica se existe usuário com o email
     */
    boolean existsByEmail(String email);
    
    /**
     * Busca usuários ativos
     */
    List<User> findByIsActiveTrue();
    
    /**
     * Busca usuários por empresa
     */
    List<User> findByCompany(String company);
    
    /**
     * Busca usuários por role
     */
    List<User> findByRole(com.easytask.userservice.entity.UserRole role);
    
    /**
     * Busca usuários por nome (contendo)
     */
    @Query("SELECT u FROM User u WHERE u.name LIKE %:name% AND u.isActive = true")
    List<User> findByNameContainingAndActive(@Param("name") String name);
    
    /**
     * Busca usuários por empresa e role
     */
    List<User> findByCompanyAndRole(String company, com.easytask.userservice.entity.UserRole role);
    
    /**
     * Conta usuários ativos por empresa
     */
    @Query("SELECT COUNT(u) FROM User u WHERE u.company = :company AND u.isActive = true")
    long countActiveUsersByCompany(@Param("company") String company);
}
