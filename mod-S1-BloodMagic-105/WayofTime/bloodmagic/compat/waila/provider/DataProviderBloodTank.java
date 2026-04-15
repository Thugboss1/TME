// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.waila.provider;

import net.minecraft.nbt.NBTBase;
import WayofTime.bloodmagic.tile.TileBloodTank;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidStack;
import WayofTime.bloodmagic.util.helper.TextHelper;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaDataProvider;

public class DataProviderBloodTank implements IWailaDataProvider
{
    public static final IWailaDataProvider INSTANCE;
    
    @Nonnull
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (!config.getConfig("bloodmagic.bloodTank") && !config.getConfig("capability.tankinfo")) {
            return currenttip;
        }
        currenttip.add(TextHelper.localizeEffect("tooltip.bloodmagic.tier", accessor.getNBTData().func_74762_e("tier")));
        currenttip.add(TextHelper.localizeEffect("tooltip.bloodmagic.fluid.capacity", accessor.getNBTData().func_74762_e("capacity")));
        if (accessor.getNBTData().func_74764_b("fluid")) {
            final FluidStack fluidStack = FluidStack.loadFluidStackFromNBT(accessor.getNBTData().func_74775_l("fluid"));
            currenttip.add(TextHelper.localizeEffect("tooltip.bloodmagic.fluid.type", fluidStack.getLocalizedName()));
            currenttip.add(TextHelper.localizeEffect("tooltip.bloodmagic.fluid.amount", fluidStack.amount, accessor.getNBTData().func_74762_e("capacity")));
        }
        return currenttip;
    }
    
    @Nonnull
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        final TileBloodTank tank = (TileBloodTank)te;
        tag.func_74768_a("tier", tank.func_145832_p() + 1);
        tag.func_74768_a("capacity", tank.capacity);
        if (tank.getTank().getFluid() != null) {
            tag.func_74782_a("fluid", (NBTBase)tank.getTank().getFluid().writeToNBT(new NBTTagCompound()));
        }
        return tag;
    }
    
    static {
        INSTANCE = (IWailaDataProvider)new DataProviderBloodTank();
    }
}
