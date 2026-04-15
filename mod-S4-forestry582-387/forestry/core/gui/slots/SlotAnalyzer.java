// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.slots;

import forestry.core.inventory.ItemInventoryAlyzer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import forestry.core.gui.GuiAnalyzerProvider;

public class SlotAnalyzer extends SlotFiltered
{
    @Nullable
    @SideOnly(Side.CLIENT)
    private GuiAnalyzerProvider gui;
    
    public SlotAnalyzer(final ItemInventoryAlyzer inventory, final int slotIndex, final int xPos, final int yPos) {
        super(inventory, slotIndex, xPos, yPos);
    }
    
    public void setPosition(final int xPos, final int yPos) {
        this.field_75223_e = xPos;
        this.field_75221_f = yPos;
    }
    
    public void setGui(@Nullable final GuiAnalyzerProvider gui) {
        this.gui = gui;
    }
    
    public boolean func_111238_b() {
        return this.gui != null && this.gui.analyzer.isVisible();
    }
}
