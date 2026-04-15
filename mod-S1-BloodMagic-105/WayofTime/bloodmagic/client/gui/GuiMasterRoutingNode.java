// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.gui;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.Container;
import WayofTime.bloodmagic.tile.container.ContainerMasterRoutingNode;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiMasterRoutingNode extends GuiContainer
{
    public GuiMasterRoutingNode(final InventoryPlayer playerInventory, final IInventory tileRoutingNode) {
        super((Container)new ContainerMasterRoutingNode(playerInventory, tileRoutingNode));
        this.field_146999_f = 216;
        this.field_147000_g = 216;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final ResourceLocation soulForgeGuiTextures = new ResourceLocation("bloodmagic:textures/gui/masterRoutingNode.png");
        this.field_146297_k.func_110434_K().func_110577_a(soulForgeGuiTextures);
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.field_147000_g);
    }
}
