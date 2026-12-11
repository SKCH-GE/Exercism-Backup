class Fighter {
    boolean isVulnerable() {
        return true;
    }
    int getDamagePoints(Fighter fighter) {
        return 1;
    }
}

// TODO: define the Warrior class
class Warrior extends Fighter {
    @Override
    public String toString() {
        return "Fighter is a Warrior";
    }
    @Override
    boolean isVulnerable() {
        return false;
    }
    @Override
    int getDamagePoints(Fighter fighter) {
        if (fighter.isVulnerable()) {
            return 10;
        } else return 6;
    }   
}
// TODO: define the Wizard class
class Wizard extends Fighter {
    private boolean spellPrepared = false;
    @Override
    public String toString() {
        return "Fighter is a Wizard";
    }
    void prepareSpell() {
        spellPrepared = true;
    }
    @Override
    boolean isVulnerable() {
        if (spellPrepared) {
            return false;
        }
        return true;
    }
    @Override
    int getDamagePoints(Fighter fighter) {
        if (spellPrepared) {
            return 12;
        } else return 3;
    }   
}