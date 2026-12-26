package com.skniro.skniro_furniture.client.compat;

import java.lang.reflect.Method;

public final class IrisCompat {
    private static final boolean IRIS_CHECKED;
    private static final Object IRIS_API;
    private static final Method IS_SHADER_PACK_IN_USE;

    static {
        Object api = null;
        Method inUse = null;
        try {
            Class<?> irisApiClass = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
            Method getInstance = irisApiClass.getMethod("getInstance");
            api = getInstance.invoke(null);
            if (api != null) {
                inUse = irisApiClass.getMethod("isShaderPackInUse");
            }
        } catch (Throwable ignored) {
        }
        IRIS_CHECKED = true;
        IRIS_API = api;
        IS_SHADER_PACK_IN_USE = inUse;
    }

    private IrisCompat() {
    }

    public static boolean isShaderPackInUse() {
        if (!IRIS_CHECKED || IRIS_API == null || IS_SHADER_PACK_IN_USE == null) {
            return false;
        }
        try {
            return (Boolean) IS_SHADER_PACK_IN_USE.invoke(IRIS_API);
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static boolean isRenderingShadowPass() {
        if (!isShaderPackInUse()) {
            return false;
        }
        try {
            Class<?> shadowStateClass = Class.forName("net.irisshaders.iris.shadows.ShadowRenderer");
            return shadowStateClass.getField("ACTIVE").getBoolean(null);
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static void runWithoutIrisOverrides(Runnable action) {
        action.run();
    }
}
