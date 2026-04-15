// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import mcjty.theoneprobe.api.ElementAlignment;
import mcjty.theoneprobe.api.TextStyleClass;
import mcjty.theoneprobe.Tools;
import mcjty.theoneprobe.config.Config;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import blusunrize.immersiveengineering.api.IEEnums;
import net.minecraft.util.text.translation.I18n;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTeslaCoil;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import mcjty.theoneprobe.api.IProbeHitEntityData;
import net.minecraft.entity.Entity;
import mcjty.theoneprobe.api.IProbeConfig;
import blusunrize.immersiveengineering.api.energy.immersiveflux.IFluxProvider;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.energy.immersiveflux.IFluxReceiver;
import net.minecraft.tileentity.TileEntity;
import mcjty.theoneprobe.api.NumberFormat;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntitySheetmetalTank;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import mcjty.theoneprobe.api.IBlockDisplayOverride;
import mcjty.theoneprobe.api.IProbeConfigProvider;
import mcjty.theoneprobe.api.IProbeInfoProvider;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import mcjty.theoneprobe.api.ITheOneProbe;
import com.google.common.base.Function;

public class OneProbeHelper extends IECompatModule implements Function<ITheOneProbe, Void>
{
    @Override
    public void preInit() {
        FMLInterModComms.sendFunctionMessage("theoneprobe", "getTheOneProbe", this.getClass().getName());
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
    }
    
    @Nullable
    public Void apply(@Nullable final ITheOneProbe input) {
        final EnergyInfoProvider energyInfo = new EnergyInfoProvider();
        input.registerProvider((IProbeInfoProvider)energyInfo);
        input.registerProbeConfigProvider((IProbeConfigProvider)energyInfo);
        input.registerProvider((IProbeInfoProvider)new ProcessProvider());
        input.registerProvider((IProbeInfoProvider)new TeslaCoilProvider());
        input.registerProvider((IProbeInfoProvider)new SideConfigProvider());
        input.registerProvider((IProbeInfoProvider)new FluidInfoProvider());
        input.registerBlockDisplayOverride((IBlockDisplayOverride)new MultiblockDisplayOverride());
        return null;
    }
    
    public static class FluidInfoProvider implements IProbeInfoProvider
    {
        public String getID() {
            return "immersiveengineering:FluidInfo";
        }
        
        public void addProbeInfo(final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
            final TileEntity te = world.func_175625_s(data.getPos());
            if (te instanceof TileEntitySheetmetalTank) {
                final TileEntitySheetmetalTank master = ((TileEntitySheetmetalTank)te).master();
                final int current = master.tank.getFluidAmount();
                final int max = master.tank.getCapacity();
                if (current > 0) {
                    probeInfo.progress(current, max, probeInfo.defaultProgressStyle().suffix("mB").numberFormat(NumberFormat.COMPACT));
                }
            }
        }
    }
    
    public static class EnergyInfoProvider implements IProbeInfoProvider, IProbeConfigProvider
    {
        public String getID() {
            return "immersiveengineering:EnergyInfo";
        }
        
        public void addProbeInfo(final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
            final TileEntity te = world.func_175625_s(data.getPos());
            int cur = 0;
            int max = 0;
            if (te instanceof IFluxReceiver) {
                cur = ((IFluxReceiver)te).getEnergyStored(null);
                max = ((IFluxReceiver)te).getMaxEnergyStored(null);
            }
            else if (te instanceof IFluxProvider) {
                cur = ((IFluxProvider)te).getEnergyStored(null);
                max = ((IFluxProvider)te).getMaxEnergyStored(null);
            }
            if (max > 0) {
                probeInfo.progress(cur, max, probeInfo.defaultProgressStyle().suffix("IF").filledColor(-557004).alternateFilledColor(-6729952).borderColor(-12705779).numberFormat(NumberFormat.COMPACT));
            }
        }
        
        public void getProbeConfig(final IProbeConfig config, final EntityPlayer player, final World world, final Entity entity, final IProbeHitEntityData data) {
        }
        
