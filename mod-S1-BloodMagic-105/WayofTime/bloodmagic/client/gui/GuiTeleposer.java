// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.gui;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.GlStateManager;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.inventory.Container;
import WayofTime.bloodmagic.tile.container.ContainerTeleposer;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiTeleposer extends GuiContainer
{
    public GuiTeleposer(final InventoryPlayer playerInventory, final IInventory tileTeleposer) {
        super((Container)new ContainerTeleposer(playerInventory, tileTeleposer));
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(TextHelper.localize("tile.bloodmagic.teleposer.name", new Object[0]), 64, 23, 4210752);
        this.field_146289_q.func_78276_b(TextHelper.localize("container.inventory", new Object[0]), 8, 47, 4210752);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final ResourceLocation teleposerGuiTextures = new ResourceLocation("bloodmagic:textures/gui/teleposer.png");
        this.field_146297_k.func_110434_K().func_110577_a(teleposerGuiTextures);
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(i, j + 18, 0, 0, this.field_146999_f, this.field_147000_g);
    }
}
