// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import net.minecraft.block.SoundType;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.client.IVariantProvider;
import WayofTime.bloodmagic.block.base.BlockEnum;
import net.minecraft.util.IStringSerializable;

public class BlockDemonBase<E extends Enum<E> & IStringSerializable> extends BlockEnum<E> implements IVariantProvider
{
    public BlockDemonBase(final String baseName, final Class<E> enumClass) {
        super(Material.field_151576_e, enumClass);
        this.func_149663_c("bloodmagic." + baseName + ".");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.setHarvestLevel("pickaxe", 2);
    }
}
