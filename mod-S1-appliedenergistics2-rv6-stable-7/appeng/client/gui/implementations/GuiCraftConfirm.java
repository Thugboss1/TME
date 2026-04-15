// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.core.sync.packets.PacketSwitchGuis;
import appeng.core.AELog;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketValueConfig;
import appeng.core.sync.network.NetworkHandler;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import com.google.common.base.Joiner;
import appeng.util.Platform;
import net.minecraft.client.renderer.GlStateManager;
import java.text.NumberFormat;
import appeng.core.localization.GuiText;
import appeng.parts.reporting.PartPatternTerminal;
import appeng.parts.reporting.PartCraftingTerminal;
import appeng.parts.reporting.PartTerminal;
import appeng.helpers.WirelessTerminalGuiObject;
import appeng.client.gui.widgets.GuiScrollbar;
import java.util.ArrayList;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import net.minecraft.inventory.Container;
import appeng.api.storage.ITerminalHost;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.gui.GuiButton;
import appeng.core.sync.GuiBridge;
import java.util.List;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.data.IItemList;
import appeng.container.implementations.ContainerCraftConfirm;
import appeng.client.gui.AEBaseGui;

public class GuiCraftConfirm extends AEBaseGui
{
    private final ContainerCraftConfirm ccc;
    private final int rows = 5;
    private final IItemList<IAEItemStack> storage;
    private final IItemList<IAEItemStack> pending;
    private final IItemList<IAEItemStack> missing;
    private final List<IAEItemStack> visual;
    private GuiBridge OriginalGui;
    private GuiButton cancel;
    private GuiButton start;
    private GuiButton selectCPU;
    private int tooltip;
    
    public GuiCraftConfirm(final InventoryPlayer inventoryPlayer, final ITerminalHost te) {
        super(new ContainerCraftConfirm(inventoryPlayer, te));
        this.storage = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.pending = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.missing = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.visual = new ArrayList<IAEItemStack>();
        this.tooltip = -1;
        this.field_146999_f = 238;
        this.field_147000_g = 206;
        final GuiScrollbar scrollbar = new GuiScrollbar();
        this.setScrollBar(scrollbar);
        this.ccc = (ContainerCraftConfirm)this.field_147002_h;
        if (te instanceof WirelessTerminalGuiObject) {
            this.OriginalGui = GuiBridge.GUI_WIRELESS_TERM;
        }
        if (te instanceof PartTerminal) {
            this.OriginalGui = GuiBridge.GUI_ME;
        }
        if (te instanceof PartCraftingTerminal) {
            this.OriginalGui = GuiBridge.GUI_CRAFTING_TERMINAL;
        }
        if (te instanceof PartPatternTerminal) {
            this.OriginalGui = GuiBridge.GUI_PATTERN_TERMINAL;
        }
    }
    
    boolean isAutoStart() {
        return ((ContainerCraftConfirm)this.field_147002_h).isAutoStart();
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.start = new GuiButton(0, this.field_147003_i + 162, this.field_147009_r + this.field_147000_g - 25, 50, 20, GuiText.Start.getLocal());
        this.start.field_146124_l = false;
        this.field_146292_n.add(this.start);
        this.selectCPU = new GuiButton(0, this.field_147003_i + 19, this.field_147009_r + this.field_147000_g - 68, 180, 20, GuiText.CraftingCPU.getLocal() + ": " + GuiText.Automatic);
        this.selectCPU.field_146124_l = false;
        this.field_146292_n.add(this.selectCPU);
        if (this.OriginalGui != null) {
            this.cancel = new GuiButton(0, this.field_147003_i + 6, this.field_147009_r + this.field_147000_g - 25, 50, 20, GuiText.Cancel.getLocal());
        }
        this.field_146292_n.add(this.cancel);
    }
    
