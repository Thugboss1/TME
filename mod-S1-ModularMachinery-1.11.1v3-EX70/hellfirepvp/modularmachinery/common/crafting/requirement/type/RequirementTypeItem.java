// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.requirement.type;

import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import net.minecraft.nbt.NBTException;
import hellfirepvp.modularmachinery.common.util.nbt.NBTJsonDeserializer;
import net.minecraft.init.Items;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import com.google.gson.JsonParseException;
import com.google.gson.JsonObject;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.crafting.requirement.RequirementItem;
import net.minecraft.item.ItemStack;

public class RequirementTypeItem extends RequirementType<ItemStack, RequirementItem>
{
    @Override
    public RequirementItem createRequirement(final IOType type, final JsonObject jsonObject) {
        if (!jsonObject.has("item") || !jsonObject.get("item").isJsonPrimitive() || !jsonObject.get("item").getAsJsonPrimitive().isString()) {
            throw new JsonParseException("The ComponentType 'item' expects an 'item'-entry that defines the item!");
        }
        String itemDefinition = jsonObject.getAsJsonPrimitive("item").getAsString();
        int meta = 0;
        final int indexMeta = itemDefinition.indexOf(64);
        if (indexMeta != -1 && indexMeta != itemDefinition.length() - 1) {
            try {
                meta = Integer.parseInt(itemDefinition.substring(indexMeta + 1));
            }
            catch (final NumberFormatException exc) {
                throw new JsonParseException("Expected a metadata number, got " + itemDefinition.substring(indexMeta + 1), (Throwable)exc);
            }
            itemDefinition = itemDefinition.substring(0, indexMeta);
        }
        int amount = 1;
        if (jsonObject.has("amount")) {
            if (!jsonObject.get("amount").isJsonPrimitive() || !jsonObject.getAsJsonPrimitive("amount").isNumber()) {
                throw new JsonParseException("'amount', if defined, needs to be a amount-number!");
            }
            amount = MathHelper.func_76125_a(jsonObject.getAsJsonPrimitive("amount").getAsInt(), 1, 64);
        }
        final ResourceLocation res = new ResourceLocation(itemDefinition);
        RequirementItem req;
        if (res.func_110624_b().equalsIgnoreCase("any") && res.func_110623_a().equalsIgnoreCase("fuel")) {
            if (type == IOType.OUTPUT) {
                throw new JsonParseException("You cannot define 'fuel' as item output! Offending item-output entry: " + res.toString());
            }
            if (!jsonObject.has("time") || !jsonObject.get("time").isJsonPrimitive() || !jsonObject.get("time").getAsJsonPrimitive().isNumber()) {
                throw new JsonParseException("If you define any:fuel as item input, you have to define the burntime required in total in the 'time' entry alongside the 'item' entry!");
            }
            final int burntime = jsonObject.getAsJsonPrimitive("time").getAsInt();
            req = new RequirementItem(type, burntime);
        }
        else if (res.func_110624_b().equalsIgnoreCase("ore")) {
            req = new RequirementItem(type, itemDefinition.substring(4), amount);
        }
        else {
            final Item item = (Item)ForgeRegistries.ITEMS.getValue(res);
            if (item == null || item == Items.field_190931_a) {
                throw new JsonParseException("Couldn't find item with registryName '" + res.toString() + "' !");
            }
            ItemStack result;
            if (meta > 0) {
                result = new ItemStack(item, amount, meta);
            }
            else {
                result = new ItemStack(item, amount);
            }
            req = new RequirementItem(type, result);
        }
        if (jsonObject.has("chance")) {
            if (!jsonObject.get("chance").isJsonPrimitive() || !jsonObject.getAsJsonPrimitive("chance").isNumber()) {
                throw new JsonParseException("'chance', if defined, needs to be a chance-number between 0 and 1!");
            }
            final float chance = jsonObject.getAsJsonPrimitive("chance").getAsFloat();
            if (chance >= 0.0f && chance <= 1.0f) {
                req.setChance(chance);
            }
        }
        if (jsonObject.has("nbt")) {
            if (!jsonObject.has("nbt") || !jsonObject.get("nbt").isJsonObject()) {
                throw new JsonParseException("The ComponentType 'nbt' expects a json compound that defines the NBT tag!");
            }
            final String nbtString = jsonObject.getAsJsonObject("nbt").toString();
            try {
                req.tag = NBTJsonDeserializer.deserialize(nbtString);
            }
            catch (final NBTException exc2) {
                throw new JsonParseException("Error trying to parse NBTTag! Rethrowing exception...", (Throwable)exc2);
            }
            if (jsonObject.has("nbt-display")) {
                if (!jsonObject.has("nbt-display") || !jsonObject.get("nbt-display").isJsonObject()) {
                    throw new JsonParseException("The ComponentType 'nbt-display' expects a json compound that defines the NBT tag meant to be used for displaying!");
                }
                final String nbtDisplayString = jsonObject.getAsJsonObject("nbt-display").toString();
                try {
                    req.previewDisplayTag = NBTJsonDeserializer.deserialize(nbtDisplayString);
                }
                catch (final NBTException exc3) {
                    throw new JsonParseException("Error trying to parse NBTTag! Rethrowing exception...", (Throwable)exc3);
                }
            }
            else {
                req.previewDisplayTag = req.tag.func_74737_b();
            }
        }
        return req;
    }
}
