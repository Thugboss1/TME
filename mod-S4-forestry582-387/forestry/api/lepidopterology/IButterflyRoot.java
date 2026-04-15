// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.lepidopterology;

import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.IGenome;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLiving;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import forestry.api.genetics.IAllele;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.ISpeciesRoot;

public interface IButterflyRoot extends ISpeciesRoot
{
    boolean isMember(final ItemStack p0);
    
    @Nullable
    IButterfly getMember(final ItemStack p0);
    
    IButterfly getMember(final NBTTagCompound p0);
    
    IButterfly templateAsIndividual(final IAllele[] p0);
    
    IButterfly templateAsIndividual(final IAllele[] p0, final IAllele[] p1);
    
    IButterflyGenome templateAsGenome(final IAllele[] p0);
    
    IButterflyGenome templateAsGenome(final IAllele[] p0, final IAllele[] p1);
    
    ILepidopteristTracker getBreedingTracker(final World p0, @Nullable final GameProfile p1);
    
    EntityLiving spawnButterflyInWorld(final World p0, final IButterfly p1, final double p2, final double p3, final double p4);
    
    BlockPos plantCocoon(final World p0, final BlockPos p1, final IButterfly p2, final GameProfile p3, final int p4, final boolean p5);
    
    boolean isMated(final ItemStack p0);
    
    List<IButterfly> getIndividualTemplates();
    
    List<IButterflyMutation> getMutations(final boolean p0);
    
    @Nullable
    EnumFlutterType getType(final ItemStack p0);
}
