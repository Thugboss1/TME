// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import java.util.LinkedList;
import java.util.HashSet;
import java.util.Deque;
import java.util.Set;
import net.minecraft.world.World;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.util.InventoryUtils;
import javax.annotation.Nonnull;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.api.Coord4D;
import mekanism.common.integration.computer.IComputerIntegration;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

public class TileEntityThermalEvaporationBlock extends TileEntityContainerBlock implements IComputerIntegration
{
    private static final String[] methods;
    public Coord4D master;
    public boolean attempted;
    
    public TileEntityThermalEvaporationBlock() {
        super("ThermalEvaporationBlock");
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(0, (Object)ItemStack.field_190927_a);
    }
    
    public TileEntityThermalEvaporationBlock(final String fullName) {
        super(fullName);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(0, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        if (!this.field_145850_b.field_72995_K && this.ticker == 5 && !this.attempted && this.master == null) {
            this.updateController();
        }
        this.attempted = false;
    }
    
    public void addToStructure(final Coord4D controller) {
        this.master = controller;
    }
    
    public void controllerGone() {
        this.master = null;
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        if (this.master != null) {
            final TileEntityThermalEvaporationController tile = this.getController();
            if (tile != null) {
                tile.refresh();
            }
        }
    }
    
    @Override
    public void onNeighborChange(final Block block) {
        super.onNeighborChange(block);
        if (!this.field_145850_b.field_72995_K) {
            final TileEntityThermalEvaporationController tile = this.getController();
            if (tile != null) {
                tile.refresh();
            }
            else {
                this.updateController();
            }
        }
    }
    
    public void updateController() {
        if (!(this instanceof TileEntityThermalEvaporationController)) {
            for (final EnumFacing side : EnumFacing.field_82609_l) {
                final BlockPos checkPos = this.field_174879_c.func_177972_a(side);
                final TileEntity check = MekanismUtils.getTileEntity(this.field_145850_b, checkPos);
                if (check instanceof TileEntityThermalEvaporationBlock && check instanceof TileEntityThermalEvaporationController) {
                    ((TileEntityThermalEvaporationController)check).refresh();
                    return;
                }
            }
            final TileEntityThermalEvaporationController found = new ControllerFinder().find();
            if (found != null) {
                found.refresh();
            }
        }
    }
    
    public TileEntityThermalEvaporationController getController() {
        if (this.master != null) {
            final TileEntity tile = this.master.getTileEntity((IBlockAccess)this.field_145850_b);
            if (tile instanceof TileEntityThermalEvaporationController) {
                return (TileEntityThermalEvaporationController)tile;
            }
        }
        return null;
    }
    
    @Override
    public String[] getMethods() {
        return TileEntityThermalEvaporationBlock.methods;
    }
    
    @Override
    public Object[] invoke(final int method, final Object[] args) throws NoSuchMethodException {
        final TileEntityThermalEvaporationController controller = this.getController();
        if (controller == null) {
            return new Object[] { "Unformed." };
        }
        switch (method) {
            case 0: {
                return new Object[] { controller.temperature };
            }
            case 1: {
                return new Object[] { controller.height };
            }
            case 2: {
                return new Object[] { controller.structured };
            }
            case 3: {
                return new Object[] { controller.inputTank.getFluidAmount() };
            }
            case 4: {
                return new Object[] { controller.outputTank.getFluidAmount() };
            }
            default: {
                throw new NoSuchMethodException();
            }
        }
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return InventoryUtils.EMPTY;
    }
    
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.isCapabilityDisabled(capability, side);
    }
    
    static {
        methods = new String[] { "getTemperature", "getHeight", "isFormed", "getInput", "getOutput" };
    }
    
    public class ControllerFinder
    {
        public TileEntityThermalEvaporationController found;
        public Set<BlockPos> iterated;
        private Deque<BlockPos> checkQueue;
        
        public ControllerFinder() {
            this.iterated = new HashSet<BlockPos>();
            this.checkQueue = new LinkedList<BlockPos>();
        }
        
        public void loop(final BlockPos startPos) {
            this.checkQueue.add(startPos);
            while (this.checkQueue.peek() != null) {
                final BlockPos checkPos = this.checkQueue.pop();
                if (this.iterated.contains(checkPos)) {
                    continue;
                }
                this.iterated.add(checkPos);
                final TileEntity te = MekanismUtils.getTileEntity(TileEntityThermalEvaporationBlock.this.field_145850_b, checkPos);
                if (te instanceof TileEntityThermalEvaporationController) {
                    this.found = (TileEntityThermalEvaporationController)te;
                    return;
                }
                if (!(te instanceof TileEntityThermalEvaporationBlock)) {
                    continue;
                }
                ((TileEntityThermalEvaporationBlock)te).attempted = true;
                for (final EnumFacing side : EnumFacing.field_82609_l) {
                    final BlockPos coord = checkPos.func_177972_a(side);
                    if (!this.iterated.contains(coord)) {
                        this.checkQueue.addLast(coord);
                    }
                }
            }
        }
        
        public TileEntityThermalEvaporationController find() {
            this.loop(TileEntityThermalEvaporationBlock.this.field_174879_c);
            return this.found;
        }
    }
}
