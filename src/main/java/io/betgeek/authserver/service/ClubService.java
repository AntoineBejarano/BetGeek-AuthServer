package io.betgeek.authserver.service;

import java.util.List;

import io.betgeek.authserver.entity.Club;
import io.betgeek.authserver.entity.ClubUser;

public interface ClubService {

	Club findClubByName(String name);
	
	Club saveClub(Club club);
	
	ClubUser assignUserToClub(String clubId, String userId, Boolean isAdmin);
	
	List<ClubUser> getUsersByClub(String clubId);
	
	List<ClubUser> getClubsByUser(String userId);
	
}
