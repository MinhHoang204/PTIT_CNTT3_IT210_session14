public class Checkout{
    public String checkout(Long userId, Long productId, int quantity) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Product product = session.get(Product.class, productId);

            if (product == null) {
                throw new RuntimeException("Sản phẩm không tồn tại");
            }

            if (product.getStock() < quantity) {
                throw new RuntimeException("Hết hàng");
            }

            product.setStock(product.getStock() - quantity);
            session.update(product);

            Order order = new Order();
            order.setUserId(userId);
            order.setProductId(productId);
            order.setQuantity(quantity);
            order.setStatus("PENDING");
            order.setExpiredAt(LocalDateTime.now().plusMinutes(15));

            session.save(order);

            tx.commit();
            return "Đã giữ hàng trong 15 phút";

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            return e.getMessage();

        } finally {
            session.close();
        }
    }
}