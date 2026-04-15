// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.integration.optifine;

import java.lang.reflect.Field;
import li.cil.scannable.common.Scannable;
import java.nio.IntBuffer;
import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;

public enum ProxyOptiFine
{
    INSTANCE;
    
    private IntSupplier getDepthTexture;
    private BooleanSupplier isShaderPackLoaded;
    
    private ProxyOptiFine() {
        try {
            final Class<?> clazz = Class.forName("net.optifine.shaders.Shaders");
            final Field depthTexturesField = clazz.getDeclaredField("dfbDepthTextures");
            depthTexturesField.setAccessible(true);
            final IntBuffer depthTextures = (IntBuffer)depthTexturesField.get(null);
            this.getDepthTexture = (() -> depthTextures.get(0));
            final Field field = clazz.getDeclaredField("shaderPackLoaded");
            field.setAccessible(true);
            this.isShaderPackLoaded = (() -> {
                try {
                    return field.getBoolean(null);
                }
                catch (final IllegalAccessException e3) {
                    Scannable.getLog().warn("Failed reading field indicating whether shaders are enabled. Shader mod integration disabled.");
                    this.getDepthTexture = null;
                    this.isShaderPackLoaded = null;
                    return false;
                }
            });
            Scannable.getLog().info("Successfully integrated with shader mod.");
        }
        catch (final ClassNotFoundException e) {
            Scannable.getLog().info("No shader mod found, we'll do our own hacks to inject a depth texture when needed.");
        }
        catch (final IllegalAccessException | NoSuchFieldException e2) {
            Scannable.getLog().warn("Failed integrating with shader mod. Ignoring.");
        }
    }
    
    public boolean isShaderPackLoaded() {
        return this.isShaderPackLoaded != null && this.isShaderPackLoaded.getAsBoolean();
    }
    
    public int getDepthTexture() {
        return (this.getDepthTexture != null) ? this.getDepthTexture.getAsInt() : 0;
    }
}
