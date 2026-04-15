// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.entity.IEntityLivingBase;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.block.IBlockState;
import crafttweaker.api.event.LivingDestroyBlockEvent;

public class MCLivingDestroyBlockEvent implements LivingDestroyBlockEvent
{
    private net.minecraftforge.event.entity.living.LivingDestroyBlockEvent event;
    
    public MCLivingDestroyBlockEvent(final net.minecraftforge.event.entity.living.LivingDestroyBlockEvent event) {
        this.event = event;
    }
    
    @Override
    public IBlockState getState() {
        return CraftTweakerMC.getBlockState(this.event.getState());
    }
    
    @Override
    public boolean isCanceled() {
        return this.event.isCanceled();
    }
    
    @Override
    public void setCanceled(final boolean canceled) {
        this.event.setCanceled(canceled);
    }
    
    @Override
    public IBlockPos getPosition() {
        return CraftTweakerMC.getIBlockPos(this.event.getPos());
    }
    
    @Override
    public IEntityLivingBase getEntityLivingBase() {
        return CraftTweakerMC.getIEntityLivingBase(this.event.getEntityLiving());
    }
}
