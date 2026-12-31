import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ImageEncryptionGUI {

    public static void operate(int key) {
        JFileChooser fileChooser = new JFileChooser();
        int choice = fileChooser.showOpenDialog(null);
        if (choice != JFileChooser.APPROVE_OPTION) {
            return; // Exit safely if user cancels file selection
        }

        File file = fileChooser.getSelectedFile();
        try (FileInputStream fis = new FileInputStream(file)) {
            byte[] data = new byte[fis.available()];
            fis.read(data);

            for (int i = 0; i < data.length; i++) {
                data[i] = (byte) (data[i] ^ key); // Symmetric XOR bitwise operation
            }

            try (FileOutputStream fos = new FileOutputStream(file)) {
                fos.write(data);
            }
            JOptionPane.showMessageDialog(null, "Encryption / Decryption Done!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Image Encryption & Decryption");
        f.setSize(400, 200);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Font font = new Font("Roboto", Font.BOLD, 22);
        JButton button = new JButton("Encrypt / Decrypt");
        button.setFont(font);

        JTextField textField = new JTextField(10);
        textField.setFont(font);

        button.addActionListener(e -> {
            try {
                int key = Integer.parseInt(textField.getText().trim());
                operate(key);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(f, "Please enter a valid numeric key.");
            }
        });

        f.setLayout(new FlowLayout());
        f.add(textField);
        f.add(button);
        f.setVisible(true);
    }
}
