package br.com.web.baskabet.BaskaBetV2.models;

import java.util.List;

import javax.persistence.*;

@Entity
public class Team {
	
		
	@Id
	@Column(name = "id")
	private List<Integer> id;
	
	@Column(name = "name")
	private List<String> name;
	
	@Column(name = "team")
	private List<String> team;
	
	@Column(name = "points")
	private List<Integer> points;
	
	@Column(name = "assists")
	private List<Integer> assists;
	
	@Column(name = "rebounds")
	private List<Integer> rebounds;
	
	@Column(name = "threes")
	private List<Integer> threes;
	
	@Column(name = "steals")
	private List<Integer> steals;
	
	@Column(name = "blocks")
	private List<Integer> blocks;
	
	@Column(name = "turnovers")
	private List<Integer> turnovers;

	public List<String> getName() {
		return name;
	}
	public void setName(List<String> name) {
		this.name = name;
	}
	public List<String> getTeam() {
		return team;
	}
	public void setTeam(List<String> team) {
		this.team = team;
	}
	public List<Integer> getPoints() {
		return points;
	}
	public void setPoints(List<Integer> points) {
		this.points = points;
	}
	public List<Integer> getAssists() {
		return assists;
	}
	public void setAssists(List<Integer> assists) {
		this.assists = assists;
	}
	public List<Integer> getRebounds() {
		return rebounds;
	}
	public void setRebounds(List<Integer> rebounds) {
		this.rebounds = rebounds;
	}
	public List<Integer> getThrees() {
		return threes;
	}
	public void setThrees(List<Integer> threes) {
		this.threes = threes;
	}
	public List<Integer> getSteals() {
		return steals;
	}
	public void setSteals(List<Integer> steals) {
		this.steals = steals;
	}
	public List<Integer> getBlocks() {
		return blocks;
	}
	public void setBlocks(List<Integer> blocks) {
		this.blocks = blocks;
	}
	public List<Integer> getTurnovers() {
		return turnovers;
	}
	public void setTurnovers(List<Integer> turnovers) {
		this.turnovers = turnovers;
	}
	
	

}
