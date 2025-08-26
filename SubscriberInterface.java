import java.rmi.Remote;
import java.rmi.RemoteException;

public interface SubscriberInterface extends Remote {
  String receiveMessage(String paramString1, String paramString2, String paramString3) throws RemoteException;
}


/* Location:              D:\Program Files (x86)\WeChat Files\wxid_1daqdzcbbtz322\FileStorage\File\2024-10\assignment2_d0e75aff_副本\assignment2_d0e75aff_鍓湰\bin\!\SubscriberInterface.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */