package FINALCoursework;
/**
 * ArtGalleryGUI is the main class that creates the GUI for the Art Gallery Management System.
 * Author
 * Sadikshya Neupane
 * it extends the JFrame class and implements ActionListener interface.
 */
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JComboBox;
import javax.swing.JTextArea;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JSplitPane;
import javax.swing.JScrollPane;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.util.ArrayList;
/**
 * Declaration of necessary components and structures in the GUI.
 * it uses ArrayList to store the visitor objects.
 * TextFields for input fields.
 * Also the radio buttons, combo boxes, text area and buttons panel.
 */

public class ArtGalleryGUI extends JFrame{
private ArrayList<ArtGalleryVisitor> visitors;
private JTextField visitorIdField;
private JTextField fullNameField;
private JTextField contactNumberField;
private JTextField ticketPriceField;
private JTextField artworkNameField;
private JTextField artworkPriceField;
private JTextField cancellationReasonField;
    //Radio button for gender
private JRadioButton maleRadio;
private JRadioButton femaleRadio;
private JRadioButton othersRadio;
private ButtonGroup genderGroup;
    //Commbo boxes
private JComboBox<Integer> dayCombo;
private JComboBox<String> monthCombo;
private JComboBox<Integer> yearCombo;
private JComboBox<String> ticketTypeCombo;
private JTextArea displayArea;
private JPanel buttonsPanel;
/**
 * it is the constructor of the class.
 * it initializes the components, sets up the layout and event handlers.
 */
public ArtGalleryGUI(){
        visitors = new ArrayList<>();
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Art Gallery Management System");
        setSize(1100, 700);
        setLocationRelativeTo(null);
    }
    /**
     * it initializes all the components used in the GUI.
     * it also sets the size and properties of the components.
     */
public void initializeComponents(){
        visitorIdField = new JTextField(15);// initalize of the all input fields
        fullNameField = new JTextField(15);
        contactNumberField = new JTextField(15);
        ticketPriceField = new JTextField(15);
        ticketPriceField.setEditable(false);
        artworkNameField = new JTextField(15);
        artworkPriceField = new JTextField(15);
        cancellationReasonField = new JTextField(15);
        
        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");
        othersRadio = new JRadioButton("Others");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        genderGroup.add(othersRadio);
         
        dayCombo = new JComboBox<Integer>();
        for(int i = 1; i <= 31; i++) // it adds the day from 1 to 31
        dayCombo.addItem(i);
        
        monthCombo = new JComboBox<String>(new String[]{"January","February","March","April","May","June","July","August","September","October","November","December",});
        
        yearCombo = new JComboBox<Integer>();
        for (int i = 2020; i <= 2030; i++) // it adds the year from 2020 to 2030
        yearCombo.addItem(i);
        
        ticketTypeCombo = new JComboBox<String>(new String[]{"Standard", "Elite"});
        displayArea = new JTextArea(25, 45);
        displayArea.setEditable(false);
        displayArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

    }
/**
     * this layout is set using BorderLayout and GridBagLayout
     * GUI is divided  into left and right panels form and output area
     * it also uses JSplitPane to separate the panels.
     * it also uses TitledBorder to give title to the panels.
     * it is the main layout of the GUI.
     */
private void setupLayout() {
        setLayout(new BorderLayout());
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BorderLayout(10, 10));
        
