// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.jei;

import appeng.integration.abstraction.IJEI;
import appeng.integration.Integrations;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.recipe.IRecipeRegistryPlugin;
import appeng.items.parts.ItemFacade;
import java.util.List;
import java.util.ArrayList;
import appeng.api.features.IInscriberRecipe;
import com.google.common.collect.ImmutableList;
import appeng.api.config.CondenserOutput;
import java.util.Collection;
import com.google.common.collect.Lists;
import mezz.jei.api.recipe.IRecipeWrapperFactory;
import appeng.api.features.IGrinderRecipe;
import net.minecraft.item.ItemStack;
import appeng.api.definitions.IItemDefinition;
import appeng.api.definitions.IMaterials;
import appeng.core.localization.GuiText;
import appeng.core.features.AEFeature;
import appeng.core.AEConfig;
import appeng.api.definitions.IDefinitions;
import appeng.container.implementations.ContainerPatternTerm;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import net.minecraft.inventory.Container;
import appeng.container.implementations.ContainerCraftingTerm;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import java.util.Optional;
import net.minecraft.item.Item;
import appeng.api.AEApi;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.IModPlugin;

@mezz.jei.api.JEIPlugin
public class JEIPlugin implements IModPlugin
{
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
        final Optional<Item> maybeFacade = AEApi.instance().definitions().items().facade().maybeItem();
        maybeFacade.ifPresent(xva$0 -> rec$.useNbtForSubtypes(new Item[] { xva$0 }));
    }
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new GrinderRecipeCategory(registry.getJeiHelpers().getGuiHelper()) });
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new CondenserCategory(registry.getJeiHelpers().getGuiHelper()) });
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new InscriberRecipeCategory(registry.getJeiHelpers().getGuiHelper()) });
    }
    
    public void register(final IModRegistry registry) {
        final IDefinitions definitions = AEApi.instance().definitions();
        this.registerFacadeRecipe(definitions, registry);
        this.registerInscriberRecipes(definitions, registry);
        this.registerCondenserRecipes(definitions, registry);
        this.registerGrinderRecipes(definitions, registry);
        this.registerDescriptions(definitions, registry);
        registry.getRecipeTransferRegistry().addRecipeTransferHandler((IRecipeTransferHandler)new RecipeTransferHandler((Class<Container>)ContainerCraftingTerm.class), "minecraft.crafting");
        registry.getRecipeTransferRegistry().addRecipeTransferHandler((IRecipeTransferHandler)new RecipeTransferHandler((Class<Container>)ContainerPatternTerm.class), "minecraft.crafting");
    }
    
    private void registerDescriptions(final IDefinitions definitions, final IModRegistry registry) {
        final IMaterials materials = definitions.materials();
        String message;
        if (AEConfig.instance().isFeatureEnabled(AEFeature.CERTUS_QUARTZ_WORLD_GEN)) {
            message = GuiText.ChargedQuartz.getLocal() + "\n\n" + GuiText.ChargedQuartzFind.getLocal();
        }
        else {
            message = GuiText.ChargedQuartzFind.getLocal();
        }
        this.addDescription(registry, materials.certusQuartzCrystalCharged(), message);
        if (AEConfig.instance().isFeatureEnabled(AEFeature.METEORITE_WORLD_GEN)) {
            this.addDescription(registry, materials.logicProcessorPress(), GuiText.inWorldCraftingPresses.getLocal());
            this.addDescription(registry, materials.calcProcessorPress(), GuiText.inWorldCraftingPresses.getLocal());
            this.addDescription(registry, materials.engProcessorPress(), GuiText.inWorldCraftingPresses.getLocal());
        }
        if (AEConfig.instance().isFeatureEnabled(AEFeature.IN_WORLD_FLUIX)) {
            this.addDescription(registry, materials.fluixCrystal(), GuiText.inWorldFluix.getLocal());
        }
        if (AEConfig.instance().isFeatureEnabled(AEFeature.IN_WORLD_SINGULARITY)) {
            this.addDescription(registry, materials.qESingularity(), GuiText.inWorldSingularity.getLocal());
        }
        if (AEConfig.instance().isFeatureEnabled(AEFeature.IN_WORLD_PURIFICATION)) {
            this.addDescription(registry, materials.purifiedCertusQuartzCrystal(), GuiText.inWorldPurificationCertus.getLocal());
            this.addDescription(registry, materials.purifiedNetherQuartzCrystal(), GuiText.inWorldPurificationNether.getLocal());
            this.addDescription(registry, materials.purifiedFluixCrystal(), GuiText.inWorldPurificationFluix.getLocal());
        }
    }
    
    private void addDescription(final IModRegistry registry, final IItemDefinition itemDefinition, final String message) {
        itemDefinition.maybeStack(1).ifPresent(itemStack -> registry.addIngredientInfo((Object)itemStack, (Class)ItemStack.class, new String[] { message }));
    }
    
    private void registerGrinderRecipes(final IDefinitions definitions, final IModRegistry registry) {
        final ItemStack grindstone = definitions.blocks().grindstone().maybeStack(1).orElse(ItemStack.field_190927_a);
        if (grindstone.func_190926_b()) {
            return;
        }
        registry.handleRecipes((Class)IGrinderRecipe.class, (IRecipeWrapperFactory)new GrinderRecipeHandler(), "appliedenergistics2.grinder");
        registry.addRecipes((Collection)Lists.newArrayList((Iterable)AEApi.instance().registries().grinder().getRecipes()), "appliedenergistics2.grinder");
        registry.addRecipeCatalyst((Object)grindstone, new String[] { "appliedenergistics2.grinder" });
    }
    
    private void registerCondenserRecipes(final IDefinitions definitions, final IModRegistry registry) {
        final ItemStack condenser = definitions.blocks().condenser().maybeStack(1).orElse(ItemStack.field_190927_a);
        if (condenser.func_190926_b()) {
            return;
        }
        final ItemStack matterBall = definitions.materials().matterBall().maybeStack(1).orElse(ItemStack.field_190927_a);
        if (!matterBall.func_190926_b()) {
            registry.addRecipes((Collection)ImmutableList.of((Object)CondenserOutput.MATTER_BALLS), "appliedenergistics2.condenser");
        }
        final ItemStack singularity = definitions.materials().singularity().maybeStack(1).orElse(ItemStack.field_190927_a);
        if (!singularity.func_190926_b()) {
            registry.addRecipes((Collection)ImmutableList.of((Object)CondenserOutput.SINGULARITY), "appliedenergistics2.condenser");
        }
        if (!matterBall.func_190926_b() || !singularity.func_190926_b()) {
            registry.addRecipeCatalyst((Object)condenser, new String[] { "appliedenergistics2.condenser" });
            registry.handleRecipes((Class)CondenserOutput.class, (IRecipeWrapperFactory)new CondenserOutputHandler(registry.getJeiHelpers().getGuiHelper(), matterBall, singularity), "appliedenergistics2.condenser");
        }
    }
    
    private void registerInscriberRecipes(final IDefinitions definitions, final IModRegistry registry) {
        registry.handleRecipes((Class)IInscriberRecipe.class, (IRecipeWrapperFactory)new InscriberRecipeHandler(), "appliedenergistics2.inscriber");
        definitions.blocks().inscriber().maybeStack(1).ifPresent(inscriber -> registry.addRecipeCatalyst((Object)inscriber, new String[] { "appliedenergistics2.inscriber" }));
        final List<IInscriberRecipe> inscriberRecipes = new ArrayList<IInscriberRecipe>(AEApi.instance().registries().inscriber().getRecipes());
        registry.addRecipes((Collection)inscriberRecipes, "appliedenergistics2.inscriber");
    }
    
    private void registerFacadeRecipe(final IDefinitions definitions, final IModRegistry registry) {
        final Optional<Item> itemFacade = definitions.items().facade().maybeItem();
        final Optional<ItemStack> cableAnchor = definitions.parts().cableAnchor().maybeStack(1);
        if (itemFacade.isPresent() && cableAnchor.isPresent()) {
            registry.addRecipeRegistryPlugin((IRecipeRegistryPlugin)new FacadeRegistryPlugin(itemFacade.get(), cableAnchor.get()));
        }
    }
    
    public void onRuntimeAvailable(final IJeiRuntime jeiRuntime) {
        final JEIModule jeiModule = (JEIModule)Integrations.jei();
        jeiModule.setJei(new JeiRuntimeAdapter(jeiRuntime));
    }
}
