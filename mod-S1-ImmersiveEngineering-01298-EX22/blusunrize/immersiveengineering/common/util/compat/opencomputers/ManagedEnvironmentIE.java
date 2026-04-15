// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.opencomputers;

import java.util.Optional;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMultiblockMetal;
import net.minecraft.tileentity.TileEntity;
import li.cil.oc.api.network.Environment;
import li.cil.oc.api.Network;
import li.cil.oc.api.network.Visibility;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.driver.NamedBlock;
import li.cil.oc.api.prefab.AbstractManagedEnvironment;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public abstract class ManagedEnvironmentIE<T extends TileEntityIEBase> extends AbstractManagedEnvironment implements NamedBlock
{
    World w;
    BlockPos pos;
    Class<? extends TileEntityIEBase> myClass;
    
    public ManagedEnvironmentIE(final World w, final BlockPos p, final Class<? extends TileEntityIEBase> teClass) {
        this.w = w;
        this.pos = p;
        this.myClass = teClass;
        this.setNode(Network.newNode((Environment)this, Visibility.Network).withComponent(this.preferredName(), Visibility.Network).create());
    }
    
    protected T getTileEntity() {
        final TileEntity te = this.w.func_175625_s(this.pos);
        if (te != null && this.myClass.isAssignableFrom(te.getClass())) {
            return (T)te;
        }
        return null;
    }
    
    public abstract static class ManagedEnvMultiblock<T2 extends TileEntityMultiblockMetal<?, ?>> extends ManagedEnvironmentIE<T2>
    {
        public ManagedEnvMultiblock(final World w, final BlockPos p, final Class<? extends TileEntityIEBase> teClass) {
            super(w, p, teClass);
        }
        
        protected Object[] enableComputerControl(final Context context, final Arguments args) {
            final boolean allow = args.checkBoolean(0);
            if (allow) {
                this.getTileEntity().computerOn = Optional.of(true);
            }
            else {
                this.getTileEntity().computerOn = Optional.empty();
            }
            return null;
        }
        
        protected Object[] setEnabled(final Context context, final Arguments args) {
            final boolean enabled = args.checkBoolean(0);
            final TileEntityMultiblockMetal<?, ?> te = this.getTileEntity();
            if (!te.computerOn.isPresent()) {
                throw new IllegalStateException("Computer control must be enabled to enable or disable the machine");
            }
            te.computerOn = Optional.of(enabled);
            return null;
        }
    }
}
