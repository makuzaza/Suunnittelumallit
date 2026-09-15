package state;

public abstract class CharacterState {
    private GameCharacter character;

    public CharacterState(GameCharacter character) {
        this.character = character;
    }

    public GameCharacter getCharacter() {
        return character;
    }

    public abstract String getLevelName();
    public abstract void action();

    public void train() {
        System.out.println("Training is not available at your current level.");
    }

    public void meditate() {
        System.out.println("Meditation is not available at your current level.");
    }

    public void fight() {
        System.out.println("Fighting is not available at your current level.");
    }
}
