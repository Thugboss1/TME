// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.render.radar.resource;

import java.util.Iterator;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.Render;
import java.lang.reflect.Method;
import java.util.ArrayList;
import com.google.gson.annotations.Expose;
import java.util.HashMap;
import net.minecraft.util.ResourceLocation;

public class EntityIconDefinition
{
    public static final ResourceLocation MODEL_TYPE;
    public static final ResourceLocation DOT_TYPE;
    @Expose
    private HashMap<String, String> variants;
    @Expose
    private ArrayList<EntityIconModelConfig> modelConfigs;
    private HashMap<String, ResourceLocation> variantTypes;
    private HashMap<String, EntityIconModelConfig> variantModelConfigs;
    @Expose
    private String variantIdBuilderMethod;
    private Method variantIdBuilderMethodReflect;
    @Expose
    private String variantIdMethod;
    private Method variantIdMethodReflect;
    
    public ResourceLocation getVariantType(final String variantId) {
        if (this.variantTypes == null) {
            return EntityIconDefinition.MODEL_TYPE;
        }
        return this.variantTypes.get(variantId);
    }
    
    public EntityIconModelConfig getModelConfig(final String variantId) {
        if (this.variantModelConfigs == null) {
            return null;
        }
        return this.variantModelConfigs.get(variantId);
    }
    
    public void onConstruct(final ResourceLocation entityId) {
        if (this.variantIdBuilderMethod != null) {
            this.variantIdBuilderMethodReflect = this.convertStringToMethod(this.variantIdBuilderMethod, entityId.toString(), "variant ID builder", Void.TYPE, StringBuilder.class, Render.class, Entity.class);
        }
        if (this.variantIdMethod != null) {
            this.variantIdMethodReflect = this.convertStringToMethod(this.variantIdMethod, entityId.toString(), "variant ID", String.class, Render.class, Entity.class);
        }
        if (this.variants == null) {
            this.variants = new HashMap<String, String>();
        }
        if (this.variants.get("default") == null) {
            this.variants.put("default", "model");
        }
        for (final Map.Entry<String, String> entry : this.variants.entrySet()) {
            final String value = entry.getValue();
            ResourceLocation type;
            if (!value.equals("model")) {
                final String[] valueSplit = value.split(":");
                final String iconType = valueSplit[0];
                if (iconType.equals("sprite")) {
                    if (valueSplit.length != 2) {
                        System.out.println("Skipping invalid icon type: " + value + " for " + entityId);
                        continue;
                    }
                    type = new ResourceLocation("xaerominimap", "entity/icon/sprite/" + valueSplit[1]);
                }
                else if (iconType.equals("dot")) {
                    if (valueSplit.length != 1) {
                        System.out.println("Skipping invalid icon type: " + value + " for " + entityId);
                        continue;
                    }
                    type = EntityIconDefinition.DOT_TYPE;
                }
                else {
                    if (!iconType.equals("model")) {
                        System.out.println("Skipping invalid icon type: " + value + " for " + entityId);
                        continue;
                    }
                    if (valueSplit.length != 2) {
                        System.out.println("Skipping invalid icon type: " + value + " for " + entityId);
                        continue;
                    }
                    type = EntityIconDefinition.MODEL_TYPE;
                    int configIndex = 0;
                    try {
                        configIndex = Integer.parseInt(valueSplit[1]);
                    }
                    catch (final NumberFormatException nfe) {
                        nfe.printStackTrace();
                    }
                    final EntityIconModelConfig referencedModelConfig = (this.modelConfigs != null && configIndex >= 0 && configIndex < this.modelConfigs.size()) ? this.modelConfigs.get(configIndex) : null;
                    if (referencedModelConfig == null) {
                        System.out.println("Specified model config is not defined: " + value + " for " + entityId);
                    }
                    else {
                        if (this.variantModelConfigs == null) {
                            this.variantModelConfigs = new HashMap<String, EntityIconModelConfig>();
                        }
                        this.variantModelConfigs.put(entry.getKey(), referencedModelConfig);
                    }
                }
            }
            else {
                type = EntityIconDefinition.MODEL_TYPE;
            }
            if (this.variantTypes == null) {
                this.variantTypes = new HashMap<String, ResourceLocation>();
            }
            this.variantTypes.put(entry.getKey(), type);
        }
    }
    
    public String getVariantIdBuilderMethodString() {
        return this.variantIdBuilderMethod;
    }
    
    public Method getVariantIdBuilderMethod() {
        return this.variantIdBuilderMethodReflect;
    }
    
    public void setVariantIdBuilderMethod(final Method variantIdBuilderMethodReflect) {
        this.variantIdBuilderMethodReflect = variantIdBuilderMethodReflect;
    }
    
    private Method convertStringToMethod(final String methodPath, final String entityId, final String methodDisplayName, final Class<?> returnType, final Class<?>... parameterTypes) {
        Method result = null;
        if (methodPath != null) {
            final int lastDot = methodPath.lastIndexOf(46);
            final String classPath = methodPath.substring(0, lastDot);
            final String methodName = methodPath.substring(lastDot + 1);
            try {
                final Class<?> c = Class.forName(classPath);
                result = c.getDeclaredMethod(methodName, parameterTypes);
                if (result.getReturnType() != returnType) {
                    System.out.println(String.format("The return type of the %s method for %s is not %s. Can't use it.", methodDisplayName, entityId, returnType));
                    result = null;
                }
            }
            catch (final Exception e) {
                System.out.println(String.format("Could not find %s method %s defined for %s", methodDisplayName, this.variantIdBuilderMethod, entityId));
                e.printStackTrace();
            }
        }
        return result;
    }
    
    public String getOldVariantIdMethodString() {
        return this.variantIdMethod;
    }
    
    public Method getOldVariantIdMethod() {
        return this.variantIdMethodReflect;
    }
    
    public void setOldVariantIdMethod(final Method variantIdMethodReflect) {
        this.variantIdMethodReflect = variantIdMethodReflect;
    }
    
    static {
        MODEL_TYPE = new ResourceLocation("xaerominimap", "entity/icon/model");
        DOT_TYPE = new ResourceLocation("xaerominimap", "entity/icon/dot");
    }
}
