// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.integration.oc;

import javax.annotation.Nullable;
import io.github.phantamanta44.threng.block.BlockMachine;
import io.github.phantamanta44.threng.block.ThrEngBlocks;
import li.cil.oc.api.driver.EnvironmentProvider;
import net.minecraft.item.ItemStack;
import li.cil.oc.api.internal.Database;
import li.cil.oc.api.machine.Callback;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import li.cil.oc.api.network.Environment;
import li.cil.oc.api.Network;
import li.cil.oc.api.network.Visibility;
import li.cil.oc.api.driver.NamedBlock;
import li.cil.oc.api.prefab.AbstractManagedEnvironment;
import java.util.Objects;
import li.cil.oc.api.network.ManagedEnvironment;
import io.github.phantamanta44.threng.tile.TileLevelMaintainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.driver.DriverBlock;

public class OcDriverLevelMaintainer implements DriverBlock
{
    public boolean worksWith(final World world, final BlockPos pos, final EnumFacing face) {
        return world.func_175625_s(pos) instanceof TileLevelMaintainer;
    }
    
    public ManagedEnvironment createEnvironment(final World world, final BlockPos pos, final EnumFacing face) {
        return (ManagedEnvironment)new EnvLevelMaintainer(Objects.requireNonNull((TileLevelMaintainer)world.func_175625_s(pos)));
    }
    
    public static class EnvLevelMaintainer extends AbstractManagedEnvironment implements NamedBlock
    {
        private static final String NAME = "me_level_maintainer";
        private final TileLevelMaintainer tile;
        
        public EnvLevelMaintainer(final TileLevelMaintainer tile) {
            this.tile = tile;
            this.setNode(Network.newNode((Environment)this, Visibility.Network).withComponent("me_level_maintainer").create());
        }
        
        public String preferredName() {
            return "me_level_maintainer";
        }
        
        public int priority() {
            return 5;
        }
        
        @Callback(doc = "function(index:number):boolean -- Checks whether a request is valid or not.")
        public Object[] isRequestValid(final Context ctx, final Arguments args) {
            return new Object[] { this.tile.getRequestInventory().isRequesting(this.checkJobIndex(args)) };
        }
        
        @Callback(doc = "function([index:number]) -- Clears a request, or clears all requests if no index is specified.")
        public Object[] clearRequest(final Context ctx, final Arguments args) {
            if (args.count() > 0) {
                this.tile.getRequestInventory().updateQuantity(this.checkJobIndex(args), 0L);
            }
            else {
                for (int i = 0; i < 5; ++i) {
                    this.tile.getRequestInventory().updateQuantity(i, 0L);
                }
            }
            return new Object[0];
        }
        
        @Callback(doc = "function(index:number):table -- Gets the item requested at the given index.")
        public Object[] getRequestItem(final Context ctx, final Arguments args) {
            return new Object[] { this.tile.getRequestInventory().getStackInSlot(this.checkJobIndex(args)) };
        }
        
        @Callback(doc = "function(index:number, dbAddress:string[, slot:number[, requestCount:number[, batchSize:number]]]) -- Sets a new request item from the database.")
        public Object[] setRequestItem(final Context ctx, final Arguments args) {
            final int index = this.checkJobIndex(args);
            final Database db = OcDatabase.getDatabase(this.node(), args.checkString(1));
            final ItemStack stack = db.getStackInSlot(args.optInteger(2, 0));
            this.tile.getRequestInventory().setStackInSlot(index, stack.func_77946_l());
            if (args.count() > 3) {
                this.tile.getRequestInventory().updateQuantity(index, Math.round(args.checkDouble(3)));
                if (args.count() > 4) {
                    this.tile.getRequestInventory().updateBatchSize(index, Math.round(args.checkDouble(4)));
                }
            }
            return new Object[0];
        }
        
        @Callback(doc = "function(index:number):number -- Gets the quantity to maintain at the given index.")
        public Object[] getRequestQuantity(final Context ctx, final Arguments args) {
            return new Object[] { this.tile.getRequestInventory().getQuantity(this.checkJobIndex(args)) };
        }
        
        @Callback(doc = "function(index:number, requestCount:number) -- Sets the quantity of a requested item to maintain.")
        public Object[] setRequestQuantity(final Context ctx, final Arguments args) {
            final int index = this.checkJobIndex(args);
            if (this.tile.getRequestInventory().isRequesting(index)) {
                this.tile.getRequestInventory().updateQuantity(index, Math.round(args.checkDouble(1)));
            }
            return new Object[0];
        }
        
        @Callback(doc = "function(index:number):number -- Gets the request batch size at the given index.")
        public Object[] getRequestBatchSize(final Context ctx, final Arguments args) {
            return new Object[] { this.tile.getRequestInventory().getBatchSize(this.checkJobIndex(args)) };
        }
        
        @Callback(doc = "function(index:number, batchSize:number) -- Sets the batch size of a requested item.")
        public Object[] setRequestBatchSize(final Context ctx, final Arguments args) {
            final int index = this.checkJobIndex(args);
            if (this.tile.getRequestInventory().isRequesting(index)) {
                this.tile.getRequestInventory().updateBatchSize(index, Math.round(args.checkDouble(1)));
            }
            return new Object[0];
        }
        
        private int checkJobIndex(final Arguments args) {
            final int index = args.checkInteger(0);
            if (index < 0 || index >= 5) {
                throw new IllegalArgumentException("request index " + index + " out of bounds");
            }
            return index;
        }
    }
    
    public static class EnvProvider implements EnvironmentProvider
    {
        @Nullable
        public Class<?> getEnvironment(final ItemStack stack) {
            if (stack.func_77973_b() == ThrEngBlocks.MACHINE.getItemBlock() && BlockMachine.Type.fromMeta(stack.func_77960_j()) == BlockMachine.Type.LEVEL_MAINTAINER) {
                return EnvLevelMaintainer.class;
            }
            return null;
        }
    }
}
