package com.skniro.skniro_furniture.client.compat;

import com.mojang.blaze3d.pipeline.PipelineCache;
import com.mojang.blaze3d.systems.RenderSystem;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * Optional runtime bridge for Iris shader pipelines using reflection so the mod has no
 * compile-time dependency on Iris.
 */
public final class IrisCompat {
    private static volatile boolean initialized = false;

    @Nullable
    private static Object irisApiInstance;
    @Nullable
    private static Method isShaderPackInUseMethod;
    @Nullable
    private static Method isRenderingShadowPassMethod;

    @Nullable
    private static Field immediateIsRenderingLevelField;
    @Nullable
    private static Field immediateExtendedFormatField;

    private IrisCompat() {
    }

    private static void ensureInitialized() {
        if (initialized) {
            return;
        }
        synchronized (IrisCompat.class) {
            if (initialized) {
                return;
            }
            try {
                Class<?> irisApiClass = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
                Method getInstance = irisApiClass.getMethod("getInstance");
                irisApiInstance = getInstance.invoke(null);
                isShaderPackInUseMethod = irisApiClass.getMethod("isShaderPackInUse");
                isRenderingShadowPassMethod = irisApiClass.getMethod("isRenderingShadowPass");
            } catch (Throwable ignored) {
                irisApiInstance = null;
                isShaderPackInUseMethod = null;
                isRenderingShadowPassMethod = null;
            }

            try {
                Class<?> immediateStateClass = Class.forName("net.irisshaders.iris.vertices.ImmediateState");
                immediateIsRenderingLevelField = findBooleanField(immediateStateClass, "isRenderingLevel");
                immediateExtendedFormatField = findBooleanField(immediateStateClass, "renderWithExtendedVertexFormat");
            } catch (Throwable ignored) {
                immediateIsRenderingLevelField = null;
                immediateExtendedFormatField = null;
            }

            initialized = true;
        }
    }

    @Nullable
    private static Field findBooleanField(Class<?> owner, String name) {
        try {
            Field field = owner.getField(name);
            return field.getType() == boolean.class ? field : null;
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static boolean getBooleanField(@Nullable Field field) {
        if (field == null) {
            return false;
        }
        try {
            return field.getBoolean(null);
        } catch (IllegalAccessException ignored) {
            return false;
        }
    }

    private static void setBooleanField(@Nullable Field field, boolean value) {
        if (field == null) {
            return;
        }
        try {
            field.setBoolean(null, value);
        } catch (IllegalAccessException ignored) {
        }
    }

    public static boolean isShaderPackInUse() {
        ensureInitialized();
        if (irisApiInstance == null || isShaderPackInUseMethod == null) {
            return false;
        }
        try {
            return (boolean) isShaderPackInUseMethod.invoke(irisApiInstance);
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static boolean isRenderingShadowPass() {
        ensureInitialized();
        if (irisApiInstance == null || isRenderingShadowPassMethod == null) {
            return false;
        }
        try {
            return (boolean) isRenderingShadowPassMethod.invoke(irisApiInstance);
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static void runWithoutIrisOverrides(Runnable action) {
        ensureInitialized();
        boolean prevRenderSystemLevel = RenderSystem.isRenderingLevel;
        PipelineCache prevPipelineCache = RenderSystem.setCurrentPipelineCache(null);
        boolean prevImmediateLevel = getBooleanField(immediateIsRenderingLevelField);
        boolean prevExtendedFormat = getBooleanField(immediateExtendedFormatField);

        try {
            RenderSystem.isRenderingLevel = false;
            setBooleanField(immediateIsRenderingLevelField, false);
            setBooleanField(immediateExtendedFormatField, false);
            action.run();
        } finally {
            setBooleanField(immediateExtendedFormatField, prevExtendedFormat);
            setBooleanField(immediateIsRenderingLevelField, prevImmediateLevel);
            RenderSystem.setCurrentPipelineCache(prevPipelineCache);
            RenderSystem.isRenderingLevel = prevRenderSystemLevel;
        }
    }
}
