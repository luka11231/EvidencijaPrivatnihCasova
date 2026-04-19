/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.util.List;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import thread.HandleClientThread;

/**
 *
 * @author LENOVO
 */
public class Server extends Thread{
    boolean stopped = false;
    ServerSocket serverSocket;
    List<HandleClientThread> clients = new ArrayList<>();

    public Server() {
    }

    @Override
    public void run() {
        try {
            serverSocket = new ServerSocket(9000);
            while (!stopped) {
                Socket s = serverSocket.accept();
                System.out.println("Klijent je povezan");
                
                HandleClientThread cl = new HandleClientThread(s);
                clients.add(cl);
                cl.start();
            }
        } catch (IOException ex) {
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void stopServer(){
        stopped=true;
        try {
            for (HandleClientThread client : clients) {
                client.stopClient();
            }
            serverSocket.close();
        } catch (IOException ex) {
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
