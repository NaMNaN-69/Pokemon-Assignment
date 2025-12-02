public abstract class Pokemon {
    private int health;
    private int fullHealth;
    private int dmg;
    private int star;
    private String name;
    private boolean isFaint;
    private boolean isCaught;

    public Pokemon(int star, int health, int dmg, String name) {
        this.star = star;
        this.health = health;
        this.fullHealth = health;
        this.dmg = dmg;
        this.name = name;
        this.isFaint = false;
    }

    //================== PUBLIC METHODS ====================//

    public int GetHealth() {
        return health;
    }

    public void SetHealth(int health) {
        this.health = health;
    }

    public int GetFullHealth() {
        return fullHealth;
    }

    public void SetFullHealth(int fullHealth) {
        this.fullHealth = fullHealth;
    }

    public int GetDmg() {
        return dmg;
    }

    public String GetName() {
        return name;
    }

    public int GetStar() {
        return star;
    }

    public void SetIsFaint(boolean val){
        this.isFaint = val;
    }
    public boolean GetIsFaint() {
        return isFaint;
    }

    public boolean IsCaught() {
        return isCaught;
    }

    public void SetCaught(boolean caught) {
        this.isCaught = caught;
    }

    public abstract String GetElementName();

    public abstract int PokemonEffect(Pokemon pokemon);

}
