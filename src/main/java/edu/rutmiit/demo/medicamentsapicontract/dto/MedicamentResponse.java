package edu.rutmiit.demo.medicamentsapicontract.dto;

import java.time.LocalDate;

public class MedicamentResponse {
    private Long id;
    private String name;
    private String mnn;
    private String ptn;
    private String batchSeries;
    private LocalDate expirationDate;
    private ManufacturerResponse manufacturer;


    public MedicamentResponse() {}

    public MedicamentResponse(Long id, String name, String mnn, String ptn,
                              String batchSeries, LocalDate expirationDate,
                              ManufacturerResponse manufacturer) {
        this.id = id;
        this.name = name;
        this.mnn = mnn;
        this.ptn = ptn;
        this.batchSeries = batchSeries;
        this.expirationDate = expirationDate;
        this.manufacturer = manufacturer;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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

    public ManufacturerResponse getManufacturer() { return manufacturer; }
    public void setManufacturer(ManufacturerResponse manufacturer) { this.manufacturer = manufacturer; }
}