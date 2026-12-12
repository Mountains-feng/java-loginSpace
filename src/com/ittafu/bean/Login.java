package com.ittafu.bean;

import java.util.ArrayList;
import java.util.Scanner;

public class Login {
    ArrayList<User> list = new ArrayList<>();

    public static void Space() {
        System.out.println("🎮-------------------🎮");
        System.out.println("🎮-------------------🎮");
        System.out.println("欢迎来到文字格斗游戏");
        System.out.println("请选择1.登录 2.注册 3.退出 4.忘记密码");
    }

    //键盘录入信息
    public String keyBoardInput() {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        return input;
    }

    //用户登录功能
    public void login() {
        for (int i = 2; i >= 0; i--) {
            System.out.println("请输入用户名:");
            String userName = keyBoardInput();
            System.out.println("请输入密码:");
            String password = keyBoardInput();
            int count = 0;
            for (int j = 0; j < list.size(); j++) {
                if (userName.equals(list.get(j).getUsername())) {
                    count++;
                    break;
                }
            }
            if (count == 0) {
                System.out.println("用户名不存在，请先注册");
                break;
            }
            boolean b1 = userName.equals(list.get(0).getUsername());
            boolean b2 = password.equals(list.get(0).getPassword());
            if (b1 && b2) {
                System.out.println("登录成功");
                break;
            }
            if ((!b1 || !b2) && i > 0) {
                System.out.println("用户名或密码错误，请重新输入，你还有" + i + "次机会");
            }
            if (i == 0) {
                System.out.println("界面已锁定，请联系踏福官方客服----582666");
            }
        }
    }

    //用户注册功能
    public void register() {
        User user = new User();
        while (true) {
            System.out.println("请输入手机号:");
            String phone = keyBoardInput();
            System.out.println("请输入用户名:");
            String userName = keyBoardInput();
            System.out.println("请输入密码:");
            String password = keyBoardInput();
            int count = 0;
            for (int j = 0; j < list.size(); j++) {
                if (userName.equals(list.get(j).getUsername())) {
                    count++;
                    break;
                }
            }
            if (count > 0) {
                System.out.println("用户名已存在，请重新输入");
                continue;
            }
            boolean b1 = userNameVerification(Verification(userName));
            boolean b2 = passwordVerification(Verification(password));
            boolean b3 = false;
            boolean b4 = false;
            boolean b5 = false;
            boolean b6 = phoneVerification(phone);
            if (userName.length() < 3 || userName.length() > 16) {
                System.out.println("用户名长度在3-16之间");
            } else {
                b3 = true;
            }
            if (password.length() < 3 || password.length() > 8) {
                System.out.println("密码长度在3-8之间");
            } else {
                b4 = true;
            }
            if (phone.length() < 0 || phone.length() > 11) {
                System.out.println("手机号长度在1-11之间");
            } else {
                b5 = true;
            }
            if (b1 && b2 && b3 && b4 && b5 && b6) {
                user.setUsername(userName);
                user.setPassword(password);
                user.setNumber(phone);
                list.add(user);
                break;
            }
        }
        System.out.println("注册成功");
    }

    //用户名和密码验证
    public int[] Verification(String input) {
        char[] cheak1 = input.toCharArray();
        int[] arr1 = new int[3];
        for (int i = 0; i < cheak1.length; i++) {
            if ((cheak1[i] >= 'a' && cheak1[i] <= 'z') || (cheak1[i] >= 'A' && cheak1[i] <= 'Z')) {
                arr1[0]++;
                break;
            }
        }
        for (int i = 0; i < cheak1.length; i++) {
            if (cheak1[i] >= '0' && cheak1[i] <= '9') {
                arr1[1]++;
                break;
            }
        }
        for (int i = 0; i < cheak1.length; i++) {
            if ((cheak1[i] < '0' || cheak1[i] > '9') && (cheak1[i] < 'a' || cheak1[i] > 'z') && (cheak1[i] < 'A' || cheak1[i] > 'Z')) {
                arr1[2]++;
                break;
            }
        }
        return arr1;
    }

    //手机号验证
    public boolean phoneVerification(String phone) {
        char cheak1 = phone.charAt(0);
        int[] arr1 = Verification(phone);
        if (cheak1 != '1') {
            System.out.println("手机号必须以1开头");
        } else {
            return true;
        }
        if (arr1[0] == 0 && arr1[2] == 0) {
            return true;
        } else {
            System.out.println("手机号只能包含数字");
        }
        return false;
    }

    //用户名验证
    public boolean userNameVerification(int[] arr1) {
        if (arr1[2] > 0) {
            System.out.println("用户名只能包含字母和数字");
            return false;
        } else {
            if (arr1[1] > 0 && arr1[0] == 0) {
                System.out.println("用户名不能全是数字");
                return false;
            }
        }
        return true;
    }

    //密码验证
    public boolean passwordVerification(int[] arr1) {
        if (arr1[2] > 0) {
            System.out.println("密码只能包含字母和数字");
            return false;
        }
        return true;
    }

    //忘记密码
    public void forgetPassword(){
        boolean check1 = false;
        System.out.println("请输入用户名:");
        String userName =keyBoardInput();
        int index =0;    //记录用户名位置
        for( ;index<list.size();index++){
            if ( list.get(index).getUsername().equals(userName)) {
                check1 =true;
                break;
            }
        }
        if(!check1){
            System.out.println("用户名不存在");
        }
        while (true) {
            System.out.println("请输入手机号:");
            String phone =keyBoardInput();
            if(list.get(index).getNumber().equals(phone)){
                System.out.println("手机号正确，请输入新密码:");
                String newPassword =keyBoardInput();
                list.get(index).setPassword(newPassword);
                System.out.println(newPassword);
                break;
            }else {
                System.out.println("手机号错误，请重新输入");
            }
        }
    }

    //
    public void Test() {
        int accountNum = 0;
        Scanner sc = new Scanner(System.in);
        Space();
        while (true) {
            int change = sc.nextInt();
            if (change == 1) {
                login();
            }
            if (change == 2) {
                register();
                System.out.println(list.get(accountNum).getID());
                accountNum++;
            }
            if (change == 3) {
                System.out.println("谢谢使用，欢迎下次游玩");
                break;
            }
            if(change ==4){
                forgetPassword();
            }
        }
    }
}
