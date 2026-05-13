package com.re.ss14.repository;

import com.re.ss14.config.HibernateUtils;
import com.re.ss14.entity.Order;
import com.re.ss14.entity.Product;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
//    public void cancelOrder(Long orderId) {
//        Session session = HibernateUtils.getSessionFactory().openSession();
//        // TODO: Khởi tạo Transaction ở đây? [cite: 28]
//
//        try {
//            Order order = session.find(Order.class, orderId);
//            if (order == null) {
//                throw new Exception("Đơn hàng không tồn tại!");
//            }
//
//            // Bước 1: Hủy đơn hàng
//            order.setStatus("CANCELLED");
//            session.merge(order);
//
//            // Bước 2: Hoàn kho (Giả sử đơn hàng có 1 sản phẩm chính)
//            Product product = session.find(Product.class, order.getProductId());
//            product.setStock(product.getStock() + order.getQuantity());
//            session.merge(product);
//
//            // TODO: Xác nhận hoàn tất tất cả các bước trên?
//
//        } catch (Exception e) {
//            // TODO: Xử lý để khôi phục dữ liệu nếu bước "Hoàn kho" thất bại?
//            System.out.println("Lỗi: " + e.getMessage());
//        } finally {
//            session.close();
//        }
    //Tại sao nếu không có Transaction, khi bước "Hoàn kho" bị lỗi (ví dụ: order.getProductId() trả về null), đơn hàng vẫn bị đổi trạng thái thành "CANCELLED"? Điều này gây thiệt hại gì cho kho hàng?
    // Vì nếu ko có transaction, sẽ cứ cập nhật vào db cho đến khi bị nhảy vào catch hoặc xong tất cả
    // Nếu order.getProductId() bị null, hoặc không tìm thấy Product, hoặc lỗi xảy ra ở bước hoàn kho, chương trình nhảy vào catch

    public void cancelOrder(Long orderId) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            Order order = session.find(Order.class, orderId);
            if (order == null) {
                throw new Exception("Đơn hàng không tồn tại!");
            }

            order.setStatus("CANCELLED");
            session.merge(order);

            if (order.getProductId() == null) {
                throw new Exception("Đơn hàng không có sản phẩm!");
            }

            Product product = session.find(Product.class, order.getProductId());
            if (product == null) {
                throw new Exception("Sản phẩm không tồn tại!");
            }

            product.setStock(product.getStock() + order.getQuantity());
            session.merge(product);

            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }

            System.out.println("Lỗi: " + e.getMessage());

        } finally {
            session.close();
        }
    }
}
