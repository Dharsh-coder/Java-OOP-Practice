package methodOverloading;
class MusicPlayer {
    void play(){
        System.out.println("Music is playing..!");
    }
    void play(String songName){
        System.out.println(songName+" is Playing..!");
    }
}
public class Music{
    public static void main(String[] args) {
        MusicPlayer s1 = new MusicPlayer();
        s1.play();
        s1.play("Dandelion");
    }
}
