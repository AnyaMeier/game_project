package ee.taltech.server.Packets;

import java.util.List;

public class Packet5LobbyInfo extends Packet {
    public List<Integer> ids;

    public int playersReady;
}
