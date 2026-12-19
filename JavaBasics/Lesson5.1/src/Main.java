public class Main {

    public static void main(String[] args) {
        // pe one use Container with String and int

        Container<String> stringC = new Container<>("Hmmm coffee <3");
        System.out.println(stringC.getValue());
        stringC.replaceValue("another string");
        System.out.println(stringC.getValue());

        Container<Integer> intergerC = new Container<>(123);
        System.out.println(intergerC.getValue());
        intergerC.replaceValue(456);
        System.out.println(intergerC.getValue());

        // pe two use KeyValue with long, string and string, int

        KeyValue<Long, String> kvLS = new KeyValue<>(500_00L, "Hello");

        KeyValue<String, Integer> kvSI = new KeyValue<>("some_key", 1);

        // pe three use choose with String and Integer

        System.out.println(choose("Hello", "Java", true));
        System.out.println(choose("Hello", "Java", false));
        System.out.println(choose(1,2, true));
        System.out.println(choose(1, 2, false));
    }


    static <T> T choose(T first, T second, boolean chooseSecond) {
        if(chooseSecond) {
            return second;
        } else {
            return first;
        }
    }
}
