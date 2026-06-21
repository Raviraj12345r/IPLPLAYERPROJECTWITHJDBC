package controller.com;

import java.util.List;

import entity.com.player;
import service.com.iplService;

public class iplController {

	public static void main(String[] args) throws ClassNotFoundException {

		iplService service = new iplService();

		List<player> allPlayer = service.getAllPlayers();

		allPlayer.forEach(p -> System.out.println("Jersey No: " + p.getJn() + ",  || Name: " + p.getpname()
				+ ",  || Runs: " + p.getRuns() + ",  || Wickets: " + p.getWicket() + ",  || Team: " + p.getTname()
				+ ",  ||  Wins: " + p.getWin()));
	}
}