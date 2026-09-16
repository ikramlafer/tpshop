package entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "ORDERS", schema = "APP")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ORDER_ID")
    private Integer orderId;

    @Column(name = "ORDER_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date orderDate;

    @Column(name = "TOTAL")
    private double total;

    @Column(name = "STATUS")
    private String status;

    public Order() {}

    public Order(double total) {
        this.orderDate = new Date();
        this.total = total;
        this.status = "CONFIRMED";
    }

    public Integer getOrderId() { return orderId; }
    public double getTotal() { return total; }
    public String getStatus() { return status; }
    public Date getOrderDate() { return orderDate; }
}