    @Override
    public void func_73863_a(final int mouseX, final int mouseY, final float btn) {
        this.updateCPUButtonText();
        this.start.field_146124_l = (!this.ccc.hasNoCPU() && !this.isSimulation());
        this.selectCPU.field_146124_l = !this.isSimulation();
        final int gx = (this.field_146294_l - this.field_146999_f) / 2;
        final int gy = (this.field_146295_m - this.field_147000_g) / 2;
        this.tooltip = -1;
        final int offY = 23;
        int y = 0;
        int x = 0;
        for (int z = 0; z <= 20; ++z) {
            final int minX = gx + 9 + x * 67;
            final int minY = gy + 22 + y * 23;
            if (minX < mouseX && minX + 67 > mouseX && minY < mouseY && minY + 23 - 2 > mouseY) {
                this.tooltip = z;
                break;
            }
            if (++x > 2) {
                ++y;
                x = 0;
            }
        }
        super.func_73863_a(mouseX, mouseY, btn);
    }
    
    private void updateCPUButtonText() {
        String btnTextText = GuiText.CraftingCPU.getLocal() + ": " + GuiText.Automatic.getLocal();
        if (this.ccc.getSelectedCpu() >= 0) {
            if (this.ccc.getName().length() > 0) {
                final String name = this.ccc.getName().substring(0, Math.min(20, this.ccc.getName().length()));
                btnTextText = GuiText.CraftingCPU.getLocal() + ": " + name;
            }
            else {
                btnTextText = GuiText.CraftingCPU.getLocal() + ": #" + this.ccc.getSelectedCpu();
            }
        }
        if (this.ccc.hasNoCPU()) {
            btnTextText = GuiText.NoCraftingCPUs.getLocal();
        }
        this.selectCPU.field_146126_j = btnTextText;
    }
    
