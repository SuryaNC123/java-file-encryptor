
import javax.swing.*;
import java.io.*;

public class encryptor {
    public static void main(String[] args) {
        JFrame frame = new JFrame("File Encryptor");
        frame.setSize(400, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton browseBtn = new JButton("Choose File");
        JButton encryptBtn = new JButton("Encrypt");
        JButton decryptBtn = new JButton("Decrypt");
        JTextField fileField = new JTextField(20);
        fileField.setEditable(false);

        JPanel panel = new JPanel();
        panel.add(fileField);
        panel.add(browseBtn);
        panel.add(encryptBtn);
        panel.add(decryptBtn);
        frame.add(panel);
        frame.setVisible(true);

        final File[] selectedFile = new File[1];

        browseBtn.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile[0] = fc.getSelectedFile();
                fileField.setText(selectedFile[0].getAbsolutePath());
            }
        });

        encryptBtn.addActionListener(e -> {
            if (selectedFile[0] == null)
                return;
            String pass = JOptionPane.showInputDialog("Enter password:");
            runOpenSSL(new String[] {
                    "openssl", "enc", "-aes-256-cbc", "-salt",
                    "-in", selectedFile[0].getAbsolutePath(),
                    "-out", selectedFile[0].getAbsolutePath() + ".enc",
                    "-pass", "pass:" + pass
            }, "Encrypted Successfully!");
        });

        decryptBtn.addActionListener(e -> {
            if (selectedFile[0] == null)
                return;
            String pass = JOptionPane.showInputDialog("Enter password:");
            runOpenSSL(new String[] {
                    "openssl", "enc", "-aes-256-cbc", "-d",
                    "-in", selectedFile[0].getAbsolutePath(),
                    "-out", selectedFile[0].getAbsolutePath() + ".dec",
                    "-pass", "pass:" + pass
            }, "Decrypted Successfully!");
        });
    }

    private static void runOpenSSL(String[] cmd, String successMsg) {
        try {
            Process p = new ProcessBuilder(cmd).start();
            if (p.waitFor() == 0)
                JOptionPane.showMessageDialog(null, successMsg);
            else
                JOptionPane.showMessageDialog(null, "Error: Check password or file.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }
}