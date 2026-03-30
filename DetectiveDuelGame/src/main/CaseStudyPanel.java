package main;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;

public class CaseStudyPanel extends JPanel {

    private final JLabel titleLabel = new JLabel("", SwingConstants.CENTER);
    private final JTextArea infoArea = new JTextArea();
    private final JLabel imageLabel = new JLabel("", SwingConstants.CENTER);
    private final JPanel statsPanel = new JPanel(new GridLayout(0, 2, 10, 10));

    public CaseStudyPanel() {
        setLayout(new BorderLayout(12, 12));
        setBorder(new EmptyBorder(16, 16, 16, 16));
        setBackground(new Color(0xBF, 0xD8, 0xA4));

        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 32));
        add(titleLabel, BorderLayout.NORTH);

        infoArea.setEditable(false);
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        infoArea.setFont(new Font("SansSerif", Font.PLAIN, 15));
        infoArea.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane infoScroll = new JScrollPane(infoArea);
        infoScroll.setPreferredSize(new Dimension(560, 0));

        JPanel right = new JPanel(new BorderLayout(10, 10));
        right.setBackground(Color.WHITE);

        imageLabel.setVerticalAlignment(SwingConstants.CENTER);
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        imageLabel.setPreferredSize(new Dimension(440, 280));

        JPanel statsWrap = new JPanel(new BorderLayout(8, 8));
        statsWrap.setBackground(Color.WHITE);

        JLabel statsTitle = new JLabel("Key stats");
        statsTitle.setFont(new Font("SansSerif", Font.BOLD, 16));

        statsPanel.setBackground(Color.WHITE);
        statsPanel.setBorder(new EmptyBorder(6, 6, 6, 6));

        statsWrap.add(statsTitle, BorderLayout.NORTH);
        statsWrap.add(statsPanel, BorderLayout.CENTER);

        right.add(imageLabel, BorderLayout.NORTH);
        right.add(statsWrap, BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, infoScroll, right);
        split.setResizeWeight(0.58);
        split.setBorder(null);
        split.setDividerSize(6);

        add(split, BorderLayout.CENTER);
    }

    public void loadCaseStudy(CaseStudyData data) {
        titleLabel.setText(data.getTitle());
        infoArea.setText(data.getInfoText());
        setStats(data.getStats());
        loadImage(data.getImageClasspath(), data.getImageFileFallback());

        revalidate();
        repaint();
    }

    private void setStats(Map<String, String> stats) {
        statsPanel.removeAll();
        if (stats == null) return;

        for (Map.Entry<String, String> e : stats.entrySet()) {
            JLabel k = new JLabel(e.getKey());
            k.setFont(new Font("SansSerif", Font.BOLD, 14));

            JLabel v = new JLabel(e.getValue());
            v.setFont(new Font("SansSerif", Font.PLAIN, 14));

            statsPanel.add(k);
            statsPanel.add(v);
        }
    }

    private void loadImage(String classpathResource, String fileFallback) {
        try {
            Image img = null;

            URL url = getClass().getResource(classpathResource);
            if (url != null) {
                img = new ImageIcon(url).getImage();
            } else {
                InputStream in = getClass().getResourceAsStream(classpathResource);
                if (in != null) img = ImageIO.read(in);
            }

            if (img == null && fileFallback != null) {
                File f = new File(fileFallback);
                if (f.exists()) img = ImageIO.read(f);
            }

            if (img == null) {
                imageLabel.setIcon(null);
                imageLabel.setText("Image not found");
                return;
            }

            Image scaled = img.getScaledInstance(440, 280, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaled));
            imageLabel.setText("");

        } catch (Exception e) {
            imageLabel.setIcon(null);
            imageLabel.setText("Image failed to load");
        }
    }

    public static Map<String, String> stats(Object... keyVals){
        Map<String, String> m = new LinkedHashMap<>();
        for (int i = 0; i < keyVals.length - 1; i += 2) {
            m.put(String.valueOf(keyVals[i]), String.valueOf(keyVals[i + 1]));
        }
        return m;
    }
}