// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.rendering.model;

import net.minecraft.client.Minecraft;
import net.minecraftforge.client.model.pipeline.LightUtil;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.EnumFacing;
import com.creativemd.creativecore.client.rendering.RenderBox;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BakedQuad;

public class CreativeBakedQuad extends BakedQuad
{
    public static TextureAtlasSprite missingSprite;
    public static final ThreadLocal<CreativeBakedQuad> lastRenderedQuad;
    public final RenderBox cube;
    public boolean shouldOverrideColor;
    
    public CreativeBakedQuad(final EnumFacing facing) {
        super(new int[28], -1, facing, CreativeBakedQuad.missingSprite, true, DefaultVertexFormats.field_176600_a);
        this.cube = null;
    }
    
    public CreativeBakedQuad(final BakedQuad quad, final RenderBox cube, final int tintedColor, final boolean shouldOverrideColor, final EnumFacing facing) {
        this(quad, cube, tintedColor, shouldOverrideColor, facing, false);
    }
    
    private CreativeBakedQuad(final BakedQuad quad, final RenderBox cube, final int tintedColor, final boolean shouldOverrideColor, final EnumFacing facing, final boolean something) {
        super(copyArray(quad.func_178209_a()), shouldOverrideColor ? tintedColor : quad.func_178211_c(), facing, quad.func_187508_a(), quad.shouldApplyDiffuseLighting(), quad.getFormat());
        this.cube = cube;
        this.shouldOverrideColor = shouldOverrideColor;
    }
    
    private static int[] copyArray(final int[] array) {
        final int[] newarray = new int[array.length];
        for (int i = 0; i < array.length; ++i) {
            newarray[i] = array[i];
        }
        return newarray;
    }
    
    public void pipe(final IVertexConsumer consumer) {
        CreativeBakedQuad.lastRenderedQuad.set(this);
        LightUtil.putBakedQuad(consumer, (BakedQuad)this);
        CreativeBakedQuad.lastRenderedQuad.set(null);
    }
    
    static {
        CreativeBakedQuad.missingSprite = Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178126_b().func_174952_b().func_174944_f();
        lastRenderedQuad = new ThreadLocal<CreativeBakedQuad>();
    }
}
