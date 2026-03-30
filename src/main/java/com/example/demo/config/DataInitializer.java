package com.example.demo.config;

import com.example.demo.model.Account;
import com.example.demo.model.Product;
import com.example.demo.model.Role;
import com.example.demo.repository.AccountRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final AccountRepository accountRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository, AccountRepository accountRepository,
                           ProductRepository productRepository, PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.accountRepository = accountRepository;
        this.productRepository = productRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        Role adminRole = roleRepository.findByName("ADMIN")
                .orElseGet(() -> roleRepository.save(new Role("ADMIN")));
        Role userRole = roleRepository.findByName("USER")
                .orElseGet(() -> roleRepository.save(new Role("USER")));

        if (!accountRepository.existsByUsername("admin")) {
            Account admin = new Account("admin", passwordEncoder.encode("admin123"), "admin@electromart.vn", "Administrator");
            admin.getRoles().add(adminRole);
            admin.getRoles().add(userRole);
            accountRepository.save(admin);
        }

        if (!accountRepository.existsByUsername("user")) {
            Account user = new Account("user", passwordEncoder.encode("user123"), "user@electromart.vn", "Khách hàng");
            user.getRoles().add(userRole);
            accountRepository.save(user);
        }

        if (productRepository.count() == 0) {
            productRepository.save(new Product("iPhone 15 Pro", "Apple", "Phone", 29990000, 20, "Màn hình 6.1 inch, chip A17 Pro", ""));
            productRepository.save(new Product("Samsung Galaxy S24", "Samsung", "Phone", 22990000, 30, "Màn hình 6.2 inch, Galaxy AI", ""));
            productRepository.save(new Product("MacBook Air M3", "Apple", "Laptop", 32990000, 15, "13.6 inch Retina, 8GB RAM, 256GB SSD", ""));
            productRepository.save(new Product("Dell XPS 15", "Dell", "Laptop", 39990000, 10, "15.6 inch OLED, Intel i9, 32GB RAM", ""));
            productRepository.save(new Product("iPad Pro 12.9", "Apple", "Tablet", 27990000, 25, "12.9 inch Liquid Retina, M2 chip", ""));
            productRepository.save(new Product("Samsung Tab S9", "Samsung", "Tablet", 19990000, 20, "11 inch AMOLED, Snapdragon 8 Gen 2", ""));
            productRepository.save(new Product("AirPods Pro 2", "Apple", "Headphone", 5990000, 50, "Chống ồn chủ động ANC thế hệ 2", ""));
            productRepository.save(new Product("Sony WH-1000XM5", "Sony", "Headphone", 7490000, 35, "Chống ồn hàng đầu, 30h battery", ""));
            productRepository.save(new Product("Apple Watch Series 9", "Apple", "Smartwatch", 11990000, 40, "Màn hình luôn bật, S9 chip", ""));
            productRepository.save(new Product("Samsung Galaxy Watch 6", "Samsung", "Smartwatch", 6990000, 45, "1.47 inch AMOLED, theo dõi sức khỏe", ""));
            productRepository.save(new Product("Cáp USB-C 2m", "Anker", "Accessory", 290000, 100, "Sạc nhanh 100W, truyền dữ liệu 480Mbps", ""));
            productRepository.save(new Product("Ốp lưng iPhone 15", "Spigen", "Accessory", 450000, 80, "Chất liệu TPU cao cấp, chống sốc", ""));
        }
    }
}
