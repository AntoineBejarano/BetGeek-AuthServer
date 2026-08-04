package io.betgeek.authserver.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import io.betgeek.authserver.entity.ClubUser;

@Repository
public interface ClubUserRepository extends JpaRepository<ClubUser, Long> {

	List<ClubUser> findByIdClubAndActive(String idClub, Boolean active);
	
	List<ClubUser> findByIdUserAndActive(String idUser, Boolean active);
	
	Optional<ClubUser> findByIdClubAndIdUserAndActive(String idClub, String idUser, Boolean active);
	
}
