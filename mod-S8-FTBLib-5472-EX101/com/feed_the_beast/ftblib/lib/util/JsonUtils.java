// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util;

import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import java.util.Collection;
import java.util.Map;
import net.minecraft.util.text.event.HoverEvent;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.TextFormatting;
import com.google.gson.JsonParseException;
import com.feed_the_beast.ftblib.lib.math.Ticks;
import net.minecraft.util.ResourceLocation;
import java.util.Iterator;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentKeybind;
import net.minecraft.util.text.TextComponentSelector;
import net.minecraft.util.text.TextComponentScore;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.util.text_components.Notification;
import com.feed_the_beast.ftblib.lib.util.text_components.TextComponentCountdown;
import com.feed_the_beast.ftblib.lib.ATHelper;
import com.google.gson.JsonObject;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import com.google.gson.JsonArray;
import net.minecraft.world.storage.ThreadedFileIOBase;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.io.FileOutputStream;
import java.io.File;
import java.io.StringWriter;
import com.google.gson.JsonIOException;
import com.google.gson.stream.JsonWriter;
import java.io.Writer;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonToken;
import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import java.io.Reader;
import com.google.gson.JsonNull;
import javax.annotation.Nullable;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class JsonUtils
{
    public static final JsonPrimitive JSON_TRUE;
    public static final JsonPrimitive JSON_FALSE;
    public static final JsonPrimitive JSON_EMPTY_STRING;
    public static final JsonPrimitive JSON_ZERO;
    
    public static boolean isNull(@Nullable final JsonElement element) {
        return element == null || element == JsonNull.INSTANCE || element.isJsonNull();
    }
    
    public static JsonElement nonnull(@Nullable final JsonElement json) {
        return (JsonElement)(isNull(json) ? JsonNull.INSTANCE : json);
    }
    
    public static JsonElement parse(@Nullable final Reader reader) throws Exception {
        if (reader == null) {
            return (JsonElement)JsonNull.INSTANCE;
        }
        final JsonReader jsonReader = new JsonReader(reader);
        final boolean lenient = jsonReader.isLenient();
        jsonReader.setLenient(true);
        final JsonElement element = Streams.parse(jsonReader);
        if (!element.isJsonNull() && jsonReader.peek() != JsonToken.END_DOCUMENT) {
            throw new JsonSyntaxException("Did not consume the entire document.");
        }
        return element;
    }
    
    public static void toJson(final Writer writer, @Nullable final JsonElement element, final boolean prettyPrinting) {
        if (isNull(element)) {
            try {
                writer.write("null");
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
            return;
        }
        final JsonWriter jsonWriter = new JsonWriter(writer);
        jsonWriter.setLenient(true);
        jsonWriter.setHtmlSafe(false);
        jsonWriter.setSerializeNulls(true);
        if (prettyPrinting) {
            jsonWriter.setIndent("\t");
        }
        try {
            Streams.write(element, jsonWriter);
        }
        catch (final Exception ex2) {
            throw new JsonIOException((Throwable)ex2);
        }
    }
    
    public static String toJson(@Nullable final JsonElement element, final boolean prettyPrinting) {
        final StringWriter writer = new StringWriter();
        toJson(writer, element, prettyPrinting);
        return writer.toString();
    }
    
    public static void toJson(final File file, @Nullable final JsonElement element, final boolean prettyPrinting) {
        try (final OutputStreamWriter output = new OutputStreamWriter(new FileOutputStream(FileUtils.newFile(file)), StandardCharsets.UTF_8);
             final BufferedWriter writer = new BufferedWriter(output)) {
            toJson(writer, element, prettyPrinting);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    public static String toJson(@Nullable final JsonElement element) {
        return toJson(element, false);
    }
    
    public static void toJson(final File file, @Nullable final JsonElement element) {
        toJson(file, element, true);
    }
    
    public static void toJsonSafe(final File file, @Nullable final JsonElement element) {
        ThreadedFileIOBase.func_178779_a().func_75735_a(() -> {
            toJson(file, element);
            return false;
        });
    }
    
    public static JsonArray toArray(final JsonElement element) {
        if (element.isJsonArray()) {
            return element.getAsJsonArray();
        }
        final JsonArray array = new JsonArray();
        if (!element.isJsonNull()) {
            array.add(element);
        }
        return array;
    }
    
    public static JsonElement serializeTextComponent(@Nullable final ITextComponent component) {
        if (component == null) {
            return (JsonElement)JsonNull.INSTANCE;
        }
        if (component.getClass() == TextComponentString.class && component.func_150253_a().isEmpty() && component.func_150256_b().func_150229_g()) {
            return (JsonElement)new JsonPrimitive(((TextComponentString)component).func_150265_g());
        }
        final JsonObject json = new JsonObject();
        final Style style = component.func_150256_b();
        if (!style.func_150229_g()) {
            if (ATHelper.getBold(style) != null) {
                json.addProperty("bold", Boolean.valueOf(style.func_150223_b()));
            }
            if (ATHelper.getItalic(style) != null) {
                json.addProperty("italic", Boolean.valueOf(style.func_150242_c()));
            }
            if (ATHelper.getUnderlined(style) != null) {
                json.addProperty("underlined", Boolean.valueOf(style.func_150234_e()));
            }
            if (ATHelper.getStriketrough(style) != null) {
                json.addProperty("strikethrough", Boolean.valueOf(style.func_150236_d()));
            }
            if (ATHelper.getObfuscated(style) != null) {
                json.addProperty("obfuscated", Boolean.valueOf(style.func_150233_f()));
            }
            if (ATHelper.getColor(style) != null) {
                json.addProperty("color", style.func_150215_a().func_96297_d());
            }
            if (ATHelper.getInsertion(style) != null) {
                json.addProperty("insertion", style.func_179986_j());
            }
            if (ATHelper.getClickEvent(style) != null) {
                json.add("clickEvent", serializeClickEvent(style.func_150235_h()));
            }
            if (ATHelper.getHoverEvent(style) != null) {
                json.add("hoverEvent", serializeHoverEvent(style.func_150210_i()));
            }
        }
        if (!component.func_150253_a().isEmpty()) {
            final JsonArray array = new JsonArray();
            for (final ITextComponent itextcomponent : component.func_150253_a()) {
                array.add(serializeTextComponent(itextcomponent));
            }
            json.add("extra", (JsonElement)array);
        }
        if (component instanceof TextComponentString) {
            json.addProperty("text", ((TextComponentString)component).func_150265_g());
            if (component instanceof TextComponentCountdown) {
                json.addProperty("countdown", (Number)((TextComponentCountdown)component).countdown);
            }
            else if (component instanceof Notification) {
                final Notification n = (Notification)component;
                if (!n.getId().equals((Object)Notification.VANILLA_STATUS)) {
                    json.addProperty("notification", n.getId().toString());
                }
                if (n.getTimer().ticks() != 60L) {
                    json.addProperty("timer", n.getTimer().toString());
                }
                if (n.isImportant()) {
                    json.addProperty("important", Boolean.valueOf(true));
                }
            }
        }
        else if (component instanceof TextComponentTranslation) {
            final TextComponentTranslation translation = (TextComponentTranslation)component;
            json.addProperty("translate", translation.func_150268_i());
            if (translation.func_150271_j().length > 0) {
                final JsonArray array2 = new JsonArray();
                for (final Object object : translation.func_150271_j()) {
                    if (object instanceof ITextComponent) {
                        array2.add(serializeTextComponent((ITextComponent)object));
                    }
                    else {
                        array2.add(String.valueOf(object));
                    }
                }
                json.add("with", (JsonElement)array2);
            }
        }
        else if (component instanceof TextComponentScore) {
            final TextComponentScore score = (TextComponentScore)component;
            final JsonObject json2 = new JsonObject();
            json2.addProperty("name", score.func_179995_g());
            json2.addProperty("objective", score.func_179994_h());
            json2.addProperty("value", score.func_150261_e());
            json.add("score", (JsonElement)json2);
        }
        else if (component instanceof TextComponentSelector) {
            json.addProperty("selector", ((TextComponentSelector)component).func_179992_g());
        }
        else if (component instanceof TextComponentKeybind) {
            json.addProperty("keybind", ((TextComponentKeybind)component).func_193633_h());
        }
        if (json.entrySet().isEmpty()) {
            throw new IllegalArgumentException("Don't know how to serialize " + component + " as a Component");
        }
        return (JsonElement)json;
    }
    
    @Nullable
    public static ITextComponent deserializeTextComponent(@Nullable final JsonElement element) {
        if (isNull(element)) {
            return null;
        }
        if (element.isJsonPrimitive()) {
            return (ITextComponent)new TextComponentString(StringUtils.fixTabs(element.getAsString(), 2));
        }
        if (element.isJsonObject()) {
            final JsonObject json = element.getAsJsonObject();
            ITextComponent component;
            if (json.has("text") || json.has("notification")) {
                final String s = json.has("text") ? StringUtils.fixTabs(json.get("text").getAsString(), 2) : "";
                if (json.has("notification") || json.has("timer") || json.has("important")) {
                    final Notification n = (Notification)(component = (ITextComponent)Notification.of(json.has("notification") ? new ResourceLocation(json.get("notification").getAsString()) : Notification.VANILLA_STATUS, s, new ITextComponent[0]));
                    if (json.has("timer")) {
                        final JsonElement e = json.get("timer");
                        if (e.isJsonPrimitive() && e.getAsJsonPrimitive().isNumber()) {
                            n.setTimer(Ticks.get(e.getAsLong()));
                        }
                        else {
                            n.setTimer(Ticks.get(e.getAsString()));
                        }
                    }
                    if (json.has("important")) {
                        n.setImportant(net.minecraft.util.JsonUtils.func_151212_i(json, "important"));
                    }
                }
                else if (json.has("countdown")) {
                    component = (ITextComponent)new TextComponentCountdown(s, json.get("countdown").getAsLong());
                }
                else {
                    component = (ITextComponent)new TextComponentString(s);
                }
            }
            else if (json.has("translate")) {
                final String s = json.get("translate").getAsString();
                if (json.has("with")) {
                    final JsonArray a = json.getAsJsonArray("with");
                    final Object[] o1 = new Object[a.size()];
                    for (int i = 0; i < o1.length; ++i) {
                        o1[i] = deserializeTextComponent(a.get(i));
                        if (o1[i] != null && o1[i].getClass() == TextComponentString.class) {
                            final TextComponentString t2 = (TextComponentString)o1[i];
                            if (t2.func_150256_b().func_150229_g() && t2.func_150253_a().isEmpty()) {
                                o1[i] = t2.func_150265_g();
                            }
                        }
                    }
                    component = (ITextComponent)new TextComponentTranslation(s, o1);
                }
                else {
                    component = (ITextComponent)new TextComponentTranslation(s, new Object[0]);
                }
            }
            else if (json.has("score")) {
                final JsonObject o2 = json.getAsJsonObject("score");
                if (!o2.has("name") || !o2.has("objective")) {
                    throw new JsonParseException("A score component needs a least a name and an objective");
                }
                component = (ITextComponent)new TextComponentScore(net.minecraft.util.JsonUtils.func_151200_h(o2, "name"), net.minecraft.util.JsonUtils.func_151200_h(o2, "objective"));
                if (o2.has("value")) {
                    ((TextComponentScore)component).func_179997_b(net.minecraft.util.JsonUtils.func_151200_h(o2, "value"));
                }
            }
            else if (json.has("selector")) {
                component = (ITextComponent)new TextComponentSelector(net.minecraft.util.JsonUtils.func_151200_h(json, "selector"));
            }
            else {
                if (!json.has("keybind")) {
                    return null;
                }
                component = (ITextComponent)new TextComponentKeybind(net.minecraft.util.JsonUtils.func_151200_h(json, "keybind"));
            }
            if (json.has("extra")) {
                final JsonArray a2 = json.getAsJsonArray("extra");
                if (a2.size() <= 0) {
                    throw new JsonParseException("Unexpected empty array of components");
                }
                for (final JsonElement element2 : a2) {
                    final ITextComponent component2 = deserializeTextComponent(element2);
                    component.func_150257_a((ITextComponent)((component2 == null) ? new TextComponentString("") : component2));
                }
            }
            final Style style = new Style();
            if (json.has("bold")) {
                style.func_150227_a(Boolean.valueOf(json.get("bold").getAsBoolean()));
            }
            if (json.has("italic")) {
                style.func_150217_b(Boolean.valueOf(json.get("italic").getAsBoolean()));
            }
            if (json.has("underlined")) {
                style.func_150228_d(Boolean.valueOf(json.get("underlined").getAsBoolean()));
            }
            if (json.has("strikethrough")) {
                style.func_150225_c(Boolean.valueOf(json.get("strikethrough").getAsBoolean()));
            }
            if (json.has("obfuscated")) {
                style.func_150237_e(Boolean.valueOf(json.get("obfuscated").getAsBoolean()));
            }
            if (json.has("color")) {
                style.func_150238_a(TextFormatting.func_96300_b(json.get("color").getAsString()));
            }
            if (json.has("insertion")) {
                style.func_179989_a(json.get("insertion").getAsString());
            }
            if (json.has("clickEvent")) {
                style.func_150241_a(deserializeClickEvent(json.get("clickEvent")));
            }
            if (json.has("hoverEvent")) {
                style.func_150209_a(deserializeHoverEvent(json.get("hoverEvent")));
            }
            component.func_150255_a(style);
            return component;
        }
        if (!element.isJsonArray()) {
            throw new JsonParseException("Don't know how to turn " + element + " into a Component");
        }
        ITextComponent component3 = null;
        for (final JsonElement element3 : element.getAsJsonArray()) {
            ITextComponent component4 = deserializeTextComponent(element3);
            if (component4 == null) {
                component4 = (ITextComponent)new TextComponentString("");
            }
            if (component3 == null) {
                component3 = component4;
            }
            else {
                component3.func_150257_a(component4);
            }
        }
        return component3;
    }
    
    public static JsonElement serializeClickEvent(@Nullable final ClickEvent event) {
        if (event == null) {
            return (JsonElement)JsonNull.INSTANCE;
        }
        final JsonObject o = new JsonObject();
        o.addProperty("action", event.func_150669_a().func_150673_b());
        o.addProperty("value", event.func_150668_b());
        return (JsonElement)o;
    }
    
    @Nullable
    public static ClickEvent deserializeClickEvent(final JsonElement element) {
        if (isNull(element)) {
            return null;
        }
        if (element.isJsonPrimitive()) {
            return new ClickEvent(ClickEvent.Action.OPEN_URL, element.getAsString());
        }
        final JsonObject o = element.getAsJsonObject();
        if (o != null) {
            final JsonPrimitive a = o.getAsJsonPrimitive("action");
            final ClickEvent.Action action = (a == null) ? null : ClickEvent.Action.func_150672_a(a.getAsString());
            final JsonPrimitive v = o.getAsJsonPrimitive("value");
            final String s = (v == null) ? null : v.getAsString();
            if (action != null && s != null && action.func_150674_a()) {
                return new ClickEvent(action, s);
            }
        }
        return null;
    }
    
    public static JsonElement serializeHoverEvent(@Nullable final HoverEvent event) {
        if (event == null) {
            return (JsonElement)JsonNull.INSTANCE;
        }
        final JsonObject o = new JsonObject();
        o.addProperty("action", event.func_150701_a().func_150685_b());
        o.add("value", serializeTextComponent(event.func_150702_b()));
        return (JsonElement)o;
    }
    
    @Nullable
    public static HoverEvent deserializeHoverEvent(@Nullable final JsonElement element) {
        if (isNull(element)) {
            return null;
        }
        final JsonObject o = element.getAsJsonObject();
        if (o != null) {
            final JsonPrimitive a = o.getAsJsonPrimitive("action");
            final HoverEvent.Action action = (a == null) ? null : HoverEvent.Action.func_150684_a(a.getAsString());
            final ITextComponent t = deserializeTextComponent(o.get("value"));
            if (action != null && t != null && action.func_150686_a()) {
                return new HoverEvent(action, t);
            }
        }
        return null;
    }
    
    public static JsonObject fromJsonTree(final JsonObject o) {
        final JsonObject map = new JsonObject();
        fromJsonTree0(map, null, o);
        return map;
    }
    
    private static void fromJsonTree0(final JsonObject map, @Nullable final String id0, final JsonObject o) {
        for (final Map.Entry<String, JsonElement> entry : o.entrySet()) {
            if (entry.getValue() instanceof JsonObject) {
                fromJsonTree0(map, (id0 == null) ? entry.getKey() : (id0 + '.' + entry.getKey()), entry.getValue().getAsJsonObject());
            }
            else {
                map.add((id0 == null) ? entry.getKey() : (id0 + '.' + entry.getKey()), (JsonElement)entry.getValue());
            }
        }
    }
    
    public static JsonObject toJsonTree(final Collection<Map.Entry<String, JsonElement>> tree) {
        final JsonObject o1 = new JsonObject();
        for (final Map.Entry<String, JsonElement> entry : tree) {
            findGroup(o1, entry.getKey()).add(lastKeyPart(entry.getKey()), (JsonElement)entry.getValue());
        }
        return o1;
    }
    
    private static String lastKeyPart(final String s) {
        final int idx = s.lastIndexOf(46);
        if (idx != -1) {
            return s.substring(idx + 1);
        }
        return s;
    }
    
    private static JsonObject findGroup(final JsonObject parent, final String s) {
        final int idx = s.indexOf(46);
        if (idx != -1) {
            final String s2 = s.substring(0, idx);
            JsonElement o = parent.get(s2);
            if (o == null) {
                o = (JsonElement)new JsonObject();
                parent.add(s2, o);
            }
            return findGroup(o.getAsJsonObject(), s.substring(idx + 1, s.length() - 1));
        }
        return parent;
    }
    
    public static String fixJsonString(String json) {
        if (json.isEmpty()) {
            return "\"\"";
        }
        if (json.indexOf(32) != -1 && (!json.startsWith("\"") || !json.endsWith("\"")) && (!json.startsWith("{") || !json.endsWith("}")) && (!json.startsWith("[") || !json.endsWith("]"))) {
            json = "\"" + json + "\"";
        }
        return json;
    }
    
    public static JsonElement toJson(@Nullable final NBTBase nbt) {
        if (nbt == null) {
            return (JsonElement)JsonNull.INSTANCE;
        }
        switch (nbt.func_74732_a()) {
            case 10: {
                final JsonObject json = new JsonObject();
                if (!nbt.func_82582_d()) {
                    final NBTTagCompound tagCompound = (NBTTagCompound)nbt;
                    for (final String s : tagCompound.func_150296_c()) {
                        json.add(s, toJson(tagCompound.func_74781_a(s)));
                    }
                }
                return (JsonElement)json;
            }
            case 9: {
                final JsonArray json2 = new JsonArray();
                if (!nbt.func_82582_d()) {
                    final NBTTagList list = (NBTTagList)nbt;
                    for (int i = 0; i < list.func_74745_c(); ++i) {
                        json2.add(toJson(list.func_179238_g(i)));
                    }
                }
                return (JsonElement)json2;
            }
            case 8: {
                final String s2 = ((NBTTagString)nbt).func_150285_a_();
                return (JsonElement)(s2.isEmpty() ? JsonUtils.JSON_EMPTY_STRING : new JsonPrimitive(s2));
            }
            case 1: {
                return (JsonElement)new JsonPrimitive((Number)((NBTPrimitive)nbt).func_150290_f());
            }
            case 2: {
                return (JsonElement)new JsonPrimitive((Number)((NBTPrimitive)nbt).func_150289_e());
            }
            case 3: {
                return (JsonElement)new JsonPrimitive((Number)((NBTPrimitive)nbt).func_150287_d());
            }
            case 4: {
                return (JsonElement)new JsonPrimitive((Number)((NBTPrimitive)nbt).func_150291_c());
            }
            case 5: {
                return (JsonElement)new JsonPrimitive((Number)((NBTPrimitive)nbt).func_150288_h());
            }
            case 6: {
                return (JsonElement)new JsonPrimitive((Number)((NBTPrimitive)nbt).func_150286_g());
            }
            case 7: {
                final JsonArray json2 = new JsonArray();
                if (!nbt.func_82582_d()) {
                    for (final byte v : ((NBTTagByteArray)nbt).func_150292_c()) {
                        json2.add((Number)v);
                    }
                }
                return (JsonElement)json2;
            }
            case 11: {
                final JsonArray json2 = new JsonArray();
                if (!nbt.func_82582_d()) {
                    for (final int v2 : ((NBTTagIntArray)nbt).func_150302_c()) {
                        json2.add((Number)v2);
                    }
                }
                return (JsonElement)json2;
            }
            default: {
                return (JsonElement)JsonNull.INSTANCE;
            }
        }
    }
    
    @Nullable
    public static NBTBase toNBT(@Nullable final JsonElement element) {
        if (isNull(element)) {
            return null;
        }
        try {
            return (NBTBase)JsonToNBT.func_180713_a(toJson(element));
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static JsonElement copy(final JsonElement json) {
        if (isNull(json)) {
            return (JsonElement)JsonNull.INSTANCE;
        }
        if (json.isJsonObject()) {
            final JsonObject json2 = new JsonObject();
            for (final Map.Entry<String, JsonElement> entry : json.getAsJsonObject().entrySet()) {
                json2.add((String)entry.getKey(), copy(entry.getValue()));
            }
            return (JsonElement)json2;
        }
        if (json.isJsonArray()) {
            final JsonArray json3 = new JsonArray();
            for (final JsonElement element : json.getAsJsonArray()) {
                json3.add(copy(element));
            }
            return (JsonElement)json3;
        }
        return json;
    }
    
    public static void copy(final JsonObject from, final JsonObject to) {
        for (final Map.Entry<String, JsonElement> entry : from.entrySet()) {
            to.add((String)entry.getKey(), copy(entry.getValue()));
        }
    }
    
    static {
        JSON_TRUE = new JsonPrimitive(Boolean.valueOf(true));
        JSON_FALSE = new JsonPrimitive(Boolean.valueOf(false));
        JSON_EMPTY_STRING = new JsonPrimitive("");
        JSON_ZERO = new JsonPrimitive((Number)0);
    }
}
