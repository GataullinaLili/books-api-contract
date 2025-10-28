package edu.rutmiit.demo.medicamentsapicontract.dto;

import java.time.LocalDate;

public class UpdateMedicamentRequest {
        private String name;
        private String mnn;
        private String ptn;
        private String batchSeries;
        private LocalDate expirationDate;
        private Long manufacturerId;

        // constructors, getters, setters
        public UpdateMedicamentRequest() {}

        // Getters and setters...
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getMnn() { return mnn; }
        public void setMnn(String mnn) { this.mnn = mnn; }

        public String getPtn() { return ptn; }
        public void setPtn(String ptn) { this.ptn = ptn; }

        public String getBatchSeries() { return batchSeries; }
        public void setBatchSeries(String batchSeries) { this.batchSeries = batchSeries; }

        public LocalDate getExpirationDate() { return expirationDate; }
        public void setExpirationDate(LocalDate expirationDate) { this.expirationDate = expirationDate; }

        public Long getManufacturerId() { return manufacturerId; }
        public void setManufacturerId(Long manufacturerId) { this.manufacturerId = manufacturerId; }
}