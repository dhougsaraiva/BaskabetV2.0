package br.com.web.baskabet.BaskaBetV2.dao;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import br.com.web.baskabet.BaskaBetV2.models.Player;


public interface PlayerRepository extends CrudRepository<Player, Integer> {
	
	@Query(value="SELECT * FROM STATS where team = :team", nativeQuery = true)
	public ArrayList<String> findPlayers(String team);

}
