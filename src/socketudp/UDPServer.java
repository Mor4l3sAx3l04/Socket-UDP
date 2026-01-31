package socketudp;

import java.net.*;

public class UDPServer {
    public static void main (String[]args) throws Exception{
        DatagramSocket socket= new DatagramSocket(6000);
        byte[] buffer=new byte[1024];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        
        System.out.println("Servidor UDP de Joshua esperando datagraa .....");
        socket.receive(packet);
        String mensaje = new String(packet.getData(),0,packet.getLength());
        System.out.println("Cliente de Joshua dice: "+ mensaje);
        
        socket.close();
        
    }
}
