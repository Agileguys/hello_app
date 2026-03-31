public class HelloApp {
    public static void main(String[] args) {
        StringBuilder nameBuilder = new StringBuilder();

        for (String name : args) {
            nameBuilder.append(name).append(", ");
        }

        String name = nameBuilder.toString();

        if (nameBuilder.length() > 0) {
            name = nameBuilder.substring(0, nameBuilder.length() - 2);
        }

        if (name.isEmpty()) {
            name = "World";
        }

        System.out.println("Hello, " + name + "!");
    }
}