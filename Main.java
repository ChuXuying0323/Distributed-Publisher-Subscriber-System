/*    */ import java.rmi.RemoteException;
/*    */ import java.rmi.registry.LocateRegistry;
/*    */ import java.rmi.registry.Registry;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Main
/*    */ {
/*    */   public static void main(String[] args) throws RemoteException {
/* 12 */     if (args.length == 2) {
/*    */       
/*    */       try {
/* 15 */         LocateRegistry.createRegistry(Integer.parseInt(args[0]));
/* 16 */       } catch (RemoteException e) {
/* 17 */         System.out.println(e.getMessage());
/* 18 */         System.exit(1);
/*    */       } 
/*    */     }
/*    */ 
/*    */     
/* 23 */     Registry registry = LocateRegistry.getRegistry(args[1], Integer.parseInt(args[0]));
/*    */ 
/*    */     
/* 26 */     LocalStore localStore = new LocalStore();
/*    */     
/* 28 */     Network network = new Network(localStore, Integer.parseInt(args[0]));
/*    */     
/* 30 */     Broker obj = new Broker(args[args.length - 1], localStore, network, Integer.parseInt(args[0]));
/*    */ 
/*    */     
/*    */     try {
/* 34 */       registry.bind(args[args.length - 1], obj);
/*    */       
/* 36 */       registry.bind(args[args.length - 1] + "_network", network);
/*    */ 
/*    */       
/*    */       try {
/* 40 */         if (args.length > 2) {
/* 41 */           for (int i = 1; i < args.length - 1; i++)
/*    */           {
/* 43 */             NetworkInterface obj0 = (NetworkInterface)registry.lookup(args[i] + "_network");
/* 44 */             network.newBroker(args[i] + "_network");
/* 45 */             obj0.newBroker(args[args.length - 1] + "_network");
/*    */           }
/*    */         
/*    */         }
/*    */       }
/* 50 */       catch (Exception e) {
/* 51 */         System.out.println("error " + e.getMessage());
/* 52 */         System.exit(1);
/*    */       } 
/* 54 */       System.out.println("bind success");
/*    */     
/*    */     }
/* 57 */     catch (Exception e) {
/* 58 */       System.out.println(e.getMessage());
/* 59 */       System.exit(1);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\WeChat Files\wxid_1daqdzcbbtz322\FileStorage\File\2024-10\assignment2_d0e75aff_副本\assignment2_d0e75aff_鍓湰\bin\!\Main.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */