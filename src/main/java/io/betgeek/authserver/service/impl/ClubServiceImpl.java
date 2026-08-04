package io.betgeek.authserver.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.betgeek.authserver.entity.Club;
import io.betgeek.authserver.entity.ClubUser;
import io.betgeek.authserver.repository.ClubRepository;
import io.betgeek.authserver.repository.ClubUserRepository;
import io.betgeek.authserver.service.ClubService;

@Service
public class ClubServiceImpl implements ClubService {

	@Autowired
	private ClubRepository clubRepository;
	
	@Autowired
	private ClubUserRepository clubUserRepository;

	@Override
	public Club findClubByName(String name) {
		Optional<Club> club = clubRepository.findByNameAndActive(name, true);
		return club.orElse(null);
	}

	@Override
	public Club saveClub(Club club) {
		if (club.getId() == null || club.getId().isEmpty()) {
			club.setId(UUID.randomUUID().toString());
		}
		return clubRepository.save(club);
	}

	@Override
	public ClubUser assignUserToClub(String clubId, String userId, Boolean isAdmin) {
		Optional<ClubUser> existingClubUser = clubUserRepository.findByIdClubAndIdUserAndActive(clubId, userId, true);
		
		ClubUser clubUser;
		if (existingClubUser.isPresent()) {
			clubUser = existingClubUser.get();
			clubUser.setIsAdmin(isAdmin);
		} else {
			clubUser = new ClubUser();
			clubUser.setIdClub(clubId);
			clubUser.setIdUser(userId);
			clubUser.setIsAdmin(isAdmin);
			clubUser.setActive(true);
		}
		
		return clubUserRepository.save(clubUser);
	}

	@Override
	public List<ClubUser> getUsersByClub(String clubId) {
		return clubUserRepository.findByIdClubAndActive(clubId, true);
	}

	@Override
	public List<ClubUser> getClubsByUser(String userId) {
		return clubUserRepository.findByIdUserAndActive(userId, true);
	}

}
