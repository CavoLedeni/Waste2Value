import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


class User {
    private String username;
    private String password;
    private String fullName;
    private String role;
    private String location;

    public User(String username, String password, String fullName, String role, String location) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
        this.location = location;
    }


    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getFullName() { return fullName; }
    public String getRole() { return role; }
    public String getLocation() { return location; }
}


class WasteListing {
    private static int nextId = 1;
    private int id;
    private String title;
    private String category;
    private double quantity;
    private String location;
    private String ownerUsername;
    private boolean active;

    public WasteListing(String title, String category, double quantity, String location, String ownerUsername) {
        this.id = nextId++;
        this.title = title;
        this.category = category;
        this.quantity = quantity;
        this.location = location;
        this.ownerUsername = ownerUsername;
        this.active = true;
    }


    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public double getQuantity() { return quantity; }
    public String getLocation() { return location; }
    public String getOwnerUsername() { return ownerUsername; }
    public boolean isActive() { return active; }

    public String getShortDescription() {
        return String.format("%s - %s (%.0f kg) @ %s", category, title, quantity, location);
    }
}


public class Waste2ValueGUI extends JFrame {
    private User currentUser = null;
    private List<User> users = new ArrayList<>();
    private List<WasteListing> listings = new ArrayList<>();
    private Map<String, List<String>> offers = new HashMap<>();


    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JTable listingsTable;
    private DefaultTableModel listingsModel;

    public Waste2ValueGUI(){
        initializeSampleData();
        setupGUI();
    }

    private void initializeSampleData() {

        users.add(new User("marko", "123", "Marko Petrović", "Vlasnik otpada", "Novi Sad"));
        users.add(new User("ana", "123", "Ana Janković", "Kupac", "Beograd"));
        users.add(new User("ivan", "123", "Ivan Nikolić", "Prevoznik", "Niš"));


        listings.add(new WasteListing("Plastika PET", "Plastika", 200, "Novi Sad", "marko"));
        listings.add(new WasteListing("Staklo ambalaža", "Staklo", 150, "Beograd", "marko"));
        listings.add(new WasteListing("Kartonska ambalaža", "Papir", 300, "Niš", "marko"));
    }

