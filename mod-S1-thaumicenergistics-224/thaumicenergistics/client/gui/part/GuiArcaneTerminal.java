// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.client.gui.part;

import appeng.api.storage.data.IItemList;
import thaumicenergistics.network.packets.PacketSettingChange;
import thaumicenergistics.config.ThEConfig;
import thaumicenergistics.util.ThEUtil;
import org.lwjgl.input.Mouse;
import thaumicenergistics.network.packets.PacketOpenGUI;
import thaumicenergistics.init.ModGUIs;
import net.minecraft.util.ResourceLocation;
import appeng.api.config.ViewItems;
import appeng.api.config.SortDir;
import appeng.api.config.SortOrder;
import thaumicenergistics.util.AEUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thaumicenergistics.network.PacketHandler;
import thaumicenergistics.network.packets.PacketUIAction;
import thaumicenergistics.container.ActionType;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import java.io.IOException;
import java.util.Iterator;
import thaumicenergistics.client.gui.GuiBase;
import net.minecraft.client.resources.I18n;
import java.awt.Color;
import appeng.api.util.IConfigManager;
import thaumicenergistics.container.slot.ThESlot;
import net.minecraft.client.gui.GuiButton;
import appeng.core.localization.GuiText;
import appeng.api.config.ActionItems;
import appeng.api.config.Settings;
import appeng.api.util.IConfigurableObject;
import thaumicenergistics.container.slot.SlotME;
import appeng.api.config.TerminalStyle;
import thaumicenergistics.api.ThEApi;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.data.IAEStack;
import thaumicenergistics.client.gui.helpers.MERepo;
import net.minecraft.client.Minecraft;
import thaumicenergistics.container.ContainerBase;
import appeng.client.gui.widgets.GuiTabButton;
import appeng.client.gui.widgets.GuiImgButton;
import thaumicenergistics.client.gui.helpers.GuiScrollBar;
import net.minecraft.client.gui.GuiTextField;
import thaumicenergistics.container.part.ContainerArcaneTerminal;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.storage.data.IAEItemStack;

public class GuiArcaneTerminal extends GuiAbstractTerminal<IAEItemStack, IItemStorageChannel>
{
    private ContainerArcaneTerminal cat;
    private GuiTextField searchField;
    private GuiScrollBar scrollBar;
    private GuiImgButton sortByButton;
    private GuiImgButton sortDirButton;
    private GuiImgButton viewItemsButton;
    private GuiImgButton terminalSizeButton;
    private GuiImgButton clearButton;
    private GuiTabButton craftingStatusBtn;
    private int rows;
    private float visAvailable;
    private float visRequired;
    private float discount;
    
    public GuiArcaneTerminal(final ContainerArcaneTerminal container) {
        super(container);
        this.rows = 6;
        this.visAvailable = -1.0f;
        this.visRequired = -1.0f;
        this.discount = 0.0f;
        this.cat = container;
        this.field_146289_q = Minecraft.func_71410_x().field_71466_p;
        this.repo = (MERepo<T>)new MERepo<IAEStack<T>>((Class<? extends appeng.api.storage.IStorageChannel<T>>)IItemStorageChannel.class);
    }
    
