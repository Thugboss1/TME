// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.bag;

import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.block.ModBlocks;
import net.minecraftforge.items.SlotItemHandler;
import net.minecraft.inventory.Slot;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiFlowerBag extends GuiContainer
{
    private static final ResourceLocation texture;
    
    public GuiFlowerBag(final InventoryPlayer playerInv, final InventoryFlowerBag flowerBagInv) {
        super((Container)new ContainerFlowerBag(playerInv, flowerBagInv));
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        final String s = I18n.func_135052_a("item.botania:flowerBag.name", new Object[0]);
        this.field_146289_q.func_78276_b(s, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(s) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("container.inventory", new Object[0]), 8, this.field_147000_g - 96 + 2, 4210752);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiFlowerBag.texture);
        final int k = (this.field_146294_l - this.field_146999_f) / 2;
        final int l = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(k, l, 0, 0, this.field_146999_f, this.field_147000_g);
        final List<Slot> slotList = this.field_147002_h.field_75151_b;
        for (final Slot slot : slotList) {
            if (slot instanceof SlotItemHandler) {
                final SlotItemHandler slotf = (SlotItemHandler)slot;
                if (slotf.func_75216_d()) {
                    continue;
                }
                final ItemStack stack = new ItemStack(ModBlocks.flower, 1, slotf.getSlotIndex());
                final int x = this.field_147003_i + slotf.field_75223_e;
                final int y = this.field_147009_r + slotf.field_75221_f;
                RenderHelper.func_74520_c();
                this.field_146297_k.func_175599_af().func_175042_a(stack, x, y);
                RenderHelper.func_74518_a();
                this.field_146297_k.field_71466_p.func_175063_a("0", (float)(x + 11), (float)(y + 9), 16737894);
            }
        }
    }
    
    static {
        texture = new ResourceLocation("botania:textures/gui/flowerBag.png");
    }
}
