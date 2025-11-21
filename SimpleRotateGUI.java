import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class SimpleRotateGUI extends JFrame implements ActionListener {

    JTextField inputField;
    JButton rotateBtn;
    JRadioButton cwBtn, ccwBtn;
    RotatePanel rotatePanel;
    java.util.List<Integer> arr = new ArrayList<>();

    public SimpleRotateGUI() {
        setTitle("Big Rotation Panel");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // -------- TOP CONTROL PANEL --------
        JPanel top = new JPanel();
        top.add(new JLabel("Enter array:"));
        inputField = new JTextField(22);
        top.add(inputField);

        cwBtn = new JRadioButton("Clockwise");
        ccwBtn = new JRadioButton("Anti-clockwise");
        ButtonGroup group = new ButtonGroup();
        group.add(cwBtn);
        group.add(ccwBtn);
        cwBtn.setSelected(true);

        top.add(cwBtn);
        top.add(ccwBtn);

        rotateBtn = new JButton("Rotate");
        rotateBtn.addActionListener(this);
        top.add(rotateBtn);

        add(top, BorderLayout.NORTH);

        // -------- BIG ROTATE PANEL --------
        rotatePanel = new RotatePanel();
        rotatePanel.setPreferredSize(new Dimension(700, 350));
        rotatePanel.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 4));
        add(rotatePanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // Handle button click
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            arr.clear();
            String[] parts = inputField.getText().trim().split("\\s+");
            for (String p : parts)
                arr.add(Integer.parseInt(p));

            rotateOnce();
            rotatePanel.repaint();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter valid integers!");
        }
    }

    // Rotate array once
    void rotateOnce() {
        if (cwBtn.isSelected()) {
            int last = arr.get(arr.size() - 1);
            arr.remove(arr.size() - 1);
            arr.add(0, last);
        } else {
            int first = arr.get(0);
            arr.remove(0);
            arr.add(first);
        }
    }

    // -------- CUSTOM BIG PANEL --------
    class RotatePanel extends JPanel {
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            setBackground(Color.WHITE);

            if (arr.isEmpty())
                return;

            int boxWidth = 80, boxHeight = 50;
            int gap = 20;

            int totalWidth = arr.size() * (boxWidth + gap);
            int startX = (getWidth() - totalWidth) / 2;
            int y = getHeight() / 2 - boxHeight / 2;

            Color[] colors = {
                    new Color(0xFFB6C1), new Color(0x98FB98),
                    new Color(0x87CEFA), new Color(0xFFD700),
                    new Color(0xFFA07A), new Color(0x90EE90),
                    new Color(0xFF69B4)
            };

            for (int i = 0; i < arr.size(); i++) {
                g.setColor(colors[i % colors.length]);
                g.fillRoundRect(startX, y, boxWidth, boxHeight, 20, 20);

                g.setColor(Color.BLACK);
                g.setFont(new Font("Arial", Font.BOLD, 22));
                g.drawString(arr.get(i) + "", startX + 30, y + 33);

                startX += boxWidth + gap;
            }
        }
    }

    public static void main(String[] args) {
        new SimpleRotateGUI();
    }
}
