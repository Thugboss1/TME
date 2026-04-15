// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.gui;

import net.minecraft.item.ItemStack;
import forestry.core.owner.IOwnedTile;
import forestry.core.tiles.IClimatised;
import forestry.api.core.IErrorLogicSource;
import forestry.core.render.EnumTankLevel;
import net.minecraft.inventory.Slot;
import forestry.core.inventory.watchers.ISlotChangeWatcher;
import forestry.core.gui.slots.SlotWatched;
import forestry.core.tiles.ITitled;
import forestry.core.gui.GuiAnalyzerProvider;
import forestry.core.gui.ContainerForestry;

public class GuiBeeHousing<C extends ContainerForestry & IContainerBeeHousing> extends GuiAnalyzerProvider<C>
{
    private final IGuiBeeHousingDelegate delegate;
    
    public GuiBeeHousing(final IGuiBeeHousingDelegate delegate, final C container, final Icon icon) {
        super("textures/gui" + icon.path, container, delegate, 25, 7, 2, 0);
        this.delegate = delegate;
        this.field_147000_g = 190;
        for (int i = 0; i < 2; ++i) {
            final Slot queenSlot = container.getForestrySlot(1 + i);
            if (queenSlot instanceof SlotWatched) {
                final SlotWatched watched = (SlotWatched)queenSlot;
                watched.setChangeWatcher(this);
            }
        }
        this.analyzer.init();
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        this.bindTexture(this.textureFile);
        this.drawHealthMeter(this.field_147003_i + 20, this.field_147009_r + 37, this.delegate.getHealthScaled(46), EnumTankLevel.rateTankLevel(this.delegate.getHealthScaled(100)));
    }
    
    @Override
    protected void drawSelectedSlot(final int selectedSlot) {
        final Slot slot = this.container.getForestrySlot(1 + selectedSlot);
        if (slot != null) {
            GuiBeeHousing.SELECTED_COMB_SLOT.draw(this.field_147003_i + slot.field_75223_e - 3, this.field_147009_r + slot.field_75221_f - 3);
        }
    }
    
    private void drawHealthMeter(final int x, final int y, final int height, final EnumTankLevel rated) {
        final int i = 176 + rated.getLevelScaled(16);
        final int k = 0;
        this.func_73729_b(x, y + 46 - height, i, k + 46 - height, 4, height);
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.delegate);
        this.addClimateLedger(this.delegate);
        this.addHintLedger(this.delegate.getHintKey());
        this.addOwnerLedger(this.delegate);
    }
    
    @Override
    public ItemStack getSpecimen(final int index) {
        final Slot slot = this.container.getForestrySlot(this.getSelectedSlot(index));
        return slot.func_75211_c();
    }
    
    @Override
    protected boolean hasErrors() {
        return this.delegate.getErrorLogic().hasErrors();
    }
    
    @Override
    public boolean onUpdateSelected() {
        return false;
    }
    
    @Override
    public void onSelection(final int index, final boolean changed) {
    }
    
    public enum Icon
    {
        APIARY("/apiary.png"), 
        BEE_HOUSE("/alveary.png");
        
        private final String path;
        
        private Icon(final String path) {
            this.path = path;
        }
    }
}
