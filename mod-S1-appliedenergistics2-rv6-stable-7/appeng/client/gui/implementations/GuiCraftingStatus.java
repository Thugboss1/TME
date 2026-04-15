// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.core.localization.GuiText;
import appeng.core.sync.packets.PacketSwitchGuis;
import java.io.IOException;
import appeng.core.AELog;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketValueConfig;
import appeng.core.sync.network.NetworkHandler;
import org.lwjgl.input.Mouse;
import appeng.api.definitions.IParts;
import appeng.api.definitions.IDefinitions;
import appeng.parts.reporting.PartPatternTerminal;
import appeng.parts.reporting.PartCraftingTerminal;
import appeng.parts.reporting.PartTerminal;
import appeng.helpers.WirelessTerminalGuiObject;
import appeng.api.AEApi;
import appeng.container.implementations.ContainerCraftingCPU;
import appeng.api.storage.ITerminalHost;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import appeng.core.sync.GuiBridge;
import appeng.client.gui.widgets.GuiTabButton;
import net.minecraft.client.gui.GuiButton;
import appeng.container.implementations.ContainerCraftingStatus;

public class GuiCraftingStatus extends GuiCraftingCPU
{
    private final ContainerCraftingStatus status;
    private GuiButton selectCPU;
    private GuiTabButton originalGuiBtn;
    private GuiBridge originalGui;
    private ItemStack myIcon;
    
    public GuiCraftingStatus(final InventoryPlayer inventoryPlayer, final ITerminalHost te) {
        super(new ContainerCraftingStatus(inventoryPlayer, te));
        this.myIcon = ItemStack.field_190927_a;
        this.status = (ContainerCraftingStatus)this.field_147002_h;
        final Object target = this.status.getTarget();
        final IDefinitions definitions = AEApi.instance().definitions();
        final IParts parts = definitions.parts();
        if (target instanceof WirelessTerminalGuiObject) {
            this.myIcon = definitions.items().wirelessTerminal().maybeStack(1).orElse(ItemStack.field_190927_a);
            this.originalGui = GuiBridge.GUI_WIRELESS_TERM;
        }
        if (target instanceof PartTerminal) {
            this.myIcon = parts.terminal().maybeStack(1).orElse(ItemStack.field_190927_a);
            this.originalGui = GuiBridge.GUI_ME;
        }
        if (target instanceof PartCraftingTerminal) {
            this.myIcon = parts.craftingTerminal().maybeStack(1).orElse(ItemStack.field_190927_a);
            this.originalGui = GuiBridge.GUI_CRAFTING_TERMINAL;
        }
        if (target instanceof PartPatternTerminal) {
            this.myIcon = parts.patternTerminal().maybeStack(1).orElse(ItemStack.field_190927_a);
            this.originalGui = GuiBridge.GUI_PATTERN_TERMINAL;
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton btn) throws IOException {
        super.func_146284_a(btn);
        final boolean backwards = Mouse.isButtonDown(1);
        if (btn == this.selectCPU) {
            try {
                NetworkHandler.instance().sendToServer(new PacketValueConfig("Terminal.Cpu", backwards ? "Prev" : "Next"));
            }
            catch (final IOException e) {
                AELog.debug(e);
            }
        }
        if (btn == this.originalGuiBtn) {
            NetworkHandler.instance().sendToServer(new PacketSwitchGuis(this.originalGui));
        }
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.selectCPU = new GuiButton(0, this.field_147003_i + 8, this.field_147009_r + this.field_147000_g - 25, 150, 20, GuiText.CraftingCPU.getLocal() + ": " + GuiText.NoCraftingCPUs);
        this.field_146292_n.add(this.selectCPU);
        if (!this.myIcon.func_190926_b()) {
            this.field_146292_n.add(this.originalGuiBtn = new GuiTabButton(this.field_147003_i + 213, this.field_147009_r - 4, this.myIcon, this.myIcon.func_82833_r(), this.field_146296_j));
            this.originalGuiBtn.setHideEdge(13);
        }
    }
    
    @Override
    public void func_73863_a(final int mouseX, final int mouseY, final float btn) {
        this.updateCPUButtonText();
        super.func_73863_a(mouseX, mouseY, btn);
    }
    
    private void updateCPUButtonText() {
        String btnTextText = GuiText.NoCraftingJobs.getLocal();
        if (this.status.selectedCpu >= 0) {
            if (this.status.myName.length() > 0) {
                final String name = this.status.myName.substring(0, Math.min(20, this.status.myName.length()));
                btnTextText = GuiText.CPUs.getLocal() + ": " + name;
            }
            else {
                btnTextText = GuiText.CPUs.getLocal() + ": #" + this.status.selectedCpu;
            }
        }
        if (this.status.noCPU) {
            btnTextText = GuiText.NoCraftingJobs.getLocal();
        }
        this.selectCPU.field_146126_j = btnTextText;
    }
    
    @Override
    protected String getGuiDisplayName(final String in) {
        return in;
    }
}
