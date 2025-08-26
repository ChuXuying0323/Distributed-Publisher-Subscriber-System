import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;

public interface BrokerInterface extends Remote {
  String createTopic(String paramString1, String paramString2, String paramString3) throws RemoteException;
  
  String publishEvent(String paramString1, String paramString2, String paramString3) throws RemoteException;
  
  String showCount(String paramString1, String paramString2) throws RemoteException;
  
  ArrayList<String> showCount(String paramString) throws RemoteException;
  
  String deleteTopic(String paramString1, String paramString2) throws RemoteException;
  
  String deleteAllTopics(String paramString) throws RemoteException;
  
  String newPublisher(String paramString) throws RemoteException;
  
  ArrayList<String[]> listTopics() throws RemoteException;
  
  String subscribe(String paramString1, String paramString2) throws RemoteException;
  
  ArrayList<String[]> showCurrent(String paramString) throws RemoteException;
  
  String unsubscribe(String paramString1, String paramString2) throws RemoteException;
  
  String deleteAll(String paramString) throws RemoteException;
  
  String newSubscriber(String paramString) throws RemoteException;
}


