// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;

public class MaterialIC2TNT extends Material
{
    public static Material instance;
    
    public MaterialIC2TNT() {
        super(MapColor.field_151656_f);
        this.func_85158_p();
        this.func_76226_g();
    }
    
    public boolean func_76218_k() {
        return false;
    }
    
    static {
        MaterialIC2TNT.instance = new MaterialIC2TNT();
    }
}
