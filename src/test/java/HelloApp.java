public class HelloApp {
    public static void main(String[] args) {
        StringBuilder nameBuilder = new StringBuilder();
        boolean first = true;
        for (String name : args) {
            if (!first) {
                nameBuilder.append(", ");
            }
            nameBuilder.append(name);
            first = false;
        }
        String name = nameBuilder.toString();
        if (name.isEmpty()){
            System.out.println("Hello World!");
        }
        else{
        System.out.println("Hello " + name + "!");
        }
    }
}
