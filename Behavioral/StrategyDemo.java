interface AIStrategy {
    void execute();
}

class AggressiveStrategy implements AIStrategy {
    public void execute() {
        System.out.println("Character attacks aggressively!");
    }
}

class DefensiveStrategy implements AIStrategy {
    public void execute() {
        System.out.println("Character defends cautiously!");
    }
}

class StealthStrategy implements AIStrategy {
    public void execute() {
        System.out.println("Character sneaks silently!");
    }
}

class GameCharacter {
    private AIStrategy strategy;

    public void setStrategy(AIStrategy strategy) {
        this.strategy = strategy;
    }

    public void performAction() {
        strategy.execute();
    }
}

public class StrategyDemo {
    public static void main(String[] args) {
        GameCharacter character = new GameCharacter();

        character.setStrategy(new AggressiveStrategy());
        character.performAction();

        character.setStrategy(new DefensiveStrategy());
        character.performAction();

        character.setStrategy(new StealthStrategy());
        character.performAction();
    }
}
