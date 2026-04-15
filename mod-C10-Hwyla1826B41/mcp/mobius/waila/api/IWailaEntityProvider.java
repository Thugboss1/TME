// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api;

import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayerMP;
import javax.annotation.Nonnull;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;

public interface IWailaEntityProvider
{
    @Nullable
    default Entity getWailaOverride(final IWailaEntityAccessor accessor, final IWailaConfigHandler config) {
        return null;
    }
    
    @Nonnull
    default List<String> getWailaHead(final Entity entity, final List<String> currenttip, final IWailaEntityAccessor accessor, final IWailaConfigHandler config) {
        return currenttip;
    }
    
    @Nonnull
    default List<String> getWailaBody(final Entity entity, final List<String> currenttip, final IWailaEntityAccessor accessor, final IWailaConfigHandler config) {
        return currenttip;
    }
    
    @Nonnull
    default List<String> getWailaTail(final Entity entity, final List<String> currenttip, final IWailaEntityAccessor accessor, final IWailaConfigHandler config) {
        return currenttip;
    }
    
    @Nonnull
    default NBTTagCompound getNBTData(final EntityPlayerMP player, final Entity ent, final NBTTagCompound tag, final World world) {
        return tag;
    }
}
