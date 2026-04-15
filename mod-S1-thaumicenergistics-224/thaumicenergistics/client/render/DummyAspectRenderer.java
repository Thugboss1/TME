// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.client.render;

import thaumcraft.api.aspects.Aspect;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.awt.Color;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import thaumicenergistics.item.ItemDummyAspect;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;

@SideOnly(Side.CLIENT)
public class DummyAspectRenderer extends TileEntityItemStackRenderer
{
    public static DummyAspectRenderer INSTANCE;
    public static ItemCameraTransforms.TransformType transformType;
    
    public void func_192838_a(final ItemStack stack, final float partialTicks) {
        final Item item = stack.func_77973_b();
        if (item instanceof ItemDummyAspect && ((ItemDummyAspect)item).getAspect(stack) != null) {
            final Aspect aspect = ((ItemDummyAspect)item).getAspect(stack);
            GlStateManager.func_179094_E();
            Minecraft.func_71410_x().func_110434_K().func_110577_a(aspect.getImage());
            GL11.glBlendFunc(770, 771);
            GlStateManager.func_179140_f();
            GlStateManager.func_179114_b(180.0f, 1.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
            final Color c = new Color(aspect.getColor());
            GlStateManager.func_179131_c(c.getRed() / 255.0f, c.getGreen() / 255.0f, c.getBlue() / 255.0f, 1.0f);
            final Tessellator tess = Tessellator.func_178181_a();
            tess.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181709_i);
            tess.func_178180_c().func_181662_b(0.0, 1.0, 0.0).func_187315_a(0.0, 1.0).func_181666_a(c.getRed() / 255.0f, c.getGreen() / 255.0f, c.getBlue() / 255.0f, 1.0f).func_181675_d();
            tess.func_178180_c().func_181662_b(1.0, 1.0, 0.0).func_187315_a(1.0, 1.0).func_181666_a(c.getRed() / 255.0f, c.getGreen() / 255.0f, c.getBlue() / 255.0f, 1.0f).func_181675_d();
            tess.func_178180_c().func_181662_b(1.0, 0.0, 0.0).func_187315_a(1.0, 0.0).func_181666_a(c.getRed() / 255.0f, c.getGreen() / 255.0f, c.getBlue() / 255.0f, 1.0f).func_181675_d();
            tess.func_178180_c().func_181662_b(0.0, 0.0, 0.0).func_187315_a(0.0, 0.0).func_181666_a(c.getRed() / 255.0f, c.getGreen() / 255.0f, c.getBlue() / 255.0f, 1.0f).func_181675_d();
            tess.func_78381_a();
            GlStateManager.func_179145_e();
            GlStateManager.func_179121_F();
        }
    }
    
    static {
        DummyAspectRenderer.transformType = ItemCameraTransforms.TransformType.GUI;
        DummyAspectRenderer.INSTANCE = new DummyAspectRenderer();
    }
}
