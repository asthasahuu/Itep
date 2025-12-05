package Project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton, showHideBtn;
    private JLabel messageLabel;

    private final String VALID_USERNAME = "sahuastha39@gmail.com";
    private final String VALID_PASSWORD = "97533@";

    public Login() {

        setTitle("Pharmacy Management System - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        // Background Panel
        BackgroundPanel backgroundPanel = new BackgroundPanel(
                new ImageIcon(getClass().getResource("med.jpg")).getImage()
        );
        backgroundPanel.setLayout(new GridBagLayout());

        // Form Panel
        JPanel formPanel = new JPanel(null);
        formPanel.setPreferredSize(new Dimension(350, 320));
        formPanel.setBackground(new Color(255, 255, 255, 230));
        formPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));

        JLabel title = new JLabel("Pharmacy Login", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setBounds(75, 20, 200, 30);
        formPanel.add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(40, 70, 100, 25);
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(userLabel);

        usernameField = new JTextField("Enter username");
        usernameField.setForeground(Color.GRAY);
        usernameField.setBounds(40, 100, 260, 30);
        formPanel.add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passLabel.setBounds(40, 140, 100, 25);
        formPanel.add(passLabel);

        passwordField = new JPasswordField("Enter password");
        passwordField.setEchoChar((char) 0);
        passwordField.setForeground(Color.GRAY);
        passwordField.setBounds(40, 170, 220, 30);
        formPanel.add(passwordField);

        // Show/Hide Button
        showHideBtn = new JButton("Show");
        showHideBtn.setBounds(265, 170, 60, 30);
        showHideBtn.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        formPanel.add(showHideBtn);

        showHideBtn.addActionListener(e -> togglePasswordVisibility());

        // Placeholder Logic
        usernameField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (usernameField.getText().equals("Enter username")) {
                    usernameField.setText("");
                    usernameField.setForeground(Color.BLACK);
                }
            }
            public void focusLost(FocusEvent e) {
                if (usernameField.getText().trim().isEmpty()) {
                    usernameField.setText("Enter username");
                    usernameField.setForeground(Color.GRAY);
                }
            }
        });

        passwordField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                String pass = new String(passwordField.getPassword());
                if (pass.equals("Enter password")) {
                    passwordField.setText("");
                    passwordField.setEchoChar('*');
                    passwordField.setForeground(Color.BLACK);
                }
            }
            public void focusLost(FocusEvent e) {
                String pass = new String(passwordField.getPassword());
                if (pass.isEmpty()) {
                    passwordField.setText("Enter password");
                    passwordField.setEchoChar((char) 0);
                    passwordField.setForeground(Color.GRAY);
                }
            }
        });

        // Login Button
        loginButton = new JButton("Login");
        loginButton.setBounds(120, 220, 100, 35);
        loginButton.setBackground(new Color(51, 153, 255));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(loginButton);

        loginButton.addActionListener(e -> validateLogin());

        // ENTER key support
        passwordField.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    validateLogin();
                }
            }
        });

        // Message Label
        messageLabel = new JLabel("", SwingConstants.CENTER);
        messageLabel.setBounds(40, 260, 260, 25);
        messageLabel.setForeground(Color.RED);
        formPanel.add(messageLabel);

        backgroundPanel.add(formPanel, new GridBagConstraints());
        add(backgroundPanel);
        setVisible(true);
    }

    // Show / Hide Password
    private void togglePasswordVisibility() {
        String pass = new String(passwordField.getPassword());

        if (showHideBtn.getText().equals("Show")) {
            passwordField.setEchoChar((char) 0);
            showHideBtn.setText("Hide");
        } else {
            if (!pass.equals("Enter password")) {
                passwordField.setEchoChar('*');
            }
            showHideBtn.setText("Show");
        }
    }

    // Login Validation
    private void validateLogin() {
        String username = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword());

        if (username.equals("Enter username") || pass.equals("Enter password") ||
                username.isEmpty() || pass.isEmpty()) {
            messageLabel.setText("Please enter both fields");
            return;
        }

        if (username.equalsIgnoreCase(VALID_USERNAME) && pass.equals(VALID_PASSWORD)) {
            messageLabel.setForeground(new Color(0, 128, 0));
            messageLabel.setText("Login Successful!");
            new Dashboard();
            dispose();
        } else {
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("Invalid Username or Password");
        }
    }

    // Background panel
    class BackgroundPanel extends JPanel {
        private Image backgroundImage;

        public BackgroundPanel(Image image) {
            this.backgroundImage = image;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
