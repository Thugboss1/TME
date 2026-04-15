// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.core.sync.packets.PacketCraftRequest;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketSwitchGuis;
import appeng.core.sync.network.NetworkHandler;
import java.io.IOException;
import appeng.api.definitions.IParts;
import appeng.api.definitions.IDefinitions;
import appeng.parts.reporting.PartPatternTerminal;
import appeng.parts.reporting.PartCraftingTerminal;
import appeng.parts.reporting.PartTerminal;
import net.minecraft.item.ItemStack;
import appeng.helpers.WirelessTerminalGuiObject;
import appeng.api.AEApi;
import appeng.container.AEBaseContainer;
import appeng.core.localization.GuiText;
import appeng.core.AEConfig;
import net.minecraft.inventory.Container;
import appeng.container.implementations.ContainerCraftAmount;
import appeng.api.storage.ITerminalHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.core.sync.GuiBridge;
import net.minecraft.client.gui.GuiButton;
import appeng.client.gui.widgets.GuiTabButton;
import appeng.client.gui.widgets.GuiNumberBox;
import appeng.client.gui.AEBaseGui;

public class GuiCraftAmount extends AEBaseGui
{
    private GuiNumberBox amountToCraft;
    private GuiTabButton originalGuiBtn;
    private GuiButton next;
    private GuiButton plus1;
    private GuiButton plus10;
    private GuiButton plus100;
    private GuiButton plus1000;
    private GuiButton minus1;
    private GuiButton minus10;
    private GuiButton minus100;
    private GuiButton minus1000;
    private GuiBridge originalGui;
    
    public GuiCraftAmount(final InventoryPlayer inventoryPlayer, final ITerminalHost te) {
        super(new ContainerCraftAmount(inventoryPlayer, te));
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        final int a = AEConfig.instance().craftItemsByStackAmounts(0);
        final int b = AEConfig.instance().craftItemsByStackAmounts(1);
        final int c = AEConfig.instance().craftItemsByStackAmounts(2);
        final int d = AEConfig.instance().craftItemsByStackAmounts(3);
        this.field_146292_n.add(this.plus1 = new GuiButton(0, this.field_147003_i + 20, this.field_147009_r + 26, 22, 20, "+" + a));
        this.field_146292_n.add(this.plus10 = new GuiButton(0, this.field_147003_i + 48, this.field_147009_r + 26, 28, 20, "+" + b));
        this.field_146292_n.add(this.plus100 = new GuiButton(0, this.field_147003_i + 82, this.field_147009_r + 26, 32, 20, "+" + c));
        this.field_146292_n.add(this.plus1000 = new GuiButton(0, this.field_147003_i + 120, this.field_147009_r + 26, 38, 20, "+" + d));
        this.field_146292_n.add(this.minus1 = new GuiButton(0, this.field_147003_i + 20, this.field_147009_r + 75, 22, 20, "-" + a));
        this.field_146292_n.add(this.minus10 = new GuiButton(0, this.field_147003_i + 48, this.field_147009_r + 75, 28, 20, "-" + b));
        this.field_146292_n.add(this.minus100 = new GuiButton(0, this.field_147003_i + 82, this.field_147009_r + 75, 32, 20, "-" + c));
        this.field_146292_n.add(this.minus1000 = new GuiButton(0, this.field_147003_i + 120, this.field_147009_r + 75, 38, 20, "-" + d));
        this.field_146292_n.add(this.next = new GuiButton(0, this.field_147003_i + 128, this.field_147009_r + 51, 38, 20, GuiText.Next.getLocal()));
        ItemStack myIcon = null;
        final Object target = ((AEBaseContainer)this.field_147002_h).getTarget();
        final IDefinitions definitions = AEApi.instance().definitions();
        final IParts parts = definitions.parts();
        if (target instanceof WirelessTerminalGuiObject) {
            myIcon = definitions.items().wirelessTerminal().maybeStack(1).orElse(myIcon);
            this.originalGui = GuiBridge.GUI_WIRELESS_TERM;
        }
        if (target instanceof PartTerminal) {
            myIcon = parts.terminal().maybeStack(1).orElse(ItemStack.field_190927_a);
            this.originalGui = GuiBridge.GUI_ME;
        }
        if (target instanceof PartCraftingTerminal) {
            myIcon = parts.craftingTerminal().maybeStack(1).orElse(ItemStack.field_190927_a);
            this.originalGui = GuiBridge.GUI_CRAFTING_TERMINAL;
        }
        if (target instanceof PartPatternTerminal) {
            myIcon = parts.patternTerminal().maybeStack(1).orElse(ItemStack.field_190927_a);
            this.originalGui = GuiBridge.GUI_PATTERN_TERMINAL;
        }
        if (this.originalGui != null && !myIcon.func_190926_b()) {
            this.field_146292_n.add(this.originalGuiBtn = new GuiTabButton(this.field_147003_i + 154, this.field_147009_r, myIcon, myIcon.func_82833_r(), this.field_146296_j));
        }
        (this.amountToCraft = new GuiNumberBox(this.field_146289_q, this.field_147003_i + 62, this.field_147009_r + 57, 59, this.field_146289_q.field_78288_b, Integer.class)).func_146185_a(false);
        this.amountToCraft.func_146203_f(16);
        this.amountToCraft.func_146193_g(16777215);
        this.amountToCraft.func_146189_e(true);
        this.amountToCraft.func_146195_b(true);
        this.amountToCraft.func_146180_a("1");
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(GuiText.SelectAmount.getLocal(), 8, 6, 4210752);
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.next.field_146126_j = (func_146272_n() ? GuiText.Start.getLocal() : GuiText.Next.getLocal());
        this.bindTexture("guis/craft_amt.png");
        this.func_73729_b(offsetX, offsetY, 0, 0, this.field_146999_f, this.field_147000_g);
        try {
            Long.parseLong(this.amountToCraft.func_146179_b());
            this.next.field_146124_l = !this.amountToCraft.func_146179_b().isEmpty();
        }
        catch (final NumberFormatException e) {
            this.next.field_146124_l = false;
        }
        this.amountToCraft.func_146194_f();
    }
    
