// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.multipart;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;

public class BlockStateMultipartRender implements IMultipartRender<MultipartSignature>
{
    @Override
    public void renderMultipartAt(final MultipartSignature signature, final double x, final double y, final double z, final float partialTicks, final ResourceLocation destroyStage) {
        final IBlockState state = signature.getState();
        if (state != null) {
            final BufferBuilder buf = Tessellator.func_178181_a().func_178180_c();
            buf.func_181668_a(7, DefaultVertexFormats.field_176600_a);
            Minecraft.func_71410_x().func_175602_ab().func_175018_a(state, signature.pos, (IBlockAccess)signature.world, buf);
            Tessellator.func_178181_a().func_78381_a();
        }
    }
}
