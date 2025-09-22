//4 types:Public,private,Protected,Default
//Public
class AccessModifiers{//now this class is public and accessible to everyone
    public String name;//now this is accessable to everyone 
    protected String email;//now it is accessible in whole file but not outside the file
    private String password;//only be accessed by the class
    //to access private variable,method or anything you make functions for that
    //getters:to give ; setters:to set

    public String getPassword(){
        return this.password;
    }
    public void setPassword(String newPassword){
        this.password=newPassword;
    }

    public static void main(String[] args) {
        AccessModifiers account1 = new AccessModifiers();
       account1.name="rames";
       account1.email="adf@ds.cid";
       account1.setPassword("New password:"+"asdf");//to set password
       System.out.println(account1.getPassword());//to get password
        
      
    }
}