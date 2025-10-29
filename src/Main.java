//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

                String string = "Это будет анализ кода." +
                        "Он точно пригодится - 100 %.";

                System.out.println("Количество цифр в строке : " + countDigits(string));
                System.out.println("Количество букв в строке : " + countLetters(string));
                System.out.println("Количество пробелов в строке : " + countSpaces(string));
            }
            //метод возвращает количество цифр в переданной строке
            public static int countDigits(String string) {
                if (string == null) return 0;
                int count = 0;
                for (char c : string.toCharArray()) {
                    if (Character.isDigit(c)) {
                        count++;
                    }
                }
                return count;
            }
            // метод возвращает количество букв в переданной строке.
            public static int countLetters(String string) {
                if(string == null) return 0;
                int count=0;
                for(char c: string.toCharArray()){
                    if(Character.isLetter(c)){
                        count++;
                    }
                }

                return count;
            }

            // метод возвращает количество пробелов в переданной строк
            public static int countSpaces(String string) {
                if (string == null) return 0;
                int count = 0;
                for (char c : string.toCharArray()) {
                    if (Character.isWhitespace(c)) {
                        count++;
                    }
                }
                return count;
            }
        }

