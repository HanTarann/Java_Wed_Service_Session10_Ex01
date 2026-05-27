package ra.edu.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.dto.request.CartItemRequest;
import ra.edu.model.entity.CartItem;
import ra.edu.service.CartService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Slf4j
public class CartController {
    private final CartService cartService;
    @PostMapping("/add")
    public Object addToCart(@Valid @RequestBody CartItemRequest request, BindingResult result) {
        log.info("Nhận request thêm giỏ hàng");

        if (result.hasErrors()) {

            Map<String, String> errors = new HashMap<>();

            result.getFieldErrors().forEach(error -> {
                errors.put(error.getField(), error.getDefaultMessage());
            });

            log.warn("Request không hợp lệ: {}", errors);

            return errors;
        }

        CartItem cartItem = cartService.addToCart(request);

        return cartItem;
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCartByUserId(@PathVariable String userId) {
        log.info("Request lấy giỏ hàng userId={}", userId);

        return cartService.getCartByUserId(userId);
    }
}