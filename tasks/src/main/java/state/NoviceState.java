package state;

public class NoviceState extends CharacterState {
    private static final int XP_TO_NEXT = 50;

    public NoviceState(GameCharacter character) {
        super(character);
    }

    @Override
    public String getLevelName() {
        return "Novice";
    }

    @Override
    public void action() {
        String[] options = {"Train", "Meditate (not available)", "Fight (not available)"};
        switch (getCharacter().readUserChoice(options)) {
            case 1: train(); break;
            default: System.out.println("That action is not available at this level.");
        }
    }

    @Override
    public void train() {
        GameCharacter c = getCharacter();
        System.out.println("Training as a Novice. +10 XP");
        c.addExperiencePoints(10);
        if (c.getExperiencePoints() >= XP_TO_NEXT) {
            System.out.println("You advanced to Intermediate!");
            c.changeState(new IntermediateState(c));
        }
    }
}
