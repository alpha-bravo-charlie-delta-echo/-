
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author yatth
 */
public class Server extends Thread {
    
        final int port;
        ServerSocket serverSocket;
        Socket clientSocket;
        BufferedReader in;
        PrintWriter out;
        javax.swing.JTextArea textArea;

        public Server(int port,javax.swing.JTextArea TextArea) {
            this.port = port;
            this.textArea = TextArea;
        }

        public void run(){
            
                System.out.println("[Server] port " + port + "waiting...");
                    try (ServerSocket serverSocket = new ServerSocket(port)) {
                        this.serverSocket = serverSocket;
                    while(true){
                        // クライアントからの接続を1件受け入れる

                        Socket clientSocket = this.serverSocket.accept();
                        in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                        out = new PrintWriter(clientSocket.getOutputStream(), true);

                            System.out.println("[Server] Client Connecting: " + clientSocket.getRemoteSocketAddress());

                            // クライアントから1行受信
                            while(true){
                                if(true){
                                    System.out.println("Client Socket Waiting");
                                    try{String message = in.readLine();
                                     //
                                        textArea.setText(textArea.getText() + "Client : "+ message+"\n");
                                        System.out.println("[Server] receive: " + message);

                                    }catch(SocketException e){
                                        throw new SocketException(e);
                                    }
                                }
                            }
                    }
                    

                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    System.out.println("[Server] End");
            }
        }
      
