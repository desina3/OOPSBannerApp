public class OOPSUC7 {
    static class CharacterPatternMap {

        private char character;
        private String[] pattern;

        // Constructor
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        // Getter for character
        public char getCharacter() {
            return character;
        }

        // Getter for pattern
        public String[] getPattern() {
            return pattern;
        }
    }

    // Utility method for O
    public static CharacterPatternMap createO() {
        String[] pattern = {
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        };
        return new CharacterPatternMap('O', pattern);
    }

    // Utility method for P
    public static CharacterPatternMap createP() {
        String[] pattern = {
                " ****** ",
                "*     *",
                "*     *",
                " ****** ",
                "*       ",
                "*       ",
                "*       "
        };
        return new CharacterPatternMap('P', pattern);
    }

    // Utility method for S
    public static CharacterPatternMap createS() {
        String[] pattern = {
                " ***** ",
                "*      ",
                "*      ",
                " ***** ",
                "      *",
                "      *",
                " ***** "
        };
        return new CharacterPatternMap('S', pattern);
    }

    public static void main(String[] args) {

        CharacterPatternMap o = createO();
        CharacterPatternMap p = createP();
        CharacterPatternMap s = createS();

        String[] oPattern = o.getPattern();
        String[] pPattern = p.getPattern();
        String[] sPattern = s.getPattern();

        for (int i = 0; i < 7; i++) {

            StringBuilder line = new StringBuilder();

            line.append(oPattern[i]).append("  ");
            line.append(oPattern[i]).append("  ");
            line.append(pPattern[i]).append("  ");
            line.append(sPattern[i]);

            System.out.println(line);
        }
    }

}
