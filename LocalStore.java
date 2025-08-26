/*     */ import java.rmi.RemoteException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Objects;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LocalStore
/*     */ {
/*  10 */   ArrayList<Topic> topics = new ArrayList<>();
/*     */ 
/*     */   
/*  13 */   ArrayList<String[]> topicFormat = (ArrayList)new ArrayList<>();
/*     */   
/*  15 */   ArrayList<Subscriber> subscriber = new ArrayList<>();
/*     */   
/*  17 */   ArrayList<String> publishers = new ArrayList<>();
/*     */ 
/*     */   
/*     */   public synchronized String create(String id, String name, String pName) {
/*  21 */     for (Topic topic : this.topics) {
/*     */       
/*  23 */       if (Objects.equals(topic.id, id))
/*     */       {
/*  25 */         return "error: topic id already exists";
/*     */       }
/*     */     } 
/*     */     
/*  29 */     this.topics.add(new Topic(id, name, pName));
/*  30 */     String[] topicFo = { id, name, pName };
/*  31 */     this.topicFormat.add(topicFo);
/*  32 */     return "success: topic created";
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized void publish(String id, String message) {
/*     */     try {
/*  38 */       int i = 0;
/*  39 */       while (i < this.subscriber.size()) {
/*     */ 
/*     */         
/*  42 */         for (Topic list : ((Subscriber)this.subscriber.get(i)).getSubscribeTopics()) {
/*     */           
/*  44 */           if (Objects.equals(list.id, id)) {
/*     */             
/*  46 */             System.out.println("local");
/*     */             
/*  48 */             String succ = ((Subscriber)this.subscriber.get(i)).obj.receiveMessage(list.id, list.name, message);
/*     */             
/*  50 */             if (succ.contains("error")) {
/*  51 */               this.subscriber.remove(i);
/*  52 */               i--;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*  57 */     } catch (RemoteException remoteException) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized int count(String id) {
/*  63 */     int count = 0;
/*  64 */     for (Subscriber sub : this.subscriber) {
/*     */       
/*  66 */       for (Topic list : sub.getSubscribeTopics()) {
/*     */         
/*  68 */         if (Objects.equals(list.id, id))
/*     */         {
/*  70 */           count++;
/*     */         }
/*     */       } 
/*     */     } 
/*  74 */     return count;
/*     */   }
/*     */   
/*     */   public synchronized String checkAccess(String tId, String pName) {
/*  78 */     for (Topic topic : this.topics) {
/*     */       
/*  80 */       if (Objects.equals(topic.id, tId)) {
/*     */         
/*  82 */         if (Objects.equals(topic.pName, pName))
/*     */         {
/*  84 */           return "success: " + topic.name;
/*     */         }
/*  86 */         return "error: topic does not belong to publisher";
/*     */       } 
/*     */     } 
/*  89 */     return "error: topic does not exist";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void removeSubscriber(String tId) {
/*     */     try {
/*  99 */       int i = 0;
/* 100 */       while (i < this.subscriber.size()) {
/*     */ 
/*     */         
/* 103 */         ArrayList<Topic> topicsList = ((Subscriber)this.subscriber.get(i)).getSubscribeTopics();
/*     */         
/* 105 */         int j = 0;
/* 106 */         while (j < topicsList.size()) {
/*     */           
/* 108 */           Topic list = topicsList.get(j);
/*     */ 
/*     */           
/* 111 */           if (Objects.equals(list.id, tId)) {
/*     */ 
/*     */             
/* 114 */             String succ = ((Subscriber)this.subscriber.get(i)).obj.receiveMessage(list.id, list.name, "the publisher closed");
/*     */             
/* 116 */             ((Subscriber)this.subscriber.get(i)).subscribeRemoveAll(j);
/*     */             
/* 118 */             if (succ.contains("error")) {
/* 119 */               this.subscriber.remove(i);
/* 120 */               i--;
/*     */             }  continue;
/*     */           } 
/* 123 */           j++;
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 130 */       i++;
/*     */     }
/* 132 */     catch (RemoteException e) {
/*     */       
/* 134 */       System.out.println(e.getMessage());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void delete(String tId) {
/* 141 */     for (int i = 0; i < this.topics.size(); i++) {
/*     */       
/* 143 */       if (Objects.equals(((Topic)this.topics.get(i)).id, tId)) {
/*     */         
/* 145 */         this.topics.remove(i);
/* 146 */         this.topicFormat.remove(i);
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized void removeAll(String pName) {
/*     */     try {
/* 155 */       int i = 0;
/* 156 */       while (i < this.subscriber.size() && this.subscriber.size() != 0) {
/*     */         
/* 158 */         ArrayList<Topic> topicsList = ((Subscriber)this.subscriber.get(i)).getSubscribeTopics();
/* 159 */         int j = 0;
/* 160 */         while (topicsList.size() != 0 && j < topicsList.size()) {
/*     */           
/* 162 */           Topic list = topicsList.get(j);
/* 163 */           if (Objects.equals(list.pName, pName)) {
/*     */ 
/*     */             
/* 166 */             String succ = ((Subscriber)this.subscriber.get(i)).obj.receiveMessage(list.id, list.name, "the publisher closed");
/*     */             
/* 168 */             ((Subscriber)this.subscriber.get(i)).subscribeRemoveAll(j);
/* 169 */             if (succ.contains("error")) {
/* 170 */               this.subscriber.remove(i);
/* 171 */               i--;
/*     */             }  continue;
/*     */           } 
/* 174 */           j++;
/*     */         } 
/*     */         
/* 177 */         i++;
/*     */       } 
/* 179 */     } catch (RemoteException e) {
/*     */       
/* 181 */       System.out.println(e.getMessage());
/*     */     }
/* 183 */     catch (Exception e) {
/*     */       
/* 185 */       System.out.println(e.getMessage());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void deleteAll(String pName) {
/* 192 */     int i = 0;
/* 193 */     while (i < this.topics.size()) {
/*     */       
/* 195 */       if (Objects.equals(((Topic)this.topics.get(i)).pName, pName)) {
/*     */         
/* 197 */         this.topics.remove(i);
/* 198 */         this.topicFormat.remove(i); continue;
/*     */       } 
/* 200 */       i++;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized ArrayList<String[]> getAllTopic() {
/* 207 */     return this.topicFormat;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized int checkNumberofPublisher() {
/* 213 */     return this.publishers.size();
/*     */   }
/*     */   
/*     */   public synchronized int checkNumberofSubscriber() {
/* 217 */     return this.subscriber.size();
/*     */   }
/*     */   
/*     */   public synchronized String checkexistPublisher(String pName) {
/* 221 */     for (String publisher : this.publishers) {
/*     */       
/* 223 */       if (Objects.equals(publisher, pName))
/*     */       {
/* 225 */         return "error: same name";
/*     */       }
/*     */     } 
/*     */     
/* 229 */     return "success: success join the system";
/*     */   }
/*     */ }


