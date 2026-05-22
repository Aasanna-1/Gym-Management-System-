/**
 * public class representing a premium member.
 * Stores personal trainer, discount amount and displays details from the super class.
 * Provides methods to validate full payments, calculate discounts  and track attendance.
 *
 * @author (Aasanna Khatiwada)
 * @Date (Tuesday, ‎February ‎25, ‎2025)
 */
public class PremiumMember extends GymMember
{
    private final double premiumCharge;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;
    
    public PremiumMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String personalTrainer)
    {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.premiumCharge = 50000;
        this.paidAmount = 0;
        this.isFullPayment = false;
        this.discountAmount = 0;
        this.personalTrainer = personalTrainer;
    }
    public double getPremiumCharge()
    {
        return premiumCharge;
    }
    public String getPersonalTrainer()
    {
        return personalTrainer;
    }
    public boolean getIsFullPayment()
    {
        return isFullPayment;
    }
    public double getPaidAmount()
    {
        return paidAmount;
    }
    public double getDiscountAmount()
    {
        return discountAmount;
    }
    public void markAttendance()
    {
        if(activeStatus == true)
        {
        this.attendance++;
        this.loyaltyPoints+=10;
        }
    }
    /*public String payDueAmount(double paidAmount)
    {
        if(paidAmount >= premiumCharge)
        {
            this.isFullPayment = true;
        }
        if(this.isFullPayment == true)
        {
            System.out.println("The payment is completed");
        }
        this.paidAmount+=paidAmount;
        double remainingAmount = premiumCharge - this.paidAmount;
        return "The payment is successful, Remaining amount: "+remainingAmount;
    }*/
    public double calculateDiscount()
    {
        if (isFullPayment)
        {
            discountAmount = premiumCharge * 0.10;
            return  discountAmount;
        }
        return 0.0;
    }
    public void revertPremiumMember()
    {
        super.resetMember();
        this.personalTrainer="";
        this.isFullPayment= false;
        this.paidAmount= 0;
        this.discountAmount= 0;
    }
    public String payDueAmount(double paidAmount)
{
    if (personalTrainer != null && personalTrainer.equalsIgnoreCase("None"))
    {
        System.out.println("No personal trainer assigned.");
    }

    if (paidAmount >= premiumCharge)
    {
        this.isFullPayment = true;
    }
    if (this.isFullPayment == true)
    {
        System.out.println("The payment is completed");
    }
    this.paidAmount += paidAmount;
    double remainingAmount = premiumCharge - this.paidAmount;
    return "The payment is successful, Remaining amount: " + remainingAmount;
}

    public void displayOutput()
    {
        super.displayOutput();
        System.out.println("Personal Trainer: "+personalTrainer);
        System.out.println("Paid Amount: "+paidAmount);
        System.out.println("Is Full Payment Done: "+isFullPayment);
        System.out.println("Remaining Amount: \n\n"+(premiumCharge - paidAmount));
        System.out.println("\n\n");
        if(isFullPayment)
        {
            System.out.println("Discounted amount is: "+discountAmount);
        }
    }
}
    
