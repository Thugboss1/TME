// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render.hitbox;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;

public class RenderHitbox
{
    public static double extraSpace;
    
    public static void drawSelectionBox(final EntityPlayer player, final RayTraceResult rayTraceResult, final float pTickTime, final CustomHitBox customHitBox) {
        if (rayTraceResult.field_72313_a == RayTraceResult.Type.BLOCK) {
            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GlStateManager.func_179131_c(0.0f, 0.0f, 0.0f, 0.4f);
            GlStateManager.func_187441_d(2.0f);
            GlStateManager.func_179090_x();
            GlStateManager.func_179132_a(false);
            final IBlockState state = player.field_70170_p.func_180495_p(rayTraceResult.func_178782_a());
            if (state.func_185904_a() != Material.field_151579_a) {
                final double d0 = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * pTickTime;
                final double d2 = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * pTickTime;
                final double d3 = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * pTickTime;
                drawOutlinedBoundingBox(customHitBox.addExtraSpace(RenderHitbox.extraSpace).offsetForDraw(-d0, -d2, -d3));
            }
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179098_w();
            GlStateManager.func_179084_k();
        }
    }
    
    public static void drawOutlinedBoundingBox(final CustomHitBox hitbox) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(1, DefaultVertexFormats.field_181705_e);
        addMainVertex(hitbox, 1, hitbox.middleHeight, buffer);
        addMainVertex(hitbox, 0, 0.0, buffer);
        addTopBottomVertex(hitbox, 1, hitbox.sideLength[1], hitbox.middleHeight + hitbox.sideLength[1], buffer);
        addTopBottomVertex(hitbox, 0, -hitbox.sideLength[0], -hitbox.sideLength[0], buffer);
        addVerticalVertexs(hitbox, buffer);
        tessellator.func_78381_a();
    }
    
    public static void addVerticalVertexs(final CustomHitBox hitbox, final BufferBuilder buffer) {
        if (hitbox.drawSide[2]) {
            buffer.func_181662_b(hitbox.minX, hitbox.minY, hitbox.minZ - hitbox.sideLength[2]).func_181675_d();
            buffer.func_181662_b(hitbox.minX, hitbox.minY + hitbox.middleHeight, hitbox.minZ - hitbox.sideLength[2]).func_181675_d();
            buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY, hitbox.minZ - hitbox.sideLength[2]).func_181675_d();
            buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + hitbox.middleHeight, hitbox.minZ - hitbox.sideLength[2]).func_181675_d();
        }
        if (hitbox.drawSide[3]) {
            buffer.func_181662_b(hitbox.minX, hitbox.minY, hitbox.minZ + hitbox.sideLength[3] + hitbox.middleWidth).func_181675_d();
            buffer.func_181662_b(hitbox.minX, hitbox.minY + hitbox.middleHeight, hitbox.minZ + hitbox.sideLength[3] + hitbox.middleWidth).func_181675_d();
            buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY, hitbox.minZ + hitbox.sideLength[3] + hitbox.middleWidth).func_181675_d();
            buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + hitbox.middleHeight, hitbox.minZ + hitbox.sideLength[3] + hitbox.middleWidth).func_181675_d();
        }
        if (hitbox.drawSide[4]) {
            buffer.func_181662_b(hitbox.minX - hitbox.sideLength[4], hitbox.minY, hitbox.minZ).func_181675_d();
            buffer.func_181662_b(hitbox.minX - hitbox.sideLength[4], hitbox.minY + hitbox.middleHeight, hitbox.minZ).func_181675_d();
            buffer.func_181662_b(hitbox.minX - hitbox.sideLength[4], hitbox.minY, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            buffer.func_181662_b(hitbox.minX - hitbox.sideLength[4], hitbox.minY + hitbox.middleHeight, hitbox.minZ + hitbox.middleWidth).func_181675_d();
        }
        if (hitbox.drawSide[5]) {
            buffer.func_181662_b(hitbox.minX + hitbox.sideLength[5] + hitbox.middleDepth, hitbox.minY, hitbox.minZ).func_181675_d();
            buffer.func_181662_b(hitbox.minX + hitbox.sideLength[5] + hitbox.middleDepth, hitbox.minY + hitbox.middleHeight, hitbox.minZ).func_181675_d();
            buffer.func_181662_b(hitbox.minX + hitbox.sideLength[5] + hitbox.middleDepth, hitbox.minY, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            buffer.func_181662_b(hitbox.minX + hitbox.sideLength[5] + hitbox.middleDepth, hitbox.minY + hitbox.middleHeight, hitbox.minZ + hitbox.middleWidth).func_181675_d();
        }
        if (!hitbox.drawSide[2] && !hitbox.drawSide[5]) {
            buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY, hitbox.minZ).func_181675_d();
            buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + hitbox.middleHeight, hitbox.minZ).func_181675_d();
        }
        if (!hitbox.drawSide[3] && !hitbox.drawSide[5]) {
            buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + hitbox.middleHeight, hitbox.minZ + hitbox.middleWidth).func_181675_d();
        }
        if (!hitbox.drawSide[2] && !hitbox.drawSide[4]) {
            buffer.func_181662_b(hitbox.minX, hitbox.minY, hitbox.minZ).func_181675_d();
            buffer.func_181662_b(hitbox.minX, hitbox.minY + hitbox.middleHeight, hitbox.minZ).func_181675_d();
        }
        if (!hitbox.drawSide[3] && !hitbox.drawSide[4]) {
            buffer.func_181662_b(hitbox.minX, hitbox.minY, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            buffer.func_181662_b(hitbox.minX, hitbox.minY + hitbox.middleHeight, hitbox.minZ + hitbox.middleWidth).func_181675_d();
        }
    }
    
    public static void addTopBottomVertex(final CustomHitBox hitbox, final int side, final double sideLength, final double heightToAdd, final BufferBuilder buffer) {
        if (hitbox.drawSide[side]) {
            buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
            buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
            buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
            buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
            buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
            buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd - sideLength, hitbox.minZ).func_181675_d();
            buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
            buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd - sideLength, hitbox.minZ).func_181675_d();
            buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd - sideLength, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd - sideLength, hitbox.minZ + hitbox.middleWidth).func_181675_d();
        }
    }
    
    public static void addMainVertex(final CustomHitBox hitbox, final int side, final double heightToAdd, final BufferBuilder buffer) {
        if (!hitbox.drawSide[side]) {
            if (!hitbox.drawSide[4]) {
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            }
            else {
                buffer.func_181662_b(hitbox.minX - hitbox.sideLength[4], hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
                buffer.func_181662_b(hitbox.minX - hitbox.sideLength[4], hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX - hitbox.sideLength[4], hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
                buffer.func_181662_b(hitbox.minX - hitbox.sideLength[4], hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            }
            if (!hitbox.drawSide[5]) {
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            }
            else {
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth + hitbox.sideLength[5], hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth + hitbox.sideLength[5], hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.sideLength[5] + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.sideLength[5] + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            }
            if (!hitbox.drawSide[2]) {
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
            }
            else {
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ - hitbox.sideLength[2]).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ - hitbox.sideLength[2]).func_181675_d();
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ - hitbox.sideLength[2]).func_181675_d();
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ - hitbox.sideLength[2]).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
            }
            if (!hitbox.drawSide[3]) {
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            }
            else {
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.sideLength[3] + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.sideLength[3] + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.sideLength[3] + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.sideLength[3] + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            }
        }
        else {
            if (hitbox.drawSide[4]) {
                buffer.func_181662_b(hitbox.minX - hitbox.sideLength[4], hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
                buffer.func_181662_b(hitbox.minX - hitbox.sideLength[4], hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX - hitbox.sideLength[4], hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
                buffer.func_181662_b(hitbox.minX - hitbox.sideLength[4], hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            }
            if (hitbox.drawSide[5]) {
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth + hitbox.sideLength[5], hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth + hitbox.sideLength[5], hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.sideLength[5] + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.sideLength[5] + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            }
            if (hitbox.drawSide[2]) {
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ - hitbox.sideLength[2]).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ - hitbox.sideLength[2]).func_181675_d();
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ - hitbox.sideLength[2]).func_181675_d();
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ - hitbox.sideLength[2]).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ).func_181675_d();
            }
            if (hitbox.drawSide[3]) {
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.sideLength[3] + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.sideLength[3] + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.sideLength[3] + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.sideLength[3] + hitbox.middleWidth).func_181675_d();
                buffer.func_181662_b(hitbox.minX + hitbox.middleDepth, hitbox.minY + heightToAdd, hitbox.minZ + hitbox.middleWidth).func_181675_d();
            }
        }
    }
    
    static {
        RenderHitbox.extraSpace = 0.002;
    }
}
