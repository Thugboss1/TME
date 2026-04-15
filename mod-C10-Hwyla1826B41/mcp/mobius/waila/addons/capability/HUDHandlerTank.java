// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.addons.capability;

import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayerMP;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.text.translation.I18n;
import mcp.mobius.waila.api.ITaggedList;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaDataProvider;

public class HUDHandlerTank implements IWailaDataProvider
{
    static final IWailaDataProvider INSTANCE;
    
    @Nonnull
    @Override
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (!config.getConfig("capability.tankinfo")) {
            return currenttip;
        }
        final TileEntity tile = accessor.getTileEntity();
        if (tile == null || !tile.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null)) {
            return currenttip;
        }
        final NBTTagList tanks = accessor.getNBTData().func_150295_c("tankInfo", 10);
        int fluidCount = 0;
        for (int i = 0; i < tanks.func_74745_c(); ++i) {
            final NBTTagCompound tankInfo = tanks.func_150305_b(i);
            final FluidStack contents = FluidStack.loadFluidStackFromNBT(tankInfo.func_74775_l("fluid"));
            final int capacity = tankInfo.func_74762_e("capacity");
            if (fluidCount <= 5) {
                ((ITaggedList)currenttip).add(String.format("%s: %d / %d mB", contents.getLocalizedName(), contents.amount, capacity), "IFluidHandler");
                ++fluidCount;
            }
            else {
                ((ITaggedList)currenttip).add(I18n.func_74838_a("hud.msg.toomuch"), "IFluidHandler");
            }
        }
        return currenttip;
    }
    
    @Nonnull
    @Override
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        if (te != null && te.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null)) {
            final NBTTagList tanks = new NBTTagList();
            final IFluidHandler fluidHandler = (IFluidHandler)te.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null);
            for (final IFluidTankProperties property : fluidHandler.getTankProperties()) {
                if (property.getContents() != null) {
                    final NBTTagCompound tankInfo = new NBTTagCompound();
                    tankInfo.func_74782_a("fluid", (NBTBase)property.getContents().writeToNBT(new NBTTagCompound()));
                    tankInfo.func_74768_a("capacity", property.getCapacity());
                    tanks.func_74742_a((NBTBase)tankInfo);
                }
            }
            tag.func_74782_a("tankInfo", (NBTBase)tanks);
        }
        return tag;
    }
    
    static {
        INSTANCE = new HUDHandlerTank();
    }
}
