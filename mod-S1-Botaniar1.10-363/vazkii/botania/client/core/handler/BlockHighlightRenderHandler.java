// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import vazkii.botania.api.subtile.RadiusDescriptor;
import vazkii.botania.api.subtile.SubTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.common.entity.EntityMagicLandmine;
import net.minecraft.entity.Entity;
import java.awt.Color;
import vazkii.botania.api.subtile.ISubTileContainer;
import vazkii.botania.common.item.ItemTwigWand;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.core.helper.PlayerHelper;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.common.Botania;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "botania")
public final class BlockHighlightRenderHandler
{
    private BlockHighlightRenderHandler() {
    }
    
    @SubscribeEvent
    public static void onWorldRenderLast(final RenderWorldLastEvent event) {
        final Minecraft mc = Minecraft.func_71410_x();
        final RayTraceResult pos = mc.field_71476_x;
        GlStateManager.func_179094_E();
        GlStateManager.func_179090_x();
        GL11.glPushAttrib(64);
        GlStateManager.func_179140_f();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        if (Botania.proxy.isClientPlayerWearingMonocle() && pos != null && pos.field_72308_g == null) {
            BlockPos bPos = pos.func_178782_a();
            final ItemStack stackHeld = PlayerHelper.getFirstHeldItem((EntityPlayer)mc.field_71439_g, ModItems.twigWand);
            if (!stackHeld.func_190926_b() && ItemTwigWand.getBindMode(stackHeld)) {
                final BlockPos coords = ItemTwigWand.getBoundTile(stackHeld);
                if (coords.func_177956_o() != -1) {
                    bPos = coords;
                }
            }
            final TileEntity tile = mc.field_71441_e.func_175625_s(bPos);
            if (tile != null) {
                if (tile instanceof ISubTileContainer) {
                    final ISubTileContainer container = (ISubTileContainer)tile;
                    final SubTileEntity subtile = container.getSubTile();
                    if (subtile != null) {
                        final RadiusDescriptor descriptor = subtile.getRadius();
                        if (descriptor != null) {
                            if (descriptor.isCircle()) {
                                renderCircle(descriptor.getSubtileCoords(), descriptor.getCircleRadius());
                            }
                            else {
                                renderRectangle(descriptor.getAABB(), true, null, (byte)32);
                            }
                        }
                    }
                }
            }
        }
        double offY = -0.0575;
        for (final Entity e : mc.field_71441_e.field_72996_f) {
            if (e instanceof EntityMagicLandmine) {
                final BlockPos bpos = e.func_180425_c();
                final AxisAlignedBB aabb = new AxisAlignedBB(bpos).func_72317_d(0.0, offY, 0.0).func_72314_b(2.5, 0.0, 2.5);
                final float gs = (float)(Math.sin(ClientTickHandler.total / 20.0f) + 1.0) * 0.2f + 0.6f;
                final int r = (int)(105.0f * gs);
                final int g = (int)(25.0f * gs);
                final int b = (int)(145.0f * gs);
                final Color color = new Color(r, g, b);
                int alpha = 32;
                if (e.field_70173_aa < 8) {
                    alpha *= (int)Math.min((e.field_70173_aa + event.getPartialTicks()) / 8.0f, 1.0f);
                }
                else if (e.field_70173_aa > 47) {
                    alpha *= (int)Math.min(1.0f - (e.field_70173_aa - 47 + event.getPartialTicks()) / 8.0f, 1.0f);
                }
                renderRectangle(aabb, false, color, (byte)alpha);
                offY += 0.001;
            }
        }
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
        GL11.glPopAttrib();
        GlStateManager.func_179121_F();
    }
    
