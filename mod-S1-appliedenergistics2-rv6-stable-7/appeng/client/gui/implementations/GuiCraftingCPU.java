// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.api.config.ViewItems;
import appeng.api.config.SortDir;
import appeng.api.config.SortOrder;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import com.google.common.base.Joiner;
import appeng.util.Platform;
import appeng.api.util.AEColor;
import appeng.core.AEConfig;
import net.minecraft.client.renderer.GlStateManager;
import appeng.util.ReadableNumberConverter;
import org.apache.commons.lang3.time.DurationFormatUtils;
import java.util.concurrent.TimeUnit;
import appeng.core.localization.GuiText;
import java.io.IOException;
import appeng.core.AELog;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketValueConfig;
import appeng.core.sync.network.NetworkHandler;
import appeng.client.gui.widgets.GuiScrollbar;
import java.util.ArrayList;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.gui.GuiButton;
import java.util.List;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.data.IItemList;
import appeng.container.implementations.ContainerCraftingCPU;
import appeng.client.gui.widgets.ISortSource;
import appeng.client.gui.AEBaseGui;

public class GuiCraftingCPU extends AEBaseGui implements ISortSource
{
    private static final int GUI_HEIGHT = 184;
    private static final int GUI_WIDTH = 238;
    private static final int DISPLAYED_ROWS = 6;
    private static final int TEXT_COLOR = 4210752;
    private static final int BACKGROUND_ALPHA = 1509949440;
    private static final int SECTION_LENGTH = 67;
    private static final int SCROLLBAR_TOP = 19;
    private static final int SCROLLBAR_LEFT = 218;
    private static final int SCROLLBAR_HEIGHT = 137;
    private static final int CANCEL_LEFT_OFFSET = 163;
    private static final int CANCEL_TOP_OFFSET = 25;
    private static final int CANCEL_HEIGHT = 20;
    private static final int CANCEL_WIDTH = 50;
    private static final int TITLE_TOP_OFFSET = 7;
    private static final int TITLE_LEFT_OFFSET = 8;
    private static final int ITEMSTACK_LEFT_OFFSET = 9;
    private static final int ITEMSTACK_TOP_OFFSET = 22;
    private final ContainerCraftingCPU craftingCpu;
    private IItemList<IAEItemStack> storage;
    private IItemList<IAEItemStack> active;
    private IItemList<IAEItemStack> pending;
    private List<IAEItemStack> visual;
    private GuiButton cancel;
    private int tooltip;
    
    public GuiCraftingCPU(final InventoryPlayer inventoryPlayer, final Object te) {
        this(new ContainerCraftingCPU(inventoryPlayer, te));
    }
    
    protected GuiCraftingCPU(final ContainerCraftingCPU container) {
        super(container);
        this.storage = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.active = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.pending = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.visual = new ArrayList<IAEItemStack>();
        this.tooltip = -1;
        this.craftingCpu = container;
        this.field_147000_g = 184;
        this.field_146999_f = 238;
        final GuiScrollbar scrollbar = new GuiScrollbar();
        this.setScrollBar(scrollbar);
    }
    
    public void clearItems() {
        this.storage = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.active = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.pending = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.visual = new ArrayList<IAEItemStack>();
    }
    
    protected void func_146284_a(final GuiButton btn) throws IOException {
        super.func_146284_a(btn);
        if (this.cancel == btn) {
            try {
                NetworkHandler.instance().sendToServer(new PacketValueConfig("TileCrafting.Cancel", "Cancel"));
            }
            catch (final IOException e) {
                AELog.debug(e);
            }
        }
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.setScrollBar();
        this.cancel = new GuiButton(0, this.field_147003_i + 163, this.field_147009_r + this.field_147000_g - 25, 50, 20, GuiText.Cancel.getLocal());
        this.field_146292_n.add(this.cancel);
    }
    
    private void setScrollBar() {
        final int size = this.visual.size();
        this.getScrollBar().setTop(19).setLeft(218).setHeight(137);
        this.getScrollBar().setRange(0, (size + 2) / 3 - 6, 1);
    }
    
