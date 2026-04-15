// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items;

import com.brandon3055.draconicevolution.entity.EntityPersistentItem;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.brandon3055.brandonscore.items.ItemBCore;

public class ItemPersistent extends ItemBCore
{
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return (Entity)new EntityPersistentItem(world, location, itemstack);
    }
}
