// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.gui;

import net.minecraft.client.resources.I18n;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GUIWardedChest extends GuiContainer
{
    protected static final ResourceLocation TEXTURE;
    protected InventoryPlayer inv;
    
    public GUIWardedChest(final Container c, final InventoryPlayer i) {
        super(c);
        this.inv = i;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GUIWardedChest.TEXTURE);
        final int width = (this.field_146294_l - this.field_146999_f) / 2;
        final int height = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(width, height, 0, 0, this.field_146999_f, 71);
        this.func_73729_b(width, height + 54 + 17, 0, 126, this.field_146999_f, 96);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        final String name = I18n.func_135052_a("tile." + TABlocks.WARDED_CHEST.getRegistryName().toString().replace(':', '.') + ".name", new Object[0]);
        this.field_146289_q.func_78276_b(name, 8, 6, 4210752);
        this.field_146289_q.func_78276_b(this.inv.func_145748_c_().func_150260_c(), 8, this.field_147000_g - 96 + 4, 4210752);
    }
    
    static {
        TEXTURE = new ResourceLocation("minecraft", "textures/gui/container/generic_54.png");
    }
}
