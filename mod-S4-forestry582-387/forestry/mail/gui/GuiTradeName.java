// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.gui;

import forestry.api.core.IErrorLogicSource;
import forestry.core.network.IForestryPacketServer;
import forestry.core.utils.NetworkUtil;
import forestry.mail.network.packets.PacketTraderAddressRequest;
import org.apache.commons.lang3.StringUtils;
import forestry.core.render.ColourProperties;
import forestry.core.utils.Translator;
import java.io.IOException;
import net.minecraft.client.gui.GuiTextField;
import forestry.mail.tiles.TileTrader;
import forestry.core.gui.GuiForestry;

public class GuiTradeName extends GuiForestry<ContainerTradeName>
{
    private final TileTrader tile;
    private GuiTextField addressNameField;
    
    public GuiTradeName(final TileTrader tile) {
        super("textures/gui/tradername.png", new ContainerTradeName(tile));
        this.tile = tile;
        this.field_146999_f = 176;
        this.field_147000_g = 90;
        this.addressNameField = new GuiTextField(0, this.field_146289_q, this.field_147003_i + 44, this.field_147009_r + 39, 90, 14);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        (this.addressNameField = new GuiTextField(0, this.field_146289_q, this.field_147003_i + 44, this.field_147009_r + 39, 90, 14)).func_146180_a(((ContainerTradeName)this.container).getAddress().getName());
        this.addressNameField.func_146195_b(true);
    }
    
    @Override
    protected void func_73869_a(final char eventCharacter, final int eventKey) throws IOException {
        if (this.addressNameField.func_146206_l()) {
            if (eventKey == 28) {
                this.setAddress();
            }
            else {
                this.addressNameField.func_146201_a(eventCharacter, eventKey);
            }
            return;
        }
        super.func_73869_a(eventCharacter, eventKey);
    }
    
    @Override
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        this.addressNameField.func_146192_a(mouseX, mouseY, mouseButton);
    }
    
    @Override
    protected void func_146976_a(final float var1, final int var2, final int var3) {
        super.func_146976_a(var1, var2, var3);
        final String prompt = Translator.translateToLocal("for.gui.mail.nametrader");
        this.textLayout.startPage();
        this.textLayout.newLine();
        this.textLayout.drawCenteredLine(prompt, 0, ColourProperties.INSTANCE.get("gui.mail.text"));
        this.textLayout.endPage();
        this.addressNameField.func_146194_f();
    }
    
    @Override
    public void func_146281_b() {
        super.func_146281_b();
        this.setAddress();
    }
    
    private void setAddress() {
        final String address = this.addressNameField.func_146179_b();
        if (StringUtils.isNotBlank((CharSequence)address)) {
            final PacketTraderAddressRequest packet = new PacketTraderAddressRequest(this.tile, address);
            NetworkUtil.sendToServer(packet);
        }
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
    }
}
