package com.br.my_pet_stock.domain.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name= "products")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String name;
    private String imgPath;
    private Long totalQuantity;
    private Long remainingQuantity;
    private Boolean opened;
    private Long quantityPerDay;
    private LocalDateTime openingDate;
    private LocalDateTime notifyDate;
    private Long notifyWindowInDays;
    private LocalDateTime endDate;
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    private UserAccount user;


    public void openProduct() {
        this.opened = true;
        this.openingDate = LocalDateTime.now().withHour(10).withMinute(0).withSecond(0).withNano(0);
        this.endDate = this.setEndDate();
    }
    public LocalDateTime setEndDate() {
        if (this.opened) {
            if (this.quantityPerDay > 0) {
                return this.openingDate.plusDays(this.remainingQuantity / this.quantityPerDay);
            } else {
                throw new IllegalArgumentException("Quantity per day must be greater than zero.");
            }
        }
        return null;
    }

    public void useProduct() {
        if (this.remainingQuantity > 0) {
            this.remainingQuantity = this.remainingQuantity - this.quantityPerDay > 0 ? this.remainingQuantity - this.quantityPerDay : 0;
            this.setEndDate();
            this.setNotifyDate();
        } else {
            throw new IllegalStateException("No remaining quantity to use.");
        }
    }

    public void setNotifyDate() {
        if (this.endDate != null && this.notifyWindowInDays != null) {
            this.notifyDate = this.endDate.minusDays(this.notifyWindowInDays);
        }
    }
}
