// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.block.SoundType;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.block.base.BlockEnumPillarCap;
import net.minecraft.util.IStringSerializable;

public class BlockDemonPillarCapBase<E extends Enum<E> & IStringSerializable> extends BlockEnumPillarCap<E>
{
    public BlockDemonPillarCapBase(final String baseName, final Material materialIn, final Class<E> enumClass) {
        super(materialIn, enumClass);
        this.func_149663_c("bloodmagic." + baseName + ".");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.setHarvestLevel("pickaxe", 2);
    }
    
    @Override
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        for (int i = 0; i < EnumFacing.values().length; ++i) {
            for (int j = 0; j < this.getTypes().length; ++j) {
                variants.put(i * 2 + j, (Object)("facing=" + EnumFacing.values()[i] + ",type=" + this.getTypes()[j]));
            }
        }
    }
}
