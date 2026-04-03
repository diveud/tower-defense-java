package player;

/**
 * represents the player in the tower defense game
 */
public class Player {

    // default starting money for standard game
    private static final int DEFAULT_MONEY = 2500;
    // default starting lives for a standard game
    private static final int DEFAULT_LIVES = 20;
    // the player's current amount of money
    private int money;
    // the player's current amount of lives
    private int lives;

    /**
     * creates a new player with the default starting values
     */
    public Player(){
        this.money = DEFAULT_MONEY;
        this.lives = DEFAULT_LIVES;
    }

    /**
     * creates  a new player with custom starting values
     * @param startingMoney the initial amount of money
     * @param startingLives the initial amount of lives
     */
    public Player(int startingMoney, int startingLives){
        this.money = startingMoney;
        this.lives = startingLives;
    }

    /**
     * checks if the player has enough money to affrod a specific amount
     * @param cost the amount to check
     * @return true if the player can affrod the amount, false otherwise
     */
    public boolean canAfford(int cost){
        return this.money >= cost;
    }

    /**
     * deducts the specified amount from the player's money
     * @param amount the amount to deduct
     * @return true if the money was successfully spent, false if the player couldn't afford it
     */
    public boolean spendMoney(int amount){
        if (this.canAfford(amount)){
            this.money -= amount;
            return true;
        }
        return false;

    }

    /**
     * Adds the specified amount to the player's current money.
     * @param amount the amount to add
     */
    public void addMoney(int amount){
        this.money += amount;
    }

    /**
     * Deducts one life from the player.
     * If lives drop below 0, they are kept at 0.
     */
    public void loseLife(){
        this.lives -= 1;
        if (this.lives < 0){
            this.lives = 0;
        }
    }

    /**
     * Checks if the player has run out of lives.
     * @return true if lives are exactly 0, false otherwise
     */
    public boolean isDead(){
        return this.lives == 0;
    }

    /**
     * Gets the player's current amount of lives.
     * @return the current lives
     */
    public int getLives() {
        return this.lives;
    }

    /**
     * Gets the player's current amount of money.
     * @return the current money
     */
    public int getMoney() {
        return this.money;
    }

    /**
     * Returns a string representation of the player's state.
     * * @return a string containing the player's money and lives
     */
    public String toString() {
        return "Player{" + "money=" + money + ", lives=" + lives + '}';
    }
}