    public void func_73866_w_() {
        this.field_146999_f = 197;
        this.field_147000_g = 190;
        final double remainingY = this.field_146295_m - this.field_147000_g;
        final int maxRows = (int)Math.floor(remainingY / 18.0);
        if (ThEApi.instance().config().terminalStyle() != TerminalStyle.TALL) {
            this.rows = Math.min(maxRows, 6);
        }
        else {
            this.rows = maxRows;
        }
        this.field_147000_g += 18 * this.rows;
        this.scrollBar = new GuiScrollBar(175, 18, 18 * this.rows - 2);
        this.repo.setScrollBar(this.scrollBar);
        this.updateScroll();
        this.field_147002_h.field_75151_b.removeIf(slot -> slot instanceof SlotME);
        this.addTerminalSlots(8, 18);
        this.field_146292_n.clear();
        super.func_73866_w_();
        (this.searchField = new GuiTextField(0, this.field_146289_q, this.getGuiLeft() + 98, this.getGuiTop() + 6, 70, 10)).func_146185_a(false);
        this.searchField.func_146189_e(true);
        this.searchField.func_146203_f(25);
        this.searchField.func_146193_g(16777215);
        final IConfigManager cm = ((IConfigurableObject)this.field_147002_h).getConfigManager();
        this.sortByButton = new GuiImgButton(this.getGuiLeft() - 18, this.getGuiTop() + 8, (Enum)Settings.SORT_BY, cm.getSetting(Settings.SORT_BY));
        this.sortDirButton = new GuiImgButton(this.getGuiLeft() - 18, this.getGuiTop() + 28, (Enum)Settings.SORT_DIRECTION, cm.getSetting(Settings.SORT_DIRECTION));
        this.viewItemsButton = new GuiImgButton(this.getGuiLeft() - 18, this.getGuiTop() + 48, (Enum)Settings.VIEW_MODE, cm.getSetting(Settings.VIEW_MODE));
        this.terminalSizeButton = new GuiImgButton(this.getGuiLeft() - 18, this.getGuiTop() + 68, (Enum)Settings.TERMINAL_STYLE, (Enum)ThEApi.instance().config().terminalStyle());
        (this.clearButton = new GuiImgButton(this.getGuiLeft() + 87, this.getGuiTop() + this.getYSize() - 156, (Enum)Settings.ACTIONS, (Enum)ActionItems.STASH)).setHalfSize(true);
        (this.craftingStatusBtn = new GuiTabButton(this.field_147003_i + 170, this.field_147009_r - 4, 178, GuiText.CraftingStatus.getLocal(), this.field_146296_j)).setHideEdge(13);
        this.func_189646_b((GuiButton)this.sortByButton);
        this.func_189646_b((GuiButton)this.sortDirButton);
        this.func_189646_b((GuiButton)this.viewItemsButton);
        this.func_189646_b((GuiButton)this.terminalSizeButton);
        this.func_189646_b((GuiButton)this.clearButton);
        this.func_189646_b((GuiButton)this.craftingStatusBtn);
        this.field_147002_h.field_75151_b.forEach(slot -> {
            if (slot instanceof ThESlot) {
                ((ThESlot)slot).recalculateY(this.rows);
            }
        });
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        if (this.visAvailable > -1.0f) {
            this.field_146289_q.func_78276_b(ThEApi.instance().lang().guiVisAvailable().getLocalizedKey((int)this.visAvailable), 90, this.getYSize() - 168, 4210752);
        }
        if (this.visRequired > -1.0f) {
            if (this.visRequired > this.visAvailable) {
                this.field_146289_q.func_78276_b(ThEApi.instance().lang().guiVisRequired().getLocalizedKey(this.visRequired), 93, this.getYSize() - 153, Color.RED.getRGB());
            }
            else {
                this.field_146289_q.func_78276_b(ThEApi.instance().lang().guiVisRequired().getLocalizedKey(this.visRequired), 93, this.getYSize() - 153, 4210752);
            }
        }
        if (this.discount > 0.0f) {
            this.field_146289_q.func_78276_b(ThEApi.instance().lang().guiVisDiscount().getLocalizedKey((int)(this.discount * 100.0f)), 90, this.getYSize() - 94, 4210752);
        }
        this.field_146289_q.func_78276_b(ThEApi.instance().lang().guiArcaneTerminal().getLocalizedKey(new Object[0]), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("container.inventory", new Object[0]), 8, this.getYSize() - 91, 4210752);
        if (this.scrollBar != null) {
            this.scrollBar.draw(this);
        }
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        this.field_146297_k.func_110434_K().func_110577_a(this.getGuiBackground());
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.getXSize(), 18);
        for (int i = 0; i < this.rows; ++i) {
            this.func_73729_b(this.field_147003_i, this.field_147009_r + 18 + i * 18, 0, 18, this.getXSize(), 18);
        }
        this.func_73729_b(this.field_147003_i, this.field_147009_r + 16 + this.rows * 18, 0, 70, this.getXSize(), 176);
        this.searchField.func_146194_f();
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
        boolean flag = mouseX >= this.searchField.field_146209_f && mouseX < this.searchField.field_146209_f + this.searchField.field_146218_h && mouseY >= this.searchField.field_146210_g && mouseY < this.searchField.field_146210_g + this.searchField.field_146219_i;
        if (button == 1 && flag) {
            this.searchField.func_146180_a("");
            this.repo.setSearchString("");
            this.repo.updateView();
        }
        this.searchField.func_146192_a(mouseX, mouseY, button);
        if (this.scrollBar != null) {
            final int x = mouseX - this.getGuiLeft();
            final int y = mouseY - this.getGuiTop();
            flag = (x >= this.scrollBar.getX() && x <= this.scrollBar.getX() + 15 && y >= this.scrollBar.getY() && y <= this.scrollBar.getY() + this.scrollBar.getHeight());
            if (flag) {
                this.scrollBar.click(y);
            }
            this.repo.updateView();
            this.updateScroll();
        }
        if (button == 1) {
            for (final GuiButton btn : this.field_146292_n) {
                if (!btn.func_146116_c(this.field_146297_k, mouseX, mouseY)) {
                    continue;
                }
                super.func_73864_a(mouseX, mouseY, 0);
                return;
            }
        }
        super.func_73864_a(mouseX, mouseY, button);
    }
    
    protected void func_146273_a(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        if (this.scrollBar != null) {
            final int x = mouseX - this.getGuiLeft();
            final int y = mouseY - this.getGuiTop();
            final boolean flag = x >= this.scrollBar.getX() && x <= this.scrollBar.getX() + 15 && y >= this.scrollBar.getY() && y <= this.scrollBar.getY() + this.scrollBar.getHeight();
            if (flag) {
                this.scrollBar.click(y);
                this.repo.updateView();
                this.updateScroll();
            }
        }
        super.func_146273_a(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
    }
    
    protected void func_184098_a(final Slot slot, final int slotId, final int mouseButton, final ClickType type) {
        final EntityPlayer player = (EntityPlayer)this.field_146297_k.field_71439_g;
        if (slot instanceof SlotME) {
            ActionType action = null;
            IAEStack stack = null;
            switch (type) {
                case PICKUP: {
                    action = ((mouseButton == 1) ? ActionType.SPLIT_OR_PLACE_SINGLE : ActionType.PICKUP_OR_SETDOWN);
                    stack = ((SlotME)slot).getAEStack();
                    if (stack != null && action == ActionType.PICKUP_OR_SETDOWN && stack.getStackSize() == 0L && player.field_71071_by.func_70445_o().func_190926_b()) {
                        action = ActionType.AUTO_CRAFT;
                        break;
                    }
                    break;
                }
                case QUICK_MOVE: {
                    action = ((mouseButton == 1) ? ActionType.PICKUP_SINGLE : ActionType.SHIFT_MOVE);
                    stack = ((SlotME)slot).getAEStack();
                    break;
                }
                case CLONE: {
                    action = ActionType.AUTO_CRAFT;
                    stack = ((SlotME)slot).getAEStack();
                    break;
                }
            }
            if (action != null) {
                PacketHandler.sendToServer((IMessage)new PacketUIAction(action, stack));
            }
            return;
        }
        super.func_184098_a(slot, slotId, mouseButton, type);
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (this.func_146983_a(keyCode)) {
            return;
        }
        if (typedChar == 'B' && this.scrollBar != null) {
            this.scrollBar.wheel(1.0f);
        }
        if (AEUtil.getFocusKeyBinding().isActiveAndMatches(keyCode)) {
            this.searchField.func_146195_b(!this.searchField.func_146206_l());
        }
        if (this.searchField.func_146206_l() && keyCode == 28) {
            this.searchField.func_146195_b(false);
            return;
        }
        if (this.searchField.func_146201_a(typedChar, keyCode)) {
            this.repo.setSearchString(this.searchField.func_146179_b());
            this.repo.updateView();
            this.updateScroll();
            return;
        }
        super.func_73869_a(typedChar, keyCode);
    }
    
    @Override
    public void reload() {
        this.func_73866_w_();
    }
    
    @Override
    public void updateSetting(final Settings setting, final Enum value) {
        super.updateSetting(setting, value);
        this.repo.setSortOrder((SortOrder)((IConfigurableObject)this.field_147002_h).getConfigManager().getSetting(Settings.SORT_BY));
        this.repo.setSortDir((SortDir)((IConfigurableObject)this.field_147002_h).getConfigManager().getSetting(Settings.SORT_DIRECTION));
        this.repo.setViewMode((ViewItems)((IConfigurableObject)this.field_147002_h).getConfigManager().getSetting(Settings.VIEW_MODE));
        this.repo.updateView();
        this.updateScroll();
    }
    
    @Override
    protected ResourceLocation getGuiBackground() {
        return new ResourceLocation("thaumicenergistics", "textures/gui/arcane_crafting.png");
    }
    
    protected void func_146284_a(final GuiButton button) {
        if (button == this.clearButton) {
            PacketHandler.sendToServer((IMessage)new PacketUIAction(ActionType.CLEAR_GRID));
            return;
        }
        if (button == this.craftingStatusBtn) {
            PacketHandler.sendToServer((IMessage)new PacketOpenGUI(ModGUIs.AE2_CRAFT_STATUS, this.cat.getPartPos(), this.cat.getPartSide()));
            return;
        }
        if (button instanceof GuiImgButton) {
            final GuiImgButton btn = (GuiImgButton)button;
            final Enum currentValue = btn.getCurrentValue();
            final Enum next = ThEUtil.rotateEnum(currentValue, btn.getSetting().getPossibleValues(), Mouse.isButtonDown(1));
            btn.set(next);
            if (btn.getSetting() == Settings.TERMINAL_STYLE) {
                ThEConfig.client.terminalStyle = (TerminalStyle)next;
                ThEConfig.save();
                this.reload();
                return;
            }
            PacketHandler.sendToServer((IMessage)new PacketSettingChange(btn.getSetting(), next));
        }
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        int delta = Mouse.getEventDWheel();
        if (delta != 0) {
            if (func_146272_n()) {
                final Slot slot = this.getSlotUnderMouse();
                if (slot instanceof SlotME && slot.func_75216_d()) {
                    delta /= Math.abs(delta);
                    for (int k = 0; k < Math.abs(delta); ++k) {
                        PacketHandler.sendToServer((IMessage)new PacketUIAction((delta > 0) ? ActionType.SCROLL_DOWN : ActionType.SCROLL_UP, ((SlotME)slot).getAEStack()));
                    }
                }
            }
            else if (this.scrollBar != null) {
                this.scrollBar.wheel((float)delta);
            }
        }
    }
    
    private void addTerminalSlots(final int offsetX, final int offsetY) {
        for (int r = 0; r < this.rows; ++r) {
            for (int c = 0; c < 9; ++c) {
                this.addMESlot(new SlotME((MERepo<T>)this.repo, c + r * 9, offsetX + c * 18, offsetY + r * 18));
            }
        }
    }
    
    public void onMEStorageUpdate(final IItemList<IAEItemStack> list) {
        this.repo.clear();
        for (final IAEItemStack stack : list) {
            this.repo.postUpdate((T)stack);
        }
        this.repo.updateView();
        this.updateScroll();
    }
    
    public void setVisInfo(final float chunkVis, final float visRequired, final float discount) {
        this.visAvailable = chunkVis;
        this.visRequired = visRequired;
        this.discount = discount;
    }
    
    public void updateScroll() {
        this.scrollBar.setRows(this.rows);
        this.scrollBar.setRange(0, (this.repo.size() + 8) / 9 - this.rows, Math.max(1, this.rows / 6));
    }
}
