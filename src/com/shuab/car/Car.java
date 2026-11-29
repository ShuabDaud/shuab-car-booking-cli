package com.shuab.car;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.UUID;

public class Car implements Serializable {
    @Serial
    private static final long serialVersionUID = 7381622035284481264L;

    private final UUID id;
    private final String regNumber;
    private final BigDecimal rentalPricePerDay;
    private final Brand brand;
    private final boolean isElectric;

    public Car(UUID id,
               String regNumber,
               BigDecimal rentalPricePerDay,
               Brand brand,
               boolean isElectric) {
        this.id = id;
        this.regNumber = regNumber;
        this.rentalPricePerDay = rentalPricePerDay;
        this.brand = brand;
        this.isElectric = isElectric;
    }

    public UUID getId() {
        return id;
    }

    public String getRegNumber() {
        return regNumber;
    }

    public BigDecimal getRentalPricePerDay() {
        return rentalPricePerDay;
    }

    public Brand getBrand() {
        return brand;
    }

    public boolean isElectric() {
        return isElectric;
    }

    @Override
    public String toString() {
        return "Car{" +
               "id=" + id +
               ", regNumber='" + regNumber + '\'' +
               ", rentalPricePerDay=" + rentalPricePerDay +
               ", brand=" + brand +
               ", isElectric=" + isElectric +
               '}';
    }
}
