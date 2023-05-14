package ee.taltech.server.Packets;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryonet.EndPoint;

public class RegisterPacket {
    public static void register(EndPoint endPoint) {
        Kryo kryo = endPoint.getKryo();
        kryo.register(Packet.class);
        kryo.register(Packet1Connection.class);
        kryo.register(Packet2ClientIdConfirmed.class);
        kryo.register(Packet3ClientConnected.class);
        kryo.register(Packet4ClientDisconnected.class);
        kryo.register(Packet5LobbyInfo.class);
        kryo.register(Packet6PlayerReady.class);
        kryo.register(Packet7MatchStart.class);
        kryo.register(Packet8Time.class);
        kryo.register(Packet9Death.class);
        kryo.register(Packet10CandlePickedUp.class);
        kryo.register(Packet11SelectedCandles.class);
        kryo.register(java.util.ArrayList.class);
    }
}
