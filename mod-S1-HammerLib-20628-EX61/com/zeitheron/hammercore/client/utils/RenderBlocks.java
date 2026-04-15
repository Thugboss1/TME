// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import java.util.HashMap;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.world.IBlockAccess;
import com.zeitheron.hammercore.client.render.vertex.SimpleBlockRendering;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderBlocks
{
    private static RenderBlocks instance;
    @Deprecated
    public static float alpha;
    public final SimpleBlockRendering simpleRenderer;
    public float renderAlpha;
    public IBlockAccess blockAccess;
    public boolean flipTexture;
    public boolean field_152631_f;
    public boolean renderAllFaces;
    public boolean useInventoryTint;
    public boolean renderFromInside;
    public double renderMinX;
    public double renderMaxX;
    public double renderMinY;
    public double renderMaxY;
    public double renderMinZ;
    public double renderMaxZ;
    public boolean lockBlockBounds;
    public boolean partialRenderBounds;
    public final Minecraft minecraftRB;
    public int uvRotateEast;
    public int uvRotateWest;
    public int uvRotateSouth;
    public int uvRotateNorth;
    public int uvRotateTop;
    public int uvRotateBottom;
    public float aoLightValueScratchXYZNNN;
    public float aoLightValueScratchXYNN;
    public float aoLightValueScratchXYZNNP;
    public float aoLightValueScratchYZNN;
    public float aoLightValueScratchYZNP;
    public float aoLightValueScratchXYZPNN;
    public float aoLightValueScratchXYPN;
    public float aoLightValueScratchXYZPNP;
    public float aoLightValueScratchXYZNPN;
    public float aoLightValueScratchXYNP;
    public float aoLightValueScratchXYZNPP;
    public float aoLightValueScratchYZPN;
    public float aoLightValueScratchXYZPPN;
    public float aoLightValueScratchXYPP;
    public float aoLightValueScratchYZPP;
    public float aoLightValueScratchXYZPPP;
    public float aoLightValueScratchXZNN;
    public float aoLightValueScratchXZPN;
    public float aoLightValueScratchXZNP;
    public float aoLightValueScratchXZPP;
    public int aoBrightnessXYZNNN;
    public int aoBrightnessXYNN;
    public int aoBrightnessXYZNNP;
    public int aoBrightnessYZNN;
    public int aoBrightnessYZNP;
    public int aoBrightnessXYZPNN;
    public int aoBrightnessXYPN;
    public int aoBrightnessXYZPNP;
    public int aoBrightnessXYZNPN;
    public int aoBrightnessXYNP;
    public int aoBrightnessXYZNPP;
    public int aoBrightnessYZPN;
    public int aoBrightnessXYZPPN;
    public int aoBrightnessXYPP;
    public int aoBrightnessYZPP;
    public int aoBrightnessXYZPPP;
    public int aoBrightnessXZNN;
    public int aoBrightnessXZPN;
    public int aoBrightnessXZNP;
    public int aoBrightnessXZPP;
    public int brightnessTopLeft;
    public int brightnessBottomLeft;
    public int brightnessBottomRight;
    public int brightnessTopRight;
    public float colorRedTopLeft;
    public float colorRedBottomLeft;
    public float colorRedBottomRight;
    public float colorRedTopRight;
    public float colorGreenTopLeft;
    public float colorGreenBottomLeft;
    public float colorGreenBottomRight;
    public float colorGreenTopRight;
    public float colorBlueTopLeft;
    public float colorBlueBottomLeft;
    public float colorBlueBottomRight;
    public float colorBlueTopRight;
    private static final Map<String, RenderBlocks> INSTANCES;
    
    public RenderBlocks(final IBlockAccess p_i1251_1_) {
        this.simpleRenderer = new SimpleBlockRendering(this);
        this.renderAlpha = 1.0f;
        this.useInventoryTint = true;
        this.renderFromInside = false;
        this.blockAccess = p_i1251_1_;
        this.field_152631_f = false;
        this.flipTexture = false;
        this.minecraftRB = Minecraft.func_71410_x();
    }
    
    public RenderBlocks() {
        this.simpleRenderer = new SimpleBlockRendering(this);
        this.renderAlpha = 1.0f;
        this.useInventoryTint = true;
        this.renderFromInside = false;
        this.minecraftRB = Minecraft.func_71410_x();
    }
    
    public int setLighting(final World world, final BlockPos pos) {
        int i = world.func_175626_b(pos, 0);
        for (final EnumFacing f : EnumFacing.field_82609_l) {
            i = Math.max(world.func_175626_b(pos.func_177972_a(f), 0), i);
        }
        final int j = i % 65536;
        final int k = i / 65536;
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)j, (float)k);
        return i;
    }
    
    public void setRenderBounds(final double minX, final double minY, final double minZ, final double maxX, final double maxY, final double maxZ) {
        if (!this.lockBlockBounds) {
            this.renderMinX = minX;
            this.renderMaxX = maxX;
            this.renderMinY = minY;
            this.renderMaxY = maxY;
            this.renderMinZ = minZ;
            this.renderMaxZ = maxZ;
            this.partialRenderBounds = (this.minecraftRB.field_71474_y.field_74348_k >= 2 && (this.renderMinX > 0.0 || this.renderMaxX < 1.0 || this.renderMinY > 0.0 || this.renderMaxY < 1.0 || this.renderMinZ > 0.0 || this.renderMaxZ < 1.0));
        }
    }
    
    public void setRenderBoundsFromBlock(final BlockPos pos, final IBlockState state) {
        if (!this.lockBlockBounds) {
            final AxisAlignedBB bb = state.func_185900_c(this.blockAccess, pos);
            this.renderMinX = pos.func_177958_n() - bb.field_72340_a;
            this.renderMaxX = pos.func_177958_n() - bb.field_72336_d;
            this.renderMinY = pos.func_177956_o() - bb.field_72338_b;
            this.renderMaxY = pos.func_177956_o() - bb.field_72337_e;
            this.renderMinZ = pos.func_177952_p() - bb.field_72339_c;
            this.renderMaxZ = pos.func_177952_p() - bb.field_72334_f;
            this.partialRenderBounds = (this.minecraftRB.field_71474_y.field_74348_k >= 2 && (this.renderMinX > 0.0 || this.renderMaxX < 1.0 || this.renderMinY > 0.0 || this.renderMaxY < 1.0 || this.renderMinZ > 0.0 || this.renderMaxZ < 1.0));
        }
    }
    
    public void overrideBlockBounds(final double minX, final double minY, final double minZ, final double maxX, final double maxY, final double maxZ) {
        this.renderMinX = minX;
        this.renderMaxX = maxX;
        this.renderMinY = minY;
        this.renderMaxY = maxY;
        this.renderMinZ = minZ;
        this.renderMaxZ = maxZ;
        this.lockBlockBounds = true;
        this.partialRenderBounds = (this.minecraftRB.field_71474_y.field_74348_k >= 2 && (this.renderMinX > 0.0 || this.renderMaxX < 1.0 || this.renderMinY > 0.0 || this.renderMaxY < 1.0 || this.renderMinZ > 0.0 || this.renderMaxZ < 1.0));
    }
    
    public void renderFaceYNeg(final double x, final double y, final double z, final TextureAtlasSprite sprite, final float red, final float green, final float blue, final int bright) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        double d3 = sprite.func_94214_a(this.renderMinX * 16.0);
        double d4 = sprite.func_94214_a(this.renderMaxX * 16.0);
        double d5 = sprite.func_94207_b(this.renderMinZ * 16.0);
        double d6 = sprite.func_94207_b(this.renderMaxZ * 16.0);
        if (this.renderMinX < 0.0 || this.renderMaxX > 1.0) {
            d3 = sprite.func_94209_e();
            d4 = sprite.func_94212_f();
        }
        if (this.renderMinZ < 0.0 || this.renderMaxZ > 1.0) {
            d5 = sprite.func_94206_g();
            d6 = sprite.func_94210_h();
        }
        double d7 = d4;
        double d8 = d3;
        double d9 = d5;
        double d10 = d6;
        if (this.uvRotateBottom == 2) {
            d3 = sprite.func_94214_a(this.renderMinZ * 16.0);
            d5 = sprite.func_94207_b(16.0 - this.renderMaxX * 16.0);
            d4 = sprite.func_94214_a(this.renderMaxZ * 16.0);
            d6 = sprite.func_94207_b(16.0 - this.renderMinX * 16.0);
            d9 = d5;
            d10 = d6;
            d7 = d3;
            d8 = d4;
            d5 = d6;
            d6 = d9;
        }
        else if (this.uvRotateBottom == 1) {
            d3 = sprite.func_94214_a(16.0 - this.renderMaxZ * 16.0);
            d5 = sprite.func_94207_b(this.renderMinX * 16.0);
            d4 = sprite.func_94214_a(16.0 - this.renderMinZ * 16.0);
            d6 = sprite.func_94207_b(this.renderMaxX * 16.0);
            d7 = d4;
            d8 = d3;
            d3 = d4;
            d4 = d8;
            d9 = d6;
            d10 = d5;
        }
        else if (this.uvRotateBottom == 3) {
            d3 = sprite.func_94214_a(16.0 - this.renderMinX * 16.0);
            d4 = sprite.func_94214_a(16.0 - this.renderMaxX * 16.0);
            d5 = sprite.func_94207_b(16.0 - this.renderMinZ * 16.0);
            d6 = sprite.func_94207_b(16.0 - this.renderMaxZ * 16.0);
            d7 = d4;
            d8 = d3;
            d9 = d5;
            d10 = d6;
        }
        double d11 = x + this.renderMinX;
        double d12 = x + this.renderMaxX;
        final double d13 = y + this.renderMinY;
        final double d14 = z + this.renderMinZ;
        final double d15 = z + this.renderMaxZ;
        if (this.renderFromInside) {
            d11 = x + this.renderMaxX;
            d12 = x + this.renderMinX;
        }
        final int i = bright;
        final int j = i >> 16 & 0xFFFF;
        final int k = i & 0xFFFF;
        tessellator.func_178180_c().func_181662_b(d11, d13, d15).func_187315_a(d8, d10).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d11, d13, d14).func_187315_a(d3, d5).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d12, d13, d14).func_187315_a(d7, d9).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d12, d13, d15).func_187315_a(d4, d6).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
    }
    
    public void renderFaceYPos(final double x, final double y, final double z, final TextureAtlasSprite sprite, final float red, final float green, final float blue, final int bright) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        double d3 = sprite.func_94214_a(this.renderMinX * 16.0);
        double d4 = sprite.func_94214_a(this.renderMaxX * 16.0);
        double d5 = sprite.func_94207_b(this.renderMinZ * 16.0);
        double d6 = sprite.func_94207_b(this.renderMaxZ * 16.0);
        if (this.renderMinX < 0.0 || this.renderMaxX > 1.0) {
            d3 = sprite.func_94209_e();
            d4 = sprite.func_94212_f();
        }
        if (this.renderMinZ < 0.0 || this.renderMaxZ > 1.0) {
            d5 = sprite.func_94206_g();
            d6 = sprite.func_94210_h();
        }
        double d7 = d4;
        double d8 = d3;
        double d9 = d5;
        double d10 = d6;
        if (this.uvRotateTop == 1) {
            d3 = sprite.func_94214_a(this.renderMinZ * 16.0);
            d5 = sprite.func_94207_b(16.0 - this.renderMaxX * 16.0);
            d4 = sprite.func_94214_a(this.renderMaxZ * 16.0);
            d6 = sprite.func_94207_b(16.0 - this.renderMinX * 16.0);
            d9 = d5;
            d10 = d6;
            d7 = d3;
            d8 = d4;
            d5 = d6;
            d6 = d9;
        }
        else if (this.uvRotateTop == 2) {
            d3 = sprite.func_94214_a(16.0 - this.renderMaxZ * 16.0);
            d5 = sprite.func_94207_b(this.renderMinX * 16.0);
            d4 = sprite.func_94214_a(16.0 - this.renderMinZ * 16.0);
            d6 = sprite.func_94207_b(this.renderMaxX * 16.0);
            d7 = d4;
            d8 = d3;
            d3 = d4;
            d4 = d8;
            d9 = d6;
            d10 = d5;
        }
        else if (this.uvRotateTop == 3) {
            d3 = sprite.func_94214_a(16.0 - this.renderMinX * 16.0);
            d4 = sprite.func_94214_a(16.0 - this.renderMaxX * 16.0);
            d5 = sprite.func_94207_b(16.0 - this.renderMinZ * 16.0);
            d6 = sprite.func_94207_b(16.0 - this.renderMaxZ * 16.0);
            d7 = d4;
            d8 = d3;
            d9 = d5;
            d10 = d6;
        }
        double d11 = x + this.renderMinX;
        double d12 = x + this.renderMaxX;
        final double d13 = y + this.renderMaxY;
        final double d14 = z + this.renderMinZ;
        final double d15 = z + this.renderMaxZ;
        if (this.renderFromInside) {
            d11 = x + this.renderMaxX;
            d12 = x + this.renderMinX;
        }
        final int i = bright;
        final int j = i >> 16 & 0xFFFF;
        final int k = i & 0xFFFF;
        tessellator.func_178180_c().func_181662_b(d12, d13, d15).func_187315_a(d4, d6).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d12, d13, d14).func_187315_a(d7, d9).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d11, d13, d14).func_187315_a(d3, d5).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d11, d13, d15).func_187315_a(d8, d10).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
    }
    
    public void renderFaceZNeg(final double x, final double y, final double z, final TextureAtlasSprite sprite, final float red, final float green, final float blue, final int bright) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        double d3 = sprite.func_94214_a(this.renderMinX * 16.0);
        double d4 = sprite.func_94214_a(this.renderMaxX * 16.0);
        if (this.field_152631_f) {
            d4 = sprite.func_94214_a((1.0 - this.renderMinX) * 16.0);
            d3 = sprite.func_94214_a((1.0 - this.renderMaxX) * 16.0);
        }
        double d5 = sprite.func_94207_b(16.0 - this.renderMaxY * 16.0);
        double d6 = sprite.func_94207_b(16.0 - this.renderMinY * 16.0);
        if (this.flipTexture) {
            final double d7 = d3;
            d3 = d4;
            d4 = d7;
        }
        if (this.renderMinX < 0.0 || this.renderMaxX > 1.0) {
            d3 = sprite.func_94209_e();
            d4 = sprite.func_94212_f();
        }
        if (this.renderMinY < 0.0 || this.renderMaxY > 1.0) {
            d5 = sprite.func_94206_g();
            d6 = sprite.func_94210_h();
        }
        double d7 = d4;
        double d8 = d3;
        double d9 = d5;
        double d10 = d6;
        if (this.uvRotateEast == 2) {
            d3 = sprite.func_94214_a(this.renderMinY * 16.0);
            d4 = sprite.func_94214_a(this.renderMaxY * 16.0);
            d5 = sprite.func_94207_b(16.0 - this.renderMinX * 16.0);
            d6 = sprite.func_94207_b(16.0 - this.renderMaxX * 16.0);
            d9 = d5;
            d10 = d6;
            d7 = d3;
            d8 = d4;
            d5 = d6;
            d6 = d9;
        }
        else if (this.uvRotateEast == 1) {
            d3 = sprite.func_94214_a(16.0 - this.renderMaxY * 16.0);
            d4 = sprite.func_94214_a(16.0 - this.renderMinY * 16.0);
            d5 = sprite.func_94207_b(this.renderMaxX * 16.0);
            d6 = sprite.func_94207_b(this.renderMinX * 16.0);
            d7 = d4;
            d8 = d3;
            d3 = d4;
            d4 = d8;
            d9 = d6;
            d10 = d5;
        }
        else if (this.uvRotateEast == 3) {
            d3 = sprite.func_94214_a(16.0 - this.renderMinX * 16.0);
            d4 = sprite.func_94214_a(16.0 - this.renderMaxX * 16.0);
            d5 = sprite.func_94207_b(this.renderMaxY * 16.0);
            d6 = sprite.func_94207_b(this.renderMinY * 16.0);
            d7 = d4;
            d8 = d3;
            d9 = d5;
            d10 = d6;
        }
        double d11 = x + this.renderMinX;
        double d12 = x + this.renderMaxX;
        final double d13 = y + this.renderMinY;
        final double d14 = y + this.renderMaxY;
        final double d15 = z + this.renderMinZ;
        if (this.renderFromInside) {
            d11 = x + this.renderMaxX;
            d12 = x + this.renderMinX;
        }
        final int i = bright;
        final int j = i >> 16 & 0xFFFF;
        final int k = i & 0xFFFF;
        tessellator.func_178180_c().func_181662_b(d11, d14, d15).func_187315_a(d7, d9).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d12, d14, d15).func_187315_a(d3, d5).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d12, d13, d15).func_187315_a(d8, d10).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d11, d13, d15).func_187315_a(d4, d6).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
    }
    
    public void renderFaceZPos(final double x, final double y, final double z, final TextureAtlasSprite sprite, final float red, final float green, final float blue, final int bright) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        double d3 = sprite.func_94214_a(this.renderMinX * 16.0);
        double d4 = sprite.func_94214_a(this.renderMaxX * 16.0);
        double d5 = sprite.func_94207_b(16.0 - this.renderMaxY * 16.0);
        double d6 = sprite.func_94207_b(16.0 - this.renderMinY * 16.0);
        if (this.flipTexture) {
            final double d7 = d3;
            d3 = d4;
            d4 = d7;
        }
        if (this.renderMinX < 0.0 || this.renderMaxX > 1.0) {
            d3 = sprite.func_94209_e();
            d4 = sprite.func_94212_f();
        }
        if (this.renderMinY < 0.0 || this.renderMaxY > 1.0) {
            d5 = sprite.func_94206_g();
            d6 = sprite.func_94210_h();
        }
        double d7 = d4;
        double d8 = d3;
        double d9 = d5;
        double d10 = d6;
        if (this.uvRotateWest == 1) {
            d3 = sprite.func_94214_a(this.renderMinY * 16.0);
            d6 = sprite.func_94207_b(16.0 - this.renderMinX * 16.0);
            d4 = sprite.func_94214_a(this.renderMaxY * 16.0);
            d5 = (d9 = sprite.func_94207_b(16.0 - this.renderMaxX * 16.0));
            d10 = d6;
            d7 = d3;
            d8 = d4;
            d5 = d6;
            d6 = d9;
        }
        else if (this.uvRotateWest == 2) {
            d3 = sprite.func_94214_a(16.0 - this.renderMaxY * 16.0);
            d5 = sprite.func_94207_b(this.renderMinX * 16.0);
            d4 = sprite.func_94214_a(16.0 - this.renderMinY * 16.0);
            d6 = sprite.func_94207_b(this.renderMaxX * 16.0);
            d7 = d4;
            d8 = d3;
            d3 = d4;
            d4 = d8;
            d9 = d6;
            d10 = d5;
        }
        else if (this.uvRotateWest == 3) {
            d3 = sprite.func_94214_a(16.0 - this.renderMinX * 16.0);
            d4 = sprite.func_94214_a(16.0 - this.renderMaxX * 16.0);
            d5 = sprite.func_94207_b(this.renderMaxY * 16.0);
            d6 = sprite.func_94207_b(this.renderMinY * 16.0);
            d7 = d4;
            d8 = d3;
            d9 = d5;
            d10 = d6;
        }
        double d11 = x + this.renderMinX;
        double d12 = x + this.renderMaxX;
        final double d13 = y + this.renderMinY;
        final double d14 = y + this.renderMaxY;
        final double d15 = z + this.renderMaxZ;
        if (this.renderFromInside) {
            d11 = x + this.renderMaxX;
            d12 = x + this.renderMinX;
        }
        final int i = bright;
        final int j = i >> 16 & 0xFFFF;
        final int k = i & 0xFFFF;
        tessellator.func_178180_c().func_181662_b(d11, d14, d15).func_187315_a(d3, d5).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d11, d13, d15).func_187315_a(d8, d10).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d12, d13, d15).func_187315_a(d4, d6).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d12, d14, d15).func_187315_a(d7, d9).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
    }
    
    public void renderFaceXNeg(final double x, final double y, final double z, final TextureAtlasSprite sprite, final float red, final float green, final float blue, final int bright) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        double d3 = sprite.func_94214_a(this.renderMinZ * 16.0);
        double d4 = sprite.func_94214_a(this.renderMaxZ * 16.0);
        double d5 = sprite.func_94207_b(16.0 - this.renderMaxY * 16.0);
        double d6 = sprite.func_94207_b(16.0 - this.renderMinY * 16.0);
        if (this.flipTexture) {
            final double d7 = d3;
            d3 = d4;
            d4 = d7;
        }
        if (this.renderMinZ < 0.0 || this.renderMaxZ > 1.0) {
            d3 = sprite.func_94209_e();
            d4 = sprite.func_94212_f();
        }
        if (this.renderMinY < 0.0 || this.renderMaxY > 1.0) {
            d5 = sprite.func_94206_g();
            d6 = sprite.func_94210_h();
        }
        double d7 = d4;
        double d8 = d3;
        double d9 = d5;
        double d10 = d6;
        if (this.uvRotateNorth == 1) {
            d3 = sprite.func_94214_a(this.renderMinY * 16.0);
            d5 = sprite.func_94207_b(16.0 - this.renderMaxZ * 16.0);
            d4 = sprite.func_94214_a(this.renderMaxY * 16.0);
            d6 = sprite.func_94207_b(16.0 - this.renderMinZ * 16.0);
            d9 = d5;
            d10 = d6;
            d7 = d3;
            d8 = d4;
            d5 = d6;
            d6 = d9;
        }
        else if (this.uvRotateNorth == 2) {
            d3 = sprite.func_94214_a(16.0 - this.renderMaxY * 16.0);
            d5 = sprite.func_94207_b(this.renderMinZ * 16.0);
            d4 = sprite.func_94214_a(16.0 - this.renderMinY * 16.0);
            d6 = sprite.func_94207_b(this.renderMaxZ * 16.0);
            d7 = d4;
            d8 = d3;
            d3 = d4;
            d4 = d8;
            d9 = d6;
            d10 = d5;
        }
        else if (this.uvRotateNorth == 3) {
            d3 = sprite.func_94214_a(16.0 - this.renderMinZ * 16.0);
            d4 = sprite.func_94214_a(16.0 - this.renderMaxZ * 16.0);
            d5 = sprite.func_94207_b(this.renderMaxY * 16.0);
            d6 = sprite.func_94207_b(this.renderMinY * 16.0);
            d7 = d4;
            d8 = d3;
            d9 = d5;
            d10 = d6;
        }
        final double d11 = x + this.renderMinX;
        final double d12 = y + this.renderMinY;
        final double d13 = y + this.renderMaxY;
        double d14 = z + this.renderMinZ;
        double d15 = z + this.renderMaxZ;
        if (this.renderFromInside) {
            d14 = z + this.renderMaxZ;
            d15 = z + this.renderMinZ;
        }
        final int i = bright;
        final int j = i >> 16 & 0xFFFF;
        final int k = i & 0xFFFF;
        tessellator.func_178180_c().func_181662_b(d11, d13, d15).func_187315_a(d7, d9).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d11, d13, d14).func_187315_a(d3, d5).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d11, d12, d14).func_187315_a(d8, d10).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d11, d12, d15).func_187315_a(d4, d6).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
    }
    
    public void renderFaceXPos(final double x, final double y, final double z, final TextureAtlasSprite sprite, final float red, final float green, final float blue, final int bright) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        double d3 = sprite.func_94214_a(this.renderMinZ * 16.0);
        double d4 = sprite.func_94214_a(this.renderMaxZ * 16.0);
        if (this.field_152631_f) {
            d4 = sprite.func_94214_a((1.0 - this.renderMinZ) * 16.0);
            d3 = sprite.func_94214_a((1.0 - this.renderMaxZ) * 16.0);
        }
        double d5 = sprite.func_94207_b(16.0 - this.renderMaxY * 16.0);
        double d6 = sprite.func_94207_b(16.0 - this.renderMinY * 16.0);
        if (this.flipTexture) {
            final double d7 = d3;
            d3 = d4;
            d4 = d7;
        }
        if (this.renderMinZ < 0.0 || this.renderMaxZ > 1.0) {
            d3 = sprite.func_94209_e();
            d4 = sprite.func_94212_f();
        }
        if (this.renderMinY < 0.0 || this.renderMaxY > 1.0) {
            d5 = sprite.func_94206_g();
            d6 = sprite.func_94210_h();
        }
        double d7 = d4;
        double d8 = d3;
        double d9 = d5;
        double d10 = d6;
        if (this.uvRotateSouth == 2) {
            d3 = sprite.func_94214_a(this.renderMinY * 16.0);
            d5 = sprite.func_94207_b(16.0 - this.renderMinZ * 16.0);
            d4 = sprite.func_94214_a(this.renderMaxY * 16.0);
            d6 = sprite.func_94207_b(16.0 - this.renderMaxZ * 16.0);
            d9 = d5;
            d10 = d6;
            d7 = d3;
            d8 = d4;
            d5 = d6;
            d6 = d9;
        }
        else if (this.uvRotateSouth == 1) {
            d3 = sprite.func_94214_a(16.0 - this.renderMaxY * 16.0);
            d5 = sprite.func_94207_b(this.renderMaxZ * 16.0);
            d4 = sprite.func_94214_a(16.0 - this.renderMinY * 16.0);
            d6 = sprite.func_94207_b(this.renderMinZ * 16.0);
            d7 = d4;
            d8 = d3;
            d3 = d4;
            d4 = d8;
            d9 = d6;
            d10 = d5;
        }
        else if (this.uvRotateSouth == 3) {
            d3 = sprite.func_94214_a(16.0 - this.renderMinZ * 16.0);
            d4 = sprite.func_94214_a(16.0 - this.renderMaxZ * 16.0);
            d5 = sprite.func_94207_b(this.renderMaxY * 16.0);
            d6 = sprite.func_94207_b(this.renderMinY * 16.0);
            d7 = d4;
            d8 = d3;
            d9 = d5;
            d10 = d6;
        }
        final double d11 = x + this.renderMaxX;
        final double d12 = y + this.renderMinY;
        final double d13 = y + this.renderMaxY;
        double d14 = z + this.renderMinZ;
        double d15 = z + this.renderMaxZ;
        if (this.renderFromInside) {
            d14 = z + this.renderMaxZ;
            d15 = z + this.renderMinZ;
        }
        final int i = bright;
        final int j = i >> 16 & 0xFFFF;
        final int k = i & 0xFFFF;
        tessellator.func_178180_c().func_181662_b(d11, d12, d15).func_187315_a(d8, d10).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d11, d12, d14).func_187315_a(d4, d6).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d11, d13, d14).func_187315_a(d7, d9).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
        tessellator.func_178180_c().func_181662_b(d11, d13, d15).func_187315_a(d3, d5).func_187314_a(j, k).func_181666_a(red, green, blue, this.renderAlpha).func_181675_d();
    }
    
    public void renderFace(final EnumFacing face, final double x, final double y, final double z, final TextureAtlasSprite sprite, final float red, final float green, final float blue, final int bright) {
        if (face == EnumFacing.DOWN) {
            this.renderFaceYNeg(x, y, z, sprite, red, green, blue, bright);
        }
        if (face == EnumFacing.UP) {
            this.renderFaceYPos(x, y, z, sprite, red, green, blue, bright);
        }
        if (face == EnumFacing.NORTH) {
            this.renderFaceZNeg(x, y, z, sprite, red, green, blue, bright);
        }
        if (face == EnumFacing.SOUTH) {
            this.renderFaceZPos(x, y, z, sprite, red, green, blue, bright);
        }
        if (face == EnumFacing.WEST) {
            this.renderFaceXNeg(x, y, z, sprite, red, green, blue, bright);
        }
        if (face == EnumFacing.EAST) {
            this.renderFaceXPos(x, y, z, sprite, red, green, blue, bright);
        }
    }
    
    @Nonnull
    public static RenderBlocks getInstance() {
        if (RenderBlocks.instance == null) {
            RenderBlocks.instance = new RenderBlocks();
        }
        return RenderBlocks.instance;
    }
    
    @Nonnull
    public static RenderBlocks forMod(final String modid) {
        RenderBlocks i = RenderBlocks.INSTANCES.get(modid);
        if (i == null) {
            RenderBlocks.INSTANCES.put(modid, i = new RenderBlocks());
        }
        return i;
    }
    
    static {
        RenderBlocks.alpha = 1.0f;
        INSTANCES = new HashMap<String, RenderBlocks>();
    }
}
