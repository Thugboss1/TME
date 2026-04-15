// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render;

import vazkii.botania.api.item.IBaubleRender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public interface ICosmeticItem
{
    void onItemRender(final ItemStack p0, final EntityPlayer p1, final IBaubleRender.RenderType p2, final float p3);
}
