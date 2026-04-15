// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.machine;

import net.minecraft.nbt.NBTTagCompound;
import com.google.gson.JsonObject;
import com.google.common.collect.Lists;
import net.minecraft.nbt.NBTException;
import hellfirepvp.modularmachinery.common.util.nbt.NBTJsonDeserializer;
import com.google.gson.JsonArray;
import com.google.gson.JsonParseException;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.google.gson.JsonDeserializer;
import java.util.ArrayList;
import java.util.function.Consumer;
import hellfirepvp.modularmachinery.common.crafting.helper.RecipeCraftingContext;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentSelectorTag;
import net.minecraft.util.Tuple;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.tiles.TileMachineController;
import hellfirepvp.modularmachinery.common.crafting.ActiveMachineRecipe;
import hellfirepvp.modularmachinery.common.crafting.RecipeRegistry;
import hellfirepvp.modularmachinery.common.crafting.MachineRecipe;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import java.util.Iterator;
import hellfirepvp.modularmachinery.common.util.BlockArray;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.HashMap;
import hellfirepvp.modularmachinery.common.data.Config;
import hellfirepvp.modularmachinery.common.modifier.ModifierReplacement;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;

public class DynamicMachine
{
    @Nonnull
    private final ResourceLocation registryName;
    private String localizedName;
    private TaggedPositionBlockArray pattern;
    private int definedColor;
    private Map<BlockPos, List<ModifierReplacement>> modifiers;
    private boolean requiresBlueprint;
    
    public DynamicMachine(@Nonnull final ResourceLocation registryName) {
        this.localizedName = null;
        this.pattern = new TaggedPositionBlockArray();
        this.definedColor = Config.machineColor;
        this.modifiers = new HashMap<BlockPos, List<ModifierReplacement>>();
        this.requiresBlueprint = false;
        this.registryName = registryName;
    }
    
    public void setRequiresBlueprint() {
        this.requiresBlueprint = true;
    }
    
    public boolean requiresBlueprint() {
        return this.requiresBlueprint;
    }
    
    public TaggedPositionBlockArray getPattern() {
        return this.pattern;
    }
    
    public Map<BlockPos, List<ModifierReplacement>> getModifiers() {
        return this.modifiers;
    }
    
    @Nonnull
    public ModifierReplacementMap getModifiersAsMatchingReplacements() {
        final ModifierReplacementMap infoMap = new ModifierReplacementMap();
        for (final BlockPos pos : this.modifiers.keySet()) {
            infoMap.put(pos, (List<BlockArray.BlockInformation>)this.modifiers.get(pos).stream().map(ModifierReplacement::getBlockInformation).collect(Collectors.toList()));
        }
        return infoMap;
    }
    
    public void setLocalizedName(final String localizedName) {
        this.localizedName = localizedName;
    }
    
    @SideOnly(Side.CLIENT)
    public String getLocalizedName() {
        final String localizationKey = this.registryName.func_110624_b() + "." + this.registryName.func_110623_a();
        return I18n.func_188566_a(localizationKey) ? I18n.func_135052_a(localizationKey, new Object[0]) : ((this.localizedName != null) ? this.localizedName : localizationKey);
    }
    
    public int getMachineColor() {
        return this.definedColor;
    }
    
    @Nonnull
    public ResourceLocation getRegistryName() {
        return this.registryName;
    }
    
    @Nonnull
    public Iterable<MachineRecipe> getAvailableRecipes() {
        return RecipeRegistry.getRegistry().getRecipesFor(this);
    }
    
    public RecipeCraftingContext createContext(final ActiveMachineRecipe activeRecipe, final TileMachineController controller, final Collection<Tuple<MachineComponent<?>, ComponentSelectorTag>> taggedComponents, final Collection<ModifierReplacement> modifiers) {
        if (!activeRecipe.getRecipe().getOwningMachineIdentifier().equals((Object)this.getRegistryName())) {
            throw new IllegalArgumentException("Tried to create context for a recipe that doesn't belong to the referenced machine!");
        }
        final RecipeCraftingContext context = new RecipeCraftingContext(activeRecipe, controller);
        taggedComponents.forEach(tpl -> context.addComponent((MachineComponent<Object>)tpl.func_76341_a(), (ComponentSelectorTag)tpl.func_76340_b()));
        modifiers.forEach(context::addModifier);
        return context;
    }
    
    public static class ModifierReplacementMap extends HashMap<BlockPos, List<BlockArray.BlockInformation>>
    {
        public ModifierReplacementMap rotateYCCW() {
            final ModifierReplacementMap map = new ModifierReplacementMap();
            for (final BlockPos pos : ((HashMap<BlockPos, V>)this).keySet()) {
                final List<BlockArray.BlockInformation> infoList = ((HashMap<K, List<BlockArray.BlockInformation>>)this).get(pos);
                final List<BlockArray.BlockInformation> copyRotated = new ArrayList<BlockArray.BlockInformation>(infoList.size());
                for (final BlockArray.BlockInformation info : infoList) {
                    copyRotated.add(info.copyRotateYCCW());
                }
                map.put(new BlockPos(pos.func_177952_p(), pos.func_177956_o(), -pos.func_177958_n()), copyRotated);
            }
            return map;
        }
    }
    
