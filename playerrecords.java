class playerrecords {
    public int playerid;
    public String playername;
    public int playerscore;
    public int level;

    public playerrecords(int playerid, String playername, int playerscore, int level) {
        this.playerid = playerid;
        this.playername = playername;
        this.playerscore = playerscore;
        this.level = level;
    }

    public void display() {
        System.out.println("ID: " + playerid + " | Name: " + playername +
                " | Score: " + playerscore + " | Level: " + level);
    }
}