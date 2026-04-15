// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.robit;

import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketCustomPayload;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.Unpooled;
import net.minecraft.client.resources.I18n;
import mekanism.common.util.LangUtils;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.robit.ContainerRobitRepair;
import mekanism.common.entity.EntityRobit;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ContainerRepair;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.inventory.IContainerListener;

@SideOnly(Side.CLIENT)
public class GuiRobitRepair extends GuiRobit implements IContainerListener
{
    private final ContainerRepair repairContainer;
    private final InventoryPlayer playerInventory;
    private GuiTextField itemNameField;
    
    public GuiRobitRepair(final InventoryPlayer inventory, final EntityRobit entity) {
        super(entity, (Container)new ContainerRobitRepair(inventory, entity));
        this.playerInventory = inventory;
        this.repairContainer = (ContainerRobitRepair)this.field_147002_h;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        Keyboard.enableRepeatEvents(true);
        (this.itemNameField = new GuiTextField(0, this.field_146289_q, this.field_147003_i + 62, this.field_147009_r + 24, 103, 12)).func_146193_g(-1);
        this.itemNameField.func_146204_h(-1);
        this.itemNameField.func_146185_a(false);
        this.itemNameField.func_146203_f(30);
        this.field_147002_h.func_82847_b((IContainerListener)this);
        this.field_147002_h.func_75132_a((IContainerListener)this);
    }
    
    public void func_146281_b() {
        super.func_146281_b();
        Keyboard.enableRepeatEvents(false);
        this.field_147002_h.func_82847_b((IContainerListener)this);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        GlStateManager.func_179140_f();
        this.field_146289_q.func_78276_b(LangUtils.localize("container.repair"), 60, 6, 4210752);
        if (this.repairContainer.field_82854_e > 0) {
            int k = 8453920;
            boolean flag = true;
            String s = I18n.func_135052_a("container.repair.cost", new Object[] { this.repairContainer.field_82854_e });
            if (this.repairContainer.field_82854_e >= 40 && !this.field_146297_k.field_71439_g.field_71075_bZ.field_75098_d) {
                s = LangUtils.localize("container.repair.expensive");
                k = 16736352;
            }
            else if (!this.repairContainer.func_75139_a(2).func_75216_d()) {
                flag = false;
            }
            else if (!this.repairContainer.func_75139_a(2).func_82869_a(this.playerInventory.field_70458_d)) {
                k = 16736352;
            }
            if (flag) {
                final int l = 0xFF000000 | (k & 0xFCFCFC) >> 2 | (k & 0xFF000000);
                final int i1 = this.field_146999_f - 25 - 8 - this.field_146289_q.func_78256_a(s);
                final byte b0 = 67;
                if (this.field_146289_q.func_82883_a()) {
                    func_73734_a(i1 - 3, b0 - 2, this.field_146999_f - 25 - 7, b0 + 10, -16777216);
                    func_73734_a(i1 - 2, b0 - 1, this.field_146999_f - 25 - 8, b0 + 9, -12895429);
                }
                else {
                    this.field_146289_q.func_78276_b(s, i1, b0 + 1, l);
                    this.field_146289_q.func_78276_b(s, i1 + 1, (int)b0, l);
                    this.field_146289_q.func_78276_b(s, i1 + 1, b0 + 1, l);
                }
                this.field_146289_q.func_78276_b(s, i1, (int)b0, k);
            }
        }
        GlStateManager.func_179145_e();
        super.func_146979_b(mouseX, mouseY);
    }
    
    protected void func_73869_a(final char c, final int i) throws IOException {
        if (this.itemNameField.func_146201_a(c, i)) {
            this.repairContainer.func_82850_a(this.itemNameField.func_146179_b());
            this.field_146297_k.field_71439_g.field_71174_a.func_147297_a((Packet)new CPacketCustomPayload("MC|ItemName", new PacketBuffer(Unpooled.buffer()).func_180714_a(this.itemNameField.func_146179_b())));
        }
        else {
            super.func_73869_a(c, i);
        }
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
        super.func_73864_a(mouseX, mouseY, button);
        this.itemNameField.func_146192_a(mouseX, mouseY, button);
    }
    
    @Override
    protected boolean shouldOpenGui(final int id) {
        return id != 4;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTick) {
        super.func_73863_a(mouseX, mouseY, partialTick);
        GlStateManager.func_179140_f();
        this.itemNameField.func_146194_f();
        GlStateManager.func_179145_e();
    }
    
    @Override
    protected String getBackgroundImage() {
        return "GuiRobitRepair.png";
    }
    
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        this.func_73729_b(this.field_147003_i + 59, this.field_147009_r + 20, 0, this.field_147000_g + (this.repairContainer.func_75139_a(0).func_75216_d() ? 0 : 16), 110, 16);
        if ((this.repairContainer.func_75139_a(0).func_75216_d() || this.repairContainer.func_75139_a(1).func_75216_d()) && !this.repairContainer.func_75139_a(2).func_75216_d()) {
            this.func_73729_b(this.field_147003_i + 99, this.field_147009_r + 45, this.field_146999_f + 18, 36, 28, 21);
        }
    }
    
    public void func_71110_a(@Nonnull final Container container, @Nonnull final NonNullList<ItemStack> list) {
        this.func_71111_a(container, 0, container.func_75139_a(0).func_75211_c());
    }
    
    public void func_71111_a(@Nonnull final Container container, final int slotID, @Nonnull final ItemStack itemstack) {
        if (slotID == 0) {
            this.itemNameField.func_146180_a(itemstack.func_190926_b() ? "" : itemstack.func_82833_r());
            this.itemNameField.func_146184_c(!itemstack.func_190926_b());
            if (!itemstack.func_190926_b()) {
                this.repairContainer.func_82850_a(this.itemNameField.func_146179_b());
                this.field_146297_k.field_71439_g.field_71174_a.func_147297_a((Packet)new CPacketCustomPayload("MC|ItemName", new PacketBuffer(Unpooled.buffer()).func_180714_a(this.itemNameField.func_146179_b())));
            }
        }
    }
    
    public void func_71112_a(@Nonnull final Container containerIn, final int varToUpdate, final int newValue) {
    }
    
    public void func_175173_a(@Nonnull final Container containerIn, @Nonnull final IInventory inventory) {
    }
}
