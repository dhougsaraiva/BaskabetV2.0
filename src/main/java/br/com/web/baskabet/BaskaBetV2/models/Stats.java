package br.com.web.baskabet.BaskaBetV2.models;

public class Stats {
	
	private String name;
	private int amount;
	private int count;
	private String over;
	private String under;
	private String odds_over = "";
	private String odds_under = "";
	private String line;
	private String team;
	

	public Stats() {
		
	}	
	
	public Stats(String name, int amount, int count, String over, String under, String odds_over, String odds_under, String line) {
		super();
		this.name = name;
		this.amount = amount;
		this.count = count;
		this.over = over;
		this.under = under;
		this.odds_over = odds_over;
		this.odds_under = odds_under;
		this.line = line;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAmount() {
		return amount;
	}
	public void setAmount(int amount) {
		this.amount = amount;
	}
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
	}
	public String getOver() {
		return over;
	}
	public void setOver(String percent) {
		this.over = percent;
	}
	public String getUnder() {
		return under;
	}
	public void setUnder(String under) {
		this.under = under;
	}
	public String getOdds_over() {
		return odds_over;
	}
	public void setOdds_over(String overOdd) {
		this.odds_over = overOdd;
	}
	public String getOdds_under() {
		return odds_under;
	}
	public void setOdds_under(String underOdd) {
		this.odds_under = underOdd;
	}
	
	public String getLine() {
		return line;
	}

	public void setLine(String line) {
		this.line = line;
	}

	public String getTeam() {
		return team;
	}

	public void setTeam(String team) {
		this.team = team;
	}

}

