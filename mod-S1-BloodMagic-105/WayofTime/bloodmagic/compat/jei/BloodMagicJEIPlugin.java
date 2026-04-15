// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.jei;

import WayofTime.bloodmagic.orb.BloodOrb;
import WayofTime.bloodmagic.orb.IBloodOrb;
import mezz.jei.api.recipe.IVanillaRecipeFactory;
import java.util.List;
import java.util.LinkedList;
import mezz.jei.api.recipe.IRecipeWrapper;
import WayofTime.bloodmagic.compat.jei.armourDowngrade.ArmourDowngradeRecipeCategory;
import WayofTime.bloodmagic.compat.jei.alchemyTable.AlchemyTableRecipeCategory;
import WayofTime.bloodmagic.compat.jei.forge.TartaricForgeRecipeCategory;
import WayofTime.bloodmagic.compat.jei.alchemyArray.AlchemyArrayCraftingCategory;
import WayofTime.bloodmagic.compat.jei.binding.BindingRecipeCategory;
import WayofTime.bloodmagic.compat.jei.altar.AltarRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import net.minecraft.item.Item;
import mezz.jei.api.ISubtypeRegistry;
import java.util.Iterator;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.block.enums.EnumDecorative;
import WayofTime.bloodmagic.ConfigHandler;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import WayofTime.bloodmagic.client.gui.GuiSoulForge;
import WayofTime.bloodmagic.util.helper.ItemHelper;
import java.util.Map;
import WayofTime.bloodmagic.livingArmour.LivingArmourHandler;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import WayofTime.bloodmagic.compat.jei.armourDowngrade.ArmourDowngradeRecipeMaker;
import WayofTime.bloodmagic.compat.jei.binding.BindingRecipeMaker;
import WayofTime.bloodmagic.recipe.alchemyTable.AlchemyTableRecipe;
import WayofTime.bloodmagic.compat.jei.alchemyTable.AlchemyTableRecipeJEI;
import WayofTime.bloodmagic.api.impl.recipe.RecipeAlchemyTable;
import WayofTime.bloodmagic.compat.jei.alchemyArray.AlchemyArrayCraftingRecipeJEI;
import WayofTime.bloodmagic.api.impl.recipe.RecipeAlchemyArray;
import WayofTime.bloodmagic.compat.jei.forge.TartaricForgeRecipeJEI;
import WayofTime.bloodmagic.api.impl.recipe.RecipeTartaricForge;
import WayofTime.bloodmagic.compat.jei.altar.AltarRecipeJEI;
import WayofTime.bloodmagic.api.impl.recipe.RecipeBloodAltar;
import WayofTime.bloodmagic.core.registry.AlchemyTableRecipeRegistry;
import java.util.Collection;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import WayofTime.bloodmagic.compat.jei.armourDowngrade.ArmourDowngradeRecipeHandler;
import WayofTime.bloodmagic.compat.jei.binding.BindingRecipeHandler;
import mezz.jei.api.recipe.IRecipeHandler;
import javax.annotation.Nonnull;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class BloodMagicJEIPlugin implements IModPlugin
{
    public static IJeiHelpers jeiHelper;
    
    public void register(@Nonnull final IModRegistry registry) {
        BloodMagicJEIPlugin.jeiHelper = registry.getJeiHelpers();
        registry.addRecipeHandlers(new IRecipeHandler[] { (IRecipeHandler)new BindingRecipeHandler(), (IRecipeHandler)new ArmourDowngradeRecipeHandler() });
        registry.addRecipes((Collection)BloodMagicAPI.INSTANCE.getRecipeRegistrar().getAltarRecipes(), "bloodmagic:altar");
        registry.addRecipes((Collection)BloodMagicAPI.INSTANCE.getRecipeRegistrar().getTartaricForgeRecipes(), "bloodmagic:soulForge");
        registry.addRecipes((Collection)BloodMagicAPI.INSTANCE.getRecipeRegistrar().getAlchemyArrayRecipes(), "bloodmagic:alchemyArray");
        registry.addRecipes((Collection)BloodMagicAPI.INSTANCE.getRecipeRegistrar().getAlchemyRecipes(), "bloodmagic:salchemyTable");
        registry.addRecipes((Collection)AlchemyTableRecipeRegistry.getRecipeList(), "bloodmagic:salchemyTable");
        registry.addRecipes((Collection)this.getAnvilRecipes(), "minecraft.anvil");
        registry.handleRecipes((Class)RecipeBloodAltar.class, AltarRecipeJEI::new, "bloodmagic:altar");
        registry.handleRecipes((Class)RecipeTartaricForge.class, TartaricForgeRecipeJEI::new, "bloodmagic:soulForge");
        registry.handleRecipes((Class)RecipeAlchemyArray.class, AlchemyArrayCraftingRecipeJEI::new, "bloodmagic:alchemyArray");
        registry.handleRecipes((Class)RecipeAlchemyTable.class, AlchemyTableRecipeJEI::new, "bloodmagic:salchemyTable");
        registry.handleRecipes((Class)AlchemyTableRecipe.class, AlchemyTableRecipeJEI::new, "bloodmagic:salchemyTable");
        registry.addRecipes((Collection)BindingRecipeMaker.getRecipes());
        registry.addRecipes((Collection)ArmourDowngradeRecipeMaker.getRecipes());
        registry.addIngredientInfo((Object)new ItemStack(RegistrarBloodMagicItems.ALTAR_MAKER), (Class)ItemStack.class, new String[] { "jei.bloodmagic.desc.altarBuilder" });
        registry.addIngredientInfo((Object)new ItemStack(RegistrarBloodMagicItems.MONSTER_SOUL), (Class)ItemStack.class, new String[] { "jei.bloodmagic.desc.demonicWill" });
        for (final Map.Entry<String, Integer> entry : LivingArmourHandler.upgradeMaxLevelMap.entrySet()) {
            final String key = entry.getKey();
            for (int maxLevel = entry.getValue(), i = 0; i < maxLevel - 1; ++i) {
                final ItemStack stack = new ItemStack(RegistrarBloodMagicItems.UPGRADE_TOME);
                ItemHelper.LivingUpgrades.setKey(stack, key);
                ItemHelper.LivingUpgrades.setLevel(stack, i);
                BloodMagicJEIPlugin.jeiHelper.getIngredientBlacklist().addIngredientToBlacklist((Object)stack);
            }
        }
        registry.addRecipeClickArea((Class)GuiSoulForge.class, 115, 15, 16, 88, new String[] { "bloodmagic:soulForge" });
        registry.addRecipeCatalyst((Object)new ItemStack(RegistrarBloodMagicBlocks.ALTAR), new String[] { "bloodmagic:altar" });
        registry.addRecipeCatalyst((Object)new ItemStack(RegistrarBloodMagicBlocks.SOUL_FORGE), new String[] { "bloodmagic:soulForge" });
        registry.addRecipeCatalyst((Object)new ItemStack(RegistrarBloodMagicItems.ARCANE_ASHES), new String[] { "bloodmagic:alchemyArray" });
        registry.addRecipeCatalyst((Object)new ItemStack(RegistrarBloodMagicItems.ARCANE_ASHES), new String[] { "bloodmagic:binding" });
        registry.addRecipeCatalyst((Object)new ItemStack(RegistrarBloodMagicBlocks.ALCHEMY_TABLE), new String[] { "bloodmagic:salchemyTable" });
        registry.addRecipeCatalyst((Object)new ItemStack(RegistrarBloodMagicBlocks.RITUAL_CONTROLLER), new String[] { "bloodmagic:armourDowngrade" });
        if (!ConfigHandler.general.enableTierSixEvenThoughThereIsNoContent) {
            BloodMagicJEIPlugin.jeiHelper.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack(RegistrarBloodMagicBlocks.DECORATIVE_BRICK, 1, EnumDecorative.CRYSTAL_TILE.ordinal()));
            BloodMagicJEIPlugin.jeiHelper.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack(RegistrarBloodMagicBlocks.DECORATIVE_BRICK, 1, EnumDecorative.CRYSTAL_BRICK.ordinal()));
            BloodMagicJEIPlugin.jeiHelper.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack(RegistrarBloodMagicItems.INSCRIPTION_TOOL, 1, EnumRuneType.DAWN.ordinal()));
        }
    }
    
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
        subtypeRegistry.useNbtForSubtypes(new Item[] { RegistrarBloodMagicItems.UPGRADE_TOME });
        subtypeRegistry.useNbtForSubtypes(new Item[] { RegistrarBloodMagicItems.POTION_FLASK });
        subtypeRegistry.registerSubtypeInterpreter(RegistrarBloodMagicItems.BLOOD_ORB, stack -> {
            if (!(stack.func_77973_b() instanceof IBloodOrb)) {
                return "";
            }
            final BloodOrb orb = ((IBloodOrb)stack.func_77973_b()).getOrb(stack);
            if (orb == null) {
                return "";
            }
            return orb.getRegistryName().toString();
        });
    }
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        if (BloodMagicJEIPlugin.jeiHelper == null) {
            BloodMagicJEIPlugin.jeiHelper = registry.getJeiHelpers();
        }
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new AltarRecipeCategory(), (IRecipeCategory)new BindingRecipeCategory(), (IRecipeCategory)new AlchemyArrayCraftingCategory(), (IRecipeCategory)new TartaricForgeRecipeCategory(), (IRecipeCategory)new AlchemyTableRecipeCategory(), (IRecipeCategory)new ArmourDowngradeRecipeCategory() });
    }
    
    public Collection<IRecipeWrapper> getAnvilRecipes() {
        final IVanillaRecipeFactory vanillaRecipeFactory = BloodMagicJEIPlugin.jeiHelper.getVanillaRecipeFactory();
        final List<ItemStack> outputSwords = new LinkedList<ItemStack>();
        final List<ItemStack> outputPickaxes = new LinkedList<ItemStack>();
        final List<ItemStack> outputAxes = new LinkedList<ItemStack>();
        final List<ItemStack> outputBows = new LinkedList<ItemStack>();
        final List<ItemStack> outputShovels = new LinkedList<ItemStack>();
        final List<ItemStack> inputRightSentient = new LinkedList<ItemStack>();
        final List<List<ItemStack>> sentientOutputs = new LinkedList<List<ItemStack>>();
        final List<ItemStack> sentientTools = new LinkedList<ItemStack>();
        sentientTools.add(new ItemStack(RegistrarBloodMagicItems.SENTIENT_AXE));
        sentientTools.add(new ItemStack(RegistrarBloodMagicItems.SENTIENT_PICKAXE));
        sentientTools.add(new ItemStack(RegistrarBloodMagicItems.SENTIENT_BOW));
        sentientTools.add(new ItemStack(RegistrarBloodMagicItems.SENTIENT_SHOVEL));
        sentientTools.add(new ItemStack(RegistrarBloodMagicItems.SENTIENT_SWORD));
        for (int i = 4; i > 0; --i) {
            for (final ItemStack j : sentientTools) {
                final int maxDmg = j.func_77958_k();
                j.func_77964_b(maxDmg - maxDmg / 4 * i);
            }
            outputAxes.add(sentientTools.get(0).func_77946_l());
            outputPickaxes.add(sentientTools.get(1).func_77946_l());
            outputBows.add(sentientTools.get(2).func_77946_l());
            outputShovels.add(sentientTools.get(3).func_77946_l());
            outputSwords.add(sentientTools.get(4).func_77946_l());
            inputRightSentient.add(new ItemStack(RegistrarBloodMagicItems.ITEM_DEMON_CRYSTAL, i));
        }
        sentientOutputs.add(outputAxes);
        sentientOutputs.add(outputPickaxes);
        sentientOutputs.add(outputBows);
        sentientOutputs.add(outputShovels);
        sentientOutputs.add(outputSwords);
        final Collection<IRecipeWrapper> collection = new LinkedList<IRecipeWrapper>();
        for (int k = 0; k < 5; ++k) {
            final ItemStack inputLeft = sentientTools.get(k);
            inputLeft.func_77964_b(inputLeft.func_77958_k());
            collection.add(vanillaRecipeFactory.createAnvilRecipe(inputLeft, (List)inputRightSentient, (List)sentientOutputs.get(k)));
        }
        final List<ItemStack> outputHelmets = new LinkedList<ItemStack>();
        final List<ItemStack> outputChestplates = new LinkedList<ItemStack>();
        final List<ItemStack> outputLeggings = new LinkedList<ItemStack>();
        final List<ItemStack> outputBoots = new LinkedList<ItemStack>();
        final List<ItemStack> inputRightLiving = new LinkedList<ItemStack>();
        final List<List<ItemStack>> livingOutputs = new LinkedList<List<ItemStack>>();
        final List<ItemStack> livingTools = new LinkedList<ItemStack>();
        livingTools.add(new ItemStack(RegistrarBloodMagicItems.LIVING_ARMOUR_HELMET));
        livingTools.add(new ItemStack(RegistrarBloodMagicItems.LIVING_ARMOUR_CHEST));
        livingTools.add(new ItemStack(RegistrarBloodMagicItems.LIVING_ARMOUR_LEGGINGS));
        livingTools.add(new ItemStack(RegistrarBloodMagicItems.LIVING_ARMOUR_BOOTS));
        for (int l = 4; l > 0; --l) {
            for (final ItemStack m : livingTools) {
                final int maxDmg2 = m.func_77958_k();
                m.func_77964_b(maxDmg2 - maxDmg2 / 4 * l);
            }
            outputHelmets.add(livingTools.get(0).func_77946_l());
            outputChestplates.add(livingTools.get(1).func_77946_l());
            outputLeggings.add(livingTools.get(2).func_77946_l());
            outputBoots.add(livingTools.get(3).func_77946_l());
            inputRightLiving.add(new ItemStack(RegistrarBloodMagicItems.COMPONENT, l, 8));
        }
        livingOutputs.add(outputHelmets);
        livingOutputs.add(outputChestplates);
        livingOutputs.add(outputLeggings);
        livingOutputs.add(outputBoots);
        for (int l = 0; l < 4; ++l) {
            final ItemStack inputLeft2 = livingTools.get(l);
            inputLeft2.func_77964_b(inputLeft2.func_77958_k());
            collection.add(vanillaRecipeFactory.createAnvilRecipe(inputLeft2, (List)inputRightLiving, (List)livingOutputs.get(l)));
        }
        return collection;
    }
}
