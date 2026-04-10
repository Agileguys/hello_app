public class HelloApp {
    public static void main(String[] args) {
        StringBuilder nameBuilder = new StringBuilder();

        String names = "World";

        if(args.length > 0) {
            names = String.join(", ", args);
        }
        nameBuilder.append("Hello, ").append(names).append("!");
        System.out.println(nameBuilder.toString());
    }
}