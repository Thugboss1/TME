// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.roles.companion;

import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.monster.EntityCreeper;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;

public class CompanionGuard extends CompanionJobInterface
{
    public boolean isStanding;
    
    public CompanionGuard() {
        this.isStanding = false;
    }
    
    @Override
    public NBTTagCompound getNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74757_a("CompanionGuardStanding", this.isStanding);
        return compound;
    }
    
    @Override
    public void setNBT(final NBTTagCompound compound) {
        this.isStanding = compound.func_74767_n("CompanionGuardStanding");
    }
    
    public boolean isEntityApplicable(final Entity entity) {
        return !(entity instanceof EntityPlayer) && !(entity instanceof EntityNPCInterface) && !(entity instanceof EntityCreeper) && entity instanceof IMob;
    }
    
    @Override
    public boolean isSelfSufficient() {
        return this.isStanding;
    }
}
