// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.gui;

import forestry.api.genetics.IFilterLogic;
import java.io.IOException;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import net.minecraft.inventory.Slot;
import forestry.core.gui.Drawable;
import net.minecraft.util.ResourceLocation;
import forestry.sorting.gui.widgets.SpeciesWidget;
import forestry.core.gui.widgets.Widget;
import forestry.sorting.gui.widgets.RuleWidget;
import net.minecraft.util.EnumFacing;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.InventoryPlayer;
import javax.annotation.Nullable;
import net.minecraft.client.gui.GuiTextField;
import forestry.sorting.gui.widgets.SelectionWidget;
import forestry.core.gui.widgets.WidgetScrollBar;
import forestry.sorting.tiles.IFilterContainer;
import forestry.core.gui.GuiForestryTitled;

public class GuiGeneticFilter extends GuiForestryTitled<ContainerGeneticFilter>
{
    private final IFilterContainer tile;
    private final WidgetScrollBar scrollBar;
    public final SelectionWidget selection;
    @Nullable
    private GuiTextField searchField;
    
    public GuiGeneticFilter(final IFilterContainer tile, final InventoryPlayer inventory) {
        super("textures/gui/filter.png", new ContainerGeneticFilter(tile, inventory), tile);
        this.field_147000_g = 222;
        this.field_146999_f = 212;
        this.tile = tile;
        for (int i = 0; i < 6; ++i) {
            final EnumFacing facing = EnumFacing.func_82600_a(i);
            this.widgetManager.add(new RuleWidget(this.widgetManager, 44, 18 + i * 18, facing, this));
        }
        for (int i = 0; i < 6; ++i) {
            for (int j = 0; j < 3; ++j) {
                for (int k = 0; k < 2; ++k) {
                    this.widgetManager.add(new SpeciesWidget(this.widgetManager, 80 + j * 45 + k * 18, 18 + i * 18, EnumFacing.func_82600_a(i), j, k == 0, this));
                }
            }
        }
        this.scrollBar = new WidgetScrollBar(this.widgetManager, 193, 150, 12, 64, new Drawable(new ResourceLocation("textures/gui/container/creative_inventory/tabs.png"), 232, 0, 12, 15));
        this.widgetManager.add(this.selection = new SelectionWidget(this.widgetManager, 0, 134, this.scrollBar, this));
        this.widgetManager.add(this.scrollBar);
        this.scrollBar.setVisible(false);
    }
    
    public <S> void onModuleClick(final ISelectableProvider<S> provider) {
        if (this.selection.isSame(provider)) {
            this.deselectFilter();
        }
        else {
            this.selectFilter((ISelectableProvider<Object>)provider);
        }
    }
    
    private <S> void selectFilter(final ISelectableProvider<S> provider) {
        this.selection.setProvider(provider);
        if (this.searchField != null) {
            this.searchField.func_146184_c(true);
            this.searchField.func_146189_e(true);
        }
        this.selection.filterEntries((this.searchField != null) ? this.searchField.func_146179_b() : "");
        for (final Slot slot : this.field_147002_h.field_75151_b) {
            if (slot instanceof SlotGeneticFilter) {
                final SlotGeneticFilter filter = (SlotGeneticFilter)slot;
                filter.setEnabled(false);
            }
        }
    }
    
    private void deselectFilter() {
        this.selection.setProvider((ISelectableProvider<Object>)null);
        if (this.searchField != null) {
            this.searchField.func_146184_c(false);
            this.searchField.func_146189_e(false);
        }
        this.scrollBar.setVisible(false);
        for (final Slot slot : this.field_147002_h.field_75151_b) {
            if (slot instanceof SlotGeneticFilter) {
                final SlotGeneticFilter filter = (SlotGeneticFilter)slot;
                filter.setEnabled(true);
            }
        }
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        final String oldString = (this.searchField != null) ? this.searchField.func_146179_b() : "";
        (this.searchField = new GuiTextField(0, this.field_146289_q, this.field_147003_i + this.selection.getX() + 89 + 36, this.selection.getY() + this.field_147009_r + 4, 80, this.field_146289_q.field_78288_b)).func_146203_f(50);
        this.searchField.func_146185_a(false);
        this.searchField.func_146193_g(16777215);
        this.searchField.func_146180_a(oldString);
    }
    
    @Override
    protected void func_146976_a(final float f, final int mouseX, final int mouseY) {
        super.func_146976_a(f, mouseX, mouseY);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179140_f();
        if (this.searchField != null) {
            this.searchField.func_146194_f();
        }
    }
    
    @Override
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (this.searchField != null && this.searchField.func_146201_a(typedChar, keyCode)) {
            this.scrollBar.setValue(0);
            this.selection.filterEntries(this.searchField.func_146179_b());
        }
        else {
            super.func_73869_a(typedChar, keyCode);
        }
    }
    
    @Nullable
    @Override
    protected Slot func_146975_c(final int mouseX, final int mouseY) {
        final Slot slot = super.func_146975_c(mouseX, mouseY);
        if (slot instanceof SlotGeneticFilter && this.selection.getLogic() != null) {
            return null;
        }
        return slot;
    }
    
    @Override
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        if (this.searchField != null) {
            this.searchField.func_146192_a(mouseX, mouseY, mouseButton);
        }
        final Widget widget = this.widgetManager.getAtPosition(mouseX - this.field_147003_i, mouseY - this.field_147009_r);
        if (widget == null) {
            this.deselectFilter();
        }
    }
    
    @Override
    protected void addLedgers() {
        this.addHintLedger("filter");
    }
    
    public IFilterContainer getContainer() {
        return this.tile;
    }
    
    public IFilterLogic getLogic() {
        return this.tile.getLogic();
    }
}
