// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data.content;

import net.minecraft.util.ResourceLocation;
import java.util.List;
import forestry.book.gui.elements.CraftingElement;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.crafting.IRecipe;
import java.util.LinkedList;
import forestry.api.gui.IGuiElement;
import javax.annotation.Nullable;
import forestry.api.gui.IGuiElementFactory;
import forestry.api.gui.IElementGroup;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.book.data.CraftingData;
import forestry.api.book.BookContent;

@SideOnly(Side.CLIENT)
public class CraftingContent extends BookContent<CraftingData>
{
    @Override
    public Class<CraftingData> getDataClass() {
        return CraftingData.class;
    }
    
    @Override
    public boolean addElements(final IElementGroup page, final IGuiElementFactory factory, @Nullable final BookContent previous, @Nullable final IGuiElement previousElement, final int pageHeight) {
        if (this.data == null || ((CraftingData)this.data).locations.length == 0) {
            return false;
        }
        final List<IRecipe> recipes = new LinkedList<IRecipe>();
        for (final ResourceLocation location : ((CraftingData)this.data).locations) {
            final IRecipe recipe = (IRecipe)ForgeRegistries.RECIPES.getValue(location);
            if (recipe != null) {
                recipes.add(recipe);
            }
        }
        page.add(new CraftingElement(0, 0, recipes.toArray(new IRecipe[0])));
        return true;
    }
}
