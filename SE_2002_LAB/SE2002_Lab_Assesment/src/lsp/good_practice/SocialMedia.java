public abstract class SocialMedia {
    public abstract void chat();
}

interface IStoryShareable {
    void postStory();
}

class Instagram extends SocialMedia implements IStoryShareable {
    @Override
    public void chat() { 
        System.out.println("Instagram üzerinden mesajlaşıldı."); 
    }

    @Override
    public void postStory() { 
        System.out.println("Instagram story paylaşıldı!"); 
    }
}

class WhatsApp extends SocialMedia {
    @Override
    public void chat() { 
        System.out.println("WhatsApp üzerinden mesajlaşıldı."); 
    }
}