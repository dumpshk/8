import java.net.*;
import java.io.*;
import java.util.*;

class Sender {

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
        Socket s = new Socket("localhost",5000);
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter message: ");
        String msg = sc.nextLine();
        String hash = md5(msg);
        DataOutputStream out =
                new DataOutputStream(s.getOutputStream());
        out.writeUTF(msg);
        out.writeUTF(hash);
        System.out.println("Hash Sent: " + hash); 
        s.close();
    }
}