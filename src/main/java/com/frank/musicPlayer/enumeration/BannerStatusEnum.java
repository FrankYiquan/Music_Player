package com.frank.musicPlayer.enumeration;

public enum BannerStatusEnum {

    ENABLE(0, "enabled"),
    DISABLE(1, "disabled");

    private final Integer id;
    private final String description;

    BannerStatusEnum(Integer id, String description) {
        this.id = id;
        this.description = description;
    }

    public Integer getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public static BannerStatusEnum fromId(Integer id) {
        if (id == null) return null;
        for (BannerStatusEnum e : BannerStatusEnum.values()) {
            if (e.id.equals(id)) return e;
        }
        throw new IllegalArgumentException("Unknown BannerStatusEnum id: " + id);
    }
}
