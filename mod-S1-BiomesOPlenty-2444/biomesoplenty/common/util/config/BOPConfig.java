// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.util.config;

import java.io.IOException;
import com.google.common.collect.UnmodifiableIterator;
import com.google.gson.JsonPrimitive;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.util.block.BlockStateUtils;
import net.minecraft.block.Block;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.util.ResourceLocation;
import biomesoplenty.api.block.IBlockPosQuery;
import net.minecraft.block.state.IBlockState;
import com.google.gson.JsonArray;
import java.util.Set;
import java.util.Collection;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.HashMap;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.JsonElement;
import java.util.Map;
import biomesoplenty.api.config.IConfigObj;
import com.google.gson.GsonBuilder;
import biomesoplenty.core.BiomesOPlenty;
import org.apache.commons.io.FileUtils;
import java.io.File;
import com.google.gson.JsonParser;
import com.google.gson.Gson;

public class BOPConfig
{
    public static Gson serializer;
    public static JsonParser parser;
    
    public static boolean writeFile(final File outputFile, final Object obj) {
        try {
            FileUtils.write(outputFile, (CharSequence)BOPConfig.serializer.toJson(obj));
            return true;
        }
        catch (final Exception e) {
            BiomesOPlenty.logger.error("Error writing config file " + outputFile.getAbsolutePath() + ": " + e.getMessage());
            return false;
        }
    }
    
    static {
        BOPConfig.serializer = new GsonBuilder().setPrettyPrinting().create();
        BOPConfig.parser = new JsonParser();
    }
    
    private enum Types
    {
        BOOLEAN, 
        STRING, 
        INTEGER, 
        FLOAT, 
        BLOCKSTATE, 
        BLOCKPOSQUERY, 
        RESOURCELOCATION;
    }
    
    public abstract static class ConfigObjBase implements IConfigObj
    {
        protected Map<String, JsonElement> members;
        protected Map<String, JsonElement> defaults;
        protected Map<String, ConfigChildObj> childObjs;
        protected List<String> messages;
        protected String prefix;
        protected boolean warnIfDefault;
        
        private ConfigObjBase(final boolean warnIfDefault) {
            this.messages = new ArrayList<String>();
            this.prefix = "";
            this.defaults = Maps.newHashMap();
            this.childObjs = Maps.newHashMap();
            this.warnIfDefault = warnIfDefault;
        }
        
        public void parse(final String jsonString) {
            this.members = new HashMap<String, JsonElement>();
            if (jsonString == null) {
                return;
            }
            JsonElement rootElement = null;
            try {
                rootElement = BOPConfig.parser.parse(jsonString);
                if (rootElement != null) {
                    if (rootElement.isJsonObject()) {
                        for (final Map.Entry<String, JsonElement> entry : rootElement.getAsJsonObject().entrySet()) {
                            this.members.put(entry.getKey(), entry.getValue());
                        }
                    }
                    else {
                        this.addMessage("Error parsing config: not a JSON object");
                    }
                }
            }
            catch (final Exception e) {
                this.addMessage("Error parsing config: " + e.getMessage());
            }
        }
        
        @Override
        public JsonElement serializeDefaults() {
            if (this.defaults.isEmpty()) {
                this.addMessage("No defaults found!");
            }
            final JsonObject rootObject = new JsonObject();
            for (final Map.Entry<String, JsonElement> entry : this.defaults.entrySet()) {
                rootObject.add((String)entry.getKey(), (JsonElement)entry.getValue());
            }
            for (final Map.Entry<String, ConfigChildObj> entry2 : this.childObjs.entrySet()) {
                rootObject.add((String)entry2.getKey(), entry2.getValue().serializeDefaults());
            }
            return (JsonElement)rootObject;
        }
        
        @Override
        public void addMessage(final String message) {
            this.messages.add(this.prefix + ": " + message);
        }
        
        @Override
        public void addMessage(final String extraPrefix, final String message) {
            this.messages.add(this.prefix + "." + extraPrefix + ": " + message);
        }
        
