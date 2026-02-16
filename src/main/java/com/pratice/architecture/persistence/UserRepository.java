package com.pratice.architecture.persistence;

import com.pratice.architecture.persistence.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
