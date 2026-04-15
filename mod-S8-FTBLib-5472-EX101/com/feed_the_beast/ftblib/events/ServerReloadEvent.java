// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events;

import java.util.Collections;
import com.feed_the_beast.ftblib.lib.data.Universe;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.EnumReloadType;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftblib.events.universe.UniverseEvent;

public class ServerReloadEvent extends UniverseEvent
{
    public static final ResourceLocation ALL;
    private final ICommandSender sender;
    private final EnumReloadType type;
    private final ResourceLocation reloadId;
    private final Collection<ResourceLocation> failed;
    private boolean clientReloadRequired;
    private final Collection<EntityPlayerMP> onlinePlayers;
    
    public ServerReloadEvent(final Universe u, final ICommandSender c, final EnumReloadType t, final ResourceLocation id, final Collection<ResourceLocation> f) {
        super(u);
        this.sender = c;
        this.type = t;
        this.reloadId = id;
        this.failed = f;
        this.clientReloadRequired = false;
        this.onlinePlayers = (Collection<EntityPlayerMP>)((u.server.func_184103_al() != null) ? u.server.func_184103_al().func_181057_v() : Collections.emptyList());
    }
    
    public ICommandSender getSender() {
        return this.sender;
    }
    
    public EnumReloadType getType() {
        return this.type;
    }
    
    public void setClientReloadRequired() {
        this.clientReloadRequired = true;
    }
    
    public boolean isClientReloadRequired() {
        return this.clientReloadRequired;
    }
    
    public Collection<EntityPlayerMP> getOnlinePlayers() {
        return this.onlinePlayers;
    }
    
    public boolean reload(final ResourceLocation id) {
        final String ridd = this.reloadId.func_110624_b();
        final String ridp = this.reloadId.func_110623_a();
        return ridd.equals("*") || (ridd.equals(this.reloadId.func_110624_b()) && (ridp.equals("*") || ridp.equals(id.func_110623_a())));
    }
    
    public void failedToReload(final ResourceLocation id) {
        this.failed.add(id);
    }
    
    static {
        ALL = new ResourceLocation("*:*");
    }
}
