// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.waila.part;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import appeng.core.localization.WailaText;
import appeng.parts.networking.PartDenseCableSmart;
import appeng.parts.networking.PartCableSmart;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import it.unimi.dsi.fastutil.objects.Object2ByteOpenHashMap;
import appeng.api.parts.IPart;
import it.unimi.dsi.fastutil.objects.Object2ByteMap;

public final class ChannelWailaDataProvider extends BasePartWailaDataProvider
{
    private static final String ID_USED_CHANNELS = "usedChannels";
    private final Object2ByteMap<IPart> cache;
    
    public ChannelWailaDataProvider() {
        this.cache = (Object2ByteMap<IPart>)new Object2ByteOpenHashMap();
    }
    
    @Override
    public List<String> getWailaBody(final IPart part, final List<String> currentToolTip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (part instanceof PartCableSmart || part instanceof PartDenseCableSmart) {
            final NBTTagCompound tag = accessor.getNBTData();
            final byte usedChannels = this.getUsedChannels(part, tag, this.cache);
            if (usedChannels >= 0) {
                final byte maxChannels = (byte)((part instanceof PartDenseCableSmart) ? 32 : 8);
                final String formattedToolTip = String.format(WailaText.Channels.getLocal(), usedChannels, maxChannels);
                currentToolTip.add(formattedToolTip);
            }
        }
        return currentToolTip;
    }
    
    private byte getUsedChannels(final IPart part, final NBTTagCompound tag, final Object2ByteMap<IPart> cache) {
        byte usedChannels;
        if (tag.func_74764_b("usedChannels")) {
            usedChannels = tag.func_74771_c("usedChannels");
            this.cache.put((Object)part, usedChannels);
        }
        else if (this.cache.containsKey((Object)part)) {
            usedChannels = (byte)this.cache.get((Object)part);
        }
        else {
            usedChannels = -1;
        }
        return usedChannels;
    }
    
    @Override
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final IPart part, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        if (part instanceof PartCableSmart || part instanceof PartDenseCableSmart) {
            final NBTTagCompound tempTag = new NBTTagCompound();
            part.writeToNBT(tempTag);
            if (tempTag.func_74764_b("usedChannels")) {
                final byte usedChannels = tempTag.func_74771_c("usedChannels");
                tag.func_74774_a("usedChannels", usedChannels);
            }
        }
        return tag;
    }
}
