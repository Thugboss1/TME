// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;

public interface IRecipeRenderer
{
    @SideOnly(Side.CLIENT)
    void draw(final Book p0, final CategoryAbstract p1, final EntryAbstract p2, final int p3, final int p4, final int p5, final int p6, final GuiBase p7, final FontRenderer p8);
    
    @SideOnly(Side.CLIENT)
    void drawExtras(final Book p0, final CategoryAbstract p1, final EntryAbstract p2, final int p3, final int p4, final int p5, final int p6, final GuiBase p7, final FontRenderer p8);
    
    public abstract static class RecipeRendererBase<T extends IRecipe> implements IRecipeRenderer
    {
        protected T recipe;
        protected List<String> tooltips;
        
        public RecipeRendererBase(final T recipe) {
            this.tooltips = Lists.newArrayList();
            this.recipe = recipe;
        }
        
        @Override
        public void drawExtras(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
            guiBase.func_146283_a(this.tooltips, mouseX, mouseY);
            this.tooltips.clear();
        }
    }
}
