package NonLinar;

public class Strings {

    public static String[] splitIntoParts(String input, int parts) {
        int length = input.length();
        String[] result = new String[parts];

        int baseSize = length / parts;   
        int remainder = length % parts;  

        int start = 0;
        for (int i = 0; i < parts; i++) {
            int partSize = baseSize + (i < remainder ? 1 : 0);
            result[i] = input.substring(start, start + partSize);
            start += partSize;
        }
        return result;
    }

    public static void main(String[] args) {
        String str = "karthikeyan";
        String[] parts = splitIntoParts(str, 3);

        for (String part : parts) {
            System.out.println(part);
        }
    }
}
