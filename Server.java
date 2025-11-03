/***********************************************************************
 * Module:  Server.java
 * Author:  Abdoulaye Wade
 * Purpose: Defines the Class Server
 ***********************************************************************/

import java.util.*;

/** @pdOid 800f2b78-28e1-4a8b-b5f4-51e8344bfd8a */
public class Server extends Utulisateurs {
   /** @pdOid c6542623-eccd-46f7-9522-1a1f261931cf */
   private int idServer;
   
   /** @pdRoleInfo migr=no name=Commande assc=association6 coll=java.util.Collection impl=java.util.HashSet mult=1..* */
   public java.util.Collection<Commande> commande;
   
   /** @pdOid 14545aea-c7ae-411c-bfdc-eda3894b1597 */
   public void prendreCommande() {
      // TODO: implement
   }
   
   /** @pdOid 58816784-6f07-48f1-b114-905df0137e18 */
   public void envoyerCuisine() {
      // TODO: implement
   }
   
   /** @pdOid 5db7738e-2e4a-4b03-b214-806270a85cd2 */
   public void consulterEtatPlat() {
      // TODO: implement
   }
   
   /** @pdOid bffb17d0-ef9d-452d-acc7-f6bc0a59f537 */
   public void gererTable() {
      // TODO: implement
   }
   
   /** @pdOid eff32219-bc21-4cc9-9a4b-d14c316271c3 */
   public void editerAddition() {
      // TODO: implement
   }
   
   /** @pdOid 74cfa81a-676e-4940-b3c0-b3d1e204a8a8 */
   public void encaisserPayement() {
      // TODO: implement
   }
   
   
   /** @pdGenerated default getter */
   public java.util.Collection<Commande> getCommande() {
      if (commande == null)
         commande = new java.util.HashSet<Commande>();
      return commande;
   }
   
   /** @pdGenerated default iterator getter */
   public java.util.Iterator getIteratorCommande() {
      if (commande == null)
         commande = new java.util.HashSet<Commande>();
      return commande.iterator();
   }
   
   /** @pdGenerated default setter
     * @param newCommande */
   public void setCommande(java.util.Collection<Commande> newCommande) {
      removeAllCommande();
      for (java.util.Iterator iter = newCommande.iterator(); iter.hasNext();)
         addCommande((Commande)iter.next());
   }
   
   /** @pdGenerated default add
     * @param newCommande */
   public void addCommande(Commande newCommande) {
      if (newCommande == null)
         return;
      if (this.commande == null)
         this.commande = new java.util.HashSet<Commande>();
      if (!this.commande.contains(newCommande))
         this.commande.add(newCommande);
   }
   
   /** @pdGenerated default remove
     * @param oldCommande */
   public void removeCommande(Commande oldCommande) {
      if (oldCommande == null)
         return;
      if (this.commande != null)
         if (this.commande.contains(oldCommande))
            this.commande.remove(oldCommande);
   }
   
   /** @pdGenerated default removeAll */
   public void removeAllCommande() {
      if (commande != null)
         commande.clear();
   }

}