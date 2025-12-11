package com.backend.university.repository;

import com.backend.university.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    //role ismiyle veritabanından role almamız gerekiyor
    @Query("SELECT r FROM Role  r WHERE  r.authority = :authority")
    Optional<Role> findRoleByAuthority(@Param("authority")String authority);
}
