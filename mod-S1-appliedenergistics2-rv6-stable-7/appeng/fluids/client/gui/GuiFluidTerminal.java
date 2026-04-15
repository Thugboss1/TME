// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.client.gui;

import java.util.Iterator;
import appeng.core.sync.packets.PacketInventoryAction;
import appeng.helpers.InventoryAction;
import net.minecraft.inventory.ClickType;
import java.io.IOException;
import appeng.core.AELog;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketValueConfig;
import appeng.core.sync.network.NetworkHandler;
import java.util.EnumSet;
import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.GuiButton;
import appeng.api.storage.data.IAEFluidStack;
import net.minecraft.inventory.Slot;
import java.util.ArrayList;
import appeng.util.Platform;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraft.util.text.TextFormatting;
import java.text.NumberFormat;
import java.util.Locale;
import appeng.fluids.container.slots.IMEFluidSlot;
import appeng.core.localization.GuiText;
import net.minecraft.client.gui.FontRenderer;
import appeng.client.me.InternalFluidSlotME;
import appeng.api.config.Settings;
import appeng.api.util.IConfigurableObject;
import appeng.client.gui.widgets.IScrollSource;
import appeng.client.gui.widgets.GuiScrollbar;
import java.util.LinkedList;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiImgButton;
import appeng.client.gui.widgets.MEGuiTextField;
import appeng.api.storage.ITerminalHost;
import appeng.fluids.container.ContainerFluidTerminal;
import appeng.api.util.IConfigManager;
import appeng.client.me.FluidRepo;
import appeng.client.me.SlotFluidME;
import java.util.List;
import appeng.util.IConfigManagerHost;
import appeng.client.gui.widgets.ISortSource;
import appeng.client.gui.AEBaseMEGui;

public class GuiFluidTerminal extends AEBaseMEGui implements ISortSource, IConfigManagerHost
{
    private final List<SlotFluidME> meFluidSlots;
    private final FluidRepo repo;
    private final IConfigManager configSrc;
    private final ContainerFluidTerminal container;
    private final int offsetX = 9;
    private int rows;
    private int perRow;
    protected ITerminalHost terminal;
    private MEGuiTextField searchField;
    private GuiImgButton sortByBox;
    private GuiImgButton sortDirBox;
    
    public GuiFluidTerminal(final InventoryPlayer inventoryPlayer, final ITerminalHost te) {
        this(inventoryPlayer, te, new ContainerFluidTerminal(inventoryPlayer, te));
    }
    
    public GuiFluidTerminal(final InventoryPlayer inventoryPlayer, final ITerminalHost te, final ContainerFluidTerminal c) {
        super(c);
        this.meFluidSlots = new LinkedList<SlotFluidME>();
        this.rows = 6;
        this.perRow = 9;
        this.terminal = te;
        this.field_146999_f = 185;
        this.field_147000_g = 222;
        final GuiScrollbar scrollbar = new GuiScrollbar();
        this.setScrollBar(scrollbar);
        this.repo = new FluidRepo(scrollbar, this);
        this.configSrc = ((IConfigurableObject)this.field_147002_h).getConfigManager();
        (this.container = (ContainerFluidTerminal)this.field_147002_h).setGui(this);
    }
    
