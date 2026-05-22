/**
 * public class for developing GUI for the Gym
 * Creates the gui and adds action listener to the buttons 
 * 
 * @author (Aasanna Khatiwada)
 * @Date (Tuesday, ‎March ‎2, ‎2025)
 */
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
//swing
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.JButton;
import javax.swing.ButtonGroup;

//awt
import java.awt.Color;
import java.awt.Font;

//filehandling
import java.io.FileReader;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;


public class GymGUI implements ActionListener
{
    ArrayList<GymMember> arr_obj= new ArrayList();
    //frame
    private JFrame frame;
    //panel
    private JPanel panel;  
    //Labels
    private JLabel lblId, lblName, lblLocation, lblPhone, lblEmail, lblGender, lblDOB, lblMembershipStartDate, lblRefferalSource, lblPaidAmount, lblRemovalReason, lblTrainer, lblPlan, lblRegularPlanPrice, lblPremiumPlanCharge, lblDiscountAmount;
    //buttons
    private JButton addRegularBtn, addPremiumBtn, activateBtn, deactivateBtn, markAttendanceBtn, upgradeBtn, calculateDiscountBtn, revertRegularBtn, revertPremiumBtn, payDueBtn, displayBtn, clearBtn, saveBtn, readBtn, payDueAmountBtn,discountBtn;
    //textfields
    private JTextField id_field, name_field, location_field, phone_field, email_field, referral_field, paidAmount_field, removalReason_field, trainerName_field;
    //textfields for activation and Deactivation
    private JTextField activeid_field, deactiveid_field, markAttendenceId_field,upgradeId_field,payDueAmountId_field, DiscountId_field, revertTxt_field;
    //labels for activation and Deactivation
    private JLabel activeid, deactiveid, markAttendanceId, upgradeId, revertid, payDueAmountId, DiscountId;
    //non editable textfields
    private JTextField regularPlanPrice_field, premiumPlanCharge_field, discountAmount_field;
    
    //Gender Radio Buttons
    private JRadioButton b_Male, b_Female, b_Other;
    private ButtonGroup genderGroup;
    
    //ComboBoxes
    private JComboBox<String> dobDayComboBox, dobMonthComboBox, dobYearComboBox;
    private JComboBox<String> msDayComboBox, msMonthComboBox, msYearComboBox;
    private JComboBox<String> planComboBox;
    private Font font, txtfont, txt_B_Font;
    public GymGUI()
    {
        arr_obj = new ArrayList<>();
        
        //Frame object
        frame = new JFrame();
        frame.setTitle("Gym Membership Management");
        frame.setBounds(300,0,1020,930);
        
        frame.setLayout(null);
        frame.setResizable(false);
        
        //panel
        panel= new JPanel();
        panel.setBounds(10, 10, 985, 870);
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);
        
        
        
        //font for labels
        font = new Font("Arial", Font.PLAIN, 18);
        //labels
        lblId= new JLabel("Id:");
        lblId.setBounds(20, 15, 100, 100);
        lblId.setFont(font);
        panel.add(lblId);
        
        lblName= new JLabel("Name:");
        lblName.setBounds(20, 65, 100, 100);
        lblName.setFont(font);
        panel.add(lblName);
        
        lblLocation= new JLabel("Location:");
        lblLocation.setBounds(20, 115, 100, 100);
        lblLocation.setFont(font);
        panel.add(lblLocation);
        
        lblPhone= new JLabel("Phone:");
        lblPhone.setBounds(20, 165, 100, 100);
        lblPhone.setFont(font);
        panel.add(lblPhone);
        
        lblEmail= new JLabel("Email:");
        lblEmail.setBounds(20, 215, 100, 100);
        lblEmail.setFont(font);
        panel.add(lblEmail);
        
        lblGender= new JLabel("Gender:");
        lblGender.setBounds(20, 265, 100, 100);
        lblGender.setFont(font);
        panel.add(lblGender);
        
        lblDOB= new JLabel("DOB (yyyy/mm/dd):");
        lblDOB.setBounds(20, 315, 400, 100);
        lblDOB.setFont(font);
        panel.add(lblDOB);
        
        lblMembershipStartDate= new JLabel("Membership Start Date:");
        lblMembershipStartDate.setBounds(20, 365, 250, 100);
        lblMembershipStartDate.setFont(font);
        panel.add(lblMembershipStartDate);
        
        lblRefferalSource= new JLabel("Referral Source:");
        lblRefferalSource.setBounds(20, 415, 200, 100);
        lblRefferalSource.setFont(font);
        panel.add(lblRefferalSource);
        
        lblPaidAmount= new JLabel("Paid Amount:");
        lblPaidAmount.setBounds(20, 465, 200, 100);
        lblPaidAmount.setFont(font);
        panel.add(lblPaidAmount);
        
        lblRemovalReason= new JLabel("Removal Reason:");
        lblRemovalReason.setBounds(20, 515, 220, 100);
        lblRemovalReason.setFont(font);
        panel.add(lblRemovalReason);
        
