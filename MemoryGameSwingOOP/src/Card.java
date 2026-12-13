public class Card {
    private final int id;
    private final String imageName;
    private boolean faceUp;
    private boolean matched;

    public Card(int id, String imageName) {
        this.id = id;
        this.imageName = imageName;
        this.faceUp = false;
        this.matched = false;
    }

    public int getId() {
        return id;
    }

    public String getImageName() {
        return imageName;
    }

    public boolean isFaceUp() {
        return faceUp;
    }

    public void setFaceUp(boolean faceUp) {
        this.faceUp = faceUp;
    }

    public boolean isMatched() {
        return matched;
    }

    public void setMatched(boolean matched) {
        this.matched = matched;
    }

    public boolean matches(Card other) {
        return other != null && this.id == other.id;
    }
}
