// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.event;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraftforge.fml.common.eventhandler.Event;

@Event.HasResult
@Cancelable
public class WardedTilePermissionEvent extends Event
{
    protected Event.Result result;
    protected World world;
    protected EntityLivingBase entity;
    protected BlockPos position;
    protected IBlockState state;
    protected boolean allowed;
    
    public WardedTilePermissionEvent(final World w, final BlockPos pos, final IBlockState s, final EntityLivingBase e, final boolean info) {
        this.result = Event.Result.DEFAULT;
        this.world = w;
        this.entity = e;
        this.position = pos;
        this.state = s;
        this.allowed = info;
    }
    
    public World getWorld() {
        return this.world;
    }
    
    public EntityLivingBase getEntity() {
        return this.entity;
    }
    
    public EntityLivingBase getEntityLiving() {
        return this.entity;
    }
    
    public BlockPos getPos() {
        return this.position;
    }
    
    public IBlockState getState() {
        return this.state;
    }
    
    public boolean isAllowed() {
        return this.allowed;
    }
    
    public void setResult(final Event.Result value) {
        this.result = value;
    }
    
    public Event.Result getResult() {
        return this.result;
    }
}
