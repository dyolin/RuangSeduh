package com.example.ruangseduh.controller;

import com.example.ruangseduh.model.product.Product;
import com.example.ruangseduh.model.product.ProductDTO;
import com.example.ruangseduh.model.product.ProductFactory;
import com.example.ruangseduh.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.net.URLConnection;

import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/add")  //
    public String showAddForm(HttpSession session, Model model) {
        if(!checkLogin(session)) return "redirect:/login";

        model.addAttribute("product", new ProductDTO());  // Empty product object
        System.out.println("Redirecting to addProduct.html");
        return "product/addProduct";
    }

    @PostMapping("/addNew")
    public String addProduct(HttpSession session,
                             @ModelAttribute("product") ProductDTO productDTO) {
        if(!checkLogin(session)) return "redirect:/login";

        //handle image
        byte[] imageBytes = null;

        try{
            System.out.println("a");
            if(!productDTO.getProductImage().isEmpty()){
                System.out.println("b");
                imageBytes = productDTO.getProductImage().getBytes();
            }else{
                ClassPathResource imgFile = new ClassPathResource("/static/img/image-placeholder.jpg");
                imageBytes = StreamUtils.copyToByteArray(imgFile.getInputStream());
            }
        }catch (IOException e){
            e.printStackTrace();
            imageBytes = new byte[0];
            System.out.println(e.getMessage());
        }

        Product product = ProductFactory.createProduct(
                productDTO.getProductName(),
                productDTO.getProductQuantity(),
                productDTO.getProductPrice(),
                productDTO.getProductType(),
                productDTO.getProductDescription(),
                imageBytes
        );

        System.out.println("Adding product");
        //Save to database
        productService.addProduct(product);
        System.out.println("Product added");
        System.out.println("Redirecting to showProduct.html");
        return "redirect:/product/showAllProduct";
    }

    @GetMapping("/image/{id}")
    @ResponseBody
    public ResponseEntity<byte[]> getProductImage(@PathVariable("id") int id) throws IOException {
        Product product = productService.getProductById(id);
        byte[] image = product.getProductImage();

        HttpHeaders headers = new HttpHeaders();
        String detectedType = URLConnection.guessContentTypeFromStream(new ByteArrayInputStream(image));
        headers.setContentType(MediaType.parseMediaType(detectedType));
        return new ResponseEntity<>(image, headers, HttpStatus.OK);
    }

    //display products for admin
    @GetMapping("/showAllProduct")
    public String showAllProducts(HttpSession session, Model model) {
        if(!checkLogin(session)) return "redirect:/login";

        System.out.println("Getting all products");
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
        System.out.println("Redirecting to showProduct.html");
        return "product/showProduct"; // Matches your template name
    }

    @PostMapping("/delete")
    public String deleteProduct(HttpSession session, @RequestParam("id") int id) {
        if(!checkLogin(session)) return "redirect:/login";

        System.out.println("Deleting product");
        productService.deleteProductById(id);
        System.out.println("Product deleted");
        System.out.println("Redirecting to showProduct.html");
        return "redirect:/product/showAllProduct";
    }

    @GetMapping("edit/{id}")
    public String showEditForm(HttpSession session, @PathVariable("id") int id, Model model) {
        if(!checkLogin(session)) return "redirect:/login";

        System.out.println("Getting product");
        Product product = productService.getProductById(id);
        model.addAttribute("product", product);
        System.out.println("Redirecting to editProduct.html");
        return "product/editProduct";  // This is the HTML form page
    }

    @PostMapping("/update")
    public String updateProduct(HttpSession session,
                                @ModelAttribute("product") ProductDTO productDTO) {
        if(!checkLogin(session)) return "redirect:/login";

        byte[] imageBytes = null;

        try{
            if(!productDTO.getProductImage().isEmpty()){
                imageBytes = productDTO.getProductImage().getBytes();
            }else{
                Product existProduct = productService.getProductById(productDTO.getId());
                if (existProduct != null && existProduct.getProductImage() != null) {
                    imageBytes = existProduct.getProductImage();
                } else {
                    // fallback if no old image found
                    ClassPathResource imgFile = new ClassPathResource("/static/img/image-placeholder.jpg");
                    imageBytes = StreamUtils.copyToByteArray(imgFile.getInputStream());
                }
            }
        }catch (IOException e){
            e.printStackTrace();
            System.out.println(e.getMessage());
        }

        Product product = ProductFactory.createProduct(
                productDTO.getProductName(),
                productDTO.getProductQuantity(),
                productDTO.getProductPrice(),
                productDTO.getProductType(),
                productDTO.getProductDescription(),
                imageBytes
        );
        product.setId(productDTO.getId());

        System.out.println("Updating product");
        productService.updateProduct(product);
        System.out.println("Redirecting to showProduct.html");
        return "redirect:/product/showAllProduct";
    }

    //display products for user
    @GetMapping("/display")
    public String showProductList(Model model){

        model.addAttribute("activePage", "product");

        System.out.println("Getting all products");
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);

        System.out.println("Redirecting to product list");
        return "transaction/productList";
    }

    private boolean checkLogin(HttpSession session) {
        Object role = session.getAttribute("role");
        System.out.println("from check login: " + role);
        return "admin".equals(role);
    }
}
