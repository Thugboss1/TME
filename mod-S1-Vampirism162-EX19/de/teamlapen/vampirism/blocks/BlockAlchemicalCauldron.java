// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import de.teamlapen.vampirism.tileentity.TileAlchemicalCauldron;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyInteger;

public class BlockAlchemicalCauldron extends VampirismBlockContainer
{
    public static final String regName = "alchemical_cauldron";
    public static final PropertyInteger LIQUID;
    public static final PropertyBool BURNING;
    private static final AxisAlignedBB BOUNDING_BOX;
    
    public BlockAlchemicalCauldron() {
        super("alchemical_cauldron", Material.field_151573_f);
        this.setHasFacing();
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockAlchemicalCauldron.LIQUID, (Comparable)0).func_177226_a((IProperty)BlockAlchemicalCauldron.FACING, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)BlockAlchemicalCauldron.BURNING, (Comparable)false));
        this.func_149711_c(4.0f);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileAlchemicalCauldron();
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileAlchemicalCauldron t = this.getTile(worldIn, pos);
        if (t != null) {
            state = state.func_177226_a((IProperty)BlockAlchemicalCauldron.LIQUID, (Comparable)(t.isFilled() ? (t.isCooking() ? 2 : 1) : 0)).func_177226_a((IProperty)BlockAlchemicalCauldron.BURNING, (Comparable)t.isBurning());
        }
        return state;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockAlchemicalCauldron.BOUNDING_BOX;
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockAlchemicalCauldron.FACING)).func_176736_b();
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)BlockAlchemicalCauldron.FACING, (Comparable)placer.func_174811_aO().func_176734_d());
    }
    
    public IBlockState func_176203_a(final int meta) {
        final EnumFacing face = EnumFacing.func_176731_b(meta);
        return this.func_176223_P().func_177226_a((IProperty)BlockAlchemicalCauldron.FACING, (Comparable)face);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing faing, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            final TileAlchemicalCauldron tile = this.getTile((IBlockAccess)worldIn, pos);
            if (tile != null && tile.canUse(playerIn)) {
                playerIn.openGui((Object)VampirismMod.instance, 10, worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            }
        }
        return true;
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        super.func_180633_a(worldIn, pos, state, placer, stack);
        final TileAlchemicalCauldron tile = this.getTile((IBlockAccess)worldIn, pos);
        if (tile != null && placer instanceof EntityPlayer) {
            tile.setOwner((EntityPlayer)placer);
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockAlchemicalCauldron.FACING, (IProperty)BlockAlchemicalCauldron.LIQUID, (IProperty)BlockAlchemicalCauldron.BURNING });
    }
    
    @Nullable
    private TileAlchemicalCauldron getTile(final IBlockAccess world, final BlockPos pos) {
        final TileEntity t = world.func_175625_s(pos);
        if (t instanceof TileAlchemicalCauldron) {
            return (TileAlchemicalCauldron)t;
        }
        return null;
    }
    
    static {
        LIQUID = PropertyInteger.func_177719_a("liquid", 0, 2);
        BURNING = PropertyBool.func_177716_a("burning");
        BOUNDING_BOX = new AxisAlignedBB(0.07, 0.0, 0.07, 0.93, 0.87, 0.93);
    }
}