    protected void func_73869_a(final char character, final int key) throws IOException {
        if (!this.func_146983_a(key)) {
            if (key == 28) {
                this.func_146284_a(this.next);
            }
            if ((key == 211 || key == 205 || key == 203 || key == 14 || character == '-' || Character.isDigit(character)) && this.amountToCraft.func_146201_a(character, key)) {
                try {
                    String out = this.amountToCraft.func_146179_b();
                    boolean fixed = false;
                    while (out.startsWith("0") && out.length() > 1) {
                        out = out.substring(1);
                        fixed = true;
                    }
                    if (fixed) {
                        this.amountToCraft.func_146180_a(out);
                    }
                    if (out.isEmpty()) {
                        out = "0";
                    }
                    final long result = Long.parseLong(out);
                    if (result < 0L) {
                        this.amountToCraft.func_146180_a("1");
                    }
                }
                catch (final NumberFormatException ex) {}
            }
            else {
                super.func_73869_a(character, key);
            }
        }
    }
    
    protected void func_146284_a(final GuiButton btn) throws IOException {
        super.func_146284_a(btn);
        try {
            if (btn == this.originalGuiBtn) {
                NetworkHandler.instance().sendToServer(new PacketSwitchGuis(this.originalGui));
            }
            if (btn == this.next) {
                NetworkHandler.instance().sendToServer(new PacketCraftRequest(Integer.parseInt(this.amountToCraft.func_146179_b()), func_146272_n()));
            }
        }
        catch (final NumberFormatException e) {
            this.amountToCraft.func_146180_a("1");
        }
        final boolean isPlus = btn == this.plus1 || btn == this.plus10 || btn == this.plus100 || btn == this.plus1000;
        final boolean isMinus = btn == this.minus1 || btn == this.minus10 || btn == this.minus100 || btn == this.minus1000;
        if (isPlus || isMinus) {
            this.addQty(this.getQty(btn));
        }
    }
    
    private void addQty(final int i) {
        try {
            String out = this.amountToCraft.func_146179_b();
            boolean fixed = false;
            while (out.startsWith("0") && out.length() > 1) {
                out = out.substring(1);
                fixed = true;
            }
            if (fixed) {
                this.amountToCraft.func_146180_a(out);
            }
            if (out.isEmpty()) {
                out = "0";
            }
            long result = Integer.parseInt(out);
            if (result == 1L && i > 1) {
                result = 0L;
            }
            result += i;
            if (result < 1L) {
                result = 1L;
            }
            out = Long.toString(result);
            Integer.parseInt(out);
            this.amountToCraft.func_146180_a(out);
        }
        catch (final NumberFormatException ex) {}
    }
    
    protected String getBackground() {
        return "guis/craftAmt.png";
    }
}