        lblTrainer= new JLabel("Trainer's Name:");
        lblTrainer.setBounds(20, 565, 220, 100);
        lblTrainer.setFont(font);
        panel.add(lblTrainer);
        
        lblRegularPlanPrice= new JLabel("Regular Plan Price:");
        lblRegularPlanPrice.setBounds(600, 15, 250, 100);
        lblRegularPlanPrice.setFont(font);
        panel.add(lblRegularPlanPrice);
        
        lblPremiumPlanCharge= new JLabel("Premium Plan Charge:");
        lblPremiumPlanCharge.setBounds(600, 65, 220, 100);
        lblPremiumPlanCharge.setFont(font);
        panel.add(lblPremiumPlanCharge);
        
        lblDiscountAmount= new JLabel("Discount Amount:");
        lblDiscountAmount.setBounds(600, 115, 220, 100);
        lblDiscountAmount.setFont(font);
        panel.add(lblDiscountAmount);
        
        lblPlan= new JLabel("Plan:");
        lblPlan.setBounds(600, 165, 220, 100);
        lblPlan.setFont(font);
        panel.add(lblPlan);
        
       
        //font for textfield
        txtfont = new Font("Arial", Font.PLAIN, 15);
        //textfields
        id_field = new JTextField();
        id_field.setBounds(230, 51, 280, 30);
        id_field.setFont(txtfont);
        panel.add(id_field);
        
        name_field = new JTextField();
        name_field.setBounds(230, 101, 280, 30);
        name_field.setFont(txtfont);
        panel.add(name_field);
        
        location_field = new JTextField();
        location_field.setBounds(230, 151, 280, 30);
        location_field.setFont(txtfont);
        panel.add(location_field);
        
        phone_field = new JTextField();
        phone_field.setBounds(230, 201, 280, 30);
        phone_field.setFont(txtfont);
        panel.add(phone_field);
        
        email_field = new JTextField();
        email_field.setBounds(230, 251, 280, 30);
        email_field.setFont(txtfont);
        panel.add(email_field);
        
        referral_field = new JTextField();
        referral_field.setBounds(230, 451, 280, 30);
        referral_field.setFont(txtfont);
        panel.add(referral_field);
        
        paidAmount_field = new JTextField();
        paidAmount_field.setBounds(230, 501, 280, 30);
        paidAmount_field.setFont(txtfont);
        panel.add(paidAmount_field);
        
        removalReason_field = new JTextField();
        removalReason_field.setBounds(230, 551, 280, 30);
        removalReason_field.setFont(txtfont);
        panel.add(removalReason_field);
        
        trainerName_field = new JTextField();
        trainerName_field.setBounds(230, 605, 280, 30);
        trainerName_field.setFont(txtfont);
        panel.add(trainerName_field);
        
        //textfield and labels for activation and deactivation
        activeid = new JLabel("Id:");
        activeid.setBounds(610, 240, 200, 100);
        activeid.setFont(font);
        panel.add(activeid);
        activeid_field = new JTextField();
        activeid_field.setBounds(640, 275, 100, 30);
        activeid_field.setFont(txtfont);
        panel.add(activeid_field);
        
        deactiveid = new JLabel("Id:");
        deactiveid.setBounds(610, 300, 200, 100);
        deactiveid.setFont(font);
        panel.add(deactiveid);
        deactiveid_field = new JTextField();
        deactiveid_field.setBounds(640, 335, 100, 30);
        deactiveid_field.setFont(txtfont);
        panel.add(deactiveid_field);
        
        markAttendanceId = new JLabel("Id:");
        markAttendanceId.setBounds(610, 360, 200, 100);
        markAttendanceId.setFont(font);
        panel.add(markAttendanceId);
        markAttendenceId_field = new JTextField();
        markAttendenceId_field.setBounds(640, 395, 100, 30);
        markAttendenceId_field.setFont(txtfont);
        panel.add(markAttendenceId_field);
        
        upgradeId = new JLabel("Id:");
        upgradeId.setBounds(610, 408, 200, 100);
        upgradeId.setFont(font);
        panel.add(upgradeId);
        upgradeId_field = new JTextField();
        upgradeId_field.setBounds(640, 445, 100, 30);
        upgradeId_field.setFont(txtfont);
        panel.add(upgradeId_field);
        
        payDueAmountId = new JLabel("Id:");
        payDueAmountId.setBounds(610, 464, 200, 100);
        payDueAmountId.setFont(font);
        panel.add(payDueAmountId);
        payDueAmountId_field = new JTextField();
        payDueAmountId_field.setBounds(640, 501, 100, 30);
        payDueAmountId_field.setFont(txtfont);
        panel.add(payDueAmountId_field);
        
