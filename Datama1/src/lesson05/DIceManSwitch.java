package lesson05;

public class DIceManSwitch {

    static void myday(){
        int actions = 0;

        loop: while (actions<6){
            int todaysDice = Dice.rollDice();
            switch (todaysDice){
                case 1:
                    actions++;
                    System.out.println("DiceMan ate breakfast.");
                    continue;
                case 2:
                    actions++;
                    System.out.println("DiceMan studied something boring.");
                    continue;
                case 3:
                    actions++;
                    System.out.println("DiceMan went swimming.");
                    continue;
                case 4:
                    actions++;
                    System.out.println("DiceMan went fishing.");
                    continue;
                case 5:
                    actions++;
                    System.out.println("DiceMan called his mom.");
                    continue;
                case 6:
                    actions++;
                    System.out.println("DiceMan went to bed.");
                    break loop;

            }
        }
        System.out.println("DiceManSwitch did " + actions + " things today.");
    }
}
