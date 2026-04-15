// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.registry;

import WayofTime.bloodmagic.item.ItemSlate;
import WayofTime.bloodmagic.iface.ISigil;
import net.minecraft.item.ItemPotion;
import net.minecraft.init.Blocks;
import arcaratus.bloodarsenal.recipe.RecipeFilter;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionUtils;
import net.minecraft.item.ItemSplashPotion;
import arcaratus.bloodarsenal.recipe.SanguineInfusionRecipeRegistry;
import org.apache.commons.lang3.tuple.Pair;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import WayofTime.bloodmagic.alchemyArray.AlchemyCircleRenderer;
import WayofTime.bloodmagic.alchemyArray.AlchemyArrayEffect;
import WayofTime.bloodmagic.core.registry.AlchemyArrayRecipeRegistry;
import WayofTime.bloodmagic.client.render.alchemyArray.BindingAlchemyCircleRenderer;
import WayofTime.bloodmagic.alchemyArray.AlchemyArrayEffectBinding;
import WayofTime.bloodmagic.util.Utils;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalItems;
import WayofTime.bloodmagic.item.types.ComponentTypes;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalBlocks;
import net.minecraftforge.oredict.OreDictionary;
import com.google.common.collect.Sets;
import arcaratus.bloodarsenal.item.types.EnumBaseTypes;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import java.util.Set;

public class ModRecipes
{
    public static Set<ItemStack> PURIFICATION_1;
    
    public static void init() {
        ModRecipes.PURIFICATION_1 = Sets.newHashSet((Object[])new ItemStack[] { new ItemStack(Items.field_151079_bi), new ItemStack(Items.field_151137_ax), new ItemStack(Items.field_151065_br), EnumBaseTypes.BLOOD_INFUSED_GLOWSTONE_DUST.getStack() });
        addOreDictItems();
        addAlchemyArrayRecipes();
        addSanguineInfusionRecipes();
    }
    
    public static void addOreDictItems() {
        OreDictionary.registerOre("shardGlass", EnumBaseTypes.GLASS_SHARD.getStack());
        OreDictionary.registerOre("ingotBloodInfusedIron", EnumBaseTypes.BLOOD_INFUSED_IRON_INGOT.getStack());
        OreDictionary.registerOre("blockBloodInfusedIron", RegistrarBloodArsenalBlocks.BLOOD_INFUSED_IRON_BLOCK);
    }
    
    public static void addAlchemyArrayRecipes() {
        AlchemyArrayRecipeRegistry.registerRecipe(ComponentTypes.REAGENT_BINDING.getStack(), EnumBaseTypes.BLOOD_INFUSED_STICK.getStack(), (AlchemyArrayEffect)new AlchemyArrayEffectBinding("boundSword", Utils.setUnbreakable(new ItemStack(RegistrarBloodArsenalItems.BOUND_STICK))), (AlchemyCircleRenderer)new BindingAlchemyCircleRenderer());
        AlchemyArrayRecipeRegistry.registerRecipe(ComponentTypes.REAGENT_BINDING.getStack(), Item.field_150901_e.func_148741_d((Object)new ResourceLocation("extrautils2", "sickle_diamond")) ? new ItemStack((Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("extrautils2", "sickle_diamond"))) : new ItemStack(Items.field_151012_L), (AlchemyArrayEffect)new AlchemyArrayEffectBinding("boundAxe", Utils.setUnbreakable(new ItemStack(RegistrarBloodArsenalItems.BOUND_SICKLE))));
        AlchemyArrayRecipeRegistry.registerRecipe(ComponentTypes.REAGENT_BINDING.getStack(), new ItemStack(Items.field_151033_d), (AlchemyArrayEffect)new AlchemyArrayEffectBinding("boundAxe", Utils.setUnbreakable(new ItemStack(RegistrarBloodArsenalItems.BOUND_IGNITER))));
        AlchemyArrayRecipeRegistry.registerRecipe(ComponentTypes.REAGENT_BINDING.getStack(), new ItemStack((Item)Items.field_151097_aZ), (AlchemyArrayEffect)new AlchemyArrayEffectBinding("boundAxe", Utils.setUnbreakable(new ItemStack(RegistrarBloodArsenalItems.BOUND_SHEARS))));
    }
    
