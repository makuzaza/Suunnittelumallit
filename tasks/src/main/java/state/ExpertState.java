package state;

public class ExpertState extends CharacterState {
    private static final int XP_TO_NEXT = 300;

    public ExpertState(GameCharacter character) {
        super(character);
    }

    @Override
    public String getLevelName() {
        return "Expert";
    }

    @Override
    public void action() {
        String[] options = {"Train", "Meditate", "Fight"};
        switch (getCharacter().readUserChoice(options)) {
            case 1: train(); break;
            case 2: meditate(); break;
            case 3: fight(); break;
            default: System.out.println("Invalid choice.");
        }
    }

    @Override
    public void train() {
        GameCharacter c = getCharacter();
        System.out.println("Expert training. +20 XP");
        c.addExperiencePoints(20);
        if (c.getExperiencePoints() >= XP_TO_NEXT) {
            System.out.println("You advanced to Master!");
            c.changeState(new MasterState(c));
        }
    }

    @Override
    public void meditate() {
        GameCharacter c = getCharacter();
        System.out.println("Expert meditation. +15 HP");
        c.addHealthPoints(15);
    }

    @Override
    public void fight() {
        GameCharacter c = getCharacter();
        System.out.println("You fight fiercely! -20 HP, +30 XP");
        c.reduceHealthPoints(20);
        c.addExperiencePoints(30);
        if (c.getExperiencePoints() >= XP_TO_NEXT) {
            System.out.println("You advanced to Master!");
            c.changeState(new MasterState(c));
        }
    }
}
