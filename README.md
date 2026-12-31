# Visual-Cryptography-Using-Threshold
In this Project using java programming language has Hiding the data from unauthorised or intruders.
It has like end-end encrypted using encryption and decryption using public key cryptography.
# Image Encryption & Decryption GUI Using XOR Bitwise Operations (Java)

A desktop application built in **Java Swing** that encrypts and decrypts image files using symmetric **XOR (`^`) bitwise byte manipulation** with a user-defined numeric key.

## How It Works
1. **GUI File Selection:** Uses `JFrame` and `JFileChooser` to accept an integer security key and select any target image file.
2. **Byte-Level XOR Encryption:** Reads the image into a raw `byte[]` buffer via `FileInputStream` and applies `data[i] = (byte)(b ^ key)` across all bytes, scrambling the image header and pixel data so it cannot be opened or viewed.
3. **Symmetric Decryption:** Running the application again on the encrypted file with the **exact same numeric key** reverses the XOR operation (`(A ^ K) ^ K = A`) and restores the original image.

## Technologies Used
* **Language:** Java (SE 8+)
* **GUI & I/O:** Java Swing (`JFrame`, `JFileChooser`), `FileInputStream`, `FileOutputStream`
