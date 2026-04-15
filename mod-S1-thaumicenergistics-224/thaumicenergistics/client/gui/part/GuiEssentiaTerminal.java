// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.client.gui.part;

import net.minecraft.util.ResourceLocation;
import appeng.api.storage.data.IItemList;
import thaumicenergistics.network.packets.PacketSettingChange;
import thaumicenergistics.config.ThEConfig;
import thaumicenergistics.util.ThEUtil;
import org.lwjgl.input.Mouse;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thaumicenergistics.network.PacketHandler;
import thaumicenergistics.network.packets.PacketUIAction;
import thaumicenergistics.container.ActionType;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import java.io.IOException;
import java.util.Iterator;
import appeng.api.config.SortDir;
import appeng.api.config.SortOrder;
import thaumicenergistics.client.gui.GuiBase;
import net.minecraft.client.resources.I18n;
import appeng.api.util.IConfigManager;
import thaumicenergistics.container.slot.ThESlot;
import net.minecraft.client.gui.GuiButton;
import appeng.api.config.Settings;
import appeng.api.util.IConfigurableObject;
import thaumicenergistics.container.slot.SlotME;
import appeng.api.config.TerminalStyle;
import thaumicenergistics.api.ThEApi;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.data.IAEStack;
import thaumicenergistics.client.gui.helpers.MERepo;
import thaumicenergistics.container.ContainerBase;
import thaumicenergistics.container.part.ContainerEssentiaTerminal;
import appeng.client.gui.widgets.GuiImgButton;
import thaumicenergistics.client.gui.helpers.GuiScrollBar;
import thaumicenergistics.api.storage.IEssentiaStorageChannel;
import thaumicenergistics.api.storage.IAEEssentiaStack;

public class GuiEssentiaTerminal extends GuiAbstractTerminal<IAEEssentiaStack, IEssentiaStorageChannel>
{
    private GuiScrollBar scrollBar;
    private GuiImgButton sortByButton;
    private GuiImgButton sortDirButton;
    private GuiImgButton terminalSizeButton;
    private int rows;
    
    public GuiEssentiaTerminal(final ContainerEssentiaTerminal container) {
        super(container);
        this.rows = 6;
        this.repo = (MERepo<T>)new MERepo<IAEStack<T>>((Class<? extends appeng.api.storage.IStorageChannel<T>>)IEssentiaStorageChannel.class);
    }
    
    public void func_73866_w_() {
        this.field_146999_f = 197;
        this.field_147000_g = 114;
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
        this.addTerminalSlots(9, 18);
        this.field_146292_n.clear();
        super.func_73866_w_();
        final IConfigManager cm = ((IConfigurableObject)this.field_147002_h).getConfigManager();
        this.sortByButton = new GuiImgButton(this.getGuiLeft() - 18, this.getGuiTop() + 8, (Enum)Settings.SORT_BY, cm.getSetting(Settings.SORT_BY));
        this.sortDirButton = new GuiImgButton(this.getGuiLeft() - 18, this.getGuiTop() + 28, (Enum)Settings.SORT_DIRECTION, cm.getSetting(Settings.SORT_DIRECTION));
        this.terminalSizeButton = new GuiImgButton(this.getGuiLeft() - 18, this.getGuiTop() + 48, (Enum)Settings.TERMINAL_STYLE, (Enum)ThEApi.instance().config().terminalStyle());
        this.func_189646_b((GuiButton)this.sortByButton);
        this.func_189646_b((GuiButton)this.sortDirButton);
        this.func_189646_b((GuiButton)this.terminalSizeButton);
        this.field_147002_h.field_75151_b.forEach(slot -> {
            if (slot instanceof ThESlot) {
                ((ThESlot)slot).recalculateY(this.rows);
            }
        });
    }
    
    @Override
    public void reload() {
        this.func_73866_w_();
    }
    
