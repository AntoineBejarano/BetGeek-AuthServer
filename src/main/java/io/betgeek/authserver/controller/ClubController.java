package io.betgeek.authserver.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.betgeek.authserver.entity.Club;
import io.betgeek.authserver.entity.ClubUser;
import io.betgeek.authserver.service.ClubService;

@RestController
@RequestMapping("/clubs")
public class ClubController {

	@Autowired
	private ClubService clubService;
	
	@GetMapping("/name/{name}")
	public ResponseEntity<Club> getClubByName(@PathVariable String name) {
		Club club = clubService.findClubByName(name);
		if (club != null) {
			return ResponseEntity.ok(club);
		}
		return ResponseEntity.notFound().build();
	}
	
	@PostMapping
	public ResponseEntity<Club> createClub(@RequestBody Club club) {
		try {
			Club savedClub = clubService.saveClub(club);
			return ResponseEntity.status(HttpStatus.CREATED).body(savedClub);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	
	@PostMapping("/{clubId}/users")
	public ResponseEntity<ClubUser> assignUserToClub(
			@PathVariable String clubId,
			@RequestParam String userId,
			@RequestParam(defaultValue = "false") Boolean isAdmin) {
		try {
			ClubUser clubUser = clubService.assignUserToClub(clubId, userId, isAdmin);
			return ResponseEntity.status(HttpStatus.CREATED).body(clubUser);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	
	@GetMapping("/{clubId}/users")
	public ResponseEntity<List<ClubUser>> getUsersByClub(@PathVariable String clubId) {
		List<ClubUser> users = clubService.getUsersByClub(clubId);
		return ResponseEntity.ok(users);
	}
	
	@GetMapping("/users/{userId}")
	public ResponseEntity<List<ClubUser>> getClubsByUser(@PathVariable String userId) {
		List<ClubUser> clubs = clubService.getClubsByUser(userId);
		return ResponseEntity.ok(clubs);
	}
	
}
