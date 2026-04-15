// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.modifier;

import java.util.Iterator;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.machine.MachineLoader;
import net.minecraft.nbt.NBTException;
import hellfirepvp.modularmachinery.common.util.nbt.NBTJsonDeserializer;
import com.google.gson.JsonParseException;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.google.gson.JsonDeserializer;
import java.util.Collections;
import hellfirepvp.modularmachinery.common.util.MiscUtils;
import com.google.common.collect.Lists;
import java.util.List;
import hellfirepvp.modularmachinery.common.util.BlockArray;

public class ModifierReplacement
{
    private final BlockArray.BlockInformation info;
    private final List<RecipeModifier> modifier;
    private final List<String> description;
    
    public ModifierReplacement(final BlockArray.BlockInformation info, final List<RecipeModifier> modifier, final String description) {
        this.info = info;
        this.modifier = modifier;
        this.description = (description.isEmpty() ? Lists.newArrayList() : MiscUtils.splitStringBy(description, "\n"));
    }
    
    public BlockArray.BlockInformation getBlockInformation() {
        return this.info;
    }
    
    public List<RecipeModifier> getModifiers() {
        return Collections.unmodifiableList((List<? extends RecipeModifier>)this.modifier);
    }
    
    public List<String> getDescriptionLines() {
        return this.description;
    }
    
    public static class Deserializer implements JsonDeserializer<ModifierReplacement>
    {
        public ModifierReplacement deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
            NBTTagCompound match = null;
            final JsonObject part = json.getAsJsonObject();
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
                throw new JsonParseException("Modifier-tag contained no element!");
            }
            final JsonElement partElement = part.get("elements");
            BlockArray.BlockInformation blockInfo;
            if (partElement.isJsonPrimitive() && partElement.getAsJsonPrimitive().isString()) {
                final String strDesc = partElement.getAsString();
                blockInfo = MachineLoader.variableContext.get(strDesc);
                if (blockInfo == null) {
                    blockInfo = new BlockArray.BlockInformation(Lists.newArrayList((Object[])new BlockArray.IBlockStateDescriptor[] { BlockArray.BlockInformation.getDescriptor(partElement.getAsString()) }));
                }
                else {
                    blockInfo = blockInfo.copy();
                }
                if (match != null) {
                    blockInfo.setMatchingTag(match);
                }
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
                    final BlockArray.BlockInformation descr = MachineLoader.variableContext.get(prim);
                    if (descr != null) {
                        descriptors.addAll(descr.copy().matchingStates);
                    }
                    else {
                        descriptors.add(BlockArray.BlockInformation.getDescriptor(prim));
                    }
                }
                if (descriptors.isEmpty()) {
                    throw new JsonParseException("'elements' array didn't contain any blockstate descriptors!");
                }
                blockInfo = new BlockArray.BlockInformation(descriptors);
                if (match != null) {
                    blockInfo.setMatchingTag(match);
                }
            }
            if (!part.has("modifier") && !part.has("modifiers")) {
                throw new JsonParseException("'modifiers' tag not found!");
            }
            final JsonElement elementModifiers = part.has("modifier") ? part.get("modifier") : part.get("modifiers");
            final List<RecipeModifier> modifiers = Lists.newArrayList();
            if (elementModifiers.isJsonObject()) {
                modifiers.add((RecipeModifier)context.deserialize(elementModifiers, (Type)RecipeModifier.class));
            }
            else {
                if (!elementModifiers.isJsonArray()) {
                    throw new JsonParseException("'modifiers' tag needs to be either a single modifier object or an array of modifier objects!");
                }
                final JsonArray modifierArray = elementModifiers.getAsJsonArray();
                for (final JsonElement modifierElement : modifierArray) {
                    if (!modifierElement.isJsonObject()) {
                        throw new JsonParseException("'modifiers' array needs to consist of json objects, each a modifier object!");
                    }
                    modifiers.add((RecipeModifier)context.deserialize(modifierElement, (Type)RecipeModifier.class));
                }
            }
            final String description = part.has("description") ? part.getAsJsonPrimitive("description").getAsString() : "";
            return new ModifierReplacement(blockInfo, modifiers, description);
        }
    }
}
