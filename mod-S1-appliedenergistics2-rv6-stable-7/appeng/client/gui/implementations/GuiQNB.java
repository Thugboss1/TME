// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.core.localization.GuiText;
import net.minecraft.inventory.Container;
import appeng.container.implementations.ContainerQNB;
import appeng.tile.qnb.TileQuantumBridge;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.AEBaseGui;

public class GuiQNB extends AEBaseGui
{
    public GuiQNB(final InventoryPlayer inventoryPlayer, final TileQuantumBridge te) {
        super(new ContainerQNB(inventoryPlayer, te));
        this.field_147000_g = 166;
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.getGuiDisplayName(GuiText.QuantumLinkChamber.getLocal()), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96 + 3, 4210752);
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.bindTexture("guis/chest.png");
        this.func_73729_b(offsetX, offsetY, 0, 0, this.field_146999_f, this.field_147000_g);
    }
}
