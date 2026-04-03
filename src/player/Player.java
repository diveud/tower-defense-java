package player;

public class Player {

    private static final int DEFAULT_MONEY = 2500;
    private static final int DEFAULT_LIVES = 20;

    private int money;
    private int lives;

    public Player(){
        this.money = DEFAULT_MONEY;
        this.lives = DEFAULT_LIVES;
    }

    public Player(int startingMoney, int startingLives){
        this.money = startingMoney;
        this.lives = startingLives;
    }

}