        @Override
        public List<String> flushMessages() {
            final ArrayList out = new ArrayList((Collection<? extends E>)this.messages);
            this.messages.clear();
            return out;
        }
        
        @Override
        public boolean isEmpty() {
            return this.members == null || this.members.isEmpty();
        }
        
        @Override
        public boolean has(final String name) {
            return this.members != null && this.members.containsKey(name);
        }
        
        @Override
        public Set<String> getKeys() {
            return this.members.keySet();
        }
        
        @Override
        public IConfigObj getObject(final String name) {
            return this.getObject(name, false);
        }
        
        @Override
        public IConfigObj getObject(final String name, final boolean warnIfMissing) {
            JsonObject obj = new JsonObject();
            if (this.childObjs.containsKey(name)) {
                return this.childObjs.get(name);
            }
            if (!this.has(name)) {
                if (warnIfMissing) {
                    this.addMessage(name, "Error - missing value");
                }
            }
            else {
                try {
                    obj = this.members.get(name).getAsJsonObject();
                }
                catch (final Exception e) {
                    this.addMessage("Error fetching object " + name + ": " + e.getMessage());
                }
            }
            final ConfigChildObj childObj = new ConfigChildObj(this.prefix + "." + name, obj, this.warnIfDefault);
            this.childObjs.put(name, childObj);
            return childObj;
        }
        
        @Override
        public ArrayList<IConfigObj> getObjectArray(final String name) {
            return this.getObjectArray(name, false);
        }
        
        @Override
        public ArrayList<IConfigObj> getObjectArray(final String name, final boolean warnIfMissing) {
            if (!this.has(name)) {
                if (warnIfMissing) {
                    this.addMessage(name, "Error - missing value");
                }
                return null;
            }
            final ArrayList<IConfigObj> list = new ArrayList<IConfigObj>();
            try {
                final JsonArray arr = this.members.get(name).getAsJsonArray();
                for (int i = 0; i < arr.size(); ++i) {
                    try {
                        final JsonObject obj = arr.get(i).getAsJsonObject();
                        if (obj != null) {
                            list.add(new ConfigChildObj(this.prefix + "." + name + "." + i, obj));
                        }
                    }
                    catch (final Exception e) {
                        this.addMessage("Error fetching object from array " + name + " at index " + i + ": " + e.getMessage());
                    }
                }
            }
            catch (final Exception e2) {
                this.addMessage("Error fetching object array " + name + ": " + e2.getMessage());
                return null;
            }
            return list;
        }
        
        @Override
        public Boolean getBool(final String name, final Boolean defaultVal) {
            return this.get(name, defaultVal, false, Types.BOOLEAN);
        }
        
        @Override
        public String getString(final String name, final String defaultVal) {
            return this.get(name, defaultVal, false, Types.STRING);
        }
        
        @Override
        public Integer getInt(final String name, final Integer defaultVal) {
            return this.get(name, defaultVal, false, Types.INTEGER);
        }
        
        @Override
        public Float getFloat(final String name, final Float defaultVal) {
            return this.get(name, defaultVal, false, Types.FLOAT);
        }
        
        @Override
        public IBlockState getBlockState(final String name, final IBlockState defaultVal) {
            return this.get(name, defaultVal, false, Types.BLOCKSTATE);
        }
        
        @Override
        public IBlockPosQuery getBlockPosQuery(final String name, final IBlockPosQuery defaultVal) {
            return this.get(name, defaultVal, false, Types.BLOCKPOSQUERY);
        }
        
        @Override
        public ResourceLocation getResourceLocation(final String name, final ResourceLocation defaultVal) {
            return this.get(name, defaultVal, false, Types.RESOURCELOCATION);
        }
        
        @Override
        public <E extends Enum> E getEnum(final String name, final E defaultVal, final Class<E> clazz) {
            return this.getEnum(name, defaultVal, false, clazz);
        }
        
