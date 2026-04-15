// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.requirement.type;

import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.nbt.NBTException;
import hellfirepvp.modularmachinery.common.util.nbt.NBTJsonDeserializer;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import com.google.gson.JsonParseException;
import com.google.gson.JsonObject;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.crafting.requirement.RequirementFluid;
import hellfirepvp.modularmachinery.common.integration.ingredient.HybridFluid;

public class RequirementTypeFluid extends RequirementType<HybridFluid, RequirementFluid>
{
    @Override
    public RequirementFluid createRequirement(final IOType type, final JsonObject requirement) {
        if (!requirement.has("fluid") || !requirement.get("fluid").isJsonPrimitive() || !requirement.get("fluid").getAsJsonPrimitive().isString()) {
            throw new JsonParseException("The ComponentType 'fluid' expects an 'fluid'-entry that defines the type of fluid!");
        }
        if (!requirement.has("amount") || !requirement.get("amount").isJsonPrimitive() || !requirement.get("amount").getAsJsonPrimitive().isNumber()) {
            throw new JsonParseException("The ComponentType 'fluid' expects an 'amount'-entry that defines the type of fluid!");
        }
        final String fluidName = requirement.getAsJsonPrimitive("fluid").getAsString();
        int mbAmount = requirement.getAsJsonPrimitive("amount").getAsInt();
        final Fluid f = FluidRegistry.getFluid(fluidName);
        if (f == null) {
            throw new JsonParseException("The fluid specified in the 'fluid'-entry (" + fluidName + ") doesn't exist!");
        }
        mbAmount = Math.max(0, mbAmount);
        final FluidStack fluidStack = new FluidStack(f, mbAmount);
        final RequirementFluid req = new RequirementFluid(type, fluidStack);
        if (requirement.has("chance")) {
            if (!requirement.get("chance").isJsonPrimitive() || !requirement.getAsJsonPrimitive("chance").isNumber()) {
                throw new JsonParseException("'chance', if defined, needs to be a chance-number between 0 and 1!");
            }
            final float chance = requirement.getAsJsonPrimitive("chance").getAsFloat();
            if (chance >= 0.0f && chance <= 1.0f) {
                req.setChance(chance);
            }
        }
        if (requirement.has("nbt")) {
            if (!requirement.has("nbt") || !requirement.get("nbt").isJsonObject()) {
                throw new JsonParseException("The ComponentType 'nbt' expects a json compound that defines the NBT tag!");
            }
            final String nbtString = requirement.getAsJsonObject("nbt").toString();
            try {
                req.setMatchNBTTag(NBTJsonDeserializer.deserialize(nbtString));
            }
            catch (final NBTException exc) {
                throw new JsonParseException("Error trying to parse NBTTag! Rethrowing exception...", (Throwable)exc);
            }
            if (requirement.has("nbt-display")) {
                if (!requirement.has("nbt-display") || !requirement.get("nbt-display").isJsonObject()) {
                    throw new JsonParseException("The ComponentType 'nbt-display' expects a json compound that defines the NBT tag meant to be used for displaying!");
                }
                final String nbtDisplayString = requirement.getAsJsonObject("nbt-display").toString();
                try {
                    req.setDisplayNBTTag(NBTJsonDeserializer.deserialize(nbtDisplayString));
                }
                catch (final NBTException exc2) {
                    throw new JsonParseException("Error trying to parse NBTTag! Rethrowing exception...", (Throwable)exc2);
                }
            }
            else {
                req.setDisplayNBTTag(req.getTagMatch());
            }
        }
        return req;
    }
}
