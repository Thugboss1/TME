// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import net.minecraft.block.SoundType;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.block.enums.EnumSubWillType;
import WayofTime.bloodmagic.block.base.BlockEnum;

public class BlockDemonLight extends BlockEnum<EnumSubWillType>
{
    public BlockDemonLight() {
        super(Material.field_151576_e, EnumSubWillType.class);
        this.func_149663_c("bloodmagic.demonlight.");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.setHarvestLevel("pickaxe", 2);
        this.func_149715_a(1.0f);
    }
}
