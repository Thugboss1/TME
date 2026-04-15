// 
// Decompiled by Procyon v0.6.0
// 

package appeng.helpers;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;

public class AEGlassMaterial extends Material
{
    public static final AEGlassMaterial INSTANCE;
    
    public AEGlassMaterial(final MapColor color) {
        super(color);
    }
    
    public boolean func_76220_a() {
        return false;
    }
    
    public boolean func_76218_k() {
        return false;
    }
    
    static {
        INSTANCE = new AEGlassMaterial(MapColor.field_151660_b);
    }
}
