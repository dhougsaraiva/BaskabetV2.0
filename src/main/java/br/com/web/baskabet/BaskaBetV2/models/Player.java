package br.com.web.baskabet.BaskaBetV2.models;

import javax.persistence.*;

@Entity
@Table(name = "stats")
public class Player {
	
		
	@Id
	@Column(name = "id")
	private int id;
	
	@Column(name = "name")
	private String name;
	
	@Column(name = "team")
	private String team;
	
	@Column(name = "points")
	private int points;
	
	@Column(name = "assists")
	private int assists;
	
	@Column(name = "rebounds")
	private int rebounds;
	
	@Column(name = "threes")
	private int threes;
	
	@Column(name = "steals")
	private int steals;
	
	@Column(name = "blocks")
	private int blocks;
	
	@Column(name = "turnovers")
	private int turnovers;

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getTeam() {
		return team;
	}
	public void setTeam(String team) {
		this.team = team;
	}
	public int getPoints() {
		return points;
	}
	public void setPoints(int points) {
		this.points = points;
	}
	public int getAssists() {
		return assists;
	}
	public void setAssists(int assists) {
		this.assists = assists;
	}
	public int getRebounds() {
		return rebounds;
	}
	public void setRebounds(int rebounds) {
		this.rebounds = rebounds;
	}
	public int getThrees() {
		return threes;
	}
	public void setThrees(int threes) {
		this.threes = threes;
	}
	public int getSteals() {
		return steals;
	}
	public void setSteals(int steals) {
		this.steals = steals;
	}
	public int getBlocks() {
		return blocks;
	}
	public void setBlocks(int blocks) {
		this.blocks = blocks;
	}
	public int getTurnovers() {
		return turnovers;
	}
	public void setTurnovers(int turnovers) {
		this.turnovers = turnovers;
	}
	
	

}
