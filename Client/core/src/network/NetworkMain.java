package network;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import network.packet.*;
import com.esotericsoftware.kryonet.Client;
import com.esotericsoftware.kryonet.Connection;
import com.esotericsoftware.kryonet.Listener;
import com.mygdx.game.MyGdxGame;
import objects.player.OtherPlayer;
import screens.GameScreen;

import java.io.IOException;
import java.util.*;

import javax.swing.*;


public class NetworkMain {
    private MyGdxGame game;
    private final Client client;

    // Default value of id that will be changed when connection is received
    private int clientId = 0;
    private int playersReady = 0;

    private int gameTime = 60;

    private boolean gameCanBeStarted = false;
    private List<Integer> playersInLobby = new ArrayList<>();
    private Map<Integer, OtherPlayer> playerIdAndPlayerInstance = new HashMap<>();


    public NetworkMain(MyGdxGame game) {
        this.game = game;
        // Create client instance
        client = new Client(100000, 100000);
        client.start();
        Register.register(client);

        try {
            //"193.40.156.184"
            client.connect(5000, "127.0.0.1", 8080, 8090);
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
                    } else if (object instanceof Packet5LobbyInfo) {
                        Packet5LobbyInfo p5 = (Packet5LobbyInfo) object;
                        playersInLobby = p5.ids;
                        playersReady = p5.playersReady;
                    } else if (object instanceof Packet3ClientConnected) {
                        Packet3ClientConnected p3 = (Packet3ClientConnected) object;
                        if (playerIdAndPlayerInstance.containsKey(p3.id)) {
                            OtherPlayer player = playerIdAndPlayerInstance.get(p3.id);
                            player.setX(p3.x);
                            player.setY(p3.y);
                            player.setAnimationMovement(p3.animationMovement);
                        } else {
                            OtherPlayer player = new OtherPlayer(p3.x, p3.y, p3.animationMovement);
                            playerIdAndPlayerInstance.put(p3.id, player);
                        }
                    } else if (object instanceof Packet4ClientDisconnected) {
                        Packet4ClientDisconnected p4 = (Packet4ClientDisconnected) object;
                        // remove player sprite
                        playerIdAndPlayerInstance.remove(p4.id);
                    } else if (object instanceof Packet7MatchStart) {
                        gameTime = 60;
                        gameCanBeStarted = true;
                    } else if (object instanceof Packet8Time) {
                        Packet8Time p8 = (Packet8Time) object;
                        gameTime = p8.time;
                    }
                }
            }
        });
    }

    public int getClientId() {
        return clientId;
    }

    public List<Integer> getPlayersInLobby() {
        return playersInLobby;
    }

    public int getPlayersReady() {
        return playersReady;
    }

    public int getGameTime() {
        return gameTime;
    }

    public boolean isGameCanBeStarted() {
        return gameCanBeStarted;
    }

    public void sendPlayerMovement(float x, float y, String animationMovement) {
        Packet3ClientConnected p3 = new Packet3ClientConnected();
        p3.id = clientId;
        p3.x = x;
        p3.y = y;
        p3.animationMovement = animationMovement;
        client.sendTCP(p3);
    }

    public List<OtherPlayer> getListOfOtherPlayers() {
        List<OtherPlayer> listOfOtherPlayers = new ArrayList<>();
        listOfOtherPlayers.addAll(playerIdAndPlayerInstance.values());
        return listOfOtherPlayers;
    }

    public void disconnectPlayer() {
        playerIdAndPlayerInstance.clear();
        playersInLobby.clear();
        client.stop();
    }

    public void sendPlayerReadyStatus(boolean value) {
        Packet6PlayerReady p6 = new Packet6PlayerReady();
        p6.playerReady = value;
        p6.id = clientId;
        client.sendTCP(p6);
    }
}