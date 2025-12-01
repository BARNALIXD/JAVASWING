package Swing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ModernLoginForm2025 {

    private static boolean darkMode = true;
    private static Timer animationTimer;
    private static int particleX = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            createAndShowGUI();
        });
    }

    private static void createAndShowGUI() {
        // Create main frame with modern properties
        JFrame frame = new JFrame("NeuraSphere AI Portal 2025");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1100, 700);
        frame.setMinimumSize(new Dimension(900, 600));
        frame.setLocationRelativeTo(null);

        // Enable modern window decorations
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            // Fallback to system look and feel
        }

        // Create glass pane for effects
        JPanel glassPane = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (animationTimer != null && animationTimer.isRunning()) {
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f));

                    // Draw moving particles
                    for (int i = 0; i < 5; i++) {
                        int size = 2 + i;
                        g2d.setColor(new Color(100, 200, 255, 150 - i*20));
                        g2d.fillOval(particleX + i*30, 100 + i*20, size, size);
                    }
                }
            }
        };
        glassPane.setOpaque(false);
        frame.setGlassPane(glassPane);
        glassPane.setVisible(true);

        // Main panel with animated gradient
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

                Color[] colors;
                if (darkMode) {
                    // Cyberpunk gradient
                    colors = new Color[]{
                            new Color(10, 10, 20),     // Deep space
                            new Color(25, 20, 45),     // Purple cosmic
                            new Color(15, 30, 50),     // Blue nebula
                            new Color(5, 40, 60)       // Teal cosmic
                    };
                } else {
                    // Light futuristic gradient
                    colors = new Color[]{
                            new Color(240, 245, 255),  // Cosmic white
                            new Color(225, 235, 250),  // Light blue
                            new Color(210, 225, 245),  // Sky blue
                            new Color(195, 215, 240)   // Soft blue
                    };
                }

                // Create multi-point gradient
                float[] fractions = {0.0f, 0.3f, 0.7f, 1.0f};
                LinearGradientPaint gradient = new LinearGradientPaint(
                        0, 0, getWidth(), getHeight(),
                        fractions, colors
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());

                // Add subtle grid pattern
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.05f));
                g2d.setColor(Color.WHITE);
                for (int i = 0; i < getWidth(); i += 30) {
                    g2d.drawLine(i, 0, i, getHeight());
                }
                for (int i = 0; i < getHeight(); i += 30) {
                    g2d.drawLine(0, i, getWidth(), i);
                }
            }
        };
        mainPanel.setLayout(new BorderLayout());

        // Header with AI assistant
        JPanel headerPanel = createHeaderPanel(frame);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Content with split layout
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.insets = new Insets(20, 40, 20, 40);

        // Left panel - AI Assistant
        JPanel leftPanel = createAIPanel(frame);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        contentPanel.add(leftPanel, gbc);

        // Right panel - Enhanced Login Form
        JPanel rightPanel = createEnhancedLoginPanel(frame);
        gbc.gridx = 1;
        gbc.gridy = 0;
        contentPanel.add(rightPanel, gbc);

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // Smart Footer with system info
        JPanel footerPanel = createSmartFooterPanel();
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        frame.add(mainPanel);

        // Start animation
        startAnimation(glassPane);

        // Add system tray icon for modern apps
        if (SystemTray.isSupported()) {
            createSystemTrayIcon(frame);
        }

        frame.setVisible(true);
    }

    private static void startAnimation(JPanel glassPane) {
        animationTimer = new Timer(30, e -> {
            particleX = (particleX + 3) % glassPane.getWidth();
            glassPane.repaint();
        });
        animationTimer.start();
    }

    private static JPanel createHeaderPanel(JFrame frame) {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(20, 25, 40, 220));
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(0, 200, 255, 50)),
                BorderFactory.createEmptyBorder(12, 30, 12, 30)
        ));

        // Logo with glowing effect
        JLabel logoLabel = new JLabel("🚀 NeuraSphere AI 2025");
        logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        logoLabel.setForeground(new Color(0, 220, 255));

        // Add glow effect
        logoLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 200, 255, 100), 1, true),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));

        // Real-time clock and system status
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        statusPanel.setOpaque(false);

        // AI Status
        JLabel aiStatus = new JLabel("🤖 AI Assistant: Online");
        aiStatus.setForeground(new Color(0, 255, 150));
        aiStatus.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        // Real-time clock
        JLabel clockLabel = new JLabel();
        clockLabel.setForeground(Color.WHITE);
        clockLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        Timer clockTimer = new Timer(1000, e -> {
            String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            clockLabel.setText("🕒 " + time);
        });
        clockTimer.start();

        // Theme toggle
        JButton themeBtn = new JButton(darkMode ? "🌙" : "☀️");
        themeBtn.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        themeBtn.setBackground(new Color(40, 45, 60));
        themeBtn.setForeground(Color.WHITE);
        themeBtn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        themeBtn.setFocusPainted(false);
        themeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        themeBtn.addActionListener(e -> {
            darkMode = !darkMode;
            themeBtn.setText(darkMode ? "🌙" : "☀️");
            frame.repaint();
        });

        statusPanel.add(aiStatus);
        statusPanel.add(clockLabel);
        statusPanel.add(themeBtn);

        header.add(logoLabel, BorderLayout.WEST);
        header.add(statusPanel, BorderLayout.EAST);

        return header;
    }

    private static JPanel createAIPanel(JFrame frame) {
        JPanel aiPanel = new JPanel(new BorderLayout());
        aiPanel.setOpaque(false);
        aiPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 200, 255, 80), 2, true),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));

        // AI Avatar
        JLabel aiAvatar = new JLabel();
        aiAvatar.setHorizontalAlignment(SwingConstants.CENTER);
        aiAvatar.setIcon(new ImageIcon(createAIAvatar(250, 250)));

        // AI Chat Interface
        JPanel chatPanel = new JPanel(new BorderLayout());
        chatPanel.setOpaque(false);
        chatPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        JTextArea chatArea = new JTextArea(5, 20);
        chatArea.setEditable(false);
        chatArea.setBackground(new Color(30, 35, 50, 200));
        chatArea.setForeground(Color.WHITE);
        chatArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        chatArea.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        chatArea.setText("AI Assistant: Welcome to NeuraSphere 2025!\n\n"
                + "I can help you with:\n"
                + "• Secure biometric login\n"
                + "• Smart authentication\n"
                + "• System optimization\n\n"
                + "How may I assist you today?");

        JScrollPane chatScroll = new JScrollPane(chatArea);
        chatScroll.setOpaque(false);
        chatScroll.getViewport().setOpaque(false);
        chatScroll.setBorder(BorderFactory.createLineBorder(new Color(0, 200, 255, 50), 1));

        // AI Input
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.setOpaque(false);
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        JTextField aiInput = new JTextField();
        aiInput.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        aiInput.setBackground(new Color(40, 45, 60));
        aiInput.setForeground(Color.WHITE);
        aiInput.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 200, 255, 100), 1),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        aiInput.setText("Ask AI assistant...");

        JButton sendBtn = new JButton("Send");
        sendBtn.setBackground(new Color(0, 150, 255));
        sendBtn.setForeground(Color.WHITE);
        sendBtn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        sendBtn.addActionListener(e -> {
            String question = aiInput.getText();
            if (!question.isEmpty() && !question.equals("Ask AI assistant...")) {
                String response = generateAIResponse(question);
                chatArea.append("\n\nYou: " + question + "\nAI: " + response);
                aiInput.setText("");
            }
        });

        inputPanel.add(aiInput, BorderLayout.CENTER);
        inputPanel.add(sendBtn, BorderLayout.EAST);

        chatPanel.add(chatScroll, BorderLayout.CENTER);
        chatPanel.add(inputPanel, BorderLayout.SOUTH);

        aiPanel.add(aiAvatar, BorderLayout.NORTH);
        aiPanel.add(chatPanel, BorderLayout.CENTER);

        return aiPanel;
    }

    private static String generateAIResponse(String question) {
        question = question.toLowerCase();
        if (question.contains("login") || question.contains("password")) {
            return "For security, use biometric authentication when available. Your credentials are encrypted using quantum-resistant algorithms.";
        } else if (question.contains("feature") || question.contains("new")) {
            return "2025 features include quantum-safe encryption, neural biometrics, and decentralized identity verification.";
        } else if (question.contains("security")) {
            return "System employs zero-trust architecture with continuous threat monitoring and AI-powered anomaly detection.";
        } else {
            return "I'm your AI assistant for NeuraSphere 2025. I can help with login issues, security questions, or system features.";
        }
    }

    private static Image createAIAvatar(int width, int height) {
        java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(width, height,
                java.awt.image.BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = img.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Gradient background
        GradientPaint gradient = new GradientPaint(0, 0, new Color(0, 30, 60),
                width, height, new Color(0, 100, 150));
        g2d.setPaint(gradient);
        g2d.fillRoundRect(0, 0, width, height, 40, 40);

        // Draw AI neural network pattern
        g2d.setColor(new Color(0, 200, 255, 100));
        g2d.setStroke(new BasicStroke(2));

        int centerX = width / 2;
        int centerY = height / 2;
        int radius = 80;

        // Draw neural connections
        for (int i = 0; i < 8; i++) {
            double angle = Math.PI * 2 * i / 8;
            int x = (int) (centerX + radius * Math.cos(angle));
            int y = (int) (centerY + radius * Math.sin(angle));

            g2d.drawLine(centerX, centerY, x, y);
            g2d.setColor(new Color(0, 255, 200));
            g2d.fillOval(x - 10, y - 10, 20, 20);
            g2d.setColor(new Color(0, 200, 255, 100));
        }

        // AI core
        g2d.setColor(new Color(0, 255, 200));
        g2d.fillOval(centerX - 20, centerY - 20, 40, 40);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 24));
        g2d.drawString("AI", centerX - 12, centerY + 8);

        g2d.dispose();
        return img;
    }

    private static JPanel createEnhancedLoginPanel(JFrame frame) {
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 20, 15, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title with gradient
        JLabel title = new JLabel("<html><span style='color: #00D4FF;'>Quantum</span> <span style='color: #00FF96;'>Secure</span> Login</html>");
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 30, 0);
        formPanel.add(title, gbc);

        // Login Method Selection
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 20, 0);
        JPanel methodPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        methodPanel.setOpaque(false);

        String[] methods = {"🔐 Password", "👁 Biometric", "📱 2FA", "🧠 Neural"};
        for (String method : methods) {
            JButton methodBtn = new JButton(method);
            methodBtn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            methodBtn.setBackground(new Color(40, 45, 60, 200));
            methodBtn.setForeground(Color.WHITE);
            methodBtn.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(0, 200, 255, 50), 1),
                    BorderFactory.createEmptyBorder(10, 15, 10, 15)
            ));
            methodBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

            methodBtn.addActionListener(e -> {
                JOptionPane.showMessageDialog(frame,
                        method + " authentication selected\n(Simulation Mode)",
                        "2025 Auth System",
                        JOptionPane.INFORMATION_MESSAGE);
            });

            methodPanel.add(methodBtn);
        }
        formPanel.add(methodPanel, gbc);

        // Username with floating label
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(10, 0, 5, 10);

        JPanel userPanel = createFloatingLabelField("Username / Neural ID", true);
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        formPanel.add(userPanel, gbc);

        // Password with advanced features
        gbc.gridy = 3;
        JPanel passPanel = createAdvancedPasswordField();
        formPanel.add(passPanel, gbc);

        // Security Level Indicator
        gbc.gridy = 4;
        gbc.insets = new Insets(20, 0, 10, 0);
        JPanel securityPanel = createSecurityPanel();
        formPanel.add(securityPanel, gbc);

        // Login Button with animation
        gbc.gridy = 5;
        gbc.insets = new Insets(30, 0, 20, 0);
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;

        JButton loginButton = createQuantumLoginButton(frame);
        formPanel.add(loginButton, gbc);

        // Alternative Methods
        gbc.gridy = 6;
        gbc.insets = new Insets(20, 0, 10, 0);
        JLabel altLabel = new JLabel("───── or authenticate with ─────");
        altLabel.setForeground(Color.LIGHT_GRAY);
        altLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        formPanel.add(altLabel, gbc);

        // Advanced Auth Methods
        gbc.gridy = 7;
        JPanel authPanel = new JPanel(new GridLayout(1, 4, 10, 0));
        authPanel.setOpaque(false);

        String[] authMethods = {"🧬 BioScan", "🎙 VoiceID", "👁️ Iris", "💳 Wallet"};
        for (String auth : authMethods) {
            JButton authBtn = new JButton(auth);
            authBtn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            authBtn.setBackground(new Color(50, 55, 70));
            authBtn.setForeground(Color.WHITE);
            authBtn.setBorder(BorderFactory.createEmptyBorder(12, 5, 12, 5));
            authBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

            authBtn.addActionListener(e -> {
                simulateBiometricAuth(auth, frame);
            });

            authPanel.add(authBtn);
        }
        formPanel.add(authPanel, gbc);

        // Sign up for quantum identity
        gbc.gridy = 8;
        gbc.insets = new Insets(30, 0, 0, 0);
        JLabel signupLabel = new JLabel("<html>New to quantum security? <font color='#00D4FF'><u>Create Quantum Identity</u></font></html>");
        signupLabel.setForeground(Color.WHITE);
        signupLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        signupLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        signupLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                openQuantumRegistration(frame);
            }
        });

        formPanel.add(signupLabel, gbc);

        return formPanel;
    }

    private static JPanel createFloatingLabelField(String labelText, boolean isUser) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBackground(new Color(40, 45, 60));
        field.setForeground(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 200, 255, 100), 2),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        if (isUser) {
            field.setText("Enter quantum ID or email");
        }

        JLabel floatingLabel = new JLabel(labelText);
        floatingLabel.setForeground(new Color(0, 200, 255));
        floatingLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        floatingLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 0));

        panel.add(floatingLabel, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);

        return panel;
    }

    private static JPanel createAdvancedPasswordField() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        JPasswordField field = new JPasswordField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBackground(new Color(40, 45, 60));
        field.setForeground(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 200, 255, 100), 2),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        rightPanel.setOpaque(false);

        // Show/Hide toggle
        JButton toggleBtn = new JButton("👁");
        toggleBtn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        toggleBtn.setBackground(new Color(0, 0, 0, 0));
        toggleBtn.setOpaque(false);
        toggleBtn.setForeground(Color.WHITE);
        toggleBtn.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        toggleBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Generate strong password
        JButton generateBtn = new JButton("🎲");
        generateBtn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        generateBtn.setBackground(new Color(0, 0, 0, 0));
        generateBtn.setOpaque(false);
        generateBtn.setForeground(Color.WHITE);
        generateBtn.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        generateBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        generateBtn.addActionListener(e -> {
            String generatedPass = generateStrongPassword();
            field.setText(generatedPass);
            JOptionPane.showMessageDialog(null,
                    "Generated Quantum Password:\n" + generatedPass +
                            "\n\nStrength: Quantum-Resistant\nLength: 16 characters",
                    "2025 Password Generator",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        toggleBtn.addActionListener(e -> {
            if (field.getEchoChar() == '•') {
                field.setEchoChar((char) 0);
                toggleBtn.setText("👁");
            } else {
                field.setEchoChar('•');
                toggleBtn.setText("👁");
            }
        });

        rightPanel.add(generateBtn);
        rightPanel.add(toggleBtn);

        JLabel passLabel = new JLabel("Quantum Password");
        passLabel.setForeground(new Color(0, 200, 255));
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        panel.add(passLabel, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        panel.add(rightPanel, BorderLayout.EAST);

        return panel;
    }

    private static String generateStrongPassword() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()_+-=[]{}|;:,.<>?";
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < 16; i++) {
            password.append(chars.charAt((int) (Math.random() * chars.length())));
        }
        return password.toString();
    }

    private static JPanel createSecurityPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        JLabel securityLabel = new JLabel("Security Level: ");
        securityLabel.setForeground(Color.LIGHT_GRAY);
        securityLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        JProgressBar securityBar = new JProgressBar(0, 100);
        securityBar.setValue(85);
        securityBar.setStringPainted(true);
        securityBar.setString("Quantum Secure (85%)");
        securityBar.setForeground(new Color(0, 255, 150));
        securityBar.setBackground(new Color(40, 45, 60));
        securityBar.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));

        panel.add(securityLabel, BorderLayout.WEST);
        panel.add(securityBar, BorderLayout.CENTER);

        return panel;
    }

    private static JButton createQuantumLoginButton(JFrame frame) {
        JButton button = new JButton("<html><b>⚡ Quantum Login</b></html>");
        button.setFont(new Font("Segoe UI", Font.BOLD, 18));
        button.setBackground(new Color(0, 150, 255));
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Glow effect
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 200, 255, 200), 2),
                BorderFactory.createEmptyBorder(18, 58, 18, 58)
        ));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(0, 180, 255));
                button.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(0, 255, 255, 255), 3),
                        BorderFactory.createEmptyBorder(17, 57, 17, 57)
                ));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(0, 150, 255));
                button.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(0, 200, 255, 200), 2),
                        BorderFactory.createEmptyBorder(18, 58, 18, 58)
                ));
            }
        });

        button.addActionListener(e -> {
            simulateQuantumLogin(frame);
        });

        return button;
    }

    private static void simulateQuantumLogin(JFrame frame) {
        // Simulate quantum authentication process
        JDialog progressDialog = new JDialog(frame, "Quantum Authentication", true);
        progressDialog.setSize(400, 200);
        progressDialog.setLocationRelativeTo(frame);
        progressDialog.setLayout(new BorderLayout());

        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(new Color(20, 25, 40));
        content.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel label = new JLabel("<html><center>🔬 Initiating Quantum Authentication...</center></html>");
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        label.setHorizontalAlignment(SwingConstants.CENTER);

        JProgressBar progress = new JProgressBar();
        progress.setIndeterminate(true);
        progress.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        content.add(label, BorderLayout.CENTER);
        content.add(progress, BorderLayout.SOUTH);
        progressDialog.add(content);

        Timer timer = new Timer(2000, ev -> {
            progressDialog.dispose();
            openQuantumDashboard(frame);
        });
        timer.setRepeats(false);

        progressDialog.setVisible(true);
        timer.start();
    }

    private static void simulateBiometricAuth(String method, JFrame frame) {
        String[] steps = {
                "Scanning biometric signature...",
                "Validating neural patterns...",
                "Verifying quantum identity...",
                "Authentication complete!"
        };

        JDialog bioDialog = new JDialog(frame, method + " Authentication", true);
        bioDialog.setSize(500, 300);
        bioDialog.setLocationRelativeTo(frame);
        bioDialog.setLayout(new BorderLayout());

        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(new Color(20, 25, 40));
        content.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel icon = new JLabel(method, SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI", Font.PLAIN, 40));
        icon.setForeground(new Color(0, 255, 200));

        JTextArea status = new JTextArea();
        status.setEditable(false);
        status.setBackground(new Color(30, 35, 50));
        status.setForeground(Color.WHITE);
        status.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        status.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        content.add(icon, BorderLayout.NORTH);
        content.add(new JScrollPane(status), BorderLayout.CENTER);
        bioDialog.add(content);

        Timer timer = new Timer(1000, null);
        final int[] step = {0};

        timer.addActionListener(e -> {
            if (step[0] < steps.length) {
                status.append(steps[step[0]] + "\n");
                step[0]++;
            } else {
                timer.stop();
                bioDialog.dispose();
                openQuantumDashboard(frame);
            }
        });

        bioDialog.setVisible(true);
        timer.start();
    }

    private static void openQuantumDashboard(JFrame parentFrame) {
        JFrame dashboard = new JFrame("NeuraSphere Quantum Dashboard 2025");
        dashboard.setSize(900, 600);
        dashboard.setLocationRelativeTo(parentFrame);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(15, 20, 35));

        // Dashboard header
        JPanel dashHeader = new JPanel(new BorderLayout());
        dashHeader.setBackground(new Color(25, 30, 45));
        dashHeader.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));

        JLabel dashTitle = new JLabel("🧠 Quantum Neural Dashboard");
        dashTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        dashTitle.setForeground(new Color(0, 220, 255));

        dashHeader.add(dashTitle, BorderLayout.WEST);

        // Dashboard content
        JPanel gridPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        gridPanel.setBackground(new Color(15, 20, 35));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        String[] cards = {
                "🚀 System Performance",
                "🔒 Security Monitor",
                "🤖 AI Assistant Logs",
                "📊 Quantum Analytics"
        };

        for (String card : cards) {
            JPanel cardPanel = new JPanel(new BorderLayout());
            cardPanel.setBackground(new Color(30, 35, 50));
            cardPanel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(0, 200, 255, 50), 1),
                    BorderFactory.createEmptyBorder(20, 20, 20, 20)
            ));

            JLabel cardLabel = new JLabel(card);
            cardLabel.setForeground(Color.WHITE);
            cardLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

            JTextArea cardContent = new JTextArea();
            cardContent.setEditable(false);
            cardContent.setBackground(new Color(40, 45, 60));
            cardContent.setForeground(Color.LIGHT_GRAY);
            cardContent.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            cardContent.setText("Real-time monitoring active\n"
                    + "Quantum encryption: Enabled\n"
                    + "Neural networks: Online\n"
                    + "Last updated: Just now");
            cardContent.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

            cardPanel.add(cardLabel, BorderLayout.NORTH);
            cardPanel.add(cardContent, BorderLayout.CENTER);

            gridPanel.add(cardPanel);
        }

        mainPanel.add(dashHeader, BorderLayout.NORTH);
        mainPanel.add(gridPanel, BorderLayout.CENTER);

        dashboard.add(mainPanel);
        dashboard.setVisible(true);
    }

    private static void openQuantumRegistration(JFrame parentFrame) {
        JDialog regDialog = new JDialog(parentFrame, "Quantum Identity Registration", true);
        regDialog.setSize(500, 400);
        regDialog.setLocationRelativeTo(parentFrame);

        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(new Color(20, 25, 40));
        content.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("<html><center><h2>Create Quantum Identity</h2>"
                + "<p>Join the future of secure authentication</p></center></html>");
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JTextArea info = new JTextArea();
        info.setEditable(false);
        info.setBackground(new Color(30, 35, 50));
        info.setForeground(Color.WHITE);
        info.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        info.setText("\n🔐 Post-Quantum Cryptography\n"
                + "🧬 Biometric Neural Mapping\n"
                + "🌐 Decentralized Identity\n"
                + "🤖 AI-Powered Security\n"
                + "⚡ Quantum-Resistant Keys\n\n"
                + "Coming Q2 2025");
        info.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton notifyBtn = new JButton("Notify Me at Launch");
        notifyBtn.setBackground(new Color(0, 150, 255));
        notifyBtn.setForeground(Color.WHITE);
        notifyBtn.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));

        notifyBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(regDialog,
                    "You'll be notified when Quantum Identity launches!",
                    "2025 Quantum Security",
                    JOptionPane.INFORMATION_MESSAGE);
            regDialog.dispose();
        });

        content.add(title, BorderLayout.NORTH);
        content.add(new JScrollPane(info), BorderLayout.CENTER);
        content.add(notifyBtn, BorderLayout.SOUTH);

        regDialog.add(content);
        regDialog.setVisible(true);
    }

    private static JPanel createSmartFooterPanel() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(new Color(20, 25, 40, 200));
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(0, 200, 255, 30)),
                BorderFactory.createEmptyBorder(10, 30, 10, 30)
        ));

        // System info
        JLabel sysInfo = new JLabel("🖥️ System: Quantum-Ready | 🔐 Encryption: AES-512 | 🚀 Status: Optimal");
        sysInfo.setForeground(Color.LIGHT_GRAY);
        sysInfo.setFont(new Font("Segoe UI", Font.PLAIN, 11));

        // Connection status
        JLabel connection = new JLabel("🌐 Connected to Quantum Network");
        connection.setForeground(new Color(0, 255, 150));
        connection.setFont(new Font("Segoe UI", Font.PLAIN, 11));

        footer.add(sysInfo, BorderLayout.WEST);
        footer.add(connection, BorderLayout.EAST);

        return footer;
    }

    private static void createSystemTrayIcon(JFrame frame) {
        try {
            SystemTray tray = SystemTray.getSystemTray();

            // Create tray icon
            Image image = createTrayImage();
            TrayIcon trayIcon = new TrayIcon(image, "NeuraSphere AI 2025");
            trayIcon.setImageAutoSize(true);

            // Create popup menu
            PopupMenu popup = new PopupMenu();

            MenuItem openItem = new MenuItem("Open Portal");
            openItem.addActionListener(e -> {
                frame.setVisible(true);
                frame.toFront();
            });

            MenuItem authItem = new MenuItem("Quick Auth");
            authItem.addActionListener(e -> {
                simulateBiometricAuth("Quick Auth", frame);
            });

            MenuItem exitItem = new MenuItem("Exit");
            exitItem.addActionListener(e -> {
                System.exit(0);
            });

            popup.add(openItem);
            popup.addSeparator();
            popup.add(authItem);
            popup.addSeparator();
            popup.add(exitItem);

            trayIcon.setPopupMenu(popup);
            tray.add(trayIcon);

        } catch (Exception e) {
            System.out.println("System tray not supported");
        }
    }

    private static Image createTrayImage() {
        java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(32, 32,
                java.awt.image.BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = img.createGraphics();

        g2d.setColor(new Color(0, 150, 255));
        g2d.fillOval(0, 0, 32, 32);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 18));
        g2d.drawString("N", 9, 23);

        g2d.dispose();
        return img;
    }
}