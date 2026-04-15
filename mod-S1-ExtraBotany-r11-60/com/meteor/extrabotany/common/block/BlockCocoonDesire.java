// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block;

import net.minecraft.block.state.BlockFaceShape;
import com.meteor.extrabotany.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import java.util.Random;
import com.meteor.extrabotany.common.block.tile.TileCocoonDesire;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockCocoonDesire extends BlockMod implements ILexiconable
{
    private static final AxisAlignedBB AABB;
    
    public BlockCocoonDesire() {
        super(Material.field_151580_n, "cocoondesire");
        this.func_149711_c(3.0f);
        this.func_149752_b(50.0f);
        this.func_149672_a(SoundType.field_185854_g);
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockCocoonDesire.AABB;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return (TileEntity)new TileCocoonDesire();
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final Random rand = new Random();
        final TileCocoonDesire pedestal = (TileCocoonDesire)world.func_175625_s(pos);
        if (pedestal != null && !pedestal.getItem().func_190926_b()) {
            final float f = rand.nextFloat() * 0.8f + 0.1f;
            final float f2 = rand.nextFloat() * 0.8f + 0.1f;
            final float f3 = rand.nextFloat() * 0.8f + 0.1f;
            final EntityItem item = new EntityItem(world, (double)(pos.func_177958_n() + f), (double)(pos.func_177956_o() + f2), (double)(pos.func_177952_p() + f3), pedestal.getItem());
            final float f4 = 0.05f;
            item.field_70159_w = (float)rand.nextGaussian() * f4;
            item.field_70181_x = (float)rand.nextGaussian() * f4 + 0.2f;
            item.field_70179_y = (float)rand.nextGaussian() * f4;
            world.func_72838_d((Entity)item);
        }
        super.func_180663_b(world, pos, state);
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        return handleBlockActivation(world, pos, player, player.func_184586_b(hand));
    }
    
    public static boolean handleBlockActivation(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack heldItem) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null && tile instanceof TileCocoonDesire) {
            final TileCocoonDesire te = (TileCocoonDesire)tile;
            if (!heldItem.func_190926_b() && te.getItem().func_190926_b()) {
                final ItemStack newItem = heldItem.func_77946_l();
                newItem.func_190920_e(1);
                te.setItem(newItem);
                heldItem.func_190918_g(1);
                world.func_184134_a(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.5f, world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat() * 0.2f + 1.0f, false);
                return true;
            }
            if (!te.getItem().func_190926_b() && player.field_71071_by.func_70441_a(te.getItem())) {
                te.setItem(ItemStack.field_190927_a);
                world.func_184134_a(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.5f, world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat() * 0.2f + 1.0f, false);
                return true;
            }
        }
        return false;
    }
    
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.cocoondesire;
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return (side.func_176740_k() == EnumFacing.Axis.Y) ? BlockFaceShape.CENTER_BIG : BlockFaceShape.MIDDLE_POLE_THICK;
    }
    
    static {
        AABB = new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 0.875, 0.8125);
    }
}
