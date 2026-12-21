/*GitHub12-14*/
import java.util.Scanner;
public class BreakExercise02_Login_System {
    public static void main(String[] args) {
/*要求：实现一个用户登录系统——正确用户名为tt,密码是666。登录机会共有3次。（字符串内容比较用equals）
  思路：1.定义name\key\chance等关键变量（字符串String是用""来围住的……而''是给单个字符char用的）
        2.循环中！实时读取输入，而不是在循环外！*/
        Scanner myScanner = new Scanner(System.in);
        String name = "";
        String key = "";
        int chance = 3;//要求尝试登录错误一次后就减少一次chance
        int i = 1;
        for (; i <= 3; i ++) {
            System.out.println("请输入用户名：");//读取输入的代码必须在—循环里面！里面！里面！不然无法读取新的输入信息！
            name = myScanner.next();
            System.out.println("请输入与用户名对应的登录密码：");
            key = myScanner.next();
            if("tt".equals(name) && "666".equals(key)) {
                System.out.println("登录成功！稍等，页面刷新中……");
                break;
            }else {
                chance -= 1;
                System.out.println("登录失败！用户名或密码错误！请重试。剩余" + chance + "次尝试机会");
                if (chance == 0) {
                    System.out.println("尝试机会耗尽，现已拒绝您的登录访问***请等待下一次程序刷新……");
                }
            }
        }
    }
}