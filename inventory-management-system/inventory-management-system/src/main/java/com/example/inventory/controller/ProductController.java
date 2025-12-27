package com.example.inventory.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.inventory.entity.Product;
import com.example.inventory.service.ProductService;

import jakarta.validation.Valid;

@Controller
//ProductController handles all web requests related to inventory. It connects Thymeleaf views with business logic.
public class ProductController {

	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@GetMapping("/")
	public String showWelcomePage() {
		return "welcome";
	}

	@GetMapping("/home")
	public String showHomePage() {
		return "home";
	}

	@GetMapping("/add-product")
	public String showAddProductForm(Model model) {
		model.addAttribute("product", new Product());
		return "add-product";
	}

	@PostMapping("/save-product")
	public String saveProduct(@Valid @ModelAttribute Product product, BindingResult bindingResult) {
		if (bindingResult.hasErrors()) {
			return "add-product";
		}
		productService.saveProduct(product);
		return "redirect:/home";
	}

	@GetMapping("/products")
	public String viewAllProducts(Model model) {

		List<Product> products = productService.getAllProducts();

		// If inventory is empty, send a message and redirect to home
		if (products == null || products.isEmpty()) {
			model.addAttribute("inventoryEmpty", true);
			return "home";
		}

		model.addAttribute("products", products);
		return "products";
	}

	@GetMapping("/search")
	public String showSearchPage() {
		return "search";
	}

	@PostMapping("/search-product")
	public String searchProduct(Long productId, Model model) {
		Optional<Product> product = productService.getProductById(productId);

		if (product.isPresent()) {
			model.addAttribute("product", product.get());
		} else {
			model.addAttribute("errorMessage", "Product not found");
		}

		return "search";
	}

	@GetMapping("/delete/{id}")
	public String deleteProduct(@PathVariable("id") Long id) {
		productService.deleteProductById(id);
		return "redirect:/products";
	}

	@GetMapping("/total-value")
	public String showTotalInventoryValue(Model model) {
		double totalValue = productService.calculateTotalInventoryValue();
		model.addAttribute("totalValue", totalValue);
		return "total-value";
	}
}
