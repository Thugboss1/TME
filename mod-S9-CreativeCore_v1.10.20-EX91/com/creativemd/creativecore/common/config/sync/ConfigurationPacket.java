// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.sync;

import java.util.Iterator;
import com.creativemd.creativecore.common.config.gui.SubGuiClientSync;
import com.creativemd.creativecore.common.gui.container.SubGui;
import com.creativemd.creativecore.common.config.gui.SubGuiConfig;
import com.creativemd.creativecore.common.gui.mc.ContainerSub;
import com.creativemd.creativecore.common.config.holder.CreativeConfigRegistry;
import net.minecraft.entity.player.EntityPlayer;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.relauncher.Side;
import com.creativemd.creativecore.common.config.holder.ICreativeConfigHolder;
import com.google.gson.JsonObject;
import com.creativemd.creativecore.common.packet.CreativeCorePacket;

public class ConfigurationPacket extends CreativeCorePacket
{
    public String[] path;
    public JsonObject json;
    public boolean ignoreRestart;
    
    public ConfigurationPacket(final ICreativeConfigHolder holder, final boolean ignoreRestart) {
        this.path = holder.path();
        this.json = holder.save(false, ignoreRestart, Side.SERVER);
        this.ignoreRestart = ignoreRestart;
    }
    
    public ConfigurationPacket() {
    }
    
    @Override
    public void writeBytes(final ByteBuf buf) {
        CreativeCorePacket.writeString(buf, String.join(".", (CharSequence[])this.path));
        CreativeCorePacket.writeJson(buf, this.json);
        buf.writeBoolean(this.ignoreRestart);
    }
    
    @Override
    public void readBytes(final ByteBuf buf) {
        final String text = CreativeCorePacket.readString(buf);
        this.path = (text.isEmpty() ? new String[0] : text.split("."));
        this.json = CreativeCorePacket.readJson(buf);
        this.ignoreRestart = buf.readBoolean();
    }
    
    @Override
    public void executeClient(final EntityPlayer player) {
        final ICreativeConfigHolder holder = CreativeConfigRegistry.ROOT.followPath(this.path);
        if (holder != null) {
            holder.load(true, this.ignoreRestart, this.json, Side.SERVER);
        }
        updateGui(player);
    }
    
    @Override
    public void executeServer(final EntityPlayer player) {
    }
    
    public static void updateGui(final EntityPlayer player) {
        if (player != null && player.field_71070_bA instanceof ContainerSub && (((ContainerSub)player.field_71070_bA).gui.isOpen(SubGuiConfig.class) || ((ContainerSub)player.field_71070_bA).gui.isOpen(SubGuiClientSync.class))) {
            for (final SubGui layer : ((ContainerSub)player.field_71070_bA).gui.getLayers()) {
                if (layer instanceof SubGuiConfig) {
                    ((SubGuiConfig)layer).ROOT = new JsonObject();
                    ((SubGuiConfig)layer).loadHolder(((SubGuiConfig)layer).holder);
                }
                else {
                    if (!(layer instanceof SubGuiClientSync)) {
                        continue;
                    }
                    ((SubGuiClientSync)layer).tree.reload();
                    ((SubGuiClientSync)layer).load(((SubGuiClientSync)layer).currentView);
                }
            }
        }
    }
}