        JPanel infoPanel = new JPanel(new GridBagLayout());
        infoPanel.setBackground(new Color(184, 208, 235));
        infoPanel.setBorder(BorderFactory.createTitledBorder("Visitor & Artwork Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        int row = 0;
        gbc.gridx = 0;
        gbc.gridy = row;
        infoPanel.add(new JLabel("Visitor ID:"), gbc);
        gbc.gridx = 1;
        infoPanel.add(visitorIdField, gbc);
        
        gbc.gridx = 0; 
        gbc.gridy = ++row;// it increamnents the row value by 1and sets the value to the y axis.
        infoPanel.add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1;
        infoPanel.add(fullNameField, gbc);
        
        gbc.gridx = 0; 
        gbc.gridy = ++row;
        infoPanel.add(new JLabel("Gender:"), gbc);
        gbc.gridx = 1;
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);
        genderPanel.add(othersRadio);
        infoPanel.add(genderPanel, gbc);
        
        gbc.gridx = 0; 
        gbc.gridy = ++row;
        infoPanel.add(new JLabel("Contact Number:"), gbc);
        gbc.gridx = 1;
        infoPanel.add(contactNumberField, gbc);
        
        gbc.gridx = 0; 
        gbc.gridy = ++row;
        infoPanel.add(new JLabel("Registration Date:"), gbc);
        gbc.gridx = 1;
        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        datePanel.add(new JLabel("Day:"));
        datePanel.add(dayCombo);
        datePanel.add(new JLabel("Month:"));
        datePanel.add(monthCombo);
        datePanel.add(new JLabel("Year:"));
        datePanel.add(yearCombo);
        infoPanel.add(datePanel, gbc);
        
        gbc.gridx = 0; 
        gbc.gridy = ++row;
        infoPanel.add(new JLabel("Ticket Type:"), gbc);
        gbc.gridx = 1;
        infoPanel.add(ticketTypeCombo, gbc);
        
        gbc.gridx = 0; 
        gbc.gridy = ++row;
        infoPanel.add(new JLabel("Ticket Price:"), gbc);
        gbc.gridx = 1;
        infoPanel.add(ticketPriceField, gbc);
        
        gbc.gridx = 0; 
        gbc.gridy = ++row;
        infoPanel.add(new JLabel("Artwork Name:"), gbc);
        gbc.gridx = 1;
        infoPanel.add(artworkNameField, gbc);
        
        gbc.gridx = 0; 
        gbc.gridy = ++row;
        infoPanel.add(new JLabel("Artwork Price:"), gbc);
        gbc.gridx = 1;
        infoPanel.add(artworkPriceField, gbc);
        
        gbc.gridx = 0; 
        gbc.gridy = ++row;
        infoPanel.add(new JLabel("Cancellation Reason:"), gbc);
        gbc.gridx = 1;
        infoPanel.add(cancellationReasonField, gbc);
        
        buttonsPanel = createButtonsPanel();
        buttonsPanel.setBorder(BorderFactory.createTitledBorder("Actions"));
        
        JPanel leftStack = new JPanel();
        leftStack.setLayout(new BorderLayout(0, 10));
        leftStack.add(infoPanel, BorderLayout.NORTH);
        leftStack.add(buttonsPanel, BorderLayout.CENTER);
        leftPanel.add(leftStack, BorderLayout.CENTER);
        
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBorder(BorderFactory.createTitledBorder("Output"));
        JScrollPane outputScroll = new JScrollPane(displayArea);
        rightPanel.add(outputScroll, BorderLayout.CENTER);
        
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        splitPane.setResizeWeight(0.55);
        splitPane.setDividerSize(8);

        add(splitPane, BorderLayout.CENTER);
       
    }
    /**
     * Creates the panel with all the action buttons like Add Visitor, Log Visit,
     * Buy Product, Cancel Product, etc. Buttons are placed in a 4x4 Grid.
     */
    
private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        return button;
    }

private JPanel createButtonsPanel() {
    JPanel buttonsPanel = new JPanel(new GridLayout(4, 4, 10, 10));
    buttonsPanel.setBackground(new Color(181, 180, 217));
    Color buttonColor = new Color(245, 245, 237);

    JButton addVisitorBtn = createButton("Add Visitor", buttonColor);
    JButton logVisitBtn = createButton("Log Visit", buttonColor);
    JButton buyProductBtn = createButton("Buy Product", buttonColor);
    JButton assignAdvisorBtn = createButton("Assign Personal Art Advisor", buttonColor);
    JButton checkUpgradeBtn = createButton("Check Upgrade", buttonColor);
    JButton calculateDiscountBtn = createButton("Calculate Discount", buttonColor);
    JButton calculateRewardBtn = createButton("Calculate Reward Points", buttonColor);
    JButton cancelProductBtn = createButton("Cancel Product", buttonColor);
    JButton generateBillBtn = createButton("Generate Bill", buttonColor);
    JButton displayDetailsBtn = createButton("Display Visitor Details", buttonColor);
    JButton clearFieldsBtn = createButton("Clear Fields", buttonColor);
    JButton saveToFileBtn = createButton("Save to File", buttonColor);
    JButton readFromFileBtn = createButton("Read from File", buttonColor);

    buttonsPanel.add(addVisitorBtn);
    buttonsPanel.add(logVisitBtn);
    buttonsPanel.add(buyProductBtn);
    buttonsPanel.add(assignAdvisorBtn);
    buttonsPanel.add(checkUpgradeBtn);
    buttonsPanel.add(calculateDiscountBtn);
    buttonsPanel.add(calculateRewardBtn);
    buttonsPanel.add(cancelProductBtn);
    buttonsPanel.add(generateBillBtn);
    buttonsPanel.add(displayDetailsBtn);
    buttonsPanel.add(clearFieldsBtn);
    buttonsPanel.add(saveToFileBtn);
    buttonsPanel.add(readFromFileBtn);

    return buttonsPanel;
}  
    /**
     * it adds  the event listeners to ticket type combo and all buttons.
     * Each button uses a central ButtonClickHandler to reduce duplicate code.
     */
