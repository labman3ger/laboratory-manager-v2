package com.laboratory.laboratory_manager.Data.Entities;

public enum BranchLocations {
    SADAT_CITY(0, "مدينة السادات", "Sadat City"),
    NUBARIA(1, "النوبارية", "Nubaria"),
    DAMANHOUR(2, "دمنهور", "Damanhour");

    private final int id;
    private final String arabicName;
    private final String englishName;

    BranchLocations(int id, String arabicName, String englishName) {
        this.id = id;
        this.arabicName = arabicName;
        this.englishName = englishName;
    }


    public int getId() {
        return id;
    }

    public String getArabicName() {
        return arabicName;
    }

    public String getEnglishName() {
        return englishName;
    }

    // Convert from frontend name (Arabic or English) to enum
    public static BranchLocations fromName(String name) {
        for (BranchLocations branch : values()) {
            if (branch.englishName.equalsIgnoreCase(name) ||
                    branch.arabicName.equals(name)) {
                return branch;
            }
        }
        throw new IllegalArgumentException("Invalid branch name: " + name);
    }

    // Convert from database ID to enum
    public static BranchLocations fromId(int id) {
        for (BranchLocations branch : values()) {
            if (branch.id == id) {
                return branch;
            }
        }
        throw new IllegalArgumentException("Invalid branch ID: " + id);
    }

}
