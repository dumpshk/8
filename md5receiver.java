import java.net.*;
import java.io.*;

class Receiver {

    static String md5(String msg){
        int A = 0x67452301;
        int B = 0xefcdab89;
        int C = 0x98badcfe;
        int D = 0x10325476;
        for(char ch : msg.toCharArray()){
            int M = (int)ch;
            int F = (B & C) | (~B & D);
            int temp = A + F + M;
            A = D;
            D = C;
            C = B;
            B = B + Integer.rotateLeft(temp,7);
        }
        return Integer.toHexString(A)
             + Integer.toHexString(B)
             + Integer.toHexString(C)
             + Integer.toHexString(D);
    }

    public static void main(String[] args)throws Exception{
        ServerSocket ss = new ServerSocket(5000);
        Socket s = ss.accept();
        DataInputStream in =
                new DataInputStream(s.getInputStream());
        String msg = in.readUTF();
        String hash1 = in.readUTF();
        String hash2 = md5(msg);
        System.out.println("Message: "+ msg);
        System.out.println("Received Hash: " + hash1);
        System.out.println("Computed Hash: " + hash2);
        if(hash1.equals(hash2))
            System.out.println("Integrity Verified");
        else
            System.out.println("Message Altered");

        ss.close();
        s.close();
    }
}