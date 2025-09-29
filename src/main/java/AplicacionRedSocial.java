//Mini red social (lista de adyacencia)

import java.util.*;

public class AplicacionRedSocial {
    static class Red {
        Map<String, Set<String>> adj = new HashMap<>();
        void addUser(String u){ adj.putIfAbsent(u, new HashSet<>()); }
        void addFriend(String a,String b){
            addUser(a); addUser(b);
            adj.get(a).add(b); adj.get(b).add(a);
        }
        Set<String> friends(String u){ return adj.getOrDefault(u, Collections.emptySet()); }
        void showAll(){ adj.forEach((k,v)-> System.out.println(k+" -> "+v)); }
    }

    public static void main(String[] args) {
        Red r = new Red();
        r.addFriend("PC1","PC2");
        r.addFriend("PC1","PC3");
        r.addFriend("PC2","PC4");
        r.addFriend("PC3","PC5");
        r.addFriend("PC4","PC6");
        r.addFriend("PC5","PC6");

        System.out.println("Conexiones de PC1: " + r.friends("PC1"));
        System.out.println("\nRed completa:");
        r.showAll();
    }
}
