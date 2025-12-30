import java.util.*;

public class Lists {
    UserInfo userInfo;
    AccountDetails accountDetails;
    List<Order> orders = new ArrayList<>();
    List<WishListItems> wishlist = new ArrayList<>();
    List<Transaction> transactions = new ArrayList<>();

    public Lists(UserInfo userinfo,AccountDetails accountDetails ){
        this.userInfo=userinfo;
        this.accountDetails=accountDetails;
    }
}
