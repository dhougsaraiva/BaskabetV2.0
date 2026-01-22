package br.com.web.baskabet.BaskaBetV2.controllers;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import br.com.web.baskabet.BaskaBetV2.dao.PlayerRepository;
import br.com.web.baskabet.BaskaBetV2.models.Player;
import br.com.web.baskabet.BaskaBetV2.models.Stats;

@Controller
public class PlayersController {
	
	@Autowired
	private PlayerRepository repo;
	
	@GetMapping("/{team}")
	public String index(@PathVariable String team, Model model) {
		List<String> players = repo.findPlayers(team);
		
		for (int i = 0; i < players.size(); i++) {
			
			
		}

		ArrayList<Player> squad = new ArrayList<Player>();

		ArrayList<Stats> stats = new ArrayList<Stats>();

		for (int contador = 0; contador <= (players.size() - 1); contador++) {
			boolean existsName = false;

			/*
			 * if (players.get(contador).getTeam().equals(team)) { existsName =
			 * verifyName(players.get(contador).getName(), squad, existsName);
			 * 
			 * if (existsName == true) {
			 * 
			 * } else { Stats playerStats = new Stats();
			 * playerStats.setName(players.get(contador).getName());
			 * playerStats.setTeam(players.get(contador).getTeam()); stats.add(playerStats);
			 * Player player = new Player();
			 * player.setPoints(players.get(contador).getPoints());
			 * player.setName(players.get(contador).getName());
			 * player.setAssists(players.get(contador).getAssists());
			 * player.setRebounds(players.get(contador).getRebounds());
			 * player.setThrees(players.get(contador).getThrees());
			 * player.setSteals(players.get(contador).getSteals());
			 * player.setBlocks(players.get(contador).getBlocks());
			 * player.setTurnovers(players.get(contador).getTurnovers()); squad.add(player);
			 * } }
			 */
		}

		model.addAttribute("players", squad);

		model.addAttribute("stats", stats);

		return "players/index";
	}
	
