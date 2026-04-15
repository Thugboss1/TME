// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.insn;

import org.lwjgl.opengl.GL11;

public class BakedColourSimple extends BakedInsn
{
    private final float a;
    private final float r;
    private final float g;
    private final float b;
    
    public BakedColourSimple(final float a, final float r, final float g, final float b) {
        this.a = a;
        this.r = r;
        this.g = g;
        this.b = b;
    }
    
    @Override
    public void render() {
        GL11.glColor4f(this.r, this.g, this.b, this.a);
    }
}
