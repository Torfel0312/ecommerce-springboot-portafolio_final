package cl.portafolio.ecommerce.controller;

import cl.portafolio.ecommerce.model.CartItem;
import cl.portafolio.ecommerce.service.CartService;
import cl.portafolio.ecommerce.service.ProductService;
import java.math.BigDecimal;
import java.util.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cart")
@SessionAttributes("cart")
public class CartController {
    private final ProductService productService;
    private final CartService cartService;

    public CartController(ProductService productService, CartService cartService) {
        this.productService = productService;
        this.cartService = cartService;
    }

    @ModelAttribute("cart")
    public Map<Long, CartItem> cart() {
        return new LinkedHashMap<>();
    }

    @PostMapping("/add/{productId}")
    public String addToCart(@PathVariable Long productId,
                            @ModelAttribute("cart") Map<Long, CartItem> cart,
                            RedirectAttributes redirectAttributes) {
        var product = productService.findById(productId);
        cartService.addProduct(cart, product);
        redirectAttributes.addFlashAttribute("successMessage", "Producto agregado al carrito.");
        return "redirect:/catalog";
    }

    @GetMapping
    public String viewCart(@ModelAttribute("cart") Map<Long, CartItem> cart, Model model) {
        Collection<CartItem> items = cart.values();
        BigDecimal total = cartService.calculateTotal(items);
        model.addAttribute("items", items);
        model.addAttribute("total", total);
        return "cart";
    }

    @PostMapping("/update")
    public String updateQuantity(@RequestParam Long productId,
                                 @RequestParam int quantity,
                                 @ModelAttribute("cart") Map<Long, CartItem> cart,
                                 RedirectAttributes redirectAttributes) {
        cartService.updateQuantity(cart, productId, quantity);
        redirectAttributes.addFlashAttribute("successMessage", "Carrito actualizado.");
        return "redirect:/cart";
    }

    @PostMapping("/remove/{productId}")
    public String remove(@PathVariable Long productId,
                         @ModelAttribute("cart") Map<Long, CartItem> cart,
                         RedirectAttributes redirectAttributes) {
        cartService.remove(cart, productId);
        redirectAttributes.addFlashAttribute("successMessage", "Producto eliminado del carrito.");
        return "redirect:/cart";
    }

    @PostMapping("/clear")
    public String clear(SessionStatus sessionStatus, RedirectAttributes redirectAttributes) {
        sessionStatus.setComplete();
        redirectAttributes.addFlashAttribute("successMessage", "Carrito vaciado correctamente.");
        return "redirect:/cart";
    }
}
