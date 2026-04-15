// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.core.AELog;
import appeng.core.sync.packets.PacketValueConfig;
import java.io.IOException;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketSwitchGuis;
import appeng.core.sync.network.NetworkHandler;
import appeng.core.localization.GuiText;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.GuiTextField;
import appeng.core.AEConfig;
import net.minecraft.inventory.Container;
import appeng.container.implementations.ContainerPriority;
import appeng.helpers.IPriorityHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.core.sync.GuiBridge;
import net.minecraft.client.gui.GuiButton;
import appeng.client.gui.widgets.GuiTabButton;
import appeng.client.gui.widgets.GuiNumberBox;
import appeng.client.gui.AEBaseGui;

public class GuiPriority extends AEBaseGui
{
    private GuiNumberBox priority;
    private GuiTabButton originalGuiBtn;
    private GuiButton plus1;
    private GuiButton plus10;
    private GuiButton plus100;
    private GuiButton plus1000;
    private GuiButton minus1;
    private GuiButton minus10;
    private GuiButton minus100;
    private GuiButton minus1000;
    private GuiBridge OriginalGui;
    
    public GuiPriority(final InventoryPlayer inventoryPlayer, final IPriorityHost te) {
        super(new ContainerPriority(inventoryPlayer, te));
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        final int a = AEConfig.instance().priorityByStacksAmounts(0);
        final int b = AEConfig.instance().priorityByStacksAmounts(1);
        final int c = AEConfig.instance().priorityByStacksAmounts(2);
        final int d = AEConfig.instance().priorityByStacksAmounts(3);
        this.field_146292_n.add(this.plus1 = new GuiButton(0, this.field_147003_i + 20, this.field_147009_r + 32, 22, 20, "+" + a));
        this.field_146292_n.add(this.plus10 = new GuiButton(0, this.field_147003_i + 48, this.field_147009_r + 32, 28, 20, "+" + b));
        this.field_146292_n.add(this.plus100 = new GuiButton(0, this.field_147003_i + 82, this.field_147009_r + 32, 32, 20, "+" + c));
        this.field_146292_n.add(this.plus1000 = new GuiButton(0, this.field_147003_i + 120, this.field_147009_r + 32, 38, 20, "+" + d));
        this.field_146292_n.add(this.minus1 = new GuiButton(0, this.field_147003_i + 20, this.field_147009_r + 69, 22, 20, "-" + a));
        this.field_146292_n.add(this.minus10 = new GuiButton(0, this.field_147003_i + 48, this.field_147009_r + 69, 28, 20, "-" + b));
        this.field_146292_n.add(this.minus100 = new GuiButton(0, this.field_147003_i + 82, this.field_147009_r + 69, 32, 20, "-" + c));
        this.field_146292_n.add(this.minus1000 = new GuiButton(0, this.field_147003_i + 120, this.field_147009_r + 69, 38, 20, "-" + d));
        final ContainerPriority con = (ContainerPriority)this.field_147002_h;
        final ItemStack myIcon = con.getPriorityHost().getItemStackRepresentation();
        this.OriginalGui = con.getPriorityHost().getGuiBridge();
        if (this.OriginalGui != null && !myIcon.func_190926_b()) {
            this.field_146292_n.add(this.originalGuiBtn = new GuiTabButton(this.field_147003_i + 154, this.field_147009_r, myIcon, myIcon.func_82833_r(), this.field_146296_j));
        }
        (this.priority = new GuiNumberBox(this.field_146289_q, this.field_147003_i + 62, this.field_147009_r + 57, 59, this.field_146289_q.field_78288_b, Long.class)).func_146185_a(false);
        this.priority.func_146203_f(16);
        this.priority.func_146193_g(16777215);
        this.priority.func_146189_e(true);
        this.priority.func_146195_b(true);
        ((ContainerPriority)this.field_147002_h).setTextField(this.priority);
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(GuiText.Priority.getLocal(), 8, 6, 4210752);
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.bindTexture("guis/priority.png");
        this.func_73729_b(offsetX, offsetY, 0, 0, this.field_146999_f, this.field_147000_g);
        this.priority.func_146194_f();
    }
    
    protected void func_146284_a(final GuiButton btn) throws IOException {
        super.func_146284_a(btn);
        if (btn == this.originalGuiBtn) {
            NetworkHandler.instance().sendToServer(new PacketSwitchGuis(this.OriginalGui));
        }
        final boolean isPlus = btn == this.plus1 || btn == this.plus10 || btn == this.plus100 || btn == this.plus1000;
        final boolean isMinus = btn == this.minus1 || btn == this.minus10 || btn == this.minus100 || btn == this.minus1000;
        if (isPlus || isMinus) {
            this.addQty(this.getQty(btn));
        }
    }
    
    private void addQty(final int i) {
        try {
            String out = this.priority.func_146179_b();
            boolean fixed = false;
            while (out.startsWith("0") && out.length() > 1) {
                out = out.substring(1);
                fixed = true;
            }
            if (fixed) {
                this.priority.func_146180_a(out);
            }
            if (out.isEmpty()) {
                out = "0";
            }
            long result = Long.parseLong(out);
            result += i;
            this.priority.func_146180_a(out = Long.toString(result));
            NetworkHandler.instance().sendToServer(new PacketValueConfig("PriorityHost.Priority", out));
        }
        catch (final NumberFormatException e) {
            this.priority.func_146180_a("0");
        }
        catch (final IOException e2) {
            AELog.debug(e2);
        }
    }
    
    protected void func_73869_a(final char character, final int key) throws IOException {
        if (!this.func_146983_a(key)) {
            if ((key == 211 || key == 205 || key == 203 || key == 14 || character == '-' || Character.isDigit(character)) && this.priority.func_146201_a(character, key)) {
                try {
                    String out = this.priority.func_146179_b();
                    boolean fixed = false;
                    while (out.startsWith("0") && out.length() > 1) {
                        out = out.substring(1);
                        fixed = true;
                    }
                    if (fixed) {
                        this.priority.func_146180_a(out);
                    }
                    if (out.isEmpty()) {
                        out = "0";
                    }
                    NetworkHandler.instance().sendToServer(new PacketValueConfig("PriorityHost.Priority", out));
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
    
    protected String getBackground() {
        return "guis/priority.png";
    }
}
