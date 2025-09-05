package HjemmeOpgave05;

import lesson05.Dice;


public class DiceMan {


    static void myDay(){
        int actions = 0;
        int sleepyTimes = 0;

        while(actions<6 && sleepyTimes<3){
            int todaysDice = Dice.rollDice();

            if (todaysDice == 6){
                sleepyTimes++;
                System.out.println("DiceMan went to bed.");
            }
            if (todaysDice == 1){
                System.out.println("DiceMan ate breakfast.");
            }
            if (todaysDice == 2){
                System.out.println("DiceMan studied something boring.");
            }
            if (todaysDice == 3){
                System.out.println("DiceMan went swimming.");
            }
            if (todaysDice == 4){
                System.out.println("DiceMan went fishing.");
            }
            if (todaysDice == 5){
                System.out.println("DiceMan called his mom.");
            }

            actions++;

        }

        System.out.println("DiceMan took " + sleepyTimes + " naps");

    }

}
