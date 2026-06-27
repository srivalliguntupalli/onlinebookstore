package com.bookstore.repository;

import com.bookstore.entity.UserRole;
import com.bookstore.entity.UserRoleId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRoleRepository extends JpaRepository<UserRole, UserRoleId> {
}
