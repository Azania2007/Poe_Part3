public class Login {

    private String Username;
    private String Password;
    private String FirstName;
    private String LastName;
    private boolean loggedIn=false;

    //Registration

    public String registerUser(String FirstName,String LastName,String Username,String Password) {
        this.FirstName = FirstName;
        this.LastName = LastName;

        if (!checkUsername(Username)) {
            return "Username is not correctly formatted,please ensure that the password" + "contains an underscore and is no more than five characters before the" + "Underscore.";
        }
        if (!checkPasswordComplexity(Password)) {
            return "Password is not correctly formatted,please ensure that the password" + "contains at least 8 characters,a a capital letter,a number, and a" + "special character.";
        }
        this.Username = Username;
        this.Password = Password;
        return "Username and password successfully captured.";
    }
    //Username must contain "_" and the part before it must be <=5 characters.
    public boolean checkUsername(String Username) {
        if (Username ==null || !Username.contains("_")) return false;
        int underscoreIdx = Username.indexOf("_");
        return underscoreIdx <= 5;
    }
    //password must have at least 8 chars,has uppercase,has digits, has special character.
    public boolean checkPasswordComplexity(String Password) {
        if (Password == null || Password.length() < 8) return false;
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        for (char c : Password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper=true;
            else if (Character.isDigit(c)) hasDigit=true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial=true ;
        }
        return hasUpper && hasDigit && hasSpecial;
    }
    //Attempts login. Returns a welcome string or failure message.
    public String loginUser(String Username,String Password) {
        if (this.Username == null) {
            return "No registered user found.Please register first.";
        }
        if (this.Username.equals(Username) && this.Password.equals(Password)) {
            loggedIn = true;
            return "Welcome back"+" " + FirstName + " " + LastName + "!It is great to see you again.";
        }
        loggedIn = false;
        return "Username or password incorrect,please try again.";
    }
    //Returns true if a user is currently logged in


    public boolean isLoggedIn() {
        return loggedIn;
    }
  public String getFirstName() { return FirstName; }
  public String getLastName()  {  return LastName; }
  public String getUsername()  {  return Username; }
    }
