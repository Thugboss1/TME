// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.item;

import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;

public interface IAvatarWieldable
{
    void onAvatarUpdate(final IAvatarTile p0, final ItemStack p1);
    
    ResourceLocation getOverlayResource(final IAvatarTile p0, final ItemStack p1);
}
