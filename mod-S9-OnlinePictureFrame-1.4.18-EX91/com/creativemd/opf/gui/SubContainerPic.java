// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.opf.gui;

import com.creativemd.opf.OPFrame;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import com.creativemd.opf.block.TileEntityPicFrame;
import com.creativemd.creativecore.common.gui.premade.SubContainerTileEntity;

public class SubContainerPic extends SubContainerTileEntity
{
    public TileEntityPicFrame frame;
    public Object tile;
    
    public SubContainerPic(final TileEntityPicFrame frame, final EntityPlayer player, final Object tile) {
        super(player, (TileEntity)frame);
        this.frame = frame;
        this.tile = tile;
    }
    
    public SubContainerPic(final TileEntityPicFrame frame, final EntityPlayer player) {
        this(frame, player, null);
    }
    
    public boolean shouldTick() {
        return false;
    }
    
    public void createControls() {
    }
    
    public void onPacketReceive(final NBTTagCompound nbt) {
        final int type = nbt.func_74762_e("type");
        if (type == 0) {
            final String url = nbt.func_74779_i("url");
            if (OPFrame.CONFIG.canUse(this.player, url)) {
                this.frame.url = url;
                this.frame.sizeX = (float)Math.min(OPFrame.CONFIG.sizeLimitation, nbt.func_74760_g("x"));
                this.frame.sizeY = (float)Math.min(OPFrame.CONFIG.sizeLimitation, nbt.func_74760_g("y"));
                this.frame.renderDistance = Math.min(OPFrame.CONFIG.maxRenderDistance, nbt.func_74762_e("render"));
                this.frame.posX = nbt.func_74771_c("posX");
                this.frame.posY = nbt.func_74771_c("posY");
                this.frame.rotation = nbt.func_74771_c("rotation");
                this.frame.visibleFrame = nbt.func_74767_n("visibleFrame");
                this.frame.flippedX = nbt.func_74767_n("flippedX");
                this.frame.flippedY = nbt.func_74767_n("flippedY");
                this.frame.rotationX = nbt.func_74760_g("rotX");
                this.frame.rotationY = nbt.func_74760_g("rotY");
                this.frame.transparency = nbt.func_74760_g("transparency");
                this.frame.brightness = nbt.func_74760_g("brightness");
            }
            this.frame.updateBlock();
        }
    }
}
