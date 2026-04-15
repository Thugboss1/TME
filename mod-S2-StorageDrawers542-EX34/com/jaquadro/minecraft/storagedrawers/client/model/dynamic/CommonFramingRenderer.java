// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.client.model.dynamic;

import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import com.jaquadro.minecraft.chameleon.render.ChamRender;

public class CommonFramingRenderer
{
    private static double unit;
    private static double unit2;
    private static double unit4;
    private static double[][] baseBoundsLeftY;
    private static double[][] trimBoundsLeftY;
    private static double[][] trimBoundsLeftZ;
    private static double[][] trimBoundsLeftX;
    private static double[][] baseBoundsRightY;
    private static double[][] trimBoundsRightY;
    private static double[][] trimBoundsRightZ;
    private static double[][] trimBoundsRightX;
    private ChamRender renderer;
    
    public CommonFramingRenderer(final ChamRender renderer) {
        this.renderer = renderer;
    }
    
    public void renderLeft(final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos, final TextureAtlasSprite iconBase, final TextureAtlasSprite iconTrim) {
        this.renderTableBox(blockAccess, state, pos, iconBase, iconTrim, CommonFramingRenderer.baseBoundsLeftY, CommonFramingRenderer.trimBoundsLeftY, CommonFramingRenderer.trimBoundsLeftZ, CommonFramingRenderer.trimBoundsLeftX, true);
        this.renderStructure(blockAccess, state, pos, iconBase, true);
    }
    
    public void renderRight(final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos, final TextureAtlasSprite iconBase, final TextureAtlasSprite iconTrim) {
        this.renderTableBox(blockAccess, state, pos, iconBase, iconTrim, CommonFramingRenderer.baseBoundsRightY, CommonFramingRenderer.trimBoundsRightY, CommonFramingRenderer.trimBoundsRightZ, CommonFramingRenderer.trimBoundsRightX, false);
        this.renderStructure(blockAccess, state, pos, iconBase, false);
    }
    
    public void renderOverlayLeft(final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos, final TextureAtlasSprite iconOverlay) {
        this.renderOverlay(blockAccess, state, pos, iconOverlay, CommonFramingRenderer.baseBoundsLeftY);
    }
    
    public void renderOverlayRight(final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos, final TextureAtlasSprite iconOverlay) {
        this.renderOverlay(blockAccess, state, pos, iconOverlay, CommonFramingRenderer.baseBoundsRightY);
    }
    
    public void renderOverlay(final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos, final TextureAtlasSprite iconOverlay, final double[][] baseBoundsY) {
        this.renderer.targetFaceGroup(true);
        this.renderer.state.setUVRotation(1, this.renderer.state.rotateTransform);
        for (final double[] bound : baseBoundsY) {
            this.renderer.setRenderBounds(bound);
            this.renderer.renderFace(ChamRender.FACE_YPOS, blockAccess, state, pos, iconOverlay);
        }
        this.renderer.state.clearUVRotation(1);
        this.renderer.targetFaceGroup(false);
    }
    
    private void renderStructure(final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos, final TextureAtlasSprite iconBase, final boolean left) {
        this.renderFoot(blockAccess, state, pos, iconBase, left);
        this.renderLegs(blockAccess, state, pos, iconBase, left);
        this.renderBraces(blockAccess, state, pos, iconBase, left);
    }
    
    private void renderTableBox(final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos, final TextureAtlasSprite iconBase, final TextureAtlasSprite iconTrim, final double[][] baseBoundsY, final double[][] trimBoundsY, final double[][] trimBoundsZ, final double[][] trimBoundsX, final boolean left) {
        final EnumFacing xSide = left ? ChamRender.FACE_XNEG : ChamRender.FACE_XPOS;
        for (int i = 0; i < 2; ++i) {
            this.renderer.state.setUVRotation(i, this.renderer.state.rotateTransform);
        }
        for (final double[] bound : baseBoundsY) {
            this.renderTableSurface(blockAccess, state, pos, iconBase, bound);
        }
        for (final double[] bound : trimBoundsY) {
            this.renderTableSurface(blockAccess, state, pos, iconTrim, bound);
        }
        this.renderer.targetFaceGroup(true);
        for (final double[] bound : trimBoundsZ) {
            this.renderer.setRenderBounds(bound);
            this.renderer.renderFace(ChamRender.FACE_ZNEG, blockAccess, state, pos, iconTrim);
            this.renderer.renderFace(ChamRender.FACE_ZPOS, blockAccess, state, pos, iconTrim);
        }
        for (final double[] bound : trimBoundsX) {
            this.renderer.setRenderBounds(bound);
            this.renderer.renderFace(xSide, blockAccess, state, pos, iconTrim);
        }
        this.renderer.targetFaceGroup(false);
        for (int i = 0; i < 2; ++i) {
            this.renderer.state.clearUVRotation(i);
        }
    }
    
