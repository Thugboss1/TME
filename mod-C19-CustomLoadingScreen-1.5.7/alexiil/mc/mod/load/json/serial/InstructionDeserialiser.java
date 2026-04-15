// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json.serial;

import com.google.gson.JsonParseException;
import java.util.LinkedHashMap;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonObject;
import alexiil.mc.mod.load.json.ConfigManager;
import com.google.gson.JsonSyntaxException;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import java.util.Arrays;
import java.util.Map;
import alexiil.mc.mod.load.json.JsonInsn;

public enum InstructionDeserialiser implements IThrowingDeserialiser<JsonInsn>
{
    INSTANCE;
    
    private static final Map<String, TypeDeserialiser> types;
    private static String validTypes;
    
    private static void putType(final String type, final TypeDeserialiser des) {
        InstructionDeserialiser.types.put(type, des);
        InstructionDeserialiser.validTypes = Arrays.toString(InstructionDeserialiser.types.keySet().toArray());
    }
    
    @Override
    public JsonInsn deserialize0(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws InvalidExpressionException {
        if (json.isJsonObject()) {
            final JsonObject obj = json.getAsJsonObject();
            final String type = JsonUtils.func_151200_h(obj, "parent");
            final TypeDeserialiser des = InstructionDeserialiser.types.get(type);
            if (des != null) {
                final JsonInsn insn = des.deserialize(obj);
                insn.setSource((JsonElement)obj);
                return insn;
            }
            throw new JsonSyntaxException("Unknown instruction type" + type + ", should be one of " + InstructionDeserialiser.validTypes);
        }
        else {
            if (!json.isJsonPrimitive()) {
                throw new JsonSyntaxException("Expected an object or a string, found " + json);
            }
            final JsonPrimitive prim = json.getAsJsonPrimitive();
            if (prim.isString()) {
                return ConfigManager.getAsInsn(prim.getAsString());
            }
            throw new JsonSyntaxException("Expected an object or a string, found " + prim);
        }
    }
    
    private static String getOptionalString(final JsonObject obj, final String member, final String fallback) {
        if (obj.has(member)) {
            return JsonUtils.func_151200_h(obj, member);
        }
        return fallback;
    }
    
    private static JsonInsn.JsonInsnTranslate deserialiseTranslation(final JsonObject obj) {
        final String x = JsonUtils.func_151200_h(obj, "x");
        final String y = JsonUtils.func_151200_h(obj, "y");
        final String z = getOptionalString(obj, "z", "0");
        return new JsonInsn.JsonInsnTranslate(x, y, z);
    }
    
    private static JsonInsn.JsonInsnScale deserialiseScale(final JsonObject obj) {
        final String x = JsonUtils.func_151200_h(obj, "x");
        final String y = JsonUtils.func_151200_h(obj, "y");
        final String z = getOptionalString(obj, "z", "0");
        return new JsonInsn.JsonInsnScale(x, y, z);
    }
    
    private static JsonInsn.JsonInsnRotate deserialiseRotation(final JsonObject obj) {
        final String a = JsonUtils.func_151200_h(obj, "angle");
        final String x = getOptionalString(obj, "x", "0");
        final String y = getOptionalString(obj, "y", "0");
        final String z = getOptionalString(obj, "z", "0");
        return new JsonInsn.JsonInsnRotate(a, x, y, z);
    }
    
    private static JsonInsn deserialiseColour0(final JsonObject obj) {
        if (obj.has("rgb")) {
            final String rgb = JsonUtils.func_151200_h(obj, "argb");
            return createFromRgb(rgb);
        }
        if (obj.has("argb")) {
            final String argb = JsonUtils.func_151200_h(obj, "argb");
            return new JsonInsn.JsonInsnColourTogether(argb);
        }
        final String a = obj.has("a") ? JsonUtils.func_151200_h(obj, "a") : "0xFF";
        final String r = JsonUtils.func_151200_h(obj, "r");
        final String g = JsonUtils.func_151200_h(obj, "g");
        final String b = JsonUtils.func_151200_h(obj, "b");
        return new JsonInsn.JsonInsnColourSplit(a, r, g, b);
    }
    
    private static JsonInsn.JsonInsnColourTogether createFromRgb(final String rgb) {
        return new JsonInsn.JsonInsnColourTogether("0xFF_00_00_00 | (" + rgb + ")");
    }
    
    public static JsonInsn deserialiseColour(final JsonElement elem) {
        if (elem.isJsonPrimitive() && ((JsonPrimitive)elem).isString()) {
            final String argb = elem.getAsString();
            final JsonInsn.JsonInsnColourTogether insn = createFromRgb(argb);
            insn.setSource(elem);
            return insn;
        }
        if (elem.isJsonObject()) {
            final JsonInsn insn2 = deserialiseColour0(elem.getAsJsonObject());
            insn2.setSource(elem);
            return insn2;
        }
        throw new JsonSyntaxException("Expected an object or a string, got " + elem);
    }
    
    static {
        types = new LinkedHashMap<String, TypeDeserialiser>();
        InstructionDeserialiser.validTypes = "[]";
        putType("builtin/translate", InstructionDeserialiser::deserialiseTranslation);
        putType("builtin/scale", InstructionDeserialiser::deserialiseScale);
        putType("builtin/rotate", InstructionDeserialiser::deserialiseRotation);
        putType("builtin/colour", InstructionDeserialiser::deserialiseColour0);
    }
    
    @FunctionalInterface
    private interface TypeDeserialiser
    {
        JsonInsn deserialize(final JsonObject p0) throws JsonParseException;
    }
}
