//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Sign This = new Sign("Everything on sale, please come in", 15);
        System.out.println(This.getLines());
        This = new Sign("Everything on sale, please come in", 17);
        System.out.println(This.getLines());
        This = new Sign("Everything on sale, please come in", 40);
        System.out.println(This.getLines());
    }
}