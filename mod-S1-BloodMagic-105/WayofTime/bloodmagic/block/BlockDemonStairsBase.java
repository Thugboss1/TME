// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.block.SoundType;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.block.base.BlockEnumStairs;
import net.minecraft.util.IStringSerializable;

public class BlockDemonStairsBase<E extends Enum<E> & IStringSerializable> extends BlockEnumStairs<E>
{
    public BlockDemonStairsBase(final String baseName, final Material materialIn, final Class<E> enumClass) {
        super(materialIn, enumClass);
        this.func_149663_c("bloodmagic." + baseName + ".");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.setHarvestLevel("pickaxe", 2);
    }
    
    @Override
    public void gatherVariants(final Int2ObjectMap<String> variants) {
        for (int i = 0; i < this.getTypes().length; ++i) {
            variants.put(i, (Object)("facing=south,half=bottom,shape=straight,type=" + this.getTypes()[i]));
        }
    }
}
