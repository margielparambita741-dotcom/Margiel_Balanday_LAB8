package com.Balanday.Lab7;


import com.Balanday.Lab7.Product;
import org.springframework.stereotype.Service;


import jakarta.annotation.PostConstruct;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;


@Service
public class ProductService {
    private final Map<Long, Product> store = new LinkedHashMap<>();
    private final AtomicLong idSeq = new AtomicLong(0);


    @PostConstruct
    private void init() {
// initialize with three mock products
        create(new Product(null, "Laptop Pro", 1299.99));
        create(new Product(null, "Wireless Mouse", 29.99));
        create(new Product(null, "HD Monitor", 199.99));
    }


    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }


    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }


    public Product create(Product p) {
        long id = idSeq.incrementAndGet();
        p.setId(id);
        store.put(id, p);
        return p;
    }


    public Optional<Product> update(Long id, Product p) {
        Product existing = store.get(id);
        if (existing == null) return Optional.empty();
        existing.setName(p.getName());
        existing.setPrice(p.getPrice());
        return Optional.of(existing);
    }




    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }
}