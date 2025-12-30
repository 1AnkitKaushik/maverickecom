import com.sun.jdi.connect.Connector;

import java.util.*;
public class Transaction {
    private String transactionId;
    private int amount;
    private String mode;
    private Date date;
    private String productId;
    public  Transaction(String transactionId,int amount,String mode, Date date, String productId){
        this.transactionId= transactionId;
        this.amount=amount;
        this.mode=mode;
        this.date =date;
        this.productId=productId;
    }
}
