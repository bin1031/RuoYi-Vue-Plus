package org.dromara.md.h5.api.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;


@Getter
@AllArgsConstructor
public enum ProjectStatus {
    Draft(1),
    Published(2);
    private final int value;

    public static ProjectStatus valueOf(int value) {
        for (ProjectStatus status : values()) {
            if (status.value == value) {
                return status;
            }
        }
        return null;
    }

    public static String getName(int value) {
        for (ProjectStatus status : values()) {
            if (status.value == value) {
                return status.name();
            }
        }
        return null;
    }
}
