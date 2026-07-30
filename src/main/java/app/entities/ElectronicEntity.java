package app.entities;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.util.Objects;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "product_type", discriminatorType = DiscriminatorType.STRING)
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = LaptopEntity.class, name = "LAPTOP"),
        @JsonSubTypes.Type(value = PhoneEntity.class, name = "PHONE")
})
@DiscriminatorValue("ELECTRONIC")
public abstract class ElectronicEntity extends ProductEntity {

    private String serialNumber;
    private int quantity;

    public ElectronicEntity() {}

    public ElectronicEntity(String serialNumber, int quantity) {
        this.serialNumber = serialNumber;
        this.quantity = quantity;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    @Override
    public void sellItem() {
        if(quantity > 0) {
            quantity--;
            System.out.println("Selling Electronic Item: " + serialNumber);
        } else {
            System.out.println("Item out of stock!");
        }
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "ElectronicEntity{" +
                "serialNumber='" + serialNumber + '\'' +
                ", quantity=" + quantity +
                '}';
    }

    @Override
    public boolean equals(Object o) {

        if (o == null || getClass() != o.getClass()) return false;
        ElectronicEntity that = (ElectronicEntity) o;
        return quantity == that.quantity && Objects.equals(serialNumber, that.serialNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(serialNumber, quantity);
    }
}