        DiscountId = new JLabel("Id:");
        DiscountId.setBounds(610, 518, 200, 100);
        DiscountId.setFont(font);
        panel.add(DiscountId);
        DiscountId_field = new JTextField();
        DiscountId_field.setBounds(640, 555, 100, 30);
        DiscountId_field.setFont(txtfont);
        panel.add(DiscountId_field);
        
        
        revertid = new JLabel("Id:");
        revertid.setBounds(450, 660, 200, 60);
        revertid.setFont(font);
        panel.add(revertid);
        revertTxt_field = new JTextField();
        revertTxt_field.setBounds(480, 675, 100, 30);
        revertTxt_field.setFont(txtfont);
        panel.add(revertTxt_field);
        //NonEditable TextField
        regularPlanPrice_field = new JTextField();
        regularPlanPrice_field.setText("6500");
        regularPlanPrice_field.setEditable(false);
        font = new Font("Arial", Font.PLAIN, 15);
        regularPlanPrice_field.setFont(font);
        regularPlanPrice_field.setHorizontalAlignment(JTextField.CENTER);
        regularPlanPrice_field.setBounds(800, 51, 120, 30);
        panel.add(regularPlanPrice_field);
        
        premiumPlanCharge_field = new JTextField();
        premiumPlanCharge_field.setText("50000");
        premiumPlanCharge_field.setEditable(false);
        font = new Font("Arial", Font.PLAIN, 15);
        premiumPlanCharge_field.setFont(font);
        premiumPlanCharge_field.setHorizontalAlignment(JTextField.CENTER);
        premiumPlanCharge_field.setBounds(800, 101, 120, 30);
        panel.add(premiumPlanCharge_field);
        
        discountAmount_field = new JTextField();
        discountAmount_field.setText("0");
        discountAmount_field.setEditable(false);
        font = new Font("Arial", Font.PLAIN, 15);
        discountAmount_field.setFont(font);
        discountAmount_field.setHorizontalAlignment(JTextField.CENTER);
        discountAmount_field.setBounds(800, 151, 120, 30);
        panel.add(discountAmount_field);
        
        
        //Radiobutton
        b_Male = new JRadioButton("Male");
        b_Male.setHorizontalAlignment(JTextField.CENTER);
        b_Male.setBounds(230, 305, 80, 30);
        panel.add(b_Male);
        
        b_Female = new JRadioButton("Female");
        b_Female.setHorizontalAlignment(JTextField.CENTER);
        b_Female.setBounds(330, 305, 80, 30);
        panel.add(b_Female);
        
        b_Other = new JRadioButton("Other");
        b_Other.setHorizontalAlignment(JTextField.CENTER);
        b_Other.setBounds(430, 305, 80, 30);
        panel.add(b_Other);
        
        //button Group
        genderGroup = new ButtonGroup();
        genderGroup.add(b_Male);
        genderGroup.add(b_Female);
        genderGroup.add(b_Other);
        
        //ComboBox
        String[] arr = {"Basic","Standard","Delux"};
        planComboBox= new JComboBox(arr);
        planComboBox.setBounds(800, 200, 150, 30);
        planComboBox.setFont(font);
        panel.add(planComboBox);
        
    
        
        // DOB ComboBoxes
        dobYearComboBox = new JComboBox<>(generateNumberArray(1950, 2025));
        dobYearComboBox.setBounds(240, 350, 55, 30);
        panel.add(dobYearComboBox);
    
