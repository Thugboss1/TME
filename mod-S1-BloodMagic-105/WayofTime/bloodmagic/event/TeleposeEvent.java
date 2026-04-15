// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.event;

import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraftforge.fml.common.eventhandler.Event;

@Cancelable
public class TeleposeEvent extends Event
{
    public final World initalWorld;
    public final BlockPos initialBlockPos;
    public final IBlockState initialState;
    public final World finalWorld;
    public final BlockPos finalBlockPos;
    public final IBlockState finalState;
    
    public TeleposeEvent(final World initialWorld, final BlockPos initialBlockPos, final World finalWorld, final BlockPos finalBlockPos) {
        this.initalWorld = initialWorld;
        this.initialBlockPos = initialBlockPos;
        this.initialState = initialWorld.func_180495_p(initialBlockPos);
        this.finalWorld = finalWorld;
        this.finalBlockPos = finalBlockPos;
        this.finalState = finalWorld.func_180495_p(finalBlockPos);
    }
    
    public TileEntity getInitialTile() {
        return this.initalWorld.func_175625_s(this.initialBlockPos);
    }
    
    public TileEntity getFinalTile() {
        return this.finalWorld.func_175625_s(this.finalBlockPos);
    }
    
    @Cancelable
    public static class Ent extends TeleposeEvent
    {
        public final Entity entity;
        
        public Ent(final Entity entity, final World initialWorld, final BlockPos initialBlockPos, final World finalWorld, final BlockPos finalBlockPos) {
            super(initialWorld, initialBlockPos, finalWorld, finalBlockPos);
            this.entity = entity;
        }
        
        @Override
        public TileEntity getInitialTile() throws IllegalArgumentException {
            throw new IllegalArgumentException("Attempted to get a TileEntity from an Entity Telepose Event.");
        }
        
        @Override
        public TileEntity getFinalTile() throws IllegalArgumentException {
            throw new IllegalArgumentException("Attempted to get a TileEntity from an Entity Telepose Event.");
        }
        
        public static class Post extends Ent
        {
            public Post(final Entity entity, final World initialWorld, final BlockPos initialBlockPos, final World finalWorld, final BlockPos finalBlockPos) {
                super(entity, initialWorld, initialBlockPos, finalWorld, finalBlockPos);
            }
        }
    }
}
