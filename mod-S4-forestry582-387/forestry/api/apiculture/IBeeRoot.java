// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.IGenome;
import java.util.List;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import forestry.api.genetics.IAllele;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.ISpeciesRoot;

public interface IBeeRoot extends ISpeciesRoot
{
    boolean isMember(final ItemStack p0);
    
    @Nullable
    IBee getMember(final ItemStack p0);
    
    IBee getMember(final NBTTagCompound p0);
    
    IBee templateAsIndividual(final IAllele[] p0);
    
    IBee templateAsIndividual(final IAllele[] p0, final IAllele[] p1);
    
    IBeeGenome templateAsGenome(final IAllele[] p0);
    
    IBeeGenome templateAsGenome(final IAllele[] p0, final IAllele[] p1);
    
    IApiaristTracker getBreedingTracker(final World p0, @Nullable final GameProfile p1);
    
    @Nullable
    EnumBeeType getType(final ItemStack p0);
    
    boolean isDrone(final ItemStack p0);
    
    boolean isMated(final ItemStack p0);
    
    IBee getBee(final IBeeGenome p0);
    
    IBee getBee(final World p0, final IBeeGenome p1, final IBee p2);
    
    List<IBee> getIndividualTemplates();
    
    List<IBeeMutation> getMutations(final boolean p0);
    
    void resetBeekeepingMode();
    
    List<IBeekeepingMode> getBeekeepingModes();
    
    IBeekeepingMode getBeekeepingMode(final World p0);
    
    @Nullable
    IBeekeepingMode getBeekeepingMode(final String p0);
    
    void registerBeekeepingMode(final IBeekeepingMode p0);
    
    void setBeekeepingMode(final World p0, final IBeekeepingMode p1);
    
    IBeekeepingLogic createBeekeepingLogic(final IBeeHousing p0);
    
    IBeeModifier createBeeHousingModifier(final IBeeHousing p0);
    
    IBeeListener createBeeHousingListener(final IBeeHousing p0);
}
