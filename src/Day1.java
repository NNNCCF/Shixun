import java.util.ArrayList;
import java.util.Scanner;

public class Day1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        System.out.println("请输入班级中学生的姓名：");

        while (true) {
            String name = sc.nextLine();

            if (name.equals("结束")) {
                System.out.println("通道已关闭");
                break;
            }

            list.add(name);
            System.out.println("请继续，如若结束，请输入“结束”");
        }

        if (list.size() == 0) {
            System.out.println("还未输入学生姓名！");
        } else {
            System.out.println("班级名单：" + list);
        }

        sc.close();
    }
}