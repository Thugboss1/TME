// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.client.ActionKey;
import appeng.core.AppEng;
import net.minecraft.client.gui.FontRenderer;
import appeng.container.slot.SlotFakeCraftingMatrix;
import appeng.container.slot.SlotCraftingMatrix;
import net.minecraft.inventory.Slot;
import appeng.container.slot.AppEngSlot;
import appeng.integration.Integrations;
import appeng.client.me.InternalSlotME;
import org.lwjgl.input.Keyboard;
import appeng.api.config.TerminalStyle;
import appeng.api.config.SearchBoxMode;
import java.io.IOException;
import appeng.core.AELog;
import appeng.core.sync.packets.PacketValueConfig;
import appeng.core.AEConfig;
import java.util.EnumSet;
import appeng.util.Platform;
import appeng.api.config.Settings;
import org.lwjgl.input.Mouse;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketSwitchGuis;
import appeng.core.sync.GuiBridge;
import appeng.core.sync.network.NetworkHandler;
import net.minecraft.client.gui.GuiButton;
import java.util.Iterator;
import appeng.api.storage.data.IAEItemStack;
import java.util.List;
import appeng.parts.reporting.AbstractPartTerminal;
import appeng.api.implementations.tiles.IMEChest;
import appeng.api.implementations.guiobjects.IPortableCell;
import appeng.helpers.WirelessTerminalGuiObject;
import appeng.tile.misc.TileSecurityStation;
import appeng.api.util.IConfigurableObject;
import appeng.api.implementations.tiles.IViewCellStorage;
import appeng.client.gui.widgets.IScrollSource;
import appeng.client.gui.widgets.GuiScrollbar;
import net.minecraft.inventory.Container;
import appeng.api.storage.ITerminalHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiImgButton;
import appeng.core.localization.GuiText;
import appeng.client.gui.widgets.MEGuiTextField;
import appeng.client.gui.widgets.GuiTabButton;
import appeng.container.implementations.ContainerMEMonitorable;
import net.minecraft.item.ItemStack;
import appeng.api.util.IConfigManager;
import appeng.client.me.ItemRepo;
import appeng.util.IConfigManagerHost;
import appeng.client.gui.widgets.ISortSource;
import appeng.client.gui.AEBaseMEGui;

public class GuiMEMonitorable extends AEBaseMEGui implements ISortSource, IConfigManagerHost
{
    private static int craftingGridOffsetX;
    private static int craftingGridOffsetY;
    private static String memoryText;
    private final ItemRepo repo;
    private final int offsetX = 9;
    private final int lowerTextureOffset = 0;
    private final IConfigManager configSrc;
    private final boolean viewCell;
    private final ItemStack[] myCurrentViewCells;
    private final ContainerMEMonitorable monitorableContainer;
    private GuiTabButton craftingStatusBtn;
    private MEGuiTextField searchField;
    private GuiText myName;
    private int perRow;
    private int reservedSpace;
    private boolean customSortOrder;
    private int rows;
    private int maxRows;
    private int standardSize;
    private GuiImgButton ViewBox;
    private GuiImgButton SortByBox;
    private GuiImgButton SortDirBox;
    private GuiImgButton searchBoxSettings;
    private GuiImgButton terminalStyleBox;
    private boolean isAutoFocus;
    private int currentMouseX;
    private int currentMouseY;
    
    public GuiMEMonitorable(final InventoryPlayer inventoryPlayer, final ITerminalHost te) {
        this(inventoryPlayer, te, new ContainerMEMonitorable(inventoryPlayer, te));
    }
    
    public GuiMEMonitorable(final InventoryPlayer inventoryPlayer, final ITerminalHost te, final ContainerMEMonitorable c) {
        super(c);
        this.myCurrentViewCells = new ItemStack[5];
        this.perRow = 9;
        this.reservedSpace = 0;
        this.customSortOrder = true;
        this.rows = 0;
        this.maxRows = Integer.MAX_VALUE;
        this.isAutoFocus = false;
        this.currentMouseX = 0;
        this.currentMouseY = 0;
        final GuiScrollbar scrollbar = new GuiScrollbar();
        this.setScrollBar(scrollbar);
        this.repo = new ItemRepo(scrollbar, this);
        this.field_146999_f = 185;
        this.field_147000_g = 204;
        if (te instanceof IViewCellStorage) {
            this.field_146999_f += 33;
        }
        this.standardSize = this.field_146999_f;
        this.configSrc = ((IConfigurableObject)this.field_147002_h).getConfigManager();
        (this.monitorableContainer = (ContainerMEMonitorable)this.field_147002_h).setGui(this);
        this.viewCell = (te instanceof IViewCellStorage);
        if (te instanceof TileSecurityStation) {
            this.myName = GuiText.Security;
        }
        else if (te instanceof WirelessTerminalGuiObject) {
            this.myName = GuiText.WirelessTerminal;
        }
        else if (te instanceof IPortableCell) {
            this.myName = GuiText.PortableCell;
        }
        else if (te instanceof IMEChest) {
            this.myName = GuiText.Chest;
        }
        else if (te instanceof AbstractPartTerminal) {
            this.myName = GuiText.Terminal;
        }
    }
    
