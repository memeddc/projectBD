package com.example.projectbd.beans;

public class AddObjectDetail {
    private BeverageObject beverage;
    private SizeObject size;
    private AddsonObject addOn;
    private PromoObject promo;
    private int id;
    private int jumlah;
    private SizeAddOnObject sizeAddOn;
    private String customerName;
    private String notes;
    private double priceAfterDiscount;
    private double besarPotongan;
    private Integer promoId;

    public AddObjectDetail(int id, BeverageObject beverage, SizeObject size, AddsonObject addOn, int jumlah, String notes, PromoObject promo, double priceAfterDiscount, SizeAddOnObject sizeAddOn, double besarPotongan, Integer promoId) {
        this.id = id;
        this.beverage = beverage;
        this.size = size;
        this.addOn = addOn;
        this.promo = promo;
        this.jumlah = jumlah;
        this.sizeAddOn = sizeAddOn;
        this.notes = notes;
        this.priceAfterDiscount = priceAfterDiscount;
        this.besarPotongan = besarPotongan;
        this.promoId = promoId;
    }

    public AddObjectDetail(BeverageObject beverage, SizeObject size, AddsonObject addOn, int jumlah, String notes, PromoObject promo, double priceAfterDiscount, SizeAddOnObject sizeAddOn, double besarPotongan, Integer promoId) {
        this(-1, beverage, size, addOn, jumlah, notes, promo, priceAfterDiscount, sizeAddOn, besarPotongan, promoId);
    }

    public Integer getPromoId() {
        return promoId;
    }

    public void setPromoId(Integer promoId) {
        this.promoId = promoId;
    }

    public double getBesarPotongan() {
        return besarPotongan;
    }

    public void setBesarPotongan(double besarPotongan) {
        this.besarPotongan = besarPotongan;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public BeverageObject getBeverage() {
        return beverage;
    }

    public void setBeverage(BeverageObject beverage) {
        this.beverage = beverage;
    }

    public SizeObject getSize() {
        return size;
    }

    public void setSize(SizeObject size) {
        this.size = size;
    }

    public AddsonObject getAddOn() {
        return addOn;
    }

    public void setAddOn(AddsonObject addOn) {
        this.addOn = addOn;
    }

    public PromoObject getPromo() {
        return promo;
    }

    public void setPromo(PromoObject promo) {
        this.promo = promo;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public SizeAddOnObject getSizeAddOn() {
        return sizeAddOn;
    }

    public void setSizeAddOn(SizeAddOnObject sizeAddOn) {
        this.sizeAddOn = sizeAddOn;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getPriceAfterDiscount() {
        return priceAfterDiscount;
    }

    public void setPriceAfterDiscount(double priceAfterDiscount) {
        this.priceAfterDiscount = priceAfterDiscount;
    }

    public double getPrice() {
        return beverage != null ? beverage.getPrice()*jumlah : 0.0;
    }
}
