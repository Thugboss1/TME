// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics;

import binnie.botany.api.genetics.IAlleleFlowerColor;
import java.awt.Color;
import forestry.api.genetics.IMutation;
import binnie.botany.api.BotanyAPI;
import binnie.botany.api.genetics.IFlowerMutationBuilder;
import forestry.api.genetics.IAllele;
import binnie.botany.api.genetics.IAlleleFlowerSpecies;
import binnie.botany.genetics.allele.AlleleFlowerSpecies;
import binnie.botany.models.FlowerSpriteManager;
import binnie.botany.api.genetics.IAlleleFlowerSpeciesBuilder;
import binnie.botany.api.genetics.IFlowerType;
import forestry.api.genetics.IClassification;
import binnie.botany.api.genetics.IFlowerFactory;

public class FlowerFactory implements IFlowerFactory
{
    @Override
    public IAlleleFlowerSpeciesBuilder createSpecies(final String modId, final String uid, final String unlocalizedName, final String authority, final String unlocalizedDescription, final boolean isDominant, final IClassification branch, final String binomial, final IFlowerType flowerType) {
        FlowerSpriteManager.initSprites(flowerType);
        return new AlleleFlowerSpecies(modId, uid, unlocalizedName, authority, unlocalizedDescription, isDominant, branch, binomial, flowerType);
    }
    
    @Override
    public IFlowerMutationBuilder createMutation(final IAlleleFlowerSpecies allele0, final IAlleleFlowerSpecies allele1, final IAllele[] result, final int chance) {
        final FlowerMutation mutation = new FlowerMutation(allele0, allele1, result, chance);
        BotanyAPI.flowerRoot.registerMutation((IMutation)mutation);
        return mutation;
    }
    
    @Override
    public IAlleleFlowerColor createFlowerColorAllele(final String uid, final int id, final Color color, final Color colorWilted, final String name, final String unlocalizedName, final boolean isDominant) {
        return new AlleleFlowerColor(uid, id, color, colorWilted, name, unlocalizedName, isDominant);
    }
}