    private void addTerminalSlots(final int offsetX, final int offsetY) {
        for (int r = 0; r < this.rows; ++r) {
            for (int c = 0; c < 9; ++c) {
                this.addMESlot(new SlotME((MERepo<T>)this.repo, c + r * 9, offsetX + c * 18, offsetY + r * 18));
            }
        }
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        this.field_146297_k.func_110434_K().func_110577_a(this.getGuiBackground());
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.getXSize(), 18);
        this.func_73729_b(this.field_147003_i + 100, this.field_147009_r, 5, 0, 70, 16);
        this.func_73729_b(this.field_147003_i + 50, this.field_147009_r, 5, 0, 70, 16);
        for (int i = 0; i < this.rows; ++i) {
            this.func_73729_b(this.field_147003_i, this.field_147009_r + 18 + i * 18, 0, 18, this.getXSize(), 18);
        }
        this.func_73729_b(this.field_147003_i, this.field_147009_r + 16 + this.rows * 18, 0, 70, this.getXSize(), 176);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        this.field_146289_q.func_78276_b(ThEApi.instance().lang().guiEssentiaTerminal().getLocalizedKey(new Object[0]), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("container.inventory", new Object[0]), 8, this.getYSize() - 93, 4210752);
        if (this.scrollBar != null) {
            this.scrollBar.draw(this);
        }
    }
    
    @Override
    public void updateSetting(final Settings setting, final Enum value) {
        super.updateSetting(setting, value);
        this.repo.setSortOrder((SortOrder)((IConfigurableObject)this.field_147002_h).getConfigManager().getSetting(Settings.SORT_BY));
        this.repo.setSortDir((SortDir)((IConfigurableObject)this.field_147002_h).getConfigManager().getSetting(Settings.SORT_DIRECTION));
        this.repo.updateView();
        this.updateScroll();
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
        if (this.scrollBar != null) {
            final int x = mouseX - this.getGuiLeft();
            final int y = mouseY - this.getGuiTop();
            final boolean flag = x >= this.scrollBar.getX() && x <= this.scrollBar.getX() + 15 && y >= this.scrollBar.getY() && y <= this.scrollBar.getY() + this.scrollBar.getHeight();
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
        if (slot instanceof SlotME) {
            if (slot.func_75216_d()) {
                PacketHandler.sendToServer((IMessage)new PacketUIAction(ActionType.FILL_ESSENTIA_ITEM, ((SlotME)slot).getAEStack()));
            }
            else {
                PacketHandler.sendToServer((IMessage)new PacketUIAction(ActionType.EMPTY_ESSENTIA_ITEM));
            }
            return;
        }
        super.func_184098_a(slot, slotId, mouseButton, type);
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        final int delta = Mouse.getEventDWheel();
        if (delta != 0 && this.scrollBar != null) {
            this.scrollBar.wheel((float)delta);
        }
    }
    
    protected void func_146284_a(final GuiButton button) {
        if (button instanceof GuiImgButton) {
            final GuiImgButton btn = (GuiImgButton)button;
            final Enum currentValue = btn.getCurrentValue();
            Enum next = ThEUtil.rotateEnum(currentValue, btn.getSetting().getPossibleValues(), Mouse.isButtonDown(1));
            if (next.equals(SortOrder.MOD)) {
                next = ThEUtil.rotateEnum(next, btn.getSetting().getPossibleValues(), Mouse.isButtonDown(1));
            }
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
    
    public void onMEStorageUpdate(final IItemList<IAEEssentiaStack> list) {
        this.repo.clear();
        for (final IAEEssentiaStack stack : list) {
            this.repo.postUpdate((T)stack);
        }
        this.repo.updateView();
        this.updateScroll();
    }
    
    public void updateScroll() {
        this.scrollBar.setRows(this.rows);
        this.scrollBar.setRange(0, (this.repo.size() + 8) / 9 - this.rows, Math.max(1, this.rows / 6));
    }
    
    @Override
    protected ResourceLocation getGuiBackground() {
        return new ResourceLocation("appliedenergistics2", "textures/guis/terminal.png");
    }
}
