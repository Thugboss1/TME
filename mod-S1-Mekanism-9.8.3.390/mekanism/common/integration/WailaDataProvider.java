// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.inventory.IInventory;
import mekanism.api.Coord4D;
import mekanism.api.EnumColor;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import mekanism.common.tile.TileEntityEnergyCube;
import mekanism.common.tile.TileEntityBin;
import mekanism.common.tile.TileEntityGasTank;
import mekanism.common.tile.TileEntityFluidTank;
import mekanism.common.tile.TileEntityAdvancedBoundingBlock;
import mekanism.common.tile.TileEntityBoundingBlock;
import mekanism.common.tile.TileEntityFactory;
import mekanism.common.tile.TileEntityInductionProvider;
import mekanism.common.tile.TileEntityInductionCell;
import mcp.mobius.waila.api.IWailaRegistrar;
import net.minecraftforge.fml.common.Optional;
import mcp.mobius.waila.api.IWailaDataProvider;

@Optional.Interface(iface = "mcp.mobius.waila.api.IWailaDataProvider", modid = "Waila")
public class WailaDataProvider implements IWailaDataProvider
{
    @Optional.Method(modid = "Waila")
    public static void register(final IWailaRegistrar registrar) {
        final WailaDataProvider provider = new WailaDataProvider();
        registrar.registerHeadProvider((IWailaDataProvider)provider, (Class)TileEntityInductionCell.class);
        registrar.registerHeadProvider((IWailaDataProvider)provider, (Class)TileEntityInductionProvider.class);
        registrar.registerHeadProvider((IWailaDataProvider)provider, (Class)TileEntityFactory.class);
        registrar.registerHeadProvider((IWailaDataProvider)provider, (Class)TileEntityBoundingBlock.class);
        registrar.registerHeadProvider((IWailaDataProvider)provider, (Class)TileEntityAdvancedBoundingBlock.class);
        registrar.registerHeadProvider((IWailaDataProvider)provider, (Class)TileEntityFluidTank.class);
        registrar.registerHeadProvider((IWailaDataProvider)provider, (Class)TileEntityGasTank.class);
        registrar.registerHeadProvider((IWailaDataProvider)provider, (Class)TileEntityBin.class);
        registrar.registerHeadProvider((IWailaDataProvider)provider, (Class)TileEntityEnergyCube.class);
    }
    
    @Nonnull
    @Optional.Method(modid = "Waila")
    public ItemStack getWailaStack(final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return ItemStack.field_190927_a;
    }
    
    @Nonnull
    @Optional.Method(modid = "Waila")
    public List<String> getWailaHead(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final TileEntity tile = accessor.getTileEntity();
        if (tile instanceof TileEntityInductionCell) {
            currenttip.set(0, EnumColor.WHITE + ((TileEntityInductionCell)tile).getName());
        }
        else if (tile instanceof TileEntityInductionProvider) {
            currenttip.set(0, EnumColor.WHITE + ((TileEntityInductionProvider)tile).getName());
        }
        else if (tile instanceof TileEntityFactory) {
            currenttip.set(0, EnumColor.WHITE + ((TileEntityFactory)tile).func_70005_c_());
        }
        else if (tile instanceof TileEntityFluidTank) {
            currenttip.set(0, EnumColor.WHITE + ((TileEntityFluidTank)tile).func_70005_c_());
        }
        else if (tile instanceof TileEntityGasTank) {
            currenttip.set(0, EnumColor.WHITE + ((TileEntityGasTank)tile).func_70005_c_());
        }
        else if (tile instanceof TileEntityBin) {
            currenttip.set(0, EnumColor.WHITE + ((TileEntityBin)tile).func_70005_c_());
        }
        else if (tile instanceof TileEntityEnergyCube) {
            currenttip.set(0, EnumColor.WHITE + ((TileEntityEnergyCube)tile).func_70005_c_());
        }
        else if (tile instanceof TileEntityBoundingBlock) {
            final TileEntityBoundingBlock bound = (TileEntityBoundingBlock)tile;
            final Coord4D coord = new Coord4D(bound.func_174877_v(), tile.func_145831_w());
            if (bound.receivedCoords && coord.getTileEntity((IBlockAccess)tile.func_145831_w()) instanceof IInventory) {
                currenttip.set(0, EnumColor.WHITE + ((IInventory)coord.getTileEntity((IBlockAccess)tile.func_145831_w())).func_70005_c_());
            }
        }
        return currenttip;
    }
    
    @Nonnull
    @Optional.Method(modid = "Waila")
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return currenttip;
    }
    
    @Nonnull
    @Optional.Method(modid = "Waila")
    public List<String> getWailaTail(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return currenttip;
    }
    
    @Nonnull
    @Optional.Method(modid = "Waila")
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        return tag;
    }
}