    private void renderTableSurface(final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos, final TextureAtlasSprite icon, final double[] bound) {
        this.renderer.setRenderBounds(bound);
        this.renderer.targetFaceGroup(true);
        this.renderer.renderFace(ChamRender.FACE_YPOS, blockAccess, state, pos, icon);
        this.renderer.targetFaceGroup(false);
        this.renderer.renderFace(ChamRender.FACE_YNEG, blockAccess, state, pos, icon);
    }
    
    private void renderFoot(final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos, final TextureAtlasSprite icon, final boolean left) {
        final float oldColor = this.renderer.state.colorMultYPos;
        this.renderer.state.colorMultYPos = 0.9f;
        for (int i = 0; i < 2; ++i) {
            this.renderer.state.setUVRotation(i, (this.renderer.state.rotateTransform + 1) % 4);
        }
        final double xStart = left ? CommonFramingRenderer.unit2 : (1.0 - CommonFramingRenderer.unit2 - CommonFramingRenderer.unit2);
        this.renderer.setRenderBounds(xStart, 0.0, 0.0, xStart + CommonFramingRenderer.unit2, CommonFramingRenderer.unit2, 1.0);
        for (int j = 0; j < 6; ++j) {
            this.renderer.renderFace(EnumFacing.func_82600_a(j), blockAccess, state, pos, icon);
        }
        for (int j = 0; j < 2; ++j) {
            this.renderer.state.clearUVRotation(j);
        }
        this.renderer.state.colorMultYPos = oldColor;
    }
    
    private void renderLegs(final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos, final TextureAtlasSprite icon, final boolean left) {
        for (int i = 2; i < 6; ++i) {
            this.renderer.state.setUVRotation(i, 1);
        }
        final double xStart = left ? CommonFramingRenderer.unit2 : (1.0 - CommonFramingRenderer.unit2 - CommonFramingRenderer.unit2);
        this.renderer.setRenderBounds(xStart, CommonFramingRenderer.unit2, CommonFramingRenderer.unit2, xStart + CommonFramingRenderer.unit2, 1.0 - CommonFramingRenderer.unit2, CommonFramingRenderer.unit2 + CommonFramingRenderer.unit2);
        for (int j = 2; j < 6; ++j) {
            this.renderer.renderFace(EnumFacing.func_82600_a(j), blockAccess, state, pos, icon);
        }
        this.renderer.setRenderBounds(xStart, CommonFramingRenderer.unit2, 1.0 - CommonFramingRenderer.unit2 - CommonFramingRenderer.unit2, xStart + CommonFramingRenderer.unit2, 1.0 - CommonFramingRenderer.unit2, 1.0 - CommonFramingRenderer.unit2);
        for (int j = 2; j < 6; ++j) {
            this.renderer.renderFace(EnumFacing.func_82600_a(j), blockAccess, state, pos, icon);
        }
        for (int j = 2; j < 6; ++j) {
            this.renderer.state.clearUVRotation(j);
        }
    }
    
    private void renderBraces(final IBlockAccess blockAccess, final IBlockState state, final BlockPos pos, final TextureAtlasSprite icon, final boolean left) {
        final float oldColor = this.renderer.state.colorMultYPos;
        this.renderer.state.colorMultYPos = 0.85f;
        for (int i = 0; i < 2; ++i) {
            this.renderer.state.setUVRotation(i, this.renderer.state.rotateTransform);
        }
        final double xStart = left ? (CommonFramingRenderer.unit2 + CommonFramingRenderer.unit2) : 0.0;
        final double xStop = left ? 1.0 : (1.0 - CommonFramingRenderer.unit2 - CommonFramingRenderer.unit2);
        this.renderer.setRenderBounds(xStart, CommonFramingRenderer.unit4, CommonFramingRenderer.unit2, xStop, CommonFramingRenderer.unit4 + CommonFramingRenderer.unit2, CommonFramingRenderer.unit2 + CommonFramingRenderer.unit2);
        for (int j = 0; j < 4; ++j) {
            this.renderer.renderFace(EnumFacing.func_82600_a(j), blockAccess, state, pos, icon);
        }
        this.renderer.setRenderBounds(xStart, CommonFramingRenderer.unit4, 1.0 - CommonFramingRenderer.unit2 - CommonFramingRenderer.unit2, xStop, CommonFramingRenderer.unit4 + CommonFramingRenderer.unit2, 1.0 - CommonFramingRenderer.unit2);
        for (int j = 0; j < 4; ++j) {
            this.renderer.renderFace(EnumFacing.func_82600_a(j), blockAccess, state, pos, icon);
        }
        for (int j = 0; j < 2; ++j) {
            this.renderer.state.clearUVRotation(j);
        }
        this.renderer.state.colorMultYPos = oldColor;
    }
    
