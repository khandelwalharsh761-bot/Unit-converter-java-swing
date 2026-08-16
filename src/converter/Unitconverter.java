package converter;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.beans.PropertyChangeListener;

public class Unitconverter {
    private JFrame frame;
    private JLabel inputLabel,outputLabel;
    private JTextField input,output;
    private JComboBox<String> fromUnit;
    private JComboBox<String> toUnit;
    private JButton convertButton;
    public void initComponents(){
        frame=new JFrame("Unit Converter");
        frame.setSize(400,150);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        inputLabel=new JLabel("Input: ");
        input=new JTextField(10);
        outputLabel=new JLabel("Output: ");
        output=new JTextField(10);
        output.setEditable(false);//vo edit na ho sakhe isliye isse bna rhe hai
        fromUnit=new JComboBox<String>(new String[] {"Meters","Feet","Inches","Centimeters"});
        toUnit=new JComboBox<String>(new String[] {"Meters","Feet","Inches","Centimeters"});
        convertButton=new JButton("Convert");

        inputLabel.setBounds(20,20,100,20);
        input.setBounds(150,20,100,20);
        fromUnit.setBounds(270,20,100,20);

        outputLabel.setBounds(20,50,100,20);
        output.setBounds(150,50,100,20);
        toUnit.setBounds(270,50,100,20);

        convertButton.setBounds(150,80,100,20);

        convertButton.addActionListener(new ConvertActionListerner());
        frame.add(inputLabel);
        frame.add(input);
        frame.add(fromUnit);
        frame.add(outputLabel);
        frame.add(output);
        frame.add(toUnit);
        frame.add(convertButton);
        frame.setVisible(true);
    }
    public Unitconverter(){
        initComponents();
    }
    public static void main(String[] args){
        new Unitconverter();
    }
    public static double metersToMeters(double inputValue){
        double outputValue;
        outputValue=inputValue;
        return outputValue;
    }
    public static double metersToCentimeters(double inputValue){
        double outputValue;
        outputValue=inputValue*100;
        return outputValue;
    }
    public static double metersToFeet(double inputValue){
        double outputValue;
        outputValue=inputValue*3.28084;
        return outputValue;
    }
    public static double metersToInches(double inputValue){
        double outputValue;
        outputValue=inputValue*3.28084*12;
        return outputValue;
    }
    public static double FeetToMeters(double inputValue) {
        double outputValue;
        outputValue = inputValue/3.28084;
        return outputValue;
    }
    public static double FeetToCentimeters(double inputValue) {
        double outputValue;
        outputValue = inputValue/3.28084*100;
        return outputValue;
    }
    public static double FeetToFeet(double inputValue) {
        double outputValue;
        outputValue = inputValue;
        return outputValue;
    }
    public static double FeetToInches(double inputValue) {
        double outputValue;
        outputValue = inputValue*12;
        return outputValue;
    }
    public static double InchesToMeters(double inputValue){
        double outputValue;
        outputValue=inputValue/12/3.28084;
        return outputValue;
    }
    public static double InchesToCentimeters(double inputValue){
        double outputValue;
        outputValue=inputValue/12/3.28084*100;
        return outputValue;
    }
    public static double InchesToFeet(double inputValue){
        double outputValue;
        outputValue=inputValue/12;
        return outputValue;
    }
    public static double InchesToInches(double inputValue){
        double outputValue;
        outputValue=inputValue;
        return outputValue;
    }
    public static double CentimetersToMeters(double inputValue){
        double outputValue;
        outputValue=inputValue*100;
        return outputValue;
    }
    public static double CentimetersToCentimeters(double inputValue){
        double outputValue;
        outputValue=inputValue;
        return outputValue;
    }
    public static double CentimetersToInches(double inputValue){
        double outputValue;
        outputValue=inputValue/100*3.28084*12;
        return outputValue;
    }
    public static double CentimetersToFeet(double inputValue){
        double outputValue;
        outputValue=inputValue/100*3.28084;
        return outputValue;
    }
    private class ConvertActionListerner implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
            String fromUnitType=fromUnit.getSelectedItem().toString();
            String toUnitType=toUnit.getSelectedItem().toString();
            double inputValue=Double.parseDouble(input.getText());
            double outputValue=0.0;

            if(fromUnitType.equals("Meters")){
                if(toUnitType.equals("Meters")){
                    outputValue=Unitconverter.metersToMeters(inputValue);
                }
                else if(toUnitType.equals("Feet")) {
                    outputValue = Unitconverter.metersToFeet(inputValue);
                }
                else if(toUnitType.equals("Inches")) {
                    outputValue = Unitconverter.metersToInches(inputValue);
                }
                else if(toUnitType.equals("Centimeters")) {
                    outputValue = Unitconverter.metersToCentimeters(inputValue);
                }
            }
            else if(fromUnitType.equals("Feet")){
                if(toUnitType.equals("Meters")){
                    outputValue=Unitconverter.FeetToMeters(inputValue);
                }
                else if(toUnitType.equals("Feet")) {
                    outputValue = Unitconverter.FeetToFeet(inputValue);
                }
                else if(toUnitType.equals("Inches")) {
                    outputValue = Unitconverter.FeetToInches(inputValue);
                }
                else if(toUnitType.equals("Centimeters")) {
                    outputValue = Unitconverter.FeetToCentimeters(inputValue);
                }
            }
            else if(fromUnitType.equals("Inches")){
                if(toUnitType.equals("Meters")){
                    outputValue=Unitconverter.InchesToMeters(inputValue);
                }
                else if(toUnitType.equals("Feet")) {
                    outputValue = Unitconverter.InchesToFeet(inputValue);
                }
                else if(toUnitType.equals("Inches")) {
                    outputValue = Unitconverter.InchesToInches(inputValue);
                }
                else if(toUnitType.equals("Centimeters")) {
                    outputValue = Unitconverter.InchesToCentimeters(inputValue);
                }
            }
            else if(fromUnitType.equals("Centimeters")){
                if(toUnitType.equals("Meters")){
                    outputValue=Unitconverter.CentimetersToMeters(inputValue);
                }
                else if(toUnitType.equals("Feet")) {
                    outputValue = Unitconverter.CentimetersToFeet(inputValue);
                }
                else if(toUnitType.equals("Inches")) {
                    outputValue = Unitconverter.CentimetersToInches(inputValue);
                }
                else if(toUnitType.equals("Centimeters")) {
                    outputValue = Unitconverter.CentimetersToCentimeters(inputValue);
                }

            }
            output.setText(""+outputValue);
        }
    }
}
