package app.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.util.Objects;

@Entity
@DiscriminatorValue("PHONE")
public class PhoneEntity extends ElectronicEntity {

    private String carrier;

    // Added price variable to fix the compilation error
    private Double price;

    public PhoneEntity() {}

    public PhoneEntity(String serialNumber, int quantity, String carrier, Double price) {
        super(serialNumber, quantity);
        this.carrier = carrier;
        this.price = price;
    }

    public String getCarrier() {
        return carrier;
    }

    public void setCarrier(String carrier) {
        this.carrier = carrier;
    }

    // --- Methods required by SaleableItem / ProductEntity ---
    @Override
    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    @Override
    public void sellItem() {
        System.out.println("Selling Phone with carrier: " + carrier);
    }
    // --------------------------------------------------------

    @Override
    public String toString() {
        return "PhoneEntity{" +
                "carrier='" + carrier + '\'' +
                ", price=" + price +
                '}' + super.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PhoneEntity that = (PhoneEntity) o;
        return Objects.equals(carrier, that.carrier) && Objects.equals(price, that.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), carrier, price);
    }
}