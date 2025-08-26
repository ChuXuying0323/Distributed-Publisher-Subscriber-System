/*    */ import java.rmi.RemoteException;
/*    */ import java.rmi.registry.LocateRegistry;
/*    */ import java.rmi.registry.Registry;
/*    */ import java.rmi.server.UnicastRemoteObject;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Objects;
/*    */ 
/*    */ 
/*    */ public class Network
/*    */   extends UnicastRemoteObject
/*    */   implements NetworkInterface
/*    */ {
/* 13 */   ArrayList<NetworkInterface> otherBrokers = new ArrayList<NetworkInterface>()
/*    */     {
/*    */     
/*    */     };
/*    */   
/*    */   private final Registry registry;
/*    */   
/*    */   LocalStore localStore;
/*    */ 
/*    */   
/*    */   public Network(LocalStore localStore, int port) throws RemoteException {
/* 24 */     this.localStore = localStore;
/* 25 */     this.registry = LocateRegistry.getRegistry(port);
/*    */   }
/*    */   
/*    */   public void newBroker(String name) throws RemoteException {
/*    */     try {
/* 30 */       NetworkInterface obj = (NetworkInterface)this.registry.lookup(name);
/* 31 */       this.otherBrokers.add(obj);
/* 32 */     } catch (Exception e) {
/* 33 */       System.out.println(e.getMessage());
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ArrayList<String[]> listTopicsGlobal() throws RemoteException {
/* 48 */     return this.localStore.getAllTopic();
/*    */   }
/*    */ 
/*    */   
/*    */   public int checkUniqueTopic(String id) throws RemoteException {
/* 53 */     for (Topic topic : this.localStore.topics) {
/*    */       
/* 55 */       if (Objects.equals(topic.id, id))
/*    */       {
/* 57 */         return -1;
/*    */       }
/*    */     } 
/* 60 */     return 1;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void notifyMessageGlobal(String id, String message) throws RemoteException {
/* 66 */     this.localStore.publish(id, message);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int showCountGlobal(String id) throws RemoteException {
/* 72 */     return this.localStore.count(id);
/*    */   }
/*    */ 
/*    */   
/*    */   public void removeSubGlobal(String id) throws RemoteException {
/* 77 */     this.localStore.removeSubscriber(id);
/*    */   }
/*    */ 
/*    */   
/*    */   public void removeAllSubGlobal(String pName) throws RemoteException {
/* 82 */     this.localStore.removeAll(pName);
/*    */   }
/*    */   
/*    */   public int checkNumPublisher() throws RemoteException {
/* 86 */     return this.localStore.checkNumberofPublisher();
/*    */   }
/*    */   
/*    */   public int checkNumSubscriber() throws RemoteException {
/* 90 */     return this.localStore.checkNumberofSubscriber();
/*    */   }
/*    */   
/*    */   public String checkPublisher(String pName) throws RemoteException {
/* 94 */     return this.localStore.checkexistPublisher(pName);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\WeChat Files\wxid_1daqdzcbbtz322\FileStorage\File\2024-10\assignment2_d0e75aff_副本\assignment2_d0e75aff_鍓湰\bin\!\Network.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */