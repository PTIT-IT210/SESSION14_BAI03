package com.re.ss14.repository;

import com.re.ss14.config.HibernateUtils;
import com.re.ss14.entity.Order;
import com.re.ss14.entity.Wallet;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PaymentRepository {
    private final SessionFactory sessionFactory;

//    public void processPayment(Long orderId, Long walletId, double totalAmount) {
//        Session session = HibernateUtils.getSessionFactory().openSession();
//        try {
//            // 1. Cập nhật trạng thái đơn hàng
//            Order order = session.get(Order.class, orderId);
//            order.setStatus("PAID");
//            session.update(order);
//
//            // Giả lập lỗi hệ thống bất ngờ (Ví dụ: Mất kết nối đến Service Ví)
//            if (true) throw new RuntimeException("Kết nối đến cổng thanh toán thất bại!");
//
//            // 2. Trừ tiền trong ví khách hàng
//            Wallet wallet = session.get(Wallet.class, walletId);
//            wallet.setBalance(wallet.getBalance() - totalAmount);
//            session.update(wallet);
//
//        } catch (Exception e) {
//            System.out.println("Lỗi hệ thống: " + e.getMessage());
//        } finally {
//            session.close();
//        }
//    }
    // Mở session nhưng chưa mở transaction
    // Set statú là PAID trước khi check lỗi sau đó mới trừ tiền vào ví là sai, phần catch chỉ in ra ko rollback về


    @Transactional
    public void processPayment(Long orderId, Long walletId, double totalAmount) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Order order = session.find(Order.class, orderId);
            order.setStatus("PAID");

            if (true) {
                throw new RuntimeException("Kết nối đến cổng thanh toán thất bại!");
            }

            Wallet wallet = session.find(Wallet.class, walletId);
            wallet.setBalance(wallet.getBalance() - totalAmount);

            tx.commit();

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }

            System.out.println("Lỗi hệ thống: " + e.getMessage());

        } finally {
            session.close();
        }
    }
}
