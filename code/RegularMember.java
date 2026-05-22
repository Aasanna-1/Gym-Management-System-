/**
 * public class representing a regular member.
 * Stores plan, price and details from the super class. 
 * Provides methods to upgrade plan and price and track attendance.
 *
 * @author (Aasanna Khatiwada)
 * @Date (Tuesday, ‎February ‎25, ‎2025)
 */
public class RegularMember extends GymMember
{
    private final int attendanceLimit;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;


public RegularMember(int id, String name, String location, String phone, String email, String gender,String DOB, String membershipStartDate, String referralSource)
{
super(id, name, location, phone, email, gender, DOB, membershipStartDate);
this.isEligibleForUpgrade= false;
this.attendanceLimit= 30;
this.plan= "basic";
this.price= 6500;
this.removalReason= "";
this.referralSource= referralSource;
}
    public int getAttendanceLimit()
    {
        return attendanceLimit;
    }
    public boolean getIsEligibleForUpgrade()
    {
        return isEligibleForUpgrade;
    }
    public String getRemovalReason()
    {
        return removalReason;
    }
    public String getReferralSource()
    {
        return referralSource;
    }
    public String getPlan()
    {
        return plan;
    }
    public double getPrice()
    {
        return price;
    }
    public void markAttendance()
    {
        if(!activeStatus)
        {
            System.out.println ("Membership should be active!");
        }
        this.attendance++;
        this.loyaltyPoints+=5;
        if(this.attendance>=this.attendanceLimit)
        {
            this.isEligibleForUpgrade = true;
        }
        
    }
    public double getPlanPrice(String plan)
    {
        switch (plan)
        {
            case "basic":
                return 6500;
            case "standard":
                return 12500;
            case "deluxe":
                return 18500;
            default:
                return -1;
        }
    }
    public String upgradePlan(String plan)
    {
        double upgradedPrice= getPlanPrice(plan);
        if(upgradedPrice == -1)
        {
            return "Invalid Plan!";
        }
        if(this.isEligibleForUpgrade)
        {
            this.plan= plan;
            this.price= upgradedPrice;
            return "Plan upgraded to "+plan+".";
        }
        else
        {
            return "You are not eligible for an upgrade";
        }
    }
    public void revertRegularMember(String removalReason)
    {
        resetMember();
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = removalReason;
    }
    public void displayOutput()
    {
        super.displayOutput();
        System.out.println("Plan: "+ this.plan);
        System.out.println("Price: "+ this.price);
        System.out.println("Refferal Source: "+ this.referralSource);
        System.out.println("\n\n");
        if(!removalReason.isEmpty())
        {
            System.out.println("Removal Reason: "+this.removalReason);
        }
    }
}
