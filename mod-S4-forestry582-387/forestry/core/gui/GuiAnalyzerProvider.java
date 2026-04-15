// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import forestry.core.gui.elements.GeneticAnalyzer;
import net.minecraft.inventory.IInventory;
import net.minecraft.client.renderer.GlStateManager;
import java.io.IOException;
import forestry.api.gui.IGuiElement;
import net.minecraft.client.gui.GuiButton;
import forestry.core.gui.buttons.GuiToggleButton;
import net.minecraft.inventory.Slot;
import forestry.api.gui.IWindowElement;
import forestry.core.gui.elements.GuiElementFactory;
import forestry.core.tiles.ITitled;
import javax.annotation.Nullable;
import forestry.core.gui.slots.SlotAnalyzer;
import forestry.api.genetics.IGeneticAnalyzer;
import forestry.core.inventory.watchers.ISlotChangeWatcher;
import forestry.api.genetics.IGeneticAnalyzerProvider;
import net.minecraft.inventory.Container;

public abstract class GuiAnalyzerProvider<C extends Container> extends GuiForestryTitled<C> implements IGeneticAnalyzerProvider, ISlotChangeWatcher
{
    protected static final Drawable SELECTED_COMB_SLOT;
    protected static final Drawable TOGGLE_BUTTON;
    private static boolean analyzerVisible;
    public final IGeneticAnalyzer analyzer;
    @Nullable
    private final SlotAnalyzer slotAnalyzer;
    private final int buttonX;
    private final int buttonY;
    private final int screenDistance;
    private final int slots;
    private final int firstSlot;
    protected boolean deactivated;
    private boolean dirtyAnalyzer;
    private boolean dirty;
    
    public GuiAnalyzerProvider(final String texture, final C container, final ITitled titled, final int buttonX, final int buttonY, final int slots, final int firstSlot) {
        this(texture, container, titled, buttonX, buttonY, 0, false, slots, firstSlot);
    }
    
    public GuiAnalyzerProvider(final String texture, final C container, final ITitled titled, final int buttonX, final int buttonY, final int screenDistance, final boolean hasBoarder, final int slots, final int firstSlot) {
        super(texture, container, titled);
        this.dirtyAnalyzer = false;
        this.dirty = true;
        this.buttonX = buttonX;
        this.buttonY = buttonY;
        this.screenDistance = screenDistance;
        this.slots = slots;
        this.firstSlot = firstSlot;
        this.analyzer = GuiElementFactory.INSTANCE.createAnalyzer(this.window, -189 - screenDistance, 0, hasBoarder, this);
        this.updateVisibility();
        SlotAnalyzer analyzerSlot = null;
        if (container instanceof IContainerAnalyzerProvider) {
            final IContainerAnalyzerProvider containerAnalyzer = (IContainerAnalyzerProvider)container;
            final Slot slot = containerAnalyzer.getAnalyzerSlot();
            if (slot instanceof SlotAnalyzer) {
                ((SlotAnalyzer)slot).setGui(this);
                analyzerSlot = (SlotAnalyzer)slot;
            }
        }
        this.slotAnalyzer = analyzerSlot;
    }
    
    protected boolean hasErrors() {
        return false;
    }
    
    private void updateVisibility() {
        this.analyzer.setVisible(!this.deactivated && GuiAnalyzerProvider.analyzerVisible);
    }
    
    protected abstract void drawSelectedSlot(final int p0);
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        if (this.analyzer.isVisible()) {
            this.field_147003_i = (this.field_146294_l - this.field_146999_f + this.analyzer.getWidth() + this.screenDistance) / 2;
        }
        this.window.init(this.field_147003_i, this.field_147009_r + (this.field_147000_g - 166) / 2);
        ((GuiToggleButton)this.func_189646_b((GuiButton)new GuiToggleButton(0, this.field_147003_i + this.buttonX, this.field_147009_r + this.buttonY, 18, 20, GuiAnalyzerProvider.TOGGLE_BUTTON))).field_146124_l = (((IContainerAnalyzerProvider)this.field_147002_h).getAnalyzerSlot() != null);
        this.dirty = true;
        if (this.slotAnalyzer != null) {
            final IGuiElement element = this.analyzer.getItemElement();
            this.slotAnalyzer.setPosition(element.getAbsoluteX() - this.field_147003_i + 6, element.getAbsoluteY() - this.field_147009_r + 9);
        }
    }
    
    @Override
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        final boolean ledger = this.hasErrors();
        if ((!this.deactivated && ledger) || (!ledger && this.deactivated)) {
            this.deactivated = ledger;
            this.updateVisibility();
            this.dirtyAnalyzer = true;
        }
        if (this.dirtyAnalyzer) {
            this.field_146292_n.clear();
            this.func_73866_w_();
            this.dirtyAnalyzer = false;
        }
        if (this.dirty) {
            this.analyzer.update();
            this.dirty = false;
        }
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        super.func_146284_a(button);
        if (button instanceof GuiToggleButton) {
            setAnalyzerVisible(!isAnalyzerVisible());
            this.updateVisibility();
            this.dirtyAnalyzer = true;
        }
    }
    
    @Override
    protected void func_146976_a(final float f, final int mouseX, final int mouseY) {
        super.func_146976_a(f, mouseX, mouseY);
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        if (this.analyzer.isVisible()) {
            final int selectedSlot = this.analyzer.getSelected();
            if (selectedSlot >= 0) {
                this.drawSelectedSlot(selectedSlot);
            }
        }
    }
    
    @Override
    public void onSlotChanged(final IInventory inventory, final int slot) {
        if (slot == this.analyzer.getSelected()) {
            this.dirty = true;
        }
    }
    
    @Override
    public int getSelectedSlot(final int index) {
        return 1 + index;
    }
    
    @Override
    public int getSlotCount() {
        return this.slots;
    }
    
    @Override
    public int getFirstSlot() {
        return this.firstSlot;
    }
    
    private static void setAnalyzerVisible(final boolean analyzerVisible) {
        GuiAnalyzerProvider.analyzerVisible = analyzerVisible;
    }
    
    private static boolean isAnalyzerVisible() {
        return GuiAnalyzerProvider.analyzerVisible;
    }
    
    static {
        SELECTED_COMB_SLOT = new Drawable(GeneticAnalyzer.TEXTURE, 163, 0, 22, 22);
        TOGGLE_BUTTON = new Drawable(GeneticAnalyzer.TEXTURE, 35, 166, 18, 20);
        GuiAnalyzerProvider.analyzerVisible = false;
    }
}