        dobMonthComboBox = new JComboBox(new String[] {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"});
        dobMonthComboBox.setBounds(315, 350, 100, 30);
        panel.add(dobMonthComboBox);
        
        dobDayComboBox = new JComboBox<>(generateNumberArray(1, 30));
        dobDayComboBox.setBounds(440, 350, 55, 30);
        panel.add(dobDayComboBox);
        
        // Membership Start Date ComboBoxes
        msYearComboBox = new JComboBox<>(generateNumberArray(1950, 2025));
        msYearComboBox.setBounds(240, 400, 55, 30);
        panel.add(msYearComboBox);
    
        msMonthComboBox = new JComboBox(new String[] {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"});
        msMonthComboBox.setBounds(315, 400, 100, 30);
        panel.add(msMonthComboBox);
        
        msDayComboBox = new JComboBox<>(generateNumberArray(1, 30));
        msDayComboBox.setBounds(440, 400, 55, 30);
        panel.add(msDayComboBox);
        
        
        //font for buttons
        txt_B_Font = new Font("Arial", Font.BOLD, 15);
        //Buttons
        clearBtn = new JButton("Clear");
        clearBtn.setBounds(120, 800, 150, 40);
        clearBtn.setFont(txt_B_Font);
        clearBtn.addActionListener(this);
        panel.add(clearBtn);
        
        saveBtn = new JButton("Save to File");
        saveBtn.setBounds(320, 800, 150, 40);
        saveBtn.setFont(txt_B_Font);
        saveBtn.addActionListener(this);
        panel.add(saveBtn);
        
        readBtn = new JButton("Read from File");
        readBtn.setBounds(520, 800, 150, 40);
        readBtn.setFont(txt_B_Font);
        readBtn.addActionListener(this);
        panel.add(readBtn);
        
        displayBtn = new JButton("Display Members");
        displayBtn.setBounds(720, 800, 160, 40);
        displayBtn.setFont(txt_B_Font);
        displayBtn.addActionListener(this);
        panel.add(displayBtn);
        
        addRegularBtn = new JButton("Add a Regular Member");
        addRegularBtn.setBounds(50, 730, 210, 40);
        addRegularBtn.setFont(txt_B_Font);
        addRegularBtn.addActionListener(this);
        panel.add(addRegularBtn);
        
        addPremiumBtn = new JButton("Add a Premium Member");
        addPremiumBtn.setBounds(280, 730, 210, 40);
        addPremiumBtn.addActionListener(this);
        addPremiumBtn.setFont(txt_B_Font);
        panel.add(addPremiumBtn);
    
        revertRegularBtn = new JButton("Revert Regular Member");
        revertRegularBtn.setBounds(500, 730, 210, 40);
        revertRegularBtn.setFont(txt_B_Font);
        revertRegularBtn.addActionListener(this);
        panel.add(revertRegularBtn);
        
        revertPremiumBtn = new JButton("Revert Premium Member");
        revertPremiumBtn.setBounds(730, 730, 215, 40);
        revertPremiumBtn.setFont(txt_B_Font);
        revertPremiumBtn.addActionListener(this);
        panel.add(revertPremiumBtn);
        
        //activateBtn, deactivateBtn, markAttendanceBtn
        activateBtn = new JButton("Activate");
        activateBtn.setBounds(800, 270, 100, 40);
        activateBtn.addActionListener(this);
        activateBtn.setFont(txt_B_Font);
        panel.add(activateBtn);
        
        deactivateBtn = new JButton("Deactivate");
        deactivateBtn.setBounds(800, 330, 115, 40);
        deactivateBtn.setFont(txt_B_Font);
        deactivateBtn.addActionListener(this);
        panel.add(deactivateBtn);
        
        markAttendanceBtn = new JButton("Mark Attendance");
        markAttendanceBtn.setBounds(800, 385, 160, 40);
        markAttendanceBtn.setFont(txt_B_Font);
        markAttendanceBtn.addActionListener(this);
        panel.add(markAttendanceBtn);
        
        upgradeBtn = new JButton("Upgrade Plan");
        upgradeBtn.setBounds(800, 440, 160, 40);
        upgradeBtn.setFont(txt_B_Font);
        upgradeBtn.addActionListener(this);
        panel.add(upgradeBtn);
        
        payDueAmountBtn = new JButton("Pay DueAmount");
        payDueAmountBtn.setBounds(800, 495, 160, 40);
        payDueAmountBtn.setFont(txt_B_Font);
        payDueAmountBtn.addActionListener(this);
        panel.add(payDueAmountBtn);
        
        discountBtn = new JButton("Discount");
        discountBtn.setBounds(800, 550, 160, 40);
        discountBtn.setFont(txt_B_Font);
        discountBtn.addActionListener(this);
        panel.add(discountBtn);
        
        frame.add(panel);
        frame.setVisible(true);
    }
    //method to generate number array for combo box
    private String[] generateNumberArray(int first, int last) {
    int size = last - first + 1;
    String[] numbers = new String[size];
    for (int i = 0; i < size; i++) {
        numbers[i] = String.valueOf(first + i);
    }
    return numbers;
    }
    public void actionPerformed(ActionEvent e) 
    {
    if (e.getSource() == addRegularBtn) 
    {
        try {
            String id = id_field.getText().trim();
            String name = name_field.getText().trim();
            String location = location_field.getText().trim();
            String phone = phone_field.getText().trim();
            String email = email_field.getText().trim();
            String referral = referral_field.getText().trim();

            // Gender selection
            boolean genderSelected = b_Male.isSelected() || b_Female.isSelected() || b_Other.isSelected();

            // Check if any required field is empty
            if (id.isEmpty() || name.isEmpty() || location.isEmpty() || phone.isEmpty()
                || email.isEmpty() || referral.isEmpty() || !genderSelected) 
                {
                JOptionPane.showMessageDialog(frame, "Please fill all the details!", "Missing Fields", JOptionPane.WARNING_MESSAGE);
                return;
                }
            // Parse ID
            int inputId = Integer.parseInt(id);
            // Check for duplicate ID
            for (GymMember member : arr_obj) 
            {
                if (member.getId() == inputId) 
                {
                    JOptionPane.showMessageDialog(frame, "Member with ID " + inputId + " already exists!", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            // Get gender
            String gender = b_Male.isSelected() ? "Male" : b_Female.isSelected() ? "Female" : "Other";
            // Dates
            String dob = dobYearComboBox.getSelectedItem() + "-" + dobMonthComboBox.getSelectedItem() + "-" + dobDayComboBox.getSelectedItem();

            String msd = msYearComboBox.getSelectedItem() + "-" + msMonthComboBox.getSelectedItem() + "-" + msDayComboBox.getSelectedItem();

            // Create and add RegularMember
            RegularMember newMember = new RegularMember(inputId, name, location, phone, email, gender, dob, msd, referral);
            arr_obj.add(newMember);

            JOptionPane.showMessageDialog(frame, "Regular Member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } 
        catch (NumberFormatException ex) 
        {
            JOptionPane.showMessageDialog(frame, "Invalid input! ID must be a number.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    else if(e.getSource() == addPremiumBtn)
     {
        try{
            String id = id_field.getText().trim();
            String name = name_field.getText().trim();
            String location = location_field.getText().trim();
            String phone = phone_field.getText().trim();
            String email = email_field.getText().trim();
            String trainer = trainerName_field.getText().trim();
            
            // Gender selection
            boolean genderSelected = b_Male.isSelected() || b_Female.isSelected() || b_Other.isSelected();
            
            // Check if any required field is empty
            if (id.isEmpty() || name.isEmpty() || location.isEmpty() || phone.isEmpty()
                || email.isEmpty() || trainer.isEmpty() || !genderSelected) {
                JOptionPane.showMessageDialog(frame, "Please fill all the details!", "Missing Fields", JOptionPane.WARNING_MESSAGE);
                return;
            }
                int inputId = Integer.parseInt(id);
                for (GymMember member : arr_obj) {
                if (member.getId() == inputId) {
                    JOptionPane.showMessageDialog(frame, "Member with ID " + inputId + " already exists!", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            // Get gender
            String gender = b_Male.isSelected() ? "Male" : b_Female.isSelected() ? "Female" : "Other";
            /*if(gender.isEmpty()){

            }*/
            // Dates
            String dob = dobYearComboBox.getSelectedItem() + "-" +dobMonthComboBox.getSelectedItem() + "-" + dobDayComboBox.getSelectedItem();

            String msd = msYearComboBox.getSelectedItem() + "-" + msMonthComboBox.getSelectedItem() + "-" + msDayComboBox.getSelectedItem();
            
            // Create and add PremiumMember
            PremiumMember newMember = new PremiumMember(inputId, name, location, phone, email, gender, dob, msd, trainer);
            arr_obj.add(newMember);
            JOptionPane.showMessageDialog(frame, "Premium Member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
        catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(frame,"Invalid input! ID must be a number.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
      }
    else if(e.getSource() == activateBtn)
    {
        try{
            if(activeid_field.getText().trim().isEmpty())
            {
                JOptionPane.showMessageDialog(frame,"Member not found","",JOptionPane.ERROR_MESSAGE);
                return;
            }
            if(activeid_field.getText().trim().isEmpty())
            {
                JOptionPane.showMessageDialog(frame,"Enter the Member Id","Id Required",JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int inputId = Integer.parseInt(activeid_field.getText().trim());
            boolean old_id = false;
            for (GymMember member : arr_obj)
            {
                if(member.getId() == inputId)
                {
                    member.activeMembership();
                    JOptionPane.showMessageDialog(frame, "Membership Activated for Member Id: "+inputId);
                    old_id = true;
                    break;
                }
                if(!old_id)
                {
                    JOptionPane.showMessageDialog(frame, "No member found with ID: " + inputId, "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
        catch(NumberFormatException ex)
        {
        JOptionPane.showMessageDialog(frame, "Invalid Member ID. Please enter a number.","Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    else if(e.getSource() == deactivateBtn)
    {
        try{
            /*if(id_field.getText().trim().isEmpty())
            {
                JOptionPane.showMessageDialog(frame,"Member not found","",JOptionPane.ERROR_MESSAGE);
                return;
            }*/
            if(deactiveid_field.getText().trim().isEmpty())
            {
                JOptionPane.showMessageDialog(frame,"Enter the Member Id","Id Required",JOptionPane.ERROR_MESSAGE);
                return;
            }
            int inputId = Integer.parseInt(deactiveid_field.getText().trim());
            boolean old_id = false;
            for (GymMember member : arr_obj)
            {
                if(member.getId() == inputId)
                {
                    member.deactiveMembership();
                    JOptionPane.showMessageDialog(frame, "Membership DeActivated for member Id: "+inputId);
                    old_id = true;
                    break;
                }
                else
                {
                    JOptionPane.showMessageDialog(frame, "Membership is already DeActivated for member Id: "+inputId);
                }
            }
            if(!old_id)
            {
                JOptionPane.showMessageDialog(frame, "No member found with ID: " + inputId, "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        catch(NumberFormatException ex)
        {
        JOptionPane.showMessageDialog(frame, "Invalid Member ID. Please enter a number.","Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    else if (e.getSource() == markAttendanceBtn) 
    {
        try {
            if (markAttendenceId_field.getText().trim().isEmpty()) 
            {
                JOptionPane.showMessageDialog(frame, "Enter Member ID to mark attendance", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int inputId = Integer.parseInt(markAttendenceId_field.getText().trim());
            boolean old_id = false;
            for (GymMember member : arr_obj) {
            if (member.getId() == inputId) 
                {
                old_id = true;

                if (member.getisActiveStatus()) 
                {
                    member.markAttendance(); // This method checks whether membership is active or not
                    JOptionPane.showMessageDialog(frame, "Attendance Successfull for member Id "+inputId," Success",JOptionPane.INFORMATION_MESSAGE);
                } 
                else 
                {
                    JOptionPane.showMessageDialog(frame, "Attendance can only be marked for active members.", "Inactive Member", JOptionPane.WARNING_MESSAGE);
                }

                break;
            }
        }
            if (!old_id) 
            {
                JOptionPane.showMessageDialog(frame, "No member found with ID: " + inputId, "Error", JOptionPane.ERROR_MESSAGE);
            }
        } 
         catch (NumberFormatException ex) 
        {
        JOptionPane.showMessageDialog(frame, "Invalid Member ID. Please enter a number.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } 
        catch (Exception ex) 
        {
        JOptionPane.showMessageDialog(frame, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } 
    }
    else if (e.getSource() == revertRegularBtn)
    {
        try{
            if(revertTxt_field.getText().trim().isEmpty())
            {
                JOptionPane.showMessageDialog(frame,"Enter Member Id to revert Regular member","Input Error",JOptionPane.ERROR_MESSAGE);
                return;
            }
            int inputId = Integer.parseInt(revertTxt_field.getText().trim());
            boolean old_id = false;
            for(GymMember member : arr_obj)
            {
                if(member.getId() == inputId && member instanceof RegularMember)
                {
                    ((RegularMember) member).revertRegularMember("");
                    old_id = true;
                    
                    JOptionPane.showMessageDialog(frame, "Regular member reverted for Id:" +inputId,"Success",JOptionPane.INFORMATION_MESSAGE);
                    
                    break;
                
            }
        }
        if(!old_id)
        {
            JOptionPane.showMessageDialog(frame, "No regular member found with ID: " +inputId, "Error", JOptionPane.ERROR_MESSAGE);
        }
        }
        catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input! ID must be a number.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    else if (e.getSource() == revertPremiumBtn) 
    {
     try {
        if (revertTxt_field.getText().trim().isEmpty()) 
        {
            JOptionPane.showMessageDialog(frame, "Enter Member ID to revert Premium Member", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
            int inputId = Integer.parseInt(revertTxt_field.getText().trim());
            boolean old_id = false;
            for (GymMember member : arr_obj) 
            {
            if (member.getId() == inputId && member instanceof PremiumMember) 
            {
                ((PremiumMember) member).revertPremiumMember();
                old_id = true;
                
                JOptionPane.showMessageDialog(frame, "Premium member reverted for Id:" +inputId,"Success",JOptionPane.INFORMATION_MESSAGE);
                
                break;
            }
        }

        if (!old_id) 
        {
            JOptionPane.showMessageDialog(frame, "No premium member found with ID: " + inputId, "Error", JOptionPane.ERROR_MESSAGE);
        }

     } 
     catch (NumberFormatException ex) 
     {
        JOptionPane.showMessageDialog(frame, "Invalid Member ID. Please enter a number.", "Input Error", JOptionPane.ERROR_MESSAGE);
     } 
     catch (Exception ex)
     {
        JOptionPane.showMessageDialog(frame, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
     }
    }
    else if(e.getSource() == displayBtn)
    {
        try
        {
            if(revertTxt_field.getText().trim().isEmpty())
            {
                JOptionPane.showMessageDialog(frame, "Please enter a Member id for Information","",JOptionPane.ERROR_MESSAGE);
                return;
            }
            int inputId = Integer.parseInt(revertTxt_field.getText().trim());
            boolean old_id = false;
            
            for(GymMember member : arr_obj)
            {
                if(member.getId() == inputId)
                {
                    if (member instanceof RegularMember)
                    {
                        ((RegularMember) member).displayOutput();
                        old_id = true;
                        break;
                    }
                    else if (member instanceof PremiumMember)
                    {
                        ((PremiumMember) member).displayOutput();
                        old_id = true;
                        break;
                    }
                }
            }
            if(!old_id)
            {
                JOptionPane.showMessageDialog(frame, "No Member found with Id: " + inputId + " to display.", "Error", JOptionPane.ERROR_MESSAGE); 
            }
        }
        catch (NumberFormatException ex)
        {
            JOptionPane.showMessageDialog(frame,"Please enter a valid Id.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
        }
    else if (e.getSource() == upgradeBtn) 
    {
    String idStr = id_field.getText().trim();
    boolean found = false;
    try {
        int id = Integer.parseInt(idStr);  // Convert ID to int since PremiumMember uses int
        for (int i = 0; i < arr_obj.size(); i++) {
            GymMember member = arr_obj.get(i);

            if (member.getId() == id) {
                found = true;

                if (member instanceof RegularMember) {
                    // Gather common info from RegularMember
                    String name = member.getName();
                    String location = member.getLocation();
                    String phone = member.getPhone();
                    String email = member.getEmail();
                    String gender = member.getGender();
                    String DOB = member.getDOB();
                    String membershipStartDate = member.getMembershipStartDate();

                    // Remove old RegularMember
                    arr_obj.remove(i);

                    // Create a new PremiumMember
                    PremiumMember upgraded = new PremiumMember(id, name, location, phone, email, gender, DOB, membershipStartDate, "Unassigned");

                    // Add PremiumMember to the list
                    arr_obj.add(upgraded);

                    // Update GUI
                    upgradeId_field.setText(String.valueOf(upgraded.getPremiumCharge()));
                    JOptionPane.showMessageDialog(null, "Member upgraded to Premium!");
                } 
                else 
                {
                    JOptionPane.showMessageDialog(null, "Member is already Premium.");
                }
                break;
            }
        }
        if (!found) 
        {
            JOptionPane.showMessageDialog(null, "Member not found!");
        }
        } 
        catch (NumberFormatException ex) 
        {
        JOptionPane.showMessageDialog(null, "Invalid ID format. Please enter a numeric ID.");
        }
    }

    else if (e.getSource() == clearBtn)
    {
        try {
            id_field.setText("");
            name_field.setText("");
            location_field.setText("");
            email_field.setText("");
            phone_field.setText("");
            email_field.setText("");
            
            genderGroup.clearSelection();
            
            activeid_field.setText("");
            deactiveid_field.setText("");
            markAttendenceId_field.setText("");
            revertTxt_field.setText("");
            
            removalReason_field.setText("");
            paidAmount_field.setText("");
            removalReason_field.setText("");
            trainerName_field.setText("");
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(frame, "An error occured");
        }
    }
    
    else if(e.getSource() == saveBtn)
    {
        try
        {
            File file = new File("gym_members.txt");
            
            if(file.createNewFile())
            {
                System.out.println("File created: " + file.getName());
            }
            else
            {
                
            }
            
            FileWriter writer = new FileWriter(file);
            try
            {
                for (GymMember member : arr_obj)
                {
                    if( member instanceof RegularMember)
                    {
                        RegularMember R_Member = (RegularMember) member;
                        writer.write("Regular Member\n");
                        writer.write("ID = " +R_Member.getId() + "\n");
                        writer.write("Name = \"" +R_Member.getName() + "\"\n");
                        writer.write("Address = \"" +R_Member.getLocation() + "\"\n");
                        writer.write("Phone = \"" +R_Member.getPhone() + "\"\n");
                        writer.write("Email = \"" +R_Member.getEmail() + "\"\n");
                        writer.write("Gender = \"" +R_Member.getGender() + "\"\n");
                        writer.write("DOB = \"" +R_Member.getDOB() + "\"\n");
                        writer.write("StartDate = \"" +R_Member.getMembershipStartDate() + "\"\n");
                        writer.write("Referral = \"" +R_Member.getReferralSource() + "\"\n");
                        writer.write("RemovalReason = \"" +R_Member.getRemovalReason() + "\"\n");
                        writer.write("Plan = \"" +R_Member.getPlan() + "\"\n");
                        writer.write("-----------------------\n");
                    }
                    else if (member instanceof PremiumMember)
                    {
                        PremiumMember P_Member = (PremiumMember) member;
                        writer.write("Premium Member\n");
                        writer.write(P_Member.getId() + "\n");
                        writer.write(P_Member.getName() + "\n");
                        writer.write(P_Member.getLocation() + "\n");
                        writer.write(P_Member.getPhone() + "\n");
                        writer.write(P_Member.getEmail() + "\n");
                        writer.write(P_Member.getGender() + "\n");
                        writer.write(P_Member.getDOB() + "\n");
                        writer.write(P_Member.getMembershipStartDate() + "\n");
                        writer.write(P_Member.getPersonalTrainer() + "\n");
                        writer.write(P_Member.getisActiveStatus() + "\n");
                    }
                    writer.write("--------------------\n");
                }
                JOptionPane.showMessageDialog(frame, "Data saved!", "Success",JOptionPane.INFORMATION_MESSAGE);
            }
            finally
            {
            writer.close();
        }
        }
        catch (IOException ex)
        {
            
        }
    }
    else if (e.getSource() == readBtn) {
    File file = new File("gym_members.txt");
    if (!file.exists()) {
        JOptionPane.showMessageDialog(frame, "No saved data found.",
            "Info", JOptionPane.INFORMATION_MESSAGE);
        return;
    }
    arr_obj.clear();
    try (FileReader reader = new FileReader(file)) {
        StringBuilder content = new StringBuilder();
        int character;

        // Read entire file content
        while ((character = reader.read()) != -1) {
            content.append((char) character);
        }

        // Process the content
        String[] lines = content.toString().split("\n");
        for (int i = 0; i < lines.length; ) {
            String line = lines[i].trim();
            if (line.equals("Regular Member")) {
                int id = Integer.parseInt(getValue(lines[++i]));
                String name = getValue(lines[++i]);
                String location = getValue(lines[++i]);
                String phone = getValue(lines[++i]);
                String email = getValue(lines[++i]);
                String gender = getValue(lines[++i]);
                String dob = getValue(lines[++i]);
                String startDate = getValue(lines[++i]);
                String referralSource = getValue(lines[++i]);

                RegularMember R_Member = new RegularMember(id, name, location, phone, email, gender, dob, startDate, referralSource);

                R_Member.revertRegularMember(getValue(lines[++i])); // removalReason
                R_Member.upgradePlan(getValue(lines[++i]));         // plan

                if (Boolean.parseBoolean(getValue(lines[++i]))) {
                    R_Member.activeMembership();
                }
                arr_obj.add(R_Member);
            } else if (line.equals("Premium Member")) {
                int id = Integer.parseInt(getValue(lines[++i]));
                String name = getValue(lines[++i]);
                String location = getValue(lines[++i]);
                String phone = getValue(lines[++i]);
                String email = getValue(lines[++i]);
                String gender = getValue(lines[++i]);
                String dob = getValue(lines[++i]);
                String startDate = getValue(lines[++i]);
                String personalTrainer = getValue(lines[++i]);

                PremiumMember P_Member = new PremiumMember(id, name, location, phone, email, gender, dob, startDate, personalTrainer);

                P_Member.payDueAmount(Double.parseDouble(getValue(lines[++i])));
                if (Boolean.parseBoolean(getValue(lines[++i]))) {
                    P_Member.calculateDiscount();
                }
                if (Boolean.parseBoolean(getValue(lines[++i]))) {
                    P_Member.activeMembership();
                }
                arr_obj.add(P_Member);
            }
            i++; 
        }

        JOptionPane.showMessageDialog(frame, "Data loaded successfully!",
            "Success", JOptionPane.INFORMATION_MESSAGE);
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(frame, "Error reading file: " + ex.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE);
    }
    }   
    else if (e.getSource() == discountBtn) {
    try {
        String discountIdText = DiscountId_field.getText().trim();
        
        // Validate input
        if (discountIdText.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please enter a Member ID", 
                "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int memberId = Integer.parseInt(discountIdText);
        boolean old_id = false;
        
        for (GymMember member : arr_obj) {
            if (member.getId() == memberId) {
                old_id = true;
                
                // Check if member is PremiumMember
                if (member instanceof PremiumMember) 
                {
                    double discount = ((PremiumMember) member).calculateDiscount();
                    
                    // Update the discount field
                    discountAmount_field.setText(String.format("%.2f", discount));
                    
                    // display appropriate message
                    if (discount > 0) 
                    {
                        JOptionPane.showMessageDialog(frame, 
                            "10% discount applied!\nDiscount Amount: Rs." + String.format("%.2f", discount),
                            "Discount Applied", JOptionPane.INFORMATION_MESSAGE);
                    } else 
                    {
                        JOptionPane.showMessageDialog(frame, 
                            "Discount not available\nFull payment required for discount",
                            "No Discount", JOptionPane.WARNING_MESSAGE);
                    }
                } 
                else
                {
                    JOptionPane.showMessageDialog(frame, 
                        "Discounts only available for Premium Members",
                        "Invalid Member Type", JOptionPane.WARNING_MESSAGE);
                }
                break;
            }
        }
        
        if (!old_id) {
            JOptionPane.showMessageDialog(frame, 
                "No member found with ID: " + memberId, 
                "Member Not Found", JOptionPane.ERROR_MESSAGE);
        }
    } catch (NumberFormatException ex) 
    {
        JOptionPane.showMessageDialog(frame,"Please enter a valid numeric Member ID","Invalid Input",JOptionPane.ERROR_MESSAGE);
    }
    }  

    else if (e.getSource() == payDueAmountBtn) {
    try {
        String payDueIdText = payDueAmountId_field.getText().trim();
        String paidAmountText = paidAmount_field.getText().trim();
        
        if (payDueIdText.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Enter Member ID to pay due amount", 
                "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (paidAmountText.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Enter payment amount", 
                "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Clean the amount string by removing any non-numeric characters except decimal point
        paidAmountText = paidAmountText.replaceAll("[^\\d.]", "");
        
        int inputId = Integer.parseInt(payDueIdText);
        double paymentAmount = Double.parseDouble(paidAmountText);
        
        if (paymentAmount <= 0) {
            JOptionPane.showMessageDialog(frame, 
                "Payment amount must be greater than 0",
                "Invalid Amount", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        boolean old_id = false;
        
        for (GymMember member : arr_obj) {
            if (member.getId() == inputId) {
                old_id = true;
                
                if (member instanceof PremiumMember) {
                    ((PremiumMember) member).payDueAmount(paymentAmount);
                    JOptionPane.showMessageDialog(frame, 
                        "Payment of Rs." + String.format("%.2f", paymentAmount) + 
                        " received for Premium Member ID: " + inputId,
                        "Payment Successful", JOptionPane.INFORMATION_MESSAGE);
                    
                    // Update the paid amount field
                    paidAmount_field.setText("");
                } else {
                    JOptionPane.showMessageDialog(frame, 
                        "Due payments are only applicable for Premium Members", 
                        "Invalid Member Type", JOptionPane.WARNING_MESSAGE);
                }
                break;
            }
        }
        
        if (!old_id) 
        {
            JOptionPane.showMessageDialog(frame, 
                "No member found with ID: " + inputId, 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    } 
    catch (NumberFormatException ex) 
    {
        JOptionPane.showMessageDialog(frame, 
            "Invalid input. Please enter valid numbers for ID and amount.",
            "Input Error", JOptionPane.ERROR_MESSAGE);
    }
    }
   }
   
   public static void main(String[] args)
   {
       new GymGUI();
   }
   
   private String getValue(String line) 
   {
    if (line.contains("=")) 
    {
        return line.split("=")[1].trim();
    }
    return line.trim();
    }
 }


