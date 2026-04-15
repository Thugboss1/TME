// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.core.registry;

import com.google.common.collect.HashBiMap;
import java.util.Collections;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.util.ResourceLocation;
import WayofTime.bloodmagic.alchemyArray.AlchemyArrayEffectCrafting;
import java.util.Iterator;
import WayofTime.bloodmagic.util.ItemStackWrapper;
import java.util.Map;
import javax.annotation.Nullable;
import WayofTime.bloodmagic.alchemyArray.AlchemyArrayEffect;
import java.util.HashMap;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.google.common.collect.BiMap;
import WayofTime.bloodmagic.alchemyArray.AlchemyCircleRenderer;

public class AlchemyArrayRecipeRegistry
{
    public static final AlchemyCircleRenderer DEFAULT_RENDERER;
    private static BiMap<List<ItemStack>, AlchemyArrayRecipe> recipes;
    private static HashMap<String, AlchemyArrayEffect> effectMap;
    
    public static void registerRecipe(final List<ItemStack> input, @Nullable final ItemStack catalystStack, final AlchemyArrayEffect arrayEffect, final AlchemyCircleRenderer circleRenderer) {
        AlchemyArrayRecipeRegistry.effectMap.put(arrayEffect.getKey(), arrayEffect);
        for (final Map.Entry<List<ItemStack>, AlchemyArrayRecipe> entry : AlchemyArrayRecipeRegistry.recipes.entrySet()) {
            final AlchemyArrayRecipe arrayRecipe = entry.getValue();
            if (arrayRecipe.doesInputMatchRecipe(input)) {
                final AlchemyArrayEffect eff = arrayRecipe.getAlchemyArrayEffectForCatalyst(catalystStack);
                if (eff != null) {
                    return;
                }
                arrayRecipe.catalystMap.put((Object)ItemStackWrapper.getHolder(catalystStack), (Object)arrayEffect);
                if (circleRenderer != null) {
                    if (arrayRecipe.defaultCircleRenderer == null) {
                        arrayRecipe.defaultCircleRenderer = circleRenderer;
                    }
                    else {
                        arrayRecipe.circleMap.put((Object)ItemStackWrapper.getHolder(catalystStack), (Object)circleRenderer);
                    }
                }
                return;
            }
        }
        AlchemyArrayRecipeRegistry.recipes.put((Object)input, (Object)new AlchemyArrayRecipe(input, catalystStack, arrayEffect, (circleRenderer == null) ? AlchemyArrayRecipeRegistry.DEFAULT_RENDERER : circleRenderer));
    }
    
    public static AlchemyArrayEffect getAlchemyArrayEffect(final String key) {
        return AlchemyArrayRecipeRegistry.effectMap.get(key);
    }
    
    public static ItemStack[] getRecipeForArrayEffect(final String key) {
        for (final Map.Entry<List<ItemStack>, AlchemyArrayRecipe> entry : AlchemyArrayRecipeRegistry.recipes.entrySet()) {
            final AlchemyArrayRecipe recipe = entry.getValue();
            if (recipe != null && entry.getKey().size() > 0) {
                for (final Map.Entry<ItemStackWrapper, AlchemyArrayEffect> effectEntry : recipe.catalystMap.entrySet()) {
                    if (effectEntry.getValue() != null && effectEntry.getValue().key.equals(key)) {
                        return new ItemStack[] { entry.getKey().get(0), effectEntry.getKey().toStack() };
                    }
                }
            }
        }
        return new ItemStack[] { null, null };
    }
    
    public static ItemStack[] getRecipeForOutputStack(final ItemStack stack) {
        for (final Map.Entry<List<ItemStack>, AlchemyArrayRecipe> entry : AlchemyArrayRecipeRegistry.recipes.entrySet()) {
            final AlchemyArrayRecipe recipe = entry.getValue();
            if (recipe != null && entry.getKey().size() > 0) {
                for (final Map.Entry<ItemStackWrapper, AlchemyArrayEffect> effectEntry : recipe.catalystMap.entrySet()) {
                    if (effectEntry.getValue() instanceof AlchemyArrayEffectCrafting) {
                        final AlchemyArrayEffectCrafting craftingEffect = effectEntry.getValue();
                        final ItemStack resultStack = craftingEffect.outputStack;
                        if (!resultStack.func_190926_b() && resultStack.func_77973_b() == stack.func_77973_b() && resultStack.func_77952_i() == stack.func_77952_i()) {
                            return new ItemStack[] { entry.getKey().get(0), effectEntry.getKey().toStack() };
                        }
                        continue;
                    }
                }
            }
        }
        return new ItemStack[] { null, null };
    }
    
    public static void registerCraftingRecipe(final ItemStack input, final ItemStack catalystStack, final ItemStack outputStack, final ResourceLocation arrayResource) {
        registerRecipe(input, catalystStack, new AlchemyArrayEffectCrafting(outputStack), arrayResource);
    }
    
