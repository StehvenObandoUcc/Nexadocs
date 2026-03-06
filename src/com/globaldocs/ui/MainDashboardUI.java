package com.globaldocs.ui;

import com.globaldocs.models.*;
import com.globaldocs.services.BatchProcessor;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class MainDashboardUI extends JFrame {
    private JTextArea consoleArea;
    private JComboBox<Country> countryCombo;
    private JButton btnProcessSimulated;
    private JButton btnProcessReal;
    private BatchProcessor batchProcessor;

    public MainDashboardUI() {
        batchProcessor = new BatchProcessor();

        setTitle("Nexadocs - Processing System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10)); // Margin between panels
        getContentPane().setBackground(new Color(240, 244, 248)); // Soft background color

        // ================= TOP PANEL (Header) =================
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(41, 128, 185)); // Dark blue
        JLabel titleLabel = new JLabel("Multinational Document Processor");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);


        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new GridLayout(6, 1, 10, 10));
        controlPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        controlPanel.setOpaque(false);

        JLabel lblCountry = new JLabel("1. Select Country:");
        lblCountry.setFont(new Font("Arial", Font.BOLD, 14));
        controlPanel.add(lblCountry);

        countryCombo = new JComboBox<>(Country.values());
        countryCombo.setFont(new Font("Arial", Font.PLAIN, 14));
        controlPanel.add(countryCombo);

        controlPanel.add(new JLabel(" "));

        btnProcessSimulated = new JButton("Process Simulated Batch (50)");
        btnProcessSimulated.setBackground(new Color(39, 174, 96)); // Green
        btnProcessSimulated.setForeground(Color.WHITE);
        btnProcessSimulated.setFocusPainted(false);
        controlPanel.add(btnProcessSimulated);

        btnProcessReal = new JButton("Upload Real File (.doc/.pdf)");
        btnProcessReal.setBackground(new Color(230, 126, 34)); // Orange
        btnProcessReal.setForeground(Color.WHITE);
        btnProcessReal.setFocusPainted(false);
        controlPanel.add(btnProcessReal);

        add(controlPanel, BorderLayout.WEST);

        JPanel consolePanel = new JPanel(new BorderLayout());
        consolePanel.setBorder(new EmptyBorder(20, 0, 20, 20));
        consolePanel.setOpaque(false);

        JLabel lblConsole = new JLabel("Status Console:");
        lblConsole.setFont(new Font("Arial", Font.BOLD, 14));
        consolePanel.add(lblConsole, BorderLayout.NORTH);

        consoleArea = new JTextArea();
        consoleArea.setEditable(false);
        consoleArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        consoleArea.setBackground(new Color(43, 43, 43));
        consoleArea.setForeground(new Color(169, 183, 198));

        JScrollPane scrollPane = new JScrollPane(consoleArea);
        consolePanel.add(scrollPane, BorderLayout.CENTER);

        add(consolePanel, BorderLayout.CENTER);

        btnProcessSimulated.addActionListener(e -> startSimulatedProcessing());
        btnProcessReal.addActionListener(e -> startRealProcessing());
    }

    private void startSimulatedProcessing() {
        consoleArea.setText(">>> Starting simulated batch of 50 files...\n");
        Country selectedCountry = (Country) countryCombo.getSelectedItem();

        List<FileDocument> batch = new ArrayList<>();
        for (int i = 1; i <= 50; i++) {
            String name = (i == 15) ? "contract_error_" + i + ".docx" : "invoice_" + i + ".pdf";
            FileFormat format = (i == 15) ? FileFormat.DOCX : FileFormat.PDF;
            batch.add(new FileDocument(name, format, DocumentCategory.FACTURA_ELECTRONICA, selectedCountry));
        }

        executeBatchInThread(batch);
    }

    // Method 2: Allows uploading a local file
    private void startRealProcessing() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select a document (.doc, .docx, .pdf, etc.)");

        int userSelection = fileChooser.showOpenDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToProcess = fileChooser.getSelectedFile();
            Country selectedCountry = (Country) countryCombo.getSelectedItem();

            consoleArea.setText(">>> Processing local file: " + fileToProcess.getName() + "\n");

            FileFormat format = FileFormat.TXT;
            String fileName = fileToProcess.getName().toLowerCase();
            if(fileName.endsWith(".pdf")) format = FileFormat.PDF;
            else if(fileName.endsWith(".docx")) format = FileFormat.DOCX;
            else if(fileName.endsWith(".doc")) format = FileFormat.DOC;
            else if(fileName.endsWith(".csv")) format = FileFormat.CSV;
            else if(fileName.endsWith(".xlsx")) format = FileFormat.XLSX;

            List<FileDocument> batch = new ArrayList<>();

            batch.add(new FileDocument(fileToProcess.getName(), format, DocumentCategory.CONTRATO_LEGAL, selectedCountry));

            executeBatchInThread(batch);
        } else {
            consoleArea.append("Operation canceled by user.\n");
        }
    }

    private void executeBatchInThread(List<FileDocument> batch) {
        new Thread(() -> {
            batchProcessor.processBatch(batch, message -> {
                SwingUtilities.invokeLater(() -> {
                    consoleArea.append(message + "\n");
                    consoleArea.setCaretPosition(consoleArea.getDocument().getLength());
                });
            });
        }).start();
    }
}
