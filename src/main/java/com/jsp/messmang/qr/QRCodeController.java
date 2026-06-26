package com.jsp.messmang.qr;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/qr")
public class QRCodeController {

	@Autowired
	private QRCodeService qrCodeService;

	@GetMapping("/generate/{mealId}")
	public String generateQRCode(@PathVariable Long mealId) {

		return qrCodeService.generateQRCode(mealId);

	}

}