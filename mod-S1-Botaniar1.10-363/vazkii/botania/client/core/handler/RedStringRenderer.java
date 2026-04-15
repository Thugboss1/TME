// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import java.util.ArrayDeque;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import java.util.Random;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.core.helper.PlayerHelper;
import vazkii.botania.common.item.ModItems;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.common.block.tile.string.TileRedString;
import java.util.Queue;

public final class RedStringRenderer
{
    public static final Queue<TileRedString> redStringTiles;
    private static float sizeAlpha;
    
    public static void renderAll() {
        if (!RedStringRenderer.redStringTiles.isEmpty()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179090_x();
            GlStateManager.func_179147_l();
            GL11.glPushAttrib(64);
            GlStateManager.func_179140_f();
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179131_c(1.0f, 0.0f, 0.0f, RedStringRenderer.sizeAlpha);
            TileRedString tile;
            while ((tile = RedStringRenderer.redStringTiles.poll()) != null) {
                renderTile(tile);
            }
            GlStateManager.func_179098_w();
            GlStateManager.func_179084_k();
            GL11.glPopAttrib();
            GlStateManager.func_179121_F();
        }
    }
    
    public static void tick() {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        final boolean hasWand = player != null && PlayerHelper.hasHeldItem(player, ModItems.twigWand);
        if (RedStringRenderer.sizeAlpha > 0.0f && !hasWand) {
            RedStringRenderer.sizeAlpha -= 0.1f;
        }
        else if (RedStringRenderer.sizeAlpha < 1.0f && hasWand) {
            RedStringRenderer.sizeAlpha += 0.1f;
        }
    }
    
    private static void renderTile(final TileRedString tile) {
        final double renderPosX = Minecraft.func_71410_x().func_175598_ae().field_78725_b;
        final double renderPosY = Minecraft.func_71410_x().func_175598_ae().field_78726_c;
        final double renderPosZ = Minecraft.func_71410_x().func_175598_ae().field_78723_d;
        final EnumFacing dir = tile.getOrientation();
        final BlockPos bind = tile.getBinding();
        if (bind != null) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(tile.func_174877_v().func_177958_n() + 0.5 - renderPosX, tile.func_174877_v().func_177956_o() + 0.5 - renderPosY, tile.func_174877_v().func_177952_p() + 0.5 - renderPosZ);
            final Vector3 vecOrig = new Vector3(bind.func_177958_n() - tile.func_174877_v().func_177958_n(), bind.func_177956_o() - tile.func_174877_v().func_177956_o(), bind.func_177952_p() - tile.func_174877_v().func_177952_p());
            final Vector3 vecNorm = vecOrig.normalize();
            Vector3 vecApply;
            final Vector3 vecMag = vecApply = vecNorm.multiply(0.025);
            final int stages = (int)(vecOrig.mag() / vecMag.mag());
            final Tessellator tessellator = Tessellator.func_178181_a();
            GL11.glLineWidth(1.0f);
            tessellator.func_178180_c().func_181668_a(1, DefaultVertexFormats.field_181705_e);
            double len = -ClientTickHandler.ticksInGame / 100.0 + new Random(dir.ordinal() ^ tile.func_174877_v().hashCode()).nextInt(10000);
            final double add = vecMag.mag();
            double rand = Math.random() - 0.5;
            for (int i = 0; i < stages; ++i) {
                addVertexAtWithTranslation(tessellator, dir, vecApply.x, vecApply.y, vecApply.z, rand, len);
                rand = Math.random() - 0.5;
                vecApply = vecApply.add(vecMag);
                len += add;
                addVertexAtWithTranslation(tessellator, dir, vecApply.x, vecApply.y, vecApply.z, rand, len);
            }
            tessellator.func_78381_a();
            GlStateManager.func_179121_F();
        }
    }
    
    private static void addVertexAtWithTranslation(final Tessellator tess, final EnumFacing dir, final double xpos, final double ypos, final double zpos, final double rand, final double l) {
        final double freq = 20.0;
        final double ampl = (0.15 * (Math.sin(l * 2.0) * 0.5 + 0.5) + 0.1) * RedStringRenderer.sizeAlpha;
        final double randMul = 0.05;
        final double x = xpos + Math.sin(l * freq) * ampl * Math.abs(Math.abs(dir.func_82601_c()) - 1) + rand * randMul;
        final double y = ypos + Math.cos(l * freq) * ampl * Math.abs(Math.abs(dir.func_96559_d()) - 1) + rand * randMul;
        final double z = zpos + ((dir.func_96559_d() == 0) ? Math.sin(l * freq) : Math.cos(l * freq)) * ampl * Math.abs(Math.abs(dir.func_82599_e()) - 1) + rand * randMul;
        tess.func_178180_c().func_181662_b(x, y, z).func_181675_d();
    }
    
    static {
        redStringTiles = new ArrayDeque<TileRedString>();
        RedStringRenderer.sizeAlpha = 0.0f;
    }
}
