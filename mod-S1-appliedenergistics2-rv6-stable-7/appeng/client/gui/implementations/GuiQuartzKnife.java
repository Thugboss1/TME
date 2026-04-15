// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import java.io.IOException;
import appeng.core.AELog;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketValueConfig;
import appeng.core.sync.network.NetworkHandler;
import appeng.core.localization.GuiText;
import net.minecraft.inventory.Container;
import appeng.container.implementations.ContainerQuartzKnife;
import appeng.items.contents.QuartzKnifeObj;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.gui.GuiTextField;
import appeng.client.gui.AEBaseGui;

public class GuiQuartzKnife extends AEBaseGui
{
    private GuiTextField name;
    
    public GuiQuartzKnife(final InventoryPlayer inventoryPlayer, final QuartzKnifeObj te) {
        super(new ContainerQuartzKnife(inventoryPlayer, te));
        this.field_147000_g = 184;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        (this.name = new GuiTextField(0, this.field_146289_q, this.field_147003_i + 24, this.field_147009_r + 32, 79, this.field_146289_q.field_78288_b)).func_146185_a(false);
        this.name.func_146203_f(32);
        this.name.func_146193_g(16777215);
        this.name.func_146189_e(true);
        this.name.func_146195_b(true);
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.getGuiDisplayName(GuiText.QuartzCuttingKnife.getLocal()), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96 + 3, 4210752);
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.bindTexture("guis/quartzknife.png");
        this.func_73729_b(offsetX, offsetY, 0, 0, this.field_146999_f, this.field_147000_g);
        this.name.func_146194_f();
    }
    
    protected void func_73869_a(final char character, final int key) throws IOException {
        if (this.name.func_146201_a(character, key)) {
            try {
                final String Out = this.name.func_146179_b();
                ((ContainerQuartzKnife)this.field_147002_h).setName(Out);
                NetworkHandler.instance().sendToServer(new PacketValueConfig("QuartzKnife.Name", Out));
            }
            catch (final IOException e) {
                AELog.debug(e);
            }
        }
        else {
            super.func_73869_a(character, key);
        }
    }
}
