import java.util.*;

public class HangmanModel {
    private static final String[] WORDS = {
        "ПРОГРАММА", "КОМПЬЮТЕР", "АЛГОРИТМ", "ИНКАПСУЛЯЦИЯ",
        "ПОЛИМОРФИЗМ", "НАСЛЕДОВАНИЕ", "БИБЛИОТЕКА", "ПЕРЕМЕННАЯ",
        "КЛАВИАТУРА", "МОНИТОР", "КОЛЛЕДЖ", "ЛАМА"
    };

    private static final int MAX_ERRORS = 6;

    private String secretWord;
    private Set<Character> guessedLetters;
    private Set<Character> wrongLetters;
    private int errors;
    private final Random random;

    public HangmanModel() {
        this.random = new Random();
        reset();
    }

    public void reset() {
        secretWord = WORDS[random.nextInt(WORDS.length)];
        guessedLetters = new HashSet<>();
        wrongLetters = new LinkedHashSet<>();
        errors = 0;
    }

    public void guess(char rawChar) throws InvalidGuessException {
        if (isWon() || isLost()) {
            throw new InvalidGuessException("Игра завершена! Нажмите «Новая игра».");
        }

        char ch = Character.toUpperCase(rawChar);
        if (ch == 'Ё') {
            ch = 'Е';
        }

        if (!isRussianLetter(ch)) {
            throw new InvalidGuessException("Введите одну русскую букву (от А до Я)!");
        }

        if (guessedLetters.contains(ch) || wrongLetters.contains(ch)) {
            throw new InvalidGuessException("Буква «" + ch + "» уже была введена ранее!");
        }

        String normalizedSecret = secretWord.replace('Ё', 'Е');
        if (normalizedSecret.indexOf(ch) >= 0) {
            guessedLetters.add(ch);
        } else {
            wrongLetters.add(ch);
            errors++;
        }
    }

    private boolean isRussianLetter(char ch) {
        return (ch >= 'А' && ch <= 'Я') || ch == 'Ё';
    }

    public String getMaskedWord() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < secretWord.length(); i++) {
            char orig = secretWord.charAt(i);
            char norm = (orig == 'Ё') ? 'Е' : orig;
            if (guessedLetters.contains(norm)) {
                sb.append(orig);
            } else {
                sb.append('_');
            }
            if (i < secretWord.length() - 1) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public int getErrors() {
        return errors;
    }

    public int getMaxErrors() {
        return MAX_ERRORS;
    }

    public String getWrongLettersString() {
        if (wrongLetters.isEmpty()) {
            return "нет";
        }
        List<String> list = new ArrayList<>();
        for (Character c : wrongLetters) {
            list.add(String.valueOf(c));
        }
        return String.join(", ", list);
    }

    public boolean isWon() {
        for (int i = 0; i < secretWord.length(); i++) {
            char norm = (secretWord.charAt(i) == 'Ё') ? 'Е' : secretWord.charAt(i);
            if (!guessedLetters.contains(norm)) {
                return false;
            }
        }
        return true;
    }

    public boolean isLost() {
        return errors > MAX_ERRORS;
    }

    public String getSecretWord() {
        return secretWord;
    }
}