    private static void renderRectangle(final AxisAlignedBB aabb, final boolean inner, Color color, final byte alpha) {
        final double renderPosX = Minecraft.func_71410_x().func_175598_ae().field_78725_b;
        final double renderPosY = Minecraft.func_71410_x().func_175598_ae().field_78726_c;
        final double renderPosZ = Minecraft.func_71410_x().func_175598_ae().field_78723_d;
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(aabb.field_72340_a - renderPosX, aabb.field_72338_b - renderPosY, aabb.field_72339_c - renderPosZ);
        if (color == null) {
            color = Color.getHSBColor(ClientTickHandler.ticksInGame % 200 / 200.0f, 0.6f, 1.0f);
        }
        GL11.glColor4ub((byte)color.getRed(), (byte)color.getGreen(), (byte)color.getBlue(), alpha);
        final double f = 0.0625;
        double x = aabb.field_72336_d - aabb.field_72340_a - f;
        double z = aabb.field_72334_f - aabb.field_72339_c - f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181705_e);
        tessellator.func_178180_c().func_181662_b(x, f, f).func_181675_d();
        tessellator.func_178180_c().func_181662_b(f, f, f).func_181675_d();
        tessellator.func_178180_c().func_181662_b(f, f, z).func_181675_d();
        tessellator.func_178180_c().func_181662_b(x, f, z).func_181675_d();
        tessellator.func_78381_a();
        if (inner) {
            x += f;
            z += f;
            final double f2 = f + f / 4.0;
            GL11.glColor4ub((byte)color.getRed(), (byte)color.getGreen(), (byte)color.getBlue(), (byte)(alpha * 2));
            tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181705_e);
            tessellator.func_178180_c().func_181662_b(x, f2, 0.0).func_181675_d();
            tessellator.func_178180_c().func_181662_b(0.0, f2, 0.0).func_181675_d();
            tessellator.func_178180_c().func_181662_b(0.0, f2, z).func_181675_d();
            tessellator.func_178180_c().func_181662_b(x, f2, z).func_181675_d();
            tessellator.func_78381_a();
        }
        GL11.glColor4ub((byte)(-1), (byte)(-1), (byte)(-1), (byte)(-1));
        GlStateManager.func_179121_F();
    }
    
    private static void renderCircle(final BlockPos center, double radius) {
        final double renderPosX = Minecraft.func_71410_x().func_175598_ae().field_78725_b;
        final double renderPosY = Minecraft.func_71410_x().func_175598_ae().field_78726_c;
        final double renderPosZ = Minecraft.func_71410_x().func_175598_ae().field_78723_d;
        GlStateManager.func_179094_E();
        final double x = center.func_177958_n() + 0.5;
        final double y = center.func_177956_o();
        final double z = center.func_177952_p() + 0.5;
        GlStateManager.func_179137_b(x - renderPosX, y - renderPosY, z - renderPosZ);
        final int color = Color.HSBtoRGB(ClientTickHandler.ticksInGame % 200 / 200.0f, 0.6f, 1.0f);
        final Color colorRGB = new Color(color);
        GL11.glColor4ub((byte)colorRGB.getRed(), (byte)colorRGB.getGreen(), (byte)colorRGB.getBlue(), (byte)32);
        final double f = 0.0625;
        final int totalAngles = 360;
        final int drawAngles = 360;
        final int step = totalAngles / drawAngles;
        radius -= f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        tessellator.func_178180_c().func_181668_a(6, DefaultVertexFormats.field_181705_e);
        tessellator.func_178180_c().func_181662_b(0.0, f, 0.0).func_181675_d();
        for (int i = 0; i < totalAngles + 1; i += step) {
            final double rad = (totalAngles - i) * 3.141592653589793 / 180.0;
            final double xp = Math.cos(rad) * radius;
            final double zp = Math.sin(rad) * radius;
            tessellator.func_178180_c().func_181662_b(xp, f, zp).func_181675_d();
        }
        tessellator.func_178180_c().func_181662_b(0.0, f, 0.0).func_181675_d();
        tessellator.func_78381_a();
        radius += f;
        final double f2 = f + f / 4.0;
        GL11.glColor4ub((byte)colorRGB.getRed(), (byte)colorRGB.getGreen(), (byte)colorRGB.getBlue(), (byte)64);
        tessellator.func_178180_c().func_181668_a(6, DefaultVertexFormats.field_181705_e);
        tessellator.func_178180_c().func_181662_b(0.0, f2, 0.0).func_181675_d();
        for (int j = 0; j < totalAngles + 1; j += step) {
            final double rad2 = (totalAngles - j) * 3.141592653589793 / 180.0;
            final double xp2 = Math.cos(rad2) * radius;
            final double zp2 = Math.sin(rad2) * radius;
            tessellator.func_178180_c().func_181662_b(xp2, f2, zp2).func_181675_d();
        }
        tessellator.func_178180_c().func_181662_b(0.0, f2, 0.0).func_181675_d();
        tessellator.func_78381_a();
        GL11.glColor4ub((byte)(-1), (byte)(-1), (byte)(-1), (byte)(-1));
        GlStateManager.func_179121_F();
    }
}
