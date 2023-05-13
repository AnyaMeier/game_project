package network;

import network.packet.*;
import com.esotericsoftware.kryonet.Client;
import com.esotericsoftware.kryonet.Connection;
import com.esotericsoftware.kryonet.Listener;
import com.mygdx.game.MyGdxGame;
import objects.items.Candle;
import objects.other_players.OtherMurderer;
import objects.other_players.OtherPlayer;
import objects.other_players.OtherSurvivor;

import java.io.IOException;
import java.util.*;

import javax.swing.*;


public class NetworkMain {
    private MyGdxGame game;
    private final Client client;

    // Default value of id that will be changed when connection is received
    private int clientId = 0;

    private boolean clientAlive = true;
    private int playersReady = 0;
    private boolean gameCanBeStarted = false;
    private List<Integer> playersInLobby = new ArrayList<>();
    private Map<Integer, OtherPlayer> playerIdAndPlayerInstance = new HashMap<>();
    private Map<Integer, Candle> candles = new HashMap<Integer, Candle>() {{
        put(0, new Candle(1045, 2500));
        put(1, new Candle(1150, 2450));
        put(2, new Candle(1081, 2350));
    }};


    public NetworkMain(MyGdxGame game) {
        this.game = game;
        // Create client instance
        client = new Client(100000, 100000);
        client.start();
        Register.register(client);

        try {
            //"127.0.0.1"
            //"193.40.156.184"
            client.connect(5000, "193.40.156.184", 8080, 8090);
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
                            OtherPlayer player;
                            if (p3.id == 4) {
                                player = new OtherMurderer(p3.x, p3.y, p3.animationMovement, p3.id);
                            } else {
                                player = new OtherSurvivor(p3.x, p3.y, p3.animationMovement, p3.id);
                            }
                            playerIdAndPlayerInstance.put(p3.id, player);
                        }
                    } else if (object instanceof Packet4ClientDisconnected) {
                        Packet4ClientDisconnected p4 = (Packet4ClientDisconnected) object;
                        // remove player sprite
                        playerIdAndPlayerInstance.remove(p4.id);
                    } else if (object instanceof Packet7MatchStart) {
                        gameCanBeStarted = true;
                    } else if (object instanceof Packet9Death) {
                        Packet9Death p9 = (Packet9Death) object;
                        if (p9.id == clientId) {
                            clientAlive = false;
                        }
                    } else if (object instanceof Packet10CandlePickedUp) {
                        Packet10CandlePickedUp p10 = (Packet10CandlePickedUp) object;
                        candles.remove(p10.id);
                    }
                }
            }
        });
    }

    public int getClientId() {
        return clientId;
    }

    public boolean isClientAlive() {
        return clientAlive;
    }

    public List<Integer> getPlayersInLobby() {
        return playersInLobby;
    }

    public int getPlayersReady() {
        return playersReady;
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
        List<OtherPlayer> listOfOtherSurvivors = new ArrayList<>();
        listOfOtherSurvivors.addAll(playerIdAndPlayerInstance.values());
        return listOfOtherSurvivors;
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

    public void killPlayer(OtherPlayer player) {
        Packet9Death p9 = new Packet9Death();
        p9.id = player.getId();
        client.sendTCP(p9);
    }

    public void pickUpCandle(int id) {
        Packet10CandlePickedUp p10 = new Packet10CandlePickedUp();
        p10.id = id;
        client.sendTCP(p10);
    }

    public List<Candle> getCandles() {
        List<Candle> candleList = new ArrayList<>();
        candleList.addAll(candles.values());
        return candleList;
    }
}