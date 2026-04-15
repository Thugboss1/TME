// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.kits;

import com.zuxelus.energycontrol.api.ItemStackHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public abstract class ItemKitSimple extends ItemKitBase
{
    public ItemKitSimple(final int damage, final String textureName) {
        super(damage, textureName);
    }
    
    @Override
    public ItemStack getSensorCard(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side) {
        final BlockPos position = this.getTargetCoordinates(world, pos, stack);
        if (position == null) {
            return ItemStack.field_190927_a;
        }
        final ItemStack newCard = this.getItemCard();
        if (newCard.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        ItemStackHelper.setCoordinates(newCard, position);
        return newCard;
    }
    
    protected abstract BlockPos getTargetCoordinates(final World p0, final BlockPos p1, final ItemStack p2);
    
    protected abstract ItemStack getItemCard();
}
