public class Studentinfo {
        String name;
        String email;
        String password;
        String rollno;
        String dob;

    void setName(String name){
        this.name = name;
    }
    void setEmail(String email){
        this.email=email;
    }
    void setPassword(String password){
        this.password=password;
    }
    void setRollno(String rollno){
        this.rollno=rollno;
    }
    void setDob(String dob){
        this.dob=dob;
    }
    String getName(){
        return name;
    }
    String getEmail(){
        return email;
    }
    String getPassword(){
        return password;
    }
    String getRollno(){
        return rollno;
    }
    String getDob(){
        return dob;
    }
}