    public static void registerCraftingRecipe(final List<ItemStack> inputStacks, final ItemStack catalystStack, final ItemStack outputStack, final ResourceLocation arrayResource) {
        registerRecipe(inputStacks, catalystStack, new AlchemyArrayEffectCrafting(outputStack), arrayResource);
    }
    
    public static void registerCraftingRecipe(final String inputOreDict, final ItemStack catalystStack, final ItemStack outputStack, final ResourceLocation arrayResource) {
        registerRecipe((List<ItemStack>)((OreDictionary.doesOreNameExist(inputOreDict) && OreDictionary.getOres(inputOreDict).size() > 0) ? OreDictionary.getOres(inputOreDict) : Collections.emptyList()), catalystStack, new AlchemyArrayEffectCrafting(outputStack), arrayResource);
    }
    
    public static void registerCraftingRecipe(final ItemStack input, final ItemStack catalystStack, final ItemStack outputStack) {
        registerRecipe(input, catalystStack, new AlchemyArrayEffectCrafting(outputStack));
    }
    
    public static void registerCraftingRecipe(final List<ItemStack> inputStacks, final ItemStack catalystStack, final ItemStack outputStack) {
        registerRecipe(inputStacks, catalystStack, new AlchemyArrayEffectCrafting(outputStack));
    }
    
    public static void registerCraftingRecipe(final String inputOreDict, final ItemStack catalystStack, final ItemStack outputStack) {
        registerRecipe((List<ItemStack>)((OreDictionary.doesOreNameExist(inputOreDict) && OreDictionary.getOres(inputOreDict).size() > 0) ? OreDictionary.getOres(inputOreDict) : Collections.emptyList()), catalystStack, new AlchemyArrayEffectCrafting(outputStack));
    }
    
    public static void registerRecipe(final ItemStack inputStacks, final ItemStack catalystStack, final AlchemyArrayEffect arrayEffect, final ResourceLocation arrayResource) {
        final AlchemyCircleRenderer circleRenderer = (arrayResource == null) ? AlchemyArrayRecipeRegistry.DEFAULT_RENDERER : new AlchemyCircleRenderer(arrayResource);
        registerRecipe(Collections.singletonList(inputStacks), catalystStack, arrayEffect, circleRenderer);
    }
    
    public static void registerRecipe(final ItemStack inputStacks, final ItemStack catalystStack, final AlchemyArrayEffect arrayEffect, final AlchemyCircleRenderer circleRenderer) {
        registerRecipe(Collections.singletonList(inputStacks), catalystStack, arrayEffect, circleRenderer);
    }
    
    public static void registerRecipe(final List<ItemStack> inputStacks, final ItemStack catalystStack, final AlchemyArrayEffect arrayEffect, final ResourceLocation arrayResource) {
        final AlchemyCircleRenderer circleRenderer = (arrayResource == null) ? AlchemyArrayRecipeRegistry.DEFAULT_RENDERER : new AlchemyCircleRenderer(arrayResource);
        registerRecipe(inputStacks, catalystStack, arrayEffect, circleRenderer);
    }
    
    public static void registerRecipe(final String inputOreDict, final ItemStack catalystStack, final AlchemyArrayEffect arrayEffect, final ResourceLocation arrayResource) {
        final AlchemyCircleRenderer circleRenderer = (arrayResource == null) ? AlchemyArrayRecipeRegistry.DEFAULT_RENDERER : new AlchemyCircleRenderer(arrayResource);
        registerRecipe((List<ItemStack>)((OreDictionary.doesOreNameExist(inputOreDict) && OreDictionary.getOres(inputOreDict).size() > 0) ? OreDictionary.getOres(inputOreDict) : Collections.emptyList()), catalystStack, arrayEffect, circleRenderer);
    }
    
    public static void registerRecipe(final ItemStack input, final ItemStack catalystStack, final AlchemyArrayEffect arrayEffect) {
        registerRecipe(Collections.singletonList(input), catalystStack, arrayEffect, (AlchemyCircleRenderer)null);
    }
    
    public static void registerRecipe(final List<ItemStack> inputStacks, final ItemStack catalystStack, final AlchemyArrayEffect arrayEffect) {
        registerRecipe(inputStacks, catalystStack, arrayEffect, (AlchemyCircleRenderer)null);
    }
    
    public static void registerRecipe(final String inputOreDict, final ItemStack catalystStack, final AlchemyArrayEffect arrayEffect) {
        registerRecipe((List<ItemStack>)((OreDictionary.doesOreNameExist(inputOreDict) && OreDictionary.getOres(inputOreDict).size() > 0) ? OreDictionary.getOres(inputOreDict) : Collections.emptyList()), catalystStack, arrayEffect, (AlchemyCircleRenderer)null);
    }
    
