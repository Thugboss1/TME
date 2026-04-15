// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.vertex;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.block.Block;
import com.zeitheron.hammercore.client.utils.texture.TextureAtlasSpriteFull;
import com.zeitheron.hammercore.client.utils.GLRenderState;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import com.zeitheron.hammercore.utils.math.vec.Vector3;
import com.zeitheron.hammercore.utils.math.vec.Cuboid6;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Arrays;
import net.minecraft.util.EnumFacing;
import com.zeitheron.hammercore.client.utils.RenderBlocks;

public class SimpleBlockRendering
{
    public final RenderBlocks rb;
    public SpriteTexture.BlockSpriteTexture[] textures;
    public double[] bounds;
    public boolean[] faces;
    public int[] rgb;
    public int[] bright;
    
    public SimpleBlockRendering(final RenderBlocks rb) {
        this.textures = new SpriteTexture.BlockSpriteTexture[6];
        this.bounds = new double[6];
        this.faces = new boolean[6];
        this.rgb = new int[6];
        this.bright = new int[6];
        this.rb = rb;
    }
    
    public void setColor(final EnumFacing side, final int rgb) {
        this.rgb[side.ordinal()] = rgb;
    }
    
    public void setBrightness(final int bright) {
        Arrays.fill(this.bright, bright);
    }
    
    public void setBrightness(final EnumFacing side, final int bright) {
        this.bright[side.ordinal()] = bright;
    }
    
    public void disableFace(final EnumFacing side) {
        this.faces[side.ordinal()] = false;
    }
    
    public void enableFace(final EnumFacing side) {
        this.faces[side.ordinal()] = true;
    }
    
    public void enableFaces() {
        Arrays.fill(this.faces, true);
    }
    
    public void disableFaces() {
        Arrays.fill(this.faces, false);
    }
    
    public void setSidedSprites(final TextureAtlasSprite bottom, final TextureAtlasSprite top, final TextureAtlasSprite side) {
        this.setSpriteForSide(EnumFacing.DOWN, bottom);
        this.setSpriteForSide(EnumFacing.UP, top);
        this.setSpriteForSide(EnumFacing.EAST, side);
        this.setSpriteForSide(EnumFacing.WEST, side);
        this.setSpriteForSide(EnumFacing.SOUTH, side);
        this.setSpriteForSide(EnumFacing.NORTH, side);
    }
    
    public void setSprite(final TextureAtlasSprite sprite) {
        for (final EnumFacing f : EnumFacing.field_82609_l) {
            this.setSpriteForSide(f, sprite);
        }
    }
    
    public void setSpriteForSide(final EnumFacing side, final TextureAtlasSprite sprite) {
        SpriteTexture.BlockSpriteTexture t = this.textures[side.ordinal()];
        if (t == null) {
            t = (this.textures[side.ordinal()] = new SpriteTexture.BlockSpriteTexture());
        }
        t.setSprite(sprite);
    }
    
    private TextureAtlasSprite getSpriteForSide(final EnumFacing side) {
        SpriteTexture.BlockSpriteTexture t = this.textures[side.ordinal()];
        if (t == null) {
            t = (this.textures[side.ordinal()] = new SpriteTexture.BlockSpriteTexture());
        }
        return t.getSprite();
    }
    
    public void setRenderBounds(final Cuboid6 cube) {
        this.setRenderBounds(cube.min, cube.max);
    }
    
    public void setRenderBounds(final Vector3 min, final Vector3 max) {
        this.setRenderBounds(min.x, min.y, min.z, max.x, max.y, max.z);
    }
    
    public void setRenderBounds(final Vec3d min, final Vec3d max) {
        this.setRenderBounds(min.field_72450_a, min.field_72448_b, min.field_72449_c, max.field_72450_a, max.field_72448_b, max.field_72449_c);
    }
    
    public void setRenderBounds(final AxisAlignedBB aabb) {
        this.setRenderBounds(aabb.field_72340_a, aabb.field_72338_b, aabb.field_72339_c, aabb.field_72336_d, aabb.field_72337_e, aabb.field_72334_f);
    }
    
    public void setRenderBounds(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        this.setRenderBounds(state.func_177230_c().func_185496_a(state, world, pos));
    }
    
    public void setRenderBounds(final double minX, final double minY, final double minZ, final double maxX, final double maxY, final double maxZ) {
        this.bounds[0] = minX;
        this.bounds[1] = minY;
        this.bounds[2] = minZ;
        this.bounds[3] = maxX;
        this.bounds[4] = maxY;
        this.bounds[5] = maxZ;
    }
    
    public void begin() {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179108_z();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179140_f();
        final GLRenderState blend = GLRenderState.BLEND;
        blend.captureState();
        blend.on();
        this.enableFaces();
        Arrays.fill(this.rgb, 16777215);
        Arrays.fill(this.bright, 255);
        this.setSprite(TextureAtlasSpriteFull.sprite);
        this.setRenderBounds(Block.field_185505_j);
        Tessellator.func_178181_a().func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181711_k);
        this.rb.renderFromInside = false;
    }
    
    public void drawBlock(final double x, final double y, final double z) {
        this.rb.setRenderBounds(this.bounds[0], this.bounds[1], this.bounds[2], this.bounds[3], this.bounds[4], this.bounds[5]);
        for (final EnumFacing f : EnumFacing.field_82609_l) {
            if (this.faces[f.ordinal()]) {
                final int rgb = this.rgb[f.ordinal()];
                final int bright = this.bright[f.ordinal()];
                final float r = (rgb >> 16 & 0xFF) / 255.0f;
                final float g = (rgb >> 8 & 0xFF) / 255.0f;
                final float b = (rgb >> 0 & 0xFF) / 255.0f;
                this.rb.renderFace(f, x, y, z, this.getSpriteForSide(f), r, g, b, bright);
            }
        }
        this.enableFaces();
    }
    
    public void end() {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
        Tessellator.func_178181_a().func_78381_a();
        GLRenderState.BLEND.reset();
    }
}
