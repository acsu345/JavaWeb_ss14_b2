package org.example.session14.Bai2.service;

import org.example.session14.Bai2.model.Order;
import org.example.session14.Bai2.model.Product;
import org.example.session14.Bai2.repository.OrderRepository;
import org.example.session14.Bai2.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public void cancelOrder(Long orderId) {

        // 1. Kiểm tra order
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Đơn hàng không tồn tại"));

        // 2. Kiểm tra productId
        if (order.getProductId() == null) {
            throw new RuntimeException("Đơn hàng không hợp lệ (thiếu product)");
        }

        // 3. Lấy product
        Product product = productRepository.findById(order.getProductId())
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));

        // 4. Hoàn kho
        product.setStock(product.getStock() + order.getQuantity());
        productRepository.save(product);

        // 5. Hủy đơn
        order.setStatus("CANCELLED");
        orderRepository.save(order);
    }
}