    static {
        CommonFramingRenderer.unit = 0.0625;
        CommonFramingRenderer.unit2 = CommonFramingRenderer.unit * 2.0;
        CommonFramingRenderer.unit4 = CommonFramingRenderer.unit * 4.0;
        CommonFramingRenderer.baseBoundsLeftY = new double[][] { { CommonFramingRenderer.unit, 1.0 - CommonFramingRenderer.unit2, CommonFramingRenderer.unit, 1.0, 1.0, 1.0 - CommonFramingRenderer.unit } };
        CommonFramingRenderer.trimBoundsLeftY = new double[][] { { 0.0, 1.0 - CommonFramingRenderer.unit2, CommonFramingRenderer.unit, CommonFramingRenderer.unit, 1.0, 1.0 - CommonFramingRenderer.unit }, { 0.0, 1.0 - CommonFramingRenderer.unit2, 0.0, CommonFramingRenderer.unit, 1.0, CommonFramingRenderer.unit }, { 0.0, 1.0 - CommonFramingRenderer.unit2, 1.0 - CommonFramingRenderer.unit, CommonFramingRenderer.unit, 1.0, 1.0 }, { CommonFramingRenderer.unit, 1.0 - CommonFramingRenderer.unit2, 0.0, 1.0, 1.0, CommonFramingRenderer.unit }, { CommonFramingRenderer.unit, 1.0 - CommonFramingRenderer.unit2, 1.0 - CommonFramingRenderer.unit, 1.0, 1.0, 1.0 } };
        CommonFramingRenderer.trimBoundsLeftZ = new double[][] { { 0.0, 1.0 - CommonFramingRenderer.unit2, 0.0, CommonFramingRenderer.unit, 1.0, 1.0 }, { CommonFramingRenderer.unit, 1.0 - CommonFramingRenderer.unit2, 0.0, 1.0, 1.0, 1.0 } };
        CommonFramingRenderer.trimBoundsLeftX = new double[][] { { 0.0, 1.0 - CommonFramingRenderer.unit2, 0.0, 1.0, 1.0, CommonFramingRenderer.unit }, { 0.0, 1.0 - CommonFramingRenderer.unit2, CommonFramingRenderer.unit, 1.0, 1.0, 1.0 - CommonFramingRenderer.unit }, { 0.0, 1.0 - CommonFramingRenderer.unit2, 1.0 - CommonFramingRenderer.unit, 1.0, 1.0, 1.0 } };
        CommonFramingRenderer.baseBoundsRightY = new double[][] { { 0.0, 1.0 - CommonFramingRenderer.unit2, CommonFramingRenderer.unit, 1.0 - CommonFramingRenderer.unit, 1.0, 1.0 - CommonFramingRenderer.unit } };
        CommonFramingRenderer.trimBoundsRightY = new double[][] { { 1.0 - CommonFramingRenderer.unit, 1.0 - CommonFramingRenderer.unit2, CommonFramingRenderer.unit, 1.0, 1.0, 1.0 - CommonFramingRenderer.unit }, { 1.0 - CommonFramingRenderer.unit, 1.0 - CommonFramingRenderer.unit2, 0.0, 1.0, 1.0, CommonFramingRenderer.unit }, { 1.0 - CommonFramingRenderer.unit, 1.0 - CommonFramingRenderer.unit2, 1.0 - CommonFramingRenderer.unit, 1.0, 1.0, 1.0 }, { 0.0, 1.0 - CommonFramingRenderer.unit2, 0.0, 1.0 - CommonFramingRenderer.unit, 1.0, CommonFramingRenderer.unit }, { 0.0, 1.0 - CommonFramingRenderer.unit2, 1.0 - CommonFramingRenderer.unit, 1.0 - CommonFramingRenderer.unit, 1.0, 1.0 } };
        CommonFramingRenderer.trimBoundsRightZ = new double[][] { { 1.0 - CommonFramingRenderer.unit, 1.0 - CommonFramingRenderer.unit2, 0.0, 1.0, 1.0, 1.0 }, { 0.0, 1.0 - CommonFramingRenderer.unit2, 0.0, 1.0 - CommonFramingRenderer.unit, 1.0, 1.0 } };
        CommonFramingRenderer.trimBoundsRightX = new double[][] { { 0.0, 1.0 - CommonFramingRenderer.unit2, 0.0, 1.0, 1.0, CommonFramingRenderer.unit }, { 0.0, 1.0 - CommonFramingRenderer.unit2, CommonFramingRenderer.unit, 1.0, 1.0, 1.0 - CommonFramingRenderer.unit }, { 0.0, 1.0 - CommonFramingRenderer.unit2, 1.0 - CommonFramingRenderer.unit, 1.0, 1.0, 1.0 } };
    }
}
