import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class CountryCitySelector extends JFrame {
    private JComboBox<String> countryBox = new JComboBox<>(new String[]{"USA", "India", "UK"});
    private JComboBox<String> cityBox = new JComboBox<>();

    private Map<String, String[]> countryCityMap = new HashMap<>();

    public CountryCitySelector() {
        setTitle("Country-City Selector");
        setSize(300, 120);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        countryCityMap.put("USA", new String[]{"New York", "Los Angeles", "Chicago"});
        countryCityMap.put("India", new String[]{"Mumbai", "Delhi", "Bangalore"});
        countryCityMap.put("UK", new String[]{"London", "Manchester", "Bristol"});

        add(new JLabel("Country:"));
        add(countryBox);
        add(new JLabel("City:"));
        add(cityBox);

        countryBox.addActionListener(e -> updateCities());
        updateCities(); // initialize

        setVisible(true);
    }

    private void updateCities() {
        String selectedCountry = (String) countryBox.getSelectedItem();
        cityBox.removeAllItems();
        for (String city : countryCityMap.get(selectedCountry)) {
            cityBox.addItem(city);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CountryCitySelector::new);
    }
}
