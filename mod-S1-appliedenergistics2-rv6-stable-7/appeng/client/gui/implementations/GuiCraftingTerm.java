// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.core.localization.GuiText;
import appeng.api.config.ActionItems;
import appeng.api.config.Settings;
import java.util.Iterator;
import net.minecraft.inventory.Container;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.network.NetworkHandler;
import appeng.core.sync.packets.PacketInventoryAction;
import appeng.helpers.InventoryAction;
import net.minecraft.inventory.Slot;
import appeng.container.slot.SlotCraftingMatrix;
import net.minecraft.client.gui.GuiButton;
import appeng.container.implementations.ContainerMEMonitorable;
import appeng.container.implementations.ContainerCraftingTerm;
import appeng.api.storage.ITerminalHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiImgButton;

public class GuiCraftingTerm extends GuiMEMonitorable
{
    private GuiImgButton clearBtn;
    
    public GuiCraftingTerm(final InventoryPlayer inventoryPlayer, final ITerminalHost te) {
        super(inventoryPlayer, te, new ContainerCraftingTerm(inventoryPlayer, te));
        this.setReservedSpace(73);
    }
    
    @Override
    protected void func_146284_a(final GuiButton btn) {
        super.func_146284_a(btn);
        if (this.clearBtn == btn) {
            Slot s = null;
            final Container c = this.field_147002_h;
            for (final Object j : c.field_75151_b) {
                if (j instanceof SlotCraftingMatrix) {
                    s = (Slot)j;
                }
            }
            if (s != null) {
                final PacketInventoryAction p = new PacketInventoryAction(InventoryAction.MOVE_REGION, s.field_75222_d, 0L);
                NetworkHandler.instance().sendToServer(p);
            }
        }
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.add(this.clearBtn = new GuiImgButton(this.field_147003_i + 92, this.field_147009_r + this.field_147000_g - 156, Settings.ACTIONS, ActionItems.STASH));
        this.clearBtn.setHalfSize(true);
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        super.drawFG(offsetX, offsetY, mouseX, mouseY);
        this.field_146289_q.func_78276_b(GuiText.CraftingTerminal.getLocal(), 8, this.field_147000_g - 96 + 1 - this.getReservedSpace(), 4210752);
    }
    
    @Override
    protected String getBackground() {
        return "guis/crafting.png";
    }
}
