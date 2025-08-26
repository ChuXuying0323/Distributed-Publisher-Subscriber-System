/*    */ import java.rmi.RemoteException;
/*    */ import java.rmi.registry.LocateRegistry;
/*    */ import java.rmi.registry.Registry;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Arrays;
/*    */ import java.util.Objects;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Subscriber
/*    */ {
/*    */   String name;
/*    */   SubscriberInterface obj;
/* 15 */   private ArrayList<Topic> subscribeTopics = new ArrayList<>();
/*    */   
/* 17 */   private ArrayList<String[]> subscriberTopicsFormat = (ArrayList)new ArrayList<>();
/*    */   
/*    */   public Subscriber(String name, Registry registrys) throws RemoteException {
/* 20 */     Registry registry = LocateRegistry.getRegistry("localhost", 8080);
/*    */     
/* 22 */     this.name = name;
/*    */     
/*    */     try {
/* 25 */       System.out.println(Arrays.toString((Object[])registry.list()));
/* 26 */       this.obj = (SubscriberInterface)registry.lookup(name);
/* 27 */       System.out.println(this.obj);
/* 28 */     } catch (Exception e) {
/* 29 */       System.out.println(e.getMessage());
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public synchronized String subscribeNewTopic(Topic topic) {
/* 37 */     for (Topic current : this.subscribeTopics) {
/*    */       
/* 39 */       if (Objects.equals(current.id, topic.id))
/*    */       {
/* 41 */         return "error: Already subscribed to this topic";
/*    */       }
/*    */     } 
/*    */ 
/*    */     
/* 46 */     this.subscribeTopics.add(topic);
/* 47 */     String[] topicFo = { topic.id, topic.name, topic.pName };
/* 48 */     this.subscriberTopicsFormat.add(topicFo);
/*    */     
/* 50 */     return "success: subcribe success";
/*    */   }
/*    */   
/*    */   public synchronized void subscribeUpdateTopic(String id) {
/* 54 */     for (int i = 0; i < this.subscribeTopics.size(); i++) {
/*    */       
/* 56 */       if (Objects.equals(((Topic)this.subscribeTopics.get(i)).id, id)) {
/*    */         
/* 58 */         this.subscribeTopics.remove(i);
/* 59 */         this.subscriberTopicsFormat.remove(i);
/*    */         break;
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public synchronized void subscribeRemoveAll(int indexs) {
/* 66 */     this.subscribeTopics.remove(indexs);
/* 67 */     this.subscriberTopicsFormat.remove(indexs);
/*    */   }
/*    */   
/*    */   public synchronized ArrayList<Topic> getSubscribeTopics() {
/* 71 */     return this.subscribeTopics;
/*    */   }
/*    */   
/*    */   public synchronized ArrayList<String[]> getSubscribeTopicsFormat() {
/* 75 */     return this.subscriberTopicsFormat;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\WeChat Files\wxid_1daqdzcbbtz322\FileStorage\File\2024-10\assignment2_d0e75aff_副本\assignment2_d0e75aff_鍓湰\bin\!\Subscriber.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */