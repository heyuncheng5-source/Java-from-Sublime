/*GitHub2026-12-20PM*/
public class MazeV2 {
    public static void main(String[] args) {
        //任务1：运用二维数组的知识，利用0和1打印出一个8行7列的迷宫。
        //其中0是可走的路，1是障碍物。
        int[][] maze;
        maze = new int[8][7];
        //先把第一行和最后一行弄成1
        for (int i = 0; i < maze.length; i ++) {
            if (i == 0 || i == maze.length - 1) {
                for (int j = 0; j < maze[i].length; j ++) {
                    maze[i][j] = 1;
                }
            }//不用再填充0了，创建二维数组后早就默认里面都是0了~
        }
        //接下来把第一列和最后一列改成1
        for (int a = 0; a < maze.length; a ++) {
            maze[a][0] = 1;
            maze[a][maze[a].length - 1] = 1;
        }
        //增加一些障碍物：
        maze[3][1] = 1;
        maze[3][2] = 1;
        maze[2][2] = 1;//这里设置障碍物后就可以触发“回溯”现象了！
        //打印出这个迷宫的地图
        for (int i = 0; i < maze.length; i ++) {
            for (int j = 0; j < maze[i].length; j ++) {
                System.out.print(maze[i][j] + " ");
            }
            System.out.println();
        }
        //任务二：用递归寻路法来走出这个迷宫
        GuideUtils tool;
        tool = new GuideUtils();
        boolean res = tool.findWay(maze, 1, 1);
        System.out.println("能否逃出迷宫？调用‘findWay’工具后得出结论：" + res);
        System.out.println("逃跑路线如下：");
        for (int i = 0; i < maze.length; i ++) {
            for (int j = 0; j < maze[i].length; j ++) {
                System.out.print(maze[i][j] + " ");
            }
            System.out.println();
        }
    }
}

class GuideUtils {
    //接下来就要编写递归寻路的成员方法：
    public boolean findWay(int[][] maze, int i, int j) {
        /*已知：1是障碍物，0是可走的路。
                那就设2是正在走的路(走过的路)，3是走过但发现是死路的路
                那就可以发现：如果maze[6][5] = 2，就说明出口是走过的路了。
                那这不就意味着我们成功到了出口吗！——即到那时就可以停止递归寻路了*/
        if(maze[6][5] == 2) {//判断成功的条件是——出口被走过了
            return true;//成功走出迷宫
        } else {
            if (maze[i][j] == 0) {
                maze[i][j] = 2;//其他先不管，反正maze[i][j]是我们现在正在走的路哦！
                //来制定递归寻路的策略：先下后右再上最后左：
                if (findWay(maze, i + 1, j)) {//先向下走看看行不行
                    return true;
                } else if (findWay(maze, i, j + 1)) {//不行的话再向右走看看行不行
                    return true;
                } else if (findWay(maze, i - 1, j)) {//不行的话再向上走看看行不行
                    return true;
                } else if (findWay(maze, i , j - 1)) {//不行的话再向左走看看行不行
                    return true;
                } else {
                    maze[i][j] = 3;//死路一条，设为3
                    return false;
                }
            } else {
                return false;/*别忘了补一个返回值！只要这个成员方法不是“void”就需要为每一个路径都补上一个返回值！！！
                               这里这个返回值对应的是上面那个“if (maze[i][j] == 0) {…} else{}”
                               =================================================================================
                               当然，这里return出false也就说明陷入必须得往回走(回溯！)的死路了，
                               即——上下左右要嘛是障碍物，要嘛就是走过的路。
                               比如：使用findWay方法时，maze[2][1]会被标记为3，
                               因为当想要往上走时发现上面是2，不满足maze[i][j] == 0，直接来到这里return出了false*/
            }
        }
    }

/*对于这个“迷宫寻路递归”的理解，我认为可以类比成主Agent与它的子代理的关系（？）：
  关于每个策略下都有一个“return true;”：第一个进入“if (maze[i][j] == 0) {maze[i][j] = 2;”这个循环的东西，
  它最终只会成功地进入其中一个方向的尝试（其他后续子代理return出false的尝试方向会直接放弃掉），并通过findWay()开始递归（“递归”就当作是它放出了一个子代理(?)）
  然后这个子代理就会继续重新进入““if (maze[i][j] == 0) {maze[i][j] = 2;”循环，反正就是它从52行开始重走。它也是只会成功进入其中一个方向的尝试，
  然后又通过findWay()开始递归，又放出了它(子代理)的子代理(?)，然后就这样循环下去，放出一个子代理后会等待其汇报，
  若报false就放弃该方向的尝试，放出下一个子代理去尝试下一个方向——递归放出子代理的子代理。（注意！:一个父Agent一次只会放出一个子代理，不会同时放出多个子代理去勘察多个方向……）
  直到有一次！一个子代理(最后派出的)发现maze[6][5] == 2居然成立了！于是把true的消息一个一个往上return给它的父代理，
  直到true从最后派出的子代理被return给了母体，也就是让第一个递归(放出子代理)的主Agent收到了true的消息，
  于是它把true给return给了main里调用它的tool……*/

  //完全可以再来一种递归寻路的策略：
    public boolean findWay02(int[][] maze, int i, int j) {
        if (maze[6][5] == 2) {
            return true;
        } else {
            if (maze[i][j] == 0) {
                maze[i][j] = 2;
                //改变策略！先上后右再下最后左！
                if (findWay02(maze, i - 1, j)) {
                    return true;
                } else if (findWay02(maze, i, j + 1)) {
                    return true;
                } else if (findWay02(maze, i + 1, j)) {
                    return true;
                } else if (findWay02(maze, i, j - 1)) {
                    return true;
                }else {
                    maze[i][j] = 3;
                    return false;
                }
            } else {
                return false;
            }
        }
    }
}
