package com.mr208.ExpandedArmory.Util;

import net.minecraft.item.Item;
import org.jetbrains.annotations.Nullable;

public final class AccessHelper {

    private AccessHelper() {
        throw new UnsupportedOperationException();
    }

    /**
     * Returns the searched {@link Class} or {@code null} if not found.
     *
     * @param classes A list of fully-qualified class names to search for.
     * @return The searched {@link Class} - the first one that matched, or {@code null}.
     */
    @Nullable
    public static Class<?> getClass(String... classes) {
        for (String c : classes) {
            try {
                return Class.forName(c);
            } catch (Throwable ignored) {
            }
        }
        return null;
    }

    /**
     * Returns the searched {@link Item.ToolMaterial} or {@code null} if not found.
     *
     * @param materials A list of material names to search for.
     * @return The searched {@link Item.ToolMaterial} - the first one that matched, or {@code null}.
     */
    @Nullable
    public static Item.ToolMaterial getMaterialSafely(String... materials) {
        for (String m : materials) {
            try {
                return Item.ToolMaterial.valueOf(m);
            } catch (Throwable ignored) {
            }
        }
        return null;
    }

}
