import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;

public interface NetworkInterface extends Remote {
  void newBroker(String paramString) throws RemoteException;
  
  void notifyMessageGlobal(String paramString1, String paramString2) throws RemoteException;
  
  int showCountGlobal(String paramString) throws RemoteException;
  
  void removeSubGlobal(String paramString) throws RemoteException;
  
  void removeAllSubGlobal(String paramString) throws RemoteException;
  
  ArrayList<String[]> listTopicsGlobal() throws RemoteException;
  
  int checkUniqueTopic(String paramString) throws RemoteException;
  
  int checkNumSubscriber() throws RemoteException;
  
  int checkNumPublisher() throws RemoteException;
  
  String checkPublisher(String paramString) throws RemoteException;
}


/* Location:              D:\Program Files (x86)\WeChat Files\wxid_1daqdzcbbtz322\FileStorage\File\2024-10\assignment2_d0e75aff_副本\assignment2_d0e75aff_鍓湰\bin\!\NetworkInterface.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */