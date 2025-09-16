import java.util.ArrayList;

public class Operators {
    public static void main(String[] args) {
        System.out.println('a'+'b');
        System.out.println('a'+3);
        System.out.println("a"+1);
        System.out.println("a"+"b");
        System.out.println((char)('a'+1));
        System.out.println("deepika"+new ArrayList<>());
//        System.out.println(new Integer(45)+ new ArrayList<>()); this can be not used
        System.out.println(new Integer(45)+""+ new ArrayList<>());

    }
}
