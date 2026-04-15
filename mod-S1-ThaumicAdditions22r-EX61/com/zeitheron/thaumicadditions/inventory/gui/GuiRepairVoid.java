// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.gui;

import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.Slot;
import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.thaumicadditions.net.PacketSetVoidItemName;
import com.zeitheron.hammercore.net.HCNet;
import java.io.IOException;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.gui.GuiTextField;
import com.zeitheron.thaumicadditions.inventory.container.ContainerRepairVoid;
import net.minecraft.util.ResourceLocation;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiRepairVoid extends GuiContainer implements IContainerListener
{
    private static final ResourceLocation ANVIL_RESOURCE;
    private final ContainerRepairVoid anvil;
    private GuiTextField nameField;
    private final InventoryPlayer playerInventory;
    
    public GuiRepairVoid(final InventoryPlayer inventoryIn, final World worldIn, final BlockPos posIn) {
        super((Container)new ContainerRepairVoid(inventoryIn, worldIn, posIn, (EntityPlayer)Minecraft.func_71410_x().field_71439_g));
        this.playerInventory = inventoryIn;
        this.anvil = (ContainerRepairVoid)this.field_147002_h;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        Keyboard.enableRepeatEvents(true);
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        (this.nameField = new GuiTextField(0, this.field_146289_q, i + 62, j + 24, 103, 12)).func_146193_g(-1);
        this.nameField.func_146204_h(-1);
        this.nameField.func_146185_a(false);
        this.nameField.func_146203_f(35);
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
        GlStateManager.func_179084_k();
        this.field_146289_q.func_78276_b(I18n.func_135052_a("container.repair", new Object[0]), 60, 6, 4210752);
        if (this.anvil.maximumCost > 0) {
            int i = 8453920;
            boolean flag = true;
            String s = I18n.func_135052_a("container.repair.cost", new Object[] { this.anvil.maximumCost });
            if (this.anvil.maximumCost >= 40 && !this.field_146297_k.field_71439_g.field_71075_bZ.field_75098_d) {
                s = I18n.func_135052_a("container.repair.expensive", new Object[0]);
                i = 16736352;
            }
            else if (!this.anvil.func_75139_a(2).func_75216_d()) {
                flag = false;
            }
            else if (!this.anvil.func_75139_a(2).func_82869_a(this.playerInventory.field_70458_d)) {
                i = 16736352;
            }
            if (flag) {
                final int j = 0xFF000000 | (i & 0xFCFCFC) >> 2 | (i & 0xFF000000);
                final int k = this.field_146999_f - 8 - this.field_146289_q.func_78256_a(s);
                final int l = 67;
                if (this.field_146289_q.func_82883_a()) {
                    func_73734_a(k - 3, 65, this.field_146999_f - 7, 77, -16777216);
                    func_73734_a(k - 2, 66, this.field_146999_f - 8, 76, -12895429);
                }
                else {
                    this.field_146289_q.func_78276_b(s, k, 68, j);
                    this.field_146289_q.func_78276_b(s, k + 1, 67, j);
                    this.field_146289_q.func_78276_b(s, k + 1, 68, j);
                }
                this.field_146289_q.func_78276_b(s, k, 67, i);
            }
        }
        GlStateManager.func_179145_e();
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (this.nameField.func_146201_a(typedChar, keyCode)) {
            this.renameItem();
        }
        else {
            super.func_73869_a(typedChar, keyCode);
        }
    }
    
    private void renameItem() {
        String s = this.nameField.func_146179_b();
        final Slot slot = this.anvil.func_75139_a(0);
        if (slot != null && slot.func_75216_d() && !slot.func_75211_c().func_82837_s() && s.equals(slot.func_75211_c().func_82833_r())) {
            s = "";
        }
        this.anvil.updateItemName(s);
        HCNet.INSTANCE.sendToServer((IPacket)PacketSetVoidItemName.create(s));
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        this.nameField.func_146192_a(mouseX, mouseY, mouseButton);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
        GlStateManager.func_179140_f();
        GlStateManager.func_179084_k();
        this.nameField.func_146194_f();
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiRepairVoid.ANVIL_RESOURCE);
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.field_147000_g);
        this.func_73729_b(i + 59, j + 20, 0, this.field_147000_g + (this.anvil.func_75139_a(0).func_75216_d() ? 0 : 16), 110, 16);
        if ((this.anvil.func_75139_a(0).func_75216_d() || this.anvil.func_75139_a(1).func_75216_d()) && !this.anvil.func_75139_a(2).func_75216_d()) {
            this.func_73729_b(i + 99, j + 45, this.field_146999_f, 0, 28, 21);
        }
    }
    
    public void func_71110_a(final Container containerToSend, final NonNullList<ItemStack> itemsList) {
        this.func_71111_a(containerToSend, 0, containerToSend.func_75139_a(0).func_75211_c());
    }
    
    public void func_71111_a(final Container containerToSend, final int slotInd, final ItemStack stack) {
        if (slotInd == 0) {
            this.nameField.func_146180_a(stack.func_190926_b() ? "" : stack.func_82833_r());
            this.nameField.func_146184_c(!stack.func_190926_b());
            if (!stack.func_190926_b()) {
                this.renameItem();
            }
        }
    }
    
    public void func_71112_a(final Container containerIn, final int varToUpdate, final int newValue) {
    }
    
    public void func_175173_a(final Container containerIn, final IInventory inventory) {
    }
    
    static {
        ANVIL_RESOURCE = new ResourceLocation("textures/gui/container/anvil.png");
    }
}
