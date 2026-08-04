package io.betgeek.authserver.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import io.betgeek.authserver.entity.Club;

@Repository
public interface ClubRepository extends JpaRepository<Club, String> {

	Optional<Club> findByNameAndActive(String name, Boolean active);
	
	Optional<Club> findByName(String name);
	
}
