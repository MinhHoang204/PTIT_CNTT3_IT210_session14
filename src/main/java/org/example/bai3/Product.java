@Entity
public class Product {
    @Id
    private Long id;
    private int stock;
    @Version
    private int version;

    public String purchase(Long productId, Long userId) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            // 1. Lấy sản phẩm
            Product product = session.get(Product.class, productId);

            if (product == null) {
                throw new RuntimeException("Sản phẩm không tồn tại");
            }

            // 2. Kiểm tra tồn kho
            if (product.getStock() <= 0) {
                throw new RuntimeException("Hết hàng");
            }

            // 3. Trừ kho
            product.setStock(product.getStock() - 1);
            session.update(product);

            // 4. Tạo đơn hàng
            Order order = new Order();
            order.setUserId(userId);
            order.setProductId(productId);
            order.setStatus("SUCCESS");

            session.save(order);

            // 5. Commit
            tx.commit();
            return "Mua hàng thành công!";

        } catch (OptimisticLockException e) {
            if (tx != null) tx.rollback();
            return "Hệ thống đang bận, vui lòng thử lại sau";

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            return e.getMessage();

        } finally {
            session.close();
        }
    }
}