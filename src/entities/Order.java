package entities;

import entites.enums.OrderStatus;

import java.util.Date;

public class Order {
    private Integer id;
    private Date moment;
    private OrderStatus status;


    public Order() {

    }

    public Order(Integer id, Date moment, OrderStatus status) {
        this.id = id;
        this.moment = moment;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public Integer setId(Integer id) {
        return this.id = id;
    }

    public Date getMoment() {
        return moment;
    }

    public Date setMoment(Date moment) {
        return this.moment = moment;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public OrderStatus setStatus(OrderStatus status) {
        return this.status = status;
    }

    @Override
    public String toString() {
        return "Order [id=" + id + ", moment= " + moment + ", status= " + status + "]";
    }
}
