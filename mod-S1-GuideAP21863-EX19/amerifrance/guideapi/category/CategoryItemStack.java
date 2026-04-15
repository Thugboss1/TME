// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.category;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import amerifrance.guideapi.api.util.GuiHelper;
import net.minecraft.client.renderer.RenderItem;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.Book;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraft.item.ItemStack;
import amerifrance.guideapi.api.impl.Category;

public class CategoryItemStack extends Category
{
    public ItemStack stack;
    
    public CategoryItemStack(final Map<ResourceLocation, EntryAbstract> entries, final String name, final ItemStack stack) {
        super(entries, name);
        this.stack = stack;
    }
    
    public CategoryItemStack(final String name, final ItemStack stack) {
        super(name);
        this.stack = stack;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final Book book, final int categoryX, final int categoryY, final int categoryWidth, final int categoryHeight, final int mouseX, final int mouseY, final GuiBase guiBase, final boolean drawOnLeft, final RenderItem renderItem) {
        GuiHelper.drawScaledItemStack(this.stack, categoryX, categoryY, 1.5f);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawExtras(final Book book, final int categoryX, final int categoryY, final int categoryWidth, final int categoryHeight, final int mouseX, final int mouseY, final GuiBase guiBase, final boolean drawOnLeft, final RenderItem renderItem) {
        if (this.canSee(guiBase.player, guiBase.bookStack) && GuiHelper.isMouseBetween(mouseX, mouseY, categoryX, categoryY, categoryWidth, categoryHeight)) {
            guiBase.drawHoveringText(this.getTooltip(), mouseX, mouseY, Minecraft.func_71410_x().field_71466_p);
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CategoryItemStack)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final CategoryItemStack that = (CategoryItemStack)o;
        return (this.stack != null) ? this.stack.equals(that.stack) : (that.stack == null);
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + ((this.stack != null) ? this.stack.hashCode() : 0);
        return result;
    }
}
