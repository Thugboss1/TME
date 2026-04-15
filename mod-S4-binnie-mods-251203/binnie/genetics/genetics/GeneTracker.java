// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.genetics;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import forestry.api.genetics.IAllele;
import net.minecraft.nbt.NBTTagList;
import forestry.api.genetics.IChromosomeType;
import java.util.Iterator;
import binnie.core.genetics.Gene;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleManager;
import binnie.core.network.packet.MessageBase;
import binnie.core.network.packet.MessageNBT;
import binnie.genetics.core.GeneticsPacket;
import binnie.genetics.Genetics;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import binnie.core.api.genetics.IGene;
import java.util.ArrayList;
import net.minecraft.world.storage.WorldSavedData;

public class GeneTracker extends WorldSavedData
{
    private final ArrayList<IGene> discoveredGenes;
    @Nullable
    private GameProfile username;
    
    public GeneTracker(final String s, @Nullable final GameProfile username) {
        super(s);
        this.discoveredGenes = new ArrayList<IGene>();
        this.username = username;
    }
    
    public GeneTracker(final String s) {
        this(s, null);
    }
    
    protected static GeneTracker getCommonTracker(final EntityPlayer player) {
        return getTracker(player.field_70170_p, null);
    }
    
    public static GeneTracker getTracker(final World world, @Nullable final GameProfile player) {
        final String filename = "GeneTracker." + ((player == null) ? "common" : player.getId());
        GeneTracker tracker = (GeneTracker)world.func_72943_a((Class)GeneTracker.class, filename);
        if (tracker == null) {
            tracker = new GeneTracker(filename, player);
            world.func_72823_a(filename, (WorldSavedData)tracker);
        }
        else {
            tracker.username = player;
        }
        return tracker;
    }
    
    public void synchToPlayer(final EntityPlayer player) {
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        this.func_189551_b(nbttagcompound);
        Genetics.proxy.sendToPlayer(new MessageNBT(GeneticsPacket.GENE_TRACKER_SYNC.ordinal(), nbttagcompound), player);
    }
    
    public void func_76184_a(final NBTTagCompound nbt) {
        for (final ISpeciesRoot root : AlleleManager.alleleRegistry.getSpeciesRoot().values()) {
            if (!nbt.func_74764_b(root.getUID())) {
                continue;
            }
            final NBTTagCompound nbtRoot = nbt.func_74775_l(root.getUID());
            for (final IChromosomeType chromo : root.getKaryotype()) {
                if (nbtRoot.func_74764_b(String.valueOf(chromo.ordinal()))) {
                    final NBTTagList nbtChromo = nbtRoot.func_150295_c(String.valueOf(chromo.ordinal()), 8);
                    for (int i = 0; i < nbtChromo.func_74745_c(); ++i) {
                        final String uid = nbtChromo.func_150307_f(i);
                        final IAllele allele = AlleleManager.alleleRegistry.getAllele(uid);
                        if (allele != null) {
                            final Gene gene = new Gene(allele, chromo, root);
                            if (!this.discoveredGenes.contains(gene)) {
                                this.discoveredGenes.add(gene);
                            }
                        }
                    }
                }
            }
        }
    }
    
    public NBTTagCompound func_189551_b(final NBTTagCompound nbt) {
        for (final ISpeciesRoot root : AlleleManager.alleleRegistry.getSpeciesRoot().values()) {
            final NBTTagCompound nbtRoot = new NBTTagCompound();
            for (final IChromosomeType chromo : root.getKaryotype()) {
                final NBTTagList nbtChromo = new NBTTagList();
                for (final IGene gene : this.discoveredGenes) {
                    if (gene.getSpeciesRoot() == root && gene.getChromosome() == chromo) {
                        nbtChromo.func_74742_a((NBTBase)new NBTTagString(gene.getAllele().getUID()));
                    }
                }
                nbtRoot.func_74782_a(String.valueOf(chromo.ordinal()), (NBTBase)nbtChromo);
            }
            nbt.func_74782_a(root.getUID(), (NBTBase)nbtRoot);
        }
        return nbt;
    }
    
    public void registerGene(final IGene iGene) {
        if (!this.discoveredGenes.contains(iGene)) {
            this.discoveredGenes.add(iGene);
        }
        this.func_76185_a();
    }
    
    public int getGenesSequenced() {
        return this.discoveredGenes.size();
    }
    
    public boolean isSequenced(final Gene gene) {
        return this.discoveredGenes.contains(gene);
    }
}
