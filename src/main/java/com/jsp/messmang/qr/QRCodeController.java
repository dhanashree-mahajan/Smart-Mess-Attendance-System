package com.jsp.messmang.qr;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/qr")
public class QRCodeController {

	@Autowired
	private QRCodeService qrCodeService;

	@GetMapping("/generate/{mealId}")
	public ResponseEntity<byte[]> generateQRCode(@PathVariable Long mealId) {

		try {
			byte[] imageBytes = qrCodeService.generateQRCode(mealId);

			return ResponseEntity.ok()
					.contentType(MediaType.IMAGE_PNG)
					.body(imageBytes);

		} catch (IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

}