    public void postUpdate(final List<IAEItemStack> list) {
        for (final IAEItemStack is : list) {
            this.repo.postUpdate(is);
        }
        this.repo.updateView();
        this.setScrollBar();
    }
    
    private void setScrollBar() {
        this.getScrollBar().setTop(18).setLeft(175).setHeight(this.rows * 18 - 2);
        this.getScrollBar().setRange(0, (this.repo.size() + this.perRow - 1) / this.perRow - this.rows, Math.max(1, this.rows / 6));
    }
    
    protected void func_146284_a(final GuiButton btn) {
        if (btn == this.craftingStatusBtn) {
            NetworkHandler.instance().sendToServer(new PacketSwitchGuis(GuiBridge.GUI_CRAFTING_STATUS));
        }
        if (btn instanceof GuiImgButton) {
            final boolean backwards = Mouse.isButtonDown(1);
            final GuiImgButton iBtn = (GuiImgButton)btn;
            if (iBtn.getSetting() != Settings.ACTIONS) {
                final Enum cv = iBtn.getCurrentValue();
                final Enum next = Platform.rotateEnum(cv, backwards, (EnumSet)iBtn.getSetting().getPossibleValues());
                if (btn == this.terminalStyleBox) {
                    AEConfig.instance().getConfigManager().putSetting(iBtn.getSetting(), next);
                }
                else if (btn == this.searchBoxSettings) {
                    AEConfig.instance().getConfigManager().putSetting(iBtn.getSetting(), next);
                }
                else {
                    try {
                        NetworkHandler.instance().sendToServer(new PacketValueConfig(iBtn.getSetting().name(), next.name()));
                    }
                    catch (final IOException e) {
                        AELog.debug(e);
                    }
                }
                iBtn.set(next);
                if (next.getClass() == SearchBoxMode.class || next.getClass() == TerminalStyle.class) {
                    this.reinitalize();
                }
            }
        }
    }
    
    private void reinitalize() {
        this.field_146292_n.clear();
        this.func_73866_w_();
    }
    
