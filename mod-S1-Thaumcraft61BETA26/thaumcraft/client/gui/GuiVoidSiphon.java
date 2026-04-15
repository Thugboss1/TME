// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.client.gui;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.ARBShaderObjects;
import net.minecraft.client.Minecraft;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import thaumcraft.client.lib.ender.ShaderCallback;
import com.sasmaster.glelwjgl.java.CoreGLE;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.common.container.ContainerVoidSiphon;
import thaumcraft.common.tiles.crafting.TileVoidSiphon;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiVoidSiphon extends GuiContainer
{
    private TileVoidSiphon inventory;
    private ContainerVoidSiphon container;
    private EntityPlayer player;
    CoreGLE gle;
    private final ShaderCallback shaderCallback;
    private static final ResourceLocation starsTexture;
    ResourceLocation tex;
    
    public GuiVoidSiphon(final InventoryPlayer par1InventoryPlayer, final TileVoidSiphon tileVoidSiphon) {
        super((Container)new ContainerVoidSiphon(par1InventoryPlayer, tileVoidSiphon));
        this.container = null;
        this.player = null;
        this.gle = new CoreGLE();
        this.tex = new ResourceLocation("thaumcraft", "textures/gui/gui_void_siphon.png");
        this.field_146999_f = 176;
        this.field_147000_g = 166;
        this.inventory = tileVoidSiphon;
        this.container = (ContainerVoidSiphon)this.field_147002_h;
        this.player = par1InventoryPlayer.field_70458_d;
        this.shaderCallback = new ShaderCallback() {
            @Override
            public void call(final int shader) {
                final Minecraft mc = Minecraft.func_71410_x();
                final int x = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"yaw");
                ARBShaderObjects.glUniform1fARB(x, (float)(mc.field_71439_g.field_70177_z * 2.0f * 3.141592653589793 / 360.0));
                final int z = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"pitch");
                ARBShaderObjects.glUniform1fARB(z, -(float)(mc.field_71439_g.field_70125_A * 2.0f * 3.141592653589793 / 360.0));
            }
        };
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146976_a(final float par1, final int mx, final int my) {
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(this.tex);
        final int k = (this.field_146294_l - this.field_146999_f) / 2;
        final int l = (this.field_146295_m - this.field_147000_g) / 2;
        GL11.glEnable(3042);
        this.func_73729_b(k, l, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    static {
        starsTexture = new ResourceLocation("textures/entity/end_portal.png");
    }
}
