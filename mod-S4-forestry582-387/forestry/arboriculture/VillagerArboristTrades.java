// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture;

import forestry.api.genetics.IIndividual;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IAlleleSpecies;
import java.util.ArrayList;
import forestry.api.genetics.AlleleManager;
import forestry.api.arboriculture.EnumGermlingType;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import forestry.api.arboriculture.IWoodType;
import forestry.api.arboriculture.WoodBlockKind;
import forestry.api.arboriculture.TreeManager;
import forestry.api.arboriculture.EnumForestryWoodType;
import java.util.Random;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.entity.IMerchant;
import javax.annotation.Nullable;
import net.minecraft.entity.passive.EntityVillager;

public class VillagerArboristTrades
{
    public static class GiveLogsForEmeralds implements EntityVillager.ITradeList
    {
        @Nullable
        public final EntityVillager.PriceInfo emeraldPriceInfo;
        @Nullable
        public final EntityVillager.PriceInfo sellInfo;
        
        public GiveLogsForEmeralds(@Nullable final EntityVillager.PriceInfo emeraldPriceInfo, @Nullable final EntityVillager.PriceInfo sellInfo) {
            this.emeraldPriceInfo = emeraldPriceInfo;
            this.sellInfo = sellInfo;
        }
        
        public void func_190888_a(final IMerchant p_190888_1_, final MerchantRecipeList recipeList, final Random random) {
            int i = 1;
            if (this.sellInfo != null) {
                i = this.sellInfo.func_179412_a(random);
            }
            int j = 1;
            if (this.emeraldPriceInfo != null) {
                j = this.emeraldPriceInfo.func_179412_a(random);
            }
            final EnumForestryWoodType woodType = EnumForestryWoodType.getRandom(random);
            final ItemStack sellStack = TreeManager.woodAccess.getStack(woodType, WoodBlockKind.LOG, false);
            sellStack.func_190920_e(i);
            final ItemStack emeralds = new ItemStack(Items.field_151166_bC, j);
            recipeList.add((Object)new MerchantRecipe(emeralds, sellStack));
        }
    }
    
    public static class GivePlanksForEmeralds implements EntityVillager.ITradeList
    {
        @Nullable
        public final EntityVillager.PriceInfo emeraldPriceInfo;
        @Nullable
        public final EntityVillager.PriceInfo sellInfo;
        
        public GivePlanksForEmeralds(@Nullable final EntityVillager.PriceInfo emeraldPriceInfo, @Nullable final EntityVillager.PriceInfo sellInfo) {
            this.emeraldPriceInfo = emeraldPriceInfo;
            this.sellInfo = sellInfo;
        }
        
        public void func_190888_a(final IMerchant p_190888_1_, final MerchantRecipeList recipeList, final Random random) {
            int i = 1;
            if (this.sellInfo != null) {
                i = this.sellInfo.func_179412_a(random);
            }
            int j = 1;
            if (this.emeraldPriceInfo != null) {
                j = this.emeraldPriceInfo.func_179412_a(random);
            }
            final EnumForestryWoodType woodType = EnumForestryWoodType.getRandom(random);
            final ItemStack sellStack = TreeManager.woodAccess.getStack(woodType, WoodBlockKind.PLANKS, false);
            sellStack.func_190920_e(i);
            final ItemStack emeralds = new ItemStack(Items.field_151166_bC, j);
            recipeList.add((Object)new MerchantRecipe(emeralds, sellStack));
        }
    }
    
    public static class GivePollenForEmeralds implements EntityVillager.ITradeList
    {
        @Nullable
        public final EntityVillager.PriceInfo emeraldPriceInfo;
        @Nullable
        public final EntityVillager.PriceInfo sellInfo;
        private final EnumGermlingType type;
        private final int maxComplexity;
        
        public GivePollenForEmeralds(@Nullable final EntityVillager.PriceInfo emeraldPriceInfo, @Nullable final EntityVillager.PriceInfo sellInfo, final EnumGermlingType type, final int maxComplexity) {
            this.emeraldPriceInfo = emeraldPriceInfo;
            this.sellInfo = sellInfo;
            this.type = type;
            this.maxComplexity = maxComplexity;
        }
        
        public void func_190888_a(final IMerchant p_190888_1_, final MerchantRecipeList recipeList, final Random random) {
            int i = 1;
            if (this.sellInfo != null) {
                i = this.sellInfo.func_179412_a(random);
            }
            int j = 1;
            if (this.emeraldPriceInfo != null) {
                j = this.emeraldPriceInfo.func_179412_a(random);
            }
            final IChromosomeType treeSpeciesType = TreeManager.treeRoot.getSpeciesChromosomeType();
            final Collection<IAllele> registeredSpecies = AlleleManager.alleleRegistry.getRegisteredAlleles(treeSpeciesType);
            final List<IAlleleSpecies> potentialSpecies = new ArrayList<IAlleleSpecies>();
            for (final IAllele allele : registeredSpecies) {
                if (allele instanceof IAlleleSpecies) {
                    final IAlleleSpecies species = (IAlleleSpecies)allele;
                    if (species.getComplexity() > this.maxComplexity) {
                        continue;
                    }
                    potentialSpecies.add(species);
                }
            }
            if (potentialSpecies.isEmpty()) {
                return;
            }
            final IAlleleSpecies chosenSpecies = potentialSpecies.get(random.nextInt(potentialSpecies.size()));
            final IAllele[] template = TreeManager.treeRoot.getTemplate(chosenSpecies);
            final IIndividual individual = TreeManager.treeRoot.templateAsIndividual(template);
            final ItemStack sellStack = TreeManager.treeRoot.getMemberStack(individual, this.type);
            sellStack.func_190920_e(i);
            final ItemStack emeralds = new ItemStack(Items.field_151166_bC, j);
            recipeList.add((Object)new MerchantRecipe(emeralds, sellStack));
        }
    }
}
