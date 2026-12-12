package com.vizsga.lumi.controller;

import com.vizsga.lumi.dto.request.CreateCartRequest;
import com.vizsga.lumi.dto.response.CartResponse;
import com.vizsga.lumi.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.vizsga.lumi.dto.request.UpdateQuantityRequest;
import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CartController {

    private final CartService cartService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CartResponse addToCart(@Valid @RequestBody CreateCartRequest request) {
        return cartService.addToCart(request);
    }

    @GetMapping
    public List<CartResponse> getAll() {
        return cartService.getAll();
    }

    @GetMapping("/{id}")
    public CartResponse getById(@PathVariable Integer id) {
        return cartService.getById(id);
    }

    @GetMapping("/user/{userId}")
    public List<CartResponse> getByUser(@PathVariable Integer userId,
                                        @RequestParam(required = false) Boolean reserved) {
        return cartService.getByUser(userId, reserved);
    }

    @GetMapping("/table/{size}")
    public List<CartResponse> getByTableSize(@PathVariable String size) {
        return cartService.getByTableSize(size);
    }

    @PatchMapping("/{id}/reserve")
    public CartResponse reserve(@PathVariable Integer id) {
        return cartService.reserve(id);
    }

    @PatchMapping("/{id}/unreserve")
    public CartResponse unreserve(@PathVariable Integer id) {
        return cartService.cancelReservation(id);
    }
    @PatchMapping("/{id}/quantity")
    public CartResponse changeQuantity(@PathVariable Integer id,
                                       @Valid @RequestBody UpdateQuantityRequest request) {
        return cartService.changeQuantity(id, request.getQuantity());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        cartService.softDelete(id);
    }


}