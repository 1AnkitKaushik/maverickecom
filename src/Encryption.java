import java.util.*;

public class Encryption {
     private int prime = 17;
     private int prime_adder = 23;

     public List<Integer> encrypt(String password) {
         List<Integer> encrypted = new ArrayList<>();
         for (char ch : password.toCharArray()) {
             int ascii = (int) ch;
             // Encryption formula: (ascii * prime) + prime_adder
             encrypted.add(ascii * prime + prime_adder);
         }
         return encrypted;
     }

     public String decrypt(List<Integer> encrypted) {
         StringBuilder decrypted = new StringBuilder();
         for (int val : encrypted) {
             int ascii = (val - prime_adder) / prime;
             decrypted.append((char) ascii);
         }
         return decrypted.toString();
     }
 }
