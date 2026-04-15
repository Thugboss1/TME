// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.world;

import java.util.Objects;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.util.math.Vec3d;
import crafttweaker.mc1120.player.MCPlayer;
import net.minecraft.entity.player.EntityPlayer;
import java.util.AbstractMap;
import crafttweaker.api.world.IVector3d;
import crafttweaker.api.player.IPlayer;
import java.util.Map;
import net.minecraft.util.math.BlockPos;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.api.world.IBlockPos;
import java.util.List;
import crafttweaker.mc1120.util.MCPosition3f;
import crafttweaker.api.util.Position3f;
import crafttweaker.mc1120.entity.MCEntityLivingBase;
import crafttweaker.api.entity.IEntityLivingBase;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IWorld;
import net.minecraft.world.Explosion;
import crafttweaker.api.world.IExplosion;

public class MCExplosion implements IExplosion
{
    private Explosion explosion;
    
    public MCExplosion(final Explosion explosion) {
        this.explosion = explosion;
    }
    
    @Override
    public IWorld getWorld() {
        return CraftTweakerMC.getIWorld(this.explosion.field_77287_j);
    }
    
    @Override
    public IEntityLivingBase getExplosivePlacedBy() {
        return new MCEntityLivingBase(this.explosion.func_94613_c());
    }
    
    @Override
    public Position3f getPosition() {
        return new MCPosition3f((float)this.explosion.getPosition().field_72450_a, (float)this.explosion.getPosition().field_72448_b, (float)this.explosion.getPosition().field_72449_c);
    }
    
    @Override
    public List<IBlockPos> getAffectedBlockPositions() {
        return (List)this.explosion.func_180343_e().stream().map(MCBlockPos::new).collect(Collectors.toList());
    }
    
    @Override
    public void setAffectedBlockPositions(final List<IBlockPos> affectedBlockPositions) {
        this.explosion.field_77281_g = affectedBlockPositions.stream().filter(x -> x instanceof BlockPos).map(x -> x.getInternal()).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList());
    }
    
    @Override
    public void clearAffectedBlockPositions() {
        this.explosion.func_180342_d();
    }
    
    @Override
    public Map<IPlayer, IVector3d> getPlayerKnockbackMap() {
        return (Map)this.explosion.func_77277_b().entrySet().stream().map(e -> {
            new AbstractMap.SimpleEntry(new MCPlayer(e.getKey()), new MCVector3d(e.getValue()));
            return;
        }).collect(Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, (Function<? super Object, ?>)Map.Entry::getValue));
    }
    
    @Override
    public boolean onExplosionStart(final IWorld world) {
        return ForgeEventFactory.onExplosionStart(CraftTweakerMC.getWorld(world), this.explosion);
    }
    
    @Override
    public void doExplosionA() {
        this.explosion.func_77278_a();
    }
    
    @Override
    public void doExplosionB(final boolean spawnParticles) {
        this.explosion.func_77279_a(spawnParticles);
    }
    
    @Override
    public Object getInternal() {
        return this.explosion;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCExplosion that = (MCExplosion)o;
        return Objects.equals(this.explosion, that.explosion);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.explosion);
    }
}
