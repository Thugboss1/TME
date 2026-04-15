// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting;

import hellfirepvp.modularmachinery.common.crafting.helper.ComponentSelectorTag;
import hellfirepvp.modularmachinery.ModularMachinery;
import hellfirepvp.modularmachinery.common.lib.RegistriesMM;
import hellfirepvp.modularmachinery.common.crafting.command.RecipeRunnableCommand;
import java.util.function.Consumer;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.Arrays;
import com.google.common.collect.Iterables;
import com.google.gson.JsonParseException;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.google.gson.JsonDeserializer;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementType;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.lib.RequirementTypesMM;
import hellfirepvp.modularmachinery.common.modifier.RecipeModifier;
import java.util.function.Function;
import javax.annotation.Nullable;
import hellfirepvp.modularmachinery.common.machine.MachineRegistry;
import hellfirepvp.modularmachinery.common.machine.DynamicMachine;
import java.util.Iterator;
import hellfirepvp.modularmachinery.common.crafting.requirement.RequirementEnergy;
import java.util.Collections;
import com.google.common.collect.Lists;
import hellfirepvp.modularmachinery.common.crafting.command.RecipeCommandContainer;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import java.util.List;
import net.minecraft.util.ResourceLocation;

public class MachineRecipe implements Comparable<MachineRecipe>
{
    private static int counter;
    private final int sortId;
    private final String recipeFilePath;
    private final ResourceLocation owningMachine;
    private final ResourceLocation registryName;
    private final int tickTime;
    private final List<ComponentRequirement<?, ?>> recipeRequirements;
    private final RecipeCommandContainer commandContainer;
    private final int configuredPriority;
    private final boolean voidPerTickFailure;
    
    public MachineRecipe(final String path, final ResourceLocation registryName, final ResourceLocation owningMachine, final int tickTime, final int configuredPriority, final boolean voidPerTickFailure) {
        this.recipeRequirements = Lists.newArrayList();
        this.commandContainer = new RecipeCommandContainer();
        this.sortId = MachineRecipe.counter;
        ++MachineRecipe.counter;
        this.recipeFilePath = path;
        this.registryName = registryName;
        this.owningMachine = owningMachine;
        this.tickTime = tickTime;
        this.configuredPriority = configuredPriority;
        this.voidPerTickFailure = voidPerTickFailure;
    }
    
    public String getRecipeFilePath() {
        return this.recipeFilePath;
    }
    
    public ResourceLocation getRegistryName() {
        return this.registryName;
    }
    
    public ResourceLocation getOwningMachineIdentifier() {
        return this.owningMachine;
    }
    
    public List<ComponentRequirement<?, ?>> getCraftingRequirements() {
        return Collections.unmodifiableList((List<? extends ComponentRequirement<?, ?>>)this.recipeRequirements);
    }
    
    public RecipeCommandContainer getCommandContainer() {
        return this.commandContainer;
    }
    
    public void addRequirement(final ComponentRequirement<?, ?> requirement) {
        if (requirement instanceof RequirementEnergy) {
            for (final ComponentRequirement<?, ?> req : this.recipeRequirements) {
                if (req instanceof RequirementEnergy && req.getActionType() == requirement.getActionType()) {
                    throw new IllegalStateException("Tried to add multiple energy requirements for the same ioType! Please only add one for each ioType!");
                }
            }
        }
        this.recipeRequirements.add(requirement);
    }
    
    public int getRecipeTotalTickTime() {
        return this.tickTime;
    }
    
    public int getConfiguredPriority() {
        return this.configuredPriority;
    }
    
    public boolean doesCancelRecipeOnPerTickFailure() {
        return this.voidPerTickFailure;
    }
    
    @Nullable
    public DynamicMachine getOwningMachine() {
        return MachineRegistry.getRegistry().getMachine(this.getOwningMachineIdentifier());
    }
    
    public MachineRecipe copy(final Function<ResourceLocation, ResourceLocation> registryNameChange, final ResourceLocation newOwningMachineIdentifier, final List<RecipeModifier> modifiers) {
        final MachineRecipe copy = new MachineRecipe(this.getRecipeFilePath(), registryNameChange.apply(this.getRegistryName()), newOwningMachineIdentifier, Math.round(RecipeModifier.applyModifiers(modifiers, RequirementTypesMM.REQUIREMENT_DURATION, null, (float)this.getRecipeTotalTickTime(), false)), this.getConfiguredPriority(), this.doesCancelRecipeOnPerTickFailure());
        for (final ComponentRequirement<?, ?> requirement : this.getCraftingRequirements()) {
            copy.addRequirement(requirement.deepCopyModified(modifiers));
        }
        return copy;
    }
    
    @Override
    public int compareTo(final MachineRecipe o) {
        return Integer.compare(this.buildWeight(), o.buildWeight());
    }
    
    private int buildWeight() {
        int weightOut = this.sortId;
        for (final ComponentRequirement req : this.recipeRequirements) {
            if (req.getActionType() == IOType.OUTPUT) {
                continue;
            }
            weightOut -= req.getSortingWeight();
        }
        return weightOut;
    }
    
