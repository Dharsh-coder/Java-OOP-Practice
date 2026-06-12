package inheritance;
class Game{
    public void launchGame(){
        System.out.println("BattleRoyal is Launched..!");
    }
}
class ActionGame extends Game{
    public void selectWeapon(){
        System.out.println("Select your weapon... Quick!!");
    }
}
class BattleRoyal extends ActionGame{
    public void startMatch(){
        System.out.println("Run Run ATTACK!!!");
    }
}
public class Play {
    public static void main(String[] args) {
        BattleRoyal p1 = new BattleRoyal();
        p1.launchGame();
        p1.selectWeapon();
        p1.startMatch();
    }
}
