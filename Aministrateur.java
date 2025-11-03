/***********************************************************************
 * Module:  Aministrateur.java
 * Author:  Abdoulaye Wade
 * Purpose: Defines the Class Aministrateur
 ***********************************************************************/

import java.util.*;

/** @pdOid e9a41a22-3abe-4494-bf8b-aba127fd0cfc */
public class Aministrateur extends Utulisateurs {
   /** @pdOid 62693e6c-186c-4424-a225-4dc618128722 */
   private int idAdmin;
   
   /** @pdRoleInfo migr=no name=Server assc=association8 coll=java.util.Collection impl=java.util.HashSet mult=1..* */
   public java.util.Collection<Server> server;
   /** @pdRoleInfo migr=no name=Caissier assc=association9 coll=java.util.Collection impl=java.util.HashSet mult=1..* */
   public java.util.Collection<Caissier> caissier;
   
   /** @pdOid 6fd04f64-8ac9-429e-9ce4-ac67d5905702 */
   public void ajouterEmployer() {
      // TODO: implement
   }
   
   /** @pdOid 4ef559e8-9c97-4274-9154-c3b6fd39c398 */
   public void supprimerEmployer() {
      // TODO: implement
   }
   
   /** @pdOid 58b3dfe5-0d9e-48f2-a45a-dc5eb37390c0 */
   public void modifierEmployer() {
      // TODO: implement
   }
   
   /** @pdOid c6e1169f-7ac9-42c1-9110-f62b6cc9173b */
   public void gererMenu() {
      // TODO: implement
   }
   
   /** @pdOid f96db9f0-ae31-4ae2-b461-d20d6ff3d842 */
   public void gererPlats() {
      // TODO: implement
   }
   
   /** @pdOid 73895e20-a891-4979-8b95-95449dc94858 */
   public void gererStock() {
      // TODO: implement
   }
   
   /** @pdOid 340ec698-e707-49a4-b7a5-542b36b73bb7 */
   public void consulterVente() {
      // TODO: implement
   }
   
   /** @pdOid 68c686f6-68d5-4498-b57b-6024cc4d4e1d */
   public void consulterStas() {
      // TODO: implement
   }
   
   /** @pdOid e40d3f00-d25d-41f4-a993-4db2e3555b9a */
   public void superViserReservation() {
      // TODO: implement
   }
   
   /** @pdOid 281071d0-c20c-4143-9381-bb1d03544e67 */
   public void superViserLivraison() {
      // TODO: implement
   }
   
   
   /** @pdGenerated default getter */
   public java.util.Collection<Server> getServer() {
      if (server == null)
         server = new java.util.HashSet<Server>();
      return server;
   }
   
   /** @pdGenerated default iterator getter */
   public java.util.Iterator getIteratorServer() {
      if (server == null)
         server = new java.util.HashSet<Server>();
      return server.iterator();
   }
   
   /** @pdGenerated default setter
     * @param newServer */
   public void setServer(java.util.Collection<Server> newServer) {
      removeAllServer();
      for (java.util.Iterator iter = newServer.iterator(); iter.hasNext();)
         addServer((Server)iter.next());
   }
   
   /** @pdGenerated default add
     * @param newServer */
   public void addServer(Server newServer) {
      if (newServer == null)
         return;
      if (this.server == null)
         this.server = new java.util.HashSet<Server>();
      if (!this.server.contains(newServer))
         this.server.add(newServer);
   }
   
   /** @pdGenerated default remove
     * @param oldServer */
   public void removeServer(Server oldServer) {
      if (oldServer == null)
         return;
      if (this.server != null)
         if (this.server.contains(oldServer))
            this.server.remove(oldServer);
   }
   
   /** @pdGenerated default removeAll */
   public void removeAllServer() {
      if (server != null)
         server.clear();
   }
   /** @pdGenerated default getter */
   public java.util.Collection<Caissier> getCaissier() {
      if (caissier == null)
         caissier = new java.util.HashSet<Caissier>();
      return caissier;
   }
   
   /** @pdGenerated default iterator getter */
   public java.util.Iterator getIteratorCaissier() {
      if (caissier == null)
         caissier = new java.util.HashSet<Caissier>();
      return caissier.iterator();
   }
   
   /** @pdGenerated default setter
     * @param newCaissier */
   public void setCaissier(java.util.Collection<Caissier> newCaissier) {
      removeAllCaissier();
      for (java.util.Iterator iter = newCaissier.iterator(); iter.hasNext();)
         addCaissier((Caissier)iter.next());
   }
   
   /** @pdGenerated default add
     * @param newCaissier */
   public void addCaissier(Caissier newCaissier) {
      if (newCaissier == null)
         return;
      if (this.caissier == null)
         this.caissier = new java.util.HashSet<Caissier>();
      if (!this.caissier.contains(newCaissier))
         this.caissier.add(newCaissier);
   }
   
   /** @pdGenerated default remove
     * @param oldCaissier */
   public void removeCaissier(Caissier oldCaissier) {
      if (oldCaissier == null)
         return;
      if (this.caissier != null)
         if (this.caissier.contains(oldCaissier))
            this.caissier.remove(oldCaissier);
   }
   
   /** @pdGenerated default removeAll */
   public void removeAllCaissier() {
      if (caissier != null)
         caissier.clear();
   }

}