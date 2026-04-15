// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements;

import forestry.core.gui.GuiUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import forestry.api.gui.events.GuiElementEvent;
import forestry.core.utils.SoundUtil;
import forestry.api.gui.events.GuiEvent;
import net.minecraft.item.ItemStack;
import forestry.core.genetics.analyzer.AnalyzerTab;
import forestry.api.gui.IGuiElement;
import forestry.api.genetics.IDatabaseTab;
import javax.annotation.Nullable;
import forestry.api.genetics.IDatabasePlugin;
import forestry.core.gui.Drawable;
import forestry.core.gui.elements.layouts.VerticalLayout;

public class GeneticAnalyzerTabs extends VerticalLayout
{
    private static final Drawable SELECTED_BACKGROUND;
    private static final Drawable UNSELECTED_BACKGROUND;
    @Nullable
    public IDatabasePlugin databasePlugin;
    public final GeneticAnalyzer analyzer;
    private int selected;
    
    public GeneticAnalyzerTabs(final int xPos, final int yPos, final GeneticAnalyzer analyzer) {
        super(xPos, yPos, 35);
        this.selected = 0;
        this.setDistance(2);
        this.analyzer = analyzer;
        final IDatabaseTab[] tabs = this.getTabs();
        for (int i = 0; i < 4; ++i) {
            final IDatabaseTab tab = (tabs.length > i) ? tabs[i] : null;
            final Tab element = new Tab(0, 0, i);
            element.setTab(tab);
            this.add(element);
        }
    }
    
    private void select(final int index) {
        this.selected = index;
    }
    
    public IDatabaseTab getSelected() {
        final IGuiElement element = this.elements.get(this.selected);
        if (!(element instanceof Tab) || !element.isVisible()) {
            return AnalyzerTab.ANALYZE;
        }
        return ((Tab)element).tab;
    }
    
    public void setPlugin(@Nullable final IDatabasePlugin plugin) {
        if (this.databasePlugin != plugin) {
            this.selected = 0;
            this.databasePlugin = plugin;
            final IDatabaseTab[] tabs = this.getTabs();
            for (int i = 0; i < this.elements.size(); ++i) {
                final IGuiElement element = this.elements.get(i);
                if (element instanceof Tab) {
                    final IDatabaseTab tab = (tabs.length > i) ? tabs[i] : null;
                    final Tab tabElement = (Tab)element;
                    tabElement.setTab(tab);
                }
            }
        }
    }
    
    private IDatabaseTab[] getTabs() {
        if (this.databasePlugin == null) {
            return new IDatabaseTab[] { AnalyzerTab.ANALYZE };
        }
        return this.databasePlugin.getTabs();
    }
    
    static {
        SELECTED_BACKGROUND = new Drawable(GeneticAnalyzer.TEXTURE, 0, 166, 35, 26);
        UNSELECTED_BACKGROUND = new Drawable(GeneticAnalyzer.TEXTURE, 0, 192, 35, 26);
    }
    
    private class Tab extends GuiElement
    {
        private final int index;
        @Nullable
        public IDatabaseTab tab;
        private ItemStack displayStack;
        
        public Tab(final int xPos, final int yPos, final int index) {
            super(xPos, yPos, 35, 26);
            this.displayStack = ItemStack.field_190927_a;
            this.index = index;
            this.addSelfEventHandler((Class<? super GuiElementEvent>)GuiEvent.DownEvent.class, event -> {
                if (this.isVisible()) {
                    GeneticAnalyzerTabs.this.select(index);
                    SoundUtil.playButtonClick();
                    GeneticAnalyzerTabs.this.analyzer.update();
                }
            });
        }
        
        public boolean canMouseOver() {
            return true;
        }
        
        @Override
        public boolean isVisible() {
            return this.tab != null;
        }
        
        public void setTab(@Nullable final IDatabaseTab tab) {
            this.tab = tab;
            if (tab != null) {
                this.displayStack = tab.getIconStack();
            }
            else {
                this.displayStack = ItemStack.field_190927_a;
            }
        }
        
        @Override
        public void drawElement(final int mouseX, final int mouseY) {
            if (!this.isVisible()) {
                return;
            }
            int x = 0;
            final Drawable background = (GeneticAnalyzerTabs.this.selected == this.index) ? GeneticAnalyzerTabs.SELECTED_BACKGROUND : GeneticAnalyzerTabs.UNSELECTED_BACKGROUND;
            if (GeneticAnalyzerTabs.this.selected != this.index) {
                x += 2;
            }
            background.draw(x, 0);
            if (!this.displayStack.func_190926_b()) {
                RenderHelper.func_74520_c();
                GlStateManager.func_179091_B();
                GuiUtil.drawItemStack(Minecraft.func_71410_x().field_71466_p, this.displayStack, x + 9, 5);
                RenderHelper.func_74518_a();
            }
        }
    }
}
