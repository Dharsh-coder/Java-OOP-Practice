package interfaces;
interface Camera {
    void takePhoto();    
}
interface MusicPlayer {
    void playMusic();    
}
class SmartPhone implements Camera, MusicPlayer{
    @Override
    public void takePhoto(){
        System.out.println("Photo Captured");
    }
    public void playMusic(){
        System.out.println("Music Playing");
    }
}
public class Phone {
    public static void main(String[] args) {
        SmartPhone p1 = new SmartPhone();
        p1.takePhoto();
        p1.playMusic();
    }
}