    public static void addSanguineInfusionRecipes() {
        SanguineInfusionRecipeRegistry.registerSanguineInfusionRecipe(new ItemStack(RegistrarBloodArsenalItems.STASIS_AXE), 50000, new ItemStack(RegistrarBloodMagicItems.BOUND_AXE), p(RegistrarBloodArsenalItems.BLOOD_INFUSED_IRON_AXE, 1), p(EnumBaseTypes.STASIS_PLATE.getStack(), 1), p(RegistrarBloodArsenalItems.BLOOD_DIAMOND, 1), p(EnumBaseTypes.STASIS_PLATE.getStack(), 1), p(new ItemStack(RegistrarBloodArsenalBlocks.SLATE, 1, 3), 1), p(EnumBaseTypes.STASIS_PLATE.getStack(), 1), p(RegistrarBloodArsenalItems.BLOOD_DIAMOND, 1), p(EnumBaseTypes.STASIS_PLATE.getStack(), 1));
        SanguineInfusionRecipeRegistry.registerSanguineInfusionRecipe(new ItemStack(RegistrarBloodArsenalItems.STASIS_PICKAXE), 50000, new ItemStack(RegistrarBloodMagicItems.BOUND_PICKAXE), p(RegistrarBloodArsenalItems.BLOOD_INFUSED_IRON_PICKAXE, 1), p(EnumBaseTypes.STASIS_PLATE.getStack(), 1), p(RegistrarBloodArsenalItems.BLOOD_DIAMOND, 1), p(EnumBaseTypes.STASIS_PLATE.getStack(), 1), p(new ItemStack(RegistrarBloodArsenalBlocks.SLATE, 1, 3), 1), p(EnumBaseTypes.STASIS_PLATE.getStack(), 1), p(RegistrarBloodArsenalItems.BLOOD_DIAMOND, 1), p(EnumBaseTypes.STASIS_PLATE.getStack(), 1));
        SanguineInfusionRecipeRegistry.registerSanguineInfusionRecipe(new ItemStack(RegistrarBloodArsenalItems.STASIS_SHOVEL), 50000, new ItemStack(RegistrarBloodMagicItems.BOUND_SHOVEL), p(RegistrarBloodArsenalItems.BLOOD_INFUSED_IRON_SHOVEL, 1), p(EnumBaseTypes.STASIS_PLATE.getStack(), 1), p(RegistrarBloodArsenalItems.BLOOD_DIAMOND, 1), p(EnumBaseTypes.STASIS_PLATE.getStack(), 1), p(new ItemStack(RegistrarBloodArsenalBlocks.SLATE, 1, 3), 1), p(EnumBaseTypes.STASIS_PLATE.getStack(), 1), p(RegistrarBloodArsenalItems.BLOOD_DIAMOND, 1), p(EnumBaseTypes.STASIS_PLATE.getStack(), 1));
        SanguineInfusionRecipeRegistry.registerSanguineInfusionRecipe(new ItemStack(RegistrarBloodArsenalItems.STASIS_SWORD), 50000, new ItemStack(RegistrarBloodMagicItems.BOUND_SWORD), p(RegistrarBloodArsenalItems.BLOOD_INFUSED_IRON_SWORD, 1), p(EnumBaseTypes.STASIS_PLATE.getStack(), 1), p(RegistrarBloodArsenalItems.BLOOD_DIAMOND, 1), p(EnumBaseTypes.STASIS_PLATE.getStack(), 1), p(new ItemStack(RegistrarBloodArsenalBlocks.SLATE, 1, 3), 1), p(EnumBaseTypes.STASIS_PLATE.getStack(), 1), p(RegistrarBloodArsenalItems.BLOOD_DIAMOND, 1), p(EnumBaseTypes.STASIS_PLATE.getStack(), 1));
        SanguineInfusionRecipeRegistry.registerModificationRecipe(10000, "bad_potion", 1, ItemSplashPotion.class, p(Items.field_151069_bo, 4), p(Items.field_151075_bm, 16), p(Items.field_151071_bq, 8), p(Items.field_151016_H, 16), p(Items.field_151070_bp, 8), p(Items.field_151114_aO, 16), p(Items.field_151075_bm, 16), p(new RecipeFilter(stack -> !PotionUtils.func_185189_a(stack).isEmpty() && PotionUtils.func_185189_a(stack).get(0).func_188419_a().func_76398_f()), 0));
        SanguineInfusionRecipeRegistry.registerModificationRecipe(10000, "bloodlust", 1, p(EnumBaseTypes.BLOOD_INFUSED_GLOWSTONE_DUST.getStack(), 9), p(Blocks.field_150451_bX, 3), p(new ItemStack(RegistrarBloodArsenalBlocks.SLATE, 1, 2), 1), p(EnumBaseTypes.GLASS_SHARD.getStack(), 16), p(EnumBaseTypes.BLOOD_INFUSED_GLOWSTONE_DUST.getStack(), 9), p(Blocks.field_150451_bX, 3), p(new ItemStack(RegistrarBloodArsenalBlocks.SLATE, 1, 2), 1), p(EnumBaseTypes.GLASS_SHARD.getStack(), 16));
        SanguineInfusionRecipeRegistry.registerModificationRecipe(10000, "crit_striker", 1, p(Items.field_151128_bU, 8), p(EnumBaseTypes.BLOOD_INFUSED_GLOWSTONE_DUST.getStack(), 8), p(Items.field_151145_ak, 8), p(EnumBaseTypes.GLASS_SHARD.getStack(), 8), p(RegistrarBloodArsenalItems.BLOOD_DIAMOND, 8), p(Blocks.field_150343_Z, 8), p(new ItemStack(RegistrarBloodArsenalBlocks.SLATE, 1, 3), 8), p(Items.field_179562_cC, 8));
        SanguineInfusionRecipeRegistry.registerModificationRecipe(10000, "flame", 1, p(Items.field_151145_ak, 8), p(Items.field_151044_h, 8), p(Items.field_151059_bz, 8), p(Items.field_151065_br, 8), p(Items.field_151145_ak, 8), p(Items.field_151065_br, 8), p(Items.field_151059_bz, 8), p(Items.field_151044_h, 8));
        SanguineInfusionRecipeRegistry.registerModificationRecipe(10000, "sharpness", 1, p(Items.field_151128_bU, 9), p(Items.field_151042_j, 4), p(Items.field_151145_ak, 9), p(Blocks.field_150371_ca, 9), p(EnumBaseTypes.GLASS_SHARD.getStack(), 9), p(Blocks.field_150371_ca, 9), p(Items.field_151145_ak, 9), p(Items.field_151042_j, 4));
        SanguineInfusionRecipeRegistry.registerModificationRecipe(10000, "fortunate", 1, p(new ItemStack(Items.field_151100_aR, 1, 4), 12), p(Blocks.field_150368_y, 4), p(Items.field_151166_bC, 12), p(Blocks.field_150475_bE, 4), p(new ItemStack(Items.field_151100_aR, 1, 4), 12), p(Blocks.field_150475_bE, 4), p(Items.field_151166_bC, 12), p(Blocks.field_150368_y, 4));
        SanguineInfusionRecipeRegistry.registerModificationRecipe(10000, "looting", 1, p(new ItemStack(Items.field_151100_aR, 1, 4), 12), p(Blocks.field_150368_y, 4), p(Items.field_151128_bU, 12), p(new ItemStack(Items.field_151144_bL, 1, 1), 1), p(new ItemStack(Items.field_151100_aR, 1, 4), 12), p(new ItemStack(Items.field_151144_bL, 1, 1), 1), p(Items.field_151166_bC, 12), p(Blocks.field_150368_y, 4));
        SanguineInfusionRecipeRegistry.registerModificationRecipe(10000, "silky", 1, p(Items.field_151166_bC, 32), p(Items.field_151007_F, 16), p(Items.field_151074_bl, 63), p(Blocks.field_150412_bA, 16), p(Items.field_151007_F, 16), p(Items.field_151074_bl, 63));
        SanguineInfusionRecipeRegistry.registerModificationRecipe(10000, "smelting", 1, p(Blocks.field_150460_al, 16), p(Blocks.field_150402_ci, 32), p(Items.field_151072_bj, 16), p(Blocks.field_150385_bj, 32), p(Blocks.field_150460_al, 16), p(Blocks.field_150402_ci, 32), p(Items.field_151072_bj, 16), p(Blocks.field_150385_bj, 32));
        SanguineInfusionRecipeRegistry.registerModificationRecipe(10000, "xperienced", 1, p(Items.field_151062_by, 4), p(Items.field_151166_bC, 8), p(Items.field_151122_aG, 4), p(Items.field_151043_k, 9), p(Blocks.field_150342_X, 8), p(Items.field_151166_bC, 8), p(Items.field_151122_aG, 4), p(Items.field_151043_k, 9));
        SanguineInfusionRecipeRegistry.registerModificationRecipe(10000, "beneficial_potion", 1, ItemPotion.class, p(Items.field_151069_bo, 4), p(Items.field_151075_bm, 16), p(Items.field_151137_ax, 8), p(Items.field_151016_H, 16), p(Items.field_151060_bw, 8), p(Items.field_151114_aO, 16), p(Items.field_151075_bm, 16), p(new RecipeFilter(stack -> !PotionUtils.func_185189_a(stack).isEmpty() && PotionUtils.func_185189_a(stack).get(0).func_188419_a().func_188408_i()), 1));
        SanguineInfusionRecipeRegistry.registerModificationRecipe(10000, "vampiric", 1, p(RegistrarBloodArsenalItems.BLOOD_DIAMOND, 4), p(EnumBaseTypes.GLASS_SHARD.getStack(), 12), p(RegistrarBloodArsenalItems.BLOOD_BURNED_STRING, 8), p(new ItemStack(RegistrarBloodMagicItems.SLATE, 1, 3), 4), p(Items.field_151045_i, 4), p(RegistrarBloodArsenalBlocks.BLOOD_STAINED_GLASS, 12), p(Items.field_151007_F, 8), p(Items.field_151073_bk, 4));
        SanguineInfusionRecipeRegistry.registerModificationRecipe(10000, "quick_draw", 1, p(Items.field_151008_G, 16), p(new ItemStack(Items.field_151100_aR, 1, 3), 8), p(Items.field_151008_G, 16), p(new ItemStack(Items.field_151100_aR, 1, 3), 8));
        SanguineInfusionRecipeRegistry.registerModificationRecipe(10000, "shadow_tool", 1, p(Blocks.field_150343_Z, 16), p(Items.field_151055_y, 8), p(ComponentTypes.REAGENT_BRIDGE.getStack(), 1), p(EnumBaseTypes.BLOOD_INFUSED_STICK.getStack(), 4), p(Blocks.field_150343_Z, 16), p(Items.field_151055_y, 8), p(ComponentTypes.REAGENT_BRIDGE.getStack(), 1), p(EnumBaseTypes.BLOOD_INFUSED_STICK.getStack(), 4));
        SanguineInfusionRecipeRegistry.registerModificationRecipe(10000, "aod", 1, p(Blocks.field_150335_W, 9), p(Items.field_151016_H, 8), p(EnumBaseTypes.BLOOD_INFUSED_GLOWSTONE_DUST.getStack(), 8), p(ComponentTypes.REAGENT_BINDING.getStack(), 1), p(Blocks.field_150335_W, 9), p(Items.field_151016_H, 8), p(EnumBaseTypes.BLOOD_INFUSED_GLOWSTONE_DUST.getStack(), 8), p(ComponentTypes.REAGENT_BINDING.getStack(), 1));
        SanguineInfusionRecipeRegistry.registerModificationRecipe(10000, "sigil", 1, ISigil.class, p(ItemSlate.SlateType.IMBUED.getStack(), 4), p(Items.field_151160_bD, 1), p(ItemSlate.SlateType.IMBUED.getStack(), 4), p(Blocks.field_150411_aY, 32));
    }
    
    private static Pair<Object, Integer> p(final Object o, final int i) {
        return (Pair<Object, Integer>)Pair.of(o, (Object)i);
    }
}
