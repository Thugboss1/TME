// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.gui;

import WayofTime.bloodmagic.tile.TileSoulForge;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.GlStateManager;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.inventory.Container;
import WayofTime.bloodmagic.tile.container.ContainerSoulForge;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiSoulForge extends GuiContainer
{
    public IInventory tileSoulForge;
    
    public GuiSoulForge(final InventoryPlayer playerInventory, final IInventory tileSoulForge) {
        super((Container)new ContainerSoulForge(playerInventory, tileSoulForge));
        this.tileSoulForge = tileSoulForge;
        this.field_146999_f = 176;
        this.field_147000_g = 205;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(TextHelper.localize("tile.bloodmagic.soulForge.name", new Object[0]), 8, 5, 4210752);
        this.field_146289_q.func_78276_b(TextHelper.localize("container.inventory", new Object[0]), 8, 111, 4210752);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final ResourceLocation soulForgeGuiTextures = new ResourceLocation("bloodmagic:textures/gui/soulForge.png");
        this.field_146297_k.func_110434_K().func_110577_a(soulForgeGuiTextures);
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.field_147000_g);
        final int l = this.getCookProgressScaled(90);
        this.func_73729_b(i + 115, j + 14 + 90 - l, 176, 90 - l, 18, l);
    }
    
    public int getCookProgressScaled(final int scale) {
        final double progress = ((TileSoulForge)this.tileSoulForge).getProgressForGui();
        return (int)(progress * scale);
    }
}
