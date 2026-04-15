// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.modifier;

import com.google.gson.JsonObject;
import hellfirepvp.modularmachinery.ModularMachinery;
import hellfirepvp.modularmachinery.common.crafting.IntegrationTypeHelper;
import net.minecraft.util.ResourceLocation;
import hellfirepvp.modularmachinery.common.lib.RegistriesMM;
import com.google.gson.JsonParseException;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.google.gson.JsonDeserializer;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import hellfirepvp.modularmachinery.common.crafting.helper.RecipeCraftingContext;
import hellfirepvp.modularmachinery.common.machine.IOType;
import javax.annotation.Nullable;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementType;

public class RecipeModifier
{
    public static final String IO_INPUT = "input";
    public static final String IO_OUTPUT = "output";
    public static final int OPERATION_ADD = 0;
    public static final int OPERATION_MULTIPLY = 1;
    @Nullable
    protected final RequirementType<?, ?> target;
    protected final IOType ioTarget;
    protected final float modifier;
    protected final int operation;
    protected final boolean chance;
    
    public RecipeModifier(@Nullable final RequirementType<?, ?> target, final IOType ioTarget, final float modifier, final int operation, final boolean affectsChance) {
        this.target = target;
        this.ioTarget = ioTarget;
        this.modifier = modifier;
        this.operation = operation;
        this.chance = affectsChance;
    }
    
    @Nullable
    public RequirementType<?, ?> getTarget() {
        return this.target;
    }
    
    public IOType getIOTarget() {
        return this.ioTarget;
    }
    
    public float getModifier() {
        return this.modifier;
    }
    
    public boolean affectsChance() {
        return this.chance;
    }
    
    public int getOperation() {
        return this.operation;
    }
    
    public static float applyModifiers(final RecipeCraftingContext context, final ComponentRequirement<?, ?> in, final float value, final boolean isChance) {
        final RequirementType<?, ?> target = (RequirementType<?, ?>)in.getRequirementType();
        return applyModifiers(context.getModifiers(target), target, in.getActionType(), value, isChance);
    }
    
    public static float applyModifiers(final Collection<RecipeModifier> modifiers, final ComponentRequirement<?, ?> in, final float value, final boolean isChance) {
        return applyModifiers(modifiers, (RequirementType<?, ?>)in.getRequirementType(), in.getActionType(), value, isChance);
    }
    
    public static float applyModifiers(final Collection<RecipeModifier> modifiers, final RequirementType<?, ?> target, final IOType ioType, final float value, final boolean isChance) {
        RecipeModifier mod = null;
        final List<RecipeModifier> applicable = modifiers.stream().filter(mod -> mod.getTarget().equals(target)).filter(mod -> ioType == null || mod.getIOTarget() == ioType).filter(mod -> mod.affectsChance() == isChance).collect((Collector<? super RecipeModifier, ?, List<RecipeModifier>>)Collectors.toList());
        float add = 0.0f;
        float mul = 1.0f;
        final Iterator<RecipeModifier> iterator = applicable.iterator();
        while (iterator.hasNext()) {
            mod = iterator.next();
            if (mod.getOperation() == 0) {
                add += mod.getModifier();
            }
            else {
                if (mod.getOperation() != 1) {
                    throw new RuntimeException("Unknown modifier operation: " + mod.getOperation());
                }
                mul *= mod.getModifier();
            }
        }
        return (value + add) * mul;
    }
    
    public static class Deserializer implements JsonDeserializer<RecipeModifier>
    {
        public RecipeModifier deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
            final JsonObject part = json.getAsJsonObject();
            if (!part.has("io") || !part.get("io").isJsonPrimitive() || !part.getAsJsonPrimitive("io").isString()) {
                throw new JsonParseException("'io' string-tag not found when deserializing recipemodifier!");
            }
            final String ioTarget = part.getAsJsonPrimitive("io").getAsString();
            final IOType ioType = IOType.getByString(ioTarget);
            if (ioType == null) {
                throw new JsonParseException("Unknown machine iotype: " + ioTarget);
            }
            if (!part.has("target") || !part.get("target").isJsonPrimitive() || !part.getAsJsonPrimitive("target").isString()) {
                throw new JsonParseException("'target' string-tag not found when deserializing recipemodifier!");
            }
            final String targetStr = part.getAsJsonPrimitive("target").getAsString();
            RequirementType<?, ?> target = (RequirementType<?, ?>)RegistriesMM.REQUIREMENT_TYPE_REGISTRY.getValue(new ResourceLocation(targetStr));
            if (target == null) {
                target = IntegrationTypeHelper.searchRequirementType(targetStr);
                if (target != null) {
                    ModularMachinery.log.info("[Modular Machinery]: Deprecated requirement name '" + targetStr + "'! Consider using " + target.getRegistryName().toString());
                }
            }
            if (!part.has("multiplier") || !part.get("multiplier").isJsonPrimitive() || !part.getAsJsonPrimitive("multiplier").isNumber()) {
                throw new JsonParseException("'multiplier' float-tag not found when deserializing recipemodifier!");
            }
            final float multiplier = part.getAsJsonPrimitive("multiplier").getAsFloat();
            if (!part.has("operation") || !part.get("operation").isJsonPrimitive() || !part.getAsJsonPrimitive("operation").isNumber()) {
                throw new JsonParseException("'operation' int-tag not found when deserializing recipemodifier!");
            }
            final int operation = part.getAsJsonPrimitive("operation").getAsInt();
            if (operation < 0 || operation > 1) {
                throw new JsonParseException("There are currently only operation 0 and 1 available (add and multiply)! Found: " + operation);
            }
            boolean affectsChance = false;
            if (part.has("affectChance")) {
                if (!part.get("affectChance").isJsonPrimitive() || !part.getAsJsonPrimitive("affectChance").isBoolean()) {
                    throw new JsonParseException("'affectChance', if defined, needs to be either true or false!");
                }
                affectsChance = part.getAsJsonPrimitive("affectChance").getAsBoolean();
            }
            return new RecipeModifier(target, ioType, multiplier, operation, affectsChance);
        }
    }
}