    static {
        MachineRecipe.counter = 0;
    }
    
    public static class MachineRecipeContainer
    {
        private final MachineRecipe parent;
        private List<ResourceLocation> recipeOwnerList;
        
        private MachineRecipeContainer(final MachineRecipe copyParent) {
            this.recipeOwnerList = Lists.newLinkedList();
            this.parent = copyParent;
        }
        
        public List<MachineRecipe> getRecipes() {
            final List<MachineRecipe> out = Lists.newArrayListWithCapacity(this.recipeOwnerList.size());
            for (int i = 0; i < this.recipeOwnerList.size(); ++i) {
                final ResourceLocation location = this.recipeOwnerList.get(i);
                final MachineRecipe rec = new MachineRecipe(this.parent.recipeFilePath + "_sub_" + i, new ResourceLocation(this.parent.registryName.func_110624_b(), this.parent.registryName.func_110623_a() + "_sub_" + i), location, this.parent.tickTime, this.parent.configuredPriority, this.parent.voidPerTickFailure);
                for (final ComponentRequirement req : this.parent.recipeRequirements) {
                    rec.recipeRequirements.add(req.deepCopy());
                }
                out.add(rec);
            }
            return out;
        }
    }
    
    public static class Deserializer implements JsonDeserializer<MachineRecipeContainer>
    {
        public MachineRecipeContainer deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
            final JsonObject root = json.getAsJsonObject();
            if (!root.has("machine")) {
                throw new JsonParseException("No 'machine'-entry specified!");
            }
            if (!root.has("registryName") && !root.has("registryname")) {
                throw new JsonParseException("No 'registryName'-entry specified!");
            }
            if (!root.has("recipeTime")) {
                throw new JsonParseException("No 'recipeTime'-entry specified!");
            }
            final JsonElement elementMachine = root.get("machine");
            final List<ResourceLocation> qualifiedMachineNames = Lists.newLinkedList();
            if (elementMachine.isJsonArray()) {
                if (elementMachine.getAsJsonArray().size() <= 0) {
                    throw new JsonParseException("'machine' is an array, but it's empty! Provide at least 1 owning-machine name!");
                }
                final JsonArray jar = elementMachine.getAsJsonArray();
                for (final JsonElement je : jar) {
                    if (!je.isJsonPrimitive() || !je.getAsJsonPrimitive().isString()) {
                        throw new JsonParseException("Found an element in the array specified in 'machine' that is not a string! " + je.toString());
                    }
                    qualifiedMachineNames.add(new ResourceLocation("modularmachinery", je.getAsJsonPrimitive().getAsString()));
                }
                if (qualifiedMachineNames.isEmpty()) {
                    throw new JsonParseException("'machine' is an array, but it's empty! Provide at least 1 owning-machine name!");
                }
            }
            else {
                if (!elementMachine.isJsonPrimitive() || !elementMachine.getAsJsonPrimitive().isString()) {
                    throw new JsonParseException("'machine' has to be either an array of strings or just a string! - Found " + elementMachine.toString() + " instead!");
                }
                qualifiedMachineNames.add(new ResourceLocation("modularmachinery", elementMachine.getAsJsonPrimitive().getAsString()));
            }
            JsonElement elementRegistryName = root.get("registryName");
            if (elementRegistryName == null) {
                elementRegistryName = root.get("registryname");
            }
            if (!elementRegistryName.isJsonPrimitive() || !elementRegistryName.getAsJsonPrimitive().isString()) {
                throw new JsonParseException("'registryName' has to have as value only a String that defines its unique registry name!");
            }
            final JsonElement elementTime = root.get("recipeTime");
            if (!elementTime.isJsonPrimitive() || !elementTime.getAsJsonPrimitive().isNumber()) {
                throw new JsonParseException("'recipeTime' has to be a number!");
            }
            int priority = 0;
            if (root.has("priority")) {
                final JsonElement elementPriority = root.get("priority");
                if (!elementPriority.isJsonPrimitive() || !elementPriority.getAsJsonPrimitive().isNumber()) {
                    throw new JsonParseException("'priority' has to be a number! (if specified)");
                }
                priority = elementPriority.getAsInt();
            }
            boolean voidPerTickFailure = false;
            if (root.has("cancelIfPerTickFails")) {
                final JsonElement elementDeletePerTick = root.get("cancelIfPerTickFails");
                if (!elementDeletePerTick.isJsonPrimitive() || !elementDeletePerTick.getAsJsonPrimitive().isBoolean()) {
                    throw new JsonParseException("'cancelIfPerTickFails' has to be a boolean! (if specified)");
                }
                voidPerTickFailure = elementDeletePerTick.getAsBoolean();
            }
            final ResourceLocation parentName = (ResourceLocation)Iterables.getFirst((Iterable)qualifiedMachineNames, (Object)null);
            if (parentName == null) {
                throw new IllegalStateException("Couldn't find machine name from qualified-names list: " + Arrays.toString(qualifiedMachineNames.toArray()));
            }
            final String registryName = elementRegistryName.getAsJsonPrimitive().getAsString();
            final int recipeTime = elementTime.getAsJsonPrimitive().getAsInt();
            final MachineRecipe recipe = new MachineRecipe(RecipeLoader.currentlyReadingPath, new ResourceLocation("modularmachinery", registryName), parentName, recipeTime, priority, voidPerTickFailure);
            final MachineRecipeContainer outContainer = new MachineRecipeContainer(recipe);
            outContainer.recipeOwnerList.addAll(qualifiedMachineNames);
            if (!root.has("requirements")) {
                throw new JsonParseException("No 'requirements'-entry specified!");
            }
            final JsonElement elementRequirements = root.get("requirements");
            if (!elementRequirements.isJsonArray()) {
                throw new JsonParseException("'requirements' should be an array of recipe requirements!");
            }
            final JsonArray requirementsArray = elementRequirements.getAsJsonArray();
            for (int i = 0; i < requirementsArray.size(); ++i) {
                final JsonElement elementRequirement = requirementsArray.get(i);
                if (!elementRequirement.isJsonObject()) {
                    throw new JsonParseException("Each element in the 'requirements' array needs to be a fully defined requirement-object!");
                }
                recipe.recipeRequirements.add(context.deserialize(elementRequirement, (Type)ComponentRequirement.class));
            }
            if (recipe.recipeRequirements.isEmpty()) {
                throw new JsonParseException("A recipe needs to have at least 1 requirement!");
            }
            this.loadCommands(root, context, "startCommands", cmd -> recipe.getCommandContainer().addStartCommand(cmd));
            this.loadCommands(root, context, "processingCommands", cmd -> recipe.getCommandContainer().addProcessingCommand(cmd));
            this.loadCommands(root, context, "finishCommands", cmd -> recipe.getCommandContainer().addFinishCommand(cmd));
            return outContainer;
        }
        