        public void getProbeConfig(final IProbeConfig config, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
            final TileEntity te = world.func_175625_s(data.getPos());
            if (te instanceof IFluxReceiver || te instanceof IFluxProvider) {
                config.setRFMode(0);
            }
        }
    }
    
    public static class ProcessProvider implements IProbeInfoProvider
    {
        public String getID() {
            return "immersiveengineering:ProcessInfo";
        }
        
        public void addProbeInfo(final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
            final TileEntity te = world.func_175625_s(data.getPos());
            if (te instanceof IEBlockInterfaces.IProcessTile) {
                final int[] curTicks = ((IEBlockInterfaces.IProcessTile)te).getCurrentProcessesStep();
                final int[] maxTicks = ((IEBlockInterfaces.IProcessTile)te).getCurrentProcessesMax();
                final int h = Math.max(4, (int)Math.ceil(12.0f / curTicks.length));
                for (int i = 0; i < curTicks.length; ++i) {
                    if (maxTicks[i] > 0) {
                        final float f = curTicks[i] / (float)maxTicks[i] * 100.0f;
                        probeInfo.progress((int)f, 100, probeInfo.defaultProgressStyle().showText(h >= 10).suffix("%").height(h));
                    }
                }
            }
        }
    }
    
    public static class TeslaCoilProvider implements IProbeInfoProvider
    {
        public String getID() {
            return "immersiveengineering:TeslaCoilInfo";
        }
        
        public void addProbeInfo(final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
            TileEntity te = world.func_175625_s(data.getPos());
            if (te instanceof TileEntityTeslaCoil) {
                TileEntityTeslaCoil tc = (TileEntityTeslaCoil)te;
                if (tc.dummy) {
                    te = world.func_175625_s(data.getPos().func_177967_a(tc.facing, -1));
                    if (!(te instanceof TileEntityTeslaCoil)) {
                        probeInfo.text("<ERROR>");
                        return;
                    }
                    tc = (TileEntityTeslaCoil)te;
                }
                probeInfo.text(I18n.func_74838_a("chat.immersiveengineering.info.rsControl." + (tc.redstoneControlInverted ? "invertedOn" : "invertedOff")));
                probeInfo.text(I18n.func_74838_a("chat.immersiveengineering.info.tesla." + (tc.lowPower ? "lowPower" : "highPower")));
            }
        }
    }
    
    public static class SideConfigProvider implements IProbeInfoProvider
    {
        public String getID() {
            return "immersiveengineering:SideConfigInfo";
        }
        
        public void addProbeInfo(final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
            final TileEntity te = world.func_175625_s(data.getPos());
            if (te instanceof IEBlockInterfaces.IConfigurableSides && data.getSideHit() != null) {
                final boolean flip = player.func_70093_af();
                final EnumFacing side = flip ? data.getSideHit().func_176734_d() : data.getSideHit();
                final IEEnums.SideConfig sc = ((IEBlockInterfaces.IConfigurableSides)te).getSideConfig(side.func_176745_a());
                final String s = I18n.func_74838_a("desc.immersiveengineering.info.blockSide." + (flip ? "opposite" : "facing")) + ": ";
                probeInfo.text(s + I18n.func_74838_a("desc.immersiveengineering.info.blockSide.io." + (sc.ordinal() - 1)));
            }
        }
    }
    
    public static class MultiblockDisplayOverride implements IBlockDisplayOverride
    {
        public boolean overrideStandardInfo(final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
            final TileEntity te = world.func_175625_s(data.getPos());
            if (te instanceof TileEntityMultiblockPart) {
                final ItemStack stack = new ItemStack(blockState.func_177230_c(), 1, blockState.func_177230_c().func_176201_c(blockState));
                if (Tools.show(mode, Config.getRealConfig().getShowModName())) {
                    probeInfo.horizontal().item(stack).vertical().itemLabel(stack).text(TextStyleClass.MODNAME + "Immersive Engineering");
                }
                else {
                    probeInfo.horizontal(probeInfo.defaultLayoutStyle().alignment(ElementAlignment.ALIGN_CENTER)).item(stack).itemLabel(stack);
                }
                return true;
            }
            return false;
        }
    }
}
