// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Collections;
import java.util.Collection;

public interface IBreedingTracker
{
    String getModeName();
    
    void setModeName(final String p0);
    
    int getSpeciesBred();
    
    void registerBirth(final IIndividual p0);
    
    void registerPickup(final IIndividual p0);
    
    void registerSpecies(final IAlleleSpecies p0);
    
    void registerMutation(final IMutation p0);
    
    boolean isDiscovered(final IMutation p0);
    
    boolean isDiscovered(final IAlleleSpecies p0);
    
    default Collection<String> getDiscoveredSpecies() {
        return (Collection<String>)Collections.emptyList();
    }
    
    void researchMutation(final IMutation p0);
    
    boolean isResearched(final IMutation p0);
    
    void synchToPlayer(final EntityPlayer p0);
    
    void decodeFromNBT(final NBTTagCompound p0);
    
    void encodeToNBT(final NBTTagCompound p0);
}
