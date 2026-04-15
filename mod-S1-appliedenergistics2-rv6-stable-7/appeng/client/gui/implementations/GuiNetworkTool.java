// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.core.localization.GuiText;
import java.io.IOException;
import appeng.core.AELog;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketValueConfig;
import appeng.core.sync.network.NetworkHandler;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.inventory.Container;
import appeng.container.implementations.ContainerNetworkTool;
import appeng.api.implementations.guiobjects.INetworkTool;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiToggleButton;
import appeng.client.gui.AEBaseGui;

public class GuiNetworkTool extends AEBaseGui
{
    private GuiToggleButton tFacades;
    
    public GuiNetworkTool(final InventoryPlayer inventoryPlayer, final INetworkTool te) {
        super(new ContainerNetworkTool(inventoryPlayer, te));
        this.field_147000_g = 166;
    }
    
    protected void func_146284_a(final GuiButton btn) throws IOException {
        super.func_146284_a(btn);
        try {
            if (btn == this.tFacades) {
                NetworkHandler.instance().sendToServer(new PacketValueConfig("NetworkTool", "Toggle"));
            }
        }
        catch (final IOException e) {
            AELog.debug(e);
        }
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.tFacades = new GuiToggleButton(this.field_147003_i - 18, this.field_147009_r + 8, 23, 22, GuiText.TransparentFacades.getLocal(), GuiText.TransparentFacadesHint.getLocal());
        this.field_146292_n.add(this.tFacades);
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        if (this.tFacades != null) {
            this.tFacades.setState(((ContainerNetworkTool)this.field_147002_h).isFacadeMode());
        }
        this.field_146289_q.func_78276_b(this.getGuiDisplayName(GuiText.NetworkTool.getLocal()), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96 + 3, 4210752);
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.bindTexture("guis/toolbox.png");
        this.func_73729_b(offsetX, offsetY, 0, 0, this.field_146999_f, this.field_147000_g);
    }
}
