// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.addons.capability;

import net.minecraft.nbt.NBTBase;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import mcp.mobius.waila.api.ITaggedList;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaDataProvider;

public class HUDHandlerEnergy implements IWailaDataProvider
{
    static final IWailaDataProvider INSTANCE;
    
    @Nonnull
    @Override
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (!config.getConfig("capability.energyinfo") || accessor.getTileEntity() == null) {
            return currenttip;
        }
        if (accessor.getNBTData().func_74764_b("forgeEnergy")) {
            final NBTTagCompound energyTag = accessor.getNBTData().func_74775_l("forgeEnergy");
            final int stored = energyTag.func_74762_e("stored");
            final int capacity = energyTag.func_74762_e("capacity");
            ((ITaggedList)currenttip).add(String.format("%d / %d FE", stored, capacity), "IEnergyStorage");
            return currenttip;
        }
        return currenttip;
    }
    
    @Nonnull
    @Override
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        if (te != null && te.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
            final IEnergyStorage energyStorage = (IEnergyStorage)te.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            final NBTTagCompound energyTag = new NBTTagCompound();
            energyTag.func_74768_a("capacity", energyStorage.getMaxEnergyStored());
            energyTag.func_74768_a("stored", energyStorage.getEnergyStored());
            tag.func_74782_a("forgeEnergy", (NBTBase)energyTag);
        }
        return tag;
    }
    
    static {
        INSTANCE = new HUDHandlerEnergy();
    }
}
