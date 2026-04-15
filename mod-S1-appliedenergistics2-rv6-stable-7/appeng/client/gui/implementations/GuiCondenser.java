// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.container.interfaces.IProgressProvider;
import appeng.core.localization.GuiText;
import java.io.IOException;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketConfigButton;
import appeng.api.config.Settings;
import appeng.core.sync.network.NetworkHandler;
import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.inventory.Container;
import appeng.tile.misc.TileCondenser;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiImgButton;
import appeng.client.gui.widgets.GuiProgressBar;
import appeng.container.implementations.ContainerCondenser;
import appeng.client.gui.AEBaseGui;

public class GuiCondenser extends AEBaseGui
{
    private final ContainerCondenser cvc;
    private GuiProgressBar pb;
    private GuiImgButton mode;
    
    public GuiCondenser(final InventoryPlayer inventoryPlayer, final TileCondenser te) {
        super(new ContainerCondenser(inventoryPlayer, te));
        this.cvc = (ContainerCondenser)this.field_147002_h;
        this.field_147000_g = 197;
    }
    
    protected void func_146284_a(final GuiButton btn) throws IOException {
        super.func_146284_a(btn);
        final boolean backwards = Mouse.isButtonDown(1);
        if (this.mode == btn) {
            NetworkHandler.instance().sendToServer(new PacketConfigButton(Settings.CONDENSER_OUTPUT, backwards));
        }
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.pb = new GuiProgressBar(this.cvc, "guis/condenser.png", 120 + this.field_147003_i, 25 + this.field_147009_r, 178, 25, 6, 18, GuiProgressBar.Direction.VERTICAL, GuiText.StoredEnergy.getLocal());
        this.mode = new GuiImgButton(128 + this.field_147003_i, 52 + this.field_147009_r, Settings.CONDENSER_OUTPUT, this.cvc.getOutput());
        this.field_146292_n.add(this.pb);
        this.field_146292_n.add(this.mode);
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.getGuiDisplayName(GuiText.Condenser.getLocal()), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96 + 3, 4210752);
        this.mode.set(this.cvc.getOutput());
        this.mode.setFillVar(String.valueOf(this.cvc.getOutput().requiredPower));
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.bindTexture("guis/condenser.png");
        this.func_73729_b(offsetX, offsetY, 0, 0, this.field_146999_f, this.field_147000_g);
    }
}
