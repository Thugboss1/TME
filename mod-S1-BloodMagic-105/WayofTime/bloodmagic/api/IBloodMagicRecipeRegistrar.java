// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.api;

import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnegative;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.item.crafting.Ingredient;

public interface IBloodMagicRecipeRegistrar
{
    void addBloodAltar(@Nonnull final Ingredient p0, @Nonnull final ItemStack p1, @Nonnegative final int p2, @Nonnegative final int p3, @Nonnegative final int p4, @Nonnegative final int p5);
    
    boolean removeBloodAltar(@Nonnull final ItemStack p0);
    
    void addAlchemyTable(@Nonnull final ItemStack p0, @Nonnegative final int p1, @Nonnegative final int p2, @Nonnegative final int p3, @Nonnull final Ingredient... p4);
    
    boolean removeAlchemyTable(@Nonnull final ItemStack... p0);
    
    void addTartaricForge(@Nonnull final ItemStack p0, @Nonnegative final double p1, @Nonnegative final double p2, @Nonnull final Ingredient... p3);
    
    boolean removeTartaricForge(@Nonnull final ItemStack... p0);
    
    void addAlchemyArray(@Nonnull final Ingredient p0, @Nonnull final Ingredient p1, @Nonnull final ItemStack p2, @Nullable final ResourceLocation p3);
    
    boolean removeAlchemyArray(@Nonnull final ItemStack p0, @Nonnull final ItemStack p1);
    
    void addSacrificeCraft(@Nonnull final ItemStack p0, @Nonnegative final double p1, @Nonnull final Ingredient... p2);
    
    boolean removeSacrificeCraft(@Nonnull final ItemStack... p0);
}
