// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.renderer;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import noppes.npcs.entity.EntityProjectile;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderProjectile extends Render
{
    public boolean renderWithColor;
    private static final ResourceLocation field_110780_a;
    private static final ResourceLocation field_110798_h;
    
    public RenderProjectile() {
        super(Minecraft.func_71410_x().func_175598_ae());
        this.renderWithColor = true;
    }
    
    public void doRenderProjectile(final EntityProjectile projectile, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        final Minecraft mc = Minecraft.func_71410_x();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        GlStateManager.func_179091_B();
        final float scale = projectile.getSize() / 10.0f;
        final ItemStack item = projectile.getItemDisplay();
        GlStateManager.func_179152_a(scale, scale, scale);
        if (projectile.isArrow()) {
            this.func_180548_c((Entity)projectile);
            GlStateManager.func_179114_b(projectile.field_70126_B + (projectile.field_70177_z - projectile.field_70126_B) * partialTicks - 90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(projectile.field_70127_C + (projectile.field_70125_A - projectile.field_70127_C) * partialTicks, 0.0f, 0.0f, 1.0f);
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder BufferBuilder = tessellator.func_178180_c();
            final int i = 0;
            final float f = 0.0f;
            final float f2 = 0.5f;
            final float f3 = (0 + i * 10) / 32.0f;
            final float f4 = (5 + i * 10) / 32.0f;
            final float f5 = 0.0f;
            final float f6 = 0.15625f;
            final float f7 = (5 + i * 10) / 32.0f;
            final float f8 = (10 + i * 10) / 32.0f;
            final float f9 = 0.05625f;
            GlStateManager.func_179091_B();
            final float f10 = projectile.arrowShake - partialTicks;
            if (f10 > 0.0f) {
                final float f11 = -MathHelper.func_76126_a(f10 * 3.0f) * f10;
                GlStateManager.func_179114_b(f11, 0.0f, 0.0f, 1.0f);
            }
            GlStateManager.func_179114_b(45.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179152_a(f9, f9, f9);
            GlStateManager.func_179109_b(-4.0f, 0.0f, 0.0f);
            if (this.field_188301_f) {
                GlStateManager.func_179142_g();
                GlStateManager.func_187431_e(this.func_188298_c((Entity)projectile));
            }
            GlStateManager.func_187432_a(f9, 0.0f, 0.0f);
            BufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            BufferBuilder.func_181662_b(-7.0, -2.0, -2.0).func_187315_a((double)f5, (double)f7).func_181675_d();
            BufferBuilder.func_181662_b(-7.0, -2.0, 2.0).func_187315_a((double)f6, (double)f7).func_181675_d();
            BufferBuilder.func_181662_b(-7.0, 2.0, 2.0).func_187315_a((double)f6, (double)f8).func_181675_d();
            BufferBuilder.func_181662_b(-7.0, 2.0, -2.0).func_187315_a((double)f5, (double)f8).func_181675_d();
            tessellator.func_78381_a();
            GlStateManager.func_187432_a(-f9, 0.0f, 0.0f);
            BufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            BufferBuilder.func_181662_b(-7.0, 2.0, -2.0).func_187315_a((double)f5, (double)f7).func_181675_d();
            BufferBuilder.func_181662_b(-7.0, 2.0, 2.0).func_187315_a((double)f6, (double)f7).func_181675_d();
            BufferBuilder.func_181662_b(-7.0, -2.0, 2.0).func_187315_a((double)f6, (double)f8).func_181675_d();
            BufferBuilder.func_181662_b(-7.0, -2.0, -2.0).func_187315_a((double)f5, (double)f8).func_181675_d();
            tessellator.func_78381_a();
            for (int j = 0; j < 4; ++j) {
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_187432_a(0.0f, 0.0f, f9);
                BufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
                BufferBuilder.func_181662_b(-8.0, -2.0, 0.0).func_187315_a((double)f, (double)f3).func_181675_d();
                BufferBuilder.func_181662_b(8.0, -2.0, 0.0).func_187315_a((double)f2, (double)f3).func_181675_d();
                BufferBuilder.func_181662_b(8.0, 2.0, 0.0).func_187315_a((double)f2, (double)f4).func_181675_d();
                BufferBuilder.func_181662_b(-8.0, 2.0, 0.0).func_187315_a((double)f, (double)f4).func_181675_d();
                tessellator.func_78381_a();
            }
            if (this.field_188301_f) {
                GlStateManager.func_187417_n();
                GlStateManager.func_179119_h();
            }
        }
        else if (projectile.is3D()) {
            GlStateManager.func_179114_b(projectile.field_70126_B + (projectile.field_70177_z - projectile.field_70126_B) * partialTicks - 180.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(projectile.field_70127_C + (projectile.field_70125_A - projectile.field_70127_C) * partialTicks, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179137_b(0.0, -0.125, 0.25);
            if (item.func_77973_b() instanceof ItemBlock && Block.func_149634_a(item.func_77973_b()).func_176223_P().func_185901_i() == EnumBlockRenderType.ENTITYBLOCK_ANIMATED) {
                GlStateManager.func_179109_b(0.0f, 0.1875f, -0.3125f);
                GlStateManager.func_179114_b(20.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(45.0f, 0.0f, 1.0f, 0.0f);
                final float f12 = 0.375f;
                GlStateManager.func_179152_a(-f12, -f12, f12);
            }
            mc.func_175599_af().func_181564_a(item, ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND);
        }
        else {
            GlStateManager.func_179091_B();
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            GlStateManager.func_179114_b(-this.field_76990_c.field_78735_i, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(this.field_76990_c.field_78732_j, 1.0f, 0.0f, 0.0f);
            this.func_110776_a(TextureMap.field_110575_b);
            mc.func_175599_af().func_181564_a(item, ItemCameraTransforms.TransformType.NONE);
            GlStateManager.func_179101_C();
        }
        if (projectile.is3D() && projectile.glows()) {
            GlStateManager.func_179140_f();
        }
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
        GlStateManager.func_179145_e();
    }
    
    public void func_76986_a(final Entity par1Entity, final double par2, final double par4, final double par6, final float par8, final float par9) {
        this.doRenderProjectile((EntityProjectile)par1Entity, par2, par4, par6, par8, par9);
    }
    
    protected ResourceLocation func_110779_a(final EntityProjectile projectile) {
        return projectile.isArrow() ? RenderProjectile.field_110780_a : TextureMap.field_110575_b;
    }
    
    protected ResourceLocation func_110775_a(final Entity par1Entity) {
        return this.func_110779_a((EntityProjectile)par1Entity);
    }
    
    static {
        field_110780_a = new ResourceLocation("textures/entity/arrow.png");
        field_110798_h = new ResourceLocation("textures/misc/enchanted_item_glint.png");
    }
}
