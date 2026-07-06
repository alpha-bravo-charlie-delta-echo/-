
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author beruf
 */
public class Client extends Thread {
        private String host = "localhost";
        public int port = 5000;
        Scanner sc = new Scanner(System.in,"utf-8");
        ClientGui gui;
        
        BufferedReader in;
        PrintWriter out;
        
        Map<String,Object> guiPart = new HashMap<String,Object>();
        
        javax.swing.JTextArea textArea;

        public Client(int port ,String host,javax.swing.JTextArea TextArea) {
            this.port = port;
            this.host = host;
            this.textArea = TextArea;
        }

        public void connect(){
            
        }
        
        public void run() {
            
            System.out.println("[Client] Connecting...: " + host + ":" + port);
            textArea.setText(textArea.getText() + "接続中...\n");
            try (Socket socket = new Socket(host, port)){
                 out = new PrintWriter(socket.getOutputStream(), true);
                 in = new BufferedReader(new InputStreamReader(socket.getInputStream())); 

                textArea.setText(textArea.getText() + "接続完了\n");
                // メッセージ送信
                while(true){
//                    System.out.print("メッセージを入力してください。");
//                    String message = sc.next();
//                    out.println(message);
//                    System.out.println("[Client] 送信: " + message);

                    // 応答受信
                    String message = in.readLine();
                    textArea.setText(textArea.getText() +"Server : "+ message+ "\n");
                }
            } catch (IOException e) {
                System.out.println("Connect Error");
            }
            System.out.println("[Client] End");
        }
    }
