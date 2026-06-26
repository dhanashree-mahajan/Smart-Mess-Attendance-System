	
	package com.jsp.messmang.repository;

	import java.util.Optional;

	import org.springframework.data.jpa.repository.JpaRepository;

	import com.jsp.messmang.entity.UserEntity;

	public interface UserRepository extends JpaRepository<UserEntity, Long> {

		Optional<UserEntity> findByEmail(String email);

		Optional<UserEntity> findByPhone(String phone);
		

	}