        private void loadCommands(final JsonObject root, final JsonDeserializationContext context, final String arrayTag, final Consumer<RecipeRunnableCommand> addFunction) {
            if (root.has(arrayTag)) {
                final JsonElement elementStartCommands = root.get(arrayTag);
                if (!elementStartCommands.isJsonArray()) {
                    throw new JsonParseException(arrayTag + " should be an array of commands!");
                }
                for (final JsonElement je : elementStartCommands.getAsJsonArray()) {
                    addFunction.accept((RecipeRunnableCommand)context.deserialize(je, (Type)RecipeRunnableCommand.class));
                }
            }
        }
    }
    
    public static class ComponentDeserializer implements JsonDeserializer<ComponentRequirement>
    {
        public ComponentRequirement<?, ?> deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
            if (!json.isJsonObject()) {
                throw new JsonParseException("Component Requirements have to be objects!");
            }
            final JsonObject requirement = json.getAsJsonObject();
            if (!requirement.has("type") || !requirement.get("type").isJsonPrimitive() || !requirement.get("type").getAsJsonPrimitive().isString()) {
                throw new JsonParseException("'type' of a requirement is missing or isn't a string!");
            }
            final String type = requirement.getAsJsonPrimitive("type").getAsString();
            if (!requirement.has("io-type") || !requirement.get("io-type").isJsonPrimitive() || !requirement.get("io-type").getAsJsonPrimitive().isString()) {
                throw new JsonParseException("'io-type' of a requirement is missing or isn't a string!");
            }
            final String ioType = requirement.getAsJsonPrimitive("io-type").getAsString();
            RequirementType<?, ?> requirementType = (RequirementType<?, ?>)RegistriesMM.REQUIREMENT_TYPE_REGISTRY.getValue(new ResourceLocation(type));
            if (requirementType == null) {
                requirementType = IntegrationTypeHelper.searchRequirementType(type);
                if (requirementType != null) {
                    ModularMachinery.log.info("[Modular Machinery]: Deprecated requirement name '" + type + "'! Consider using " + requirementType.getRegistryName().toString());
                }
            }
            if (requirementType == null) {
                throw new JsonParseException("'" + type + "' is not a valid RequirementType!");
            }
            final IOType machineIoType = IOType.getByString(ioType);
            if (machineIoType == null) {
                throw new JsonParseException("'" + ioType + "' is not a valid IOType!");
            }
            final ComponentRequirement<?, ?> req = requirementType.createRequirement(machineIoType, requirement);
            if (requirement.has("selector-tag")) {
                final JsonElement strTag = requirement.get("selector-tag");
                if (!strTag.isJsonPrimitive()) {
                    throw new JsonParseException("The 'selector-tag' in an requirement must be a string!");
                }
                if (!strTag.getAsString().isEmpty()) {
                    req.setTag(new ComponentSelectorTag(strTag.getAsString()));
                }
            }
            return req;
        }
    }
}