        @Override
        public Boolean getBool(final String name) {
            return this.get(name, (Boolean)null, true, Types.BOOLEAN);
        }
        
        @Override
        public String getString(final String name) {
            return this.get(name, (String)null, true, Types.STRING);
        }
        
        @Override
        public Integer getInt(final String name) {
            return this.get(name, (Integer)null, true, Types.INTEGER);
        }
        
        @Override
        public Float getFloat(final String name) {
            return this.get(name, (Float)null, true, Types.FLOAT);
        }
        
        @Override
        public IBlockState getBlockState(final String name) {
            return this.get(name, (IBlockState)null, true, Types.BLOCKSTATE);
        }
        
        @Override
        public IBlockPosQuery getBlockPosQuery(final String name) {
            return this.get(name, (IBlockPosQuery)null, true, Types.BLOCKPOSQUERY);
        }
        
        @Override
        public ResourceLocation getResourceLocation(final String name) {
            return this.get(name, (ResourceLocation)null, true, Types.RESOURCELOCATION);
        }
        
        @Override
        public <E extends Enum> E getEnum(final String name, final Class<E> clazz) {
            return this.getEnum(name, (E)null, true, clazz);
        }
        
        @Override
        public ArrayList<Boolean> getBoolArray(final String name, final ArrayList<Boolean> defaultVal) {
            return this.getArray(name, defaultVal, false, Types.BOOLEAN);
        }
        
        @Override
        public ArrayList<String> getStringArray(final String name, final ArrayList<String> defaultVal) {
            return this.getArray(name, defaultVal, false, Types.STRING);
        }
        
        @Override
        public ArrayList<Integer> getIntArray(final String name, final ArrayList<Integer> defaultVal) {
            return this.getArray(name, defaultVal, false, Types.INTEGER);
        }
        
        @Override
        public ArrayList<Float> getFloatArray(final String name, final ArrayList<Float> defaultVal) {
            return this.getArray(name, defaultVal, false, Types.FLOAT);
        }
        
        @Override
        public ArrayList<IBlockState> getBlockStateArray(final String name, final ArrayList<IBlockState> defaultVal) {
            return this.getArray(name, defaultVal, false, Types.BLOCKSTATE);
        }
        
        @Override
        public ArrayList<IBlockPosQuery> getBlockPosQueryArray(final String name, final ArrayList<IBlockPosQuery> defaultVal) {
            return this.getArray(name, defaultVal, false, Types.BLOCKPOSQUERY);
        }
        
        @Override
        public ArrayList<ResourceLocation> getResourceLocationArray(final String name, final ArrayList<ResourceLocation> defaultVal) {
            return this.getArray(name, defaultVal, false, Types.RESOURCELOCATION);
        }
        
        @Override
        public <E extends Enum> ArrayList<E> getEnumArray(final String name, final ArrayList<E> defaultVal, final Class<E> clazz) {
            return this.getEnumArray(name, defaultVal, false, clazz);
        }
        
        @Override
        public ArrayList<Boolean> getBoolArray(final String name) {
            return this.getArray(name, (ArrayList<Boolean>)null, true, Types.BOOLEAN);
        }
        
        @Override
        public ArrayList<String> getStringArray(final String name) {
            return this.getArray(name, (ArrayList<String>)null, true, Types.STRING);
        }
        
        @Override
        public ArrayList<Integer> getIntArray(final String name) {
            return this.getArray(name, (ArrayList<Integer>)null, true, Types.INTEGER);
        }
        
        @Override
        public ArrayList<Float> getFloatArray(final String name) {
            return this.getArray(name, (ArrayList<Float>)null, true, Types.FLOAT);
        }
        
        @Override
        public ArrayList<IBlockState> getBlockStateArray(final String name) {
            return this.getArray(name, (ArrayList<IBlockState>)null, true, Types.BLOCKSTATE);
        }
        
        @Override
        public ArrayList<IBlockPosQuery> getBlockPosQueryArray(final String name) {
            return this.getArray(name, (ArrayList<IBlockPosQuery>)null, true, Types.BLOCKPOSQUERY);
        }
        
