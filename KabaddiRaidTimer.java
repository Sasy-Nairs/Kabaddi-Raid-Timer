import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class KabaddiRaidTimer extends JFrame {

    private int timeLeft = 30;
    private int raiderScore = 0;
    private int defenderScore = 0;
    private boolean running = false;

    private final JLabel timerLabel = new JLabel("30", SwingConstants.CENTER);
    private final JLabel statusLabel = new JLabel("Ready to Raid!", SwingConstants.CENTER);
    private final JLabel raiderLabel = new JLabel("Raider: 0", SwingConstants.CENTER);
    private final JLabel defenderLabel = new JLabel("Defender: 0", SwingConstants.CENTER);

    private final JButton startBtn = new JButton("▶ Start Raid");
    private final JButton resetBtn = new JButton("■ Stop / Reset");
    private final JButton raiderBtn = new JButton("+1 Raider");
    private final JButton defenderBtn = new JButton("+1 Defender");

    private final javax.swing.Timer countdown = new javax.swing.Timer(1000, e -> tick());

    public KabaddiRaidTimer() {
        setTitle("Kabaddi Raid Timer");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(380, 360);
        setLocationRelativeTo(null);
        setResizable(false);

        // ── Timer Panel ──────────────────────────────────────────────
        timerLabel.setFont(new Font("Arial", Font.BOLD, 80));
        timerLabel.setForeground(new Color(0xD32F2F));

        statusLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        statusLabel.setForeground(new Color(0x555555));

        JPanel timerPanel = new JPanel(new BorderLayout(4, 4));
        timerPanel.setBackground(new Color(0xFFF8E1));
        timerPanel.setBorder(BorderFactory.createEmptyBorder(14, 14, 8, 14));
        timerPanel.add(timerLabel, BorderLayout.CENTER);
        timerPanel.add(statusLabel, BorderLayout.SOUTH);

        // ── Control Buttons ──────────────────────────────────────────
        startBtn.setBackground(new Color(0x388E3C));
        startBtn.setForeground(Color.WHITE);
        startBtn.setFont(new Font("Arial", Font.BOLD, 14));
        startBtn.setFocusPainted(false);

        resetBtn.setBackground(new Color(0xB71C1C));
        resetBtn.setForeground(Color.WHITE);
        resetBtn.setFont(new Font("Arial", Font.BOLD, 14));
        resetBtn.setFocusPainted(false);

        JPanel controlPanel = new JPanel(new GridLayout(1, 2, 8, 0));
        controlPanel.setBackground(new Color(0xFFF8E1));
        controlPanel.setBorder(BorderFactory.createEmptyBorder(0, 14, 10, 14));
        controlPanel.add(startBtn);
        controlPanel.add(resetBtn);

        // ── Score Panel ───────────────────────────────────────────────
        raiderLabel.setFont(new Font("Arial", Font.BOLD, 18));
        raiderLabel.setForeground(new Color(0x1565C0));

        defenderLabel.setFont(new Font("Arial", Font.BOLD, 18));
        defenderLabel.setForeground(new Color(0x6A1B9A));

        raiderBtn.setBackground(new Color(0x1976D2));
        raiderBtn.setForeground(Color.WHITE);
        raiderBtn.setFont(new Font("Arial", Font.BOLD, 13));
        raiderBtn.setFocusPainted(false);

        defenderBtn.setBackground(new Color(0x7B1FA2));
        defenderBtn.setForeground(Color.WHITE);
        defenderBtn.setFont(new Font("Arial", Font.BOLD, 13));
        defenderBtn.setFocusPainted(false);

        JPanel scorePanel = new JPanel(new GridLayout(2, 2, 8, 6));
        scorePanel.setBackground(new Color(0xEDE7F6));
        scorePanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(0xCCCCCC)), " Scoreboard "));
        scorePanel.add(raiderLabel);
        scorePanel.add(defenderLabel);
        scorePanel.add(raiderBtn);
        scorePanel.add(defenderBtn);

        JPanel scoreWrapper = new JPanel(new BorderLayout());
        scoreWrapper.setBorder(BorderFactory.createEmptyBorder(0, 14, 14, 14));
        scoreWrapper.setBackground(new Color(0xEDE7F6));
        scoreWrapper.add(scorePanel);

        // ── Layout ────────────────────────────────────────────────────
        setLayout(new BorderLayout(0, 0));
        add(timerPanel, BorderLayout.NORTH);
        add(controlPanel, BorderLayout.CENTER);
        add(scoreWrapper, BorderLayout.SOUTH);

        // ── Actions ───────────────────────────────────────────────────
        startBtn.addActionListener(e -> startRaid());
        resetBtn.addActionListener(e -> resetRaid());
        raiderBtn.addActionListener(e -> { raiderScore++; raiderLabel.setText("Raider: " + raiderScore); });
        defenderBtn.addActionListener(e -> { defenderScore++; defenderLabel.setText("Defender: " + defenderScore); });
    }

    private void tick() {
        timeLeft--;
        timerLabel.setText(String.valueOf(timeLeft));
        if (timeLeft <= 5) timerLabel.setForeground(new Color(0xFF6F00));
        if (timeLeft <= 0) {
            countdown.stop();
            running = false;
            timerLabel.setText("0");
            timerLabel.setForeground(new Color(0xB71C1C));
            statusLabel.setText("Raid Over!");
            startBtn.setEnabled(true);
        }
    }

    private void startRaid() {
        if (running) return;
        running = true;
        timeLeft = 30;
        timerLabel.setText("30");
        timerLabel.setForeground(new Color(0xD32F2F));
        statusLabel.setText("Raid in Progress...");
        startBtn.setEnabled(false);
        countdown.start();
    }

    private void resetRaid() {
        countdown.stop();
        running = false;
        timeLeft = 30;
        timerLabel.setText("30");
        timerLabel.setForeground(new Color(0xD32F2F));
        statusLabel.setText("Ready to Raid!");
        startBtn.setEnabled(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KabaddiRaidTimer().setVisible(true));
    }
}
