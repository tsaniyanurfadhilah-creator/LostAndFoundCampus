package model;
import data.LostFoundData;
import view.Dashboard;
import view.MainFrame;
public abstract class Account {
    private String username;
    private String password;
    private String name;

    public Account(String username, String password, String name) {
        this.username = username;
        this.password = password;
        this.name = name;
    }

    public boolean checkPassword(String input) {
        return password.equals(input);
    }

    public String getUsername() { return username; }
    public String getName()     { return name; }

    public abstract boolean canSeeFullDetail(Item item);

    public abstract String getRoleLabel();
    public abstract Dashboard createDashboard(MainFrame frame, LostFoundData data);
}
