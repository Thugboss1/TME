// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.genetics;

import forestry.api.genetics.ISpeciesRoot;
import net.minecraft.nbt.NBTBase;
import binnie.core.Binnie;
import binnie.core.api.genetics.IBreedingSystem;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.genetics.Gene;
import net.minecraft.item.ItemStack;
import binnie.core.api.genetics.IGene;
import forestry.api.core.INbtWritable;

public class GeneItem implements INbtWritable, IGeneItem
{
    private IGene gene;
    
    public GeneItem(final IGene gene) {
        this.gene = gene;
    }
    
    @Nullable
    public static GeneItem create(final ItemStack stack) {
        final NBTTagCompound tagCompound = stack.func_77978_p();
        if (tagCompound != null && tagCompound.func_150297_b("gene", 10)) {
            final NBTTagCompound geneNbt = tagCompound.func_74775_l("gene");
            final Gene gene = Gene.create(geneNbt);
            return new GeneItem(gene);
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
    
    public int getColor(final int renderPass) {
        if (renderPass == 2) {
            return this.getBreedingSystem().getColour();
        }
        return 16777215;
    }
    
    @SideOnly(Side.CLIENT)
    public void getInfo(final List<String> list) {
        final String chromosomeName = this.getBreedingSystem().getChromosomeName(this.gene.getChromosome());
        list.add(TextFormatting.GOLD + chromosomeName + TextFormatting.GRAY + ": " + this.gene.getName());
    }
    
    public IBreedingSystem getBreedingSystem() {
        return Binnie.GENETICS.getSystem(this.gene.getSpeciesRoot());
    }
    
    public IGene getGene() {
        return this.gene;
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        final NBTTagCompound geneNBT = this.gene.getNBTTagCompound();
        nbt.func_74782_a("gene", (NBTBase)geneNBT);
        return nbt;
    }
    
    public ISpeciesRoot getSpeciesRoot() {
        return this.gene.getSpeciesRoot();
    }
    
    public void addGene(final IGene gene) {
        this.gene = gene;
    }
}
