// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.proxy;

import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.world.World;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.client.utils.IRenderHelper;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.client.HCClientOptions;
import com.zeitheron.hammercore.utils.ILoadable;

public class RenderProxy_Common implements ILoadable
{
    public void construct() {
    }
    
    public void loadComplete() {
    }
    
    public void cl_loadOpts(final HCClientOptions opts, final NBTTagCompound nbt) {
    }
    
    public void cl_saveOpts(final HCClientOptions opts, final NBTTagCompound nbt) {
    }
    
    public IRenderHelper getRenderHelper() {
        return null;
    }
    
    public EntityPlayer getClientPlayer() {
        return null;
    }
    
    public void sendNoSpamMessages(final ITextComponent[] messages) {
    }
    
    public World getWorld(final PacketContext context, final int dim) {
        if (context == null) {
            return (World)FMLCommonHandler.instance().getMinecraftServerInstance().func_71218_a(dim);
        }
        if (context.server != null) {
            return (World)context.server.func_71218_a(dim);
        }
        return null;
    }
    
    public World getWorld(final PacketContext context) {
        return this.getWorld(context, 0);
    }
    
    public double getBlockReachDistance_client() {
        return 0.0;
    }
    
    public void bindTexture(final ResourceLocation texture) {
    }
    
    public void noModel(final Block blk) {
    }
}
