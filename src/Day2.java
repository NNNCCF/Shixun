import java.util.Scanner;

public class Day2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 输入QQ
        System.out.print("请输入QQ号码：");
        String qq = sc.nextLine();

        if (checkQQ(qq)) {
            System.out.println("QQ号码格式正确");
        } else {
            System.out.println("QQ号码格式错误");
        }

        // 输入Email
        System.out.print("请输入Email地址：");
        String email = sc.nextLine();

        if (checkEmail(email)) {
            System.out.println("Email地址格式正确");
        } else {
            System.out.println("Email地址格式错误");
        }
    }

    // 验证QQ
    public static boolean checkQQ(String qq) {
        // 1. 必须是5-12位数字
        // 2. 0不能开头
        return qq.matches("[1-9][0-9]{4,11}");
    }

    // 验证Email
    public static boolean checkEmail(String email) {
        // 必须包含且只能有一个@
        int atIndex = email.indexOf("@");
        int lastAtIndex = email.lastIndexOf("@");

        if (atIndex == -1 || atIndex != lastAtIndex) {
            return false;
        }

        // 必须包含.
        int dotIndex = email.lastIndexOf(".");

        // @必须在.之前
        if (dotIndex == -1 || atIndex > dotIndex) {
            return false;
        }

        // 简单补充：@前面、@和.之间、.后面都要有内容
        if (atIndex == 0 || dotIndex == atIndex + 1 || dotIndex == email.length() - 1) {
            return false;
        }

        return true;
    }
}