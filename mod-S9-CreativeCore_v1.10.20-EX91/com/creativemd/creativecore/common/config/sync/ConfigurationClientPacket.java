// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.sync;

import net.minecraftforge.fml.relauncher.Side;
import com.creativemd.creativecore.CreativeCore;
import com.creativemd.creativecore.common.packet.PacketHandler;
import net.minecraft.entity.player.EntityPlayer;
import com.creativemd.creativecore.common.config.holder.CreativeConfigRegistry;
import io.netty.buffer.ByteBuf;
import java.util.Iterator;
import com.creativemd.creativecore.common.config.event.ConfigEventHandler;
import java.util.ArrayList;
import com.creativemd.creativecore.common.config.holder.ConfigKey;
import com.creativemd.creativecore.common.utils.type.CheckTree;
import com.creativemd.creativecore.common.config.holder.ICreativeConfigHolder;
import java.util.List;
import com.creativemd.creativecore.common.packet.CreativeCorePacket;

public class ConfigurationClientPacket extends CreativeCorePacket
{
    public String[] path;
    public List<String> enabled;
    
    public ConfigurationClientPacket(final ICreativeConfigHolder holder, final CheckTree<ConfigKey> tree) {
        this.path = holder.path();
        this.enabled = this.buildClientFieldList(tree.root, new ArrayList<String>());
    }
    
    public ConfigurationClientPacket(final ICreativeConfigHolder holder) {
        this.path = holder.path();
        this.enabled = ConfigEventHandler.loadClientFieldList(holder);
    }
    
    public List<String> buildClientFieldList(final CheckTree.CheckTreeEntry entry, final List<String> list) {
        if (entry.isEnabled() && entry.content != null) {
            String path;
            if (entry.parent != null && entry.parent.content != null) {
                path = String.join(".", (CharSequence[])((ICreativeConfigHolder)((ConfigKey)entry.parent.content).get()).path()) + ".";
            }
            else {
                path = "";
            }
            list.add(path + ((ConfigKey)entry.content).name);
            return list;
        }
        if (entry.children != null) {
            for (final CheckTree.CheckTreeEntry child : entry.children) {
                this.buildClientFieldList(child, list);
            }
        }
        return list;
    }
    
    public ConfigurationClientPacket() {
    }
    
    @Override
    public void writeBytes(final ByteBuf buf) {
        CreativeCorePacket.writeString(buf, String.join(".", (CharSequence[])this.path));
        buf.writeInt(this.enabled.size());
        for (int i = 0; i < this.enabled.size(); ++i) {
            CreativeCorePacket.writeString(buf, this.enabled.get(i));
        }
    }
    
    @Override
    public void readBytes(final ByteBuf buf) {
        final String text = CreativeCorePacket.readString(buf);
        this.path = (text.isEmpty() ? new String[0] : text.split("."));
        final int size = buf.readInt();
        this.enabled = new ArrayList<String>(size);
        for (int i = 0; i < size; ++i) {
            this.enabled.add(CreativeCorePacket.readString(buf));
        }
    }
    
    public ICreativeConfigHolder execute() {
        final ICreativeConfigHolder holder = CreativeConfigRegistry.ROOT.followPath(this.path);
        if (holder != null) {
            ConfigEventHandler.saveClientFieldList(holder, this.enabled);
        }
        return holder;
    }
    
    @Override
    public void executeClient(final EntityPlayer player) {
        this.execute();
        ConfigurationPacket.updateGui(player);
    }
    
    @Override
    public void executeServer(final EntityPlayer player) {
        PacketHandler.sendPacketToAllPlayers(new ConfigurationClientPacket(this.execute()));
        CreativeCore.configHandler.saveClientFields();
        CreativeCore.configHandler.save(Side.SERVER);
    }
}
