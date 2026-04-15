// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.computer;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import dan200.computercraft.api.peripheral.IPeripheralProvider;
import dan200.computercraft.api.lua.ILuaContext;
import dan200.computercraft.api.peripheral.IComputerAccess;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.common.Optional;
import dan200.computercraft.api.peripheral.IPeripheral;

@Optional.Interface(iface = "dan200.computercraft.api.peripheral.IPeripheral", modid = "computercraft")
public class CCPeripheral implements IPeripheral
{
    public IComputerIntegration computerTile;
    
    public CCPeripheral(final IComputerIntegration tile) {
        this.computerTile = tile;
    }
    
    @Nonnull
    @Optional.Method(modid = "computercraft")
    public String getType() {
        return this.computerTile.func_70005_c_();
    }
    
    @Nonnull
    @Optional.Method(modid = "computercraft")
    public String[] getMethodNames() {
        return this.computerTile.getMethods();
    }
    
    @Optional.Method(modid = "computercraft")
    public Object[] callMethod(@Nonnull final IComputerAccess computer, @Nonnull final ILuaContext context, final int method, @Nonnull final Object[] arguments) {
        try {
            return this.computerTile.invoke(method, arguments);
        }
        catch (final NoSuchMethodException e) {
            return new Object[] { "Unknown command." };
        }
    }
    
    @Optional.Method(modid = "computercraft")
    public void attach(@Nonnull final IComputerAccess computer) {
    }
    
    @Optional.Method(modid = "computercraft")
    public void detach(@Nonnull final IComputerAccess computer) {
    }
    
    @Optional.Method(modid = "computercraft")
    public boolean equals(final IPeripheral other) {
        return this == other;
    }
    
    public static class CCPeripheralProvider implements IPeripheralProvider
    {
        public IPeripheral getPeripheral(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final EnumFacing side) {
            final TileEntity te = world.func_175625_s(pos);
            if (te instanceof IComputerIntegration) {
                return (IPeripheral)new CCPeripheral((IComputerIntegration)te);
            }
            return null;
        }
    }
}
