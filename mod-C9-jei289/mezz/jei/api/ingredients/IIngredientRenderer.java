// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.ingredients;

import net.minecraft.client.gui.FontRenderer;
import java.util.List;
import net.minecraft.client.util.ITooltipFlag;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;

public interface IIngredientRenderer<T>
{
    void render(final Minecraft p0, final int p1, final int p2, @Nullable final T p3);
    
    default List<String> getTooltip(final Minecraft minecraft, final T ingredient, final ITooltipFlag tooltipFlag) {
        return this.getTooltip(minecraft, ingredient, tooltipFlag == ITooltipFlag.TooltipFlags.ADVANCED);
    }
    
    default FontRenderer getFontRenderer(final Minecraft minecraft, final T ingredient) {
        return minecraft.field_71466_p;
    }
    
    @Deprecated
    default List<String> getTooltip(final Minecraft minecraft, final T ingredient, final boolean advanced) {
        return this.getTooltip(minecraft, ingredient);
    }
    
    @Deprecated
    default List<String> getTooltip(final Minecraft minecraft, final T ingredient) {
        throw new UnsupportedOperationException("Calling old getTooltip is not supported.");
    }
}
