// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.integration.computers;

import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.integration.computers.cc.CCAdapter;
import dan200.computercraft.api.peripheral.IPeripheral;
import javax.annotation.Nonnull;
import com.brandon3055.draconicevolution.integration.computers.oc.IExtendedRFStoragePeripheral;
import com.brandon3055.draconicevolution.api.IExtendedRFStorage;
import li.cil.oc.api.network.ManagedEnvironment;
import com.brandon3055.draconicevolution.integration.computers.oc.DEManagedPeripheral;
import li.cil.oc.api.prefab.AbstractManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.prefab.DriverSidedTileEntity;
import li.cil.oc.api.driver.DriverBlock;
import li.cil.oc.api.Driver;
import net.minecraftforge.fml.common.Optional;
import dan200.computercraft.api.peripheral.IPeripheralProvider;
import dan200.computercraft.api.ComputerCraftAPI;
import net.minecraftforge.fml.common.Loader;

public class CCOCIntegration
{
    public static void init() {
        if (Loader.isModLoaded("computercraft")) {
            initCC();
        }
        if (Loader.isModLoaded("opencomputers")) {
            initOC();
        }
    }
    
    @Optional.Method(modid = "computercraft")
    public static void initCC() {
        ComputerCraftAPI.registerPeripheralProvider((IPeripheralProvider)new DEPeripheralProvider());
    }
    
    @Optional.Method(modid = "opencomputers")
    public static void initOC() {
        Driver.add((DriverBlock)new OCAdapter());
        Driver.add((DriverBlock)new OCExtendedRFAdapter());
    }
    
    public static class OCAdapter extends DriverSidedTileEntity
    {
        public Class<?> getTileEntityClass() {
            return IDEPeripheral.class;
        }
        
        public AbstractManagedEnvironment createEnvironment(final World world, final BlockPos pos, final EnumFacing side) {
            return new DEManagedPeripheral((IDEPeripheral)world.func_175625_s(pos));
        }
    }
    
    public static class OCExtendedRFAdapter extends DriverSidedTileEntity
    {
        public Class<?> getTileEntityClass() {
            return IExtendedRFStorage.class;
        }
        
        public AbstractManagedEnvironment createEnvironment(final World world, final BlockPos pos, final EnumFacing side) {
            return new IExtendedRFStoragePeripheral((IExtendedRFStorage)world.func_175625_s(pos));
        }
    }
    
    public static class DEPeripheralProvider implements IPeripheralProvider
    {
        @Nullable
        public IPeripheral getPeripheral(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final EnumFacing side) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof IDEPeripheral) {
                return (IPeripheral)new CCAdapter((IDEPeripheral)tile);
            }
            return null;
        }
    }
}
