package methodOverriding;
class StreamingService{
    void playContent(){
        System.out.println("Content is playing");
    }
}
class MusicStreaming extends StreamingService{
    @Override
    void playContent(){
        System.out.println("Dandelion music is Playing");
    }
}
public class Streaming {
    public static void main(String[] args) {
        MusicStreaming s1 = new MusicStreaming();
        s1.playContent();
    }
    
}
