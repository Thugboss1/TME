// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.genetics;

import forestry.api.genetics.ISpeciesRoot;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import binnie.core.genetics.Gene;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import binnie.core.Binnie;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import binnie.core.util.I18N;
import java.util.Collection;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.text.TextFormatting;
import binnie.core.api.genetics.IBreedingSystem;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import binnie.core.api.genetics.IGene;
import java.util.List;
import forestry.api.core.INbtWritable;
import forestry.api.core.INbtReadable;

public class GeneArrayItem implements INbtReadable, INbtWritable, IGeneItem
{
    private static final String GENES_NBT = "genes";
    private final List<IGene> genes;
    
    public GeneArrayItem(final ItemStack stack) {
        this.genes = new ArrayList<IGene>();
        this.readFromNBT(stack.func_77978_p());
    }
    
    public GeneArrayItem(final IGene gene) {
        this.genes = new ArrayList<IGene>();
        this.addGene(gene);
    }
    
    public GeneArrayItem() {
        this.genes = new ArrayList<IGene>();
    }
    
    public int getColor(final int renderPass) {
        if (renderPass == 2) {
            final IBreedingSystem breedingSystem = this.getBreedingSystem();
            if (breedingSystem != null) {
                return breedingSystem.getColour();
            }
        }
        return 16777215;
    }
    
    @SideOnly(Side.CLIENT)
    public void getInfo(final List<String> list) {
        final List<String> totalList = new ArrayList<String>();
        final IBreedingSystem breedingSystem = this.getBreedingSystem();
        if (breedingSystem != null) {
            for (final IGene gene : this.genes) {
                final String chromosomeName = breedingSystem.getChromosomeName(gene.getChromosome());
                totalList.add(TextFormatting.GOLD + chromosomeName + TextFormatting.GRAY + ": " + gene.getName());
            }
        }
        if (totalList.size() < 4 || GuiScreen.func_146272_n()) {
            list.addAll(totalList);
        }
        else {
            list.add(totalList.get(0));
            list.add(totalList.get(1));
            list.add(totalList.size() - 2 + " " + I18N.localise("genetics.item.gene.more.genes"));
        }
    }
    
    @Nullable
    public IBreedingSystem getBreedingSystem() {
        if (this.genes.isEmpty()) {
            return null;
        }
        final IBreedingSystem system = Binnie.GENETICS.getSystem(this.genes.get(0).getSpeciesRoot().getUID());
        return (system == null) ? Binnie.GENETICS.getActiveSystems().iterator().next() : system;
    }
    
    public List<IGene> getGenes() {
        return this.genes;
    }
    
    public void readFromNBT(@Nullable final NBTTagCompound nbt) {
        this.genes.clear();
        if (nbt == null) {
            return;
        }
        final NBTTagList list = nbt.func_150295_c("genes", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final Gene gene = Gene.create(list.func_150305_b(i));
            this.genes.add(gene);
        }
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.genes.isEmpty()) {
            return nbt;
        }
        final NBTTagList list = new NBTTagList();
        for (final IGene gene : this.genes) {
            list.func_74742_a((NBTBase)gene.getNBTTagCompound());
        }
        nbt.func_74782_a("genes", (NBTBase)list);
        return nbt;
    }
    
    @Nullable
    public ISpeciesRoot getSpeciesRoot() {
        if (this.genes.isEmpty()) {
            return null;
        }
        return this.genes.get(0).getSpeciesRoot();
    }
    
    @Nullable
    public IGene getGene(final int chromosome) {
        for (final IGene gene : this.genes) {
            if (gene.getChromosome().ordinal() == chromosome) {
                return gene;
            }
        }
        return null;
    }
    
    public void writeToItem(final ItemStack stack) {
        NBTTagCompound nbt = stack.func_77978_p();
        if (nbt == null) {
            nbt = new NBTTagCompound();
        }
        this.writeToNBT(nbt);
        stack.func_77982_d(nbt);
    }
    
    public void addGene(final IGene gene) {
        if (this.getGene(gene.getChromosome().ordinal()) != null) {
            this.genes.remove(this.getGene(gene.getChromosome().ordinal()));
        }
        this.genes.add(gene);
    }
}
