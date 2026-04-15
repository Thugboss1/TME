// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nullable;
import thecodex6824.thaumicaugmentation.common.tile.TileStarfieldGlass;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.EnumFacing;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import thecodex6824.thaumicaugmentation.common.block.trait.IRenderableSides;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import thecodex6824.thaumicaugmentation.common.item.block.ItemBlockStarfieldGlass;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IStarfieldGlassType;

public class BlockStarfieldGlass extends BlockFortifiedGlass implements IStarfieldGlassType
{
    public BlockStarfieldGlass() {
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)IStarfieldGlassType.GLASS_TYPE, (Comparable)GlassType.GLASS_RIFT));
    }
    
    @Override
    public ItemBlock createItemBlock() {
        return (ItemBlock)new ItemBlockStarfieldGlass();
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer.Builder((Block)this).add(new IProperty[] { (IProperty)IStarfieldGlassType.GLASS_TYPE }).add(new IUnlistedProperty[] { IRenderableSides.SIDES }).build();
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((GlassType)state.func_177229_b((IProperty)IStarfieldGlassType.GLASS_TYPE)).getMeta();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)IStarfieldGlassType.GLASS_TYPE, (Comparable)GlassType.fromMeta(meta));
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final IExtendedBlockState ext = (IExtendedBlockState)super.getExtendedState(state, world, pos);
        final IBlockState clean = ext.getClean();
        final ImmutableList.Builder<EnumFacing> faces = (ImmutableList.Builder<EnumFacing>)ImmutableList.builder();
        final BlockPos.MutableBlockPos work = new BlockPos.MutableBlockPos();
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            if (state.func_185894_c(world, pos, face)) {
                faces.add((Object)face);
            }
            else {
                for (final EnumFacing otherFace : EnumFacing.field_82609_l) {
                    if (otherFace != face.func_176734_d()) {
                        work.func_189533_g((Vec3i)pos.func_177972_a(otherFace));
                        final IBlockState check = world.func_180495_p((BlockPos)work);
                        if (check == clean && check.func_185894_c(world, (BlockPos)work, face)) {
                            faces.add((Object)face);
                            break;
                        }
                    }
                }
            }
        }
        return (IBlockState)ext.withProperty((IUnlistedProperty)IRenderableSides.SIDES, (Object)faces.build());
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((GlassType)state.func_177229_b((IProperty)IStarfieldGlassType.GLASS_TYPE)).getMeta();
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileStarfieldGlass();
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (tab == TAItems.CREATIVE_TAB || tab == CreativeTabs.field_78027_g) {
            for (final GlassType type : GlassType.values()) {
                items.add((Object)new ItemStack((Block)this, 1, type.getMeta()));
            }
        }
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
    }
}
