// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.client;

import org.lwjgl.util.glu.GLU;
import net.minecraft.client.renderer.texture.TextureUtil;
import java.nio.ByteBuffer;
import pl.asie.foamfix.FoamFix;
import java.util.List;
import org.lwjgl.opengl.ARBCopyImage;
import org.lwjgl.opengl.GL11;
import pl.asie.foamfix.shared.FoamFixShared;
import pl.asie.foamfix.api.IFoamFixSprite;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class FastTextureAtlasSprite extends TextureAtlasSprite implements IFoamFixSprite
{
    private int textureId;
    private int mipLevels;
    
    public FastTextureAtlasSprite(final String p_i1282_1_) {
        super(p_i1282_1_);
        this.textureId = -1;
        this.mipLevels = 0;
    }
    
    public void func_94219_l() {
        if (FoamFixShared.config.clDisableTextureAnimations) {
            return;
        }
        ++this.field_110983_h;
        if (this.field_110983_h >= this.field_110982_k.func_110472_a(this.field_110973_g)) {
            final int i = this.field_110982_k.func_110468_c(this.field_110973_g);
            final int j = (this.field_110982_k.func_110473_c() == 0) ? this.field_110976_a.size() : this.field_110982_k.func_110473_c();
            this.field_110973_g = (this.field_110973_g + 1) % j;
            this.field_110983_h = 0;
            final int k = this.field_110982_k.func_110468_c(this.field_110973_g);
            if (i != k && k >= 0 && k < this.field_110976_a.size()) {
                if (this.textureId != -1) {
                    final int destTex = GL11.glGetInteger(32873);
                    checkGLError("updateAnimation | fastPath getPreviousTexture");
                    GL11.glBindTexture(3553, 0);
                    checkGLError("updateAnimation | fastPath unbindTex");
                    for (int mip = 0; mip <= this.mipLevels; ++mip) {
                        ARBCopyImage.glCopyImageSubData(this.textureId, 3553, mip, this.field_130223_c * k >> mip, 0, 0, destTex, 3553, mip, this.field_110975_c >> mip, this.field_110974_d >> mip, 0, this.field_130223_c >> mip, this.field_130224_d >> mip, 1);
                        checkGLError("updateAnimation | fastPath mip=" + mip);
                    }
                    GL11.glBindTexture(3553, destTex);
                    checkGLError("updateAnimation | fastPath rebindTex");
                }
                else {
                    final int[][] frameData = this.field_110976_a.get(k);
                    uploadTextureMaxMips(this.mipLevels, frameData, this.field_130223_c, this.field_130224_d, this.field_110975_c, this.field_110974_d, false, false, frameData.length > 1);
                    checkGLError("updateAnimation | slowPath");
                }
            }
        }
        else if (this.field_110982_k.func_177219_e()) {
            this.func_180599_n();
        }
    }
    
    private int interpolateColor(final double ratio, final int from, final int to) {
        return (int)(ratio * from + (1.0 - ratio) * to);
    }
    
    private boolean interpolateFrame(final int[] to, final int[] from1, final int[] from2, final double ratio) {
        if (from1.length == from2.length) {
            for (int i = 0; i < from1.length; ++i) {
                final int color1 = from1[i];
                final int color2 = from2[i];
                final int colorRed = this.interpolateColor(ratio, color1 >> 16 & 0xFF, color2 >> 16 & 0xFF);
                final int colorGreen = this.interpolateColor(ratio, color1 >> 8 & 0xFF, color2 >> 8 & 0xFF);
                final int colorBlue = this.interpolateColor(ratio, color1 & 0xFF, color2 & 0xFF);
                to[i] = ((color1 & 0xFF000000) | colorRed << 16 | colorGreen << 8 | colorBlue);
            }
            return true;
        }
        return false;
    }
    
    protected void func_180599_n() {
        final double ratio = 1.0 - this.field_110983_h / (double)this.field_110982_k.func_110472_a(this.field_110973_g);
        final int currentFrameIndex = this.field_110982_k.func_110468_c(this.field_110973_g);
        final int frameCount = (this.field_110982_k.func_110473_c() == 0) ? this.field_110976_a.size() : this.field_110982_k.func_110473_c();
        final int nextFrameIndex = this.field_110982_k.func_110468_c((this.field_110973_g + 1) % frameCount);
        if (currentFrameIndex != nextFrameIndex && nextFrameIndex >= 0 && nextFrameIndex < this.field_110976_a.size()) {
            final int[][] frame1 = this.field_110976_a.get(currentFrameIndex);
            final int[][] frame2 = this.field_110976_a.get(nextFrameIndex);
            if (this.field_176605_b == null || this.field_176605_b.length != this.mipLevels + 1) {
                this.field_176605_b = new int[this.mipLevels + 1][];
            }
            int mipLvl;
            for (mipLvl = 0; mipLvl <= this.mipLevels && mipLvl < frame1.length && mipLvl < frame2.length; ++mipLvl) {
                if (this.field_176605_b[mipLvl] == null) {
                    this.field_176605_b[mipLvl] = new int[frame1[mipLvl].length];
                }
                this.interpolateFrame(this.field_176605_b[mipLvl], frame1[mipLvl], frame2[mipLvl], ratio);
            }
            uploadTextureMaxMips(mipLvl, this.field_176605_b, this.field_130223_c, this.field_130224_d, this.field_110975_c, this.field_110974_d, false, false, this.field_176605_b.length > 1);
        }
    }
    
    public void func_110968_a(final List<int[][]> textureData) {
        if (this.textureId != -1) {
            GL11.glDeleteTextures(this.textureId);
            this.textureId = -1;
            checkGLError("setFramesTextureData | deleteTexture");
        }
        super.func_110968_a((List)textureData);
        if (textureData.size() > 1 && textureData.size() <= FoamFixShared.config.txCacheAnimationMaxFrames && FoamFix.shouldFasterAnimation) {
            this.textureId = GL11.glGenTextures();
            checkGLError("setFramesTextureData | createTexture");
            final int prevTex = GL11.glGetInteger(32873);
            checkGLError("setFramesTextureData | getPreviousTexture");
            GL11.glBindTexture(3553, this.textureId);
            checkGLError("setFramesTextureData | bindTexture");
            GL11.glTexParameteri(3553, 33085, this.mipLevels);
            checkGLError("setFramesTextureData | setTextureProperties[Mip Levels]");
            GL11.glTexParameterf(3553, 33082, 0.0f);
            checkGLError("setFramesTextureData | setTextureProperties[LOD Min]");
            GL11.glTexParameterf(3553, 33083, (float)this.mipLevels);
            checkGLError("setFramesTextureData | setTextureProperties[LOD Max]");
            GL11.glTexParameterf(3553, 34049, 0.0f);
            checkGLError("setFramesTextureData | setTextureProperties[LOD Bias]");
            for (int i = 0; i <= this.mipLevels; ++i) {
                GL11.glTexImage2D(3553, i, 6408, this.field_130223_c * this.field_110976_a.size() >> i, this.field_130224_d >> i, 0, 32993, 5121, (ByteBuffer)null);
                checkGLError("setFramesTextureData | createMip " + i);
            }
            for (int i = 0; i < this.field_110976_a.size(); ++i) {
                uploadTextureMaxMips(this.mipLevels, this.field_110976_a.get(i), this.field_130223_c, this.field_130224_d, this.field_130223_c * i, 0, false, false, this.mipLevels > 0);
                checkGLError("setFramesTextureData | uploadFrame " + i);
            }
            GL11.glBindTexture(3553, prevTex);
            checkGLError("setFramesTextureData | restoreTexture");
        }
    }
    
    private static void uploadTextureMaxMips(final int maxMips, final int[][] data, final int width, final int height, final int originX, final int originY, final boolean linearFiltering, final boolean clamped, final boolean mipFiltering) {
        for (int mips = (maxMips >= 0) ? Math.min(maxMips, data.length - 1) : (data.length - 1), mip = 0; mip <= mips; ++mip) {
            if (width >> mip > 0 & height >> mip > 0) {
                TextureUtil.func_147947_a(mip, data[mip], width >> mip, height >> mip, originX >> mip, originY >> mip, linearFiltering, clamped, mipFiltering);
                checkGLError("uploadTextureMaxMips mip=" + mip);
            }
        }
    }
    
    private static void checkGLError(final String desc) {
        for (int error = GL11.glGetError(); error != 0; error = GL11.glGetError()) {
            final String errorString = GLU.gluErrorString(error);
            FoamFix.logger.error("GL Error: " + errorString + "(" + error + ") @ " + desc);
        }
    }
    
    public void func_130103_l() {
        super.func_130103_l();
        if (this.textureId != -1) {
            GL11.glDeleteTextures(this.textureId);
            this.textureId = -1;
        }
    }
    
    public void func_147963_d(final int p_147963_1_) {
        this.mipLevels = ((FoamFixShared.config.txMaxAnimationMipLevel >= 0) ? Math.min(FoamFixShared.config.txMaxAnimationMipLevel, p_147963_1_) : p_147963_1_);
        super.func_147963_d(p_147963_1_);
    }
    
    public boolean isStoredOnGPU() {
        return this.textureId != -1 || !this.func_130098_m();
    }
}
