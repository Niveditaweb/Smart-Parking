package com.example.smart_parking.util;

import java.io.FileOutputStream;
import com.google.zxing.*;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

public class QRCodeGenerator {

    public static void generateQR(String text, String path) {
        try {
            QRCodeWriter writer = new QRCodeWriter();
            BitMatrix matrix = writer.encode(text, BarcodeFormat.QR_CODE, 200, 200);

            try (FileOutputStream out = new FileOutputStream(path)) {
                for (int x = 0; x < 200; x++) {
                    for (int y = 0; y < 200; y++) {
                        out.write(matrix.get(x, y) ? 1 : 0);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}