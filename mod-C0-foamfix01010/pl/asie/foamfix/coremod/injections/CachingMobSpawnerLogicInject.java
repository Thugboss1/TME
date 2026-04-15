// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.injections;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import pl.asie.foamfix.shared.FoamFixShared;
import pl.asie.foamfix.api.IFoamFixMobSpawnerLogic;
import net.minecraft.tileentity.MobSpawnerBaseLogic;

public class CachingMobSpawnerLogicInject extends MobSpawnerBaseLogic implements IFoamFixMobSpawnerLogic
{
    private boolean foamfix_activatedCache;
    private int foamfix_activatedCachePESize;
    private long foamfix_activatedCacheTime;
    private boolean foamfix_forcedCache;
    private long foamfix_forcedCacheTime;
    
    public boolean func_98279_f() {
        final World world = this.func_98271_a();
        final int peSize = world.field_73010_i.size();
        final long time = world.func_82737_E();
        if (time == this.foamfix_forcedCacheTime) {
            return this.foamfix_forcedCache;
        }
        if (peSize != this.foamfix_activatedCachePESize) {
            this.foamfix_activatedCacheTime = 0L;
        }
        if (time < this.foamfix_activatedCacheTime) {
            return this.foamfix_activatedCache;
        }
        this.foamfix_activatedCacheTime = time + (world.field_73012_v.nextInt() & 0x1) + FoamFixShared.config.geMobSpawnerCheckSpeed;
        this.foamfix_activatedCachePESize = peSize;
        return this.foamfix_activatedCache = this.isActivated_foamfix_old();
    }
    
    public boolean isActivated_foamfix_old() {
        return false;
    }
    
    public void func_98267_a(final int id) {
    }
    
    public World func_98271_a() {
        return null;
    }
    
    public BlockPos func_177221_b() {
        return null;
    }
    
    public boolean forceSpawnActivationFlag(final boolean value) {
        final World world = this.func_98271_a();
        final long time = world.func_82737_E();
        this.foamfix_forcedCacheTime = time;
        this.foamfix_forcedCache = value;
        return true;
    }
}