    @Override
    public void func_73866_w_() {
        Keyboard.enableRepeatEvents(true);
        this.maxRows = this.getMaxRows();
        this.perRow = ((AEConfig.instance().getConfigManager().getSetting(Settings.TERMINAL_STYLE) != TerminalStyle.FULL) ? 9 : (9 + (this.field_146294_l - this.standardSize) / 18));
        final int magicNumber = 115;
        final int extraSpace = this.field_146295_m - 115 - this.reservedSpace;
        this.rows = (int)Math.floor(extraSpace / 18);
        if (this.rows > this.maxRows) {
            this.rows = this.maxRows;
        }
        if (this.rows < 3) {
            this.rows = 3;
        }
        this.getMeSlots().clear();
        for (int y = 0; y < this.rows; ++y) {
            for (int x = 0; x < this.perRow; ++x) {
                final List<InternalSlotME> meSlots = this.getMeSlots();
                final ItemRepo repo = this.repo;
                final int offset2 = x + y * this.perRow;
                this.getClass();
                meSlots.add(new InternalSlotME(repo, offset2, 9 + x * 18, 18 + y * 18));
            }
        }
        if (AEConfig.instance().getConfigManager().getSetting(Settings.TERMINAL_STYLE) != TerminalStyle.FULL) {
            this.field_146999_f = this.standardSize + (this.perRow - 9) * 18;
        }
        else {
            this.field_146999_f = this.standardSize;
        }
        super.func_73866_w_();
        this.field_147000_g = 115 + this.rows * 18 + this.reservedSpace;
        final int unusedSpace = this.field_146295_m - this.field_147000_g;
        this.field_147009_r = (int)Math.floor(unusedSpace / ((unusedSpace < 0) ? 3.8f : 2.0f));
        int offset = this.field_147009_r + 8;
        if (this.customSortOrder) {
            this.field_146292_n.add(this.SortByBox = new GuiImgButton(this.field_147003_i - 18, offset, Settings.SORT_BY, this.configSrc.getSetting(Settings.SORT_BY)));
            offset += 20;
        }
        if (this.viewCell || this instanceof GuiWirelessTerm) {
            this.field_146292_n.add(this.ViewBox = new GuiImgButton(this.field_147003_i - 18, offset, Settings.VIEW_MODE, this.configSrc.getSetting(Settings.VIEW_MODE)));
            offset += 20;
        }
        this.field_146292_n.add(this.SortDirBox = new GuiImgButton(this.field_147003_i - 18, offset, Settings.SORT_DIRECTION, this.configSrc.getSetting(Settings.SORT_DIRECTION)));
        offset += 20;
        this.field_146292_n.add(this.searchBoxSettings = new GuiImgButton(this.field_147003_i - 18, offset, Settings.SEARCH_MODE, AEConfig.instance().getConfigManager().getSetting(Settings.SEARCH_MODE)));
        offset += 20;
        if (!(this instanceof GuiMEPortableCell) || this instanceof GuiWirelessTerm) {
            this.field_146292_n.add(this.terminalStyleBox = new GuiImgButton(this.field_147003_i - 18, offset, Settings.TERMINAL_STYLE, AEConfig.instance().getConfigManager().getSetting(Settings.TERMINAL_STYLE)));
        }
        final FontRenderer field_146289_q = this.field_146289_q;
        final int field_147003_i = this.field_147003_i;
        final int n = 80;
        this.getClass();
        (this.searchField = new MEGuiTextField(field_146289_q, field_147003_i + Math.max(n, 9), this.field_147009_r + 4, 90, 12)).func_146185_a(false);
        this.searchField.func_146203_f(25);
        this.searchField.func_146193_g(16777215);
        this.searchField.setSelectionColor(-16744448);
        this.searchField.func_146189_e(true);
        if (this.viewCell || this instanceof GuiWirelessTerm) {
            this.field_146292_n.add(this.craftingStatusBtn = new GuiTabButton(this.field_147003_i + 170, this.field_147009_r - 4, 178, GuiText.CraftingStatus.getLocal(), this.field_146296_j));
            this.craftingStatusBtn.setHideEdge(13);
        }
        final Enum searchModeSetting = AEConfig.instance().getConfigManager().getSetting(Settings.SEARCH_MODE);
        this.isAutoFocus = (SearchBoxMode.AUTOSEARCH == searchModeSetting || SearchBoxMode.JEI_AUTOSEARCH == searchModeSetting || SearchBoxMode.AUTOSEARCH_KEEP == searchModeSetting || SearchBoxMode.JEI_AUTOSEARCH_KEEP == searchModeSetting);
        final boolean isKeepFilter = SearchBoxMode.AUTOSEARCH_KEEP == searchModeSetting || SearchBoxMode.JEI_AUTOSEARCH_KEEP == searchModeSetting || SearchBoxMode.MANUAL_SEARCH_KEEP == searchModeSetting || SearchBoxMode.JEI_MANUAL_SEARCH_KEEP == searchModeSetting;
        final boolean isJEIEnabled = SearchBoxMode.JEI_AUTOSEARCH == searchModeSetting || SearchBoxMode.JEI_MANUAL_SEARCH == searchModeSetting;
        this.searchField.func_146195_b(this.isAutoFocus);
        if (isJEIEnabled) {
            GuiMEMonitorable.memoryText = Integrations.jei().getSearchText();
        }
        if (isKeepFilter && GuiMEMonitorable.memoryText != null && !GuiMEMonitorable.memoryText.isEmpty()) {
            this.searchField.func_146180_a(GuiMEMonitorable.memoryText);
            this.searchField.selectAll();
            this.repo.setSearchString(GuiMEMonitorable.memoryText);
            this.repo.updateView();
            this.setScrollBar();
        }
        GuiMEMonitorable.craftingGridOffsetX = Integer.MAX_VALUE;
        GuiMEMonitorable.craftingGridOffsetY = Integer.MAX_VALUE;
        for (final Object s : this.field_147002_h.field_75151_b) {
            if (s instanceof AppEngSlot && ((Slot)s).field_75223_e < 197) {
                this.repositionSlot((AppEngSlot)s);
            }
            if (s instanceof SlotCraftingMatrix || s instanceof SlotFakeCraftingMatrix) {
                final Slot g = (Slot)s;
                if (g.field_75223_e <= 0 || g.field_75221_f <= 0) {
                    continue;
                }
                GuiMEMonitorable.craftingGridOffsetX = Math.min(GuiMEMonitorable.craftingGridOffsetX, g.field_75223_e);
                GuiMEMonitorable.craftingGridOffsetY = Math.min(GuiMEMonitorable.craftingGridOffsetY, g.field_75221_f);
            }
        }
        GuiMEMonitorable.craftingGridOffsetX -= 25;
        GuiMEMonitorable.craftingGridOffsetY -= 6;
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.getGuiDisplayName(this.myName.getLocal()), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96 + 3, 4210752);
        this.currentMouseX = mouseX;
        this.currentMouseY = mouseY;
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
    
