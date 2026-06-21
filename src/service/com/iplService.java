package service.com;

import java.util.List;

import dao.com.iplDao;
import entity.com.player;

public class iplService {

	private iplDao ipldao = new iplDao();

	public List<player> getAllPlayers() throws ClassNotFoundException {

		List<player> ipl_db = ipldao.getAllPlayer();

		return ipl_db;
	}
}