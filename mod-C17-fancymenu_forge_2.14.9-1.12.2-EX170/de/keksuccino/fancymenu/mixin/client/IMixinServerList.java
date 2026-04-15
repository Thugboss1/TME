// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.mixin.client;

import org.spongepowered.asm.mixin.gen.Accessor;
import net.minecraft.client.multiplayer.ServerData;
import java.util.List;
import net.minecraft.client.multiplayer.ServerList;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ ServerList.class })
public interface IMixinServerList
{
    @Accessor("servers")
    List<ServerData> getServersFancyMenu();
}