        @Override
        public ArrayList<ResourceLocation> getResourceLocationArray(final String name) {
            return this.getArray(name, (ArrayList<ResourceLocation>)null, true, Types.RESOURCELOCATION);
        }
        
        @Override
        public <E extends Enum> ArrayList<E> getEnumArray(final String name, final Class<E> clazz) {
            return this.getEnumArray(name, null, true, clazz);
        }
        
        protected <E extends Enum> ArrayList<E> getEnumArray(final String name, final ArrayList<E> defaultVal, final boolean warnIfMissing, final Class<E> clazz) {
            if (!this.has(name)) {
                if (warnIfMissing) {
                    this.addMessage(name, "Error - missing value");
                }
                return defaultVal;
            }
            final ArrayList<E> list = new ArrayList<E>();
            try {
                final JsonArray arr = this.members.get(name).getAsJsonArray();
                for (int i = 0; i < arr.size(); ++i) {
                    final E ele = this.asEnum(arr.get(i), clazz, name + "." + i);
                    if (ele != null) {
                        list.add(ele);
                    }
                }
            }
            catch (final Exception e) {
                this.addMessage(name, "Error fetching " + clazz.getName() + " array: " + e.getMessage());
            }
            return list;
        }
        
        protected <E extends Enum> E getEnum(final String name, final E defaultVal, final boolean warnIfMissing, final Class<E> clazz) {
            if (!this.has(name)) {
                if (warnIfMissing) {
                    this.addMessage(name, "Error - missing value");
                }
                return defaultVal;
            }
            final E out = this.asEnum(this.members.get(name), clazz, name);
            return (out == null) ? defaultVal : out;
        }
        
        private <T> T get(final String name, final T defaultVal, final boolean warnIfMissing, final Types type) {
            if (defaultVal != null) {
                final JsonElement element = this.from(defaultVal, type);
                if (element != null) {
                    this.defaults.put(name, element);
                }
            }
            if (!this.has(name)) {
                if (warnIfMissing) {
                    this.addMessage(name, "Error - missing value");
                }
                return defaultVal;
            }
            final T out = this.as(this.members.get(name), type, name);
            if (this.warnIfDefault && out != null && out.equals(defaultVal)) {
                this.addMessage("You can't set a property to its default value, only changed properties can be included in config files. \n Property: " + name + ", Value: " + out);
            }
            return (out == null) ? defaultVal : out;
        }
        
        private <T> ArrayList<T> getArray(final String name, final ArrayList<T> defaultVal, final boolean warnIfMissing, final Types type) {
            if (!this.has(name)) {
                if (warnIfMissing) {
                    this.addMessage(name, "Error - missing value");
                }
                return defaultVal;
            }
            final ArrayList<T> list = new ArrayList<T>();
            try {
                final JsonArray arr = this.members.get(name).getAsJsonArray();
                for (int i = 0; i < arr.size(); ++i) {
                    final T ele = this.as(arr.get(i), type, name + "." + i);
                    if (ele != null) {
                        list.add(ele);
                    }
                }
            }
            catch (final Exception e) {
                this.addMessage(name, "Error fetching " + type.toString().toLowerCase() + " array: " + e.getMessage());
            }
            return list;
        }
        
        private <T> T as(final JsonElement ele, final Types type, final String extraPrefix) {
            switch (type) {
                case BOOLEAN: {
                    return (T)this.asBool(ele, extraPrefix);
                }
                case STRING: {
                    return (T)this.asString(ele, extraPrefix);
                }
                case INTEGER: {
                    return (T)this.asInt(ele, extraPrefix);
                }
                case FLOAT: {
                    return (T)this.asFloat(ele, extraPrefix);
                }
                case BLOCKSTATE: {
                    return (T)this.asBlockState(ele, extraPrefix);
                }
                case BLOCKPOSQUERY: {
                    return (T)this.asBlockPosQuery(ele, extraPrefix);
                }
                case RESOURCELOCATION: {
                    return (T)this.asResourceLocation(ele, extraPrefix);
                }
                default: {
                    return null;
                }
            }
        }
        
