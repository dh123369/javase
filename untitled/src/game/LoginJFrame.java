package game;

import javax.swing.*;

public class LoginJFrame extends JFrame {

    public LoginJFrame(){
        //设置界面的宽高
        this.setSize(603,680);
        //设置界面的标题
        this.setTitle("拼图 登录");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //设置界面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式
        this.setDefaultCloseOperation(3);
        //让显示显示出来，建议写在最后
        this.setVisible(true);
    }
}
