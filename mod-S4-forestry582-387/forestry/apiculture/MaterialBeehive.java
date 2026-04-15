// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;

public class MaterialBeehive extends Material
{
    public MaterialBeehive(final boolean noHarvest) {
        super(MapColor.field_151665_m);
        if (noHarvest) {
            this.func_76221_f();
        }
        this.func_76225_o();
    }
}
