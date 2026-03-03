package domain;

public class Mission {
    private String name;
    private int difficuty;

    public Mission(String name, int difficuty) {
        this.name = name;
        this.difficuty = difficuty;
    }

    public String getName() {
        return name;
    }

    public int getDifficuty() {
        return difficuty;
    }
}
