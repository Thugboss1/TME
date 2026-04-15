// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import net.minecraft.block.BlockDirt;
import net.minecraft.init.Blocks;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.item.Item;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.IPlantable;
import java.util.Iterator;
import net.minecraft.block.material.Material;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.util.block.VariantPagingHelper;
import net.minecraft.block.BlockFarmland;

public class BlockBOPFarmland extends BlockFarmland implements IBOPBlock
{
    public static VariantPagingHelper<BlockBOPFarmland, BlockBOPDirt.BOPDirtType> paging;
    private static IProperty currentVariantProperty;
    public IProperty variantProperty;
    
    public static void createAllPages() {
        for (int numPages = BlockBOPFarmland.paging.getNumPages(), i = 0; i < numPages; ++i) {
            BlockBOPFarmland.currentVariantProperty = (IProperty)BlockBOPFarmland.paging.getVariantProperty(i);
            BlockBOPFarmland.paging.addBlock(i, new BlockBOPFarmland());
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        this.variantProperty = BlockBOPFarmland.currentVariantProperty;
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBOPFarmland.field_176531_a, this.variantProperty });
    }
    
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPBlock.class;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[] { this.variantProperty };
    }
    
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    public String getStateName(final IBlockState state) {
        return ((BlockBOPDirt.BOPDirtType)state.func_177229_b(this.variantProperty)).func_176610_l() + "_farmland";
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return null;
    }
    
    public BlockBOPFarmland() {
        this.func_149675_a(true);
        this.func_149713_g(255);
        this.field_149783_u = true;
        this.func_149711_c(0.6f);
        this.setHarvestLevel("shovel", 0);
        this.func_149672_a(SoundType.field_185849_b);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPFarmland.field_176531_a, (Comparable)0));
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a(this.variantProperty, (Comparable)BlockBOPFarmland.paging.getVariant(this, meta & 0x1)).func_177226_a((IProperty)BlockBOPFarmland.field_176531_a, (Comparable)(meta >> 1));
    }
    
    public int func_176201_c(final IBlockState state) {
        final BlockBOPDirt.BOPDirtType dirt = (BlockBOPDirt.BOPDirtType)state.func_177229_b(this.variantProperty);
        int meta = BlockBOPFarmland.paging.getIndex(dirt);
        meta |= (int)state.func_177229_b((IProperty)BlockBOPFarmland.field_176531_a) << 1;
        return meta;
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random random) {
        final int i = (int)state.func_177229_b((IProperty)BlockBOPFarmland.field_176531_a);
        if (!this.hasWater(world, pos) && !world.func_175727_C(pos.func_177984_a())) {
            if (i > 0) {
                world.func_180501_a(pos, state.func_177226_a((IProperty)BlockBOPFarmland.field_176531_a, (Comparable)(i - 1)), 2);
            }
            else if (!this.hasCrops(world, pos)) {
                world.func_175656_a(pos, this.getDirtBlockState(world.func_180495_p(pos)));
            }
        }
        else if (i < 7) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)BlockBOPFarmland.field_176531_a, (Comparable)7), 2);
        }
    }
    
    private boolean hasWater(final World world, final BlockPos pos) {
        for (final BlockPos.MutableBlockPos mutableblockpos : BlockPos.func_177975_b(pos.func_177982_a(-4, 0, -4), pos.func_177982_a(4, 1, 4))) {
            if (world.func_180495_p((BlockPos)mutableblockpos).func_185904_a() == Material.field_151586_h) {
                return true;
            }
        }
        return false;
    }
    
    private boolean hasCrops(final World world, final BlockPos pos) {
        final Block block = world.func_180495_p(pos.func_177984_a()).func_177230_c();
        return block instanceof IPlantable && this.canSustainPlant(world.func_180495_p(pos.func_177984_a()), (IBlockAccess)world, pos, EnumFacing.UP, (IPlantable)block);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block neighborBlock, final BlockPos neighborPos) {
        if (world.func_180495_p(pos.func_177984_a()).func_185904_a().func_76220_a()) {
            world.func_175656_a(pos, this.getDirtBlockState(world.func_180495_p(pos)));
        }
    }
    
    public void func_180658_a(final World world, final BlockPos pos, final Entity entity, final float fallDistance) {
        if (entity instanceof EntityLivingBase && !world.field_72995_K && world.field_73012_v.nextFloat() < fallDistance - 0.5f) {
            if (!(entity instanceof EntityPlayer) && !world.func_82736_K().func_82766_b("mobGriefing")) {
                return;
            }
            world.func_175656_a(pos, this.getDirtBlockState(world.func_180495_p(pos)));
        }
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Item.func_150898_a(BOPBlocks.dirt);
    }
    
    public int func_180651_a(final IBlockState state) {
        return BOPBlocks.dirt.func_176201_c(this.getDirtBlockState(state));
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack(BOPBlocks.dirt, 1, BOPBlocks.dirt.func_176201_c(this.getDirtBlockState(world.func_180495_p(pos))));
    }
    
    public boolean canSustainPlant(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing direction, final IPlantable plantable) {
        final EnumPlantType plantType = plantable.getPlantType(world, pos.func_177984_a());
        return plantType == EnumPlantType.Crop || plantType == EnumPlantType.Plains || super.canSustainPlant(state, world, pos, direction, plantable);
    }
    
    public IBlockState getDirtBlockState(final IBlockState state) {
        switch ((BlockBOPDirt.BOPDirtType)state.func_177229_b(this.variantProperty)) {
            case LOAMY: {
                return BOPBlocks.dirt.func_176223_P().func_177226_a((IProperty)BlockBOPDirt.VARIANT, (Comparable)BlockBOPDirt.BOPDirtType.LOAMY);
            }
            case SANDY: {
                return BOPBlocks.dirt.func_176223_P().func_177226_a((IProperty)BlockBOPDirt.VARIANT, (Comparable)BlockBOPDirt.BOPDirtType.SANDY);
            }
            case SILTY: {
                return BOPBlocks.dirt.func_176223_P().func_177226_a((IProperty)BlockBOPDirt.VARIANT, (Comparable)BlockBOPDirt.BOPDirtType.SILTY);
            }
            default: {
                return Blocks.field_150346_d.func_176203_a(BlockDirt.DirtType.DIRT.func_176925_a());
            }
        }
    }
    
    static {
        BlockBOPFarmland.paging = new VariantPagingHelper<BlockBOPFarmland, BlockBOPDirt.BOPDirtType>(2, BlockBOPDirt.BOPDirtType.class);
    }
}
