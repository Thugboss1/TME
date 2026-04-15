// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.interfaces;

import net.minecraft.client.renderer.GlStateManager;

public class InterfaceInstance
{
    protected Interface inter;
    
    public InterfaceInstance(final Interface inter) {
        this.inter = inter;
    }
    
    public void render(final int width, final int height, final double scale, final float partial) {
        GlStateManager.func_179141_d();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
    }
    
    public int getW(final double scale) {
        return this.inter.getW(scale);
    }
    
    public int getH(final double scale) {
        return this.inter.getH(scale);
    }
    
    public int getWC(final double scale) {
        return this.inter.getWC(scale);
    }
    
    public int getHC(final double scale) {
        return this.inter.getHC(scale);
    }
    
    public int getW0(final double scale) {
        return this.inter.getW0(scale);
    }
    
    public int getH0(final double scale) {
        return this.inter.getH0(scale);
    }
    
    public int getSize(final double scale) {
        return this.inter.getSize();
    }
    
    public void cleanup() {
    }
}
