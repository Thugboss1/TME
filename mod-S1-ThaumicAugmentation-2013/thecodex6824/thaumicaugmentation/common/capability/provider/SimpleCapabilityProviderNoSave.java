// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.capability.provider;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.capabilities.Capability;

public class SimpleCapabilityProviderNoSave<C> extends SimpleCapabilityProvider<C>
{
    public SimpleCapabilityProviderNoSave(final C inst, final Capability<C> c) {
        super(inst, c);
    }
    
    @Override
    public void deserializeNBT(final NBTTagCompound nbt) {
    }
    
    @Override
    public NBTTagCompound serializeNBT() {
        return new NBTTagCompound();
    }
}
