import java.util.*;
public class Order {
    private String orderId;
    private String productName;
    private int quantity;
    private int individualValue;
    private int totalValue;
    private int taxes;
    private int exemptions;
    public Order(String orderId,String productName,int quantity,int individualValue, int totalValue,int taxes, int exemptions){
        this.orderId=orderId;
        this.productName=productName;
        this.quantity=quantity;
        this.individualValue=individualValue;
        this.totalValue=totalValue;
        this.taxes=taxes;
        this.exemptions=exemptions;
    }

    public boolean equals(Object o){
        if(this.getClass()!=o.getClass()){
            return false;
        }
        Order temp = (Order)o;
        if(this.orderId.equals (temp.orderId))
             return true;
        else
            return false;
    }


    public int HashCode() {
        /*private int prime = 17;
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
    }*/
        return 1;
    }
}
 /*public class PrimePasswordEncryption {
        private int prime = 17;
        private int prime_adder = 23;

        public static List<Integer> encrypt(String password) {
            List<Integer> encrypted = new ArrayList<>();
            for (char ch : password.toCharArray()) {
                int ascii = (int) ch;
                // Encryption formula: (ascii * prime) + prime_adder
                encrypted.add(ascii * prime + prime_adder);
            }
            return encrypted;
        }

        public static String decrypt(List<Integer> encrypted) {
            StringBuilder decrypted = new StringBuilder();
            for (int val : encrypted) {
                int ascii = (val - prime_adder) / prime;
                decrypted.append((char) ascii);
            }
            return decrypted.toString();
        }

     */
