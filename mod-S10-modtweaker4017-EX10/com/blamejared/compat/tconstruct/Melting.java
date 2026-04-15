// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.tconstruct;

import com.blamejared.mtlib.helpers.LogHelper;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.mantle.util.RecipeMatch;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.api.minecraft.CraftTweakerMC;
import com.blamejared.mtlib.utils.BaseAction;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import com.google.common.collect.LinkedListMultimap;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import slimeknights.tconstruct.library.smeltery.MeltingRecipe;
import com.blamejared.compat.tconstruct.recipes.MeltingRecipeTweaker;
import slimeknights.tconstruct.library.events.TinkerRegisterEvent;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.entity.IEntityDefinition;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fluids.FluidStack;
import java.util.Map;
import net.minecraftforge.fml.common.registry.EntityEntry;
import java.util.List;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.liquid.ILiquidStack;
import com.google.common.collect.Multimap;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.tconstruct.Melting")
@ZenRegister
@ModOnly("tconstruct")
public class Melting
{
    public static final Multimap<ILiquidStack, IItemStack> REMOVED_RECIPES;
    public static final List<EntityEntry> REMOVED_ENTITIES;
    public static final Map<EntityEntry, FluidStack> ADDED_ENTITIES;
    private static boolean init;
    
    private static void init() {
        if (!Melting.init) {
            MinecraftForge.EVENT_BUS.register((Object)new Melting());
            Melting.init = true;
        }
    }
    
    @ZenMethod
    public static void addRecipe(final ILiquidStack output, final IIngredient input, @Optional final int temp) {
        init();
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toFluid(output), input, temp));
    }
    
    @ZenMethod
    public static void addEntityMelting(final IEntityDefinition entity, final ILiquidStack stack) {
        init();
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddEntityMelting((EntityEntry)entity.getInternal(), InputHelper.toFluid(stack)));
    }
    
    @ZenMethod
    public static void removeRecipe(final ILiquidStack output, @Optional final IItemStack input) {
        init();
        CraftTweakerAPI.apply((IAction)new Remove(output, input));
    }
    
    @ZenMethod
    public static void removeEntityMelting(final IEntityDefinition entity) {
        init();
        CraftTweakerAPI.apply((IAction)new RemoveEntityMelting((EntityEntry)entity.getInternal()));
    }
    
    @SubscribeEvent
    public void onTinkerRegister(final TinkerRegisterEvent.MeltingRegisterEvent event) {
        if (event.getRecipe() instanceof MeltingRecipeTweaker) {
            return;
        }
        for (final Map.Entry<ILiquidStack, IItemStack> ent : Melting.REMOVED_RECIPES.entries()) {
            if (((MeltingRecipe)event.getRecipe()).getResult().isFluidEqual((FluidStack)ent.getKey().getInternal())) {
                if (ent.getValue() != null) {
                    if (!((MeltingRecipe)event.getRecipe()).input.matches(NonNullList.func_191197_a(1, (Object)ent.getValue().getInternal())).isPresent()) {
                        continue;
                    }
                    event.setCanceled(true);
                }
                else {
                    event.setCanceled(true);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onTinkerRegister(final TinkerRegisterEvent.EntityMeltingRegisterEvent event) {
        boolean remove = true;
        for (final Map.Entry<EntityEntry, FluidStack> entry : Melting.ADDED_ENTITIES.entrySet()) {
            if (event.getRecipe().equals(entry.getKey().getEntityClass())) {
                remove = false;
                event.setNewFluidStack((FluidStack)entry.getValue());
            }
        }
        if (remove) {
            for (final EntityEntry entity : Melting.REMOVED_ENTITIES) {
                if (entity.getEntityClass().equals(event.getRecipe())) {
                    event.setCanceled(true);
                }
            }
        }
    }
    
    static {
        REMOVED_RECIPES = (Multimap)LinkedListMultimap.create();
        REMOVED_ENTITIES = new LinkedList<EntityEntry>();
        ADDED_ENTITIES = new LinkedHashMap<EntityEntry, FluidStack>();
        Melting.init = false;
    }
    
    private static class Add extends BaseAction
    {
        private final FluidStack output;
        private final IIngredient ingredient;
        private final int temp;
        
        public Add(final FluidStack output, final IIngredient ingredient, final int temp) {
            super("Melting");
            this.output = output;
            this.temp = temp;
            this.ingredient = ingredient;
        }
        
        public void apply() {
            final List<ItemStack> validIngredients = (List<ItemStack>)this.ingredient.getItems().stream().map(CraftTweakerMC::getItemStack).collect(Collectors.toList());
            if (validIngredients.isEmpty()) {
                CraftTweakerAPI.logInfo("Could not find matching items for " + this.ingredient.toString() + ". Ignoring Melting recipe for " + this.output.getLocalizedName());
            }
            else if (this.temp == 0) {
                TinkerRegistry.registerMelting((MeltingRecipe)new MeltingRecipeTweaker(RecipeMatch.of((List)validIngredients, this.output.amount), this.output));
            }
            else {
                TinkerRegistry.registerMelting((MeltingRecipe)new MeltingRecipeTweaker(RecipeMatch.of((List)validIngredients, this.output.amount), this.output, this.temp));
            }
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.output);
        }
    }
    
    private static class AddEntityMelting extends BaseAction
    {
        private EntityEntry entity;
        private FluidStack output;
        
        public AddEntityMelting(final EntityEntry entity, final FluidStack input) {
            super("EntityMelting");
            this.entity = entity;
            this.output = input;
        }
        
        public void apply() {
            TinkerRegistry.registerEntityMelting(this.entity.getEntityClass(), this.output);
            Melting.ADDED_ENTITIES.put(this.entity, this.output);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.output);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ILiquidStack output;
        private IItemStack input;
        
        protected Remove(final ILiquidStack output, final IItemStack input) {
            super("Melting");
            this.output = output;
            this.input = input;
        }
        
        public void apply() {
            Melting.REMOVED_RECIPES.put((Object)this.output, (Object)this.input);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((IIngredient)this.output);
        }
    }
    
    private static class RemoveEntityMelting extends BaseAction
    {
        private EntityEntry entity;
        
        protected RemoveEntityMelting(final EntityEntry input) {
            super("EntityMelting");
            this.entity = input;
        }
        
        public void apply() {
            Melting.REMOVED_ENTITIES.add(this.entity);
        }
        
        protected String getRecipeInfo() {
            if (this.entity == null) {
                return "null";
            }
            return this.entity.getName();
        }
    }
}
