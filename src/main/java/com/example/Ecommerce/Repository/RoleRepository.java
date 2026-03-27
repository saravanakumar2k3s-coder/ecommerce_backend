package com.example.Ecommerce.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Ecommerce.Model.Role;

@Repository
	public interface RoleRepository extends JpaRepository<Role,Long>{

	 Optional<Role> findByName(String name);

	}