    private void setupGUI() {
        setTitle("Waste2Value - Reciklažna platforma");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);


        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);


        mainPanel.add(createLoginPanel(), "LOGIN");
        mainPanel.add(createRegisterPanel(), "REGISTER");
        mainPanel.add(createDashboardPanel(), "DASHBOARD");
        mainPanel.add(createListingsPanel(), "LISTINGS");
        mainPanel.add(createAddListingPanel(), "ADD_LISTING");

        add(mainPanel);
        showLoginScreen();
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 255, 240));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Title
        JLabel titleLabel = new JLabel("Waste2Value");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(46, 139, 87));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        JLabel subtitleLabel = new JLabel("Povezujemo otpad sa reciklažom");
        subtitleLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        gbc.gridy = 1;
        panel.add(subtitleLabel, gbc);


        gbc.gridwidth = 1;
        gbc.gridy = 2; gbc.gridx = 0;
        panel.add(new JLabel("Korisničko ime:"), gbc);

        gbc.gridx = 1;
        JTextField usernameField = new JTextField(15);
        panel.add(usernameField, gbc);

        gbc.gridy = 3; gbc.gridx = 0;
        panel.add(new JLabel("Lozinka:"), gbc);

        gbc.gridx = 1;
        JPasswordField passwordField = new JPasswordField(15);
        panel.add(passwordField, gbc);


        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel();
        JButton loginButton = new JButton("Prijava");
        JButton registerButton = new JButton("Registracija");

        loginButton.setBackground(new Color(46, 139, 87));
        loginButton.setForeground(Color.WHITE);
        registerButton.setBackground(new Color(70, 130, 180));
        registerButton.setForeground(Color.WHITE);

        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            login(username, password);
        });

        registerButton.addActionListener(e -> showRegisterScreen());

        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);
        panel.add(buttonPanel, gbc);

        return panel;
    }

    private JPanel createRegisterPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 255, 240));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Registracija");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(46, 139, 87));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);


        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 0;
        panel.add(new JLabel("Korisničko ime:"), gbc);
        gbc.gridx = 1;
        JTextField usernameField = new JTextField(15);
        panel.add(usernameField, gbc);

        gbc.gridy = 2; gbc.gridx = 0;
        panel.add(new JLabel("Lozinka:"), gbc);
        gbc.gridx = 1;
        JPasswordField passwordField = new JPasswordField(15);
        panel.add(passwordField, gbc);

        gbc.gridy = 3; gbc.gridx = 0;
        panel.add(new JLabel("Ime i prezime:"), gbc);
        gbc.gridx = 1;
        JTextField fullNameField = new JTextField(15);
        panel.add(fullNameField, gbc);

        gbc.gridy = 4; gbc.gridx = 0;
        panel.add(new JLabel("Uloga:"), gbc);
        gbc.gridx = 1;
        JComboBox<String> roleCombo = new JComboBox<>(new String[]{"Vlasnik otpada", "Kupac", "Prevoznik"});
        panel.add(roleCombo, gbc);

        gbc.gridy = 5; gbc.gridx = 0;
        panel.add(new JLabel("Lokacija:"), gbc);
        gbc.gridx = 1;
        JTextField locationField = new JTextField(15);
        panel.add(locationField, gbc);

        gbc.gridy = 6; gbc.gridx = 0; gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel();
        JButton registerButton = new JButton("Registruj se");
        JButton backButton = new JButton("Nazad na prijavu");

        registerButton.setBackground(new Color(46, 139, 87));
        registerButton.setForeground(Color.WHITE);
        backButton.setBackground(Color.GRAY);
        backButton.setForeground(Color.WHITE);

        registerButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            String fullName = fullNameField.getText();
            String role = (String) roleCombo.getSelectedItem();
            String location = locationField.getText();

            registerUser(username, password, fullName, role, location);
        });

        backButton.addActionListener(e -> showLoginScreen());

        buttonPanel.add(registerButton);
        buttonPanel.add(backButton);
        panel.add(buttonPanel, gbc);

        return panel;
    }

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 255, 240));


        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(46, 139, 87));
        headerPanel.setPreferredSize(new Dimension(800, 60));

        JLabel welcomeLabel = new JLabel("Dobrodošli u Waste2Value!", SwingConstants.CENTER);
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        headerPanel.add(welcomeLabel, BorderLayout.CENTER);

        JButton logoutButton = new JButton("Odjava");
        logoutButton.addActionListener(e -> logout());
        headerPanel.add(logoutButton, BorderLayout.EAST);

        panel.add(headerPanel, BorderLayout.NORTH);


        JPanel dashboardPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        dashboardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        dashboardPanel.setBackground(new Color(240, 255, 240));


        String[] buttons = {"Pregled Oglasa", "Dodaj Oglas", "Moji Oglasi", "Statistika"};
        Color[] colors = {new Color(70, 130, 180), new Color(46, 139, 87), new Color(210, 180, 140), new Color(147, 112, 219)};

        for (int i = 0; i < buttons.length; i++) {
            JButton cardButton = new JButton(buttons[i]);
            cardButton.setBackground(colors[i]);
            cardButton.setForeground(Color.WHITE);
            cardButton.setFont(new Font("Arial", Font.BOLD, 16));
            cardButton.setPreferredSize(new Dimension(150, 100));

            final String action = buttons[i];
            cardButton.addActionListener(e -> handleDashboardAction(action));

            dashboardPanel.add(cardButton);
        }

        panel.add(dashboardPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createListingsPanel() {
        JPanel panel = new JPanel(new BorderLayout());


        JPanel headerPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Dostupni Oglasi za Otpad", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        headerPanel.add(titleLabel, BorderLayout.CENTER);

        JButton backButton = new JButton("Nazad na Dashboard");
        backButton.addActionListener(e -> showDashboardScreen());
        headerPanel.add(backButton, BorderLayout.EAST);

        panel.add(headerPanel, BorderLayout.NORTH);


        String[] columns = {"ID", "Naslov", "Kategorija", "Količina (kg)", "Lokacija", "Vlasnik"};
        listingsModel = new DefaultTableModel(columns, 0);
        listingsTable = new JTable(listingsModel);
        updateListingsTable();

        JScrollPane scrollPane = new JScrollPane(listingsTable);
        panel.add(scrollPane, BorderLayout.CENTER);


        JPanel actionsPanel = new JPanel();
        JButton refreshButton = new JButton("Osveži");
        JButton makeOfferButton = new JButton("Napravi Ponudu");

        refreshButton.addActionListener(e -> updateListingsTable());
        makeOfferButton.addActionListener(e -> makeOffer());

        actionsPanel.add(refreshButton);
        actionsPanel.add(makeOfferButton);
        panel.add(actionsPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createAddListingPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Dodaj Novi Oglas");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 0;
        panel.add(new JLabel("Naslov oglasa:"), gbc);
        gbc.gridx = 1;
        JTextField titleField = new JTextField(20);
        panel.add(titleField, gbc);

        gbc.gridy = 2; gbc.gridx = 0;
        panel.add(new JLabel("Kategorija:"), gbc);
        gbc.gridx = 1;
        JComboBox<String> categoryCombo = new JComboBox<>(new String[]{"Plastika", "Staklo", "Papir", "Metal", "Elektronika", "Bio otpad"});
        panel.add(categoryCombo, gbc);

        gbc.gridy = 3; gbc.gridx = 0;
        panel.add(new JLabel("Količina (kg):"), gbc);
        gbc.gridx = 1;
        JTextField quantityField = new JTextField(10);
        panel.add(quantityField, gbc);

        gbc.gridy = 4; gbc.gridx = 0;
        panel.add(new JLabel("Lokacija:"), gbc);
        gbc.gridx = 1;
        JTextField locationField = new JTextField(15);
        panel.add(locationField, gbc);

        gbc.gridy = 5; gbc.gridx = 0; gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Dodaj Oglas");
        JButton backButton = new JButton("Nazad");

        addButton.setBackground(new Color(46, 139, 87));
        addButton.setForeground(Color.WHITE);
        backButton.setBackground(Color.GRAY);
        backButton.setForeground(Color.WHITE);

        addButton.addActionListener(e -> {
            String title = titleField.getText();
            String category = (String) categoryCombo.getSelectedItem();
            String quantityText = quantityField.getText();
            String location = locationField.getText();

            try {
                double quantity = Double.parseDouble(quantityText);
                addListing(title, category, quantity, location);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Molimo unesite validnu količinu!", "Greška", JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> showDashboardScreen());

        buttonPanel.add(addButton);
        buttonPanel.add(backButton);
        panel.add(buttonPanel, gbc);

        return panel;
    }


    private void login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                currentUser = user;
                showDashboardScreen();
                JOptionPane.showMessageDialog(this, "Dobrodošli " + user.getFullName() + "!", "Uspešna prijava", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Pogrešno korisničko ime ili lozinka!", "Greška", JOptionPane.ERROR_MESSAGE);
    }

    private void registerUser(String username, String password, String fullName, String role, String location) {
        // Validate inputs
        if (username.isEmpty() || password.isEmpty() || fullName.isEmpty() || location.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Molimo popunite sva polja!", "Greška", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (User user : users) {
            if (user.getUsername().equals(username)) {
                JOptionPane.showMessageDialog(this, "Korisničko ime već postoji!", "Greška", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        users.add(new User(username, password, fullName, role, location));
        JOptionPane.showMessageDialog(this, "Uspešno ste se registrovali! Sada se možete prijaviti.");
        showLoginScreen();
    }

    private void addListing(String title, String category, double quantity, String location) {
        if (currentUser != null) {
            if (title.isEmpty() || location.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Molimo popunite sva polja!", "Greška", JOptionPane.ERROR_MESSAGE);
                return;
            }

            listings.add(new WasteListing(title, category, quantity, location, currentUser.getUsername()));
            JOptionPane.showMessageDialog(this, "Oglas uspešno dodat!");
            showDashboardScreen();
        }
    }

    private void updateListingsTable() {
        listingsModel.setRowCount(0);
        for (WasteListing listing : listings) {
            if (listing.isActive()) {
                listingsModel.addRow(new Object[]{
                        listing.getId(),
                        listing.getTitle(),
                        listing.getCategory(),
                        listing.getQuantity(),
                        listing.getLocation(),
                        listing.getOwnerUsername()
                });
            }
        }
    }

    private void makeOffer() {
        if (currentUser == null) return;

        int selectedRow = listingsTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Molimo odaberite oglas prvo!");
            return;
        }

        String offer = JOptionPane.showInputDialog(this, "Unesite vašu ponudu za ovaj oglas:");
        if (offer != null && !offer.trim().isEmpty()) {
            int listingId = (int) listingsModel.getValueAt(selectedRow, 0);
            String listingOwner = (String) listingsModel.getValueAt(selectedRow, 5);

            offers.computeIfAbsent(listingOwner, k -> new ArrayList<>()).add(
                    String.format("Ponuda za oglas %d od %s: %s", listingId, currentUser.getFullName(), offer)
            );

            JOptionPane.showMessageDialog(this, "Ponuda uspešno poslata!");
        }
    }

    private void handleDashboardAction(String action) {
        switch (action) {
            case "Pregled Oglasa":
                showListingsScreen();
                break;
            case "Dodaj Oglas":
                showAddListingScreen();
                break;
            case "Moji Oglasi":
                JOptionPane.showMessageDialog(this, "Funkcionalnost u izradi...");
                break;
            case "Statistika":
                showStatistics();
                break;
        }
    }

    private void showStatistics() {
        long totalListings = listings.stream().filter(WasteListing::isActive).count();
        double totalWaste = listings.stream().filter(WasteListing::isActive).mapToDouble(WasteListing::getQuantity).sum();
        double co2Savings = totalWaste * 2.1; // Simplified calculation

        String stats = String.format(
                "Statistika platforme:\n\n" +
                        "Ukupno aktivnih oglasa: %d\n" +
                        "Ukupna količina otpada: %.0f kg\n" +
                        "Procenjena ušteda CO₂: %.1f kg\n\n" +
                        "Hvala što doprinosite reciklaži!",
                totalListings, totalWaste, co2Savings
        );

        JOptionPane.showMessageDialog(this, stats, "Statistika", JOptionPane.INFORMATION_MESSAGE);
    }


    private void showLoginScreen() {
        cardLayout.show(mainPanel, "LOGIN");
        currentUser = null;
    }

    private void showRegisterScreen() {
        cardLayout.show(mainPanel, "REGISTER");
    }

    private void showDashboardScreen() {
        cardLayout.show(mainPanel, "DASHBOARD");
    }

    private void showListingsScreen() {
        updateListingsTable();
        cardLayout.show(mainPanel, "LISTINGS");
    }

    private void showAddListingScreen() {
        if (currentUser != null && currentUser.getRole().equals("Vlasnik otpada")) {
            cardLayout.show(mainPanel, "ADD_LISTING");
        } else {
            JOptionPane.showMessageDialog(this, "Samo vlasnici otpada mogu dodavati oglase!", "Greška", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void logout() {
        currentUser = null;
        showLoginScreen();
    }


    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }


        SwingUtilities.invokeLater(() -> {
            Waste2ValueGUI app = new Waste2ValueGUI();
            app.setVisible(true);
        });
    }
}