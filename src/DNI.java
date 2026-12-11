public class DNI {
    private int number;
    private char letter;
    private static final char[] LETRAS = {'T', 'R', 'W', 'A', 'G', 'M', 'Y', 'F', 'P', 'D', 'X', 'B','N', 'J', 'Z', 'S', 'Q', 'V', 'H', 'L', 'C', 'K', 'E'};

    public DNI() {
        this.number = 0;
        this.letter = letterForDni(0);
    }

    public DNI(int number, char letter) {
        this.letter = letter;
        if (letterForDni(number) == letter) {
            this.number = number;
        } else {
            this.number = -Math.abs(number);
        }
    }

    public DNI(int number) {
        this.number = number;
        this.letter = letterForDni(number);
    }

    public DNI(String s) {
        String numStr = s.substring(0, s.length() - 1);
        this.number = Integer.parseInt(numStr);
        this.letter = s.charAt(s.length() - 1);

        if (letterForDni(number) != letter) {
            this.number = -Math.abs(number);
        }
    }

    public int getNumber() {
        return number;
    }

    public char getLetter() {
        return letter;
    }

    public void setNumber(int number) {
        this.number = number;
        if (letterForDni(number) != letter) {
            this.number = -Math.abs(number);
        }
    }

    public static char letterForDni(int number) {
        return LETRAS[Math.abs(number) % 23];
    }

    public static String nifForDni(int number) {
        return Math.abs(number) + "" + letterForDni(number);
    }

    public boolean correctDni() {
       return number >= 0;
    }

    @Override
    public String toString() {
        return Math.abs(number) + "" + letter;
    }

    public String toFormattedString() {
        return String.format("%,d", Math.abs(getNumber())) + "-" + getLetter();
    }
}
