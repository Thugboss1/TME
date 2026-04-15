// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked;

import alexiil.mc.mod.load.render.MinecraftDisplayerRenderer;
import net.minecraft.util.ResourceLocation;

public abstract class BakedConfigurable
{
    private ResourceLocation origin;
    private String rawText;
    
    public BakedConfigurable() {
        this.origin = null;
    }
    
    public ResourceLocation getOrigin() {
        return this.origin;
    }
    
    public String getRawText() {
        return this.rawText;
    }
    
    public final void setOrigin(final ResourceLocation location, final String src) {
        if (location != null) {
            this.origin = location;
        }
        if (src != null) {
            this.rawText = src;
        }
    }
    
    protected void throwError(final Throwable cause) throws Error {
        throw this.reportError(cause);
    }
    
    protected Error reportError(final Throwable cause) {
        if (cause == null) {
            throw new Error(this.origin + " failed, but did not provide a cause!\n" + this.rawText);
        }
        return new Error(this.origin + " failed!\n" + this.rawText, cause);
    }
    
    public void preLoad(final MinecraftDisplayerRenderer renderer) {
    }
}
