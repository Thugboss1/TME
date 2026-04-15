// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.kits;

import net.minecraft.nbt.NBTTagCompound;
import com.zuxelus.energycontrol.api.ItemStackHelper;
import com.zuxelus.energycontrol.init.ModItems;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ItemKitPneumaticCraft extends ItemKitBase
{
    public ItemKitPneumaticCraft() {
        super(19, "kit_pneumaticcraft");
    }
    
    @Override
    public ItemStack getSensorCard(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side) {
        final NBTTagCompound tag = CrossModLoader.getCrossMod("pneumaticcraft").getCardData(world, pos);
        if (tag != null) {
            final ItemStack newCard = new ItemStack(ModItems.itemCard, 1, 31);
            ItemStackHelper.setCoordinates(newCard, pos);
            return newCard;
        }
        return ItemStack.field_190927_a;
    }
}
