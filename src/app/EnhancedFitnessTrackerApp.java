package app;

import charts.SimpleLineChart;
import ml.CaloriePredictor;
import storage.FileStorage;

import javax.swing.*;
import java.awt.*;

public class EnhancedFitnessTrackerApp {

    private JFrame frame;
    private JPanel cardPanel;
    private CardLayout cardLayout;

    // Fitness data
    private int steps = 0;
    private double distance = 0.0;
    private double caloriesBurned = 0.0;
    private int dailyStepGoal = 10000;

    // UI components
    private JLabel lblSteps;
    private JLabel lblDistance;
    private JLabel lblCalories;
    private JLabel lblGoal;
    private JProgressBar stepBar;

    public EnhancedFitnessTrackerApp() {
        frame = new JFrame("Enhanced Fitness Tracker");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        cardPanel.add(homePage(), "HOME");
        cardPanel.add(trackerPage(), "TRACK");
        cardPanel.add(progressPage(), "PROGRESS");

        frame.add(cardPanel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // ---------------- HOME PAGE ----------------
    private JPanel homePage() {
        JPanel panel = new JPanel(new GridLayout(4, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel title = new JLabel("Fitness Tracker App", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 28));

        JButton trackBtn = createButton("Start Tracking", Color.GREEN);
        JButton progressBtn = createButton("View Progress", Color.CYAN);
        JButton exitBtn = createButton("Exit", Color.RED);

        trackBtn.addActionListener(e -> cardLayout.show(cardPanel, "TRACK"));
        progressBtn.addActionListener(e -> cardLayout.show(cardPanel, "PROGRESS"));
        exitBtn.addActionListener(e -> System.exit(0));

        panel.add(title);
        panel.add(trackBtn);
        panel.add(progressBtn);
        panel.add(exitBtn);

        return panel;
    }

    // ---------------- TRACKER PAGE ----------------
    private JPanel trackerPage() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Stats panel
        JPanel statsPanel = new JPanel(new GridLayout(5, 1, 10, 10));

        lblSteps = new JLabel("Steps: 0");
        lblDistance = new JLabel("Distance: 0.00 km");
        lblCalories = new JLabel("Calories: 0.00");
        lblGoal = new JLabel("Daily Goal: " + dailyStepGoal);

        stepBar = new JProgressBar(0, dailyStepGoal);
        stepBar.setStringPainted(true);

        statsPanel.add(lblSteps);
        statsPanel.add(lblDistance);
        statsPanel.add(lblCalories);
        statsPanel.add(lblGoal);
        statsPanel.add(stepBar);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 10, 10));

        JButton stepBtn = createButton("Add Step", Color.GREEN);
        JButton saveBtn = createButton("Save Day", Color.ORANGE);
        JButton progressBtn = createButton("Progress", Color.CYAN);
        JButton backBtn = createButton("Back", Color.RED);

        stepBtn.addActionListener(e -> addStep());
        saveBtn.addActionListener(e -> FileStorage.save(steps, distance, caloriesBurned));
        progressBtn.addActionListener(e -> cardLayout.show(cardPanel, "PROGRESS"));
        backBtn.addActionListener(e -> cardLayout.show(cardPanel, "HOME"));

        buttonPanel.add(stepBtn);
        buttonPanel.add(saveBtn);
        buttonPanel.add(progressBtn);
        buttonPanel.add(backBtn);

        panel.add(statsPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    // ---------------- PROGRESS PAGE ----------------
    private JPanel progressPage() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        int[] stepsData = FileStorage.loadSteps();
        panel.add(new SimpleLineChart(stepsData), BorderLayout.CENTER);

        JButton backBtn = createButton("Back to Home", Color.RED);
        backBtn.addActionListener(e -> cardLayout.show(cardPanel, "HOME"));

        panel.add(backBtn, BorderLayout.SOUTH);

        return panel;
    }

    // ---------------- LOGIC ----------------
    private void addStep() {
        steps++;
        distance += 0.0008;

        caloriesBurned = CaloriePredictor.predict(steps, distance);

        lblSteps.setText("Steps: " + steps);
        lblDistance.setText(String.format("Distance: %.2f km", distance));
        lblCalories.setText(String.format("Calories: %.2f", caloriesBurned));
        stepBar.setValue(steps);

        if (steps >= dailyStepGoal) {
            JOptionPane.showMessageDialog(frame, "🎉 Daily Step Goal Achieved!");
        }
    }

    // ---------------- UI HELPER ----------------
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setFocusPainted(false);
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(EnhancedFitnessTrackerApp::new);
    }
}
