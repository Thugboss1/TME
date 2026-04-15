// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import forestry.apiculture.genetics.DefaultBeeModelProvider;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.ItemMeshDefinition;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.AlleleManager;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.api.apiculture.IAlleleBeeSpecies;
import java.util.Iterator;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.core.config.Config;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import forestry.core.utils.Translator;
import forestry.apiculture.genetics.BeeGenome;
import forestry.api.genetics.IAlleleSpecies;
import javax.annotation.Nonnull;
import forestry.apiculture.genetics.BeeDefinition;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.IBee;
import net.minecraft.item.ItemStack;
import forestry.api.core.Tabs;
import forestry.api.apiculture.EnumBeeType;
import forestry.core.items.IColoredItem;
import forestry.core.genetics.ItemGE;

public class ItemBeeGE extends ItemGE implements IColoredItem
{
    private final EnumBeeType type;
    
    public ItemBeeGE(final EnumBeeType type) {
        super(Tabs.tabApiculture);
        this.type = type;
        if (type != EnumBeeType.DRONE) {
            this.func_77625_d(1);
        }
    }
    
    @Nonnull
    @Override
    public IBee getIndividual(final ItemStack itemstack) {
        IBee individual = BeeManager.beeRoot.getMember(itemstack);
        if (individual == null) {
            individual = BeeDefinition.FOREST.getIndividual();
        }
        return individual;
    }
    
    @Override
    protected IAlleleSpecies getSpecies(final ItemStack itemStack) {
        return BeeGenome.getSpecies(itemStack);
    }
    
    public String func_77653_i(final ItemStack itemstack) {
        if (itemstack.func_77978_p() == null) {
            return super.func_77653_i(itemstack);
        }
        final IBee individual = this.getIndividual(itemstack);
        final String customBeeKey = "for.bees.custom." + this.type.getName() + "." + individual.getGenome().getPrimary().getUnlocalizedName().replace("bees.species.", "");
        if (Translator.canTranslateToLocal(customBeeKey)) {
            return Translator.translateToLocal(customBeeKey);
        }
        final String beeGrammar = Translator.translateToLocal("for.bees.grammar." + this.type.getName());
        final String beeSpecies = individual.getDisplayName();
        final String beeType = Translator.translateToLocal("for.bees.grammar." + this.type.getName() + ".type");
        return beeGrammar.replaceAll("%SPECIES", beeSpecies).replaceAll("%TYPE", beeType);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack itemstack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        if (itemstack.func_77978_p() == null) {
            return;
        }
        if (this.type != EnumBeeType.DRONE) {
            final IBee individual = this.getIndividual(itemstack);
            if (individual.isNatural()) {
                list.add(TextFormatting.YELLOW + TextFormatting.ITALIC.toString() + Translator.translateToLocal("for.bees.stock.pristine"));
            }
            else {
                list.add(TextFormatting.YELLOW + Translator.translateToLocal("for.bees.stock.ignoble"));
            }
        }
        super.func_77624_a(itemstack, world, list, flag);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            this.addCreativeItems(subItems, true);
        }
    }
    
    public void addCreativeItems(final NonNullList<ItemStack> subItems, final boolean hideSecrets) {
        for (final IBee bee : BeeManager.beeRoot.getIndividualTemplates()) {
            if (hideSecrets && bee.isSecret() && !Config.isDebug) {
                continue;
            }
            final ItemStack beeStack = BeeManager.beeRoot.getMemberStack(bee, this.type);
            if (beeStack.func_190926_b()) {
                continue;
            }
            subItems.add((Object)beeStack);
        }
    }
    
    @Override
    public int getColorFromItemstack(final ItemStack itemstack, final int tintIndex) {
        if (itemstack.func_77978_p() != null) {
            final IAlleleBeeSpecies species = BeeGenome.getSpecies(itemstack);
            return species.getSpriteColour(tintIndex);
        }
        if (tintIndex == 1) {
            return 16768022;
        }
        return 16777215;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        for (final IAllele allele : AlleleManager.alleleRegistry.getRegisteredAlleles().values()) {
            if (allele instanceof IAlleleBeeSpecies) {
                ((IAlleleBeeSpecies)allele).registerModels(item, manager);
            }
        }
        manager.registerItemModel(item, (ItemMeshDefinition)new BeeMeshDefinition());
    }
    
    public final EnumBeeType getType() {
        return this.type;
    }
    
    @SideOnly(Side.CLIENT)
    private class BeeMeshDefinition implements ItemMeshDefinition
    {
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            if (!stack.func_77942_o()) {
                return DefaultBeeModelProvider.instance.getModel(ItemBeeGE.this.type);
            }
            final IAlleleBeeSpecies species = (IAlleleBeeSpecies)ItemBeeGE.this.getSpecies(stack);
            return species.getModel(ItemBeeGE.this.type);
        }
    }
}
