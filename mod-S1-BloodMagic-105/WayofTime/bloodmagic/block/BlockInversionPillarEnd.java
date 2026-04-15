// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.client.IVariantProvider;
import WayofTime.bloodmagic.block.enums.EnumInversionCap;
import WayofTime.bloodmagic.block.base.BlockEnum;

public class BlockInversionPillarEnd extends BlockEnum<EnumInversionCap> implements IVariantProvider
{
    public BlockInversionPillarEnd() {
        super(Material.field_151576_e, EnumInversionCap.class);
        this.func_149663_c("bloodmagic.inversionpillarend.");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.setHarvestLevel("pickaxe", 2);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176214_u(final IBlockState state) {
        return false;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    @Override
    public void gatherVariants(final Int2ObjectMap<String> variants) {
        for (int i = 0; i < this.getTypes().length; ++i) {
            variants.put(i, (Object)("type=" + this.getTypes()[i]));
        }
    }
}
