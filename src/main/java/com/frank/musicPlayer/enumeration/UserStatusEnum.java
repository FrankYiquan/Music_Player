package com.frank.musicPlayer.enumeration;

public enum UserStatusEnum {

    ENABLE(0, "Enabled"),
    DISABLE(1, "Disabled");

    private final Integer id;
    private final String description;

    UserStatusEnum(Integer id, String description) {
        this.id = id;
        this.description = description;
    }

    public Integer getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public static UserStatusEnum fromId(Integer id) {
        if (id == null) return null;
        for (UserStatusEnum e : values()) {
            if (e.id.equals(id)) return e;
        }
        throw new IllegalArgumentException("Unknown UserStatusEnum id: " + id);
    }
}