    private boolean isSimulation() {
        return ((ContainerCraftConfirm)this.field_147002_h).isSimulation();
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        final long BytesUsed = this.ccc.getUsedBytes();
        final String byteUsed = NumberFormat.getInstance().format(BytesUsed);
        final String Add = (BytesUsed > 0L) ? (byteUsed + ' ' + GuiText.BytesUsed.getLocal()) : GuiText.CalculatingWait.getLocal();
        this.field_146289_q.func_78276_b(GuiText.CraftingPlan.getLocal() + " - " + Add, 8, 7, 4210752);
        String dsp = null;
        if (this.isSimulation()) {
            dsp = GuiText.Simulation.getLocal();
        }
        else {
            dsp = ((this.ccc.getCpuAvailableBytes() > 0L) ? (GuiText.Bytes.getLocal() + ": " + this.ccc.getCpuAvailableBytes() + " : " + GuiText.CoProcessors.getLocal() + ": " + this.ccc.getCpuCoProcessors()) : (GuiText.Bytes.getLocal() + ": N/A : " + GuiText.CoProcessors.getLocal() + ": N/A"));
        }
        final int offset = (219 - this.field_146289_q.func_78256_a(dsp)) / 2;
        this.field_146289_q.func_78276_b(dsp, offset, 165, 4210752);
        final int sectionLength = 67;
        int x = 0;
        int y = 0;
        final int xo = 9;
        final int yo = 22;
        final int n;
        final int viewStart = n = this.getScrollBar().getCurrentScroll() * 3;
        final int n2 = 3;
        this.getClass();
        final int viewEnd = n + n2 * 5;
        String dspToolTip = "";
        final List<String> lineList = new ArrayList<String>();
        int toolPosX = 0;
        int toolPosY = 0;
        final int offY = 23;
        for (int z = viewStart; z < Math.min(viewEnd, this.visual.size()); ++z) {
            final IAEItemStack refStack = this.visual.get(z);
            if (refStack != null) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179139_a(0.5, 0.5, 0.5);
                final IAEItemStack stored = this.storage.findPrecise(refStack);
                final IAEItemStack pendingStack = this.pending.findPrecise(refStack);
                final IAEItemStack missingStack = this.missing.findPrecise(refStack);
                int lines = 0;
                if (stored != null && stored.getStackSize() > 0L) {
                    ++lines;
                }
                if (missingStack != null && missingStack.getStackSize() > 0L) {
                    ++lines;
                }
                if (pendingStack != null && pendingStack.getStackSize() > 0L) {
                    ++lines;
                }
                final int negY = (lines - 1) * 5 / 2;
                int downY = 0;
                if (stored != null && stored.getStackSize() > 0L) {
                    String str = Long.toString(stored.getStackSize());
                    if (stored.getStackSize() >= 10000L) {
                        str = Long.toString(stored.getStackSize() / 1000L) + 'k';
                    }
                    if (stored.getStackSize() >= 10000000L) {
                        str = Long.toString(stored.getStackSize() / 1000000L) + 'm';
                    }
                    str = GuiText.FromStorage.getLocal() + ": " + str;
                    final int w = 4 + this.field_146289_q.func_78256_a(str);
                    this.field_146289_q.func_78276_b(str, (int)((x * 68 + 9 + 67 - 19 - w * 0.5) * 2.0), (y * 23 + 22 + 6 - negY + downY) * 2, 4210752);
                    if (this.tooltip == z - viewStart) {
                        lineList.add(GuiText.FromStorage.getLocal() + ": " + Long.toString(stored.getStackSize()));
                    }
                    downY += 5;
                }
                boolean red = false;
                if (missingStack != null && missingStack.getStackSize() > 0L) {
                    String str2 = Long.toString(missingStack.getStackSize());
                    if (missingStack.getStackSize() >= 10000L) {
                        str2 = Long.toString(missingStack.getStackSize() / 1000L) + 'k';
                    }
                    if (missingStack.getStackSize() >= 10000000L) {
                        str2 = Long.toString(missingStack.getStackSize() / 1000000L) + 'm';
                    }
                    str2 = GuiText.Missing.getLocal() + ": " + str2;
                    final int w2 = 4 + this.field_146289_q.func_78256_a(str2);
                    this.field_146289_q.func_78276_b(str2, (int)((x * 68 + 9 + 67 - 19 - w2 * 0.5) * 2.0), (y * 23 + 22 + 6 - negY + downY) * 2, 4210752);
                    if (this.tooltip == z - viewStart) {
                        lineList.add(GuiText.Missing.getLocal() + ": " + Long.toString(missingStack.getStackSize()));
                    }
                    red = true;
                    downY += 5;
                }
                if (pendingStack != null && pendingStack.getStackSize() > 0L) {
                    String str2 = Long.toString(pendingStack.getStackSize());
                    if (pendingStack.getStackSize() >= 10000L) {
                        str2 = Long.toString(pendingStack.getStackSize() / 1000L) + 'k';
                    }
                    if (pendingStack.getStackSize() >= 10000000L) {
                        str2 = Long.toString(pendingStack.getStackSize() / 1000000L) + 'm';
                    }
                    str2 = GuiText.ToCraft.getLocal() + ": " + str2;
                    final int w2 = 4 + this.field_146289_q.func_78256_a(str2);
                    this.field_146289_q.func_78276_b(str2, (int)((x * 68 + 9 + 67 - 19 - w2 * 0.5) * 2.0), (y * 23 + 22 + 6 - negY + downY) * 2, 4210752);
                    if (this.tooltip == z - viewStart) {
                        lineList.add(GuiText.ToCraft.getLocal() + ": " + Long.toString(pendingStack.getStackSize()));
                    }
                }
                GlStateManager.func_179121_F();
                final int posX = x * 68 + 9 + 67 - 19;
                final int posY = y * 23 + 22;
                final ItemStack is = refStack.asItemStackRepresentation();
                if (this.tooltip == z - viewStart) {
                    dspToolTip = Platform.getItemDisplayName(refStack);
                    if (lineList.size() > 0) {
                        dspToolTip = dspToolTip + '\n' + Joiner.on("\n").join((Iterable)lineList);
                    }
                    toolPosX = x * 68 + 9 + 67 - 8;
                    toolPosY = y * 23 + 22;
                }
                this.drawItem(posX, posY, is);
                if (red) {
                    final int startX = x * 68 + 9;
                    final int startY = posY - 4;
                    func_73734_a(startX, startY, startX + 67, startY + 23, 452919296);
                }
                if (++x > 2) {
                    ++y;
                    x = 0;
                }
            }
        }
        if (this.tooltip >= 0 && !dspToolTip.isEmpty()) {
            this.drawTooltip(toolPosX, toolPosY + 10, dspToolTip);
        }
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.setScrollBar();
        this.bindTexture("guis/craftingreport.png");
        this.func_73729_b(offsetX, offsetY, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    private void setScrollBar() {
        final int size = this.visual.size();
        this.getScrollBar().setTop(19).setLeft(218).setHeight(114);
        final GuiScrollbar scrollBar = this.getScrollBar();
        final int min = 0;
        final int n = (size + 2) / 3;
        this.getClass();
        scrollBar.setRange(min, n - 5, 1);
    }
    
    public void postUpdate(final List<IAEItemStack> list, final byte ref) {
        switch (ref) {
            case 0: {
                for (final IAEItemStack l : list) {
                    this.handleInput(this.storage, l);
                }
                break;
            }
            case 1: {
                for (final IAEItemStack l : list) {
                    this.handleInput(this.pending, l);
                }
                break;
            }
            case 2: {
                for (final IAEItemStack l : list) {
                    this.handleInput(this.missing, l);
                }
                break;
            }
        }
        for (final IAEItemStack l : list) {
            final long amt = this.getTotal(l);
            if (amt <= 0L) {
                this.deleteVisualStack(l);
            }
            else {
                final IAEItemStack is = this.findVisualStack(l);
                is.setStackSize(amt);
            }
        }
        this.setScrollBar();
    }
    
    private void handleInput(final IItemList<IAEItemStack> s, final IAEItemStack l) {
        IAEItemStack a = s.findPrecise(l);
        if (l.getStackSize() <= 0L) {
            if (a != null) {
                a.reset();
            }
        }
        else {
            if (a == null) {
                s.add(l.copy());
                a = s.findPrecise(l);
            }
            if (a != null) {
                a.setStackSize(l.getStackSize());
            }
        }
    }
    
    private long getTotal(final IAEItemStack is) {
        final IAEItemStack a = this.storage.findPrecise(is);
        final IAEItemStack c = this.pending.findPrecise(is);
        final IAEItemStack m = this.missing.findPrecise(is);
        long total = 0L;
        if (a != null) {
            total += a.getStackSize();
        }
        if (c != null) {
            total += c.getStackSize();
        }
        if (m != null) {
            total += m.getStackSize();
        }
        return total;
    }
    
    private void deleteVisualStack(final IAEItemStack l) {
        final Iterator<IAEItemStack> i = this.visual.iterator();
        while (i.hasNext()) {
            final IAEItemStack o = i.next();
            if (o.equals(l)) {
                i.remove();
            }
        }
    }
    
    private IAEItemStack findVisualStack(final IAEItemStack l) {
        for (final IAEItemStack o : this.visual) {
            if (o.equals(l)) {
                return o;
            }
        }
        final IAEItemStack stack = l.copy();
        this.visual.add(stack);
        return stack;
    }
    
    protected void func_73869_a(final char character, final int key) throws IOException {
        if (!this.func_146983_a(key)) {
            if (key == 28) {
                this.func_146284_a(this.start);
            }
            super.func_73869_a(character, key);
        }
    }
    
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
        if (btn == this.cancel) {
            NetworkHandler.instance().sendToServer(new PacketSwitchGuis(this.OriginalGui));
        }
        if (btn == this.start) {
            try {
                NetworkHandler.instance().sendToServer(new PacketValueConfig("Terminal.Start", "Start"));
            }
            catch (final Throwable e2) {
                AELog.debug(e2);
            }
        }
    }
}
