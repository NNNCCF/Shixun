import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Scanner;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Day0 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String question = "今天星期几？请输入数字1-7：";
        String answer;
        System.out.println(question);
        answer = scanner.nextLine();
        switch (answer) {
            case "1":
                System.out.println("今天是周一!");
                break;
            case "2":
                System.out.println("今天是周二!");
                break;
            case "3":
                System.out.println("今天是周三!");
                break;
            case "4":
                System.out.println("今天是周四!");
                break;
            case "5":
                System.out.println("今天是周五!");
                break;
            case "6":
                System.out.println("今天是周六!");
                break;
            case "7":
                System.out.println("今天是周日!");
                break;
            default:
                System.out.println("输入有误，请输入1到7");
                break;
        }

        LocalDate today = LocalDate.now();
        DayOfWeek dayOfWeek = today.getDayOfWeek();
        String actualDay;

        switch (dayOfWeek) {
            case MONDAY:
                actualDay = "周一";
                break;
            case TUESDAY:
                actualDay = "周二";
                break;
            case WEDNESDAY:
                actualDay = "周三";
                break;
            case THURSDAY:
                actualDay = "周四";
                break;
            case FRIDAY:
                actualDay = "周五";
                break;
            case SATURDAY:
                actualDay = "周六";
                break;
            case SUNDAY:
                actualDay = "周日";
                break;
            default:
                actualDay = "未知";
                break;
        }

        System.out.println("实际今天是" + actualDay + "。");
    }
}
