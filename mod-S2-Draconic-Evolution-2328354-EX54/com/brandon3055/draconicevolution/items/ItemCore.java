// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items;

import net.minecraft.util.ResourceLocation;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.brandonscore.utils.InventoryUtils;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import com.brandon3055.draconicevolution.blocks.tileentity.TileStabilizedSpawner;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.items.ItemBCore;

public class ItemCore extends ItemBCore
{
    public EnumActionResult func_180614_a(final EntityPlayer playerIn, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityMobSpawner) {
            if (!world.field_72995_K) {
                final ResourceLocation name = ((TileEntityMobSpawner)tile).func_145881_a().func_190895_g();
                final ItemStack soul = new ItemStack((Item)DEFeatures.mobSoul);
                DEFeatures.mobSoul.setEntity(name, soul);
                final TileStabilizedSpawner.SpawnerTier tier = TileStabilizedSpawner.SpawnerTier.getTierFromCore(this);
                final ItemStack spawner = new ItemStack((Block)DEFeatures.stabilizedSpawner);
                final NBTTagCompound managedData = new NBTTagCompound();
                spawner.func_190925_c("BCTileData").func_74782_a("BCManagedData", (NBTBase)managedData);
                managedData.func_74782_a("mobSoul", (NBTBase)soul.serializeNBT());
                managedData.func_74774_a("spawnerTier", (byte)tier.ordinal());
                world.func_175698_g(pos);
                world.func_72838_d((Entity)new EntityItem(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, spawner));
                InventoryUtils.consumeHeldItem(playerIn, playerIn.func_184586_b(hand), hand);
            }
            return EnumActionResult.SUCCESS;
        }
        return super.func_180614_a(playerIn, world, pos, hand, facing, hitX, hitY, hitZ);
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return stack.func_77973_b() == DEFeatures.chaoticCore;
    }
}
