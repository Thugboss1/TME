// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.genetics.IMutation;
import forestry.api.genetics.IAlleleSpecies;
import com.mojang.authlib.GameProfile;
import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.ISpeciesRoot;
import net.minecraftforge.fml.common.eventhandler.Event;

public abstract class ForestryEvent extends Event
{
    private abstract static class BreedingEvent extends ForestryEvent
    {
        public final ISpeciesRoot root;
        public final IBreedingTracker tracker;
        public final GameProfile username;
        
        private BreedingEvent(final ISpeciesRoot root, final GameProfile username, final IBreedingTracker tracker) {
            this.root = root;
            this.username = username;
            this.tracker = tracker;
        }
    }
    
    public static class SpeciesDiscovered extends BreedingEvent
    {
        public final IAlleleSpecies species;
        
        public SpeciesDiscovered(final ISpeciesRoot root, final GameProfile username, final IAlleleSpecies species, final IBreedingTracker tracker) {
            super(root, username, tracker);
            this.species = species;
        }
    }
    
    public static class MutationDiscovered extends BreedingEvent
    {
        public final IMutation allele;
        
        public MutationDiscovered(final ISpeciesRoot root, final GameProfile username, final IMutation allele, final IBreedingTracker tracker) {
            super(root, username, tracker);
            this.allele = allele;
        }
    }
    
    public static class SyncedBreedingTracker extends ForestryEvent
    {
        public final IBreedingTracker tracker;
        public final EntityPlayer player;
        
        public SyncedBreedingTracker(final IBreedingTracker tracker, final EntityPlayer player) {
            this.tracker = tracker;
            this.player = player;
        }
    }
    
    @Deprecated
    public static class PreInit extends ForestryEvent
    {
        public Object instance;
        public final FMLPreInitializationEvent event;
        
        public PreInit(final Object instance, final FMLPreInitializationEvent event) {
            this.instance = instance;
            this.event = event;
        }
    }
}
