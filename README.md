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
        compile after UI Encrypt with Key and then select an image after click ok it encrypt after encrypt image disappear after this again choose same file of image it will be apear.
        
<img width="1010" height="626" alt="image" src="https://github.com/user-attachments/assets/18622248-05ff-4cb9-926f-5c4d791d3865" />

        
        
<img width="821" height="448" alt="image" src="https://github.com/user-attachments/assets/80a5e5d9-1880-4908-be0b-5e0d2b12a720" />


<img width="836" height="497" alt="image" src="https://github.com/user-attachments/assets/97489c5d-83c5-4720-b850-3a89729b61fd" />


<img width="643" height="442" alt="image" src="https://github.com/user-attachments/assets/7efc1fa4-c1a8-49cc-adc9-57b9cf881842" />



<img width="681" height="344" alt="image" src="https://github.com/user-attachments/assets/daaf551c-942a-4bb3-92ec-b17c48c544d8" />




<img width="994" height="646" alt="image" src="https://github.com/user-attachments/assets/79f7eb35-9282-4c59-aad5-e63fa5433011" />






<img width="984" height="635" alt="image" src="https://github.com/user-attachments/assets/cf3f33c7-1d7d-4c0c-bbf3-44a9e966f539" />





<img width="929" height="530" alt="image" src="https://github.com/user-attachments/assets/70642411-b2de-4660-b44d-6aa3e3870c7d" />





<img width="938" height="591" alt="image" src="https://github.com/user-attachments/assets/e690b5e4-767a-4985-91d2-1760026c1b9c" />




<img width="961" height="584" alt="image" src="https://github.com/user-attachments/assets/80b7f693-02d2-403a-b6c5-5eae4cbf5efe" />






