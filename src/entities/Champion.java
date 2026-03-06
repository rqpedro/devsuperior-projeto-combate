package entities;

public class Champion {
    private String name;
    private int life;
    private int attack;
    private int armor;

    // Construtor
    public Champion(String name, int life, int attack, int armor) {
        this.name = name;
        this.life = life;
        this.attack = attack;
        this.armor = armor;
    }

    // Getter e Setter


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLife() {
        return life;
    }

    public void setLife(int life) {
        this.life = life;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getArmor() {
        return armor;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }

    // Métodos
    public int takeDamage(Champion other) {
        int damage = other.getAttack() - this.getArmor();
        if (damage <= 0) {
            damage = 1;
        }
        this.setLife(this.getLife() - damage);
        return getLife();
    }

    @Override
    public String toString() {

        String resultLife;
        if (this.getLife() <= 0) {
            resultLife = "0 de vida (morreu)";
        } else {
            resultLife = "" + this.getLife();
        }

        return this.getName() + ": " + resultLife + " de vida";
    }

}
