// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.gui.widgets;

import forestry.core.gui.tooltips.ToolTip;
import net.minecraft.client.renderer.texture.TextureManager;
import forestry.core.utils.Translator;
import net.minecraft.client.Minecraft;
import forestry.sorting.gui.ISelectableProvider;
import forestry.core.gui.widgets.WidgetManager;
import forestry.sorting.gui.GuiGeneticFilter;
import javax.annotation.Nullable;
import forestry.core.gui.widgets.WidgetScrollBar;
import net.minecraft.util.ResourceLocation;
import forestry.core.gui.widgets.Widget;

public class SelectionWidget extends Widget
{
    public static final ResourceLocation TEXTURE;
    final WidgetScrollBar scrollBar;
    @Nullable
    private SelectionLogic logic;
    final GuiGeneticFilter gui;
    
    public SelectionWidget(final WidgetManager manager, final int xPos, final int yPos, final WidgetScrollBar scrollBar, final GuiGeneticFilter gui) {
        super(manager, xPos, yPos);
        this.width = 212;
        this.height = 88;
        this.scrollBar = scrollBar;
        this.gui = gui;
    }
    
    public <S> void setProvider(@Nullable final ISelectableProvider<S> provider) {
        if (provider == null) {
            this.logic = null;
        }
        else {
            this.logic = new SelectionLogic(this, (ISelectableProvider<S>)provider);
        }
    }
    
    public boolean isSame(final ISelectableProvider provider) {
        return this.logic != null && this.logic.isSame(provider);
    }
    
    @Nullable
    public SelectionLogic getLogic() {
        return this.logic;
    }
    
    @Override
    public void draw(final int startX, final int startY) {
        if (this.logic == null) {
            return;
        }
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        textureManager.func_110577_a(SelectionWidget.TEXTURE);
        this.manager.gui.func_73729_b(startX + this.xPos, startY + this.yPos, 0, 0, this.width, this.height);
        this.logic.draw();
        this.manager.minecraft.field_71466_p.func_78276_b(Translator.translateToLocal("for.gui.filter.seletion"), startX + this.xPos + 12, startY + this.yPos + 4, this.manager.gui.getFontColor().get("gui.title"));
    }
    
    @Override
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        return this.logic != null && super.isMouseOver(mouseX, mouseY);
    }
    
    @Nullable
    @Override
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        if (this.logic == null) {
            return null;
        }
        return this.logic.getToolTip(mouseX, mouseY);
    }
    
    @Override
    public void handleMouseClick(final int mouseX, final int mouseY, final int mouseButton) {
        if (this.logic == null) {
            return;
        }
        this.logic.select(mouseX, mouseY);
    }
    
    public void filterEntries(final String filter) {
        if (this.logic == null) {
            return;
        }
        this.logic.filterEntries(filter);
    }
    
    static {
        TEXTURE = new ResourceLocation("forestry", "textures/gui/filter_selection.png");
    }
}