private void setupEventHandlers(){
        ticketTypeCombo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedType = (String) ticketTypeCombo.getSelectedItem();
                if ("Standard".equals(selectedType)) {
                    ticketPriceField.setText("1000");
                } else if ("Elite".equals(selectedType)) {
                    ticketPriceField.setText("2000");
                }
            }
        });
        ticketPriceField.setText("1000");
        
        Component[] components = buttonsPanel.getComponents();
        for (Component comp : components) {
            if (comp instanceof JButton) {
                JButton button = (JButton) comp;
                button.addActionListener(new ButtonClickHandler());
            }
        }
    }
    /**
     * it handles all button click events in a single class and impleements ActionListener interface.
     * it is basically a switch case to handle different button actions and it try and catch block to handle exceptions.
     * it is used to reduce duplicate code.
     */
private class ButtonClickHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            try {
                switch (command) {
                    case "Add Visitor":
                        addVisitor();
                        break;
                    case "Log Visit":
                        logVisit();
                        break;
                    case "Buy Product":
                        buyProduct();
                        break;
                    case "Assign Personal Art Advisor":
                        assignPersonalArtAdvisor();
                        break;
                    case "Check Upgrade":
                        checkUpgrade();
                        break;
                    case "Calculate Discount":
                        calculateDiscount();
                        break;
                    case "Calculate Reward Points":
                        calculateRewardPoints();
                        break;
                    case "Cancel Product":
                        cancelProduct();
                        break;
                    case "Generate Bill":
                        generateBill();
                        break;
                    case "Display Visitor Details":
                        displayVisitorDetails();
                        break;
                    case "Clear Fields":
                        clearFields();
                        break;
                    case "Save to File":
                        saveToFile();
                        break;
                    case "Read from File":
                        readFromFile();
                        break;
                    
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(ArtGalleryGUI.this,"Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    /**
     * it is the method to add a new visitor.
     * it handles one user action. They validate inputs, update visitor records,
     * and show confirmation using dialog boxes.
     * it also uses try and catch block to handle exceptions.
     * it also uses JOptionPane to show dialog boxes.
     * it also checks for duplicate visitor IDs.
     */
private void addVisitor() {
        try {
            String visitorid = visitorIdField.getText().trim();
            String fullName = fullNameField.getText().trim();
            String contactNumber = contactNumberField.getText().trim();
            String ticketType = (String) ticketTypeCombo.getSelectedItem();

            if (visitorid.isEmpty()) 
            throw new RuntimeException("Visitor ID is required.");
            int visitorId = Integer.parseInt(visitorid);
            if (fullName.isEmpty() || contactNumber.isEmpty()) 
            throw new RuntimeException("Please fill all required fields");

            for (ArtGalleryVisitor visitor : visitors) {
                if (visitor.getvisitorId() == visitorId) 
                throw new RuntimeException("Visitor ID already exists!");
            }
            String gender = "";
            if (maleRadio.isSelected()) 
            gender = "Male";
            else if (femaleRadio.isSelected()) 
            gender = "Female";
            else if (othersRadio.isSelected()) 
            gender = "Others";
            else throw new
            RuntimeException("Please select a gender");

            int day = (Integer) dayCombo.getSelectedItem();
            String month = (String) monthCombo.getSelectedItem();
            int year = (Integer) yearCombo.getSelectedItem();
            String registrationDate = day + "/" + month + "/" + year;

            double ticketPrice = Double.parseDouble(ticketPriceField.getText());

            int confirm = JOptionPane.showConfirmDialog(this,"Do you want to add this visitor?","Confirm Add Visitor",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
            if (confirm == JOptionPane.YES_OPTION) {
                ArtGalleryVisitor visitor;
                if ("Standard".equals(ticketType)) {
                    visitor = new StandardVisitor(visitorId, fullName, gender, contactNumber, registrationDate, ticketPrice, ticketType);
                } else {
                    visitor = new EliteVisitor(visitorId, fullName, gender, contactNumber, registrationDate, ticketPrice, ticketType);
                }
                visitors.add(visitor);
                displayArea.setText("Visitor added:\n" + visitor.display());
                JOptionPane.showMessageDialog(this, "Visitor added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID,Please enter a proper id!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
/**
 * it finds a visitor by their ID from the visitors list.
 * @param visitorId
 * @return
 */
private ArtGalleryVisitor findVisitor(int visitorId) {
        for (ArtGalleryVisitor visitor : visitors) {
            if (visitor.getvisitorId() == visitorId) return visitor;
        }
        return null;
    }
    /**
     * it logs a visit of visitor and sets them as active.and it works only if the visitor exists.
     * it also uses try and catch block to handle exceptions.
     * it also uses JOptionPane to show dialog boxes.
     */
private void logVisit() {
        try {
            String visitorid = visitorIdField.getText().trim();
            if (visitorid.isEmpty()) throw new RuntimeException("Please enter Visitor ID");
            int visitorId = Integer.parseInt(visitorid);
            ArtGalleryVisitor visitor = findVisitor(visitorId);
            if (visitor == null) throw new RuntimeException("Visitor ID not found!");

            int confirm = JOptionPane.showConfirmDialog(this,"Do you want to log visit for Visitor ID: " + visitorId + "?","Confirm Log Visit",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
            if (confirm == JOptionPane.YES_OPTION) {
                visitor.logVisit();
                displayArea.setText("Visit logged for:\n" + visitor.display());
                JOptionPane.showMessageDialog(this, "Visit logged successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);                          
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    /**
     * it alllows a visitor to buy product
     * it checks if the visitor is active or not
     * it checks if the product is already purchased or not.
     * it also uses try and catch block to handle exceptions.
     * it throws NumberFormatException if the artwork price is not a valid number.
     * it also uses JOptionPane to show dialog boxes.
     */
private void buyProduct() {
        try {
            String visitorid = visitorIdField.getText().trim();
            String artworkName = artworkNameField.getText().trim();
            String artworkPriceText = artworkPriceField.getText().trim();

            if (visitorid.isEmpty()) throw new RuntimeException("Please fill Visitor ID");
            if (artworkName.isEmpty() || artworkPriceText.isEmpty()) throw new RuntimeException("Please fill Artwork Name and Artwork Price");

            int visitorId = Integer.parseInt(visitorid);
            ArtGalleryVisitor visitor = findVisitor(visitorId);
            if (visitor == null) throw new RuntimeException("Visitor ID not found!");

            double artworkPrice = Double.parseDouble(artworkPriceText);

            int confirm = JOptionPane.showConfirmDialog(this,"Do you want to buy product '" + artworkName + "' for $" + artworkPrice + "?","Confirm Buy Product",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
                
            if (confirm == JOptionPane.YES_OPTION) {
                visitor.buyProduct(artworkName, artworkPrice);
                displayArea.setText("Product purchased for:\n" + visitor.display());
                JOptionPane.showMessageDialog(this, "Product purchased successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number format in artwork price!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    /**
     * it assigns a personal art advisor to an elite visitor.
     * it checks if the visitor is elite or not.
     * it also uses try and catch block to handle exceptions.
     * it also uses JOptionPane to show dialog boxes.
     */
private void checkUpgrade() {
        try {
            String visitorid = visitorIdField.getText().trim();
            if (visitorid.isEmpty()) throw new RuntimeException("Please enter Visitor ID");
            int visitorId = Integer.parseInt(visitorid);
            ArtGalleryVisitor visitor = findVisitor(visitorId);
            if (visitor == null) throw new RuntimeException("Visitor ID not found!");

            if (visitor instanceof StandardVisitor) {
                int confirm = JOptionPane.showConfirmDialog(this,"Do you want to check upgrade eligibility for Visitor ID: " + visitorId + "?","Confirm Check Upgrade",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
                if (confirm == JOptionPane.YES_OPTION) {
                    StandardVisitor standardVisitor = (StandardVisitor) visitor;
                    boolean upgraded = standardVisitor.checkDiscountUpgrade();
                    displayArea.setText("Upgrade check for:\n" + standardVisitor.display());
                    if (upgraded) {
                        JOptionPane.showMessageDialog(this, "Discount upgraded to 15%!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(this, "Not eligible for discount upgrade yet.", "Info", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            } else {
                throw new RuntimeException("This feature is only available for Standard visitors!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void calculateDiscount() {
        try {
            int visitorId = Integer.parseInt(visitorIdField.getText().trim());
            if (visitorId == 0) throw new RuntimeException("Please enter Visitor ID");
            ArtGalleryVisitor visitor = findVisitor(visitorId);
            if (visitor == null) throw new RuntimeException("Visitor ID not found!");
            int confirm = JOptionPane.showConfirmDialog(this,"Do you want to calculate discount for Visitor ID: " + visitorId + "?","Confirm Calculate Discount",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
            if (confirm == JOptionPane.YES_OPTION) {
                double discount = visitor.calculateDiscount();
                displayArea.setText("Discount calculated for:\n" + visitor.display() + "\nDiscount: $" + discount);
                JOptionPane.showMessageDialog(this, "Discount calculated: $" + discount, "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
private void calculateRewardPoints() {
        try {
            String visitorid = visitorIdField.getText().trim();
            if (visitorid.isEmpty()) throw new RuntimeException("Please enter Visitor ID");
            int visitorId = Integer.parseInt(visitorid);
            ArtGalleryVisitor visitor = findVisitor(visitorId);
            if (visitor == null) throw new RuntimeException("Visitor ID not found!");

            int confirm = JOptionPane.showConfirmDialog(this,"Do you want to calculate reward points for Visitor ID: " + visitorId + "?","Confirm Calculate Reward Points",
            JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                double rewardPoints = visitor.calculateRewardPoint();
                displayArea.setText("Reward Points for:\n" + visitor.display() + "\nReward Points: " + rewardPoints);
                JOptionPane.showMessageDialog(this, "Reward Points: " + rewardPoints, "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
private void cancelProduct() {
        try {
            String visitorid = visitorIdField.getText().trim();
            String artworkName = artworkNameField.getText().trim();
            String cancellationReason = cancellationReasonField.getText().trim();

            if (visitorid.isEmpty() || artworkName.isEmpty() || cancellationReason.isEmpty())
                throw new RuntimeException("Please fill Visitor ID, Artwork Name, and Cancellation Reason  section!");

            int visitorId = Integer.parseInt(visitorid);
            ArtGalleryVisitor visitor = findVisitor(visitorId);
            if (visitor == null) throw new RuntimeException("Visitor ID not found!");

            int confirm = JOptionPane.showConfirmDialog(this,"Do you want to cancel product ? '" + artworkName + "' for Visitor ID: " + visitorId + "?","Confirm Cancel Product",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
            if (confirm == JOptionPane.YES_OPTION) {
                visitor.cancelProduct(artworkName, cancellationReason);
                displayArea.setText("Product cancelled for:\n" + visitor.display());
                JOptionPane.showMessageDialog(this, "Product cancelled successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    /**
     * it generates a bill for a visitor based on their ID.
     */
private void generateBill() {
        try {
            String visitorid = visitorIdField.getText().trim();
            if (visitorid.isEmpty()) throw new RuntimeException("Please enter Visitor ID");
            int visitorId = Integer.parseInt(visitorid);
            ArtGalleryVisitor visitor = findVisitor(visitorId);
            if (visitor == null) throw new RuntimeException("Visitor ID not found!");
            int confirm = JOptionPane.showConfirmDialog(this,"Do you want to generate bill for Visitor ID? " + visitorId + "?","Confirm Generate Bill",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
            if (confirm == JOptionPane.YES_OPTION) {
                String bill = visitor.generateBill();
                displayArea.setText(bill);
                try (PrintWriter writer = new PrintWriter(new FileWriter("Bill_" + visitorId + ".txt"))) {
                    writer.println(bill);
                }
                JOptionPane.showMessageDialog(this, "Bill is generated and saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    /**
    * it displays the complete details of a specific visitor including their ID,
    * name, gender, contact, ticket type, purchase history, and visit count.
    */
private void displayVisitorDetails() {
        try {
            String visitorid = visitorIdField.getText().trim();
            if (visitorid.isEmpty()) throw new RuntimeException("Please enter Visitor ID!");
            int visitorId = Integer.parseInt(visitorid);
            ArtGalleryVisitor visitor = findVisitor(visitorId);
            if (visitor == null) throw new RuntimeException("Visitor ID not found!");
            int confirm = JOptionPane.showConfirmDialog(this,"Do you want to display details for Visitor ID? " + visitorId + "?","Confirm Display Visitor Details",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
            if (confirm == JOptionPane.YES_OPTION) {
                String details = visitor.display();
                displayArea.setText(details);
                JOptionPane.showMessageDialog(this, "Visitor details displayed!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    /**
     * it assigns a personal art advisor to an elite visitor.
     * it checks if the visitor is elite or not.
     */
private void assignPersonalArtAdvisor() {
        try {
            String visitorid = visitorIdField.getText().trim();
            if (visitorid.isEmpty()) throw new RuntimeException("Please enter Visitor ID");
            int visitorId = Integer.parseInt(visitorid);
            ArtGalleryVisitor visitor = findVisitor(visitorId);
            if (visitor == null) throw new RuntimeException("Visitor ID not found!");

            if (visitor instanceof EliteVisitor) {
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Do you want to assign a Personal Art Advisor to Visitor ID: " + visitorId + "?",
                        "Confirm Assign Personal Art Advisor",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE);

                if (confirm == JOptionPane.YES_OPTION) {
                    EliteVisitor eliteVisitor = (EliteVisitor) visitor;
                    eliteVisitor.assignedPersonalArtAdvisor();
                    displayArea.setText("Personal Art Advisor assigned for:\n" + eliteVisitor.display());
                    JOptionPane.showMessageDialog(this, "Personal Art Advisor assigned successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                throw new IllegalArgumentException("This feature is only available for Elite visitors!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    /**
     * it saves the visitor details to a file named "VisitorDetails.txt".
     * it checks if there are any visitors to save.
     * it also uses try and catch block to handle exceptions.
     * it also uses JOptionPane to show dialog boxes.
     */
 private void saveToFile() {
        try {
            if (visitors.isEmpty()) throw new RuntimeException("No visitors to save!");

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Do you want to save visitor data to file?",
                    "Confirm Save to File",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                try (PrintWriter writer = new PrintWriter(new FileWriter("VisitorDetails.txt"))) {
                    writer.printf("%-5s %-15s %-15s %-15s %-25s %-20s %-10s %-10s %-10s %-15s %-10s %-15s %-15s %-15s\n",
                        "ID", "Name", "Location", "Phone", "Email", "Membership Start Date", "Plan", "Price",
                        "Attendance", "Loyalty Points", "Active Status", "Full Payment", "Discount Amount", "Net Amount Paid");
                    for (ArtGalleryVisitor visitor : visitors) {
                        writer.println(visitor.display());
                    }
                }
                JOptionPane.showMessageDialog(this, "Data saved to VisitorDetails.txt successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    /**
     * it reads the visitor details from a file and displays them in a new window.
     * it also uses try and catch block to handle exceptions.
     */
private void readFromFile() {
        try {
            JFrame displayFrame = new JFrame("Visitor Details from File");
            JTextArea fileDisplayArea = new JTextArea(20, 80);
            fileDisplayArea.setEditable(false);
            fileDisplayArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

            try (BufferedReader reader = new BufferedReader(new FileReader("VisitorDetails.txt"))) {
                String content = "";
                String line;
                while ((line = reader.readLine()) != null) {
                    content = content + line + "\n";
                }
                fileDisplayArea.setText(content);
            }

            displayFrame.add(new JScrollPane(fileDisplayArea));
            displayFrame.setSize(900, 600);
            displayFrame.setLocationRelativeTo(this);
            displayFrame.setVisible(true);

            JOptionPane.showMessageDialog(this, "File data loaded successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (FileNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "File not found: VisitorDetails.txt", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error reading file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    /**
    * Clears all the input fields in the form to allow for new entry.
    * Useful after submitting or canceling an operation.
    * It also uses JOptionPane to show dialog boxes.
    */
private void clearFields() {
        int confirm = JOptionPane.showConfirmDialog(this,"Do you want to clear all fields?","Confirm Clear Fields",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            visitorIdField.setText("");
            fullNameField.setText("");
            contactNumberField.setText("");
            artworkNameField.setText("");
            artworkPriceField.setText("");
            cancellationReasonField.setText("");
            genderGroup.clearSelection();
            dayCombo.setSelectedIndex(0);
            monthCombo.setSelectedIndex(0);
            yearCombo.setSelectedIndex(0);
            ticketTypeCombo.setSelectedIndex(0);
            ticketPriceField.setText("1000");
            displayArea.setText("");
            JOptionPane.showMessageDialog(this, "All fields are cleared successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }
public static void main(String[] args) {
                
                new ArtGalleryGUI().setVisible(true);
            }
        };