    @Override
    public void func_73866_w_() {
        this.field_146297_k.field_71439_g.field_71070_bA = this.field_147002_h;
        this.field_147003_i = (this.field_146294_l - this.field_146999_f) / 2;
        this.field_147009_r = (this.field_146295_m - this.field_147000_g) / 2;
        final FontRenderer field_146289_q = this.field_146289_q;
        final int field_147003_i = this.field_147003_i;
        final int n = 80;
        this.getClass();
        (this.searchField = new MEGuiTextField(field_146289_q, field_147003_i + Math.max(n, 9), this.field_147009_r + 4, 90, 12)).func_146185_a(false);
        this.searchField.func_146203_f(25);
        this.searchField.func_146193_g(16777215);
        this.searchField.setSelectionColor(-6684775);
        this.searchField.func_146189_e(true);
        int offset = this.field_147009_r;
        this.field_146292_n.add(this.sortByBox = new GuiImgButton(this.field_147003_i - 18, offset, Settings.SORT_BY, this.configSrc.getSetting(Settings.SORT_BY)));
        offset += 20;
        this.field_146292_n.add(this.sortDirBox = new GuiImgButton(this.field_147003_i - 18, offset, Settings.SORT_DIRECTION, this.configSrc.getSetting(Settings.SORT_DIRECTION)));
        for (int y = 0; y < this.rows; ++y) {
            for (int x = 0; x < this.perRow; ++x) {
                final FluidRepo repo = this.repo;
                final int offset2 = x + y * this.perRow;
                this.getClass();
                final SlotFluidME slot = new SlotFluidME(new InternalFluidSlotME(repo, offset2, 9 + x * 18, 18 + y * 18));
                this.getMeFluidSlots().add(slot);
                this.field_147002_h.field_75151_b.add(slot);
            }
        }
        this.setScrollBar();
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.getGuiDisplayName("Fluid Terminal"), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96 + 3, 4210752);
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.bindTexture(this.getBackground());
        final int x_width = 197;
        this.func_73729_b(offsetX, offsetY, 0, 0, 197, 18);
        for (int x = 0; x < 6; ++x) {
            this.func_73729_b(offsetX, offsetY + 18 + x * 18, 0, 18, 197, 18);
        }
        this.func_73729_b(offsetX, offsetY + 16 + 108, 0, 70, 197, 176);
        if (this.searchField != null) {
            this.searchField.func_146194_f();
        }
    }
    
    public void func_73876_c() {
        this.repo.setPower(this.container.isPowered());
        super.func_73876_c();
    }
    
    protected void func_191948_b(final int mouseX, final int mouseY) {
        final Slot slot = this.getSlot(mouseX, mouseY);
        if (slot != null && slot instanceof IMEFluidSlot && slot.func_111238_b()) {
            final IMEFluidSlot fluidSlot = (IMEFluidSlot)slot;
            if (fluidSlot.getAEFluidStack() != null && fluidSlot.shouldRenderAsFluid()) {
                final IAEFluidStack fluidStack = fluidSlot.getAEFluidStack();
                final String formattedAmount = NumberFormat.getNumberInstance(Locale.US).format(fluidStack.getStackSize() / 1000.0) + " B";
                final String modName = "" + TextFormatting.BLUE + TextFormatting.ITALIC + Loader.instance().getIndexedModList().get(Platform.getModId(fluidStack)).getName();
                final List<String> list = new ArrayList<String>();
                list.add(fluidStack.getFluidStack().getLocalizedName());
                list.add(formattedAmount);
                list.add(modName);
                this.func_146283_a((List)list, mouseX, mouseY);
                return;
            }
        }
        super.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146284_a(final GuiButton btn) throws IOException {
        if (btn instanceof GuiImgButton) {
            final boolean backwards = Mouse.isButtonDown(1);
            final GuiImgButton iBtn = (GuiImgButton)btn;
            if (iBtn.getSetting() != Settings.ACTIONS) {
                final Enum cv = iBtn.getCurrentValue();
                final Enum next = Platform.rotateEnum(cv, backwards, (EnumSet)iBtn.getSetting().getPossibleValues());
                try {
                    NetworkHandler.instance().sendToServer(new PacketValueConfig(iBtn.getSetting().name(), next.name()));
                }
                catch (final IOException e) {
                    AELog.debug(e);
                }
                iBtn.set(next);
            }
        }
    }
    
    @Override
    protected void func_184098_a(final Slot slot, final int slotIdx, final int mouseButton, final ClickType clickType) {
        if (slot instanceof SlotFluidME) {
            final SlotFluidME meSlot = (SlotFluidME)slot;
            if (clickType == ClickType.PICKUP) {
                if (mouseButton == 0 && meSlot.func_75216_d()) {
                    this.container.setTargetStack(meSlot.getAEFluidStack());
                    AELog.debug("mouse0 GUI STACK SIZE %s", meSlot.getAEFluidStack().getStackSize());
                    NetworkHandler.instance().sendToServer(new PacketInventoryAction(InventoryAction.FILL_ITEM, slot.field_75222_d, 0L));
                }
                else {
                    this.container.setTargetStack(meSlot.getAEFluidStack());
                    if (meSlot.getAEFluidStack() != null) {
                        AELog.debug("mouse1 GUI STACK SIZE %s", meSlot.getAEFluidStack().getStackSize());
                    }
                    NetworkHandler.instance().sendToServer(new PacketInventoryAction(InventoryAction.EMPTY_ITEM, slot.field_75222_d, 0L));
                }
            }
            return;
        }
        super.func_184098_a(slot, slotIdx, mouseButton, clickType);
    }
    
    protected void func_73869_a(final char character, final int key) throws IOException {
        if (!this.func_146983_a(key)) {
            if (character == ' ' && this.searchField.func_146179_b().isEmpty()) {
                return;
            }
            if (this.searchField.func_146201_a(character, key)) {
                this.repo.setSearchString(this.searchField.func_146179_b());
                this.repo.updateView();
                this.setScrollBar();
            }
            else {
                super.func_73869_a(character, key);
            }
        }
    }
    
    @Override
    protected void func_73864_a(final int xCoord, final int yCoord, final int btn) throws IOException {
        this.searchField.func_146192_a(xCoord, yCoord, btn);
        if (btn == 1 && this.searchField.isMouseIn(xCoord, yCoord)) {
            this.searchField.func_146180_a("");
            this.repo.setSearchString("");
            this.repo.updateView();
            this.setScrollBar();
        }
        super.func_73864_a(xCoord, yCoord, btn);
    }
    
    public void postUpdate(final List<IAEFluidStack> list) {
        for (final IAEFluidStack is : list) {
            this.repo.postUpdate(is);
        }
        this.repo.updateView();
        this.setScrollBar();
    }
    
    private void setScrollBar() {
        this.getScrollBar().setTop(18).setLeft(175).setHeight(this.rows * 18 - 2);
        this.getScrollBar().setRange(0, (this.repo.size() + this.perRow - 1) / this.perRow - this.rows, Math.max(1, this.rows / 6));
    }
    
    @Override
    public Enum getSortBy() {
        return this.configSrc.getSetting(Settings.SORT_BY);
    }
    
    @Override
    public Enum getSortDir() {
        return this.configSrc.getSetting(Settings.SORT_DIRECTION);
    }
    
    @Override
    public Enum getSortDisplay() {
        return this.configSrc.getSetting(Settings.VIEW_MODE);
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
        if (this.sortByBox != null) {
            this.sortByBox.set(this.configSrc.getSetting(Settings.SORT_BY));
        }
        if (this.sortDirBox != null) {
            this.sortDirBox.set(this.configSrc.getSetting(Settings.SORT_DIRECTION));
        }
        this.repo.updateView();
    }
    
    protected List<SlotFluidME> getMeFluidSlots() {
        return this.meFluidSlots;
    }
    
    @Override
    protected boolean isPowered() {
        return this.repo.hasPower();
    }
    
    protected String getBackground() {
        return "guis/terminal.png";
    }
}