        protected <E extends Enum> E asEnum(final JsonElement ele, final Class<E> clazz, final String extraPrefix) {
            try {
                final String val = ele.getAsString();
                final E[] enums = clazz.getEnumConstants();
                if (enums == null) {
                    this.addMessage(extraPrefix, "Class " + clazz.getName() + " contains no enum constants");
                    return null;
                }
                for (final E enumVal : enums) {
                    if (enumVal.name().equalsIgnoreCase(val)) {
                        return enumVal;
                    }
                }
                this.addMessage(extraPrefix, "Value " + val + " does not exist in enum " + clazz);
                return null;
            }
            catch (final Exception e) {
                this.addMessage(extraPrefix, "Error fetching string: " + e.getMessage());
                return null;
            }
        }
        
        protected Boolean asBool(final JsonElement ele, final String extraPrefix) {
            try {
                return ele.getAsBoolean();
            }
            catch (final Exception e) {
                this.addMessage(extraPrefix, "Error fetching boolean: " + e.getMessage());
                return null;
            }
        }
        
        protected String asString(final JsonElement ele, final String extraPrefix) {
            try {
                return ele.getAsString();
            }
            catch (final Exception e) {
                this.addMessage(extraPrefix, "Error fetching string: " + e.getMessage());
                return null;
            }
        }
        
        protected Integer asInt(final JsonElement ele, final String extraPrefix) {
            try {
                return ele.getAsInt();
            }
            catch (final Exception e) {
                this.addMessage(extraPrefix, "Error fetching integer: " + e.getMessage());
                return null;
            }
        }
        
        protected Float asFloat(final JsonElement ele, final String extraPrefix) {
            try {
                return ele.getAsFloat();
            }
            catch (final Exception e) {
                this.addMessage(extraPrefix, "Error fetching float: " + e.getMessage());
                return null;
            }
        }
        
        protected IBlockPosQuery asBlockPosQuery(final JsonElement ele, final String extraPrefix) {
            try {
                final String queryString = ele.getAsString();
                try {
                    return BlockQuery.parseQueryString(queryString);
                }
                catch (final BlockQuery.BlockQueryParseException e) {
                    this.addMessage(extraPrefix, "Error parsing BlockPosQuery " + queryString + " - " + e.getMessage());
                    return null;
                }
            }
            catch (final Exception e2) {
                this.addMessage(extraPrefix, "Error fetching string: " + e2.getMessage());
                return null;
            }
        }
        
        protected IBlockState asBlockState(final JsonElement ele, final String extraPrefix) {
            try {
                final JsonObject obj = ele.getAsJsonObject();
                if (!obj.has("block")) {
                    this.addMessage(extraPrefix, "Block name missing");
                    return null;
                }
                final JsonElement blockName = obj.get("block");
                if (!blockName.isJsonPrimitive()) {
                    this.addMessage(extraPrefix, "Invalid block name - must be a string");
                    return null;
                }
                final Block block = Block.func_149684_b(blockName.getAsString());
                if (block == null) {
                    this.addMessage(extraPrefix, "Unrecognised block name " + blockName.getAsString());
                    return null;
                }
                IBlockState state = block.func_176223_P();
                if (obj.has("properties")) {
                    final JsonElement properties = obj.get("properties");
                    if (!properties.isJsonObject()) {
                        this.addMessage(extraPrefix, "Invalid properties list - must be a JSON object");
                        return state;
                    }
                    for (final Map.Entry<String, JsonElement> entry : properties.getAsJsonObject().entrySet()) {
                        final IProperty property = BlockStateUtils.getPropertyByName(state, entry.getKey());
                        if (property != null) {
                            final Comparable propertyValue = BlockStateUtils.getPropertyValueByName(state, property, entry.getValue().getAsString());
                            if (propertyValue != null) {
                                state = state.func_177226_a(property, propertyValue);
                            }
                            else {
                                this.addMessage(extraPrefix, "Invalid value " + entry.getValue().getAsString() + " for property " + entry.getKey());
                            }
                        }
                        else {
                            this.addMessage(extraPrefix, "Invalid property name: " + entry.getKey());
                        }
                    }
                }
                return state;
            }
            catch (final Exception e) {
                this.addMessage(extraPrefix, "Error fetching blockstate: " + e.getMessage());
                return null;
            }
        }
        
