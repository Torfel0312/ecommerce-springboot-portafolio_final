package cl.portafolio.ecommerce.service;

import cl.portafolio.ecommerce.model.CartItem;
import cl.portafolio.ecommerce.model.Product;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class CartService {

    public Map<Long, CartItem> getOrCreateCart(Map<Long, CartItem> cart) {
        return cart == null ? new LinkedHashMap<>() : cart;
    }

    public Map<Long, CartItem> addProduct(Map<Long, CartItem> cart, Product product) {
        cart = getOrCreateCart(cart);
        CartItem item = cart.get(product.getId());
        if (item == null) {
            cart.put(product.getId(), new CartItem(product.getId(), product.getName(), product.getPrice(), product.getImageUrl(), 1));
        } else {
            item.setQuantity(item.getQuantity() + 1);
        }
        return cart;
    }

    public void updateQuantity(Map<Long, CartItem> cart, Long productId, int quantity) {
        if (cart == null || !cart.containsKey(productId)) return;
        if (quantity <= 0) {
            cart.remove(productId);
            return;
        }
        cart.get(productId).setQuantity(quantity);
    }

    public void remove(Map<Long, CartItem> cart, Long productId) {
        if (cart != null) {
            cart.remove(productId);
        }
    }

    public BigDecimal calculateTotal(Collection<CartItem> items) {
        return items.stream()
                .map(CartItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
