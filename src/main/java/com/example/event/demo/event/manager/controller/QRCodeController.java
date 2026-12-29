
package com.example.event.demo.event.manager.controller;

import com.example.event.demo.event.manager.service.QRCodeService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/qr")
public class QRCodeController {

    private final QRCodeService qrCodeService;

    public QRCodeController(QRCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    @GetMapping(
        value = "/event/{eventId}",
        produces = MediaType.IMAGE_PNG_VALUE
    )
    public ResponseEntity<byte[]> generateEventQRCode(
            @PathVariable Long eventId) {

        try {
            String registrationUrl =
                    "http://localhost:8083/register.html?eventId=" + eventId;

            String base64 = qrCodeService.generateQRCode(registrationUrl);

            byte[] imageBytes =
                    java.util.Base64.getDecoder().decode(base64);

            return ResponseEntity.ok()
                    .contentType(MediaType.IMAGE_PNG)
                    .body(imageBytes);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
