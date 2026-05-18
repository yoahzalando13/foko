package com.foko.backend.controller;

import com.foko.backend.dto.CoupleRequestResponse;
import com.foko.backend.service.CoupleRequestService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/couple-requests")
@CrossOrigin(origins = "http://localhost:5173")
public class CoupleRequestController {

    private final CoupleRequestService coupleRequestService;

    public CoupleRequestController(CoupleRequestService coupleRequestService) {
        this.coupleRequestService = coupleRequestService;
    }

    @PostMapping("/{receiverId}")
    public CoupleRequestResponse sendRequest(
            Authentication auth,
            @PathVariable Long receiverId
    ) {
            System.out.println("CONTROLLER COUPLE REQUEST APPELÉ");
    System.out.println("receiverId = " + receiverId);
    System.out.println("auth name = " + auth.getName());
        String numero = auth.getName();
        return coupleRequestService.sendRequest(numero, receiverId);
    }

    @GetMapping("/received")
    public List<CoupleRequestResponse> getReceivedRequests(Authentication auth) {
        String numero = auth.getName();
        return coupleRequestService.getReceivedRequests(numero);
    }

    @GetMapping("/sent")
    public List<CoupleRequestResponse> getSentRequests(Authentication auth) {
        String numero = auth.getName();
        return coupleRequestService.getSentRequests(numero);
    }

    @PutMapping("/{requestId}/accept")
    public CoupleRequestResponse acceptRequest(
            Authentication auth,
            @PathVariable Long requestId
    ) {
        String numero = auth.getName();
        return coupleRequestService.acceptRequest(numero, requestId);
    }

    @PutMapping("/{requestId}/refuse")
    public CoupleRequestResponse refuseRequest(
            Authentication auth,
            @PathVariable Long requestId
    ) {
        String numero = auth.getName();
        return coupleRequestService.refuseRequest(numero, requestId);
    }
}