    public static class MachineDeserializer implements JsonDeserializer<DynamicMachine>
    {
        public DynamicMachine deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
            final JsonObject root = json.getAsJsonObject();
            String registryName = JsonUtils.func_151219_a(root, "registryname", "");
            if (registryName.isEmpty()) {
                registryName = JsonUtils.func_151219_a(root, "registryName", "");
                if (registryName.isEmpty()) {
                    throw new JsonParseException("Invalid/Missing 'registryname' !");
                }
            }
            final String localized = JsonUtils.func_151219_a(root, "localizedname", "");
            if (localized.isEmpty()) {
                throw new JsonParseException("Invalid/Missing 'localizedname' !");
            }
            final JsonArray parts = JsonUtils.func_151213_a(root, "parts", new JsonArray());
            if (parts.size() == 0) {
                throw new JsonParseException("Empty/Missing 'parts'!");
            }
            final DynamicMachine machine = new DynamicMachine(new ResourceLocation("modularmachinery", registryName));
            machine.setLocalizedName(localized);
            if (root.has("requires-blueprint")) {
                final JsonElement elementBlueprint = root.get("requires-blueprint");
                if (!elementBlueprint.isJsonPrimitive() || !elementBlueprint.getAsJsonPrimitive().isBoolean()) {
                    throw new JsonParseException("'requires-blueprint' has to be either 'true' or 'false'!");
                }
                final boolean requiresBlueprint = elementBlueprint.getAsJsonPrimitive().getAsBoolean();
                if (requiresBlueprint) {
                    machine.setRequiresBlueprint();
                }
            }
            if (root.has("color")) {
                final JsonElement elementColor = root.get("color");
                if (!elementColor.isJsonPrimitive()) {
                    throw new JsonParseException("The Color defined in 'color' should be a hex integer number! Found " + elementColor.toString() + " instead!");
                }
                final String hexStr = elementColor.getAsJsonPrimitive().getAsString();
                int hexColor;
                try {
                    hexColor = Integer.parseInt(hexStr, 16);
                }
                catch (final NumberFormatException parseExc) {
                    throw new JsonParseException("The Color defined in 'color' should be a hex integer number! Found " + elementColor.toString() + " instead!", (Throwable)parseExc);
                }
                machine.definedColor = hexColor;
            }
            for (int i = 0; i < parts.size(); ++i) {
                final JsonElement element = parts.get(i);
                if (!element.isJsonObject()) {
                    throw new JsonParseException("A part of 'parts' is not a compound object!");
                }
                final JsonObject part = element.getAsJsonObject();
                NBTTagCompound match = null;
                if (part.has("nbt")) {
                    final JsonElement je = part.get("nbt");
                    if (!je.isJsonObject()) {
                        throw new JsonParseException("The ComponentType 'nbt' expects a json compound that defines the NBT tag to match the tileentity's nbt against!");
                    }
                    final String jsonStr = je.toString();
                    try {
                        match = NBTJsonDeserializer.deserialize(jsonStr);
                    }
                    catch (final NBTException exc) {
                        throw new JsonParseException("Error trying to parse NBTTag! Rethrowing exception...", (Throwable)exc);
                    }
                }
                if (!part.has("elements")) {
                    throw new JsonParseException("Part contained no element!");
                }
                final JsonElement partElement = part.get("elements");
                if (partElement.isJsonPrimitive() && partElement.getAsJsonPrimitive().isString()) {
                    final String strDesc = partElement.getAsString();
                    BlockArray.BlockInformation descr = MachineLoader.variableContext.get(strDesc);
                    if (descr == null) {
                        descr = new BlockArray.BlockInformation(Lists.newArrayList((Object[])new BlockArray.IBlockStateDescriptor[] { BlockArray.BlockInformation.getDescriptor(partElement.getAsString()) }));
                    }
                    else {
                        descr = descr.copy();
                    }
                    if (match != null) {
                        descr.setMatchingTag(match);
                    }
                    this.addDescriptorWithPattern(machine.getPattern(), descr, part);
                }
                else {
                    if (!partElement.isJsonArray()) {
                        throw new JsonParseException("'elements' has to either be a blockstate description, variable or array of blockstate descriptions!");
                    }
                    final JsonArray elementArray = partElement.getAsJsonArray();
                    final List<BlockArray.IBlockStateDescriptor> descriptors = Lists.newArrayList();
                    for (int xx = 0; xx < elementArray.size(); ++xx) {
                        final JsonElement p = elementArray.get(xx);
                        if (!p.isJsonPrimitive() || !p.getAsJsonPrimitive().isString()) {
                            throw new JsonParseException("Part elements of 'elements' have to be blockstate descriptions!");
                        }
                        final String prim = p.getAsString();
                        final BlockArray.BlockInformation descr2 = MachineLoader.variableContext.get(prim);
                        if (descr2 != null) {
                            descriptors.addAll(descr2.copy().matchingStates);
                        }
                        else {
                            descriptors.add(BlockArray.BlockInformation.getDescriptor(prim));
                        }
                    }
                    if (descriptors.isEmpty()) {
                        throw new JsonParseException("'elements' array didn't contain any blockstate descriptors!");
                    }
                    final BlockArray.BlockInformation bi = new BlockArray.BlockInformation(descriptors);
                    if (match != null) {
                        bi.setMatchingTag(match);
                    }
                    this.addDescriptorWithPattern(machine.getPattern(), bi, part);
                }
            }
            if (root.has("modifiers")) {
                final JsonElement partModifiers = root.get("modifiers");
                if (!partModifiers.isJsonArray()) {
                    throw new JsonParseException("'modifiers' has to be an array of modifiers!");
                }
                final JsonArray modifiersArray = partModifiers.getAsJsonArray();
                for (int j = 0; j < modifiersArray.size(); ++j) {
                    final JsonElement modifier = modifiersArray.get(j);
                    if (!modifier.isJsonObject()) {
                        throw new JsonParseException("Elements of 'modifiers' have to be objects!");
                    }
                    this.addModifierWithPattern(machine, (ModifierReplacement)context.deserialize((JsonElement)modifier.getAsJsonObject(), (Type)ModifierReplacement.class), modifier.getAsJsonObject());
                }
            }
            return machine;
        }
        
