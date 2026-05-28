package com.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Task 1: Membership Tier Evaluator
 * 
 * This JavaFX application calculates membership benefits based on annual purchase amount
 * and selected tier (Bronze, Silver, or Gold).
 * 
 * Demonstrates:
 * - Conditional statements (if-else, switch)
 * - JavaFX UI components (RadioButton, TextField, Button, Label)
 * - Event handling
 * - Input validation
 */
public class MembershipTierEvaluator extends Application {
    
    private TextField purchaseAmountField;
    private ToggleGroup tierGroup;
    private Label resultLabel;
    private Label errorLabel;
    
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Membership Tier Evaluator");
        
        // Main container
        VBox mainContainer = new VBox(15);
        mainContainer.setPadding(new Insets(20));
        
        // Title
        Label titleLabel = new Label("Smart City Membership Rewards");
        titleLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold;");
        
        // Input section
        HBox inputSection = new HBox(10);
        Label purchaseLabel = new Label("Annual Purchase Amount ($):");
        purchaseAmountField = new TextField();
        purchaseAmountField.setPrefWidth(200);
        inputSection.getChildren().addAll(purchaseLabel, purchaseAmountField);
        
        // Tier selection section
        VBox tierSection = new VBox(8);
        Label tierLabel = new Label("Select Membership Tier:");
        tierLabel.setStyle("-fx-font-weight: bold;");
        
        tierGroup = new ToggleGroup();
        RadioButton bronzeRadio = new RadioButton("Bronze (5% discount, 1 point per $10)");
        bronzeRadio.setToggleGroup(tierGroup);
        bronzeRadio.setUserData("Bronze");
        
        RadioButton silverRadio = new RadioButton("Silver (10% discount, 2 points per $10)");
        silverRadio.setToggleGroup(tierGroup);
        silverRadio.setUserData("Silver");
        
        RadioButton goldRadio = new RadioButton("Gold (15% discount, 5 points per $10)");
        goldRadio.setToggleGroup(tierGroup);
        goldRadio.setUserData("Gold");
        
        tierSection.getChildren().addAll(tierLabel, bronzeRadio, silverRadio, goldRadio);
        
        // Calculate button
        Button calculateButton = new Button("Calculate Benefits");
        calculateButton.setStyle("-fx-font-size: 12; -fx-padding: 10;");
        calculateButton.setOnAction(event -> calculateBenefits());
        
        // Error label
        errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red;");
        
        // Result label
        resultLabel = new Label();
        resultLabel.setStyle("-fx-font-size: 14; -fx-font-weight: bold; -fx-text-fill: green;");
        resultLabel.setWrapText(true);
        
        // Add all components to main container
        mainContainer.getChildren().addAll(
            titleLabel,
            new Separator(),
            inputSection,
            tierSection,
            calculateButton,
            errorLabel,
            resultLabel
        );
        
        // Scene setup
        Scene scene = new Scene(mainContainer, 500, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    /**
     * Calculates membership benefits based on purchase amount and tier.
     * Demonstrates conditional logic and input validation.
     */
    private void calculateBenefits() {
        errorLabel.setText("");
        resultLabel.setText("");
        
         // Validate input
         String purchaseInput = purchaseAmountField.getText().trim();
         if (purchaseInput.isEmpty()) {
             errorLabel.setText("Error: Purchase amount is required.");
             return;
         }
        
        double purchaseAmount;
        try {
            purchaseAmount = Double.parseDouble(purchaseInput);
            if (purchaseAmount < 0) {
                errorLabel.setText("Error: Purchase amount cannot be negative.");
                return;
            }
        } catch (NumberFormatException e) {
            errorLabel.setText("Error: Please enter a valid number.");
            return;
        }
        
         // Validate tier selection
         if (tierGroup.getSelectedToggle() == null) {
             errorLabel.setText("Error: Please select a membership tier.");
             return;
         }
         
         var selectedToggle = tierGroup.getSelectedToggle();
         String selectedTier = (String) selectedToggle.getUserData();
        
        // Calculate benefits using conditional logic
        double discount = calculateDiscount(selectedTier);
        int loyaltyPoints = calculateLoyaltyPoints(selectedTier, purchaseAmount);
        double discountedAmount = purchaseAmount * (1 - discount / 100);
        
        // Display results
        String result = String.format(
            "Tier: %s\nPurchase Amount: $%.2f\nDiscount: %.1f%%\nDiscounted Amount: $%.2f\nLoyalty Points: %d",
            selectedTier, purchaseAmount, discount, discountedAmount, loyaltyPoints
        );
        resultLabel.setText(result);
    }
    
    /**
     * Calculates discount percentage based on membership tier.
     * Demonstrates switch statement.
     */
    static double calculateDiscount(String tier) {
        switch (tier) {
            case "Bronze":
                return 5.0;
            case "Silver":
                return 10.0;
            case "Gold":
                return 15.0;
            default:
                return 0.0;
        }
    }
    
     /**
      * Calculates loyalty points based on tier and purchase amount.
      * Demonstrates conditional logic and arithmetic operations.
      */
     static int calculateLoyaltyPoints(String tier, double purchaseAmount) {
         int pointsPerTenDollars;
         
         switch (tier) {
             case "Bronze":
                 pointsPerTenDollars = 1;
                 break;
             case "Silver":
                 pointsPerTenDollars = 2;
                 break;
             case "Gold":
                 pointsPerTenDollars = 5;
                 break;
             default:
                 pointsPerTenDollars = 0;
         }
         
         return (int) (purchaseAmount / 10) * pointsPerTenDollars;
     }
    
    private static void runTests() {
        System.out.println("Running tests...");
        // Test calculateDiscount
        assert calculateDiscount("Bronze") == 5.0 : "Bronze discount should be 5.0";
        assert calculateDiscount("Silver") == 10.0 : "Silver discount should be 10.0";
        assert calculateDiscount("Gold") == 15.0 : "Gold discount should be 15.0";
        assert calculateDiscount("Platinum") == 0.0 : "Unknown tier discount should be 0.0";
        System.out.println("calculateDiscount tests passed.");
        // Test calculateLoyaltyPoints
        assert calculateLoyaltyPoints("Bronze", 100) == 10 : "100 at Bronze should give 10 points";
        assert calculateLoyaltyPoints("Silver", 100) == 20 : "100 at Silver should give 20 points";
        assert calculateLoyaltyPoints("Gold", 100) == 50 : "100 at Gold should give 50 points";
        assert calculateLoyaltyPoints("Bronze", 55) == 5 : "55 at Bronze should give 5 points (55/10=5)";
        assert calculateLoyaltyPoints("Silver", 0) == 0 : "Zero purchase gives zero points";
        System.out.println("calculateLoyaltyPoints tests passed.");
        System.out.println("All tests passed.");
    }
    
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("test")) {
            runTests();
        } else {
            launch(args);
        }
    }
}