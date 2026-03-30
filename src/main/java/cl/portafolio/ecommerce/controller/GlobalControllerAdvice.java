package cl.portafolio.ecommerce.controller;

import cl.portafolio.ecommerce.model.CartItem;
import java.util.Map;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalControllerAdvice {
    @ModelAttribute("cartCount")
    public int cartCount(@ModelAttribute(value = "cart") Map<Long, CartItem> cart) {
        if (cart == null) return 0;
        return cart.values().stream().mapToInt(CartItem::getQuantity).sum();
    }
}
