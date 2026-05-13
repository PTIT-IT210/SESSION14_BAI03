package com.re.ss14.service;

import com.re.ss14.config.HibernateUtils;
import com.re.ss14.entity.Order;
import com.re.ss14.entity.Product;
import jakarta.persistence.OptimisticLockException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.StaleObjectStateException;

import java.time.LocalDateTime;

public class ProductService {
    public String buyNow(Long customerId, Long productId, int quantity) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Product product = session.find(Product.class, productId);

            if (product == null) {
                tx.rollback();
                return "Sản phẩm không tồn tại";
            }

            if (quantity <= 0) {
                tx.rollback();
                return "Số lượng mua không hợp lệ";
            }

            if (product.getStock() < quantity) {
                tx.rollback();
                return "Hết hàng";
            }

            Order order = new Order();
            order.setUserId(customerId);
            order.setProductId(productId);
            order.setQuantity(quantity);
            order.setStatus("CREATED");
            order.setCreatedAt(LocalDateTime.now());

            product.setStock(product.getStock() - quantity);

            session.persist(order);
            tx.commit();

            return "Đặt hàng thành công";

        } catch (OptimisticLockException | StaleObjectStateException e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }

            return "Hệ thống đang bận, vui lòng thử lại sau";

        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }

            return "Đặt hàng thất bại, vui lòng thử lại";

        } finally {
            session.close();
        }
    }
}
