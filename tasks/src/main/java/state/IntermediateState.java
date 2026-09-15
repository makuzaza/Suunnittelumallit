package state;

public class IntermediateState extends CharacterState {
    private static final int XP_TO_NEXT = 150;

    public IntermediateState(GameCharacter character) {
        super(character);
    }

    @Override
    public String getLevelName() {
        return "Intermediate";
    }

    @Override
    public void action() {
        String[] options = {"Train", "Meditate", "Fight (not available)"};
        switch (getCharacter().readUserChoice(options)) {
            case 1: train(); break;
            case 2: meditate(); break;
            default: System.out.println("That action is not available at this level.");
        }
    }

    @Override
    public void train() {
        GameCharacter c = getCharacter();
        System.out.println("Training as an Intermediate. +15 XP");
        c.addExperiencePoints(15);
        if (c.getExperiencePoints() >= XP_TO_NEXT) {
            System.out.println("You advanced to Expert!");
            c.changeState(new ExpertState(c));
        }
    }

    @Override
    public void meditate() {
        GameCharacter c = getCharacter();
        System.out.println("Meditating as an Intermediate. +20 HP");
        c.addHealthPoints(20);
    }
}
