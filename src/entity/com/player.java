package entity.com;

public class player {

    private int jn;
    private String pname;
    private int runs;
    private int wicket;
    private String tname;
    private int win;

    public player() {
    }

    public player(int jn, String pname, int runs, int wicket,
                  String tname, int win) {
        this.jn = jn;
        this.pname = pname;
        this.runs = runs;
        this.wicket = wicket;
        this.tname = tname;
        this.win = win;
    }

    public String getpname() {
        return pname;
    }

    public int getJn() {
        return jn;
    }

    public int getRuns() {
        return runs;
    }

    public int getWicket() {
        return wicket;
    }

    public String getTname() {
        return tname;
    }

    public int getWin() {
        return win;
    }
}