// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.blocks;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;

public class MaterialCocoon extends Material
{
    public static final Material INSTANCE;
    
    private MaterialCocoon() {
        super(MapColor.field_151659_e);
        this.func_76221_f();
        this.func_76226_g();
    }
    
    static {
        INSTANCE = new MaterialCocoon();
    }
}
