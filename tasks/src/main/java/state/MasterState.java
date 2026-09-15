package state;

public class MasterState extends CharacterState {

    public MasterState(GameCharacter character) {
        super(character);
    }

    @Override
    public String getLevelName() {
        return "Master";
    }

    @Override
    public void action() {
        System.out.println("\nYou have reached the MASTER level! Your journey is complete.");
        System.out.println("Congratulations, " + getCharacter().getName() + "!");
        System.exit(0);
    }
}
