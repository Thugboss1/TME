// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.core.localization.GuiText;
import appeng.container.interfaces.IProgressProvider;
import appeng.container.implementations.ContainerUpgradeable;
import net.minecraft.inventory.Container;
import appeng.tile.misc.TileInscriber;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiProgressBar;
import appeng.container.implementations.ContainerInscriber;
import appeng.client.gui.AEBaseGui;

public class GuiInscriber extends AEBaseGui
{
    private final ContainerInscriber cvc;
    private GuiProgressBar pb;
    
    public GuiInscriber(final InventoryPlayer inventoryPlayer, final TileInscriber te) {
        super(new ContainerInscriber(inventoryPlayer, te));
        this.cvc = (ContainerInscriber)this.field_147002_h;
        this.field_147000_g = 176;
        this.field_146999_f = (this.hasToolbox() ? 246 : 211);
    }
    
    private boolean hasToolbox() {
        return ((ContainerUpgradeable)this.field_147002_h).hasToolbox();
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.pb = new GuiProgressBar(this.cvc, "guis/inscriber.png", 135, 39, 135, 177, 6, 18, GuiProgressBar.Direction.VERTICAL);
        this.field_146292_n.add(this.pb);
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.pb.setFullMsg(this.cvc.getCurrentProgress() * 100 / this.cvc.getMaxProgress() + "%");
        this.field_146289_q.func_78276_b(this.getGuiDisplayName(GuiText.Inscriber.getLocal()), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96 + 3, 4210752);
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.bindTexture("guis/inscriber.png");
        this.pb.field_146128_h = 135 + this.field_147003_i;
        this.pb.field_146129_i = 39 + this.field_147009_r;
        this.func_73729_b(offsetX, offsetY, 0, 0, 177, this.field_147000_g);
        if (this.drawUpgrades()) {
            this.func_73729_b(offsetX + 177, offsetY, 177, 0, 35, 14 + this.cvc.availableUpgrades() * 18);
        }
        if (this.hasToolbox()) {
            this.func_73729_b(offsetX + 178, offsetY + this.field_147000_g - 90, 178, this.field_147000_g - 90, 68, 68);
        }
    }
    
    private boolean drawUpgrades() {
        return true;
    }
}
