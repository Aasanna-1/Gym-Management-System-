/**
 * Abstract class representing a gym member.
 * Stores personal details, membership status, and attendance records.
 * Provides methods to activate/deactivate membership and track attendance.
 *
 * @author (Aasanna Khatiwada)
 * @Date (Tuesday, ‎February ‎25, ‎2025)
 */
public abstract class GymMember
{
    //member's attributes
    protected int id;
    protected String name;
    protected String location;
    protected String phone;
    protected String email;
    protected String gender;
    protected String DOB;
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;
    
    public GymMember(int id, String name, String location,String phone, String email, 
     String gender, String DOB, String membershipStartDate)
    {
        //Constructor to initialize a gym member with personal and membership details.
        this.attendance= 0;
        this.loyaltyPoints= 0.0;
        this.activeStatus= false;
        this.id= id;
        this.name= name;
        this.location= location;
        this.phone= phone;
        this.email= email;
        this.gender= gender;
        this.DOB= DOB;
        this.membershipStartDate= membershipStartDate; 
    }
    //Corresponding accessor method for each attributes.
    public int getId()
    {
        return id;
    }
    public String getName()
    {
        return name;
    }
    public String getLocation()
    {
        return location;
    }
    public String getPhone()
    {
        return phone;
    }
    public String getEmail()
    {
        return email;
    }
    public String getGender()
    {
        return gender;
    }
    public String getDOB()
    {
        return DOB;
    }
    public String getMembershipStartDate()
    {
        return membershipStartDate;
    }
    public int getAttendance()
    {
        return attendance;
    }
    public double getLoyaltyPoints()
    {
        return loyaltyPoints;
    }
    public boolean getisActiveStatus()
    {
        return activeStatus;
    }
    //Abstract method to mark attendance.
    public abstract void markAttendance();
    public void activeMembership()
    {
        //method to activate gym membership.
        if(this.activeStatus == false)
        {
        this.activeStatus= true;
        System.out.println("The membership is activated for "+this.id);
        }
        else
        {
            System.out.println("The membership is already activated for "+this.id);
        }
    }
    
    public void deactiveMembership()
    {
        //method to deactivate gym membership.
        if(this.activeStatus == true)
        {
            this.activeStatus= false;
            System.out.println("Membership is deactivated for "+this.id);
        }
        else
        {
            System.out.println("Membership is already deactivated for "+this.id);
        }
    }
    public void resetMember() {
        this.activeStatus = false;
        this.attendance = 0;
        this.loyaltyPoints = 0.0;
    }
    public void displayOutput()
    {
        //Displays all the details of the gym member.
        System.out.println("Member Details: ");
        System.out.println("id:" + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Location: " + this.location);
        System.out.println("Phone: " + this.phone);
        System.out.println("Email: " + this.email);
        System.out.println("Gender: " + this.gender);
        System.out.println("DOB: " + this.DOB);
        System.out.println("Membership Start Date: " + this.membershipStartDate);
        System.out.println("Attendance: " + this.attendance);
        System.out.println("Loyalty Points: " + this.loyaltyPoints);
        System.out.println("Active Status: " + (this.activeStatus ? "Active" : "Inactive"));
    }
}