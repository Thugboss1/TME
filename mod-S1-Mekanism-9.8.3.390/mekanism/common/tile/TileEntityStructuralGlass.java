// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import net.minecraft.util.EnumFacing;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.world.World;
import mekanism.common.multiblock.IMultiblock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.api.Coord4D;
import mekanism.common.multiblock.IStructuralMultiblock;
import net.minecraft.tileentity.TileEntity;

public class TileEntityStructuralGlass extends TileEntity implements IStructuralMultiblock
{
    public Coord4D master;
    
    public boolean onActivate(final EntityPlayer player, final EnumHand hand, final ItemStack stack) {
        if (this.master != null) {
            final TileEntity masterTile = this.master.getTileEntity((IBlockAccess)this.field_145850_b);
            if (masterTile instanceof IMultiblock) {
                return ((IMultiblock)masterTile).onActivate(player, hand, stack);
            }
            this.master = null;
        }
        return false;
    }
    
    public void doUpdate() {
        if (this.master != null) {
            final TileEntity masterTile = this.master.getTileEntity((IBlockAccess)this.field_145850_b);
            if (masterTile instanceof IMultiblock) {
                ((IMultiblock)masterTile).doUpdate();
            }
            else {
                this.master = null;
            }
        }
        else {
            final IMultiblock<?> multiblock = new ControllerFinder().find();
            if (multiblock != null) {
                multiblock.doUpdate();
            }
        }
    }
    
    public boolean canInterface(final TileEntity controller) {
        return true;
    }
    
    public void setController(final Coord4D coord) {
        this.master = coord;
    }
    
    public class ControllerFinder
    {
        public IMultiblock<?> found;
        public Set<Coord4D> iterated;
        
        public ControllerFinder() {
            this.iterated = new HashSet<Coord4D>();
        }
        
        public void loop(final Coord4D pos) {
            if (this.iterated.size() > 2048 || this.found != null) {
                return;
            }
            this.iterated.add(pos);
            for (final EnumFacing side : EnumFacing.field_82609_l) {
                final Coord4D coord = pos.offset(side);
                final TileEntity tile = coord.getTileEntity((IBlockAccess)TileEntityStructuralGlass.this.field_145850_b);
                if (!this.iterated.contains(coord)) {
                    if (tile instanceof IMultiblock) {
                        this.found = (IMultiblock)tile;
                        return;
                    }
                    if (tile instanceof IStructuralMultiblock) {
                        this.loop(coord);
                    }
                }
            }
        }
        
        public IMultiblock<?> find() {
            this.loop(Coord4D.get(TileEntityStructuralGlass.this));
            return this.found;
        }
    }
}
