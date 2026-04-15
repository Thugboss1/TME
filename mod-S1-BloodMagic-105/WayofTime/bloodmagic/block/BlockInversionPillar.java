// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.properties.IProperty;
import net.minecraftforge.common.property.Properties;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.tile.TileInversionPillar;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.block.enums.EnumSubWillType;
import WayofTime.bloodmagic.block.base.BlockEnum;

public class BlockInversionPillar extends BlockEnum<EnumSubWillType>
{
    public BlockInversionPillar() {
        super(Material.field_151576_e, EnumSubWillType.class);
        this.func_149663_c("bloodmagic.inversionpillar.");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.setHarvestLevel("pickaxe", 2);
    }
    
    public void func_180663_b(final World world, final BlockPos blockPos, final IBlockState blockState) {
        final TileEntity tile = world.func_175625_s(blockPos);
        if (tile instanceof TileInversionPillar) {
            final TileInversionPillar tilePillar = (TileInversionPillar)world.func_175625_s(blockPos);
            tilePillar.removePillarFromMap();
        }
        super.func_180663_b(world, blockPos, blockState);
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return super.func_176221_a(state, world, pos).func_177226_a((IProperty)Properties.StaticProperty, (Comparable)true);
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
            variants.put(i, (Object)("static=false,type=" + this.getTypes()[i]));
        }
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileInversionPillar(((EnumSubWillType)state.func_177229_b((IProperty)this.getProperty())).getType());
    }
    
    @Override
    protected BlockStateContainer createStateContainer() {
        return new BlockStateContainer.Builder((Block)this).add(new IProperty[] { (IProperty)this.getProperty(), (IProperty)Properties.StaticProperty }).add(new IUnlistedProperty[] { Properties.AnimationProperty }).build();
    }
}
