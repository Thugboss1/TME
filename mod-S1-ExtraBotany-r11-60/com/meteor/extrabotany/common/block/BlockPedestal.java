// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block;

import com.meteor.extrabotany.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import java.util.Arrays;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.item.ItemLexicon;
import com.meteor.extrabotany.common.item.ItemSpiritFuel;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import com.meteor.extrabotany.common.item.equipment.tool.ItemKingGarden;
import net.minecraft.entity.EntityLivingBase;
import com.meteor.extrabotany.api.item.IHammer;
import vazkii.botania.common.item.ModItems;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import com.meteor.extrabotany.common.item.ItemGildedMashedPotato;
import com.meteor.extrabotany.common.item.equipment.tool.ItemHammerUltimate;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import com.meteor.extrabotany.common.block.tile.TilePedestal;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockPedestal extends BlockMod implements ILexiconable
{
    private static final AxisAlignedBB AABB;
    
    public BlockPedestal() {
        super(Material.field_151576_e, "pedestal");
        this.func_149711_c(3.5f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final Random rand = new Random();
        final TilePedestal pedestal = (TilePedestal)world.func_175625_s(pos);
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
    
    public static boolean handleBlockActivation(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack heldItem) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null && tile instanceof TilePedestal) {
            final TilePedestal te = (TilePedestal)tile;
            if (!heldItem.func_190926_b() && te.getItem().func_190926_b()) {
                te.setStrikes(0);
                te.markForUpdate();
                final ItemStack newItem = heldItem.func_77946_l();
                newItem.func_190920_e(1);
                te.setItem(newItem);
                heldItem.func_190918_g(1);
                world.func_184134_a(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.5f, world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat() * 0.2f + 1.0f, false);
                return true;
            }
            if (!te.getItem().func_190926_b()) {
                if (heldItem.func_190926_b()) {
                    if (player.field_71071_by.func_70441_a(((TilePedestal)tile).getItem())) {
                        te.setStrikes(0);
                        te.markForUpdate();
                        te.setItem(ItemStack.field_190927_a);
                        world.func_184134_a(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.5f, world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat() * 0.2f + 1.0f, false);
                        return true;
                    }
                }
                else if (te.getItem().func_77973_b() instanceof ItemHammerUltimate && !heldItem.func_190926_b()) {
                    final ItemHammerUltimate stack = (ItemHammerUltimate)te.getItem().func_77973_b();
                    te.setStrikes(0);
                    te.markForUpdate();
                    if (heldItem.func_77973_b() instanceof ItemGildedMashedPotato && stack.getRepair(te.getItem()) < 3 && heldItem.func_190916_E() >= 5) {
                        if (!world.field_72995_K) {
                            ItemHammerUltimate.setRepair(te.getItem(), stack.getRepair(te.getItem()) + 1);
                        }
                        heldItem.func_190918_g(5);
                        ExtraBotanyAPI.unlockAdvancement(player, "ultimatehammerUpgrade");
                        return true;
                    }
                    if (heldItem.func_77973_b() == ModItems.elementiumSword && stack.getAttack(te.getItem()) < 10) {
                        if (!world.field_72995_K) {
                            ItemHammerUltimate.setAttack(te.getItem(), stack.getAttack(te.getItem()) + 1);
                        }
                        heldItem.func_190918_g(1);
                        return true;
                    }
                    if (heldItem.func_77973_b() == com.meteor.extrabotany.common.item.ModItems.hammerterrasteel && !ItemHammerUltimate.hasRange(te.getItem())) {
                        if (!world.field_72995_K) {
                            stack.setRange(te.getItem(), true);
                        }
                        heldItem.func_190918_g(1);
                        return true;
                    }
                }
                else {
                    if (heldItem.func_77973_b() instanceof IHammer) {
                        te.setStrikes(te.getStrikes() + 1);
                        heldItem.func_77972_a(1, (EntityLivingBase)player);
                        te.markForUpdate();
                        world.func_184134_a(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundEvents.field_187686_e, SoundCategory.PLAYERS, 0.5f, world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat() * 0.2f + 1.0f, false);
                        ExtraBotanyAPI.unlockAdvancement(player, "fragmentForge");
                        return true;
                    }
                    if (te.getItem().func_77973_b() instanceof ItemKingGarden && !heldItem.func_190926_b()) {
                        te.setStrikes(0);
                        te.markForUpdate();
                        final ItemStack stack2 = te.getItem();
                        final ItemKingGarden k = (ItemKingGarden)te.getItem().func_77973_b();
                        final int[] clear = new int[0];
                        if (ItemKingGarden.getType(stack2).length < 20 && !world.field_72995_K && heldItem.func_77973_b() instanceof ItemBlockSpecialFlower) {
                            if (getType(heldItem).matches("bloodyenchantress")) {
                                ItemKingGarden.setType(stack2, addType(ItemKingGarden.getType(stack2), 0));
                            }
                            else if (getType(heldItem).matches("sunbless")) {
                                ItemKingGarden.setType(stack2, addType(ItemKingGarden.getType(stack2), 1));
                            }
                            else if (getType(heldItem).matches("moonbless")) {
                                ItemKingGarden.setType(stack2, addType(ItemKingGarden.getType(stack2), 2));
                            }
                            else if (getType(heldItem).matches("stardustlotus")) {
                                ItemKingGarden.setType(stack2, addType(ItemKingGarden.getType(stack2), 3));
                            }
                            else if (getType(heldItem).matches("stonesia")) {
                                ItemKingGarden.setType(stack2, addType(ItemKingGarden.getType(stack2), 4));
                            }
                            else if (getType(heldItem).matches("entropinnyum")) {
                                ItemKingGarden.setType(stack2, addType(ItemKingGarden.getType(stack2), 5));
                            }
                            else if (getType(heldItem).matches("dreadthorn")) {
                                ItemKingGarden.setType(stack2, addType(ItemKingGarden.getType(stack2), 6));
                            }
                            else if (getType(heldItem).matches("medumone")) {
                                ItemKingGarden.setType(stack2, addType(ItemKingGarden.getType(stack2), 7));
                            }
                            else if (getType(heldItem).matches("thermalily")) {
                                ItemKingGarden.setType(stack2, addType(ItemKingGarden.getType(stack2), 8));
                            }
                            else if (getType(heldItem).matches("tigerseye")) {
                                ItemKingGarden.setType(stack2, addType(ItemKingGarden.getType(stack2), 9));
                            }
                            else if (getType(heldItem).matches("bellethorn")) {
                                ItemKingGarden.setType(stack2, addType(ItemKingGarden.getType(stack2), 10));
                            }
                            else if (getType(heldItem).matches("heiseiDream")) {
                                ItemKingGarden.setType(stack2, addType(ItemKingGarden.getType(stack2), 11));
                            }
                            else if (getType(heldItem).matches("annoyingflower")) {
                                ItemKingGarden.setType(stack2, addType(ItemKingGarden.getType(stack2), 12));
                            }
                            else if (getType(heldItem).matches("manalinkium")) {
                                ItemKingGarden.setType(stack2, addType(ItemKingGarden.getType(stack2), 13));
                            }
                            else if (getType(heldItem).matches("omniviolet")) {
                                ItemKingGarden.setType(stack2, addType(ItemKingGarden.getType(stack2), 14));
                            }
                            else if (getType(heldItem).matches("bellflower")) {
                                ItemKingGarden.setType(stack2, addType(ItemKingGarden.getType(stack2), 15));
                            }
                            else if (getType(heldItem).matches("tinkle")) {
                                ItemKingGarden.setType(stack2, addType(ItemKingGarden.getType(stack2), 16));
                            }
                        }
                        return true;
                    }
                    if (te.getItem().func_77973_b() instanceof ItemSpiritFuel && heldItem.func_77973_b() == ModItems.lexicon) {
                        te.setStrikes(0);
                        te.markForUpdate();
                        final ItemLexicon l = (ItemLexicon)heldItem.func_77973_b();
                        l.unlockKnowledge(heldItem, ExtraBotanyAPI.dreamKnowledge);
                        ExtraBotanyAPI.unlockAdvancement(player, "newknowledgeUnlock");
                        return true;
                    }
                    if (player.field_71071_by.func_70441_a(((TilePedestal)tile).getItem())) {
                        te.setStrikes(0);
                        te.markForUpdate();
                        te.setItem(ItemStack.field_190927_a);
                        world.func_184134_a(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.5f, world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat() * 0.2f + 1.0f, false);
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public static String getType(final ItemStack stack) {
        return stack.func_77942_o() ? ItemNBTHelper.getString(stack, "type", "") : "";
    }
    
    public static int[] addType(final int[] k, final int i) {
        int[] ary = k;
        ary = Arrays.copyOf(ary, ary.length + 1);
        ary[ary.length - 1] = i;
        return ary;
    }
    
    public static int[] clear(final int[] k) {
        int[] ary = k;
        ary = Arrays.copyOf(ary, 0);
        return ary;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        return handleBlockActivation(world, pos, player, player.func_184586_b(hand));
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack(Item.func_150898_a((Block)this));
    }
    
    @SideOnly(Side.CLIENT)
    @Nonnull
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockPedestal.AABB;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TilePedestal();
    }
    
    public LexiconEntry getEntry(final World arg0, final BlockPos arg1, final EntityPlayer arg2, final ItemStack arg3) {
        return LexiconData.pedestal;
    }
    
    static {
        AABB = new AxisAlignedBB(0.125, 0.125, 0.125, 0.875, 1.25, 0.875);
    }
}
