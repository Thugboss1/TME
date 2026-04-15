// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.compat.hwyla.provider;

import arcaratus.bloodarsenal.tile.TileBloodCapacitor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import javax.annotation.Nonnull;
import WayofTime.bloodmagic.util.helper.TextHelper;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaDataProvider;

public class DataProviderBloodCapacitor implements IWailaDataProvider
{
    public static final IWailaDataProvider INSTANCE;
    
    @Nonnull
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (!config.getConfig("bloodarsenal.blood_capacitor") && !config.getConfig("capability.energyinfo")) {
            return currenttip;
        }
        currenttip.add(TextHelper.localizeEffect("tooltip.bloodarsenal.energy", new Object[] { accessor.getNBTData().func_74762_e("Energy") }));
        return currenttip;
    }
    
    @Nonnull
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        final TileBloodCapacitor capacitor = (TileBloodCapacitor)te;
        tag.func_74768_a("Energy", capacitor.getEnergyStored());
        return tag;
    }
    
    static {
        INSTANCE = (IWailaDataProvider)new DataProviderBloodCapacitor();
    }
}
