// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.teleport;

import net.minecraft.util.math.BlockPos;
import java.util.UUID;
import net.minecraft.entity.Entity;

public abstract class Teleport implements ITeleport
{
    protected int x;
    protected int y;
    protected int z;
    protected Entity entity;
    protected UUID networkOwner;
    
    public Teleport(final int x, final int y, final int z, final Entity entity, final UUID networkOwner) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.entity = entity;
        this.networkOwner = networkOwner;
    }
    
    public Teleport(final BlockPos blockPos, final Entity entity, final UUID networkOwner) {
        this(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p(), entity, networkOwner);
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public int getZ() {
        return this.z;
    }
    
    public Entity getEntity() {
        return this.entity;
    }
    
    public UUID getNetworkOwner() {
        return this.networkOwner;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Teleport)) {
            return false;
        }
        final Teleport teleport = (Teleport)o;
        if (this.x != teleport.x) {
            return false;
        }
        if (this.y != teleport.y) {
            return false;
        }
        if (this.z != teleport.z) {
            return false;
        }
        if (this.entity != null) {
            if (this.entity.equals((Object)teleport.entity)) {
                return (this.networkOwner != null) ? this.networkOwner.equals(teleport.networkOwner) : (teleport.networkOwner == null);
            }
        }
        else if (teleport.entity == null) {
            return (this.networkOwner != null) ? this.networkOwner.equals(teleport.networkOwner) : (teleport.networkOwner == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = this.x;
        result = 31 * result + this.y;
        result = 31 * result + this.z;
        result = 31 * result + ((this.entity != null) ? this.entity.hashCode() : 0);
        result = 31 * result + ((this.networkOwner != null) ? this.networkOwner.hashCode() : 0);
        return result;
    }
}
