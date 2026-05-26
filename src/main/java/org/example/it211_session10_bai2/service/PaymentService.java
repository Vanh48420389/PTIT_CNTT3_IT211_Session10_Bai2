package org.example.it211_session10_bai2.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.it211_session10_bai2.model.dto.PaymentRequest;
import org.example.it211_session10_bai2.model.entity.Order;
import org.example.it211_session10_bai2.model.entity.UserAccount;
import org.example.it211_session10_bai2.repository.OrderRepository;
import org.example.it211_session10_bai2.repository.UserAccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final OrderRepository orderRepository;
    private final UserAccountRepository userAccountRepository;

    @Transactional(rollbackFor = Exception.class)
    public String processPayment(PaymentRequest request) {
        log.info("Bắt đầu xử lý thanh toán: OrderId={}, UserId={}, Amount={}",
                request.getOrderId(), request.getUserId(), request.getAmount());

        try {
            if (request.getAmount() != null && request.getAmount() == 9999) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            Order order = orderRepository.findById(request.getOrderId()).orElse(null);
            if (order == null) {
                log.warn("Thanh toán thất bại: Không tìm thấy đơn hàng ID [{}]", request.getOrderId());
                throw new IllegalArgumentException("Không tìm thấy đơn hàng");
            }

            if (!order.getUser().getId().equals(request.getUserId())) {
                log.warn("Thanh toán thất bại: Đơn hàng [{}] không thuộc về User [{}]",
                        request.getOrderId(), request.getUserId());
                throw new IllegalArgumentException("Không có quyền thanh toán cho đơn hàng này");
            }

            if ("PAID".equals(order.getStatus())) {
                log.warn("Thanh toán thất bại: Đơn hàng [{}] đã được thanh toán trước đó", request.getOrderId());
                throw new IllegalArgumentException("Đơn hàng đã được thanh toán");
            }

            UserAccount account = userAccountRepository.findByUserId(request.getUserId());
            if (account == null) {
                log.warn("Thanh toán thất bại: Không tìm thấy tài khoản của User [{}]", request.getUserId());
                throw new IllegalArgumentException("Tài khoản không tồn tại");
            }

            if (account.getBalance() < request.getAmount()) {
                log.warn("Thanh toán thất bại: Tài khoản User [{}] không đủ số dư. Cần: {}, Hiện có: {}",
                        request.getUserId(), request.getAmount(), account.getBalance());
                throw new IllegalArgumentException("Số dư không đủ");
            }

            account.setBalance(account.getBalance() - request.getAmount());
            userAccountRepository.save(account);

            order.setStatus("PAID");
            orderRepository.save(order);

            log.info("Thanh toán thành công! Đã trừ {} từ User [{}] cho Order [{}]",
                    request.getAmount(), request.getUserId(), request.getOrderId());

            return "Thanh toán thành công!";

        } catch (IllegalArgumentException ex) {
            throw ex;
        } catch (Exception e) {
            log.error("Lỗi hệ thống nghiêm trọng trong quá trình thanh toán: ", e);
            throw e;
        }
    }
}