package dao.com;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import java.sql.Connection;
import entity.com.player;

public class iplDao {

	private List<player> ipl_db = null;
	String path = "com.mysql.cj.jdbc.Driver";
	String url = "jdbc:mysql://localhost:3306/IPLPLAYER";
	String un = "root";
	String pwd = "root";
	Connection con = null;
	PreparedStatement pst = null;
	String query = "select * from PLAYER";
	ResultSet rs = null;

	public List<player> getAllPlayer() throws ClassNotFoundException {

		ipl_db = new ArrayList<>();
		try {
			Class.forName(path);
			con = DriverManager.getConnection(url, un, pwd);
			pst = con.prepareStatement(query);
			rs = pst.executeQuery();
			ipl_db=new ArrayList<player>();

			while (rs.next()) {
				int jn = rs.getInt(1);
				String pname = rs.getString(2);
				int runs = rs.getInt(3);
				int wickets = rs.getInt(4);
				String tname = rs.getString(5);
				int win = rs.getInt(6);
				player obj =new player(jn,pname,runs,wickets,tname,win);
				ipl_db.add(obj);

			}

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return ipl_db;
	}
}