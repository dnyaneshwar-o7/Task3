package TightCouplingExample;

public class UserManger {
    public UserDatabase userDatabase=new UserDatabase();
    public String getuserinfo(){
        return userDatabase.getuserdeatils();

    }
}
