// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api;

import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import amerifrance.guideapi.api.impl.Book;

public interface IGuideBook
{
    @Nullable
    Book buildBook();
    
    @SideOnly(Side.CLIENT)
    default void handleModel(@Nonnull final ItemStack bookStack) {
        GuideAPI.setModel(((IGuideItem)bookStack.func_77973_b()).getBook(bookStack));
    }
    
    @Nullable
    default IRecipe getRecipe(@Nonnull final ItemStack bookStack) {
        return null;
    }
    
    default void handlePost(@Nonnull final ItemStack bookStack) {
    }
}
