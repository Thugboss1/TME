// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.computer;

import java.util.Arrays;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import li.cil.oc.api.network.Environment;
import li.cil.oc.api.Network;
import li.cil.oc.api.network.Visibility;
import java.util.Locale;
import li.cil.oc.api.network.ManagedPeripheral;
import li.cil.oc.api.driver.NamedBlock;
import li.cil.oc.api.prefab.AbstractManagedEnvironment;
import net.minecraft.tileentity.TileEntity;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class OCDriver extends DriverSidedTileEntity
{
    public Class<?> getTileEntityClass() {
        return IComputerIntegration.class;
    }
    
    public ManagedEnvironment createEnvironment(final World world, final BlockPos pos, final EnumFacing side) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof IComputerIntegration) {
            return (ManagedEnvironment)new OCManagedEnvironment((IComputerIntegration)tile);
        }
        return null;
    }
    
    public static class OCManagedEnvironment extends AbstractManagedEnvironment implements NamedBlock, ManagedPeripheral
    {
        public IComputerIntegration computerTile;
        public String name;
        
        public OCManagedEnvironment(final IComputerIntegration tile) {
            this.computerTile = tile;
            this.name = tile.func_70005_c_().toLowerCase(Locale.ENGLISH).replace(" ", "_");
            this.setNode(Network.newNode((Environment)this, Visibility.Network).withComponent(this.name, Visibility.Network).create());
        }
        
        public String[] methods() {
            return this.computerTile.getMethods();
        }
        
        public Object[] invoke(final String method, final Context context, final Arguments args) throws Exception {
            return this.computerTile.invoke(Arrays.asList(this.methods()).indexOf(method), args.toArray());
        }
        
        public int priority() {
            return 4;
        }
        
        public String preferredName() {
            return this.name;
        }
    }
}
