// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.entity;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class PortalState implements IPortalState, INBTSerializable<NBTTagCompound>
{
    private boolean portal;
    
    @Override
    public boolean isInPortal() {
        return this.portal;
    }
    
    @Override
    public void setInPortal(final boolean inPortal) {
        this.portal = inPortal;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.portal = nbt.func_74767_n("inPortal");
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74757_a("inPortal", this.portal);
        return tag;
    }
}
