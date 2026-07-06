
import java.awt.Color;
import java.io.IOException;
import java.net.SocketException;
import javax.swing.SwingUtilities;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author yatth
 */
public class ServerActions {
    Server server;
    javax.swing.JLabel status;
    javax.swing.JButton button;
    javax.swing.JTextArea textArea;
    javax.swing.JTextField TextField;
    javax.swing.JButton submitButton;
    Thread thread;
    
    public ServerActions(Server server,javax.swing.JLabel status,javax.swing.JButton button,javax.swing.JTextArea textArea,javax.swing.JTextField TextField,javax.swing.JButton submitButton){
        this.server = server;
        this.status = status;
        this.button = button;
        this.textArea = textArea;
        this.TextField = TextField;
        this.submitButton = submitButton;
        
    }
     
    public void serverStart(){

        
//        status.setForeground(Color.green);
//        textArea.setText(textArea.getText() + ">" + "ポート番号:"+server.port+"でサーバ稼働\n");
//        button.setText("STOP");
        
        SwingUtilities.invokeLater(() -> {
            status.setForeground(Color.green);
            textArea.setText(textArea.getText() + ">" + "ポート番号:"+server.port+"でサーバ稼働\n");
            TextField.setEditable(true);
            button.setText("STOP");
        });
        server.start();  //スレッドで動かさないとJFrameのパーツの変更が反映されない

    }
    
    public void serverStop(){
        status.setForeground(Color.red);
        button.setText("START");   
        textArea.setText(textArea.getText() + ">サーバ停止\n");
        TextField.setEditable(false);
        try{server.serverSocket.close();
        }catch(IOException e){
            textArea.setText(textArea.getText() + ">" + e.getMessage());           
        }
    }
    
    public void sendText(){
        System.out.println("sendText!");
        String text = TextField.getText();
        
        textArea.setText(textArea.getText() +"You : "+ text +"\n ");
        server.out.println(text);
    }
    
}