    public static void replaceAlchemyCircle(final List<ItemStack> input, final AlchemyCircleRenderer circleRenderer) {
        if (circleRenderer == null) {
            return;
        }
        for (final Map.Entry<List<ItemStack>, AlchemyArrayRecipe> entry : AlchemyArrayRecipeRegistry.recipes.entrySet()) {
            final AlchemyArrayRecipe arrayRecipe = entry.getValue();
            if (arrayRecipe.doesInputMatchRecipe(input)) {
                arrayRecipe.defaultCircleRenderer = circleRenderer;
            }
        }
    }
    
    public static AlchemyArrayRecipe getRecipeForInput(final List<ItemStack> input) {
        return (AlchemyArrayRecipe)AlchemyArrayRecipeRegistry.recipes.get((Object)input);
    }
    
    public static AlchemyArrayEffect getAlchemyArrayEffect(final List<ItemStack> input, @Nullable final ItemStack catalystStack) {
        for (final Map.Entry<List<ItemStack>, AlchemyArrayRecipe> entry : AlchemyArrayRecipeRegistry.recipes.entrySet()) {
            final AlchemyArrayRecipe arrayRecipe = entry.getValue();
            if (input.size() == 1 && arrayRecipe.getInput().size() == 1) {
                if (!ItemStack.func_179545_c((ItemStack)input.get(0), (ItemStack)arrayRecipe.input.get(0))) {
                    continue;
                }
                final AlchemyArrayEffect effect = arrayRecipe.getAlchemyArrayEffectForCatalyst(catalystStack);
                if (effect != null) {
                    return effect.getNewCopy();
                }
                return null;
            }
            else {
                if (!input.equals(arrayRecipe.getInput())) {
                    continue;
                }
                final AlchemyArrayEffect effect = arrayRecipe.getAlchemyArrayEffectForCatalyst(catalystStack);
                if (effect != null) {
                    return effect.getNewCopy();
                }
                return null;
            }
        }
        return null;
    }
    
    public static AlchemyArrayEffect getAlchemyArrayEffect(final ItemStack input, @Nullable final ItemStack catalystStack) {
        return getAlchemyArrayEffect(Collections.singletonList(input), catalystStack);
    }
    
    public static AlchemyCircleRenderer getAlchemyCircleRenderer(final List<ItemStack> input, @Nullable final ItemStack catalystStack) {
        for (final Map.Entry<List<ItemStack>, AlchemyArrayRecipe> entry : AlchemyArrayRecipeRegistry.recipes.entrySet()) {
            final AlchemyArrayRecipe arrayRecipe = entry.getValue();
            if (arrayRecipe.doesInputMatchRecipe(input)) {
                return arrayRecipe.getAlchemyArrayRendererForCatalyst(catalystStack);
            }
        }
        return AlchemyArrayRecipeRegistry.DEFAULT_RENDERER;
    }
    
    public static AlchemyCircleRenderer getAlchemyCircleRenderer(final ItemStack itemStack, @Nullable final ItemStack catalystStack) {
        return getAlchemyCircleRenderer(Collections.singletonList(itemStack), catalystStack);
    }
    
    public static BiMap<List<ItemStack>, AlchemyArrayRecipe> getRecipes() {
        return (BiMap<List<ItemStack>, AlchemyArrayRecipe>)HashBiMap.create((Map)AlchemyArrayRecipeRegistry.recipes);
    }
    
    static {
        DEFAULT_RENDERER = new AlchemyCircleRenderer(new ResourceLocation("bloodmagic", "textures/models/AlchemyArrays/BaseArray.png"));
        AlchemyArrayRecipeRegistry.recipes = (BiMap<List<ItemStack>, AlchemyArrayRecipe>)HashBiMap.create();
        AlchemyArrayRecipeRegistry.effectMap = new HashMap<String, AlchemyArrayEffect>();
    }
    
    public static class AlchemyArrayRecipe
    {
        public final List<ItemStack> input;
        public final BiMap<ItemStackWrapper, AlchemyArrayEffect> catalystMap;
        public final BiMap<ItemStackWrapper, AlchemyCircleRenderer> circleMap;
        public AlchemyCircleRenderer defaultCircleRenderer;
        
        private AlchemyArrayRecipe(final List<ItemStack> input, final ItemStack catalystStack, final AlchemyArrayEffect arrayEffect, final AlchemyCircleRenderer circleRenderer, final boolean useless) {
            this.catalystMap = (BiMap<ItemStackWrapper, AlchemyArrayEffect>)HashBiMap.create();
            this.circleMap = (BiMap<ItemStackWrapper, AlchemyCircleRenderer>)HashBiMap.create();
            this.input = input;
            this.catalystMap.put((Object)ItemStackWrapper.getHolder(catalystStack), (Object)arrayEffect);
            this.defaultCircleRenderer = circleRenderer;
        }
        
