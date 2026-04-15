// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.util.ITeleporter;

public class DimensionalFractureTeleporter implements ITeleporter
{
    protected BlockPos pos;
    
    public DimensionalFractureTeleporter(final BlockPos destination) {
        this.pos = destination;
    }
    
    public void placeEntity(final World world, final Entity entity, final float yaw) {
        if (entity instanceof EntityPlayerMP) {
            ((EntityPlayerMP)entity).field_71135_a.func_147364_a(this.pos.func_177958_n() + 0.5, (double)this.pos.func_177956_o(), this.pos.func_177952_p() + 0.5, yaw, entity.field_70125_A);
        }
        else {
            entity.func_70012_b(this.pos.func_177958_n() + 0.5, (double)this.pos.func_177956_o(), this.pos.func_177952_p() + 0.5, yaw, entity.field_70125_A);
        }
    }
    
    public boolean isVanilla() {
        return false;
    }
}
