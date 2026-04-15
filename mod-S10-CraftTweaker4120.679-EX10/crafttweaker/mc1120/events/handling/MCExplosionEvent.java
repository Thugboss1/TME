// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.mc1120.world.MCExplosion;
import crafttweaker.api.world.IExplosion;
import crafttweaker.api.world.IWorld;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.util.math.BlockPos;
import crafttweaker.api.world.IBlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.event.world.ExplosionEvent;
import crafttweaker.api.event.IExplosionEvent;

public class MCExplosionEvent implements IExplosionEvent
{
    private ExplosionEvent event;
    private Vec3d pos;
    private IBlockPos blockPos;
    
    public MCExplosionEvent(final ExplosionEvent event) {
        this.event = event;
        this.pos = event.getExplosion().getPosition();
        this.blockPos = CraftTweakerMC.getIBlockPos(new BlockPos(this.pos));
    }
    
    @Override
    public IWorld getWorld() {
        return CraftTweakerMC.getIWorld(this.event.getWorld());
    }
    
    @Override
    public IExplosion getExplosion() {
        return new MCExplosion(this.event.getExplosion());
    }
    
    @Override
    public IBlockPos getPosition() {
        return this.blockPos;
    }
    
    @Override
    public double getX() {
        return this.pos.field_72450_a;
    }
    
    @Override
    public double getY() {
        return this.pos.field_72448_b;
    }
    
    @Override
    public double getZ() {
        return this.pos.field_72449_c;
    }
}
