public class ReleaseExpiredOrders{
    @Scheduled(fixedRate = 60000) 
    public void releaseExpiredOrders() {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            List<Order> orders = session.createQuery(
                    "FROM Order WHERE status = 'PENDING' AND expiredAt < :now",
                    Order.class
            ).setParameter("now", LocalDateTime.now()).list();

            for (Order order : orders) {

                Product product = session.get(Product.class, order.getProductId());

                if (product != null) {
                    product.setStock(product.getStock() + order.getQuantity());
                    session.update(product);
                }

                order.setStatus("CANCELLED");
                session.update(order);
            }

            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Scheduler lỗi: " + e.getMessage());

        } finally {
            session.close();
        }
    }
}