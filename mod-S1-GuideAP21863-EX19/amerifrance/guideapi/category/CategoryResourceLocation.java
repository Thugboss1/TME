// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.category;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import amerifrance.guideapi.api.util.GuiHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderItem;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.Book;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import amerifrance.guideapi.api.impl.Category;

public class CategoryResourceLocation extends Category
{
    public ResourceLocation resourceLocation;
    
    public CategoryResourceLocation(final Map<ResourceLocation, EntryAbstract> entries, final String unlocCategoryName, final ResourceLocation resourceLocation) {
        super(entries, unlocCategoryName);
        this.resourceLocation = resourceLocation;
    }
    
    public CategoryResourceLocation(final String name, final ResourceLocation resourceLocation) {
        super(name);
        this.resourceLocation = resourceLocation;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final Book book, final int categoryX, final int categoryY, final int categoryWidth, final int categoryHeight, final int mouseX, final int mouseY, final GuiBase guiBase, final boolean drawOnLeft, final RenderItem renderItem) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.resourceLocation);
        GuiHelper.drawSizedIconWithoutColor(categoryX, categoryY, 48, 48, 0.0f);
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
        if (!(o instanceof CategoryResourceLocation)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final CategoryResourceLocation that = (CategoryResourceLocation)o;
        return (this.resourceLocation != null) ? this.resourceLocation.equals((Object)that.resourceLocation) : (that.resourceLocation == null);
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + ((this.resourceLocation != null) ? this.resourceLocation.hashCode() : 0);
        return result;
    }
}
