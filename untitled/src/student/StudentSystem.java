package student;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentSystem {
    public static void main(String[] args) {
        ArrayList<student> list = new ArrayList<>();
        while (true) {
            System.out.println("--------学生管理系统----------");
            System.out.println("1.添加学生");
            System.out.println("2.删除学生");
            System.out.println("3.修改学生");
            System.out.println("4.查询学生");
            System.out.println("5.退出");
            System.out.println("请输入您的选择");
            Scanner sc = new Scanner(System.in);
            String Choose = sc.next();
            switch(Choose){
                case "1" -> addStudent(list);
                case "2" -> deleteStudent(list);
                case "3" -> updateStudent(list);
                case "4" -> queryStudent(list);
                case "5" -> {
                    System.out.println("退出");
//                    return;
                    System.exit(0);    //停止虚拟机运行
                }
                default -> System.out.println("没有这个选项");
            }

        }
    }


    //添加学生
    public static void addStudent(ArrayList<student> list){
        Scanner sc = new Scanner(System.in);
        String id = null;
        while (true) {
            System.out.println("请输入学生的id");
            id = sc.next();
            boolean flag = contains(list, id);
            if(flag){
                System.out.println("该id已经存在，请重新输入");
            }else{
                break;
            }

        }
        System.out.println("请输入学生的姓名");
        String name = sc.next();
        System.out.println("请输入学生的年龄");
        int age = sc.nextInt();
        System.out.println("请输入学生的家庭地址");
        String address = sc.next();
        student s = new student(id,name,age,address);
        list.add(s);

    }

    //删除学生
    public static void deleteStudent(ArrayList<student> list) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入您要删除的id");
        String id = sc.next();
        int index = getIdex(list,id);
        if(index >=0){
            list.remove(index);
            System.out.println("删除成功");
        }else{
            System.out.println("该id不存在");
        }

    }

    //修改学生
    public static void updateStudent(ArrayList<student> list) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入您要修改的id");
        String id = sc.next();
        int index = getIdex(list,id);
        if(index >= 0){
            System.out.println("请输入您要修改的学生姓名");
            String name = sc.next();
            System.out.println("请输入您要修改的学生年龄");
            int age = sc.nextInt();
            System.out.println("请输入您要修改的学生住址");
            String address = sc.next();
            student s = new student(id,name,age,address);
            list.set(index,s);
            System.out.println("修改成功");
        }else{
            System.out.println("您要修改的id" + id + "不存在");
        }

    }

    //查询学生
    public static void queryStudent(ArrayList<student> list) {
        if(list.size() == 0){
            System.out.println("当前没有学生信息");
            return;
        }

        System.out.println("id\t姓名\t年龄\t家庭住址");
        for (int i = 0; i < list.size(); i++) {
            student s = list.get(i);
            System.out.println(s.getId() +"\t"+s.getName()+"\t"+s.getAge()+"\t"+s.getAddress());
        }

    }

    //判断id是否存在
    public static boolean contains(ArrayList<student> list,String id){
//        for (int i = 0; i < list.size(); i++) {
//            student s = list.get(i);
//            if(s.getId().equals(id)){
//                return true;
//            }
//        }
//        return false;
        return getIdex(list,id) != -1;    //通过id获取索引的方法,返回true或flase
    }

    //通过id获取索引的方法
    public static int getIdex(ArrayList<student> list,String id){
        for (int i = 0; i < list.size();i++){
            student s = list.get(i);
            String sid = s.getId();
            if(sid.equals(id)){
                return i;
            }
        }
        return -1;
    }
}
