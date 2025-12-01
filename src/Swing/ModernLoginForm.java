package Swing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

public class ModernLoginForm {

    public static void main(String[] args) {
        // Run on Event Dispatch Thread
        SwingUtilities.invokeLater(ModernLoginForm::createAndShowGUI);
    }

    private static void createAndShowGUI() {
        // Create main frame
        JFrame frame = new JFrame("Secure Login Portal");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 600);
        frame.setMinimumSize(new Dimension(700, 500));
        frame.setLocationRelativeTo(null); // Center on screen

        // Create gradient background panel
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

                // Gradient from dark blue to purple
                Color color1 = new Color(15, 32, 39);    // Dark blue
                Color color2 = new Color(32, 58, 67);    // Medium blue
                Color color3 = new Color(44, 83, 100);   // Light blue

                GradientPaint gradient = new GradientPaint(0, 0, color1, getWidth(), getHeight(), color3);
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BorderLayout());

        // Header panel with logo and title
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Content panel (left: image, right: form)
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.insets = new Insets(20, 40, 20, 40);

        // Left panel - Image/Illustration
        JPanel leftPanel = createImagePanel();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        contentPanel.add(leftPanel, gbc);

        // Right panel - Login Form
        JPanel rightPanel = createLoginFormPanel(frame);
        gbc.gridx = 1;
        gbc.gridy = 0;
        contentPanel.add(rightPanel, gbc);

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // Footer panel
        JPanel footerPanel = createFooterPanel();
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private static JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(15, 32, 39, 200));
        header.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));

        // Logo and title
        JLabel logoLabel = new JLabel("🔐 SecureAccess");
        logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        logoLabel.setForeground(Color.WHITE);

        // Navigation menu
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        navPanel.setOpaque(false);

        String[] menuItems = {"Home", "Features", "About", "Contact"};
        for (String item : menuItems) {
            JButton navBtn = new JButton(item);
            navBtn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            navBtn.setForeground(Color.WHITE);
            navBtn.setBackground(new Color(44, 83, 100));
            navBtn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
            navBtn.setFocusPainted(false);
            navBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

            // Hover effect
            navBtn.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    navBtn.setBackground(new Color(60, 100, 120));
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    navBtn.setBackground(new Color(44, 83, 100));
                }
            });

            navPanel.add(navBtn);
        }

        header.add(logoLabel, BorderLayout.WEST);
        header.add(navPanel, BorderLayout.EAST);

        return header;
    }

    private static JPanel createImagePanel() {
        JPanel imagePanel = new JPanel(new BorderLayout());
        imagePanel.setOpaque(false);

        // Mock illustration/icon
        JLabel illustration = new JLabel();
        illustration.setHorizontalAlignment(SwingConstants.CENTER);
        illustration.setIcon(new ImageIcon(createPlaceholderImage(350, 400)));

        // Description
        JLabel description = new JLabel("<html><div style='text-align: center; color: white; font-size: 16px;'>"
                + "<h2>Welcome Back!</h2>"
                + "<p>Secure access to your dashboard.<br>"
                + "Enter your credentials to continue.</p></div></html>");
        description.setHorizontalAlignment(SwingConstants.CENTER);
        description.setForeground(Color.WHITE);
        description.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        imagePanel.add(illustration, BorderLayout.CENTER);
        imagePanel.add(description, BorderLayout.SOUTH);

        return imagePanel;
    }

    private static Image createPlaceholderImage(int width, int height) {
        // Create a custom gradient image
        java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(width, height,
                java.awt.image.BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = img.createGraphics();

        // Draw a gradient background
        GradientPaint gradient = new GradientPaint(0, 0, new Color(44, 83, 100),
                width, height, new Color(60, 100, 120));
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, width, height);

        // Draw a lock icon
        g2d.setColor(Color.WHITE);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawRoundRect(width/2 - 60, height/2 - 80, 120, 120, 20, 20);
        g2d.fillRoundRect(width/2 - 40, height/2 - 60, 80, 50, 10, 10);
        g2d.drawArc(width/2 - 20, height/2 - 90, 40, 40, 0, 180);

        g2d.dispose();
        return img;
    }

    private static JPanel createLoginFormPanel(JFrame frame) {
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 20, 15, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel title = new JLabel("Sign In to Your Account");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 0, 30, 0);
        formPanel.add(title, gbc);

        // Username field
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(10, 0, 5, 10);
        JLabel userLabel = new JLabel("Username / Email");
        userLabel.setForeground(Color.WHITE);
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(userLabel, gbc);

        gbc.gridx = 1;
        JTextField usernameField = createStyledTextField();
        formPanel.add(usernameField, gbc);

        // Password field
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel passLabel = new JLabel("Password");
        passLabel.setForeground(Color.WHITE);
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(passLabel, gbc);

        gbc.gridx = 1;
        JPasswordField passwordField = createStyledPasswordField();
        formPanel.add(passwordField, gbc);

        // Forgot password link
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.LINE_END;
        JLabel forgotLink = new JLabel("<html><u>Forgot Password?</u></html>");
        forgotLink.setForeground(new Color(100, 200, 255));
        forgotLink.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        forgotLink.setCursor(new Cursor(Cursor.HAND_CURSOR));
        forgotLink.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(frame,
                        "Password reset link sent to your email!",
                        "Password Recovery",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });
        formPanel.add(forgotLink, gbc);

        // Remember me checkbox
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.LINE_START;
        JCheckBox rememberCheck = new JCheckBox("Remember me on this device");
        rememberCheck.setOpaque(false);
        rememberCheck.setForeground(Color.WHITE);
        rememberCheck.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        formPanel.add(rememberCheck, gbc);

        // Login button
        gbc.gridy = 5;
        gbc.insets = new Insets(30, 0, 20, 0);
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton loginButton = new JButton("Sign In →");
        styleLoginButton(loginButton, usernameField, passwordField, frame);
        formPanel.add(loginButton, gbc);

        // Or divider
        gbc.gridy = 6;
        gbc.insets = new Insets(20, 0, 20, 0);
        JLabel orLabel = new JLabel("─────── or continue with ───────");
        orLabel.setForeground(Color.LIGHT_GRAY);
        orLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        formPanel.add(orLabel, gbc);

        // Social login buttons
        gbc.gridy = 7;
        JPanel socialPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        socialPanel.setOpaque(false);

        String[] socialIcons = {"Google", "GitHub", "Twitter"};
        for (String social : socialIcons) {
            JButton socialBtn = createSocialButton(social, frame);
            socialPanel.add(socialBtn);
        }
        formPanel.add(socialPanel, gbc);

        // Sign up link
        gbc.gridy = 8;
        gbc.insets = new Insets(30, 0, 20, 0);
        JLabel signupLabel = new JLabel("<html>Don't have an account? <font color='#64C8FF'><u>Sign up here</u></font></html>");
        signupLabel.setForeground(Color.WHITE);
        signupLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        signupLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        signupLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(frame,
                        "Registration feature coming soon!",
                        "Sign Up",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });
        formPanel.add(signupLabel, gbc);

        return formPanel;
    }

    private static JTextField createStyledTextField() {
        JTextField field = new JTextField(20);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(100, 100, 100), 1),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        field.setBackground(new Color(255, 255, 255, 230));
        field.setForeground(Color.BLACK);

        // Add placeholder effect
        field.setText("Enter username or email");
        field.setForeground(Color.GRAY);

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals("Enter username or email")) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText("Enter username or email");
                    field.setForeground(Color.GRAY);
                }
            }
        });

        return field;
    }

    private static JPasswordField createStyledPasswordField() {
        JPasswordField field = new JPasswordField(20);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(100, 100, 100), 1),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        field.setBackground(new Color(255, 255, 255, 230));
        field.setForeground(Color.BLACK);

        // Show/hide password toggle
        JPanel passwordPanel = new JPanel(new BorderLayout());
        passwordPanel.setBackground(Color.WHITE);
        passwordPanel.add(field, BorderLayout.CENTER);

        JButton toggleButton = new JButton("👁");
        toggleButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        toggleButton.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        toggleButton.setBackground(Color.WHITE);
        toggleButton.setFocusPainted(false);
        toggleButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        toggleButton.addActionListener(e -> {
            if (field.getEchoChar() == '•') {
                field.setEchoChar((char) 0);
                toggleButton.setText("👁");
            } else {
                field.setEchoChar('•');
                toggleButton.setText("👁");
            }
        });

        passwordPanel.add(toggleButton, BorderLayout.EAST);

        return field;
    }

    private static void styleLoginButton(JButton button, JTextField userField,
                                         JPasswordField passField, JFrame frame) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(new Color(66, 133, 244)); // Google blue
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(15, 50, 15, 50));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(81, 148, 255));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(66, 133, 244));
            }
        });

        // Login action
        button.addActionListener(e -> {
            String username = userField.getText();
            char[] password = passField.getPassword();

            // Simple validation
            if (username.isEmpty() || username.equals("Enter username or email") || password.length == 0) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter both username and password!",
                        "Login Failed",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                // Mock authentication
                String userStr = new String(password);
                if (username.equals("admin") && userStr.equals("admin123")) {
                    JOptionPane.showMessageDialog(frame,
                            "Login successful! Welcome, " + username + "!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);

                    // Open dashboard (mock)
                    openDashboard(frame);
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Invalid credentials! Try admin/admin123",
                            "Login Failed",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private static JButton createSocialButton(String platform, JFrame frame) {
        JButton button = new JButton(platform);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        button.setBackground(new Color(255, 255, 255, 230));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame,
                    "Connecting with " + platform + "...",
                    "Social Login",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        return button;
    }

    private static JPanel createFooterPanel() {
        JPanel footer = new JPanel();
        footer.setBackground(new Color(15, 32, 39, 150));
        footer.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));

        JLabel copyright = new JLabel("© 2024 SecureAccess. All rights reserved. | Privacy Policy | Terms of Service");
        copyright.setForeground(Color.LIGHT_GRAY);
        copyright.setFont(new Font("Segoe UI", Font.PLAIN, 11));

        footer.add(copyright);
        return footer;
    }

    private static void openDashboard(JFrame parentFrame) {
        JFrame dashboard = new JFrame("Dashboard");
        dashboard.setSize(600, 400);
        dashboard.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 240, 245));

        JLabel welcome = new JLabel("<html><center><h1>Welcome to Your Dashboard!</h1>"
                + "<p>Login successful. This is where your main application content would appear.</p></center></html>");
        welcome.setHorizontalAlignment(SwingConstants.CENTER);
        welcome.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        panel.add(welcome, BorderLayout.CENTER);
        dashboard.add(panel);
        dashboard.setVisible(true);
    }
}