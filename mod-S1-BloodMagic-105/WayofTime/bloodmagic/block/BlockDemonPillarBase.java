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
import WayofTime.bloodmagic.block.base.BlockEnumPillar;
import net.minecraft.util.IStringSerializable;

public class BlockDemonPillarBase<E extends Enum<E> & IStringSerializable> extends BlockEnumPillar<E>
{
    public BlockDemonPillarBase(final String baseName, final Material materialIn, final Class<E> enumClass) {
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
        final EnumFacing.Axis[] axis = { EnumFacing.Axis.Y, EnumFacing.Axis.X, EnumFacing.Axis.Z };
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < this.getTypes().length; ++j) {
                variants.put(i * 5 + j, (Object)("axis=" + axis[i] + ",type=" + this.getTypes()[j]));
            }
        }
    }
}
