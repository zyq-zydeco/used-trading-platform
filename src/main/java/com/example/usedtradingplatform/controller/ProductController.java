package com.example.usedtradingplatform.controller;

import com.example.usedtradingplatform.entity.Category;
import com.example.usedtradingplatform.entity.Product;
import com.example.usedtradingplatform.entity.User;
import com.example.usedtradingplatform.mapper.CategoryMapper;
import com.example.usedtradingplatform.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpSession;
import java.io.File;
import java.util.List;

@Controller
public class ProductController {

    private static final Logger log = LoggerFactory.getLogger(ProductController.class);
    private final ProductService productService;
    private final CategoryMapper categoryMapper;

    public ProductController(ProductService productService, CategoryMapper categoryMapper) {
        this.productService = productService;
        this.categoryMapper = categoryMapper;
    }

    // 首页
    @GetMapping("/")
    public String index(Model model) {
        List<Product> latestProducts = productService.getLatestProducts(12);
        List<Category> categories = categoryMapper.findAll();
        model.addAttribute("products", latestProducts);
        model.addAttribute("categories", categories);
        return "index";
    }

    // 商品列表
    @GetMapping("/products")
    public String productList(@RequestParam(required = false) String keyword,
                              @RequestParam(required = false) Long categoryId,
                              Model model) {
        List<Product> products;
        if (categoryId != null && categoryId > 0) {
            products = productService.getProductsByCategory(categoryId);
        } else {
            products = productService.searchProducts(keyword);
        }
        List<Category> categories = categoryMapper.findAll();
        model.addAttribute("products", products);
        model.addAttribute("categories", categories);
        model.addAttribute("keyword", keyword);
        model.addAttribute("currentCategory", categoryId);
        return "products";
    }

    // 商品详情
    @GetMapping("/product/{id}")
    public String productDetail(@PathVariable Long id, Model model, HttpSession session) {
        Product product = productService.getProductById(id);
        if (product == null) {
            return "redirect:/";
        }
        model.addAttribute("product", product);

        User user = (User) session.getAttribute("user");
        if (user != null) {
            model.addAttribute("currentUserId", user.getId());
        }
        return "product-detail";
    }

    // 发布商品页面
    @GetMapping("/publish")
    public String publishPage(Model model) {
        List<Category> categories = categoryMapper.findAll();
        model.addAttribute("categories", categories);
        return "publish";
    }

    // 发布商品（支持图片上传）
    @PostMapping("/publish")
    public String publishProduct(@RequestParam(required = false) MultipartFile imageFile,
                                 @RequestParam(required = false) Long categoryId,
                                 Product product,
                                 HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        if (categoryId != null) {
            product.setCategoryId(categoryId);
        }

        // 处理图片上传
        if (imageFile != null && !imageFile.isEmpty()) {
            try {
                String fileName = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
                String uploadPath = "uploads/";
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    boolean created = uploadDir.mkdirs();
                    if (!created) {
                        log.error("Failed to create upload directory");
                    }
                }
                File destFile = new File(uploadPath + fileName);
                imageFile.transferTo(destFile);
                product.setImages("/uploads/" + fileName);
            } catch (Exception e) {
                log.error("Failed to upload image", e);
            }
        }

        product.setUserId(user.getId());
        productService.publishProduct(product);
        return "redirect:/my-products";
    }

    // 我的商品
    @GetMapping("/my-products")
    public String myProducts(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        List<Product> products = productService.getUserProducts(user.getId());
        model.addAttribute("products", products);
        return "my-products";
    }

    // 下架商品
    @PostMapping("/product/{id}/off")
    public String offShelf(@PathVariable Long id) {
        productService.offShelf(id);
        return "redirect:/my-products";
    }

    // 编辑商品页面
    @GetMapping("/product/{id}/edit")
    public String editProduct(@PathVariable Long id, Model model, HttpSession session) {
        Product product = productService.getProductById(id);
        User user = (User) session.getAttribute("user");
        if (product == null || user == null || !product.getUserId().equals(user.getId())) {
            return "redirect:/my-products";
        }
        List<Category> categories = categoryMapper.findAll();
        model.addAttribute("product", product);
        model.addAttribute("categories", categories);
        return "publish";
    }

    // 更新商品
    @PostMapping("/product/update")
    public String updateProduct(Product product, HttpSession session) {
        User user = (User) session.getAttribute("user");
        Product existing = productService.getProductById(product.getId());
        if (existing != null && existing.getUserId().equals(user.getId())) {
            product.setUserId(user.getId());
            productService.updateProduct(product);
        }
        return "redirect:/my-products";
    }
}