// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.inventory;

import net.minecraft.init.Items;
import net.minecraft.util.EnumHand;
import net.minecraftforge.common.util.FakePlayerFactory;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import java.util.Iterator;
import net.minecraft.inventory.IInventory;
import codechicken.lib.inventory.InventoryUtils;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import java.util.Collection;
import net.minecraft.world.WorldServer;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraftforge.common.util.FakePlayer;

public class BlockToStackHelper
{
    public static FakePlayer harvester;
    public static List<ItemStack> itemCollection;
    
    public static List<ItemStack> breakAndCollect(final World world, final BlockPos pos, final int xp) {
        return breakAndCollectWithPlayer(world, pos, null, xp);
    }
    
    public static List<ItemStack> breakAndCollectWithPlayer(final World world, final BlockPos pos, EntityPlayer player, final int xp) {
        final List<ItemStack> stacks = new ArrayList<ItemStack>();
        if (!(world instanceof WorldServer)) {
            return stacks;
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (player == null) {
            player = (EntityPlayer)getHarvester((WorldServer)world);
        }
        BlockToStackHelper.itemCollection = new ArrayList<ItemStack>();
        final TileEntity tile = world.func_175625_s(pos);
        if (block.removedByPlayer(state, world, pos, player, true)) {
            block.func_176206_d(world, pos, state);
            block.func_180657_a(world, player, pos, state, tile, player.func_184614_ca());
        }
        stacks.addAll(BlockToStackHelper.itemCollection);
        BlockToStackHelper.itemCollection = null;
        return stacks;
    }
    
    public static void breakAndCollect(final World world, final BlockPos pos, final InventoryDynamic inventoryDynamic, final int xp) {
        breakAndCollectWithPlayer(world, pos, inventoryDynamic, null, xp);
    }
    
    public static void breakAndCollectWithPlayer(final World world, final BlockPos pos, final InventoryDynamic inventoryDynamic, final EntityPlayer player, final int xp) {
        final List<ItemStack> stacks = breakAndCollectWithPlayer(world, pos, player, xp);
        for (final ItemStack stack : stacks) {
            if (stack != null && !stack.func_190926_b()) {
                InventoryUtils.insertItem((IInventory)inventoryDynamic, stack, false);
            }
        }
        inventoryDynamic.xp += xp;
    }
    
    public static FakePlayer getHarvester(final WorldServer world) {
        if (BlockToStackHelper.harvester == null) {
            (BlockToStackHelper.harvester = FakePlayerFactory.get(world, new GameProfile(UUID.fromString("060e69c4-6aed-11e6-8b77-86f30ca893d3"), "[Brandons-Core]"))).func_184611_a(EnumHand.MAIN_HAND, new ItemStack(Items.field_151046_w));
        }
        return BlockToStackHelper.harvester;
    }
    
    static {
        BlockToStackHelper.harvester = null;
        BlockToStackHelper.itemCollection = null;
    }
}
