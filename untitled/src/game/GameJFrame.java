package game;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class GameJFrame extends JFrame implements KeyListener, ActionListener {

    //创建一个二维数组
    int[][] data = new int[4][4];

    //在创建一个二维数组，用来作为判断胜利的标志
    int[][] win = {{1,2,3,4},
                    {5,6,7,8},
                    {9,10,11,12},
                    {13,14,15,0}};

    //记录空白图片的位置
    int x = 0;
    int y = 0;

    //记录步数
    int step = 0;

    //定义一个变量记录图片的地址
    String path = "image\\girl\\girl4\\";

    //创建功能里面的具体的选项的对象（重新游戏  重新登录 退出游戏）
    JMenuItem replayJMenuItem = new JMenuItem("重新游戏");
    JMenuItem reloginJMenuItem = new JMenuItem("重新登录");
    JMenuItem closaeJMenuItem = new JMenuItem("退出游戏");

    JMenuItem accountJMenuItem = new JMenuItem("公众号");

    public GameJFrame(){
        //初始化界面
        initJFrame();                        // Ctrl + Alt + M 为抽取方法

        //初始化菜单
        initJMenuBar();

        //初始化数据(打乱顺序)
        initData();

        //初始化图片(根据打乱之后的顺序）
        initImage();

        //让显示显示出来，建议写在最后
        this.setVisible(true);
    }

    private void initData() {
        int[] tempArr ={0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        //打乱数组
        Random r = new Random();
        for (int i = 0; i < tempArr.length; i++) {
            //随机生成一个索引
            int index = r.nextInt(tempArr.length);
            //与随机索引交换数据
            int temp = tempArr[i];
            tempArr[i] = tempArr[index];
            tempArr[index] = temp;
        }
        //方法一
        //将打乱的一维数组添加到二维数组中
        for (int i = 0; i < tempArr.length; i++) {
            if(tempArr[i] == 0){
                x = i/4;
                y = i%4;
            }
            data[i/4][i%4] = tempArr[i];
        }

    }

    private void initImage() {
        //删除已经出现的所有的图片
        this.getContentPane().removeAll();
        if(victory()){
            //显示胜利的图标
            JLabel winJlabel = new JLabel(new ImageIcon("untitled\\image\\win.png"));
            winJlabel.setBounds(203,283,197,73);
            this.getContentPane().add(winJlabel);
        }
        //显示步数
        JLabel stepJLabel = new JLabel("步数：" + step);
        stepJLabel.setBounds(50,30,100,20);
        this.getContentPane().add(stepJLabel);

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int num = data[i][j];
                //创建一个图片ImageIcon的对象
                ImageIcon icon = new ImageIcon(path+num+".jpg");
                //创建一个JLabel的对象，将图片放入到JLabel中
                JLabel jLabel = new JLabel(icon);
                //指定图片的位置
                jLabel.setBounds(105*j+83,105*i+134,105,105);
                //给图片添加边框
                //0：表示让图片凸起来
                //1：表示让图片凹下去
                jLabel.setBorder(new BevelBorder(BevelBorder.LOWERED));
                //把管理容器添加到界面中
//        this.add(jLabel);
                this.getContentPane().add(jLabel); //将图片添加到内容面板中
            }
        }
        //添加背景图片
        JLabel background = new JLabel(new ImageIcon("untitled\\image\\background.png"));
        background.setBounds(40,40,508,560);
        //把背景图片添加到界面中
        this.getContentPane().add(background);

        //刷新界面
        this.getContentPane().repaint();
    }

    private void initJMenuBar() {
        //初始化菜单
        //创建整个的菜单对象
        JMenuBar jMenuBar = new JMenuBar();

        //创建菜单上面的两个选项的对象（功能  关于我们）
        JMenu functionJMenu = new JMenu("功能");
        JMenu aboutJMenu = new JMenu("关于我们");



        replayJMenuItem.addActionListener(this);
        reloginJMenuItem.addActionListener(this);
        closaeJMenuItem.addActionListener(this);
        accountJMenuItem.addActionListener(this);

        //将条目加入到选项中
        functionJMenu.add(replayJMenuItem);
        functionJMenu.add(reloginJMenuItem);
        functionJMenu.add(closaeJMenuItem);

        aboutJMenu.add(accountJMenuItem);

        //将选项加入到菜单中
        jMenuBar.add(functionJMenu);
        jMenuBar.add(aboutJMenu);

        //给整个界面设置菜单
        this.setJMenuBar(jMenuBar);
    }

    private void initJFrame() {
        //设置界面的宽高
        this.setSize(603,680);
        //设置界面的标题
        this.setTitle("拼图单机版 v1.0");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //设置界面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式
        this.setDefaultCloseOperation(3);
        //取消默认居中放置，只有取消了才能按照XY轴布局
        this.setLayout(null);
        //给整个界面添加键盘监听事件
        this.addKeyListener(this);
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        //a:65
        if(code == 65){
            this.getContentPane().removeAll();
            JLabel all = new JLabel(new ImageIcon(path + "all.jpg"));
            all.setBounds(83,134,420,420);
            this.getContentPane().add(all);

            JLabel background = new JLabel(new ImageIcon("untitled\\image\\background.png"));
            background.setBounds(40,40,508,560);
            this.getContentPane().add(background);

            this.getContentPane().repaint();
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {
        //对上、下、左、右进行判断
        //左：37  上：38   右：39  下：40
        int code = e.getKeyCode();
        //判断是否胜利
        if(victory()){
            return;
        }
        if(code == 37){ //向左
            System.out.println("向左移动");
            if(y == 0){
                return;
            }
            data[x][y] = data[x][y-1];
            data[x][y-1] = 0;
            y--;
            //每走一次，step自增一次
            step++;
            initImage();
        }else if(code == 38){ //向上
            System.out.println("向上移动");
            if(x == 0){
                return;
            }
            data[x][y] = data[x-1][y];
            data[x-1][y] = 0;
            x--;
            //每走一次，step自增一次
            step++;
            initImage();
        }else if(code == 39){ //向右
            System.out.println("向右移动");
            if(y == 3){
                return;
            }
            data[x][y] = data[x][y+1];
            data[x][y+1] = 0;
            y++;
            //每走一次，step自增一次
            step++;
            initImage();
        }else if(code == 40) { //向下
            System.out.println("向下移动");
            if(x == 3){
                return;
            }
            data[x][y] = data[x+1][y];
            data[x+1][y] = 0;
            x++;
            //每走一次，step自增一次
            step++;
            initImage();
        }else if(code == 65){
            initImage();
        }else if(code == 87) {
            data = new int[][]{{1, 2, 3, 4},
                    {5, 6, 7, 8},
                    {9, 10, 11, 12},
                    {13, 14, 15, 0}};
            initImage();

        }

    }
    public boolean victory() {
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                //有一个不对，就返回false
                if (data[i][j] != win[i][j]) {
                    return false;
                }
            }
        }
        //全部正确
        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //获取当前被点击的对象
        Object source = e.getSource();
        if(source == replayJMenuItem){
            System.out.println("重新游戏");
            //计步器清零
            step = 0;
            //重新打乱数组
            initData();
            //重新加载图片
            initImage();
        }else if(source == reloginJMenuItem){
            System.out.println("重新登录");
            //关闭当前界面
            this.setVisible(false);
            //重新打开登录界面
            new LoginJFrame();
        }else if(source == closaeJMenuItem){
            System.out.println("关闭游戏");
            //关闭游戏,直接关闭虚拟机就可以
            System.exit(0);
        }else if(source == accountJMenuItem){
            System.out.println("公众号");
            //创建一个弹框对象
            JDialog jDialog = new JDialog();
            //创建一个管理图片的容器对象JLabel
            JLabel jLabel = new JLabel(new ImageIcon("untitled\\image\\about.png"));
            //设置位置和宽高
            jLabel.setBounds(0,0,258,258);
            //将图片添加到弹框中
            jDialog.getContentPane().add(jLabel);
            //给弹框设置大小
            jDialog.setSize(344,344);
            //让弹框置顶
            jDialog.setAlwaysOnTop(true);
            //让弹框居中
            jDialog.setLocationRelativeTo(null);
            //弹框不关闭则无法操作下面的界面
            jDialog.setModal(true);
            //让弹框显示出来
            jDialog.setVisible(true);
        }

    }



}
