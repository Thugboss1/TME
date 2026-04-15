// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api;

import net.minecraft.world.storage.loot.LootTable;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;

public interface IDungeonRegistry
{
    void registerCategory(@Nonnull final String p0, @Nonnull final String p1);
    
    void registerChest(@Nonnull final String p0, @Nonnull final ResourceLocation p1);
    
    void registerChest(@Nonnull final String p0, @Nonnull final LootTable p1);
}
