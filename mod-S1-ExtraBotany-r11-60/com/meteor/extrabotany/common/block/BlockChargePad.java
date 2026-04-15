// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block;

import com.meteor.extrabotany.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import vazkii.botania.api.mana.IManaItem;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import com.meteor.extrabotany.common.block.tile.TileChargePad;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockChargePad extends BlockMod implements ILexiconable
{
    public BlockChargePad() {
        super(Material.field_151573_f, "chargepad");
        this.func_149711_c(3.0f);
        this.func_149752_b(15.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final Random rand = new Random();
        final TileChargePad pad = (TileChargePad)world.func_175625_s(pos);
        if (pad != null && !pad.getItem().func_190926_b()) {
            final float f = rand.nextFloat() * 0.8f + 0.1f;
            final float f2 = rand.nextFloat() * 0.8f + 0.1f;
            final float f3 = rand.nextFloat() * 0.8f + 0.1f;
            final EntityItem item = new EntityItem(world, (double)(pos.func_177958_n() + f), (double)(pos.func_177956_o() + f2), (double)(pos.func_177952_p() + f3), pad.getItem());
            final float f4 = 0.05f;
            item.field_70159_w = (float)rand.nextGaussian() * f4;
            item.field_70181_x = (float)rand.nextGaussian() * f4 + 0.2f;
            item.field_70179_y = (float)rand.nextGaussian() * f4;
            world.func_72838_d((Entity)item);
        }
        super.func_180663_b(world, pos, state);
    }
    
    public static boolean handleBlockActivation(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack heldItem) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null && tile instanceof TileChargePad) {
            final TileChargePad te = (TileChargePad)tile;
            if (!heldItem.func_190926_b() && te.getItem().func_190926_b()) {
                if (!(heldItem.func_77973_b() instanceof IManaItem)) {
                    return false;
                }
                te.markForUpdate();
                final ItemStack newItem = heldItem.func_77946_l();
                newItem.func_190920_e(1);
                te.setItem(newItem);
                heldItem.func_190918_g(1);
                world.func_184134_a(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.5f, world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat() * 0.2f + 1.0f, false);
                return true;
            }
            else if (player.field_71071_by.func_70441_a(((TileChargePad)tile).getItem())) {
                te.markForUpdate();
                te.setItem(ItemStack.field_190927_a);
                world.func_184134_a(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.5f, world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat() * 0.2f + 1.0f, false);
                return true;
            }
        }
        return false;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        return handleBlockActivation(world, pos, player, player.func_184586_b(hand));
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack(Item.func_150898_a((Block)this));
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileChargePad();
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        final TileChargePad pad = (TileChargePad)world.func_175625_s(pos);
        if (pad.getItem().func_77973_b() instanceof IManaItem) {
            final IManaItem item = (IManaItem)pad.getItem().func_77973_b();
            return 15 * item.getMana(pad.getItem()) / item.getMaxMana(pad.getItem());
        }
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    @Nonnull
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public LexiconEntry getEntry(final World arg0, final BlockPos arg1, final EntityPlayer arg2, final ItemStack arg3) {
        return LexiconData.chargepad;
    }
}
