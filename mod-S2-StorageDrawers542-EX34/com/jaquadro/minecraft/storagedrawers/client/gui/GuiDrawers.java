// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.client.gui;

import com.jaquadro.minecraft.storagedrawers.inventory.SlotStorage;
import java.util.Iterator;
import java.util.List;
import com.jaquadro.minecraft.storagedrawers.inventory.SlotUpgrade;
import net.minecraft.inventory.Slot;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.storagedrawers.inventory.ContainerDrawers;
import com.jaquadro.minecraft.storagedrawers.inventory.ContainerDrawers4;
import com.jaquadro.minecraft.storagedrawers.inventory.ContainerDrawersComp;
import com.jaquadro.minecraft.storagedrawers.inventory.ContainerDrawers2;
import com.jaquadro.minecraft.storagedrawers.inventory.ContainerDrawers1;
import net.minecraft.inventory.Container;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.InventoryPlayer;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import com.jaquadro.minecraft.storagedrawers.client.renderer.StorageRenderItem;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiDrawers extends GuiContainer
{
    private static final ResourceLocation guiTextures1;
    private static final ResourceLocation guiTextures2;
    private static final ResourceLocation guiTextures4;
    private static final ResourceLocation guiTexturesComp;
    private static final int smDisabledX = 176;
    private static final int smDisabledY = 0;
    private static final Object[] empty;
    private static StorageRenderItem storageItemRender;
    private TileEntityDrawers tileDrawers;
    
    public GuiDrawers(final InventoryPlayer inventory, final TileEntityDrawers tileEntity) {
        super(getContainer(inventory, tileEntity));
        this.tileDrawers = tileEntity;
        this.field_146999_f = 176;
        this.field_147000_g = 199;
        if (GuiDrawers.storageItemRender == null) {
            final Minecraft minecraft = Minecraft.func_71410_x();
            final RenderItem defaultRenderItem = minecraft.func_175599_af();
            GuiDrawers.storageItemRender = new StorageRenderItem(minecraft.func_110434_K(), defaultRenderItem.func_175037_a().func_178083_a(), minecraft.getItemColors());
        }
        this.field_146296_j = GuiDrawers.storageItemRender;
    }
    
    private static Container getContainer(final InventoryPlayer inventory, final TileEntityDrawers tile) {
        switch (tile.getDrawerCount()) {
            case 1: {
                return new ContainerDrawers1(inventory, tile);
            }
            case 2: {
                return new ContainerDrawers2(inventory, tile);
            }
            case 3: {
                return new ContainerDrawersComp(inventory, tile);
            }
            case 4: {
                return new ContainerDrawers4(inventory, tile);
            }
            default: {
                return null;
            }
        }
    }
    
    public void func_73863_a(final int p_73863_1_, final int p_73863_2_, final float p_73863_3_) {
        final RenderItem ri = this.setItemRender(GuiDrawers.storageItemRender);
        if (this.field_147002_h instanceof ContainerDrawers) {
            ((ContainerDrawers)this.field_147002_h).activeRenderItem = GuiDrawers.storageItemRender;
        }
        super.func_73863_a(p_73863_1_, p_73863_2_, p_73863_3_);
        if (this.field_147002_h instanceof ContainerDrawers) {
            ((ContainerDrawers)this.field_147002_h).activeRenderItem = null;
            GuiDrawers.storageItemRender.overrideStack = ItemStack.field_190927_a;
        }
        this.setItemRender(ri);
        this.func_191948_b(p_73863_1_, p_73863_2_);
    }
    
    protected void func_146979_b(final int p_146979_1_, final int p_146979_2_) {
        final String name = this.tileDrawers.func_145818_k_() ? this.tileDrawers.func_70005_c_() : I18n.func_135052_a(this.tileDrawers.func_70005_c_(), GuiDrawers.empty);
        this.field_146289_q.func_78276_b(name, 8, 6, 4210752);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("storagedrawers.container.upgrades", GuiDrawers.empty), 8, 75, 4210752);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("container.inventory", GuiDrawers.empty), 8, this.field_147000_g - 96 + 2, 4210752);
    }
    
    protected void func_146976_a(final float p_146976_1_, final int p_146976_2_, final int p_146976_3_) {
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.tileDrawers.getDrawerCount() == 1) {
            this.field_146297_k.func_110434_K().func_110577_a(GuiDrawers.guiTextures1);
        }
        else if (this.tileDrawers.getDrawerCount() == 2) {
            this.field_146297_k.func_110434_K().func_110577_a(GuiDrawers.guiTextures2);
        }
        else if (this.tileDrawers.getDrawerCount() == 4) {
            this.field_146297_k.func_110434_K().func_110577_a(GuiDrawers.guiTextures4);
        }
        else {
            this.field_146297_k.func_110434_K().func_110577_a(GuiDrawers.guiTexturesComp);
        }
        final int guiX = (this.field_146294_l - this.field_146999_f) / 2;
        final int guiY = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(guiX, guiY, 0, 0, this.field_146999_f, this.field_147000_g);
        if (this.field_147002_h instanceof ContainerDrawers) {
            final ContainerDrawers container = (ContainerDrawers)this.field_147002_h;
            final List<Slot> storageSlots = container.getStorageSlots();
            for (final Slot slot : storageSlots) {
                this.func_73729_b(guiX + slot.field_75223_e, guiY + slot.field_75221_f, 176, 0, 16, 16);
            }
            final List<Slot> upgradeSlots = container.getUpgradeSlots();
            for (final Slot slot2 : upgradeSlots) {
                if (slot2 instanceof SlotUpgrade && !((SlotUpgrade)slot2).canTakeStack()) {
                    this.func_73729_b(guiX + slot2.field_75223_e, guiY + slot2.field_75221_f, 176, 0, 16, 16);
                }
            }
        }
    }
    
    protected boolean func_146978_c(final int x, final int y, final int width, final int height, final int originX, final int originY) {
        if (this.field_147002_h instanceof ContainerDrawers) {
            final ContainerDrawers container = (ContainerDrawers)this.field_147002_h;
            final List<Slot> storageSlots = container.getStorageSlots();
            for (final Slot slot : storageSlots) {
                if (slot instanceof SlotStorage && slot.field_75223_e == x && slot.field_75221_f == y) {
                    return false;
                }
            }
            final List<Slot> upgradeSlots = container.getUpgradeSlots();
            for (final Slot slot2 : upgradeSlots) {
                if (slot2 instanceof SlotUpgrade && !((SlotUpgrade)slot2).canTakeStack() && slot2.field_75223_e == x && slot2.field_75221_f == y) {
                    return false;
                }
            }
        }
        return super.func_146978_c(x, y, width, height, originX, originY);
    }
    
    private RenderItem setItemRender(final RenderItem renderItem) {
        final RenderItem prev = this.field_146296_j;
        this.field_146296_j = renderItem;
        return prev;
    }
    
    static {
        guiTextures1 = new ResourceLocation("storagedrawers", "textures/gui/drawers_1.png");
        guiTextures2 = new ResourceLocation("storagedrawers", "textures/gui/drawers_2.png");
        guiTextures4 = new ResourceLocation("storagedrawers", "textures/gui/drawers_4.png");
        guiTexturesComp = new ResourceLocation("storagedrawers", "textures/gui/drawers_comp.png");
        empty = new Object[0];
    }
}
