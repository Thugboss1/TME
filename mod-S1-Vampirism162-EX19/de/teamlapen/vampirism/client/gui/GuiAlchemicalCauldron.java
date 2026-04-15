// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.Container;
import de.teamlapen.vampirism.inventory.AlchemicalCauldronContainer;
import de.teamlapen.lib.lib.inventory.InventorySlot;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiAlchemicalCauldron extends GuiContainer
{
    private static final ResourceLocation BACKGROUND;
    private final IInventory cauldron;
    private final InventoryPlayer playerInventory;
    
    public GuiAlchemicalCauldron(final InventoryPlayer inventoryPlayer, final InventorySlot.IInventorySlotInventory tile) {
        super((Container)new AlchemicalCauldronContainer(inventoryPlayer, tile));
        this.cauldron = (IInventory)tile;
        this.playerInventory = inventoryPlayer;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiAlchemicalCauldron.BACKGROUND);
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.field_147000_g);
        final int k = this.getBurnLeftScaled(13);
        if (k > 0) {
            this.func_73729_b(i + 56, j + 36 + 12 - k, 176, 12 - k, 14, k + 1);
        }
        int l = this.getCookProgressScaled(24);
        this.func_73729_b(i + 79, j + 34, 176, 14, l + 1, 16);
        l = this.getCookProgressScaled(30);
        this.func_73729_b(i + 142, j + 28 + 30 - l, 176, 60 - l, 12, l);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        final String s = this.cauldron.func_145748_c_().func_150260_c();
        this.field_146289_q.func_78276_b(s, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(s) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(this.playerInventory.func_145748_c_().func_150260_c(), 8, this.field_147000_g - 96 + 2, 4210752);
    }
    
    private int getBurnLeftScaled(final int pixels) {
        int totalBurnTime = this.cauldron.func_174887_a_(0);
        if (totalBurnTime == 0) {
            totalBurnTime = 200;
        }
        return this.cauldron.func_174887_a_(1) * pixels / totalBurnTime;
    }
    
    private int getCookProgressScaled(final int pixels) {
        final int cookTime = this.cauldron.func_174887_a_(3);
        final int totalCookTime = this.cauldron.func_174887_a_(2);
        return (totalCookTime != 0 && cookTime != 0) ? (cookTime * pixels / totalCookTime) : 0;
    }
    
    static {
        BACKGROUND = new ResourceLocation("vampirism:textures/gui/alchemical_cauldron.png");
    }
}
