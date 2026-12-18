/**
 * @Time :20240519
 * @名字 :Mike
 */
public class DebugDemo {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        int sum = add (a, b);
        System.out.println ("求和结果：" + sum);

        for (int i = 1; i <= 5; i++) {
            System.out.println ("i 的值 = " + i);
        }
    }
    public static int add(int x, int y) {
        int temp = x + y;
        return temp;
    }
}


