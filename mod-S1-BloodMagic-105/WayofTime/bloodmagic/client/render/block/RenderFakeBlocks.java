// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.block;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class RenderFakeBlocks
{
    public static void drawFakeBlock(final TextureAtlasSprite texture, final double minX, final double minY, final double minZ) {
        if (texture == null) {
            return;
        }
        final double maxX = minX + 1.0;
        final double maxY = minY + 1.0;
        final double maxZ = minZ + 1.0;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder wr = tessellator.func_178180_c();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        wr.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        final float texMinU = texture.func_94209_e();
        final float texMinV = texture.func_94206_g();
        final float texMaxU = texture.func_94212_f();
        final float texMaxV = texture.func_94210_h();
        wr.func_181662_b(minX, minY, minZ).func_187315_a((double)texMinU, (double)texMinV).func_181675_d();
        wr.func_181662_b(maxX, minY, minZ).func_187315_a((double)texMaxU, (double)texMinV).func_181675_d();
        wr.func_181662_b(maxX, minY, maxZ).func_187315_a((double)texMaxU, (double)texMaxV).func_181675_d();
        wr.func_181662_b(minX, minY, maxZ).func_187315_a((double)texMinU, (double)texMaxV).func_181675_d();
        wr.func_181662_b(minX, maxY, maxZ).func_187315_a((double)texMinU, (double)texMaxV).func_181675_d();
        wr.func_181662_b(maxX, maxY, maxZ).func_187315_a((double)texMaxU, (double)texMaxV).func_181675_d();
        wr.func_181662_b(maxX, maxY, minZ).func_187315_a((double)texMaxU, (double)texMinV).func_181675_d();
        wr.func_181662_b(minX, maxY, minZ).func_187315_a((double)texMinU, (double)texMinV).func_181675_d();
        wr.func_181662_b(maxX, minY, minZ).func_187315_a((double)texMinU, (double)texMaxV).func_181675_d();
        wr.func_181662_b(minX, minY, minZ).func_187315_a((double)texMaxU, (double)texMaxV).func_181675_d();
        wr.func_181662_b(minX, maxY, minZ).func_187315_a((double)texMaxU, (double)texMinV).func_181675_d();
        wr.func_181662_b(maxX, maxY, minZ).func_187315_a((double)texMinU, (double)texMinV).func_181675_d();
        wr.func_181662_b(minX, minY, maxZ).func_187315_a((double)texMinU, (double)texMaxV).func_181675_d();
        wr.func_181662_b(maxX, minY, maxZ).func_187315_a((double)texMaxU, (double)texMaxV).func_181675_d();
        wr.func_181662_b(maxX, maxY, maxZ).func_187315_a((double)texMaxU, (double)texMinV).func_181675_d();
        wr.func_181662_b(minX, maxY, maxZ).func_187315_a((double)texMinU, (double)texMinV).func_181675_d();
        wr.func_181662_b(minX, minY, minZ).func_187315_a((double)texMinU, (double)texMaxV).func_181675_d();
        wr.func_181662_b(minX, minY, maxZ).func_187315_a((double)texMaxU, (double)texMaxV).func_181675_d();
        wr.func_181662_b(minX, maxY, maxZ).func_187315_a((double)texMaxU, (double)texMinV).func_181675_d();
        wr.func_181662_b(minX, maxY, minZ).func_187315_a((double)texMinU, (double)texMinV).func_181675_d();
        wr.func_181662_b(maxX, minY, maxZ).func_187315_a((double)texMinU, (double)texMaxV).func_181675_d();
        wr.func_181662_b(maxX, minY, minZ).func_187315_a((double)texMaxU, (double)texMaxV).func_181675_d();
        wr.func_181662_b(maxX, maxY, minZ).func_187315_a((double)texMaxU, (double)texMinV).func_181675_d();
        wr.func_181662_b(maxX, maxY, maxZ).func_187315_a((double)texMinU, (double)texMinV).func_181675_d();
        tessellator.func_78381_a();
    }
}
