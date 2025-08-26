/*     */ import java.rmi.RemoteException;
/*     */ import java.rmi.registry.LocateRegistry;
/*     */ import java.rmi.registry.Registry;
/*     */ import java.rmi.server.UnicastRemoteObject;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Objects;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Broker
/*     */   extends UnicastRemoteObject
/*     */   implements BrokerInterface
/*     */ {
/*     */   private String name;
/*     */   private LocalStore localStore;
/*     */   private Network network;
/*     */   Registry registry;
/*     */   
/*     */   public Broker(String name, LocalStore localStore, Network network, int port) throws RemoteException {
/*  23 */     this.name = name;
/*  24 */     this.localStore = localStore;
/*  25 */     this.network = network;
/*  26 */     this.registry = LocateRegistry.getRegistry(port);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String createTopic(String id, String name, String pName) throws RemoteException {
/*  33 */     for (NetworkInterface broker : this.network.otherBrokers) {
/*     */       try {
/*  35 */         int result = broker.checkUniqueTopic(id);
/*  36 */         if (result == -1) {
/*  37 */           return "error: topic id already exists";
/*     */         }
/*  39 */       } catch (Exception e) {
/*  40 */         return "error:  add failed";
/*     */       } 
/*     */     } 
/*  43 */     return this.localStore.create(id, name, pName);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String publishEvent(String tId, String pName, String message) throws RemoteException {
/*  49 */     String result = this.localStore.checkAccess(tId, pName);
/*     */ 
/*     */     
/*  52 */     if (result.contains("error")) return result;
/*     */ 
/*     */     
/*     */     try {
/*  56 */       this.localStore.publish(tId, message);
/*  57 */       System.out.println("publish success");
/*     */ 
/*     */       
/*  60 */       for (NetworkInterface broker : this.network.otherBrokers) {
/*  61 */         broker.notifyMessageGlobal(tId, message);
/*     */       }
/*     */       
/*  64 */       return "success";
/*     */     
/*     */     }
/*  67 */     catch (RemoteException e) {
/*  68 */       return "error: publish failed";
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String showCount(String tId, String pName) throws RemoteException {
/*     */     try {
/*  77 */       String result = this.localStore.checkAccess(tId, pName);
/*     */       
/*  79 */       if (result.contains("error")) return result;
/*     */       
/*  81 */       String[] results = result.split(":");
/*     */       
/*  83 */       int value = this.localStore.count(tId);
/*     */ 
/*     */       
/*  86 */       for (NetworkInterface broker : this.network.otherBrokers) {
/*     */         
/*  88 */         int others = broker.showCountGlobal(tId);
/*  89 */         value += others;
/*     */       } 
/*  91 */       return "success " + value + " " + results[1];
/*     */     }
/*  93 */     catch (RemoteException e) {
/*  94 */       return "error: get count failed";
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ArrayList<String> showCount(String pName) throws RemoteException {
/* 101 */     ArrayList<Topic> topics = this.localStore.topics;
/* 102 */     ArrayList<String> results = new ArrayList<>();
/*     */     
/* 104 */     for (Topic topic : topics) {
/* 105 */       if (Objects.equals(topic.pName, pName)) {
/* 106 */         String result = showCount(topic.id, pName);
/* 107 */         if (result.contains("success")) {
/* 108 */           result = result + " " + result;
/*     */         } else {
/* 110 */           result = result + " for topic " + result;
/*     */         } 
/* 112 */         results.add(result);
/*     */       } 
/*     */     } 
/* 115 */     return results;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String deleteTopic(String tId, String pName) throws RemoteException {
/*     */     try {
/* 124 */       String result = this.localStore.checkAccess(tId, pName);
/*     */       
/* 126 */       if (result.contains("error")) return result;
/*     */ 
/*     */       
/* 129 */       this.localStore.removeSubscriber(tId);
/*     */       
/* 131 */       this.localStore.delete(tId);
/*     */       
/* 133 */       for (NetworkInterface broker : this.network.otherBrokers) {
/* 134 */         broker.removeSubGlobal(tId);
/*     */       }
/*     */       
/* 137 */       return "success: topic deleted";
/*     */     }
/* 139 */     catch (RemoteException remoteException) {
/*     */       
/* 141 */       return "error: delete failed";
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String deleteAllTopics(String pName) throws RemoteException {
/*     */     try {
/* 150 */       this.localStore.removeAll(pName);
/*     */       
/* 152 */       this.localStore.deleteAll(pName);
/*     */       
/* 154 */       for (NetworkInterface broker : this.network.otherBrokers) {
/* 155 */         broker.removeAllSubGlobal(pName);
/*     */       }
/*     */       
/* 158 */       this.localStore.publishers.remove(pName);
/* 159 */       return "success";
/*     */     
/*     */     }
/* 162 */     catch (RemoteException remoteException) {
/* 163 */       return "error: delete failed";
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String newPublisher(String pName) throws RemoteException {
/* 169 */     int numberP = this.localStore.checkNumberofPublisher();
/* 170 */     String result = this.localStore.checkexistPublisher(pName);
/*     */     
/* 172 */     if (result.contains("error")) {
/* 173 */       return result;
/*     */     }
/*     */     
/* 176 */     for (NetworkInterface broker : this.network.otherBrokers) {
/* 177 */       numberP += broker.checkNumPublisher();
/* 178 */       String oResult = broker.checkPublisher(pName);
/* 179 */       if (oResult.contains("error")) {
/* 180 */         return oResult;
/*     */       }
/*     */     } 
/*     */     
/* 184 */     if (numberP < 5) {
/* 185 */       this.localStore.publishers.add(pName);
/* 186 */       return "success: success join the system";
/*     */     } 
/*     */     
/* 189 */     return "error: too many publishers";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArrayList<String[]> listTopics() throws RemoteException {
/*     */     try {
/* 197 */       ArrayList<String[]> topicsList = (ArrayList)new ArrayList<>();
/* 198 */       topicsList.addAll(this.localStore.getAllTopic());
/* 199 */       System.out.println("local " + topicsList.size());
/*     */       
/* 201 */       for (NetworkInterface broker : this.network.otherBrokers) {
/* 202 */         System.out.println("broker " + broker.listTopicsGlobal().size());
/* 203 */         topicsList.addAll(broker.listTopicsGlobal());
/* 204 */         System.out.println(topicsList.size());
/*     */       } 
/* 206 */       System.out.println("total: " + topicsList.size());
/* 207 */       return topicsList;
/*     */     }
/* 209 */     catch (RemoteException e) {
/* 210 */       return (ArrayList)new ArrayList<>();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String subscribe(String tId, String sName) throws RemoteException {
/* 218 */     boolean exist = false;
/* 219 */     Topic sTopic = null;
/*     */ 
/*     */     
/* 222 */     ArrayList<String[]> topics = listTopics();
/*     */     
/* 224 */     for (String[] topic : topics) {
/* 225 */       if (Objects.equals(topic[0], tId)) {
/* 226 */         exist = true;
/* 227 */         sTopic = new Topic(topic[0], topic[1], topic[2]);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 232 */     if (!exist) {
/* 233 */       return "error: topic not found";
/*     */     }
/*     */     
/* 236 */     for (int i = 0; i < this.localStore.subscriber.size(); i++) {
/* 237 */       if (Objects.equals(((Subscriber)this.localStore.subscriber.get(i)).name, sName)) {
/* 238 */         return ((Subscriber)this.localStore.subscriber.get(i)).subscribeNewTopic(sTopic);
/*     */       }
/*     */     } 
/*     */     
/* 242 */     return "error: subscribe failed";
/*     */   }
/*     */   
/*     */   public ArrayList<String[]> showCurrent(String subscriberName) throws RemoteException {
/* 246 */     for (Subscriber subscriber : this.localStore.subscriber) {
/*     */ 
/*     */       
/* 249 */       if (Objects.equals(subscriber.name, subscriberName)) {
/* 250 */         return subscriber.getSubscribeTopicsFormat();
/*     */       }
/*     */     } 
/* 253 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String unsubscribe(String tId, String sName) throws RemoteException {
/* 259 */     boolean exist = false;
/*     */     
/* 261 */     ArrayList<String[]> topics = listTopics();
/* 262 */     for (String[] topic : topics) {
/* 263 */       if (Objects.equals(topic[0], tId)) {
/* 264 */         exist = true;
/*     */       }
/*     */     } 
/*     */     
/* 268 */     if (!exist) {
/* 269 */       return "error: topic not found";
/*     */     }
/*     */     
/* 272 */     for (Subscriber subscriber : this.localStore.subscriber) {
/* 273 */       if (Objects.equals(subscriber.name, sName)) {
/* 274 */         for (int i = 0; i < subscriber.getSubscribeTopics().size(); i++) {
/* 275 */           if (Objects.equals(((Topic)subscriber.getSubscribeTopics().get(i)).id, tId)) {
/* 276 */             subscriber.subscribeUpdateTopic(tId);
/* 277 */             return "success";
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/* 282 */     return "error: unsubscribe failed";
/*     */   }
/*     */ 
/*     */   
/*     */   public String deleteAll(String sName) throws RemoteException {
/* 287 */     for (int i = 0; i < this.localStore.subscriber.size(); i++) {
/* 288 */       if (Objects.equals(((Subscriber)this.localStore.subscriber.get(i)).name, sName)) {
/* 289 */         this.localStore.subscriber.remove(i);
/* 290 */         return "success";
/*     */       } 
/*     */     } 
/* 293 */     return "error : delete failed";
/*     */   }
/*     */ 
/*     */   
/*     */   public String newSubscriber(String sName) throws RemoteException {
/* 298 */     int numberS = this.localStore.checkNumberofSubscriber();
/*     */     
/* 300 */     for (NetworkInterface broker : this.network.otherBrokers) {
/* 301 */       numberS += broker.checkNumSubscriber();
/*     */     }
/*     */ 
/*     */     
/* 305 */     if (numberS < 10) {
/* 306 */       Subscriber subscriber = new Subscriber(sName, this.registry);
/* 307 */       this.localStore.subscriber.add(subscriber);
/* 308 */       return "success: success join the system";
/*     */     } 
/*     */     
/* 311 */     return "error: too many subscribers";
/*     */   }
/*     */ }


