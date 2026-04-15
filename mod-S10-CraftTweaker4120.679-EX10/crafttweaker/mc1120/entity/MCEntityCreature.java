// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IBlockPos;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityCreature;
import crafttweaker.api.entity.IEntityCreature;

public class MCEntityCreature extends MCEntityLiving implements IEntityCreature
{
    private final EntityCreature entityCreature;
    
    public MCEntityCreature(final EntityCreature entity) {
        super((EntityLiving)entity);
        this.entityCreature = entity;
    }
    
    @Override
    public boolean hasPath() {
        return this.entityCreature.func_70781_l();
    }
    
    @Override
    public boolean isWithinHomeDistance() {
        return this.entityCreature.func_110173_bK();
    }
    
    @Override
    public boolean isPositionWithinHomeDistance(final IBlockPos pos) {
        return this.entityCreature.func_180485_d(CraftTweakerMC.getBlockPos(pos));
    }
    
    @Override
    public void setHomePositionAndDistance(final IBlockPos pos, final int distance) {
        this.entityCreature.func_175449_a(CraftTweakerMC.getBlockPos(pos), distance);
    }
    
    @Override
    public IBlockPos getHomePosition() {
        return CraftTweakerMC.getIBlockPos(this.entityCreature.func_180486_cf());
    }
    
    @Override
    public float getMaximumHomeDistance() {
        return this.entityCreature.func_110174_bM();
    }
    
    @Override
    public void detachHome() {
        this.entityCreature.func_110177_bN();
    }
    
    @Override
    public boolean hasHome() {
        return this.entityCreature.func_110175_bO();
    }
}
