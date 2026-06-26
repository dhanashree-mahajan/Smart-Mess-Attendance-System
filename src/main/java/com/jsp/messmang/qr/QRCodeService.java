package com.jsp.messmang.qr;

import java.io.File;
import java.nio.file.Path;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.jsp.messmang.entity.MealEntity;
import com.jsp.messmang.repository.MealRepository;

@Service
public class QRCodeService {

	@Autowired
	private MealRepository mealRepository;

	public String generateQRCode(Long mealId) {

		try {

			// Fetch Meal Details
			MealEntity meal = mealRepository.findById(mealId).orElse(null);

			if (meal == null) {
				return "Meal Not Found";
			}

			// QR Data
			String qrData = meal.getId() + "|" + meal.getMealName() + "|" + meal.getMealDate();

			// Create QR Folder
			String folderPath = "qrcodes";

			File folder = new File(folderPath);

			if (!folder.exists()) {
				folder.mkdirs();
			}

			// QR Image Name
			String filePath = folderPath + "/meal_" + mealId + ".png";

			// Generate QR
			BitMatrix matrix = new MultiFormatWriter().encode(
					qrData,
					BarcodeFormat.QR_CODE,
					300,
					300);

			Path path = new File(filePath).toPath();

			MatrixToImageWriter.writeToPath(matrix, "PNG", path);

			return "QR Code Generated Successfully";

		} catch (Exception e) {

			e.printStackTrace();
			return "Failed to Generate QR Code";
		}

	}

}