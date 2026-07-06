import java.io.*;
import java.net.*;
import java.util.Scanner;
import javax.swing.JOptionPane;


public class ChatApp {

    public static void main(String[] args) {
        
        Object[] options = {"Severモード","Clientモード"};
        
        int mode = JOptionPane.showOptionDialog(
                null,
                "モードを選択してください",
                "title",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );
        
        System.out.println("mode:"+mode);
        switch (mode){
            case 0:
                ServerGui severMode =  new ServerGui();
                severMode.setVisible(true);
                break;
            case 1:
                Running running = new Running();
                running.setVisible(true);
                try {
                    int sleepTime = 3000; 
                    Thread.sleep(sleepTime); 
                } catch (InterruptedException e) {
                    
                }
                running.setVisible(false);
                ClientGui clientMode = new ClientGui();
                clientMode.setVisible(true);
                
                break;
            
        }
       

    }
}

