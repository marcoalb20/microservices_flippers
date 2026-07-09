package com.flippers.user_service.model;

public class PromoModel {

    private ClassModel classModel;

    private Integer idPromo;

    private String titlePromo;

    private String descriptionPromo;

    private Double discountPercent;

    public PromoModel() {
    }

    public PromoModel(String titlePromo, String descriptionPromo, Double discountPercent,
            ClassModel classModel) {
        this.titlePromo = titlePromo;
        this.descriptionPromo = descriptionPromo;
        this.discountPercent = discountPercent;
        this.classModel = classModel;
    }

    public Integer getIdPromo() {
        return idPromo;
    }

    public void setIdPromo(Integer idPromo) {
        this.idPromo = idPromo;
    }

    public String getTitlePromo() {
        return titlePromo;
    }

    public void setTitlePromo(String titlePromo) {
        this.titlePromo = titlePromo;
    }

    public String getDescriptionPromo() {
        return descriptionPromo;
    }

    public void setDescriptionPromo(String descriptionPromo) {
        this.descriptionPromo = descriptionPromo;
    }

    public Double getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(Double discountPercent) {
        this.discountPercent = discountPercent;
    }

    public ClassModel getClassModel() {
        return classModel;
    }

    public void setClassModel(ClassModel classModel) {
        this.classModel = classModel;
    }

}