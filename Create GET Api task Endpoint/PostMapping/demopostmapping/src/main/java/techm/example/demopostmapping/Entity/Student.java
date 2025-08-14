package techm.example.demopostmapping.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Student_details")
public class Student {

    @Id
    Integer Sid;

    String Sname;
    String Sadd;


    // public Student() {}

    public Student(Integer Sid, String Sname, String Sadd) {
        this.Sid = Sid;
        this.Sname = Sname;
        this.Sadd = Sadd;
    }

    public void setSid(Integer Sid) {
        this.Sid = Sid;
    }

    public void setSname(String Sname) {
        this.Sname = Sname;
    }

    public void setSadd(String Sadd) {
        this.Sadd = Sadd;
    }

    public Integer getSid() {
        return Sid;
    }

    public String getSname() {
        return Sname;
    }

    public String getSadd() {
        return Sadd;
    }

    @Override
    public String toString() {
        return "Student [Sid=" + Sid + ", Sname=" + Sname + ", Sadd=" + Sadd + "]";
    }

}
