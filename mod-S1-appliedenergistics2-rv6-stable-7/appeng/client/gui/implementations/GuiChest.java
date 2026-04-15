// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.core.localization.GuiText;
import java.io.IOException;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketSwitchGuis;
import appeng.core.sync.GuiBridge;
import appeng.core.sync.network.NetworkHandler;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.inventory.Container;
import appeng.container.implementations.ContainerChest;
import appeng.tile.storage.TileChest;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiTabButton;
import appeng.client.gui.AEBaseGui;

public class GuiChest extends AEBaseGui
{
    private GuiTabButton priority;
    
    public GuiChest(final InventoryPlayer inventoryPlayer, final TileChest te) {
        super(new ContainerChest(inventoryPlayer, te));
        this.field_147000_g = 166;
    }
    
    protected void func_146284_a(final GuiButton par1GuiButton) throws IOException {
        super.func_146284_a(par1GuiButton);
        if (par1GuiButton == this.priority) {
            NetworkHandler.instance().sendToServer(new PacketSwitchGuis(GuiBridge.GUI_PRIORITY));
        }
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.add(this.priority = new GuiTabButton(this.field_147003_i + 154, this.field_147009_r, 66, GuiText.Priority.getLocal(), this.field_146296_j));
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.getGuiDisplayName(GuiText.Chest.getLocal()), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96 + 3, 4210752);
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.bindTexture("guis/chest.png");
        this.func_73729_b(offsetX, offsetY, 0, 0, this.field_146999_f, this.field_147000_g);
    }
}
