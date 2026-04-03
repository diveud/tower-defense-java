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

    public boolean canAfford(int cost){
        return this.money >= cost;
    }

    public boolean spendMoney(int amount){
        if (this.canAfford(amount)){
            this.money -= amount;
            return true;
        }
        return false;

    }

    public void addMoney(int amount){
        this.money += amount;
    }

    public void loseLife(){
        this.lives -= 1;
        if (this.lives < 0){
            this.lives = 0;
        }
    }

    public boolean isDead(){
        return this.lives == 0;
    }

    public int getLives() {
        return this.lives;
    }

    public int getMoney() {
        return this.money;
    }

    public String toString() {
        return "Player{" + "money=" + money + ", lives=" + lives + '}';
    }
}
