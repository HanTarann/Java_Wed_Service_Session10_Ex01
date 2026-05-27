package ra.edu.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.edu.model.dto.request.CartItemRequest;
import ra.edu.model.entity.CartItem;
import ra.edu.repository.CartItemRepository;
import ra.edu.service.CartService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartServiceImpl implements CartService {

    private final CartItemRepository cartItemRepository;

    @Override
    public CartItem addToCart(CartItemRequest request) {

        log.info("Thêm sản phẩm vào giỏ hàng: userId={}, productId={}, quantity={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity());

        CartItem cartItem = cartItemRepository
                .findByUserIdAndProductId(
                        request.getUserId(),
                        request.getProductId()
                )
                .orElse(null);

        if (cartItem != null) {

            cartItem.setQuantity(
                    cartItem.getQuantity() + request.getQuantity()
            );

            log.info("Sản phẩm đã tồn tại -> cộng dồn số lượng mới={}",
                    cartItem.getQuantity());

        } else {

            cartItem = CartItem.builder()
                    .userId(request.getUserId())
                    .productId(request.getProductId())
                    .quantity(request.getQuantity())
                    .build();

            log.info("Tạo mới sản phẩm trong giỏ hàng");
        }

        CartItem saved = cartItemRepository.save(cartItem);

        log.info("Thêm vào giỏ hàng thành công: id={}", saved.getId());

        return saved;
    }

    @Override
    public List<CartItem> getCartByUserId(String userId) {

        log.info("Lấy danh sách giỏ hàng của userId={}", userId);

        return cartItemRepository.findByUserId(userId);
    }
}