    @Override
    public void func_73863_a(final int mouseX, final int mouseY, final float btn) {
        this.cancel.field_146124_l = !this.visual.isEmpty();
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
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        String title = this.getGuiDisplayName(GuiText.CraftingStatus.getLocal());
        if (this.craftingCpu.getEstimatedTime() > 0L && !this.visual.isEmpty()) {
            final long etaInMilliseconds = TimeUnit.MILLISECONDS.convert(this.craftingCpu.getEstimatedTime(), TimeUnit.NANOSECONDS);
            final String etaTimeText = DurationFormatUtils.formatDuration(etaInMilliseconds, GuiText.ETAFormat.getLocal());
            title = title + " - " + etaTimeText;
        }
        this.field_146289_q.func_78276_b(title, 8, 7, 4210752);
        int x = 0;
        int y = 0;
        final int viewStart = this.getScrollBar().getCurrentScroll() * 3;
        final int viewEnd = viewStart + 18;
        String dspToolTip = "";
        final List<String> lineList = new ArrayList<String>();
        int toolPosX = 0;
        int toolPosY = 0;
        final int offY = 23;
        final ReadableNumberConverter converter = ReadableNumberConverter.INSTANCE;
        for (int z = viewStart; z < Math.min(viewEnd, this.visual.size()); ++z) {
            final IAEItemStack refStack = this.visual.get(z);
            if (refStack != null) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179139_a(0.5, 0.5, 0.5);
                final IAEItemStack stored = this.storage.findPrecise(refStack);
                final IAEItemStack activeStack = this.active.findPrecise(refStack);
                final IAEItemStack pendingStack = this.pending.findPrecise(refStack);
                int lines = 0;
                if (stored != null && stored.getStackSize() > 0L) {
                    ++lines;
                }
                boolean active = false;
                if (activeStack != null && activeStack.getStackSize() > 0L) {
                    ++lines;
                    active = true;
                }
                boolean scheduled = false;
                if (pendingStack != null && pendingStack.getStackSize() > 0L) {
                    ++lines;
                    scheduled = true;
                }
                if (AEConfig.instance().isUseColoredCraftingStatus() && (active || scheduled)) {
                    final int bgColor = (active ? AEColor.GREEN.blackVariant : AEColor.YELLOW.blackVariant) | 0x5A000000;
                    final int startX = (x * 68 + 9) * 2;
                    final int startY = (y * 23 + 22 - 3) * 2;
                    func_73734_a(startX, startY, startX + 134, startY + 46 - 2, bgColor);
                }
                final int negY = (lines - 1) * 5 / 2;
                int downY = 0;
                if (stored != null && stored.getStackSize() > 0L) {
                    final String str = GuiText.Stored.getLocal() + ": " + converter.toWideReadableForm(stored.getStackSize());
                    final int w = 4 + this.field_146289_q.func_78256_a(str);
                    this.field_146289_q.func_78276_b(str, (int)((x * 68 + 9 + 67 - 19 - w * 0.5) * 2.0), (y * 23 + 22 + 6 - negY + downY) * 2, 4210752);
                    if (this.tooltip == z - viewStart) {
                        lineList.add(GuiText.Stored.getLocal() + ": " + Long.toString(stored.getStackSize()));
                    }
                    downY += 5;
                }
                if (activeStack != null && activeStack.getStackSize() > 0L) {
                    final String str = GuiText.Crafting.getLocal() + ": " + converter.toWideReadableForm(activeStack.getStackSize());
                    final int w = 4 + this.field_146289_q.func_78256_a(str);
                    this.field_146289_q.func_78276_b(str, (int)((x * 68 + 9 + 67 - 19 - w * 0.5) * 2.0), (y * 23 + 22 + 6 - negY + downY) * 2, 4210752);
                    if (this.tooltip == z - viewStart) {
                        lineList.add(GuiText.Crafting.getLocal() + ": " + Long.toString(activeStack.getStackSize()));
                    }
                    downY += 5;
                }
                if (pendingStack != null && pendingStack.getStackSize() > 0L) {
                    final String str = GuiText.Scheduled.getLocal() + ": " + converter.toWideReadableForm(pendingStack.getStackSize());
                    final int w = 4 + this.field_146289_q.func_78256_a(str);
                    this.field_146289_q.func_78276_b(str, (int)((x * 68 + 9 + 67 - 19 - w * 0.5) * 2.0), (y * 23 + 22 + 6 - negY + downY) * 2, 4210752);
                    if (this.tooltip == z - viewStart) {
                        lineList.add(GuiText.Scheduled.getLocal() + ": " + Long.toString(pendingStack.getStackSize()));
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
        this.bindTexture("guis/craftingcpu.png");
        this.func_73729_b(offsetX, offsetY, 0, 0, this.field_146999_f, this.field_147000_g);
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
                    this.handleInput(this.active, l);
                }
                break;
            }
            case 2: {
                for (final IAEItemStack l : list) {
                    this.handleInput(this.pending, l);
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
        final IAEItemStack b = this.active.findPrecise(is);
        final IAEItemStack c = this.pending.findPrecise(is);
        long total = 0L;
        if (a != null) {
            total += a.getStackSize();
        }
        if (b != null) {
            total += b.getStackSize();
        }
        if (c != null) {
            total += c.getStackSize();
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
    
    @Override
    public Enum getSortBy() {
        return SortOrder.NAME;
    }
    
    @Override
    public Enum getSortDir() {
        return SortDir.ASCENDING;
    }
    
    @Override
    public Enum getSortDisplay() {
        return ViewItems.ALL;
    }
}
