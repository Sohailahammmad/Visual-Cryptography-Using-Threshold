Visual Cryptography Using Image Thresholding (Java)

A desktop security application built in Java and Java Swing that protects sensitive image files from unauthorized access using symmetric XOR (^) bitwise byte manipulation and pixel thresholding techniques.

Overview

Unauthorized users often attempt to intercept or view confidential visual data. This application secures image files at the byte level using a user-defined numeric key, rendering the encrypted output completely unreadable until decrypted with the exact matching key.

Key Features

• Interactive Desktop GUI: Built with JFrame and JFileChooser for intuitive key entry and one-click image file selection.
• Symmetric Bitwise Encryption: Reads raw image bytes via FileInputStream and applies data[i] = (byte)(b ^ key) across the file buffer, scrambling both header metadata and pixel values.
• Lossless Image Restoration: Re-running the process on the encrypted file with the identical numeric key reverses the XOR operation ((A ^ K) ^ K = A) to restore the original image intact.

Technologies Used

• Programming Language: Java (SE 8+)
• GUI Framework: Java Swing (JFrame, JFileChooser, JButton, JTextField)
• File Handling & I/O: FileInputStream, FileOutputStream

How to Run Locally

1. Clone the repository:bash
git clone https://github.com
Use code with caution.
2. Navigate to the project folder and compile the Java files:bash
javac ImageEncryptionGUI.java
Use code with caution.
3. Run the application:bash
java ImageEncryptionGUI
Use code with caution.

Output Preview

<img width="1010" height="626" alt="image" src="https://github.com/user-attachments/assets/18622248-05ff-4cb9-926f-5c4d791d3865" />

