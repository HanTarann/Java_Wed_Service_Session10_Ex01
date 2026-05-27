package ra.edu.service;

import ra.edu.model.dto.request.CartItemRequest;
import ra.edu.model.entity.CartItem;

import java.util.List;

public interface CartService {
    CartItem addToCart(CartItemRequest request);

    List<CartItem> getCartByUserId(String userId);
}