package edu.rutmiit.demo.medicamentsapicontract.dto;

import java.math.BigDecimal;

public class ManufacturerRequest {
        private String name;
        private String country;
        private BigDecimal price;

        public ManufacturerRequest() {}

        public ManufacturerRequest(String name, String country, BigDecimal price) {
                this.name = name;
                this.country = country;
                this.price = price;
        }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }

        public BigDecimal getPrice() { return price; }
        public void setPrice(BigDecimal price) { this.price = price; }
}