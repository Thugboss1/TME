// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.tile.reactor;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import java.util.HashSet;
import mekanism.api.Coord4D;
import java.util.Set;
import net.minecraft.world.World;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.util.InventoryUtils;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.generators.common.FusionReactor;
import mekanism.common.tile.prefab.TileEntityElectricBlock;

public abstract class TileEntityReactorBlock extends TileEntityElectricBlock
{
    public FusionReactor fusionReactor;
    public boolean attempted;
    public boolean changed;
    
    public TileEntityReactorBlock() {
        super("ReactorBlock", 0.0);
        this.inventory = NonNullList.func_191197_a(0, (Object)ItemStack.field_190927_a);
    }
    
    public TileEntityReactorBlock(final String name, final double maxEnergy) {
        super(name, maxEnergy);
    }
    
    public abstract boolean isFrame();
    
    public FusionReactor getReactor() {
        return this.fusionReactor;
    }
    
    public void setReactor(final FusionReactor reactor) {
        if (reactor != this.fusionReactor) {
            this.changed = true;
        }
        this.fusionReactor = reactor;
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        if (this.getReactor() != null) {
            this.getReactor().formMultiblock(false);
        }
    }
    
    public void onUpdate() {
        super.onUpdate();
        if (this.changed) {
            this.changed = false;
        }
        if (!this.field_145850_b.field_72995_K && this.ticker == 5 && !this.attempted && (this.getReactor() == null || !this.getReactor().isFormed())) {
            this.updateController();
        }
        this.attempted = false;
    }
    
    public boolean sideIsOutput(final EnumFacing side) {
        return false;
    }
    
    public boolean sideIsConsumer(final EnumFacing side) {
        return false;
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        if (!(this instanceof TileEntityReactorController) && this.getReactor() != null) {
            this.getReactor().formMultiblock(true);
        }
    }
    
    public void onAdded() {
        super.onAdded();
        if (!this.field_145850_b.field_72995_K) {
            if (this.getReactor() != null) {
                this.getReactor().formMultiblock(false);
            }
            else {
                this.updateController();
            }
        }
    }
    
    public void updateController() {
        if (!(this instanceof TileEntityReactorController)) {
            final TileEntityReactorController found = new ControllerFinder().find();
            if (found != null && (found.getReactor() == null || !found.getReactor().isFormed())) {
                found.formMultiblock(false);
            }
        }
    }
    
    @Nonnull
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return InventoryUtils.EMPTY;
    }
    
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.isCapabilityDisabled((Capability)capability, side);
    }
    
    public class ControllerFinder
    {
        public TileEntityReactorController found;
        public Set<Coord4D> iterated;
        
        public ControllerFinder() {
            this.iterated = new HashSet<Coord4D>();
        }
        
        public void loop(final Coord4D pos) {
            if (this.iterated.size() > 512 || this.found != null) {
                return;
            }
            this.iterated.add(pos);
            for (final EnumFacing side : EnumFacing.field_82609_l) {
                final Coord4D coord = pos.offset(side);
                if (!this.iterated.contains(coord) && coord.getTileEntity((IBlockAccess)TileEntityReactorBlock.this.field_145850_b) instanceof TileEntityReactorBlock) {
                    ((TileEntityReactorBlock)coord.getTileEntity((IBlockAccess)TileEntityReactorBlock.this.field_145850_b)).attempted = true;
                    if (coord.getTileEntity((IBlockAccess)TileEntityReactorBlock.this.field_145850_b) instanceof TileEntityReactorController) {
                        this.found = (TileEntityReactorController)coord.getTileEntity((IBlockAccess)TileEntityReactorBlock.this.field_145850_b);
                        return;
                    }
                    this.loop(coord);
                }
            }
        }
        
        public TileEntityReactorController find() {
            this.loop(Coord4D.get((TileEntity)TileEntityReactorBlock.this));
            return this.found;
        }
    }
}