        public AlchemyArrayRecipe(final ItemStack inputStack, final ItemStack catalystStack, final AlchemyArrayEffect arrayEffect, final AlchemyCircleRenderer circleRenderer) {
            this(Collections.singletonList(inputStack), catalystStack, arrayEffect, circleRenderer, false);
        }
        
        public AlchemyArrayRecipe(final String inputOreDict, final ItemStack catalystStack, final AlchemyArrayEffect arrayEffect, final AlchemyCircleRenderer circleRenderer) {
            this((List<ItemStack>)((OreDictionary.doesOreNameExist(inputOreDict) && OreDictionary.getOres(inputOreDict).size() > 0) ? OreDictionary.getOres(inputOreDict) : Collections.emptyList()), catalystStack, arrayEffect, circleRenderer, false);
        }
        
        public AlchemyArrayRecipe(final List<ItemStack> inputStacks, final ItemStack catalystStack, final AlchemyArrayEffect arrayEffect, final AlchemyCircleRenderer circleRenderer) {
            this(inputStacks, catalystStack, arrayEffect, circleRenderer, false);
        }
        
        public boolean doesInputMatchRecipe(final List<ItemStack> comparedList) {
            return comparedList != null && this.input != null && ((this.input.size() != 1 || comparedList.size() != 1) ? this.input.equals(comparedList) : this.input.get(0).func_77969_a((ItemStack)comparedList.get(0)));
        }
        
        public AlchemyArrayEffect getAlchemyArrayEffectForCatalyst(@Nullable final ItemStack comparedStack) {
            for (final Map.Entry<ItemStackWrapper, AlchemyArrayEffect> entry : this.catalystMap.entrySet()) {
                final ItemStack catalystStack = entry.getKey().toStack();
                if (comparedStack == null && catalystStack == null) {
                    return entry.getValue();
                }
                if (comparedStack == null) {
                    continue;
                }
                if (catalystStack == null) {
                    continue;
                }
                if (catalystStack.func_77969_a(comparedStack)) {
                    return entry.getValue();
                }
            }
            return null;
        }
        
        public AlchemyCircleRenderer getAlchemyArrayRendererForCatalyst(@Nullable final ItemStack comparedStack) {
            for (final Map.Entry<ItemStackWrapper, AlchemyCircleRenderer> entry : this.circleMap.entrySet()) {
                final ItemStack catalystStack = entry.getKey().toStack();
                if (comparedStack == null && catalystStack == null) {
                    return entry.getValue();
                }
                if (comparedStack == null) {
                    continue;
                }
                if (catalystStack == null) {
                    continue;
                }
                if (catalystStack.func_77969_a(comparedStack)) {
                    return entry.getValue();
                }
            }
            return this.defaultCircleRenderer;
        }
        
        public AlchemyCircleRenderer getDefaultCircleRenderer() {
            return this.defaultCircleRenderer;
        }
        
        public List<ItemStack> getInput() {
            return this.input;
        }
        
        public BiMap<ItemStackWrapper, AlchemyArrayEffect> getCatalystMap() {
            return this.catalystMap;
        }
        
        public BiMap<ItemStackWrapper, AlchemyCircleRenderer> getCircleMap() {
            return this.circleMap;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof AlchemyArrayRecipe)) {
                return false;
            }
            final AlchemyArrayRecipe that = (AlchemyArrayRecipe)o;
            Label_0054: {
                if (this.defaultCircleRenderer != null) {
                    if (this.defaultCircleRenderer.equals(that.defaultCircleRenderer)) {
                        break Label_0054;
                    }
                }
                else if (that.defaultCircleRenderer == null) {
                    break Label_0054;
                }
                return false;
            }
            Label_0089: {
                if (this.input != null) {
                    if (this.input.equals(that.input)) {
                        break Label_0089;
                    }
                }
                else if (that.input == null) {
                    break Label_0089;
                }
                return false;
            }
            if (this.catalystMap != null) {
                if (this.catalystMap.equals(that.catalystMap)) {
                    return (this.circleMap != null) ? this.circleMap.equals(that.circleMap) : (that.circleMap == null);
                }
            }
            else if (that.catalystMap == null) {
                return (this.circleMap != null) ? this.circleMap.equals(that.circleMap) : (that.circleMap == null);
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            int result = (this.defaultCircleRenderer != null) ? this.defaultCircleRenderer.hashCode() : 0;
            result = 31 * result + ((this.input != null) ? this.input.hashCode() : 0);
            result = 31 * result + ((this.catalystMap != null) ? this.catalystMap.hashCode() : 0);
            result = 31 * result + ((this.circleMap != null) ? this.circleMap.hashCode() : 0);
            return result;
        }
    }
}
