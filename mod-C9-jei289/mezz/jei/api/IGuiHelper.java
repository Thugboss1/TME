// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api;

import mezz.jei.api.gui.ITickTimer;
import mezz.jei.api.gui.ICraftingGridHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.gui.IDrawableBuilder;
import mezz.jei.api.gui.IDrawableStatic;
import net.minecraft.util.ResourceLocation;

public interface IGuiHelper
{
    default IDrawableStatic createDrawable(final ResourceLocation resourceLocation, final int u, final int v, final int width, final int height) {
        return this.drawableBuilder(resourceLocation, u, v, width, height).build();
    }
    
    IDrawableBuilder drawableBuilder(final ResourceLocation p0, final int p1, final int p2, final int p3, final int p4);
    
    IDrawableAnimated createAnimatedDrawable(final IDrawableStatic p0, final int p1, final IDrawableAnimated.StartDirection p2, final boolean p3);
    
    IDrawableStatic getSlotDrawable();
    
    IDrawableStatic createBlankDrawable(final int p0, final int p1);
    
     <V> IDrawable createDrawableIngredient(final V p0);
    
    ICraftingGridHelper createCraftingGridHelper(final int p0, final int p1);
    
    ITickTimer createTickTimer(final int p0, final int p1, final boolean p2);
    
    @Deprecated
    default IDrawableStatic createDrawable(final ResourceLocation resourceLocation, final int u, final int v, final int width, final int height, final int textureWidth, final int textureHeight) {
        return this.drawableBuilder(resourceLocation, u, v, width, height).setTextureSize(textureWidth, textureHeight).build();
    }
    
    @Deprecated
    default IDrawableStatic createDrawable(final ResourceLocation resourceLocation, final int u, final int v, final int width, final int height, final int paddingTop, final int paddingBottom, final int paddingLeft, final int paddingRight) {
        return this.drawableBuilder(resourceLocation, u, v, width, height).addPadding(paddingTop, paddingBottom, paddingLeft, paddingRight).build();
    }
}
