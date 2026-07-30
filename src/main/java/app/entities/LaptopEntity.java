package app.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.util.Objects;

@Entity
@DiscriminatorValue("LAPTOP")
public class LaptopEntity extends ElectronicEntity {

    private String storageSize;

    // Added price variable to fix the compilation error
    private Double price;

    public LaptopEntity() {}

    public LaptopEntity(String serialNumber, int quantity, String storageSize, Double price) {
        super(serialNumber, quantity);
        this.storageSize = storageSize;
        this.price = price;
    }

    public String getStorageSize() {
        return storageSize;
    }

    public void setStorageSize(String storageSize) {
        this.storageSize = storageSize;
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
        System.out.println("Selling Laptop with storage: " + storageSize);
    }
    // --------------------------------------------------------

    @Override
    public String toString() {
        return "LaptopEntity{" +
                "storageSize='" + storageSize + '\'' +
                ", price=" + price +
                "} " + super.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        LaptopEntity that = (LaptopEntity) o;
        return Objects.equals(storageSize, that.storageSize) && Objects.equals(price, that.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), storageSize, price);
    }
}