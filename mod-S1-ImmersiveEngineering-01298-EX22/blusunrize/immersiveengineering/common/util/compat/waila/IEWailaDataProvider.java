// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.waila;

import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTeslaCoil;
import mcp.mobius.waila.api.ITaggedList;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.client.resources.I18n;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import blusunrize.immersiveengineering.api.energy.immersiveflux.IFluxProvider;
import blusunrize.immersiveengineering.api.energy.immersiveflux.IFluxReceiver;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWoodenBarrel;
import blusunrize.immersiveengineering.common.blocks.plant.BlockIECrop;
import mcp.mobius.waila.api.IWailaRegistrar;
import mcp.mobius.waila.api.IWailaDataProvider;

public class IEWailaDataProvider implements IWailaDataProvider
{
    public static void callbackRegister(final IWailaRegistrar registrar) {
        final IEWailaDataProvider dataProvider = new IEWailaDataProvider();
        registrar.registerBodyProvider((IWailaDataProvider)dataProvider, (Class)BlockIECrop.class);
        registrar.registerBodyProvider((IWailaDataProvider)dataProvider, (Class)TileEntityWoodenBarrel.class);
        registrar.registerNBTProvider((IWailaDataProvider)dataProvider, (Class)TileEntityWoodenBarrel.class);
        registrar.registerStackProvider((IWailaDataProvider)dataProvider, (Class)TileEntityMultiblockPart.class);
        registrar.registerBodyProvider((IWailaDataProvider)dataProvider, (Class)IFluxReceiver.class);
        registrar.registerNBTProvider((IWailaDataProvider)dataProvider, (Class)IFluxReceiver.class);
        registrar.registerBodyProvider((IWailaDataProvider)dataProvider, (Class)IFluxProvider.class);
        registrar.registerNBTProvider((IWailaDataProvider)dataProvider, (Class)IFluxProvider.class);
    }
    
    public ItemStack getWailaStack(final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (accessor.getTileEntity() instanceof TileEntityMultiblockPart) {
            return new ItemStack(accessor.getBlock(), 1, accessor.getMetadata());
        }
        return ItemStack.field_190927_a;
    }
    
    public List<String> getWailaHead(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return currenttip;
    }
    
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final Block b = accessor.getBlock();
        final TileEntity tile = accessor.getTileEntity();
        if (b instanceof BlockIECrop) {
            final int meta = accessor.getMetadata();
            final int min = ((BlockIECrop)b).getMinMeta(meta);
            final int max = ((BlockIECrop)b).getMaxMeta(meta);
            if (min == max) {
                currenttip.add(String.format("%s : %s", I18n.func_135052_a("hud.msg.growth", new Object[0]), I18n.func_135052_a("hud.msg.mature", new Object[0])));
            }
            else {
                final float growth = (meta - min) / (float)(max - min) * 100.0f;
                if (growth < 100.0) {
                    currenttip.add(String.format("%s : %.0f %%", I18n.func_135052_a("hud.msg.growth", new Object[0]), growth));
                }
                else {
                    currenttip.add(String.format("%s : %s", I18n.func_135052_a("hud.msg.growth", new Object[0]), I18n.func_135052_a("hud.msg.mature", new Object[0])));
                }
            }
            return currenttip;
        }
        if (tile instanceof TileEntityWoodenBarrel) {
            final NBTTagCompound tank = accessor.getNBTData().func_74775_l("tank");
            if (!tank.func_74764_b("Empty") && !tank.func_82582_d()) {
                final FluidStack fluid = FluidStack.loadFluidStackFromNBT(tank);
                currenttip.add(String.format("%s: %d / %d mB", fluid.getLocalizedName(), fluid.amount, 12000));
            }
            else {
                currenttip.add(I18n.func_135052_a("hud.msg.empty", new Object[0]));
            }
        }
        if (accessor.getNBTData().func_74764_b("Energy")) {
            final int cur = accessor.getNBTInteger(accessor.getNBTData(), "Energy");
            final int max2 = accessor.getNBTInteger(accessor.getNBTData(), "MaxStorage");
            if (max2 > 0 && ((ITaggedList)currenttip).getEntries((Object)"IFEnergyStorage").size() == 0) {
                ((ITaggedList)currenttip).add((Object)String.format("%d / %d IF", cur, max2), (Object)"IFEnergyStorage");
            }
            if (tile instanceof TileEntityTeslaCoil && ((ITaggedList)currenttip).getEntries((Object)"teslaCoil").size() == 0) {
                final boolean rsInv = accessor.getNBTData().func_74767_n("redstoneInverted");
                final boolean lowPower = accessor.getNBTData().func_74767_n("lowPower");
                ((ITaggedList)currenttip).add((Object)I18n.func_135052_a("chat.immersiveengineering.info.rsControl." + (rsInv ? "invertedOn" : "invertedOff"), new Object[0]), (Object)"teslaCoil");
                currenttip.add(I18n.func_135052_a("chat.immersiveengineering.info.tesla." + (lowPower ? "lowPower" : "highPower"), new Object[0]));
            }
        }
        return currenttip;
    }
    
    public List<String> getWailaTail(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return currenttip;
    }
    
    public NBTTagCompound getNBTData(final EntityPlayerMP player, TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        int cur = -1;
        int max = -1;
        if (te instanceof IFluxReceiver) {
            cur = ((IFluxReceiver)te).getEnergyStored(null);
            max = ((IFluxReceiver)te).getMaxEnergyStored(null);
        }
        else if (te instanceof IFluxProvider) {
            cur = ((IFluxProvider)te).getEnergyStored(null);
            max = ((IFluxProvider)te).getMaxEnergyStored(null);
        }
        if (cur != -1) {
            tag.func_74768_a("Energy", cur);
            tag.func_74768_a("MaxStorage", max);
        }
        if (te instanceof TileEntityTeslaCoil) {
            if (((TileEntityTeslaCoil)te).dummy) {
                te = te.func_145831_w().func_175625_s(te.func_174877_v().func_177967_a(((TileEntityTeslaCoil)te).facing, -1));
            }
            tag.func_74757_a("redstoneInverted", ((TileEntityTeslaCoil)te).redstoneControlInverted);
            tag.func_74757_a("lowPower", ((TileEntityTeslaCoil)te).lowPower);
        }
        else if (te instanceof TileEntityWoodenBarrel) {
            tag.func_74782_a("tank", (NBTBase)((TileEntityWoodenBarrel)te).tank.writeToNBT(new NBTTagCompound()));
        }
        return tag;
    }
}
