import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MemoryGameModel {
    public static final int GRID_SIZE = 4;
    public static final int TOTAL_PAIRS = (GRID_SIZE * GRID_SIZE) / 2;

    private static final String[] IMAGE_FILES = {
        "img1.png", "img2.png", "img3.png", "img4.png",
        "img5.png", "img6.png", "img7.png", "img8.png"
    };

    private final List<Card> cards;
    private Card firstSelected;
    private Card secondSelected;
    private int moves;
    private int matchedPairs;
    private boolean busy;
    private long startTimeMillis;
    private int elapsedSeconds;

    public MemoryGameModel() {
        this.cards = new ArrayList<>();
        resetGame();
    }

    public void resetGame() {
        cards.clear();
        for (int i = 0; i < TOTAL_PAIRS; i++) {
            String imgName = IMAGE_FILES[i];
            cards.add(new Card(i, imgName));
            cards.add(new Card(i, imgName));
        }
        Collections.shuffle(cards);

        firstSelected = null;
        secondSelected = null;
        moves = 0;
        matchedPairs = 0;
        busy = false;
        startTimeMillis = System.currentTimeMillis();
        elapsedSeconds = 0;
    }

    // Возвращает:
    // 0 - клик проигнорирован
    // 1 - открыта первая карточка
    // 2 - открыта вторая карточка и пара совпала
    // 3 - открыта вторая карточка и пара НЕ совпала (нужна пауза и закрытие)
    public int selectCard(int index) {
        if (busy || index < 0 || index >= cards.size()) {
            return 0;
        }
        Card clicked = cards.get(index);
        if (clicked.isFaceUp() || clicked.isMatched()) {
            return 0;
        }

        clicked.setFaceUp(true);

        if (firstSelected == null) {
            firstSelected = clicked;
            return 1;
        } else {
            secondSelected = clicked;
            moves++;

            if (firstSelected.matches(secondSelected)) {
                firstSelected.setMatched(true);
                secondSelected.setMatched(true);
                matchedPairs++;
                firstSelected = null;
                secondSelected = null;
                return 2;
            } else {
                busy = true;
                return 3;
            }
        }
    }

    public void hideMismatchedCards() {
        if (firstSelected != null) {
            firstSelected.setFaceUp(false);
        }
        if (secondSelected != null) {
            secondSelected.setFaceUp(false);
        }
        firstSelected = null;
        secondSelected = null;
        busy = false;
    }

    public void updateElapsedTime() {
        if (!isGameWon()) {
            elapsedSeconds = (int) ((System.currentTimeMillis() - startTimeMillis) / 1000);
        }
    }

    public Card getCard(int index) {
        return cards.get(index);
    }

    public int getTotalCards() {
        return cards.size();
    }

    public int getMoves() {
        return moves;
    }

    public int getMatchedPairs() {
        return matchedPairs;
    }

    public boolean isBusy() {
        return busy;
    }

    public boolean isGameWon() {
        return matchedPairs == TOTAL_PAIRS;
    }

    public int getElapsedSeconds() {
        return elapsedSeconds;
    }
}
