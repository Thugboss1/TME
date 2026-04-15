// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.adapter;

import java.util.Iterator;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.google.gson.JsonDeserializer;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.ArrayList;
import hellfirepvp.modularmachinery.common.crafting.MachineRecipe;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import hellfirepvp.modularmachinery.common.modifier.RecipeModifier;
import java.util.List;
import net.minecraft.util.ResourceLocation;

public class RecipeAdapterAccessor
{
    private final ResourceLocation owningMachine;
    private final ResourceLocation adapterKey;
    private List<RecipeModifier> modifiers;
    private List<ComponentRequirement<?, ?>> additionalRecipeRequirements;
    private List<MachineRecipe> cacheLoaded;
    
    private RecipeAdapterAccessor(final ResourceLocation owningMachine, final ResourceLocation adapterKey) {
        this.modifiers = new ArrayList<RecipeModifier>();
        this.additionalRecipeRequirements = new ArrayList<ComponentRequirement<?, ?>>();
        this.cacheLoaded = new LinkedList<MachineRecipe>();
        this.owningMachine = owningMachine;
        this.adapterKey = adapterKey;
    }
    
    public ResourceLocation getOwningMachine() {
        return this.owningMachine;
    }
    
    public ResourceLocation getAdapterKey() {
        return this.adapterKey;
    }
    
    public void addModifier(final RecipeModifier modifier) {
        this.modifiers.add(modifier);
    }
    
    public void addRequirement(final ComponentRequirement<?, ?> requirement) {
        this.additionalRecipeRequirements.add(requirement);
    }
    
    public List<MachineRecipe> loadRecipesForAdapter() {
        this.cacheLoaded.clear();
        final Collection<MachineRecipe> recipes = RecipeAdapterRegistry.createRecipesFor(this.owningMachine, this.adapterKey, this.modifiers, this.additionalRecipeRequirements);
        if (recipes != null) {
            this.cacheLoaded.addAll(recipes);
        }
        return this.cacheLoaded;
    }
    
    public List<MachineRecipe> getCachedRecipes() {
        return (List<MachineRecipe>)ImmutableList.copyOf((Collection)this.cacheLoaded);
    }
    
    public static class Deserializer implements JsonDeserializer<RecipeAdapterAccessor>
    {
        public RecipeAdapterAccessor deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
            final JsonObject root = json.getAsJsonObject();
            if (!root.has("machine")) {
                throw new JsonParseException("No 'machine'-entry specified!");
            }
            if (!root.has("adapter")) {
                throw new JsonParseException("No 'adapter'-entry specified!");
            }
            final JsonElement elementMachine = root.get("machine");
            if (!elementMachine.isJsonPrimitive() || !elementMachine.getAsJsonPrimitive().isString()) {
                throw new JsonParseException("'machine' has to have as value only a String that defines its owning machine!");
            }
            final JsonElement elementAdapter = root.get("adapter");
            if (!elementAdapter.isJsonPrimitive() || !elementAdapter.getAsJsonPrimitive().isString()) {
                throw new JsonParseException("'adapter' has to have as value only a String that defines the name of the adapter!");
            }
            final ResourceLocation owningMachineKey = new ResourceLocation("modularmachinery", elementMachine.getAsJsonPrimitive().getAsString());
            final ResourceLocation adapterKey = new ResourceLocation(elementAdapter.getAsJsonPrimitive().getAsString());
            final RecipeAdapterAccessor adapterAccessor = new RecipeAdapterAccessor(owningMachineKey, adapterKey, null);
            if (root.has("modifiers")) {
                if (!root.get("modifiers").isJsonArray()) {
                    throw new JsonParseException("'modifiers' has to be an array of modifier objects!");
                }
                final JsonArray modifierList = root.getAsJsonArray("modifiers");
                for (final JsonElement element : modifierList) {
                    if (!element.isJsonObject()) {
                        throw new JsonParseException("Elements of 'modifiers' have to be modifier objects!");
                    }
                    adapterAccessor.addModifier((RecipeModifier)context.deserialize((JsonElement)element.getAsJsonObject(), (Type)RecipeModifier.class));
                }
            }
            if (root.has("requirements")) {
                if (!root.get("requirements").isJsonArray()) {
                    throw new JsonParseException("'requirements' has to be an array of requirement objects!");
                }
                final JsonArray additionalRequirementArray = root.getAsJsonArray("requirements");
                for (final JsonElement element : additionalRequirementArray) {
                    if (!element.isJsonObject()) {
                        throw new JsonParseException("Elements of 'requirements' have to be requirement objects!");
                    }
                    adapterAccessor.addRequirement((ComponentRequirement<?, ?>)context.deserialize((JsonElement)element.getAsJsonObject(), (Type)ComponentRequirement.class));
                }
            }
            return adapterAccessor;
        }
    }
}