    @Override
    public void func_146281_b() {
        super.func_146281_b();
        Keyboard.enableRepeatEvents(false);
        GuiMEMonitorable.memoryText = this.searchField.func_146179_b();
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.bindTexture(this.getBackground());
        final int x_width = 197;
        this.func_73729_b(offsetX, offsetY, 0, 0, 197, 18);
        if (this.viewCell || this instanceof GuiSecurityStation) {
            this.func_73729_b(offsetX + 197, offsetY, 197, 0, 46, 128);
        }
        for (int x = 0; x < this.rows; ++x) {
            this.func_73729_b(offsetX, offsetY + 18 + x * 18, 0, 18, 197, 18);
        }
        final int n = offsetY + 16 + this.rows * 18;
        this.getClass();
        final int n2 = n + 0;
        final int n3 = 0;
        final int n4 = 70;
        final int n5 = 197;
        final int n6 = 99 + this.reservedSpace;
        this.getClass();
        this.func_73729_b(offsetX, n2, n3, n4, n5, n6 - 0);
        if (this.viewCell) {
            boolean update = false;
            for (int i = 0; i < 5; ++i) {
                if (this.myCurrentViewCells[i] != this.monitorableContainer.getCellViewSlot(i).func_75211_c()) {
                    update = true;
                    this.myCurrentViewCells[i] = this.monitorableContainer.getCellViewSlot(i).func_75211_c();
                }
            }
            if (update) {
                this.repo.setViewCell(this.myCurrentViewCells);
            }
        }
        if (this.searchField != null) {
            this.searchField.func_146194_f();
        }
    }
    
    protected String getBackground() {
        return "guis/terminal.png";
    }
    
    @Override
    protected boolean isPowered() {
        return this.repo.hasPower();
    }
    
    int getMaxRows() {
        return (AEConfig.instance().getConfigManager().getSetting(Settings.TERMINAL_STYLE) == TerminalStyle.SMALL) ? 6 : Integer.MAX_VALUE;
    }
    
    protected void repositionSlot(final AppEngSlot s) {
        s.field_75221_f = s.getY() + this.field_147000_g - 78 - 5;
    }
    
    protected void func_73869_a(final char character, final int key) throws IOException {
        if (!this.func_146983_a(key)) {
            if (AppEng.proxy.isActionKey(ActionKey.TOGGLE_FOCUS, key)) {
                this.searchField.func_146195_b(!this.searchField.func_146206_l());
                return;
            }
            if (this.searchField.func_146206_l() && key == 28) {
                this.searchField.func_146195_b(false);
                return;
            }
            if (character == ' ' && this.searchField.func_146179_b().isEmpty()) {
                return;
            }
            final boolean mouseInGui = this.func_146978_c(0, 0, this.field_146999_f, this.field_147000_g, this.currentMouseX, this.currentMouseY);
            if (this.isAutoFocus && !this.searchField.func_146206_l() && mouseInGui) {
                this.searchField.func_146195_b(true);
            }
            if (this.searchField.func_146201_a(character, key)) {
                this.repo.setSearchString(this.searchField.func_146179_b());
                this.repo.updateView();
                this.setScrollBar();
                this.keyHandled = mouseInGui;
            }
            else {
                super.func_73869_a(character, key);
            }
        }
    }
    
    public void func_73876_c() {
        this.repo.setPower(this.monitorableContainer.isPowered());
        super.func_73876_c();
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
        if (this.SortByBox != null) {
            this.SortByBox.set(this.configSrc.getSetting(Settings.SORT_BY));
        }
        if (this.SortDirBox != null) {
            this.SortDirBox.set(this.configSrc.getSetting(Settings.SORT_DIRECTION));
        }
        if (this.ViewBox != null) {
            this.ViewBox.set(this.configSrc.getSetting(Settings.VIEW_MODE));
        }
        this.repo.updateView();
    }
    
    int getReservedSpace() {
        return this.reservedSpace;
    }
    
    void setReservedSpace(final int reservedSpace) {
        this.reservedSpace = reservedSpace;
    }
    
    public boolean isCustomSortOrder() {
        return this.customSortOrder;
    }
    
    void setCustomSortOrder(final boolean customSortOrder) {
        this.customSortOrder = customSortOrder;
    }
    
    public int getStandardSize() {
        return this.standardSize;
    }
    
    void setStandardSize(final int standardSize) {
        this.standardSize = standardSize;
    }
    
    static {
        GuiMEMonitorable.memoryText = "";
    }
}
