package pl.wsb.hotelbook.reservation.repository;

/** Projekcja P3 */
public interface ServicePopularity {

    String getServiceName();

    long getOrders();

    Long getTotalQuantity();
}