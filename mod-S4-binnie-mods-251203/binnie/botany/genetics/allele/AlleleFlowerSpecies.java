// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics.allele;

import forestry.api.genetics.IAlleleProperty;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import binnie.botany.api.genetics.EnumFlowerStage;
import binnie.botany.core.BotanyCore;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IAllele;
import binnie.botany.api.genetics.EnumFlowerChromosome;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.IClassification;
import binnie.botany.api.gardening.EnumMoisture;
import binnie.botany.api.gardening.EnumAcidity;
import binnie.botany.api.genetics.IFlowerType;
import binnie.botany.api.genetics.IAlleleFlowerSpeciesBuilder;
import binnie.botany.api.genetics.IAlleleFlowerSpecies;
import forestry.core.genetics.alleles.AlleleSpecies;

public class AlleleFlowerSpecies extends AlleleSpecies implements IAlleleFlowerSpecies, IAlleleFlowerSpeciesBuilder
{
    private final IFlowerType flowerType;
    private EnumAcidity acidity;
    private EnumMoisture moisture;
    
    public AlleleFlowerSpecies(final String modId, final String uid, final String unlocalizedName, final String authority, final String unlocalizedDescription, final boolean isDominant, final IClassification branch, final String binomial, final IFlowerType flowerType) {
        super(modId, uid, unlocalizedName, authority, unlocalizedDescription, isDominant, branch, binomial);
        this.acidity = EnumAcidity.NEUTRAL;
        this.moisture = EnumMoisture.NORMAL;
        this.flowerType = flowerType;
    }
    
    public IAlleleFlowerSpeciesBuilder setPH(final EnumAcidity acidity) {
        this.acidity = acidity;
        return this;
    }
    
    public IAlleleFlowerSpeciesBuilder setMoisture(final EnumMoisture moisture) {
        this.moisture = moisture;
        return this;
    }
    
    public IAlleleFlowerSpecies build() {
        AlleleManager.alleleRegistry.registerAllele((IAllele)this, new IChromosomeType[] { (IChromosomeType)EnumFlowerChromosome.SPECIES });
        return this;
    }
    
    public ISpeciesRoot getRoot() {
        return (ISpeciesRoot)BotanyCore.getFlowerRoot();
    }
    
    public IFlowerType getType() {
        return this.flowerType;
    }
    
    public EnumAcidity getPH() {
        return this.acidity;
    }
    
    public EnumMoisture getMoisture() {
        return this.moisture;
    }
    
    public int getSpriteColour(final int renderPass) {
        return 0;
    }
    
    public int getFlowerColor(final EnumFlowerStage type, final int renderPass) {
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    public ModelResourceLocation getFlowerModel(final EnumFlowerStage type, final boolean flowered) {
        return this.flowerType.getModel(type, flowered);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final Item item, final IModelManager manager, final EnumFlowerStage type) {
        this.flowerType.registerModels(item, manager, type);
    }
    
    public int compareTo(final IAlleleFlowerSpecies o) {
        return 0;
    }
}