	@PostMapping("/")
	public String atualizar(HttpServletRequest request, Model model) {
		
		String team = request.getParameter("team_form");
		
		String amount = request.getParameter("label_amount");
		
		String select = request.getParameter("select");
		
		String range = request.getParameter("period");
		
		List<Player> players = repo.findPlayers(team);

		ArrayList<Player> squad = new ArrayList<Player>();

		ArrayList<Stats> stats = new ArrayList<Stats>();

		for (int contador = 0; contador <= (players.size() - 1); contador++) {
			boolean existsName = false;
			
			if (players.get(contador).getTeam().equals(team)) {
			existsName = verifyName(players.get(contador).getName(), squad, existsName);

			if (existsName == true) {

			} else {
				Stats playerStats = new Stats();
				playerStats.setName(players.get(contador).getName());
				stats.add(playerStats);
				Player player = new Player();
				player.setPoints(players.get(contador).getPoints());
				player.setName(players.get(contador).getName());
				player.setAssists(players.get(contador).getAssists());
				player.setRebounds(players.get(contador).getRebounds());
				player.setThrees(players.get(contador).getThrees());
				player.setSteals(players.get(contador).getSteals());
				player.setBlocks(players.get(contador).getBlocks());
				player.setTurnovers(players.get(contador).getTurnovers());
				squad.add(player);
			}
			}
		}
		
		for (int contador = 0; contador <= (squad.size() - 1); contador++) {
			String[] split = amount.split(";");
			int math = 0;
			stats.get(contador).setLine("");
			if (split[2 + contador] != "") {
				math = Integer.parseInt(split[2 + contador]);
				int valor = math - 1;
				if (math != 0) {
					stats.get(contador).setLine(String.valueOf(valor) + ".5");
				} else {
					stats.get(contador).setLine("");
				}
			}
			int totalGames = 0;
			ArrayList<Player> playerGames = new ArrayList<Player>();
			for (int cont = 0; cont <= (players.size() - 1); cont++) {					
				int finalCount = 0;					
				if (players.get(cont).getName().equals(squad.get(contador).getName())) {
					playerGames.add(players.get(cont));
					totalGames++;
					if (range.equals("all")) {
						if (select.equals("points")) {
							if (players.get(cont).getPoints() >= math) {
								//quantas vezes ele fez X pontos
								finalCount = stats.get(contador).getCount() + 1 ;
								stats.get(contador).setCount(finalCount);		
							}							
						} else if (select.equals("assists")) {
							if (players.get(cont).getAssists() >= math) {
								//quantas vezes ele fez X pontos
								finalCount = stats.get(contador).getCount() + 1 ;
								stats.get(contador).setCount(finalCount);		
							}							
						} else if (select.equals("rebounds")) {
							if (players.get(cont).getRebounds() >= math) {
								//quantas vezes ele fez X pontos
								finalCount = stats.get(contador).getCount() + 1 ;
								stats.get(contador).setCount(finalCount);		
							}							
						} else if (select.equals("threes")) {
							if (players.get(cont).getThrees() >= math) {
								//quantas vezes ele fez X pontos
								finalCount = stats.get(contador).getCount() + 1 ;
								stats.get(contador).setCount(finalCount);		
							}							
						} else if (select.equals("steals")) {
							if (players.get(cont).getSteals() >= math) {
								//quantas vezes ele fez X pontos
								finalCount = stats.get(contador).getCount() + 1 ;
								stats.get(contador).setCount(finalCount);		
							}
						} else if (select.equals("blocks")) {
							if (players.get(cont).getBlocks() >= math) {
								//quantas vezes ele fez X pontos
								finalCount = stats.get(contador).getCount() + 1 ;
								stats.get(contador).setCount(finalCount);		
							}							
						} else if (select.equals("turnovers")) {
							if (players.get(cont).getTurnovers() >= math) {
								//quantas vezes ele fez X pontos
								finalCount = stats.get(contador).getCount() + 1 ;
								stats.get(contador).setCount(finalCount);		
							}							
						}							
					} else if (range.equals("ten")) {
						if (totalGames >= 10) {
							int count = 1;
							int value = 1;
							stats.get(contador).setCount(0);
							while (count <= 10) {
								if (select.equals("points")) {
									int pointer = playerGames.size() - value;
									if (playerGames.get(pointer).getPoints() >= math) {
										finalCount = stats.get(contador).getCount() + 1;
										stats.get(contador).setCount(finalCount);
									}
									count++;
									value++;
								} else if (select.equals("assists")) {
									int pointer = playerGames.size() - value;
									if (playerGames.get(pointer).getAssists() >= math) {
										finalCount = stats.get(contador).getCount() + 1;
										stats.get(contador).setCount(finalCount);
									}
									count++;
									value++;										
								} else if (select.equals("rebounds")) {
									int pointer = playerGames.size() - value;
									if (playerGames.get(pointer).getRebounds() >= math) {
										finalCount = stats.get(contador).getCount() + 1;
										stats.get(contador).setCount(finalCount);
									}
									count++;
									value++;										
								} else if (select.equals("threes")) {
									int pointer = playerGames.size() - value;
									if (playerGames.get(pointer).getThrees() >= math) {
										finalCount = stats.get(contador).getCount() + 1;
										stats.get(contador).setCount(finalCount);
									}
									count++;
									value++;										
								} else if (select.equals("steals")) {
									int pointer = playerGames.size() - value;
									if (playerGames.get(pointer).getSteals() >= math) {
										finalCount = stats.get(contador).getCount() + 1;
										stats.get(contador).setCount(finalCount);
									}
									count++;
									value++;										
								} else if (select.equals("blocks")) {
									int pointer = playerGames.size() - value;
									if (playerGames.get(pointer).getBlocks() >= math) {
										finalCount = stats.get(contador).getCount() + 1;
										stats.get(contador).setCount(finalCount);
									}
									count++;
									value++;										
								} else if (select.equals("turnovers")) {
									int pointer = playerGames.size() - value;
									if (playerGames.get(pointer).getTurnovers() >= math) {
										finalCount = stats.get(contador).getCount() + 1;
										stats.get(contador).setCount(finalCount);
									}
									count++;
									value++;										
								}
							}
						}
				} else if (range.equals("five")) {
					if (totalGames >= 5) {
						int count = 1;
						int value = 1;
						stats.get(contador).setCount(0);
						while (count <= 5) {
							if (select.equals("points")) {
								int pointer = playerGames.size() - value;
								if (playerGames.get(pointer).getPoints() >= math) {
									finalCount = stats.get(contador).getCount() + 1;
									stats.get(contador).setCount(finalCount);
								}
								count++;
								value++;
							} else if (select.equals("assists")) {
								int pointer = playerGames.size() - value;
								if (playerGames.get(pointer).getAssists() >= math) {
									finalCount = stats.get(contador).getCount() + 1;
									stats.get(contador).setCount(finalCount);
								}
								count++;
								value++;										
							} else if (select.equals("rebounds")) {
								int pointer = playerGames.size() - value;
								if (playerGames.get(pointer).getRebounds() >= math) {
									finalCount = stats.get(contador).getCount() + 1;
									stats.get(contador).setCount(finalCount);
								}
								count++;
								value++;										
							} else if (select.equals("threes")) {
								int pointer = playerGames.size() - value;
								if (playerGames.get(pointer).getThrees() >= math) {
									finalCount = stats.get(contador).getCount() + 1;
									stats.get(contador).setCount(finalCount);
								}
								count++;
								value++;										
							} else if (select.equals("steals")) {
								int pointer = playerGames.size() - value;
								if (playerGames.get(pointer).getSteals() >= math) {
									finalCount = stats.get(contador).getCount() + 1;
									stats.get(contador).setCount(finalCount);
								}
								count++;
								value++;										
							} else if (select.equals("blocks")) {
								int pointer = playerGames.size() - value;
								if (playerGames.get(pointer).getBlocks() >= math) {
									finalCount = stats.get(contador).getCount() + 1;
									stats.get(contador).setCount(finalCount);
								}
								count++;
								value++;										
							} else if (select.equals("turnovers")) {
								int pointer = playerGames.size() - value;
								if (playerGames.get(pointer).getTurnovers() >= math) {
									finalCount = stats.get(contador).getCount() + 1;
									stats.get(contador).setCount(finalCount);
								}
								count++;
								value++;										
							}
						}
					}
			}
				//porcentagem de vezes que ele fex X pontos
				int conta = 0;
				if (range.equals("ten")) {
					 conta = 10;
				} else if (range.equals("all")) {
					conta = totalGames;
				} else if (range.equals("five")) {
					conta = 5;
				}
				if (math != 0) {
					DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");
					decimalFormat.setRoundingMode(RoundingMode.DOWN);
					float percent = (float) ((stats.get(contador).getCount() * 100) / conta);
					String overP = Float. toString(percent) + " %";
					stats.get(contador).setOver(overP);

					float under = (float) (100 - percent);
					String underP = Float. toString(under) + " %";
					stats.get(contador).setUnder(underP);

					float overOdd = (float) (100 / percent);

					stats.get(contador).setOdds_over(decimalFormat.format(overOdd));

					float underOdd = (float) (100 / under);

					stats.get(contador).setOdds_under(decimalFormat.format(underOdd));
				}
				}

			}
			
		}
		
	
		
		
		model.addAttribute("players", squad);

		model.addAttribute("stats", stats);
		
		
		
		return "players/index";
	}
	
	public boolean verifyName(String name, ArrayList<Player> stats, boolean result) {
		 
		for (int contador = 0; contador <= (stats.size() - 1); contador++) {
			if(stats.get(contador).getName().equals(name)) {
				result = true;
			}			
		}
		return result;
		
	}

}
