// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.sync;

import com.creativemd.creativecore.CreativeCore;
import net.minecraftforge.fml.relauncher.Side;
import com.creativemd.creativecore.common.config.holder.CreativeConfigRegistry;
import net.minecraft.entity.player.EntityPlayer;
import io.netty.buffer.ByteBuf;
import com.creativemd.creativecore.common.config.holder.ICreativeConfigHolder;
import com.google.gson.JsonObject;
import com.creativemd.creativecore.common.packet.CreativeCorePacket;

public class ConfigurationChangePacket extends CreativeCorePacket
{
    public String[] path;
    public JsonObject json;
    
    public ConfigurationChangePacket(final ICreativeConfigHolder holder, final JsonObject json) {
        this.path = holder.path();
        this.json = json;
    }
    
    public ConfigurationChangePacket() {
    }
    
    @Override
    public void writeBytes(final ByteBuf buf) {
        CreativeCorePacket.writeString(buf, String.join(".", (CharSequence[])this.path));
        CreativeCorePacket.writeJson(buf, this.json);
    }
    
    @Override
    public void readBytes(final ByteBuf buf) {
        final String text = CreativeCorePacket.readString(buf);
        this.path = (text.isEmpty() ? new String[0] : text.split("."));
        this.json = CreativeCorePacket.readJson(buf);
    }
    
    @Override
    public void executeClient(final EntityPlayer player) {
    }
    
    @Override
    public void executeServer(final EntityPlayer player) {
        if (player.func_70003_b(2, "")) {
            CreativeConfigRegistry.ROOT.followPath(this.path).load(false, true, this.json, Side.SERVER);
            CreativeCore.configHandler.save(Side.SERVER);
            CreativeCore.configHandler.syncAll();
        }
    }
}
