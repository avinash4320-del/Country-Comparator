package CountryJava;

import javax.swing.*;
import java.awt.*;

public class CountryGUI {

    private CountryService service;
    private BarChart chart;

    public CountryGUI() {

        service = new CountryService();

        JFrame frame = new JFrame("Country Explorer"); //Creates the window
        frame.setSize(700, 500); // Sets window size
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //Exits the program when the window gets closed

        JTextField input1 = new JTextField(10); //Input box with width 10
        JTextField input2 = new JTextField(10);

        JButton searchBtn = new JButton("Search"); //Buttons that can be pressed to do different functions
        JButton compareBtn = new JButton("Compare");

        JTextArea output = new JTextArea(); //Area to display text
        output.setEditable(false); //User can't type text in output

        chart = new BarChart();

        JPanel top = new JPanel(); //Adds panel to window
        top.add(new JLabel("Country 1:")); //Adds label to window
        top.add(input1);
        top.add(new JLabel("Country 2:"));
        top.add(input2);
        top.add(searchBtn);
        top.add(compareBtn);

        frame.add(top, BorderLayout.NORTH); //places panel at the top of the window
        frame.add(new JScrollPane(output), BorderLayout.CENTER); //places a scrollable pane in the middle of the window
        frame.add(chart, BorderLayout.SOUTH); //places the chart at the bottom of the window

        searchBtn.addActionListener(e -> { //will run the search code written below when button is pressed
            Country c = service.getCountry(input1.getText()); //gets the country from the provided api when user inputs it
            if (c != null) {
                output.setText(c.getSummary());
            } else {
                output.setText("Not found");
            }
        });

        compareBtn.addActionListener(e -> { //will run the compare code written below when the button is pressed
            Country c1 = service.getCountry(input1.getText());
            Country c2 = service.getCountry(input2.getText());

            if (c1 != null && c2 != null) {
                output.setText(c1.getSummary() + "\n\n" + c2.getSummary());
                chart.setData(c1, c2); //sends data to BarChart.java to display the chart
            } else {
                output.setText("Enter two valid countries");
            }
        });

        frame.setLocationRelativeTo(null); //puts the window in the center of the screen
        frame.setVisible(true); //shows the window
    }
}
//GUI Events - Unit 9