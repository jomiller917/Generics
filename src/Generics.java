public class Generics {
    public static void main(String[] args) {
        testPrintArray();

    }

    private static void testPrintArray() {
        Integer [] numbers = {1, 2, 3, 4, 5};
        String [] names = {"Java", "is", "fun"};
        Double [] doubles = {1.1, 2.2, 3.3, 4.4, 5.5};
        Character [] chars = {'A', 'B', 'C', 'D', 'E'};

        Name [] name = {new Name("John", "Doe"), new Name("Jane", "Doe"), new Name("James", "Johnson")};

        // Calls the generic method
        printArray(numbers);
        printValues(names);
        printDoubleArray(doubles);
        printCharArray(chars);
        printArray(chars);
        printArray(name);

    }

    public static void printArray(Integer [] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.printf("Data [%d]: %d%n", i, data[i]);
        }
    }

    public static void printValues(String [] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.printf("Data [%d]: %s%n", i, data[i]);
        }
    }

    public static void printDoubleArray(Double [] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.printf("Data [%d]: %.2f %n", i, data[i]);
        }
    }

    public static void printCharArray(Character [] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.printf("Data [%d]: %s%n", i, data[i]);
        }
    }

    public static <E> void printArray(E[] data) {
        for (E element : data) {
            System.out.printf("Data: %s | ", element);
        }
        System.out.println();
    }

}





