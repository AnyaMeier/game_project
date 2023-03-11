package Network;

import Network.Packets.*;
import com.esotericsoftware.kryonet.Client;
import com.esotericsoftware.kryonet.Connection;
import com.esotericsoftware.kryonet.Listener;
import com.sun.tools.javac.comp.Todo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.*;


public class NetworkMain {

    private final Client client;

    private int clientId;

    public NetworkMain() {
        // Create client instance
        client = new Client(100000, 100000);
        client.start();

        try {
            client.connect(5000, "127.0.0.1", 54555, 54777);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Can not connect to server!");
            return;
        }

        // send request to server
        Packet1Connection p1 = new Packet1Connection();
        client.sendTCP(p1);


        client.addListener(new Listener() {
            public void received(Connection connection, Object object) {
                if (object instanceof Packet) {
                    if (object instanceof Packet2ClientIdConfirmed) {
                        Packet2ClientIdConfirmed p2 = (Packet2ClientIdConfirmed) object;
                        Packet3ClientConnected p3 = new Packet3ClientConnected();
                        clientId = p2.id;
                        p3.id = clientId;
                        //TODO
                        client.sendTCP(p3);
                    } else if (object instanceof Packet3ClientConnected) {
                        Packet3ClientConnected p3 = (Packet3ClientConnected) object;
                        // add player or move him
                        //TODO
                    } else if (object instanceof Packet4ClientDisconnected) {
                        Packet4ClientDisconnected p4 = (Packet4ClientDisconnected) object;
                        // remove player sprite
                        //TODO
                    }
                }
            }
        });

    }

    public static void main(String[] args) {
        new NetworkMain();
    }



}