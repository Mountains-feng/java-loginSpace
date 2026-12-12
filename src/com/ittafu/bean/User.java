package com.ittafu.bean;

import java.util.Random;
import java.util.Scanner;

public class User {
     private String username ;
     private String password ;
     private String ID;
     private String number;

     public User() {
          ID =getID();
     }

     public User(String username, String password,String number) {
          this.username = username;
          this.password = password;
          this.number = number;
          ID =getID();
     }

     public String getUsername() {
          return username;
     }

     public void setUsername(String username) {
          this.username = username;
     }

     public String getPassword() {
          return password;
     }

     public void setPassword(String password) {
          this.password = password;
     }

     public String getNumber() {
          return number;
     }

     public void setNumber(String number) {
          this.number = number;
     }

     public String getID(){
          ID ="tafu";
          Random rd =new Random();
          for(int i=0;i<5;i++) {
               int num =rd.nextInt(10);
               ID += num;
          }
          return ID;
     }

}
