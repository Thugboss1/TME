// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.player;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.renderer.RenderHelper;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.client.CustomNpcResourceListener;
import net.minecraft.client.renderer.GlStateManager;
import noppes.npcs.NoppesUtilPlayer;
import noppes.npcs.constants.EnumPlayerPacket;
import net.minecraft.client.gui.GuiButton;
import noppes.npcs.client.gui.util.GuiNpcButton;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.inventory.Container;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.item.ItemStack;
import noppes.npcs.containers.ContainerNPCBankInterface;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.client.gui.util.IGuiData;
import noppes.npcs.client.gui.util.GuiContainerNPCInterface;

public class GuiNPCBankChest extends GuiContainerNPCInterface implements IGuiData
{
    private final ResourceLocation resource;
    private ContainerNPCBankInterface container;
    private int availableSlots;
    private int maxSlots;
    private int unlockedSlots;
    private ItemStack currency;
    
    public GuiNPCBankChest(final EntityNPCInterface npc, final ContainerNPCBankInterface container) {
        super(npc, container);
        this.resource = new ResourceLocation("customnpcs", "textures/gui/bankchest.png");
        this.availableSlots = 0;
        this.maxSlots = 1;
        this.unlockedSlots = 1;
        this.container = container;
        this.title = "";
        this.field_146291_p = false;
        this.field_147000_g = 235;
        this.closeOnEsc = true;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.availableSlots = 0;
        if (this.maxSlots > 1) {
            for (int i = 0; i < this.maxSlots; ++i) {
                final GuiNpcButton button = new GuiNpcButton(i, this.field_147003_i - 50, this.field_147009_r + 10 + i * 24, 50, 20, I18n.func_74838_a("gui.tab") + " " + (i + 1));
                if (i > this.unlockedSlots) {
                    button.setEnabled(false);
                }
                this.addButton(button);
                ++this.availableSlots;
            }
            if (this.availableSlots == 1) {
                this.field_146292_n.clear();
            }
        }
        if (!this.container.isAvailable()) {
            this.addButton(new GuiNpcButton(8, this.field_147003_i + 48, this.field_147009_r + 48, 80, 20, I18n.func_74838_a("bank.unlock")));
        }
        else if (this.container.canBeUpgraded()) {
            this.addButton(new GuiNpcButton(9, this.field_147003_i + 48, this.field_147009_r + 48, 80, 20, I18n.func_74838_a("bank.upgrade")));
        }
        if (this.maxSlots > 1) {
            this.getButton(this.container.slot).field_146125_m = false;
            this.getButton(this.container.slot).setEnabled(false);
        }
    }
    
    public void func_146284_a(final GuiButton guibutton) {
        super.func_146284_a(guibutton);
        final int id = guibutton.field_146127_k;
        if (id < 6) {
            NoppesUtilPlayer.sendData(EnumPlayerPacket.BankSlotOpen, id, this.container.bankid);
        }
        if (id == 8) {
            NoppesUtilPlayer.sendData(EnumPlayerPacket.BankUnlock, new Object[0]);
        }
        if (id == 9) {
            NoppesUtilPlayer.sendData(EnumPlayerPacket.BankUpgrade, new Object[0]);
        }
    }
    
    @Override
    protected void func_146976_a(final float f, final int i, final int j) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(this.resource);
        final int l = (this.field_146294_l - this.field_146999_f) / 2;
        final int i2 = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(l, i2, 0, 0, this.field_146999_f, 6);
        if (!this.container.isAvailable()) {
            this.func_73729_b(l, i2 + 6, 0, 6, this.field_146999_f, 64);
            this.func_73729_b(l, i2 + 70, 0, 124, this.field_146999_f, 98);
            final int x = this.field_147003_i + 30;
            final int y = this.field_147009_r + 8;
            this.field_146289_q.func_78276_b(I18n.func_74838_a("bank.unlockCosts") + ":", x, y + 4, CustomNpcResourceListener.DefaultTextColor);
            this.drawItem(x + 90, y, this.currency, i, j);
        }
        else if (this.container.isUpgraded()) {
            this.func_73729_b(l, i2 + 60, 0, 60, this.field_146999_f, 162);
            this.func_73729_b(l, i2 + 6, 0, 60, this.field_146999_f, 64);
        }
        else if (this.container.canBeUpgraded()) {
            this.func_73729_b(l, i2 + 6, 0, 6, this.field_146999_f, 216);
            final int x = this.field_147003_i + 30;
            final int y = this.field_147009_r + 8;
            this.field_146289_q.func_78276_b(I18n.func_74838_a("bank.upgradeCosts") + ":", x, y + 4, CustomNpcResourceListener.DefaultTextColor);
            this.drawItem(x + 90, y, this.currency, i, j);
        }
        else {
            this.func_73729_b(l, i2 + 6, 0, 60, this.field_146999_f, 162);
        }
        if (this.maxSlots > 1) {
            for (int ii = 0; ii < this.maxSlots; ++ii) {
                if (this.availableSlots == ii) {
                    break;
                }
                this.field_146289_q.func_78276_b("Tab " + (ii + 1), this.field_147003_i - 40, this.field_147009_r + 16 + ii * 24, 16777215);
            }
        }
        super.func_146976_a(f, i, j);
    }
    
    private void drawItem(final int x, final int y, final ItemStack item, final int mouseX, final int mouseY) {
        if (NoppesUtilServer.IsItemStackNull(item)) {
            return;
        }
        GlStateManager.func_179091_B();
        RenderHelper.func_74520_c();
        this.field_146296_j.func_180450_b(item, x, y);
        this.field_146296_j.func_175030_a(this.field_146289_q, item, x, y);
        RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        if (this.func_146978_c(x - this.field_147003_i, y - this.field_147009_r, 16, 16, mouseX, mouseY)) {
            this.func_146285_a(item, mouseX, mouseY);
        }
    }
    
    @Override
    public void save() {
    }
    
    @Override
    public void setGuiData(final NBTTagCompound compound) {
        this.maxSlots = compound.func_74762_e("MaxSlots");
        this.unlockedSlots = compound.func_74762_e("UnlockedSlots");
        if (compound.func_74764_b("Currency")) {
            this.currency = new ItemStack(compound.func_74775_l("Currency"));
        }
        else {
            this.currency = ItemStack.field_190927_a;
        }
        if (this.container.currency != null) {
            this.container.currency.item = this.currency;
        }
        this.func_73866_w_();
    }
}