        protected ResourceLocation asResourceLocation(final JsonElement ele, final String extraPrefix) {
            try {
                return new ResourceLocation(this.asString(ele, extraPrefix));
            }
            catch (final Exception e) {
                this.addMessage(extraPrefix, "Error fetching resourcelocation: " + e.getMessage());
                return null;
            }
        }
        
        private JsonElement from(final Object value, final Types type) {
            switch (type) {
                case BOOLEAN: {
                    return (JsonElement)new JsonPrimitive((Boolean)value);
                }
                case STRING: {
                    return (JsonElement)new JsonPrimitive((String)value);
                }
                case INTEGER: {
                    return (JsonElement)new JsonPrimitive((Number)value);
                }
                case FLOAT: {
                    return (JsonElement)new JsonPrimitive((Number)value);
                }
                case BLOCKSTATE: {
                    return this.fromState((IBlockState)value);
                }
                case BLOCKPOSQUERY: {
                    return null;
                }
                case RESOURCELOCATION: {
                    return this.fromResourceLocation((ResourceLocation)value);
                }
                default: {
                    this.addMessage("Undefined type " + type);
                    return null;
                }
            }
        }
        
        private JsonElement fromState(final IBlockState state) {
            final JsonObject root = new JsonObject();
            root.add("block", (JsonElement)new JsonPrimitive(state.func_177230_c().getRegistryName().toString()));
            final JsonObject properties = new JsonObject();
            root.add("properties", (JsonElement)properties);
            for (final Map.Entry<IProperty<?>, Comparable<?>> entry : state.func_177228_b().entrySet()) {
                properties.add(entry.getKey().func_177701_a(), (JsonElement)new JsonPrimitive(entry.getValue().toString()));
            }
            return (JsonElement)root;
        }
        
        private JsonElement fromResourceLocation(final ResourceLocation location) {
            return (JsonElement)new JsonPrimitive(location.toString());
        }
    }
    
    public static class ConfigObj extends ConfigObjBase
    {
        public ConfigObj(final String jsonString) {
            super(false);
            this.parse(jsonString);
        }
    }
    
    public static class ConfigFileObj extends ConfigObjBase
    {
        public ConfigFileObj(final File configFile) {
            this(configFile, false, false);
        }
        
        public ConfigFileObj(final File configFile, final boolean warnIfMissing, final boolean warnIfDefault) {
            super(warnIfDefault);
            this.prefix = configFile.getName();
            String jsonString = null;
            if (configFile.exists()) {
                this.addMessage("Detected config file ");
                try {
                    jsonString = FileUtils.readFileToString(configFile);
                }
                catch (final IOException e) {
                    this.addMessage("Error reading config file " + e.getMessage());
                }
            }
            else if (warnIfMissing) {
                this.addMessage("File missing");
            }
            this.parse(jsonString);
        }
    }
    
    public static class ConfigChildObj extends ConfigObjBase
    {
        protected ConfigChildObj(final String prefix, final JsonObject obj, final boolean warnIfDefault) {
            super(warnIfDefault);
            this.prefix = prefix;
            this.members = new HashMap<String, JsonElement>();
            for (final Map.Entry<String, JsonElement> entry : obj.entrySet()) {
                this.members.put(entry.getKey(), entry.getValue());
            }
        }
        
        protected ConfigChildObj(final String prefix, final JsonObject obj) {
            this(prefix, obj, false);
        }
    }
}
