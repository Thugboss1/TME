// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.opf.block;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import com.creativemd.creativecore.common.utils.math.box.AlignedBox;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.common.FMLCommonHandler;
import com.creativemd.opf.client.PictureTexture;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.opf.client.DownloadThread;
import net.minecraft.util.ITickable;
import com.creativemd.creativecore.common.tileentity.TileEntityCreative;

public class TileEntityPicFrame extends TileEntityCreative implements ITickable
{
    @SideOnly(Side.CLIENT)
    public DownloadThread downloader;
    @SideOnly(Side.CLIENT)
    public PictureTexture texture;
    @SideOnly(Side.CLIENT)
    public boolean failed;
    @SideOnly(Side.CLIENT)
    public String error;
    public int renderDistance;
    public String url;
    public float sizeX;
    public float sizeY;
    public boolean flippedX;
    public boolean flippedY;
    public float rotationX;
    public float rotationY;
    public byte rotation;
    public byte posX;
    public byte posY;
    public boolean visibleFrame;
    public float transparency;
    public float brightness;
    
    public TileEntityPicFrame() {
        this.renderDistance = 512;
        this.url = "";
        this.sizeX = 1.0f;
        this.sizeY = 1.0f;
        this.rotation = 0;
        this.posX = 0;
        this.posY = 0;
        this.visibleFrame = true;
        this.transparency = 1.0f;
        this.brightness = 1.0f;
        if (FMLCommonHandler.instance().getSide().isClient()) {
            this.initClient();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void initClient() {
        this.texture = null;
        this.failed = false;
        this.error = null;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean shouldLoadTexture() {
        return !this.isTextureLoaded() && !this.failed;
    }
    
    @SideOnly(Side.CLIENT)
    public void loadTexture() {
        if (this.shouldLoadTexture()) {
            if (this.downloader == null && DownloadThread.activeDownloads < 5) {
                final PictureTexture loadedTexture = DownloadThread.loadedImages.get(this.url);
                if (loadedTexture == null) {
                    synchronized (DownloadThread.LOCK) {
                        if (!DownloadThread.loadingImages.contains(this.url)) {
                            this.downloader = new DownloadThread(this.url);
                            return;
                        }
                    }
                }
                else {
                    this.texture = loadedTexture;
                }
            }
            if (this.downloader != null && this.downloader.hasFinished()) {
                if (this.downloader.hasFailed()) {
                    this.failed = true;
                    this.error = this.downloader.getError();
                    DownloadThread.LOGGER.error("Could not load image of " + this.field_174879_c + " " + this.error);
                }
                else {
                    this.texture = DownloadThread.loadImage(this.downloader);
                }
                this.downloader = null;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean isTextureLoaded() {
        return this.texture != null;
    }
    
    @SideOnly(Side.CLIENT)
    public double func_145833_n() {
        return Math.pow(this.renderDistance, 2.0);
    }
    
    public static AxisAlignedBB getBoundingBox(final TileEntityPicFrame frame, final int meta) {
        AlignedBox cube = new AlignedBox(0.0f, 0.0f, 0.0f, 0.05f, 1.0f, 1.0f);
        float sizeX = frame.sizeX;
        if (sizeX == 0.0f) {
            sizeX = 1.0f;
        }
        float sizeY = frame.sizeY;
        if (sizeY == 0.0f) {
            sizeY = 1.0f;
        }
        double offsetX = 0.0;
        double offsetY = 0.0;
        switch (frame.rotation) {
            case 1: {
                sizeX = frame.sizeY;
                sizeY = -frame.sizeX;
                if (frame.posY == 0) {
                    ++offsetY;
                    break;
                }
                if (frame.posY == 2) {
                    --offsetY;
                    break;
                }
                break;
            }
            case 2: {
                sizeX = -frame.sizeX;
                sizeY = -frame.sizeY;
                if (frame.posX == 0) {
                    ++offsetX;
                }
                else if (frame.posX == 2) {
                    --offsetX;
                }
                if (frame.posY == 0) {
                    ++offsetY;
                    break;
                }
                if (frame.posY == 2) {
                    --offsetY;
                    break;
                }
                break;
            }
            case 3: {
                sizeX = -frame.sizeY;
                sizeY = frame.sizeX;
                if (frame.posX == 0) {
                    ++offsetX;
                    break;
                }
                if (frame.posX == 2) {
                    --offsetX;
                    break;
                }
                break;
            }
        }
        if (frame.posX == 1) {
            offsetX += (-sizeX + 1.0f) / 2.0;
        }
        else if (frame.posX == 2) {
            offsetX += -sizeX + 1.0f;
        }
        if (frame.posY == 1) {
            offsetY += (-sizeY + 1.0f) / 2.0;
        }
        else if (frame.posY == 2) {
            offsetY += -sizeY + 1.0f;
        }
        final EnumFacing direction = EnumFacing.func_82600_a(meta);
        if (direction == EnumFacing.UP) {
            final AlignedBox alignedBox = cube;
            alignedBox.minZ -= sizeX - 1.0f;
            final AlignedBox alignedBox2 = cube;
            alignedBox2.minY -= sizeY - 1.0f;
            final AlignedBox alignedBox3 = cube;
            alignedBox3.minZ -= (float)offsetX;
            final AlignedBox alignedBox4 = cube;
            alignedBox4.maxZ -= (float)offsetX;
            final AlignedBox alignedBox5 = cube;
            alignedBox5.minY -= (float)offsetY;
            final AlignedBox alignedBox6 = cube;
            alignedBox6.maxY -= (float)offsetY;
        }
        else {
            final AlignedBox alignedBox7 = cube;
            alignedBox7.maxZ += sizeX - 1.0f;
            final AlignedBox alignedBox8 = cube;
            alignedBox8.maxY += sizeY - 1.0f;
            final AlignedBox alignedBox9 = cube;
            alignedBox9.minZ += (float)offsetX;
            final AlignedBox alignedBox10 = cube;
            alignedBox10.maxZ += (float)offsetX;
            final AlignedBox alignedBox11 = cube;
            alignedBox11.minY += (float)offsetY;
            final AlignedBox alignedBox12 = cube;
            alignedBox12.maxY += (float)offsetY;
        }
        cube = new AlignedBox(Math.min(cube.minX, cube.maxX), Math.min(cube.minY, cube.maxY), Math.min(cube.minZ, cube.maxZ), Math.max(cube.minX, cube.maxX), Math.max(cube.minY, cube.maxY), Math.max(cube.minZ, cube.maxZ));
        return BlockPicFrame.rotateCube(cube, direction).getBB();
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return getBoundingBox(this, this.func_145832_p()).func_186670_a(this.field_174879_c);
    }
    
    public NBTTagCompound func_189515_b(NBTTagCompound nbt) {
        nbt = super.func_189515_b(nbt);
        nbt.func_74778_a("url", this.url);
        nbt.func_74776_a("sizeX", this.sizeX);
        nbt.func_74776_a("sizeY", this.sizeY);
        nbt.func_74768_a("render", this.renderDistance);
        nbt.func_74774_a("offsetX", this.posX);
        nbt.func_74774_a("offsetY", this.posY);
        nbt.func_74774_a("rotation", this.rotation);
        nbt.func_74757_a("visibleFrame", this.visibleFrame);
        nbt.func_74757_a("flippedX", this.flippedX);
        nbt.func_74757_a("flippedY", this.flippedY);
        nbt.func_74776_a("rotX", this.rotationX);
        nbt.func_74776_a("rotY", this.rotationY);
        nbt.func_74776_a("transparency", this.transparency);
        nbt.func_74776_a("brightness", this.brightness);
        return nbt;
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.url = nbt.func_74779_i("url");
        this.sizeX = nbt.func_74760_g("sizeX");
        this.sizeY = nbt.func_74760_g("sizeY");
        this.renderDistance = nbt.func_74762_e("render");
        this.posX = nbt.func_74771_c("offsetX");
        this.posY = nbt.func_74771_c("offsetY");
        this.rotation = nbt.func_74771_c("rotation");
        this.visibleFrame = nbt.func_74767_n("visibleFrame");
        this.flippedX = nbt.func_74767_n("flippedX");
        this.flippedY = nbt.func_74767_n("flippedY");
        this.rotationX = nbt.func_74760_g("rotX");
        this.rotationY = nbt.func_74760_g("rotY");
        if (nbt.func_74764_b("transparency")) {
            this.transparency = nbt.func_74760_g("transparency");
        }
        else {
            this.transparency = 1.0f;
        }
        if (nbt.func_74764_b("brightness")) {
            this.brightness = nbt.func_74760_g("brightness");
        }
        else {
            this.brightness = 1.0f;
        }
    }
    
    public void getDescriptionNBT(final NBTTagCompound nbt) {
        super.getDescriptionNBT(nbt);
        nbt.func_74778_a("url", this.url);
        nbt.func_74776_a("sizeX", this.sizeX);
        nbt.func_74776_a("sizeY", this.sizeY);
        nbt.func_74768_a("render", this.renderDistance);
        nbt.func_74774_a("offsetX", this.posX);
        nbt.func_74774_a("offsetY", this.posY);
        nbt.func_74774_a("rotation", this.rotation);
        nbt.func_74757_a("visibleFrame", this.visibleFrame);
        nbt.func_74757_a("flippedX", this.flippedX);
        nbt.func_74757_a("flippedY", this.flippedY);
        nbt.func_74776_a("rotX", this.rotationX);
        nbt.func_74776_a("rotY", this.rotationY);
        nbt.func_74776_a("transparency", this.transparency);
        nbt.func_74776_a("brightness", this.brightness);
    }
    
    @SideOnly(Side.CLIENT)
    public void receiveUpdatePacket(final NBTTagCompound nbt) {
        super.receiveUpdatePacket(nbt);
        this.url = nbt.func_74779_i("url");
        this.sizeX = nbt.func_74760_g("sizeX");
        this.sizeY = nbt.func_74760_g("sizeY");
        this.renderDistance = nbt.func_74762_e("render");
        this.posX = nbt.func_74771_c("offsetX");
        this.posY = nbt.func_74771_c("offsetY");
        this.rotation = nbt.func_74771_c("rotation");
        this.visibleFrame = nbt.func_74767_n("visibleFrame");
        this.flippedX = nbt.func_74767_n("flippedX");
        this.flippedY = nbt.func_74767_n("flippedY");
        this.rotationX = nbt.func_74760_g("rotX");
        this.rotationY = nbt.func_74760_g("rotY");
        this.transparency = nbt.func_74760_g("transparency");
        this.brightness = nbt.func_74760_g("brightness");
        this.initClient();
        this.updateRender();
    }
    
    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            this.tickTexture();
        }
    }
    
    private void tickTexture() {
        if (this.texture != null) {
            this.texture.tick();
        }
    }
}
