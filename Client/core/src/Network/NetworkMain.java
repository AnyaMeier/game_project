package Network;

import Network.Packets.*;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.esotericsoftware.kryo.NotNull;
import com.esotericsoftware.kryonet.Client;
import com.esotericsoftware.kryonet.Connection;
import com.esotericsoftware.kryonet.Listener;
import com.mygdx.game.GameScreen;
import com.sun.tools.javac.comp.Todo;
import objects.player.OtherPlayer;
import objects.player.Player;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.*;


public class NetworkMain {

    private final Client client;

    // Default value of id that will be changed when connection is received
    private int clientId = 0;

    private Map<Integer, OtherPlayer> playerIdAndPlayerInstance = new HashMap<>();


    public NetworkMain() {
        // Create client instance
        client = new Client(100000, 100000);
        client.start();
        Register.register(client);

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
                        clientId = p2.id;
                    } else if (object instanceof Packet3ClientConnected) {
                        Packet3ClientConnected p3 = (Packet3ClientConnected) object;
                        if (playerIdAndPlayerInstance.containsKey(p3.id)) {
                            OtherPlayer player = playerIdAndPlayerInstance.get(p3.id);
                            player.setX(p3.x);
                            player.setY(p3.y);
                        } else {
                            OtherPlayer player = new OtherPlayer(p3.x, p3.y);
                            playerIdAndPlayerInstance.put(p3.id, player);
                        }
                    } else if (object instanceof Packet4ClientDisconnected) {
                        Packet4ClientDisconnected p4 = (Packet4ClientDisconnected) object;
                        // remove player sprite
                        if (playerIdAndPlayerInstance.containsKey(p4.id)) {
                            playerIdAndPlayerInstance.remove(p4.id);
                        }
                    }
                }
            }
        });
    }

    public int getClientId() {
        return clientId;
    }

    public void sendPlayerMovement(float x, float y) {
        Packet3ClientConnected p3 = new Packet3ClientConnected();
        p3.id = clientId;
        p3.x = x;
        p3.y = y;
        client.sendTCP(p3);
    }

    public List<OtherPlayer> getListOfOtherPlayers() {
        List<OtherPlayer> listOfOtherPlayers= new ArrayList<>();
        listOfOtherPlayers.addAll(playerIdAndPlayerInstance.values());
        return listOfOtherPlayers;
    }
}