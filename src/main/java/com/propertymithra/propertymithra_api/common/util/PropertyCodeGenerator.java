package com.propertymithra.propertymithra_api.common.util;

import java.util.UUID;

public final class PropertyCodeGenerator {

    private PropertyCodeGenerator() {
    }

    public static String generate(String district) {
        String prefix;

        if (district == null || district.isBlank()) {
            prefix = "PM-GEN";
        } else if (district.equalsIgnoreCase("visakhapatnam")) {
            prefix = "PM-VSK";
        } else if (district.equalsIgnoreCase("vizianagaram")) {
            prefix = "PM-VZM";
        } else if (district.equalsIgnoreCase("srikakulam")) {
            prefix = "PM-SKM";
        } else {
            prefix = "PM-GEN";
        }

        String suffix = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        return prefix + "-" + suffix;
    }
}
