// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.client.gui;

import thaumcraft.common.lib.SoundsTC;
import java.io.IOException;
import org.lwjgl.opengl.GL11;
import net.minecraft.inventory.Container;
import thaumcraft.common.container.ContainerPech;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import thaumcraft.common.entities.monster.EntityPech;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiPech extends GuiContainer
{
    EntityPech pech;
    ResourceLocation tex;
    
    public GuiPech(final InventoryPlayer par1InventoryPlayer, final World world, final EntityPech pech) {
        super((Container)new ContainerPech(par1InventoryPlayer, world, pech));
        this.tex = new ResourceLocation("thaumcraft", "textures/gui/gui_pech.png");
        this.field_146999_f = 175;
        this.field_147000_g = 232;
        this.pech = pech;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146979_b(final int par1, final int par2) {
    }
    
    protected void func_146976_a(final float par1, final int par2, final int par3) {
        this.field_146297_k.field_71446_o.func_110577_a(this.tex);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        final int var5 = (this.field_146294_l - this.field_146999_f) / 2;
        final int var6 = (this.field_146295_m - this.field_147000_g) / 2;
        GL11.glEnable(3042);
        this.func_73729_b(var5, var6, 0, 0, this.field_146999_f, this.field_147000_g);
        if (this.pech.isValued(this.field_147002_h.func_75139_a(0).func_75211_c()) && !this.field_147002_h.func_75139_a(0).func_75211_c().func_190926_b() && this.field_147002_h.func_75139_a(1).func_75211_c().func_190926_b() && this.field_147002_h.func_75139_a(2).func_75211_c().func_190926_b() && this.field_147002_h.func_75139_a(3).func_75211_c().func_190926_b() && this.field_147002_h.func_75139_a(4).func_75211_c().func_190926_b()) {
            this.func_73729_b(var5 + 67, var6 + 24, 176, 0, 25, 25);
        }
        GL11.glDisable(3042);
    }
    
    protected void func_73864_a(final int mx, final int my, final int par3) throws IOException {
        super.func_73864_a(mx, my, par3);
        final int gx = (this.field_146294_l - this.field_146999_f) / 2;
        final int gy = (this.field_146295_m - this.field_147000_g) / 2;
        final int var7 = mx - (gx + 67);
        final int var8 = my - (gy + 24);
        if (var7 >= 0 && var8 >= 0 && var7 < 25 && var8 < 25 && this.pech.isValued(this.field_147002_h.func_75139_a(0).func_75211_c()) && !this.field_147002_h.func_75139_a(0).func_75211_c().func_190926_b() && this.field_147002_h.func_75139_a(1).func_75211_c().func_190926_b() && this.field_147002_h.func_75139_a(2).func_75211_c().func_190926_b() && this.field_147002_h.func_75139_a(3).func_75211_c().func_190926_b() && this.field_147002_h.func_75139_a(4).func_75211_c().func_190926_b()) {
            this.field_146297_k.field_71442_b.func_78756_a(this.field_147002_h.field_75152_c, 0);
            this.playButton();
        }
    }
    
    private void playButton() {
        this.field_146297_k.func_175606_aa().func_184185_a(SoundsTC.pech_dice, 0.5f, 0.95f + this.field_146297_k.func_175606_aa().field_70170_p.field_73012_v.nextFloat() * 0.1f);
    }
}
