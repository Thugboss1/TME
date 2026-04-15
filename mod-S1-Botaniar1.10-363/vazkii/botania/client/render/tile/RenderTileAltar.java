// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.common.block.ModBlocks;
import javax.annotation.Nonnull;
import vazkii.botania.common.block.tile.TileAltar;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileAltar extends TileEntitySpecialRenderer<TileAltar>
{
    public void render(@Nonnull final TileAltar altar, final double d0, final double d1, final double d2, final float pticks, final int digProgress, final float unused) {
        if (!altar.func_145831_w().func_175668_a(altar.func_174877_v(), false) || altar.func_145831_w().func_180495_p(altar.func_174877_v()).func_177230_c() != ModBlocks.altar) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179137_b(d0 + 0.5, d1 + 1.5, d2 + 0.5);
        GlStateManager.func_179091_B();
        final boolean water = altar.hasWater();
        final boolean lava = altar.hasLava();
        if (water || lava) {
            GlStateManager.func_179094_E();
            final float s = 0.0390625f;
            float v = 0.125f;
            final float w = -v * 2.5f;
            if (water) {
                int petals = 0;
                for (int i = 0; i < altar.getSizeInventory() && !altar.getItemHandler().getStackInSlot(i).func_190926_b(); ++i) {
                    ++petals;
                }
                if (petals > 0) {
                    final float modifier = 6.0f;
                    final float rotationModifier = 0.25f;
                    final float radiusBase = 1.2f;
                    final float radiusMod = 0.1f;
                    final double ticks = (ClientTickHandler.ticksInGame + pticks) * 0.5;
                    final float offsetPerPetal = (float)(360 / petals);
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179109_b(-0.05f, -0.5f, 0.0f);
                    GlStateManager.func_179152_a(v, v, v);
                    for (int j = 0; j < petals; ++j) {
                        final float offset = offsetPerPetal * j;
                        final float deg = (float)(int)(ticks / 0.25 % 360.0 + offset);
                        final float rad = deg * 3.1415927f / 180.0f;
                        final float radiusX = (float)(1.2000000476837158 + 0.10000000149011612 * Math.sin(ticks / 6.0));
                        final float radiusZ = (float)(1.2000000476837158 + 0.10000000149011612 * Math.cos(ticks / 6.0));
                        final float x = (float)(radiusX * Math.cos(rad));
                        final float z = (float)(radiusZ * Math.sin(rad));
                        final float y = (float)Math.cos((ticks + 50 * j) / 5.0) / 10.0f;
                        GlStateManager.func_179094_E();
                        GlStateManager.func_179109_b(x, y, z);
                        final float xRotate = (float)Math.sin(ticks * 0.25) / 2.0f;
                        final float yRotate = (float)Math.max(0.6000000238418579, Math.sin(ticks * 0.10000000149011612) / 2.0 + 0.5);
                        final float zRotate = (float)Math.cos(ticks * 0.25) / 2.0f;
                        v /= 2.0f;
                        GlStateManager.func_179109_b(v, v, v);
                        GlStateManager.func_179114_b(deg, xRotate, yRotate, zRotate);
                        GlStateManager.func_179109_b(-v, -v, -v);
                        v *= 2.0f;
                        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                        final ItemStack stack = altar.getItemHandler().getStackInSlot(j);
                        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
                        Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.GROUND);
                        GlStateManager.func_179121_F();
                    }
                    GlStateManager.func_179121_F();
                }
            }
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            final Fluid fluid = lava ? FluidRegistry.LAVA : FluidRegistry.WATER;
            final int brightness = lava ? 240 : -1;
            final float alpha = lava ? 1.0f : 0.7f;
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179118_c();
            if (lava) {
                GlStateManager.func_179140_f();
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, alpha);
            GlStateManager.func_179109_b(w, -0.3f, w);
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179152_a(s, s, s);
            this.renderIcon(0, 0, fluid.getStill(), 16, 16, brightness);
            if (lava) {
                GlStateManager.func_179145_e();
            }
            GlStateManager.func_179141_d();
            GlStateManager.func_179084_k();
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179121_F();
    }
    
    public void renderIcon(final int par1, final int par2, final ResourceLocation loc, final int par4, final int par5, final int brightness) {
        final TextureAtlasSprite par3Icon = Minecraft.func_71410_x().func_147117_R().func_110572_b(loc.toString());
        final Tessellator tessellator = Tessellator.func_178181_a();
        tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181707_g);
        tessellator.func_178180_c().func_181662_b((double)(par1 + 0), (double)(par2 + par5), 0.0).func_187315_a((double)par3Icon.func_94209_e(), (double)par3Icon.func_94210_h()).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(par1 + par4), (double)(par2 + par5), 0.0).func_187315_a((double)par3Icon.func_94212_f(), (double)par3Icon.func_94210_h()).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(par1 + par4), (double)(par2 + 0), 0.0).func_187315_a((double)par3Icon.func_94212_f(), (double)par3Icon.func_94206_g()).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(par1 + 0), (double)(par2 + 0), 0.0).func_187315_a((double)par3Icon.func_94209_e(), (double)par3Icon.func_94206_g()).func_181675_d();
        tessellator.func_78381_a();
    }
}