        private void addModifierWithPattern(final DynamicMachine machine, final ModifierReplacement mod, final JsonObject part) throws JsonParseException {
            final List<Integer> avX = new ArrayList<Integer>();
            final List<Integer> avY = new ArrayList<Integer>();
            final List<Integer> avZ = new ArrayList<Integer>();
            this.addCoordinates("x", part, avX);
            this.addCoordinates("y", part, avY);
            this.addCoordinates("z", part, avZ);
            for (final BlockPos permutation : this.buildPermutations(avX, avY, avZ)) {
                if (permutation.func_177958_n() == 0 && permutation.func_177956_o() == 0 && permutation.func_177952_p() == 0) {
                    continue;
                }
                machine.modifiers.putIfAbsent(permutation, Lists.newArrayList());
                machine.modifiers.get(permutation).add(mod);
            }
        }
        
        private void addDescriptorWithPattern(final TaggedPositionBlockArray pattern, final BlockArray.BlockInformation information, final JsonObject part) throws JsonParseException {
            final List<Integer> avX = new ArrayList<Integer>();
            final List<Integer> avY = new ArrayList<Integer>();
            final List<Integer> avZ = new ArrayList<Integer>();
            this.addCoordinates("x", part, avX);
            this.addCoordinates("y", part, avY);
            this.addCoordinates("z", part, avZ);
            String tag = null;
            if (part.has("selector-tag")) {
                final JsonElement strTag = part.get("selector-tag");
                if (!strTag.isJsonPrimitive()) {
                    throw new JsonParseException("The 'selector-tag' in an element must be a string!");
                }
                tag = strTag.getAsString();
            }
            final ComponentSelectorTag selector = (tag != null && !tag.isEmpty()) ? new ComponentSelectorTag(tag) : null;
            for (final BlockPos permutation : this.buildPermutations(avX, avY, avZ)) {
                if (permutation.func_177958_n() == 0 && permutation.func_177956_o() == 0 && permutation.func_177952_p() == 0) {
                    continue;
                }
                pattern.addBlock(permutation, information);
                if (tag == null || tag.isEmpty()) {
                    continue;
                }
                pattern.setTag(permutation, selector);
            }
        }
        
        private List<BlockPos> buildPermutations(final List<Integer> avX, final List<Integer> avY, final List<Integer> avZ) {
            final List<BlockPos> out = new ArrayList<BlockPos>(avX.size() * avY.size() * avZ.size());
            for (final int x : avX) {
                for (final int y : avY) {
                    for (final int z : avZ) {
                        out.add(new BlockPos(x, y, z));
                    }
                }
            }
            return out;
        }
        
        private void addCoordinates(final String key, final JsonObject part, final List<Integer> out) throws JsonParseException {
            if (!part.has(key)) {
                out.add(0);
                return;
            }
            final JsonElement coordinateElement = part.get(key);
            if (coordinateElement.isJsonPrimitive() && coordinateElement.getAsJsonPrimitive().isNumber()) {
                out.add(coordinateElement.getAsInt());
            }
            else if (coordinateElement.isJsonArray() && coordinateElement.getAsJsonArray().size() > 0) {
                for (final JsonElement element : coordinateElement.getAsJsonArray()) {
                    if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isNumber()) {
                        throw new JsonParseException("Expected only numbers in JsonArray " + coordinateElement.toString() + " but found " + element.toString());
                    }
                    out.add(element.getAsInt());
                }
            }
        }
    }
}
