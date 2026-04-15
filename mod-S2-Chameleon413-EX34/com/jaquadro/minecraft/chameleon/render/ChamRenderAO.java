// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.render;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ChamRenderAO
{
    private ChamRenderState state;
    private int aoBrightnessXYNI;
    private int aoBrightnessYZIN;
    private int aoBrightnessYZIP;
    private int aoBrightnessXYPI;
    private int aoBrightnessXYZNIN;
    private int aoBrightnessXYZNIP;
    private int aoBrightnessXYZPIN;
    private int aoBrightnessXYZPIP;
    private int aoBrightnessXYNN;
    private int aoBrightnessYZNN;
    private int aoBrightnessYZNP;
    private int aoBrightnessXYPN;
    private int aoBrightnessXYNP;
    private int aoBrightnessXYPP;
    private int aoBrightnessYZPN;
    private int aoBrightnessYZPP;
    private int aoBrightnessXZNN;
    private int aoBrightnessXZPN;
    private int aoBrightnessXZNP;
    private int aoBrightnessXZPP;
    private int aoBrightnessXYZNNN;
    private int aoBrightnessXYZNNP;
    private int aoBrightnessXYZPNN;
    private int aoBrightnessXYZPNP;
    private int aoBrightnessXYZNPN;
    private int aoBrightnessXYZPPN;
    private int aoBrightnessXYZNPP;
    private int aoBrightnessXYZPPP;
    private int aoBrightnessXZNI;
    private int aoBrightnessYZNI;
    private int aoBrightnessYZPI;
    private int aoBrightnessXZPI;
    private int aoBrightnessXYIN;
    private int aoBrightnessXZIN;
    private int aoBrightnessXZIP;
    private int aoBrightnessXYIP;
    private int aoBrightnessXYZNNI;
    private int aoBrightnessXYZNPI;
    private int aoBrightnessXYZPNI;
    private int aoBrightnessXYZPPI;
    private int aoBrightnessXYZINN;
    private int aoBrightnessXYZINP;
    private int aoBrightnessXYZIPN;
    private int aoBrightnessXYZIPP;
    private float aoLightValueScratchXYNI;
    private float aoLightValueScratchYZIN;
    private float aoLightValueScratchYZIP;
    private float aoLightValueScratchXYPI;
    private float aoLightValueScratchXYZNIN;
    private float aoLightValueScratchXYZNIP;
    private float aoLightValueScratchXYZPIN;
    private float aoLightValueScratchXYZPIP;
    private float aoLightValueScratchXYNN;
    private float aoLightValueScratchYZNN;
    private float aoLightValueScratchYZNP;
    private float aoLightValueScratchXYPN;
    private float aoLightValueScratchXYNP;
    private float aoLightValueScratchXYPP;
    private float aoLightValueScratchYZPN;
    private float aoLightValueScratchYZPP;
    private float aoLightValueScratchXZNN;
    private float aoLightValueScratchXZPN;
    private float aoLightValueScratchXZNP;
    private float aoLightValueScratchXZPP;
    private float aoLightValueScratchXYZNNN;
    private float aoLightValueScratchXYZNNP;
    private float aoLightValueScratchXYZPNN;
    private float aoLightValueScratchXYZPNP;
    private float aoLightValueScratchXYZNPN;
    private float aoLightValueScratchXYZPPN;
    private float aoLightValueScratchXYZNPP;
    private float aoLightValueScratchXYZPPP;
    private float aoLightValueScratchXZNI;
    private float aoLightValueScratchYZNI;
    private float aoLightValueScratchYZPI;
    private float aoLightValueScratchXZPI;
    private float aoLightValueScratchXYIN;
    private float aoLightValueScratchXZIN;
    private float aoLightValueScratchXZIP;
    private float aoLightValueScratchXYIP;
    private float aoLightValueScratchXYZNNI;
    private float aoLightValueScratchXYZNPI;
    private float aoLightValueScratchXYZPNI;
    private float aoLightValueScratchXYZPPI;
    private float aoLightValueScratchXYZINN;
    private float aoLightValueScratchXYZINP;
    private float aoLightValueScratchXYZIPN;
    private float aoLightValueScratchXYZIPP;
    
    public ChamRenderAO(final ChamRenderState state) {
        this.state = state;
    }
    
    public void setupYNegAOPartial(final IBlockAccess blockAccess, final IBlockState blockState, final BlockPos pos, final float r, final float g, final float b) {
        this.state.brightness = 983055;
        final BlockPos posDown = pos.func_177977_b();
        final BlockPos posGrass = (this.state.renderMinY <= 0.0) ? posDown : pos;
        final boolean blocksGrassXYPN = !blockAccess.func_180495_p(posGrass.func_177974_f()).func_185895_e();
        final boolean blocksGrassXYNN = !blockAccess.func_180495_p(posGrass.func_177976_e()).func_185895_e();
        final boolean blocksGrassYZNP = !blockAccess.func_180495_p(posGrass.func_177968_d()).func_185895_e();
        final boolean blocksGrassYZNN = !blockAccess.func_180495_p(posGrass.func_177978_c()).func_185895_e();
        if (this.state.renderMinY > 0.0) {
            this.setupAOBrightnessYNeg(blockAccess, blockState, pos, blocksGrassXYPN, blocksGrassXYNN, blocksGrassYZNP, blocksGrassYZNN);
        }
        this.setupAOBrightnessYPos(blockAccess, blockState, posDown, blocksGrassXYPN, blocksGrassXYNN, blocksGrassYZNP, blocksGrassYZNN);
        final float yClamp = MathHelper.func_76131_a((float)this.state.renderMinY, 0.0f, 1.0f);
        this.mixAOBrightnessLightValueY(yClamp, 1.0f - yClamp);
        int blockBrightness = blockState.func_185889_a(blockAccess, pos);
        if (this.state.renderMinY <= 0.0 || !blockAccess.func_180495_p(posDown).func_185914_p()) {
            blockBrightness = blockState.func_185889_a(blockAccess, posDown);
        }
        final float aoOpposingBlock = blockAccess.func_180495_p(posDown).func_185892_j();
        final float aoXYZNNP = (this.aoLightValueScratchXYNI + this.aoLightValueScratchXYZNIP + aoOpposingBlock + this.aoLightValueScratchYZIP) / 4.0f;
        final float aoXYZPNP = (aoOpposingBlock + this.aoLightValueScratchYZIP + this.aoLightValueScratchXYPI + this.aoLightValueScratchXYZPIP) / 4.0f;
        final float aoXYZPNN = (this.aoLightValueScratchYZIN + aoOpposingBlock + this.aoLightValueScratchXYZPIN + this.aoLightValueScratchXYPI) / 4.0f;
        final float aoXYZNNN = (this.aoLightValueScratchXYZNIN + this.aoLightValueScratchXYNI + this.aoLightValueScratchYZIN + aoOpposingBlock) / 4.0f;
        final float aoTR = (float)(aoXYZNNP * this.state.renderMinX * (1.0 - this.state.renderMaxZ) + aoXYZPNP * this.state.renderMinX * this.state.renderMaxZ + aoXYZPNN * (1.0 - this.state.renderMinX) * this.state.renderMaxZ + aoXYZNNN * (1.0 - this.state.renderMinX) * (1.0 - this.state.renderMaxZ));
        final float aoTL = (float)(aoXYZNNP * this.state.renderMinX * (1.0 - this.state.renderMinZ) + aoXYZPNP * this.state.renderMinX * this.state.renderMinZ + aoXYZPNN * (1.0 - this.state.renderMinX) * this.state.renderMinZ + aoXYZNNN * (1.0 - this.state.renderMinX) * (1.0 - this.state.renderMinZ));
        final float aoBL = (float)(aoXYZNNP * this.state.renderMaxX * (1.0 - this.state.renderMinZ) + aoXYZPNP * this.state.renderMaxX * this.state.renderMinZ + aoXYZPNN * (1.0 - this.state.renderMaxX) * this.state.renderMinZ + aoXYZNNN * (1.0 - this.state.renderMaxX) * (1.0 - this.state.renderMinZ));
        final float aoBR = (float)(aoXYZNNP * this.state.renderMaxX * (1.0 - this.state.renderMaxZ) + aoXYZPNP * this.state.renderMaxX * this.state.renderMaxZ + aoXYZPNN * (1.0 - this.state.renderMaxX) * this.state.renderMaxZ + aoXYZNNN * (1.0 - this.state.renderMaxX) * (1.0 - this.state.renderMaxZ));
        final int brXYZNNP = getAOBrightness(this.aoBrightnessXYNI, this.aoBrightnessXYZNIP, this.aoBrightnessYZIP, blockBrightness);
        final int brXYZPNP = getAOBrightness(this.aoBrightnessYZIP, this.aoBrightnessXYPI, this.aoBrightnessXYZPIP, blockBrightness);
        final int brXYZPNN = getAOBrightness(this.aoBrightnessYZIN, this.aoBrightnessXYZPIN, this.aoBrightnessXYPI, blockBrightness);
        final int brXYZNNN = getAOBrightness(this.aoBrightnessXYZNIN, this.aoBrightnessXYNI, this.aoBrightnessYZIN, blockBrightness);
        this.state.brightnessTopRight = mixAOBrightness(brXYZNNP, brXYZNNN, brXYZPNN, brXYZPNP, this.state.renderMaxX * (1.0 - this.state.renderMaxZ), (1.0 - this.state.renderMaxX) * (1.0 - this.state.renderMaxZ), (1.0 - this.state.renderMaxX) * this.state.renderMaxZ, this.state.renderMaxX * this.state.renderMaxZ);
        this.state.brightnessTopLeft = mixAOBrightness(brXYZNNP, brXYZNNN, brXYZPNN, brXYZPNP, this.state.renderMaxX * (1.0 - this.state.renderMinZ), (1.0 - this.state.renderMaxX) * (1.0 - this.state.renderMinZ), (1.0 - this.state.renderMaxX) * this.state.renderMinZ, this.state.renderMaxX * this.state.renderMinZ);
        this.state.brightnessBottomLeft = mixAOBrightness(brXYZNNP, brXYZNNN, brXYZPNN, brXYZPNP, this.state.renderMinX * (1.0 - this.state.renderMinZ), (1.0 - this.state.renderMinX) * (1.0 - this.state.renderMinZ), (1.0 - this.state.renderMinX) * this.state.renderMinZ, this.state.renderMinX * this.state.renderMinZ);
        this.state.brightnessBottomRight = mixAOBrightness(brXYZNNP, brXYZNNN, brXYZPNN, brXYZPNP, this.state.renderMinX * (1.0 - this.state.renderMaxZ), (1.0 - this.state.renderMinX) * (1.0 - this.state.renderMaxZ), (1.0 - this.state.renderMinX) * this.state.renderMaxZ, this.state.renderMinX * this.state.renderMaxZ);
        this.state.setColor(r * this.state.colorMultYNeg, g * this.state.colorMultYNeg, b * this.state.colorMultYNeg);
        this.state.scaleColor(this.state.colorTopLeft, aoTL);
        this.state.scaleColor(this.state.colorBottomLeft, aoBL);
        this.state.scaleColor(this.state.colorBottomRight, aoBR);
        this.state.scaleColor(this.state.colorTopRight, aoTR);
    }
    
    public void setupYPosAOPartial(final IBlockAccess blockAccess, final IBlockState blockState, final BlockPos pos, final float r, final float g, final float b) {
        this.state.brightness = 983055;
        final BlockPos posUp = pos.func_177984_a();
        final BlockPos posGrass = (this.state.renderMaxY >= 1.0) ? posUp : pos;
        final boolean blocksGrassXYNP = !blockAccess.func_180495_p(posGrass.func_177976_e()).func_185895_e();
        final boolean blocksGrassXYPP = !blockAccess.func_180495_p(posGrass.func_177974_f()).func_185895_e();
        final boolean blocksGrassYZPN = !blockAccess.func_180495_p(posGrass.func_177978_c()).func_185895_e();
        final boolean blocksGrassYZPP = !blockAccess.func_180495_p(posGrass.func_177968_d()).func_185895_e();
        if (this.state.renderMaxY < 1.0) {
            this.setupAOBrightnessYPos(blockAccess, blockState, pos, blocksGrassXYPP, blocksGrassXYNP, blocksGrassYZPP, blocksGrassYZPN);
        }
        this.setupAOBrightnessYNeg(blockAccess, blockState, posUp, blocksGrassXYPP, blocksGrassXYNP, blocksGrassYZPP, blocksGrassYZPN);
        final float yClamp = MathHelper.func_76131_a((float)this.state.renderMaxY, 0.0f, 1.0f);
        this.mixAOBrightnessLightValueY(yClamp, 1.0f - yClamp);
        int blockBrightness = blockState.func_185889_a(blockAccess, pos);
        if (this.state.renderMaxY >= 1.0 || !blockAccess.func_180495_p(posUp).func_185914_p()) {
            blockBrightness = blockState.func_185889_a(blockAccess, posUp);
        }
        final float aoOpposingBlock = blockAccess.func_180495_p(posUp).func_185892_j();
        final float aoXYZNPN = (this.aoLightValueScratchXYZNIP + this.aoLightValueScratchXYNI + this.aoLightValueScratchYZIP + aoOpposingBlock) / 4.0f;
        final float aoXYZNPP = (this.aoLightValueScratchYZIP + aoOpposingBlock + this.aoLightValueScratchXYZPIP + this.aoLightValueScratchXYPI) / 4.0f;
        final float aoXYZPPP = (aoOpposingBlock + this.aoLightValueScratchYZIN + this.aoLightValueScratchXYPI + this.aoLightValueScratchXYZPIN) / 4.0f;
        final float aoXYZPPN = (this.aoLightValueScratchXYNI + this.aoLightValueScratchXYZNIN + aoOpposingBlock + this.aoLightValueScratchYZIN) / 4.0f;
        final float aoTL = (float)(aoXYZPPP * this.state.renderMaxX * (1.0 - this.state.renderMaxZ) + aoXYZNPP * this.state.renderMaxX * this.state.renderMaxZ + aoXYZNPN * (1.0 - this.state.renderMaxX) * this.state.renderMaxZ + aoXYZPPN * (1.0 - this.state.renderMaxX) * (1.0 - this.state.renderMaxZ));
        final float aoBL = (float)(aoXYZPPP * this.state.renderMaxX * (1.0 - this.state.renderMinZ) + aoXYZNPP * this.state.renderMaxX * this.state.renderMinZ + aoXYZNPN * (1.0 - this.state.renderMaxX) * this.state.renderMinZ + aoXYZPPN * (1.0 - this.state.renderMaxX) * (1.0 - this.state.renderMinZ));
        final float aoBR = (float)(aoXYZPPP * this.state.renderMinX * (1.0 - this.state.renderMinZ) + aoXYZNPP * this.state.renderMinX * this.state.renderMinZ + aoXYZNPN * (1.0 - this.state.renderMinX) * this.state.renderMinZ + aoXYZPPN * (1.0 - this.state.renderMinX) * (1.0 - this.state.renderMinZ));
        final float aoTR = (float)(aoXYZPPP * this.state.renderMinX * (1.0 - this.state.renderMaxZ) + aoXYZNPP * this.state.renderMinX * this.state.renderMaxZ + aoXYZNPN * (1.0 - this.state.renderMinX) * this.state.renderMaxZ + aoXYZPPN * (1.0 - this.state.renderMinX) * (1.0 - this.state.renderMaxZ));
        final int brXYZPPN = getAOBrightness(this.aoBrightnessXYNI, this.aoBrightnessXYZNIP, this.aoBrightnessYZIP, blockBrightness);
        final int brXYZNPN = getAOBrightness(this.aoBrightnessYZIP, this.aoBrightnessXYIP, this.aoBrightnessXYZPIP, blockBrightness);
        final int brXYZNPP = getAOBrightness(this.aoBrightnessYZIN, this.aoBrightnessXYZPIN, this.aoBrightnessXYPI, blockBrightness);
        final int brXYZPPP = getAOBrightness(this.aoBrightnessXYZNIN, this.aoBrightnessXYNI, this.aoBrightnessYZIN, blockBrightness);
        this.state.brightnessTopLeft = mixAOBrightness(brXYZPPP, brXYZNPP, brXYZNPN, brXYZPPN, this.state.renderMaxX * (1.0 - this.state.renderMaxZ), this.state.renderMaxX * this.state.renderMaxZ, (1.0 - this.state.renderMaxX) * this.state.renderMaxZ, (1.0 - this.state.renderMaxX) * (1.0 - this.state.renderMaxZ));
        this.state.brightnessBottomLeft = mixAOBrightness(brXYZPPP, brXYZNPP, brXYZNPN, brXYZPPN, this.state.renderMaxX * (1.0 - this.state.renderMinZ), this.state.renderMaxX * this.state.renderMinZ, (1.0 - this.state.renderMaxX) * this.state.renderMinZ, (1.0 - this.state.renderMaxX) * (1.0 - this.state.renderMinZ));
        this.state.brightnessBottomRight = mixAOBrightness(brXYZPPP, brXYZNPP, brXYZNPN, brXYZPPN, this.state.renderMinX * (1.0 - this.state.renderMinZ), this.state.renderMinX * this.state.renderMinZ, (1.0 - this.state.renderMinX) * this.state.renderMinZ, (1.0 - this.state.renderMinX) * (1.0 - this.state.renderMinZ));
        this.state.brightnessTopRight = mixAOBrightness(brXYZPPP, brXYZNPP, brXYZNPN, brXYZPPN, this.state.renderMinX * (1.0 - this.state.renderMaxZ), this.state.renderMinX * this.state.renderMaxZ, (1.0 - this.state.renderMinX) * this.state.renderMaxZ, (1.0 - this.state.renderMinX) * (1.0 - this.state.renderMaxZ));
        this.state.setColor(r * this.state.colorMultYPos, g * this.state.colorMultYPos, b * this.state.colorMultYPos);
        this.state.scaleColor(this.state.colorTopLeft, aoTL);
        this.state.scaleColor(this.state.colorBottomLeft, aoBL);
        this.state.scaleColor(this.state.colorBottomRight, aoBR);
        this.state.scaleColor(this.state.colorTopRight, aoTR);
    }
    
    public void setupZNegAOPartial(final IBlockAccess blockAccess, final IBlockState blockState, final BlockPos pos, final float r, final float g, final float b) {
        this.state.brightness = 983055;
        final BlockPos posNorth = pos.func_177978_c();
        final BlockPos posGrass = (this.state.renderMinZ <= 0.0) ? posNorth : pos;
        final boolean blocksGrassXZPN = !blockAccess.func_180495_p(posGrass.func_177974_f()).func_185895_e();
        final boolean blocksGrassXZNN = !blockAccess.func_180495_p(posGrass.func_177976_e()).func_185895_e();
        final boolean blocksGrassYZPN = !blockAccess.func_180495_p(posGrass.func_177984_a()).func_185895_e();
        final boolean blocksGrassYZNN = !blockAccess.func_180495_p(posGrass.func_177977_b()).func_185895_e();
        if (this.state.renderMaxZ > 0.0) {
            this.setupAOBrightnessZNeg(blockAccess, blockState, pos, blocksGrassXZPN, blocksGrassXZNN, blocksGrassYZPN, blocksGrassYZNN);
        }
        this.setupAOBrightnessZPos(blockAccess, blockState, posNorth, blocksGrassXZPN, blocksGrassXZNN, blocksGrassYZPN, blocksGrassYZNN);
        final float zClamp = MathHelper.func_76131_a((float)this.state.renderMinZ, 0.0f, 1.0f);
        this.mixAOBrightnessLightValueZ(zClamp, 1.0f - zClamp);
        int blockBrightness = blockState.func_185889_a(blockAccess, pos);
        if (this.state.renderMinZ <= 0.0 || !blockAccess.func_180495_p(posNorth).func_185914_p()) {
            blockBrightness = blockState.func_185889_a(blockAccess, posNorth);
        }
        final float aoOpposingBlock = blockAccess.func_180495_p(posNorth).func_185892_j();
        final float aoXYZNPN = (this.aoLightValueScratchXZNI + this.aoLightValueScratchXYZNPI + aoOpposingBlock + this.aoLightValueScratchYZPI) / 4.0f;
        final float aoXYZPPN = (aoOpposingBlock + this.aoLightValueScratchYZPI + this.aoLightValueScratchXZPI + this.aoLightValueScratchXYZPPI) / 4.0f;
        final float aoXYZPNN = (this.aoLightValueScratchYZNI + aoOpposingBlock + this.aoLightValueScratchXYZPNI + this.aoLightValueScratchXZPI) / 4.0f;
        final float aoXYZNNN = (this.aoLightValueScratchXYZNNI + this.aoLightValueScratchXZNI + this.aoLightValueScratchYZNI + aoOpposingBlock) / 4.0f;
        final float aoTL = (float)(aoXYZNPN * this.state.renderMaxY * (1.0 - this.state.renderMinX) + aoXYZPPN * this.state.renderMaxY * this.state.renderMinX + aoXYZPNN * (1.0 - this.state.renderMaxY) * this.state.renderMinX + aoXYZNNN * (1.0 - this.state.renderMaxY) * (1.0 - this.state.renderMinX));
        final float aoBL = (float)(aoXYZNPN * this.state.renderMaxY * (1.0 - this.state.renderMaxX) + aoXYZPPN * this.state.renderMaxY * this.state.renderMaxX + aoXYZPNN * (1.0 - this.state.renderMaxY) * this.state.renderMaxX + aoXYZNNN * (1.0 - this.state.renderMaxY) * (1.0 - this.state.renderMaxX));
        final float aoBR = (float)(aoXYZNPN * this.state.renderMinY * (1.0 - this.state.renderMaxX) + aoXYZPPN * this.state.renderMinY * this.state.renderMaxX + aoXYZPNN * (1.0 - this.state.renderMinY) * this.state.renderMaxX + aoXYZNNN * (1.0 - this.state.renderMinY) * (1.0 - this.state.renderMaxX));
        final float aoTR = (float)(aoXYZNPN * this.state.renderMinY * (1.0 - this.state.renderMinX) + aoXYZPPN * this.state.renderMinY * this.state.renderMinX + aoXYZPNN * (1.0 - this.state.renderMinY) * this.state.renderMinX + aoXYZNNN * (1.0 - this.state.renderMinY) * (1.0 - this.state.renderMinX));
        final int brXYZNPN = getAOBrightness(this.aoBrightnessXZNI, this.aoBrightnessXYZNPI, this.aoBrightnessYZPI, blockBrightness);
        final int brXYZPPN = getAOBrightness(this.aoBrightnessYZPI, this.aoBrightnessXZPI, this.aoBrightnessXYZPPI, blockBrightness);
        final int brXYZPNN = getAOBrightness(this.aoBrightnessYZNI, this.aoBrightnessXYZPNI, this.aoBrightnessXZPI, blockBrightness);
        final int brXYZNNN = getAOBrightness(this.aoBrightnessXYZNNI, this.aoBrightnessXZNI, this.aoBrightnessYZNI, blockBrightness);
        this.state.brightnessTopLeft = mixAOBrightness(brXYZNPN, brXYZPPN, brXYZPNN, brXYZNNN, this.state.renderMaxY * (1.0 - this.state.renderMinX), this.state.renderMaxY * this.state.renderMinX, (1.0 - this.state.renderMaxY) * this.state.renderMinX, (1.0 - this.state.renderMaxY) * (1.0 - this.state.renderMinX));
        this.state.brightnessBottomLeft = mixAOBrightness(brXYZNPN, brXYZPPN, brXYZPNN, brXYZNNN, this.state.renderMaxY * (1.0 - this.state.renderMaxX), this.state.renderMaxY * this.state.renderMaxX, (1.0 - this.state.renderMaxY) * this.state.renderMaxX, (1.0 - this.state.renderMaxY) * (1.0 - this.state.renderMaxX));
        this.state.brightnessBottomRight = mixAOBrightness(brXYZNPN, brXYZPPN, brXYZPNN, brXYZNNN, this.state.renderMinY * (1.0 - this.state.renderMaxX), this.state.renderMinY * this.state.renderMaxX, (1.0 - this.state.renderMinY) * this.state.renderMaxX, (1.0 - this.state.renderMinY) * (1.0 - this.state.renderMaxX));
        this.state.brightnessTopRight = mixAOBrightness(brXYZNPN, brXYZPPN, brXYZPNN, brXYZNNN, this.state.renderMinY * (1.0 - this.state.renderMinX), this.state.renderMinY * this.state.renderMinX, (1.0 - this.state.renderMinY) * this.state.renderMinX, (1.0 - this.state.renderMinY) * (1.0 - this.state.renderMinX));
        this.state.setColor(r * this.state.colorMultZNeg, g * this.state.colorMultZNeg, b * this.state.colorMultZNeg);
        this.state.scaleColor(this.state.colorTopLeft, aoTL);
        this.state.scaleColor(this.state.colorBottomLeft, aoBL);
        this.state.scaleColor(this.state.colorBottomRight, aoBR);
        this.state.scaleColor(this.state.colorTopRight, aoTR);
    }
    
    public void setupZPosAOPartial(final IBlockAccess blockAccess, final IBlockState blockState, final BlockPos pos, final float r, final float g, final float b) {
        this.state.brightness = 983055;
        final BlockPos posSouth = pos.func_177968_d();
        final BlockPos posGrass = (this.state.renderMaxZ >= 1.0) ? posSouth : pos;
        final boolean blocksGrassXZPP = !blockAccess.func_180495_p(posGrass.func_177974_f()).func_185895_e();
        final boolean blocksGrassXZNP = !blockAccess.func_180495_p(posGrass.func_177976_e()).func_185895_e();
        final boolean blocksGrassYZPP = !blockAccess.func_180495_p(posGrass.func_177984_a()).func_185895_e();
        final boolean blocksGrassYZNP = !blockAccess.func_180495_p(posGrass.func_177977_b()).func_185895_e();
        if (this.state.renderMaxZ < 1.0) {
            this.setupAOBrightnessZPos(blockAccess, blockState, pos, blocksGrassXZPP, blocksGrassXZNP, blocksGrassYZPP, blocksGrassYZNP);
        }
        this.setupAOBrightnessZNeg(blockAccess, blockState, posSouth, blocksGrassXZPP, blocksGrassXZNP, blocksGrassYZPP, blocksGrassYZNP);
        final float zClamp = MathHelper.func_76131_a((float)this.state.renderMaxZ, 0.0f, 1.0f);
        this.mixAOBrightnessLightValueZ(zClamp, 1.0f - zClamp);
        int blockBrightness = blockState.func_185889_a(blockAccess, pos);
        if (this.state.renderMaxZ >= 1.0 || !blockAccess.func_180495_p(posSouth).func_185914_p()) {
            blockBrightness = blockState.func_185889_a(blockAccess, posSouth);
        }
        final float aoOpposingBlock = blockAccess.func_180495_p(posSouth).func_185892_j();
        final float aoXYZNPP = (this.aoLightValueScratchXZNI + this.aoLightValueScratchXYZNPI + aoOpposingBlock + this.aoLightValueScratchYZPI) / 4.0f;
        final float aoXYZPPP = (aoOpposingBlock + this.aoLightValueScratchYZPI + this.aoLightValueScratchXZPI + this.aoLightValueScratchXYZPPI) / 4.0f;
        final float aoXYZPNP = (this.aoLightValueScratchYZNI + aoOpposingBlock + this.aoLightValueScratchXYZPNI + this.aoLightValueScratchXZPI) / 4.0f;
        final float aoXYZNNP = (this.aoLightValueScratchXYZNNI + this.aoLightValueScratchXZNI + this.aoLightValueScratchYZNI + aoOpposingBlock) / 4.0f;
        final float aoTL = (float)(aoXYZNPP * this.state.renderMaxY * (1.0 - this.state.renderMinX) + aoXYZPPP * this.state.renderMaxY * this.state.renderMinX + aoXYZPNP * (1.0 - this.state.renderMaxY) * this.state.renderMinX + aoXYZNNP * (1.0 - this.state.renderMaxY) * (1.0 - this.state.renderMinX));
        final float aoBL = (float)(aoXYZNPP * this.state.renderMinY * (1.0 - this.state.renderMinX) + aoXYZPPP * this.state.renderMinY * this.state.renderMinX + aoXYZPNP * (1.0 - this.state.renderMinY) * this.state.renderMinX + aoXYZNNP * (1.0 - this.state.renderMinY) * (1.0 - this.state.renderMinX));
        final float aoBR = (float)(aoXYZNPP * this.state.renderMinY * (1.0 - this.state.renderMaxX) + aoXYZPPP * this.state.renderMinY * this.state.renderMaxX + aoXYZPNP * (1.0 - this.state.renderMinY) * this.state.renderMaxX + aoXYZNNP * (1.0 - this.state.renderMinY) * (1.0 - this.state.renderMaxX));
        final float aoTR = (float)(aoXYZNPP * this.state.renderMaxY * (1.0 - this.state.renderMaxX) + aoXYZPPP * this.state.renderMaxY * this.state.renderMaxX + aoXYZPNP * (1.0 - this.state.renderMaxY) * this.state.renderMaxX + aoXYZNNP * (1.0 - this.state.renderMaxY) * (1.0 - this.state.renderMaxX));
        final int brXYZNPP = getAOBrightness(this.aoBrightnessXZNI, this.aoBrightnessXYZNPI, this.aoBrightnessYZPI, blockBrightness);
        final int brXYZPPP = getAOBrightness(this.aoBrightnessYZPI, this.aoBrightnessXZPI, this.aoBrightnessXYZPPI, blockBrightness);
        final int brXYZPNP = getAOBrightness(this.aoBrightnessYZNI, this.aoBrightnessXYZPNI, this.aoBrightnessXZPI, blockBrightness);
        final int brXYZNNP = getAOBrightness(this.aoBrightnessXYZNNI, this.aoBrightnessXZNI, this.aoBrightnessYZNI, blockBrightness);
        this.state.brightnessTopLeft = mixAOBrightness(brXYZNPP, brXYZNNP, brXYZPNP, brXYZPPP, this.state.renderMaxY * (1.0 - this.state.renderMinX), (1.0 - this.state.renderMaxY) * (1.0 - this.state.renderMinX), (1.0 - this.state.renderMaxY) * this.state.renderMinX, this.state.renderMaxY * this.state.renderMinX);
        this.state.brightnessBottomLeft = mixAOBrightness(brXYZNPP, brXYZNNP, brXYZPNP, brXYZPPP, this.state.renderMinY * (1.0 - this.state.renderMinX), (1.0 - this.state.renderMinY) * (1.0 - this.state.renderMinX), (1.0 - this.state.renderMinY) * this.state.renderMinX, this.state.renderMinY * this.state.renderMinX);
        this.state.brightnessBottomRight = mixAOBrightness(brXYZNPP, brXYZNNP, brXYZPNP, brXYZPPP, this.state.renderMinY * (1.0 - this.state.renderMaxX), (1.0 - this.state.renderMinY) * (1.0 - this.state.renderMaxX), (1.0 - this.state.renderMinY) * this.state.renderMaxX, this.state.renderMinY * this.state.renderMaxX);
        this.state.brightnessTopRight = mixAOBrightness(brXYZNPP, brXYZNNP, brXYZPNP, brXYZPPP, this.state.renderMaxY * (1.0 - this.state.renderMaxX), (1.0 - this.state.renderMaxY) * (1.0 - this.state.renderMaxX), (1.0 - this.state.renderMaxY) * this.state.renderMaxX, this.state.renderMaxY * this.state.renderMaxX);
        this.state.setColor(r * this.state.colorMultZPos, g * this.state.colorMultZPos, b * this.state.colorMultZPos);
        this.state.scaleColor(this.state.colorTopLeft, aoTL);
        this.state.scaleColor(this.state.colorBottomLeft, aoBL);
        this.state.scaleColor(this.state.colorBottomRight, aoBR);
        this.state.scaleColor(this.state.colorTopRight, aoTR);
    }
    
    public void setupXNegAOPartial(final IBlockAccess blockAccess, final IBlockState blockState, final BlockPos pos, final float r, final float g, final float b) {
        this.state.brightness = 983055;
        final BlockPos posWest = pos.func_177976_e();
        final BlockPos posGrass = (this.state.renderMinX <= 0.0) ? posWest : pos;
        final boolean blocksGrassXYNP = !blockAccess.func_180495_p(posGrass.func_177984_a()).func_185895_e();
        final boolean blocksGrassXYNN = !blockAccess.func_180495_p(posGrass.func_177977_b()).func_185895_e();
        final boolean blocksGrassXZNN = !blockAccess.func_180495_p(posGrass.func_177978_c()).func_185895_e();
        final boolean blocksGrassXZNP = !blockAccess.func_180495_p(posGrass.func_177968_d()).func_185895_e();
        if (this.state.renderMinX > 0.0) {
            this.setupAOBrightnessXNeg(blockAccess, blockState, pos, blocksGrassXYNP, blocksGrassXYNN, blocksGrassXZNN, blocksGrassXZNP);
        }
        this.setupAOBrightnessXPos(blockAccess, blockState, posWest, blocksGrassXYNP, blocksGrassXYNN, blocksGrassXZNN, blocksGrassXZNP);
        final float xClamp = MathHelper.func_76131_a((float)this.state.renderMinX, 0.0f, 1.0f);
        this.mixAOBrightnessLightValueX(xClamp, 1.0f - xClamp);
        int blockBrightness = blockState.func_185889_a(blockAccess, pos);
        if (this.state.renderMinX <= 0.0 || !blockAccess.func_180495_p(posWest).func_185914_p()) {
            blockBrightness = blockState.func_185889_a(blockAccess, posWest);
        }
        final float aoOpposingBlock = blockAccess.func_180495_p(posWest).func_185892_j();
        final float aoXYZNNP = (this.aoLightValueScratchXYIN + this.aoLightValueScratchXYZINP + aoOpposingBlock + this.aoLightValueScratchXZIP) / 4.0f;
        final float aoXYZNPP = (aoOpposingBlock + this.aoLightValueScratchXZIP + this.aoLightValueScratchXYIP + this.aoLightValueScratchXYZIPP) / 4.0f;
        final float aoXYZNPN = (this.aoLightValueScratchXZIN + aoOpposingBlock + this.aoLightValueScratchXYZIPN + this.aoLightValueScratchXYIP) / 4.0f;
        final float aoXYZNNN = (this.aoLightValueScratchXYZINN + this.aoLightValueScratchXYIN + this.aoLightValueScratchXZIN + aoOpposingBlock) / 4.0f;
        final float aoTL = (float)(aoXYZNPP * this.state.renderMaxY * this.state.renderMaxZ + aoXYZNPN * this.state.renderMaxY * (1.0 - this.state.renderMaxZ) + aoXYZNNN * (1.0 - this.state.renderMaxY) * (1.0 - this.state.renderMaxZ) + aoXYZNNP * (1.0 - this.state.renderMaxY) * this.state.renderMaxZ);
        final float aoBL = (float)(aoXYZNPP * this.state.renderMaxY * this.state.renderMinZ + aoXYZNPN * this.state.renderMaxY * (1.0 - this.state.renderMinZ) + aoXYZNNN * (1.0 - this.state.renderMaxY) * (1.0 - this.state.renderMinZ) + aoXYZNNP * (1.0 - this.state.renderMaxY) * this.state.renderMinZ);
        final float aoBR = (float)(aoXYZNPP * this.state.renderMinY * this.state.renderMinZ + aoXYZNPN * this.state.renderMinY * (1.0 - this.state.renderMinZ) + aoXYZNNN * (1.0 - this.state.renderMinY) * (1.0 - this.state.renderMinZ) + aoXYZNNP * (1.0 - this.state.renderMinY) * this.state.renderMinZ);
        final float aoTR = (float)(aoXYZNPP * this.state.renderMinY * this.state.renderMaxZ + aoXYZNPN * this.state.renderMinY * (1.0 - this.state.renderMaxZ) + aoXYZNNN * (1.0 - this.state.renderMinY) * (1.0 - this.state.renderMaxZ) + aoXYZNNP * (1.0 - this.state.renderMinY) * this.state.renderMaxZ);
        final int brXYZNNP = getAOBrightness(this.aoBrightnessXYIN, this.aoBrightnessXYZINP, this.aoBrightnessXZIP, blockBrightness);
        final int brXYZNPP = getAOBrightness(this.aoBrightnessXZIP, this.aoBrightnessXYIP, this.aoBrightnessXYZIPP, blockBrightness);
        final int brXYZNPN = getAOBrightness(this.aoBrightnessXZIN, this.aoBrightnessXYZIPN, this.aoBrightnessXYIP, blockBrightness);
        final int brXYZNNN = getAOBrightness(this.aoBrightnessXYZINN, this.aoBrightnessXYIN, this.aoBrightnessXZIN, blockBrightness);
        this.state.brightnessTopLeft = mixAOBrightness(brXYZNPP, brXYZNPN, brXYZNNN, brXYZNNP, this.state.renderMaxY * this.state.renderMaxZ, this.state.renderMaxY * (1.0 - this.state.renderMaxZ), (1.0 - this.state.renderMaxY) * (1.0 - this.state.renderMaxZ), (1.0 - this.state.renderMaxY) * this.state.renderMaxZ);
        this.state.brightnessBottomLeft = mixAOBrightness(brXYZNPP, brXYZNPN, brXYZNNN, brXYZNNP, this.state.renderMaxY * this.state.renderMinZ, this.state.renderMaxY * (1.0 - this.state.renderMinZ), (1.0 - this.state.renderMaxY) * (1.0 - this.state.renderMinZ), (1.0 - this.state.renderMaxY) * this.state.renderMinZ);
        this.state.brightnessBottomRight = mixAOBrightness(brXYZNPP, brXYZNPN, brXYZNNN, brXYZNNP, this.state.renderMinY * this.state.renderMinZ, this.state.renderMinY * (1.0 - this.state.renderMinZ), (1.0 - this.state.renderMinY) * (1.0 - this.state.renderMinZ), (1.0 - this.state.renderMinY) * this.state.renderMinZ);
        this.state.brightnessTopRight = mixAOBrightness(brXYZNPP, brXYZNPN, brXYZNNN, brXYZNNP, this.state.renderMinY * this.state.renderMaxZ, this.state.renderMinY * (1.0 - this.state.renderMaxZ), (1.0 - this.state.renderMinY) * (1.0 - this.state.renderMaxZ), (1.0 - this.state.renderMinY) * this.state.renderMaxZ);
        this.state.setColor(r * this.state.colorMultXNeg, g * this.state.colorMultXNeg, b * this.state.colorMultXNeg);
        this.state.scaleColor(this.state.colorTopLeft, aoTL);
        this.state.scaleColor(this.state.colorBottomLeft, aoBL);
        this.state.scaleColor(this.state.colorBottomRight, aoBR);
        this.state.scaleColor(this.state.colorTopRight, aoTR);
    }
    
    public void setupXPosAOPartial(final IBlockAccess blockAccess, final IBlockState blockState, final BlockPos pos, final float r, final float g, final float b) {
        this.state.brightness = 983055;
        final BlockPos posEast = pos.func_177974_f();
        final BlockPos posGrass = (this.state.renderMaxX >= 1.0) ? posEast : pos;
        final boolean blocksGrassXYNP = !blockAccess.func_180495_p(posGrass.func_177984_a()).func_185895_e();
        final boolean blocksGrassXYNN = !blockAccess.func_180495_p(posGrass.func_177977_b()).func_185895_e();
        final boolean blocksGrassXZNN = !blockAccess.func_180495_p(posGrass.func_177978_c()).func_185895_e();
        final boolean blocksGrassXZNP = !blockAccess.func_180495_p(posGrass.func_177968_d()).func_185895_e();
        if (this.state.renderMaxX < 1.0) {
            this.setupAOBrightnessXPos(blockAccess, blockState, pos, blocksGrassXYNP, blocksGrassXYNN, blocksGrassXZNN, blocksGrassXZNP);
        }
        this.setupAOBrightnessXNeg(blockAccess, blockState, posEast, blocksGrassXYNP, blocksGrassXYNN, blocksGrassXZNN, blocksGrassXZNP);
        final float xClamp = MathHelper.func_76131_a((float)this.state.renderMaxX, 0.0f, 1.0f);
        this.mixAOBrightnessLightValueX(xClamp, 1.0f - xClamp);
        int blockBrightness = blockState.func_185889_a(blockAccess, pos);
        if (this.state.renderMaxX >= 1.0 || !blockAccess.func_180495_p(posEast).func_185914_p()) {
            blockBrightness = blockState.func_185889_a(blockAccess, posEast);
        }
        final float aoOpposingBlock = blockAccess.func_180495_p(posEast).func_185892_j();
        final float aoXYZPNP = (this.aoLightValueScratchXYIN + this.aoLightValueScratchXYZINP + aoOpposingBlock + this.aoLightValueScratchXZIP) / 4.0f;
        final float aoXYZPNN = (this.aoLightValueScratchXYZINN + this.aoLightValueScratchXYIN + this.aoLightValueScratchXZIN + aoOpposingBlock) / 4.0f;
        final float aoXYZPPN = (this.aoLightValueScratchXZIN + aoOpposingBlock + this.aoLightValueScratchXYZIPN + this.aoLightValueScratchXYIP) / 4.0f;
        final float aoXYZPPP = (aoOpposingBlock + this.aoLightValueScratchXZIP + this.aoLightValueScratchXYIP + this.aoLightValueScratchXYZIPP) / 4.0f;
        final float aoTL = (float)(aoXYZPNP * (1.0 - this.state.renderMinY) * this.state.renderMaxZ + aoXYZPNN * (1.0 - this.state.renderMinY) * (1.0 - this.state.renderMaxZ) + aoXYZPPN * this.state.renderMinY * (1.0 - this.state.renderMaxZ) + aoXYZPPP * this.state.renderMinY * this.state.renderMaxZ);
        final float aoBL = (float)(aoXYZPNP * (1.0 - this.state.renderMinY) * this.state.renderMinZ + aoXYZPNN * (1.0 - this.state.renderMinY) * (1.0 - this.state.renderMinZ) + aoXYZPPN * this.state.renderMinY * (1.0 - this.state.renderMinZ) + aoXYZPPP * this.state.renderMinY * this.state.renderMinZ);
        final float aoBR = (float)(aoXYZPNP * (1.0 - this.state.renderMaxY) * this.state.renderMinZ + aoXYZPNN * (1.0 - this.state.renderMaxY) * (1.0 - this.state.renderMinZ) + aoXYZPPN * this.state.renderMaxY * (1.0 - this.state.renderMinZ) + aoXYZPPP * this.state.renderMaxY * this.state.renderMinZ);
        final float aoTR = (float)(aoXYZPNP * (1.0 - this.state.renderMaxY) * this.state.renderMaxZ + aoXYZPNN * (1.0 - this.state.renderMaxY) * (1.0 - this.state.renderMaxZ) + aoXYZPPN * this.state.renderMaxY * (1.0 - this.state.renderMaxZ) + aoXYZPPP * this.state.renderMaxY * this.state.renderMaxZ);
        final int brXYZPNP = getAOBrightness(this.aoBrightnessXYIN, this.aoBrightnessXYZINP, this.aoBrightnessXZIP, blockBrightness);
        final int brXYZPNN = getAOBrightness(this.aoBrightnessXZIP, this.aoBrightnessXYIP, this.aoBrightnessXYZIPP, blockBrightness);
        final int brXYZPPN = getAOBrightness(this.aoBrightnessXZIN, this.aoBrightnessXYZIPN, this.aoBrightnessXYIP, blockBrightness);
        final int brXYZPPP = getAOBrightness(this.aoBrightnessXYZINN, this.aoBrightnessXYIN, this.aoBrightnessXZIN, blockBrightness);
        this.state.brightnessTopLeft = mixAOBrightness(brXYZPNP, brXYZPPP, brXYZPPN, brXYZPNN, (1.0 - this.state.renderMinY) * this.state.renderMaxZ, (1.0 - this.state.renderMinY) * (1.0 - this.state.renderMaxZ), this.state.renderMinY * (1.0 - this.state.renderMaxZ), this.state.renderMinY * this.state.renderMaxZ);
        this.state.brightnessBottomLeft = mixAOBrightness(brXYZPNP, brXYZPPP, brXYZPPN, brXYZPNN, (1.0 - this.state.renderMinY) * this.state.renderMinZ, (1.0 - this.state.renderMinY) * (1.0 - this.state.renderMinZ), this.state.renderMinY * (1.0 - this.state.renderMinZ), this.state.renderMinY * this.state.renderMinZ);
        this.state.brightnessBottomRight = mixAOBrightness(brXYZPNP, brXYZPPP, brXYZPPN, brXYZPNN, (1.0 - this.state.renderMaxY) * this.state.renderMinZ, (1.0 - this.state.renderMaxY) * (1.0 - this.state.renderMinZ), this.state.renderMaxY * (1.0 - this.state.renderMinZ), this.state.renderMaxY * this.state.renderMinZ);
        this.state.brightnessTopRight = mixAOBrightness(brXYZPNP, brXYZPPP, brXYZPPN, brXYZPNN, (1.0 - this.state.renderMaxY) * this.state.renderMaxZ, (1.0 - this.state.renderMaxY) * (1.0 - this.state.renderMaxZ), this.state.renderMaxY * (1.0 - this.state.renderMaxZ), this.state.renderMaxY * this.state.renderMaxZ);
        this.state.setColor(r * this.state.colorMultXPos, g * this.state.colorMultXPos, b * this.state.colorMultXPos);
        this.state.scaleColor(this.state.colorTopLeft, aoTL);
        this.state.scaleColor(this.state.colorBottomLeft, aoBL);
        this.state.scaleColor(this.state.colorBottomRight, aoBR);
        this.state.scaleColor(this.state.colorTopRight, aoTR);
    }
    
    private void setupAOBrightnessYNeg(final IBlockAccess blockAccess, final IBlockState blockState, final BlockPos pos, final boolean bgXP, final boolean bgXN, final boolean bgZP, final boolean bgZN) {
        final BlockPos posWest = pos.func_177976_e();
        final BlockPos posNorth = pos.func_177978_c();
        final BlockPos posSouth = pos.func_177968_d();
        final BlockPos posEast = pos.func_177974_f();
        this.aoLightValueScratchXYNN = blockAccess.func_180495_p(posWest).func_185892_j();
        this.aoLightValueScratchYZNN = blockAccess.func_180495_p(posNorth).func_185892_j();
        this.aoLightValueScratchYZNP = blockAccess.func_180495_p(posSouth).func_185892_j();
        this.aoLightValueScratchXYPN = blockAccess.func_180495_p(posEast).func_185892_j();
        this.aoLightValueScratchXYZNNN = this.aoLightValueScratchXYNN;
        this.aoLightValueScratchXYZNNP = this.aoLightValueScratchXYNN;
        this.aoLightValueScratchXYZPNN = this.aoLightValueScratchXYPN;
        this.aoLightValueScratchXYZPNP = this.aoLightValueScratchXYPN;
        this.aoBrightnessXYNN = blockState.func_185889_a(blockAccess, posWest);
        this.aoBrightnessYZNN = blockState.func_185889_a(blockAccess, posNorth);
        this.aoBrightnessYZNP = blockState.func_185889_a(blockAccess, posSouth);
        this.aoBrightnessXYPN = blockState.func_185889_a(blockAccess, posEast);
        this.aoBrightnessXYZNNN = this.aoBrightnessXYNN;
        this.aoBrightnessXYZNNP = this.aoBrightnessXYNN;
        this.aoBrightnessXYZPNN = this.aoBrightnessXYPN;
        this.aoBrightnessXYZPNP = this.aoBrightnessXYPN;
        if (bgXN || bgZN) {
            final BlockPos posCorner = pos.func_177982_a(-1, 0, -1);
            this.aoLightValueScratchXYZNNN = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZNNN = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgXN || bgZP) {
            final BlockPos posCorner = pos.func_177982_a(-1, 0, 1);
            this.aoLightValueScratchXYZNNP = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZNNP = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgXP || bgZN) {
            final BlockPos posCorner = pos.func_177982_a(1, 0, -1);
            this.aoLightValueScratchXYZPNN = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZPNN = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgXP || bgZP) {
            final BlockPos posCorner = pos.func_177982_a(1, 0, 1);
            this.aoLightValueScratchXYZPNP = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZPNP = blockState.func_185889_a(blockAccess, posCorner);
        }
    }
    
    private void setupAOBrightnessYPos(final IBlockAccess blockAccess, final IBlockState blockState, final BlockPos pos, final boolean bgXP, final boolean bgXN, final boolean bgZP, final boolean bgZN) {
        final BlockPos posWest = pos.func_177976_e();
        final BlockPos posNorth = pos.func_177978_c();
        final BlockPos posSouth = pos.func_177968_d();
        final BlockPos posEast = pos.func_177974_f();
        this.aoLightValueScratchXYNP = blockAccess.func_180495_p(posWest).func_185892_j();
        this.aoLightValueScratchYZPN = blockAccess.func_180495_p(posNorth).func_185892_j();
        this.aoLightValueScratchYZPP = blockAccess.func_180495_p(posSouth).func_185892_j();
        this.aoLightValueScratchXYPP = blockAccess.func_180495_p(posEast).func_185892_j();
        this.aoLightValueScratchXYZNPN = this.aoLightValueScratchXYNP;
        this.aoLightValueScratchXYZNPP = this.aoLightValueScratchXYNP;
        this.aoLightValueScratchXYZPPN = this.aoLightValueScratchXYPP;
        this.aoLightValueScratchXYZPPP = this.aoLightValueScratchXYPP;
        this.aoBrightnessXYNP = blockState.func_185889_a(blockAccess, posWest);
        this.aoBrightnessYZPN = blockState.func_185889_a(blockAccess, posNorth);
        this.aoBrightnessYZPP = blockState.func_185889_a(blockAccess, posSouth);
        this.aoBrightnessXYPP = blockState.func_185889_a(blockAccess, posEast);
        this.aoBrightnessXYZNPN = this.aoBrightnessXYNP;
        this.aoBrightnessXYZNPP = this.aoBrightnessXYNP;
        this.aoBrightnessXYZPPN = this.aoBrightnessXYPP;
        this.aoBrightnessXYZPPP = this.aoBrightnessXYPP;
        if (bgXN || bgZN) {
            final BlockPos posCorner = pos.func_177982_a(-1, 0, -1);
            this.aoLightValueScratchXYZNPN = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZNPN = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgXN || bgZP) {
            final BlockPos posCorner = pos.func_177982_a(-1, 0, 1);
            this.aoLightValueScratchXYZNPP = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZNPP = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgXP || bgZN) {
            final BlockPos posCorner = pos.func_177982_a(1, 0, -1);
            this.aoLightValueScratchXYZPPN = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZPPN = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgXP || bgZP) {
            final BlockPos posCorner = pos.func_177982_a(1, 0, 1);
            this.aoLightValueScratchXYZPPP = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZPPP = blockState.func_185889_a(blockAccess, posCorner);
        }
    }
    
    private void setupAOBrightnessZNeg(final IBlockAccess blockAccess, final IBlockState blockState, final BlockPos pos, final boolean bgXP, final boolean bgXN, final boolean bgYP, final boolean bgYN) {
        final BlockPos posWest = pos.func_177976_e();
        final BlockPos posDown = pos.func_177977_b();
        final BlockPos posUp = pos.func_177984_a();
        final BlockPos posEast = pos.func_177974_f();
        this.aoLightValueScratchXZNN = blockAccess.func_180495_p(posWest).func_185892_j();
        this.aoLightValueScratchYZNN = blockAccess.func_180495_p(posDown).func_185892_j();
        this.aoLightValueScratchYZPN = blockAccess.func_180495_p(posUp).func_185892_j();
        this.aoLightValueScratchXZPN = blockAccess.func_180495_p(posEast).func_185892_j();
        this.aoLightValueScratchXYZNNN = this.aoLightValueScratchXZNN;
        this.aoLightValueScratchXYZNPN = this.aoLightValueScratchXZNN;
        this.aoLightValueScratchXYZPNN = this.aoLightValueScratchXZPN;
        this.aoLightValueScratchXYZPPN = this.aoLightValueScratchXZPN;
        this.aoBrightnessXZNN = blockState.func_185889_a(blockAccess, posWest);
        this.aoBrightnessYZNN = blockState.func_185889_a(blockAccess, posDown);
        this.aoBrightnessYZPN = blockState.func_185889_a(blockAccess, posUp);
        this.aoBrightnessXZPN = blockState.func_185889_a(blockAccess, posEast);
        this.aoBrightnessXYZNNN = this.aoBrightnessXZNN;
        this.aoBrightnessXYZNPN = this.aoBrightnessXZNN;
        this.aoBrightnessXYZPNN = this.aoBrightnessXZPN;
        this.aoBrightnessXYZPPN = this.aoBrightnessXZPN;
        if (bgXN || bgYN) {
            final BlockPos posCorner = pos.func_177982_a(-1, -1, 0);
            this.aoLightValueScratchXYZNNN = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZNNN = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgXN || bgYP) {
            final BlockPos posCorner = pos.func_177982_a(-1, 1, 0);
            this.aoLightValueScratchXYZNPN = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZNPN = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgXP || bgYN) {
            final BlockPos posCorner = pos.func_177982_a(1, -1, 0);
            this.aoLightValueScratchXYZPNN = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZPNN = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgXP || bgYP) {
            final BlockPos posCorner = pos.func_177982_a(1, 1, 0);
            this.aoLightValueScratchXYZPPN = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZPPN = blockState.func_185889_a(blockAccess, posCorner);
        }
    }
    
    private void setupAOBrightnessZPos(final IBlockAccess blockAccess, final IBlockState blockState, final BlockPos pos, final boolean bgXP, final boolean bgXN, final boolean bgYP, final boolean bgYN) {
        final BlockPos posWest = pos.func_177976_e();
        final BlockPos posDown = pos.func_177977_b();
        final BlockPos posUp = pos.func_177984_a();
        final BlockPos posEast = pos.func_177974_f();
        this.aoLightValueScratchXZNP = blockAccess.func_180495_p(posWest).func_185892_j();
        this.aoLightValueScratchXZPP = blockAccess.func_180495_p(posEast).func_185892_j();
        this.aoLightValueScratchYZNP = blockAccess.func_180495_p(posDown).func_185892_j();
        this.aoLightValueScratchYZPP = blockAccess.func_180495_p(posUp).func_185892_j();
        this.aoLightValueScratchXYZNNP = this.aoLightValueScratchXZNP;
        this.aoLightValueScratchXYZNPP = this.aoLightValueScratchXZNP;
        this.aoLightValueScratchXYZPNP = this.aoLightValueScratchXZPP;
        this.aoLightValueScratchXYZPPP = this.aoLightValueScratchXZPP;
        this.aoBrightnessXZNP = blockState.func_185889_a(blockAccess, posWest);
        this.aoBrightnessXZPP = blockState.func_185889_a(blockAccess, posEast);
        this.aoBrightnessYZNP = blockState.func_185889_a(blockAccess, posDown);
        this.aoBrightnessYZPP = blockState.func_185889_a(blockAccess, posUp);
        this.aoBrightnessXYZNNP = this.aoBrightnessXZNP;
        this.aoBrightnessXYZNPP = this.aoBrightnessXZNP;
        this.aoBrightnessXYZPNP = this.aoBrightnessXZPP;
        this.aoBrightnessXYZPPP = this.aoBrightnessXZPP;
        if (bgXN || bgYN) {
            final BlockPos posCorner = pos.func_177982_a(-1, -1, 0);
            this.aoLightValueScratchXYZNNP = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZNNP = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgXN || bgYP) {
            final BlockPos posCorner = pos.func_177982_a(-1, 1, 0);
            this.aoLightValueScratchXYZNPP = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZNPP = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgXP || bgYN) {
            final BlockPos posCorner = pos.func_177982_a(1, -1, 0);
            this.aoLightValueScratchXYZPNP = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZPNP = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgXP || bgYP) {
            final BlockPos posCorner = pos.func_177982_a(1, 1, 0);
            this.aoLightValueScratchXYZPPP = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZPPP = blockState.func_185889_a(blockAccess, posCorner);
        }
    }
    
    private void setupAOBrightnessXNeg(final IBlockAccess blockAccess, final IBlockState blockState, final BlockPos pos, final boolean bgYP, final boolean bgYN, final boolean bgZN, final boolean bgZP) {
        final BlockPos posDown = pos.func_177977_b();
        final BlockPos posNorth = pos.func_177978_c();
        final BlockPos posSouth = pos.func_177968_d();
        final BlockPos posUp = pos.func_177984_a();
        this.aoLightValueScratchXYNN = blockAccess.func_180495_p(posDown).func_185892_j();
        this.aoLightValueScratchXZNN = blockAccess.func_180495_p(posNorth).func_185892_j();
        this.aoLightValueScratchXZNP = blockAccess.func_180495_p(posSouth).func_185892_j();
        this.aoLightValueScratchXYNP = blockAccess.func_180495_p(posUp).func_185892_j();
        this.aoLightValueScratchXYZNNN = this.aoLightValueScratchXZNN;
        this.aoLightValueScratchXYZNNP = this.aoLightValueScratchXZNP;
        this.aoLightValueScratchXYZNPN = this.aoLightValueScratchXZNN;
        this.aoLightValueScratchXYZNPP = this.aoLightValueScratchXZNP;
        this.aoBrightnessXYNN = blockState.func_185889_a(blockAccess, posDown);
        this.aoBrightnessXZNN = blockState.func_185889_a(blockAccess, posNorth);
        this.aoBrightnessXZNP = blockState.func_185889_a(blockAccess, posSouth);
        this.aoBrightnessXYNP = blockState.func_185889_a(blockAccess, posUp);
        this.aoBrightnessXYZNNN = this.aoBrightnessXZNN;
        this.aoBrightnessXYZNNP = this.aoBrightnessXZNP;
        this.aoBrightnessXYZNPN = this.aoBrightnessXZNN;
        this.aoBrightnessXYZNPP = this.aoBrightnessXZNP;
        if (bgZN || bgYN) {
            final BlockPos posCorner = pos.func_177982_a(0, -1, -1);
            this.aoLightValueScratchXYZNNN = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZNNN = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgZP || bgYN) {
            final BlockPos posCorner = pos.func_177982_a(0, -1, 1);
            this.aoLightValueScratchXYZNNP = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZNNP = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgZN || bgYP) {
            final BlockPos posCorner = pos.func_177982_a(0, 1, -1);
            this.aoLightValueScratchXYZNPN = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZNPN = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgZP || bgYP) {
            final BlockPos posCorner = pos.func_177982_a(0, 1, 1);
            this.aoLightValueScratchXYZNPP = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZNPP = blockState.func_185889_a(blockAccess, posCorner);
        }
    }
    
    private void setupAOBrightnessXPos(final IBlockAccess blockAccess, final IBlockState blockState, final BlockPos pos, final boolean bgYP, final boolean bgYN, final boolean bgZN, final boolean bgZP) {
        final BlockPos posDown = pos.func_177977_b();
        final BlockPos posNorth = pos.func_177978_c();
        final BlockPos posSouth = pos.func_177968_d();
        final BlockPos posUp = pos.func_177984_a();
        this.aoLightValueScratchXYPN = blockAccess.func_180495_p(posDown).func_185892_j();
        this.aoLightValueScratchXZPN = blockAccess.func_180495_p(posNorth).func_185892_j();
        this.aoLightValueScratchXZPP = blockAccess.func_180495_p(posSouth).func_185892_j();
        this.aoLightValueScratchXYPP = blockAccess.func_180495_p(posUp).func_185892_j();
        this.aoLightValueScratchXYZPNN = this.aoLightValueScratchXZPN;
        this.aoLightValueScratchXYZPNP = this.aoLightValueScratchXZPP;
        this.aoLightValueScratchXYZPPN = this.aoLightValueScratchXZPN;
        this.aoLightValueScratchXYZPPP = this.aoLightValueScratchXZPP;
        this.aoBrightnessXYPN = blockState.func_185889_a(blockAccess, posDown);
        this.aoBrightnessXZPN = blockState.func_185889_a(blockAccess, posNorth);
        this.aoBrightnessXZPP = blockState.func_185889_a(blockAccess, posSouth);
        this.aoBrightnessXYPP = blockState.func_185889_a(blockAccess, posUp);
        this.aoBrightnessXYZPNN = this.aoBrightnessXZPN;
        this.aoBrightnessXYZPNP = this.aoBrightnessXZPP;
        this.aoBrightnessXYZPPN = this.aoBrightnessXZPN;
        this.aoBrightnessXYZPPP = this.aoBrightnessXZPP;
        if (bgYN || bgZN) {
            final BlockPos posCorner = pos.func_177982_a(0, -1, -1);
            this.aoLightValueScratchXYZPNN = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZPNN = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgYN || bgZP) {
            final BlockPos posCorner = pos.func_177982_a(0, -1, 1);
            this.aoLightValueScratchXYZPNP = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZPNP = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgYP || bgZN) {
            final BlockPos posCorner = pos.func_177982_a(0, 1, -1);
            this.aoLightValueScratchXYZPPN = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZPPN = blockState.func_185889_a(blockAccess, posCorner);
        }
        if (bgYP || bgZP) {
            final BlockPos posCorner = pos.func_177982_a(0, 1, 1);
            this.aoLightValueScratchXYZPPP = blockAccess.func_180495_p(posCorner).func_185892_j();
            this.aoBrightnessXYZPPP = blockState.func_185889_a(blockAccess, posCorner);
        }
    }
    
    private void mixAOBrightnessLightValueY(final float fMin, final float fMax) {
        if (fMin == 1.0f && fMax == 0.0f) {
            this.aoLightValueScratchXYNI = this.aoLightValueScratchXYNN;
            this.aoLightValueScratchYZIN = this.aoLightValueScratchYZNN;
            this.aoLightValueScratchYZIP = this.aoLightValueScratchYZNP;
            this.aoLightValueScratchXYPI = this.aoLightValueScratchXYPN;
            this.aoLightValueScratchXYZNIN = this.aoLightValueScratchXYZNNN;
            this.aoLightValueScratchXYZNIP = this.aoLightValueScratchXYZNNP;
            this.aoLightValueScratchXYZPIN = this.aoLightValueScratchXYZPNN;
            this.aoLightValueScratchXYZPIP = this.aoLightValueScratchXYZPNP;
            this.aoBrightnessXYNI = this.aoBrightnessXYNN;
            this.aoBrightnessYZIN = this.aoBrightnessYZNN;
            this.aoBrightnessYZIP = this.aoBrightnessYZNP;
            this.aoBrightnessXYPI = this.aoBrightnessXYPN;
            this.aoBrightnessXYZNIN = this.aoBrightnessXYZNNN;
            this.aoBrightnessXYZNIP = this.aoBrightnessXYZNNP;
            this.aoBrightnessXYZPIN = this.aoBrightnessXYZPNN;
            this.aoBrightnessXYZPIP = this.aoBrightnessXYZPNP;
        }
        else if (fMin == 0.0f && fMax == 1.0f) {
            this.aoLightValueScratchXYNI = this.aoLightValueScratchXYNP;
            this.aoLightValueScratchYZIN = this.aoLightValueScratchYZPN;
            this.aoLightValueScratchYZIP = this.aoLightValueScratchYZPP;
            this.aoLightValueScratchXYPI = this.aoLightValueScratchXYPP;
            this.aoLightValueScratchXYZNIN = this.aoLightValueScratchXYZNPN;
            this.aoLightValueScratchXYZNIP = this.aoLightValueScratchXYZNPP;
            this.aoLightValueScratchXYZPIN = this.aoLightValueScratchXYZPPN;
            this.aoLightValueScratchXYZPIP = this.aoLightValueScratchXYZPPP;
            this.aoBrightnessXYNI = this.aoBrightnessXYNP;
            this.aoBrightnessYZIN = this.aoBrightnessYZPN;
            this.aoBrightnessYZIP = this.aoBrightnessYZPP;
            this.aoBrightnessXYPI = this.aoBrightnessXYPP;
            this.aoBrightnessXYZNIN = this.aoBrightnessXYZNPN;
            this.aoBrightnessXYZNIP = this.aoBrightnessXYZNPP;
            this.aoBrightnessXYZPIN = this.aoBrightnessXYZPPN;
            this.aoBrightnessXYZPIP = this.aoBrightnessXYZPPP;
        }
        else {
            this.aoLightValueScratchXYNI = this.aoLightValueScratchXYNN * fMin + this.aoLightValueScratchXYNP * fMax;
            this.aoLightValueScratchYZIN = this.aoLightValueScratchYZNN * fMin + this.aoLightValueScratchYZPN * fMax;
            this.aoLightValueScratchYZIP = this.aoLightValueScratchYZNP * fMin + this.aoLightValueScratchYZPP * fMax;
            this.aoLightValueScratchXYPI = this.aoLightValueScratchXYPN * fMin + this.aoLightValueScratchXYPP * fMax;
            this.aoLightValueScratchXYZNIN = this.aoLightValueScratchXYZNNN * fMin + this.aoLightValueScratchXYZNPN * fMax;
            this.aoLightValueScratchXYZNIP = this.aoLightValueScratchXYZNNP * fMin + this.aoLightValueScratchXYZNPP * fMax;
            this.aoLightValueScratchXYZPIN = this.aoLightValueScratchXYZPNN * fMin + this.aoLightValueScratchXYZPPN * fMax;
            this.aoLightValueScratchXYZPIP = this.aoLightValueScratchXYZPNP * fMin + this.aoLightValueScratchXYZPPP * fMax;
            this.aoBrightnessXYNI = mixAOBrightness(this.aoBrightnessXYNN, this.aoBrightnessXYNP, fMin, fMax);
            this.aoBrightnessYZIN = mixAOBrightness(this.aoBrightnessYZNN, this.aoBrightnessYZPN, fMin, fMax);
            this.aoBrightnessYZIP = mixAOBrightness(this.aoBrightnessYZNP, this.aoBrightnessYZPP, fMin, fMax);
            this.aoBrightnessXYPI = mixAOBrightness(this.aoBrightnessXYPN, this.aoBrightnessXYPP, fMin, fMax);
            this.aoBrightnessXYZNIN = mixAOBrightness(this.aoBrightnessXYZNNN, this.aoBrightnessXYZNPN, fMin, fMax);
            this.aoBrightnessXYZNIP = mixAOBrightness(this.aoBrightnessXYZNNP, this.aoBrightnessXYZNPP, fMin, fMax);
            this.aoBrightnessXYZPIN = mixAOBrightness(this.aoBrightnessXYZPNN, this.aoBrightnessXYZPPN, fMin, fMax);
            this.aoBrightnessXYZPIP = mixAOBrightness(this.aoBrightnessXYZPNP, this.aoBrightnessXYZPPP, fMin, fMax);
        }
    }
    
    private void mixAOBrightnessLightValueZ(final float fMin, final float fMax) {
        if (fMin == 1.0f && fMax == 0.0f) {
            this.aoLightValueScratchXZNI = this.aoLightValueScratchXZNN;
            this.aoLightValueScratchYZNI = this.aoLightValueScratchYZNN;
            this.aoLightValueScratchYZPI = this.aoLightValueScratchYZPN;
            this.aoLightValueScratchXZPI = this.aoLightValueScratchXZPN;
            this.aoLightValueScratchXYZNNI = this.aoLightValueScratchXYZNNN;
            this.aoLightValueScratchXYZNPI = this.aoLightValueScratchXYZNPN;
            this.aoLightValueScratchXYZPNI = this.aoLightValueScratchXYZPNN;
            this.aoLightValueScratchXYZPPI = this.aoLightValueScratchXYZPPN;
            this.aoBrightnessXZNI = this.aoBrightnessXZNN;
            this.aoBrightnessYZNI = this.aoBrightnessYZNN;
            this.aoBrightnessYZPI = this.aoBrightnessYZPN;
            this.aoBrightnessXZPI = this.aoBrightnessXZPN;
            this.aoBrightnessXYZNNI = this.aoBrightnessXYZNNN;
            this.aoBrightnessXYZNPI = this.aoBrightnessXYZNPN;
            this.aoBrightnessXYZPNI = this.aoBrightnessXYZPNN;
            this.aoBrightnessXYZPPI = this.aoBrightnessXYZPPN;
        }
        else if (fMin == 0.0f && fMax == 1.0f) {
            this.aoLightValueScratchXZNI = this.aoLightValueScratchXZNP;
            this.aoLightValueScratchYZNI = this.aoLightValueScratchYZNP;
            this.aoLightValueScratchYZPI = this.aoLightValueScratchYZPP;
            this.aoLightValueScratchXZPI = this.aoLightValueScratchXZPP;
            this.aoLightValueScratchXYZNNI = this.aoLightValueScratchXYZNNP;
            this.aoLightValueScratchXYZNPI = this.aoLightValueScratchXYZNPP;
            this.aoLightValueScratchXYZPNI = this.aoLightValueScratchXYZPNP;
            this.aoLightValueScratchXYZPPI = this.aoLightValueScratchXYZPPP;
            this.aoBrightnessXZNI = this.aoBrightnessXZNP;
            this.aoBrightnessYZNI = this.aoBrightnessYZNP;
            this.aoBrightnessYZPI = this.aoBrightnessYZPP;
            this.aoBrightnessXZPI = this.aoBrightnessXZPP;
            this.aoBrightnessXYZNNI = this.aoBrightnessXYZNNP;
            this.aoBrightnessXYZNPI = this.aoBrightnessXYZNPP;
            this.aoBrightnessXYZPNI = this.aoBrightnessXYZPNP;
            this.aoBrightnessXYZPPI = this.aoBrightnessXYZPPP;
        }
        else {
            this.aoLightValueScratchXZNI = this.aoLightValueScratchXZNN * fMin + this.aoLightValueScratchXZNP * fMax;
            this.aoLightValueScratchYZNI = this.aoLightValueScratchYZNN * fMin + this.aoLightValueScratchYZNP * fMax;
            this.aoLightValueScratchYZPI = this.aoLightValueScratchYZPN * fMin + this.aoLightValueScratchYZPP * fMax;
            this.aoLightValueScratchXZPI = this.aoLightValueScratchXZPN * fMin + this.aoLightValueScratchXZPP * fMax;
            this.aoLightValueScratchXYZNNI = this.aoLightValueScratchXYZNNN * fMin + this.aoLightValueScratchXYZNNP * fMax;
            this.aoLightValueScratchXYZNPI = this.aoLightValueScratchXYZNPN * fMin + this.aoLightValueScratchXYZNPP * fMax;
            this.aoLightValueScratchXYZPNI = this.aoLightValueScratchXYZPNN * fMin + this.aoLightValueScratchXYZPNP * fMax;
            this.aoLightValueScratchXYZPPI = this.aoLightValueScratchXYZPPN * fMin + this.aoLightValueScratchXYZPPP * fMax;
            this.aoBrightnessXZNI = mixAOBrightness(this.aoBrightnessXZNN, this.aoBrightnessXZNP, fMin, fMax);
            this.aoBrightnessYZNI = mixAOBrightness(this.aoBrightnessYZNN, this.aoBrightnessYZNP, fMin, fMax);
            this.aoBrightnessYZPI = mixAOBrightness(this.aoBrightnessYZPN, this.aoBrightnessYZPP, fMin, fMax);
            this.aoBrightnessXZPI = mixAOBrightness(this.aoBrightnessXZPN, this.aoBrightnessXZPP, fMin, fMax);
            this.aoBrightnessXYZNNI = mixAOBrightness(this.aoBrightnessXYZNNN, this.aoBrightnessXYZNNP, fMin, fMax);
            this.aoBrightnessXYZNPI = mixAOBrightness(this.aoBrightnessXYZNPN, this.aoBrightnessXYZNPP, fMin, fMax);
            this.aoBrightnessXYZPNI = mixAOBrightness(this.aoBrightnessXYZPNN, this.aoBrightnessXYZPNP, fMin, fMax);
            this.aoBrightnessXYZPPI = mixAOBrightness(this.aoBrightnessXYZPPN, this.aoBrightnessXYZPPP, fMin, fMax);
        }
    }
    
    private void mixAOBrightnessLightValueX(final float fMin, final float fMax) {
        if (fMin == 1.0f && fMax == 0.0f) {
            this.aoLightValueScratchXYIN = this.aoLightValueScratchXYNN;
            this.aoLightValueScratchXZIN = this.aoLightValueScratchXZNN;
            this.aoLightValueScratchXZIP = this.aoLightValueScratchXZNP;
            this.aoLightValueScratchXYIP = this.aoLightValueScratchXYNP;
            this.aoLightValueScratchXYZINN = this.aoLightValueScratchXYZNNN;
            this.aoLightValueScratchXYZINP = this.aoLightValueScratchXYZNNP;
            this.aoLightValueScratchXYZIPN = this.aoLightValueScratchXYZNPN;
            this.aoLightValueScratchXYZIPP = this.aoLightValueScratchXYZNPP;
            this.aoBrightnessXYIN = this.aoBrightnessXYNN;
            this.aoBrightnessXZIN = this.aoBrightnessXZNN;
            this.aoBrightnessXZIP = this.aoBrightnessXZNP;
            this.aoBrightnessXYIP = this.aoBrightnessXYNP;
            this.aoBrightnessXYZINN = this.aoBrightnessXYZNNN;
            this.aoBrightnessXYZINP = this.aoBrightnessXYZNNP;
            this.aoBrightnessXYZIPN = this.aoBrightnessXYZNPN;
            this.aoBrightnessXYZIPP = this.aoBrightnessXYZNPP;
        }
        else if (fMin == 0.0f && fMax == 1.0f) {
            this.aoLightValueScratchXYIN = this.aoLightValueScratchXYPN;
            this.aoLightValueScratchXZIN = this.aoLightValueScratchXZPN;
            this.aoLightValueScratchXZIP = this.aoLightValueScratchXZPP;
            this.aoLightValueScratchXYIP = this.aoLightValueScratchXYPP;
            this.aoLightValueScratchXYZINN = this.aoLightValueScratchXYZPNN;
            this.aoLightValueScratchXYZINP = this.aoLightValueScratchXYZPNP;
            this.aoLightValueScratchXYZIPN = this.aoLightValueScratchXYZPPN;
            this.aoLightValueScratchXYZIPP = this.aoLightValueScratchXYZPPP;
            this.aoBrightnessXYIN = this.aoBrightnessXYPN;
            this.aoBrightnessXZIN = this.aoBrightnessXZPN;
            this.aoBrightnessXZIP = this.aoBrightnessXZPP;
            this.aoBrightnessXYIP = this.aoBrightnessXYPP;
            this.aoBrightnessXYZINN = this.aoBrightnessXYZPNN;
            this.aoBrightnessXYZINP = this.aoBrightnessXYZPNP;
            this.aoBrightnessXYZIPN = this.aoBrightnessXYZPPN;
            this.aoBrightnessXYZIPP = this.aoBrightnessXYZPPP;
        }
        else {
            this.aoLightValueScratchXYIN = this.aoLightValueScratchXYNN * fMin + this.aoLightValueScratchXYPN * fMax;
            this.aoLightValueScratchXZIN = this.aoLightValueScratchXZNN * fMin + this.aoLightValueScratchXZPN * fMax;
            this.aoLightValueScratchXZIP = this.aoLightValueScratchXZNP * fMin + this.aoLightValueScratchXZPP * fMax;
            this.aoLightValueScratchXYIP = this.aoLightValueScratchXYNP * fMin + this.aoLightValueScratchXYPP * fMax;
            this.aoLightValueScratchXYZINN = this.aoLightValueScratchXYZNNN * fMin + this.aoLightValueScratchXYZPNN * fMax;
            this.aoLightValueScratchXYZINP = this.aoLightValueScratchXYZNNP * fMin + this.aoLightValueScratchXYZPNP * fMax;
            this.aoLightValueScratchXYZIPN = this.aoLightValueScratchXYZNPN * fMin + this.aoLightValueScratchXYZPPN * fMax;
            this.aoLightValueScratchXYZIPP = this.aoLightValueScratchXYZNPP * fMin + this.aoLightValueScratchXYZPPP * fMax;
            this.aoBrightnessXYIN = mixAOBrightness(this.aoBrightnessXYNN, this.aoBrightnessXYPN, fMin, fMax);
            this.aoBrightnessXZIN = mixAOBrightness(this.aoBrightnessXZNN, this.aoBrightnessXZPN, fMin, fMax);
            this.aoBrightnessXZIP = mixAOBrightness(this.aoBrightnessXZNP, this.aoBrightnessXZPP, fMin, fMax);
            this.aoBrightnessXYIP = mixAOBrightness(this.aoBrightnessXYNP, this.aoBrightnessXYPP, fMin, fMax);
            this.aoBrightnessXYZINN = mixAOBrightness(this.aoBrightnessXYZNNN, this.aoBrightnessXYZPNN, fMin, fMax);
            this.aoBrightnessXYZINP = mixAOBrightness(this.aoBrightnessXYZNNP, this.aoBrightnessXYZPNP, fMin, fMax);
            this.aoBrightnessXYZIPN = mixAOBrightness(this.aoBrightnessXYZNPN, this.aoBrightnessXYZPPN, fMin, fMax);
            this.aoBrightnessXYZIPP = mixAOBrightness(this.aoBrightnessXYZNPP, this.aoBrightnessXYZPPP, fMin, fMax);
        }
    }
    
    public static int getAOBrightness(int com1, int com2, int com3, final int base) {
        if (com1 == 0) {
            com1 = base;
        }
        if (com2 == 0) {
            com2 = base;
        }
        if (com3 == 0) {
            com3 = base;
        }
        return com1 + com2 + com3 + base >> 2 & 0xFF00FF;
    }
    
    public static int mixAOBrightness(final int part1, final int part2, final int part3, final int part4, final double weight1, final double weight2, final double weight3, final double weight4) {
        final int brightSky = (int)((part1 >> 16 & 0xFF) * weight1 + (part2 >> 16 & 0xFF) * weight2 + (part3 >> 16 & 0xFF) * weight3 + (part4 >> 16 & 0xFF) * weight4) & 0xFF;
        final int brightBlk = (int)((part1 & 0xFF) * weight1 + (part2 & 0xFF) * weight2 + (part3 & 0xFF) * weight3 + (part4 & 0xFF) * weight4) & 0xFF;
        return brightSky << 16 | brightBlk;
    }
    
    public static int mixAOBrightness(final int brightTL, final int brightBL, final int brightBR, final int brightTR, final double lerpTB, final double lerpLR) {
        final double brightSkyL = (brightTL >> 16 & 0xFF) * (1.0 - lerpTB) + (brightBL >> 16 & 0xFF) * lerpTB;
        final double brightSkyR = (brightTR >> 16 & 0xFF) * (1.0 - lerpTB) + (brightBR >> 16 & 0xFF) * lerpTB;
        final int brightSky = (int)(brightSkyL * (1.0 - lerpLR) + brightSkyR * lerpLR) & 0xFF;
        final double brightBlkL = (brightTL & 0xFF) * (1.0 - lerpTB) + (brightBL & 0xFF) * lerpTB;
        final double brightBlkR = (brightTR & 0xFF) * (1.0 - lerpTB) + (brightBR & 0xFF) * lerpTB;
        final int brightBlk = (int)(brightBlkL * (1.0 - lerpLR) + brightBlkR * lerpLR) & 0xFF;
        return brightSky << 16 | brightBlk;
    }
    
    public static int mixAOBrightness(final int brightMin, final int brightMax, final float fMin, final float fMax) {
        if (brightMin == 0) {
            return 0;
        }
        if (brightMax == 0) {
            return 0;
        }
        final float brightSky = (brightMin >> 16 & 0xFF) * fMin + (brightMax >> 16 & 0xFF) * fMax;
        final float brightBlk = (brightMin & 0xFF) * fMin + (brightMax & 0xFF) * fMax;
        return ((int)brightSky & 0xFF) << 16 | ((int)brightBlk & 0xFF);
    }
}
