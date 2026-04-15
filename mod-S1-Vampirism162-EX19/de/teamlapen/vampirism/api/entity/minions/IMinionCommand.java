// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.minions;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;

public interface IMinionCommand
{
    boolean canBeActivated();
    
    @SideOnly(Side.CLIENT)
    @Nullable
    ResourceLocation getIconLoc();
    
    int getId();
    
    @SideOnly(Side.CLIENT)
    int getMinU();
    
    @SideOnly(Side.CLIENT)
    int getMinV();
    
    String getUnlocalizedName();
    
    void onActivated();
    
    void onDeactivated();
    
    boolean shouldPickupItem(@Nonnull final ItemStack p0);
}
