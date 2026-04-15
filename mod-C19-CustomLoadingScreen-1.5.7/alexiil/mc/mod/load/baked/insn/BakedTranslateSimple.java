// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.insn;

import org.lwjgl.opengl.GL11;

public class BakedTranslateSimple extends BakedInsn
{
    private final double x;
    private final double y;
    private final double z;
    
    public BakedTranslateSimple(final double x, final double y, final double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    @Override
    public void render() {
        GL11.glTranslated(this.x, this.y, this.z);
    }
}
