// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.registry;

import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.client.gui.GuiScreen;
import com.brandon3055.brandonscore.client.gui.config.GuiIncompatibleConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.event.HoverEvent;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import java.util.HashMap;
import codechicken.lib.data.MCDataInput;
import com.brandon3055.brandonscore.BCConfig;
import codechicken.lib.data.MCDataOutput;
import net.minecraftforge.common.config.Property;
import java.util.function.BiConsumer;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.lang.reflect.Field;
import java.util.Iterator;
import com.brandon3055.brandonscore.utils.DataUtils;
import com.google.common.base.Throwables;
import java.lang.annotation.Annotation;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import java.util.ArrayList;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import net.minecraftforge.common.config.ConfigCategory;
import java.util.List;
import net.minecraftforge.common.config.Configuration;
import java.util.Map;

public class ModConfigParser
{
    private static Map<String, Configuration> modConfigurations;
    private static Map<String, IModConfigHelper> modConfigHelpers;
    private static Map<String, List<PropertyHelper>> modPropertyHelpers;
    private static Map<String, List<ConfigCategory>> modConfigCategories;
    private static boolean connectedToServer;
    public static Map<PropertyHelper, Object> propsRequireRestart;
    
    public static void parseASMData(final ASMDataTable table) {
        String modid = "unknown";
        for (final ASMDataTable.ASMData data : table.getAll(ModConfigContainer.class.getName())) {
            try {
                final Class clazz = Class.forName(data.getClassName());
                final ModConfigContainer config = clazz.getAnnotation(ModConfigContainer.class);
                modid = config.modid();
                if (IModConfigHelper.class.isAssignableFrom(clazz)) {
                    if (ModConfigParser.modConfigHelpers.containsKey(modid)) {
                        throw new RuntimeException("Mod: " + modid + " Attempted to register more than 1 IModConfigHelper class. THERE CAN ONLY BE ONE!!!");
                    }
                    ModConfigParser.modConfigHelpers.put(modid, clazz.newInstance());
                }
                final List<PropertyHelper> modProps = ModConfigParser.modPropertyHelpers.computeIfAbsent(modid, s -> new ArrayList());
                LogHelperBC.info((Object)("Found mod config container for mod: " + modid));
                for (final Field field : clazz.getFields()) {
                    try {
                        if (field.isAnnotationPresent(ModConfigProperty.class)) {
                            final PropertyHelper container = new PropertyHelper(modid, field, field.getAnnotation(ModConfigProperty.class));
                            modProps.add(container);
                            LogHelperBC.dev((Object)("Loaded Property, " + modid + ":" + container.name));
                        }
                    }
                    catch (final Throwable e) {
                        LogHelperBC.error((Object)("An error occurred while attempting to parse feature " + field.getName() + " from mod " + modid));
                        e.printStackTrace();
                    }
                }
            }
            catch (final Throwable e2) {
                LogHelperBC.error((Object)("An error occurred while attempting to load mod features for mod " + modid));
                Throwables.propagate(e2);
            }
        }
        DataUtils.forEachMatch(ModConfigParser.modPropertyHelpers.keySet(), mod -> !ModConfigParser.modConfigHelpers.containsKey(mod), mod -> {
            new RuntimeException("No IModConfigHelper was found for mod " + mod);
            throw;
        });
    }
    
    public static void loadConfigs(final FMLPreInitializationEvent event) {
        String modid = null;
        ModConfigParser.modConfigHelpers.forEach((modid, configHelper) -> {
            final Configuration configuration = ModConfigParser.modConfigurations.put(modid, configHelper.createConfiguration(event));
            return;
        });
        final Iterator<String> iterator = ModConfigParser.modPropertyHelpers.keySet().iterator();
        while (iterator.hasNext()) {
            modid = iterator.next();
            LogHelperBC.dev((Object)("Mod Config File: " + ModConfigParser.modConfigurations.get(modid).getConfigFile()));
            LogHelperBC.info((Object)("Loading mod config for: " + modid));
            final Configuration config = ModConfigParser.modConfigurations.get(modid);
            final List<ConfigCategory> cats = ModConfigParser.modConfigCategories.computeIfAbsent(modid, id -> new ArrayList());
            for (final PropertyHelper helper : ModConfigParser.modPropertyHelpers.get(modid)) {
                try {
                    if (!cats.contains(config.getCategory(helper.category))) {
                        cats.add(config.getCategory(helper.category));
                        config.setCategoryComment(helper.category, ModConfigParser.modConfigHelpers.get(modid).getCategoryComment(helper.category));
                    }
                    helper.initialize(config);
                }
                catch (final IllegalAccessException e) {
                    LogHelperBC.error((Object)("En error occurred while loading config property: " + helper.name + " for mod: " + modid));
                    Throwables.propagate((Throwable)e);
                }
            }
            ModConfigParser.modConfigHelpers.get(modid).onConfigLoaded();
            LogHelperBC.dev((Object)("Should save? " + config.hasChanged()));
            if (config.hasChanged()) {
                config.save();
            }
        }
        ModConfigParser.modConfigurations.forEach(ModFeatureParser::loadModFeatureConfig);
    }
    
    public static void addFeatureProperty(final String modid, final Property prop, final String category) {
        final Configuration config = ModConfigParser.modConfigurations.get(modid);
        if (config != null && ModConfigParser.modConfigCategories.containsKey(modid) && config.hasCategory("|Mod Items/Blocks") && !ModConfigParser.modConfigCategories.get(modid).contains(config.getCategory("|Mod Items/Blocks"))) {
            ModConfigParser.modConfigCategories.get(modid).add(config.getCategory("|Mod Items/Blocks"));
        }
        ModConfigParser.modPropertyHelpers.computeIfAbsent(modid, s -> new ArrayList()).add(new PropertyHelper(modid, prop, category));
    }
    
    public static boolean hasConfig(final String modid) {
        return ModConfigParser.modPropertyHelpers.containsKey(modid);
    }
    
    public static List<ConfigCategory> getModCategories(final String modid) {
        return ModConfigParser.modConfigCategories.getOrDefault(modid, new ArrayList<ConfigCategory>());
    }
    
    public static List<Property> getModProperties(final String modid) {
        final List<Property> list = new ArrayList<Property>();
        DataUtils.forEachMatch(ModConfigParser.modPropertyHelpers.getOrDefault(modid, new ArrayList<PropertyHelper>()), prop -> prop.property != null, proop -> list.add(proop.property));
        return list;
    }
    
    public static void onConfigChanged(final String modid) {
        ModConfigParser.modPropertyHelpers.getOrDefault(modid, new ArrayList<PropertyHelper>()).forEach(prop -> {
            if (prop.property.hasChanged()) {
                prop.writeToField();
                ModConfigParser.modConfigHelpers.get(modid).onConfigChanged(prop.name, prop.category);
            }
            return;
        });
        if (ModConfigParser.modConfigurations.get(modid).hasChanged()) {
            ModConfigParser.modConfigurations.get(modid).save();
        }
    }
    
    public static void writeConfigForSync(final MCDataOutput output) {
        output.writeBoolean(BCConfig.disableInvasiveGui);
        int propCount = 0;
        for (final List<PropertyHelper> modProps : ModConfigParser.modPropertyHelpers.values()) {
            propCount += DataUtils.count((Iterable<PropertyHelper>)modProps, prop -> prop.requiresSync || prop.autoSync);
        }
        output.writeVarInt(propCount);
        ModConfigParser.modPropertyHelpers.forEach((s, props) -> DataUtils.forEachMatch(props, prop -> prop.requiresSync || prop.autoSync, prop -> prop.writeToBytes(output)));
    }
    
    @SideOnly(Side.CLIENT)
    public static void readConfigForSync(final MCDataInput input) {
        final boolean disableGui = input.readBoolean();
        final int propCount = input.readVarInt();
        ModConfigParser.propsRequireRestart = new HashMap<PropertyHelper, Object>();
        for (int i = 0; i < propCount; ++i) {
            final String propStr = input.readString();
            final String propMod = propStr.substring(0, propStr.indexOf(":"));
            final String propName = propStr.substring(propStr.indexOf(":") + 1);
            final PropertyHelper prop = findProperty(propMod, propName);
            if (prop != null) {
                String[] propValues = new String[0];
                String propValue = "";
                if (prop.isArray) {
                    propValues = new String[input.readVarInt()];
                    for (int c = 0; c < propValues.length; ++c) {
                        propValues[c] = input.readString();
                    }
                }
                else {
                    propValue = input.readString();
                }
                if (prop.autoSync) {
                    prop.lockServerValue(propValue, propValues);
                }
                else if (prop.requiresSync) {
                    prop.serverLock = true;
                    if (!prop.property.getString().equals(propValue)) {
                        ModConfigParser.propsRequireRestart.put(prop, prop.isArray ? propValues : propValue);
                    }
                }
            }
        }
        if (ModConfigParser.propsRequireRestart.size() > 0) {
            if (disableGui) {
                final ITextComponent message = (ITextComponent)new TextComponentString(TextFormatting.RED + "[Warning] " + TextFormatting.GOLD + "Brandon's core has detected a config mismatch between your client and this server!");
                final ITextComponent button = (ITextComponent)new TextComponentString(TextFormatting.BLUE + "[Click here to lean more]");
                final ITextComponent buttonHover = (ITextComponent)new TextComponentString("Click here to open the config conflict gui that better explains this issue and gives you options to easily resolve this issue.");
                button.func_150255_a(new Style().func_150238_a(TextFormatting.BLUE).func_150241_a(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/bcore_client config_sync_gui")).func_150209_a(new HoverEvent(HoverEvent.Action.SHOW_TEXT, buttonHover)));
                Minecraft.func_71410_x().field_71439_g.func_145747_a(message);
                Minecraft.func_71410_x().field_71439_g.func_145747_a(button);
            }
            else {
                Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiIncompatibleConfig(ModConfigParser.propsRequireRestart));
            }
        }
        ModConfigParser.connectedToServer = true;
    }
    
    public static void disconnectFromServer() {
        ModConfigParser.modPropertyHelpers.forEach((s, props) -> DataUtils.forEachMatch(props, prop -> prop.serverLock, PropertyHelper::unlockServerValue));
        ModConfigParser.connectedToServer = false;
        ModConfigParser.propsRequireRestart.clear();
    }
    
    public static boolean isPropLocked(final String modid, final Property property) {
        final Configuration config = ModConfigParser.modConfigurations.get(modid);
        if (config == null) {
            LogHelperBC.bigError("Attempted to access mod config but mod config does not exist! Mod: " + modid, new Object[0]);
            return false;
        }
        if (config.getCategory("|Mod Items/Blocks.Blocks").containsKey(property.getName()) || config.getCategory("|Mod Items/Blocks.Items").containsKey(property.getName())) {
            return ModConfigParser.connectedToServer;
        }
        final PropertyHelper prop = findProperty(modid, property.getName());
        return prop != null && prop.serverLock;
    }
    
    public static void acceptServerConfig(final Map<PropertyHelper, Object> incompatProps) {
        final List<String> mods = new ArrayList<String>();
        incompatProps.forEach((prop, o) -> {
            if (prop.isArray && o instanceof String[]) {
                prop.saveServerValue("", (String[])o);
            }
            else if (!prop.isArray && o instanceof String) {
                prop.saveServerValue((String)o, null);
            }
            if (!mods.contains(prop.modid)) {
                mods.add(prop.modid);
            }
            return;
        });
        for (final String mod : mods) {
            if (ModConfigParser.modConfigurations.containsKey(mod)) {
                ModConfigParser.modConfigurations.get(mod).save();
            }
        }
    }
    
    public static PropertyHelper findProperty(final String modid, final String propName) {
        if (ModConfigParser.modPropertyHelpers.containsKey(modid)) {
            return DataUtils.firstMatch(ModConfigParser.modPropertyHelpers.get(modid), prop -> prop.name.equals(propName));
        }
        return null;
    }
    
    public static Property findUnwrappedProperty(final String modid, final String propName, final String category) {
        if (ModConfigParser.modPropertyHelpers.containsKey(modid)) {
            final PropertyHelper helper = DataUtils.firstMatch(ModConfigParser.modPropertyHelpers.get(modid), prop -> prop.name.equals(propName) && prop.category.equals(category));
            return (helper != null) ? helper.property : null;
        }
        return null;
    }
    
    public static Property findUnwrappedProperty(final String modid, final String propName) {
        if (ModConfigParser.modPropertyHelpers.containsKey(modid)) {
            final PropertyHelper helper = DataUtils.firstMatch(ModConfigParser.modPropertyHelpers.get(modid), prop -> prop.name.equals(propName));
            return (helper != null) ? helper.property : null;
        }
        return null;
    }
    
    public static void saveModConfig(final String modid) {
        if (ModConfigParser.modConfigurations.containsKey(modid)) {
            ModConfigParser.modConfigurations.get(modid).save();
        }
    }
    
    static {
        ModConfigParser.modConfigurations = new HashMap<String, Configuration>();
        ModConfigParser.modConfigHelpers = new HashMap<String, IModConfigHelper>();
        ModConfigParser.modPropertyHelpers = new HashMap<String, List<PropertyHelper>>();
        ModConfigParser.modConfigCategories = new HashMap<String, List<ConfigCategory>>();
        ModConfigParser.connectedToServer = false;
        ModConfigParser.propsRequireRestart = new HashMap<PropertyHelper, Object>();
    }
    
    public static class PropertyHelper
    {
        public final String name;
        public final String modid;
        public final String comment;
        public final String category;
        private final Field propField;
        private Object propObj;
        public boolean isArray;
        private Property.Type type;
        private final boolean requiresMCRestart;
        private final boolean requiresWorldRestart;
        private final boolean requiresSync;
        private final boolean autoSync;
        private int maxListLength;
        private boolean isListLengthFixed;
        public boolean serverLock;
        private String clientValue;
        private String[] clientValues;
        private boolean changedByServer;
        public Property property;
        
        public PropertyHelper(final String modid, final Property prop, final String category) {
            this.isArray = false;
            this.maxListLength = -1;
            this.isListLengthFixed = false;
            this.serverLock = false;
            this.clientValue = "";
            this.clientValues = new String[0];
            this.changedByServer = false;
            this.modid = modid;
            this.propField = null;
            this.name = prop.getName();
            this.comment = prop.getComment();
            this.category = category;
            this.requiresMCRestart = true;
            this.requiresWorldRestart = true;
            this.requiresSync = true;
            this.autoSync = false;
            this.property = prop;
        }
        
        public PropertyHelper(final String modid, final Field propField, final ModConfigProperty modProperty) {
            this.isArray = false;
            this.maxListLength = -1;
            this.isListLengthFixed = false;
            this.serverLock = false;
            this.clientValue = "";
            this.clientValues = new String[0];
            this.changedByServer = false;
            this.modid = modid;
            this.propField = propField;
            this.name = modProperty.name();
            this.comment = modProperty.comment();
            this.category = modProperty.category();
            this.requiresMCRestart = modProperty.requiresMCRestart();
            this.requiresWorldRestart = modProperty.requiresWorldRestart();
            this.requiresSync = modProperty.requiresSync();
            this.autoSync = modProperty.autoSync();
        }
        
        public void initialize(final Configuration config) throws IllegalAccessException {
            this.propObj = this.propField.get(null);
            if (this.propObj instanceof Boolean) {
                this.type = Property.Type.BOOLEAN;
                this.property = config.get(this.category, this.name, (boolean)this.propObj, this.comment);
            }
            else if (this.propObj instanceof boolean[]) {
                this.type = Property.Type.BOOLEAN;
                this.isArray = true;
                this.property = config.get(this.category, this.name, (boolean[])this.propObj, this.comment);
            }
            else if (this.propObj instanceof Double) {
                this.type = Property.Type.DOUBLE;
                this.property = config.get(this.category, this.name, (double)this.propObj, this.comment);
            }
            else if (this.propObj instanceof double[]) {
                this.type = Property.Type.DOUBLE;
                this.isArray = true;
                this.property = config.get(this.category, this.name, (double[])this.propObj, this.comment);
            }
            else if (this.propObj instanceof Integer) {
                this.type = Property.Type.INTEGER;
                this.property = config.get(this.category, this.name, (int)this.propObj, this.comment);
            }
            else if (this.propObj instanceof int[]) {
                this.type = Property.Type.INTEGER;
                this.isArray = true;
                this.property = config.get(this.category, this.name, (int[])this.propObj, this.comment);
            }
            else if (this.propObj instanceof String) {
                this.type = Property.Type.STRING;
                this.property = config.get(this.category, this.name, (String)this.propObj, this.comment);
            }
            else if (this.propObj instanceof String[]) {
                this.type = Property.Type.STRING;
                this.isArray = true;
                this.property = config.get(this.category, this.name, (String[])this.propObj, this.comment);
            }
            if (this.propField.isAnnotationPresent(ModConfigProperty.ListRestrictions.class) && this.isArray) {
                final ModConfigProperty.ListRestrictions lr = this.propField.getAnnotation(ModConfigProperty.ListRestrictions.class);
                this.isListLengthFixed = lr.fixedLength();
                this.maxListLength = lr.maxLength();
                this.property.setMaxListLength(this.maxListLength);
                this.property.setIsListLengthFixed(this.isListLengthFixed);
            }
            if (this.propField.isAnnotationPresent(ModConfigProperty.ValidValues.class)) {
                final ModConfigProperty.ValidValues vv = this.propField.getAnnotation(ModConfigProperty.ValidValues.class);
                this.property.setValidValues(vv.values());
            }
            if (this.propField.isAnnotationPresent(ModConfigProperty.MinMax.class)) {
                final ModConfigProperty.MinMax mm = this.propField.getAnnotation(ModConfigProperty.MinMax.class);
                try {
                    if (this.type == Property.Type.INTEGER) {
                        this.property.setMinValue(Integer.parseInt(mm.min()));
                        this.property.setMaxValue(Integer.parseInt(mm.max()));
                    }
                    else if (this.type == Property.Type.DOUBLE) {
                        this.property.setMinValue(Double.parseDouble(mm.min()));
                        this.property.setMaxValue(Double.parseDouble(mm.max()));
                    }
                }
                catch (final Exception e) {
                    LogHelperBC.error((Object)("An error occurred while parsing the min or max value for property: " + this.name + " config for mod: " + this.modid));
                    Throwables.propagate((Throwable)e);
                }
            }
            this.property.setRequiresMcRestart(this.requiresMCRestart);
            this.property.setRequiresWorldRestart(this.requiresWorldRestart);
            this.writeToField();
        }
        
        public void lockServerValue(final String value, final String[] values) {
            LogHelperBC.dev((Object)("Locking Property: " + this.name + " to value: " + (this.isArray ? values : value)));
            this.serverLock = true;
            if (this.isArray) {
                this.clientValues = this.property.getStringList();
            }
            else {
                this.clientValue = this.property.getString();
            }
            if (!value.equals(this.clientValue)) {
                this.setPropValue(value, values);
                this.writeToField();
                this.property.setValue(this.clientValue);
                ReflectionHelper.setPrivateValue((Class)Property.class, (Object)this.property, (Object)false, new String[] { "changed" });
                this.changedByServer = true;
                if (ModConfigParser.modConfigHelpers.containsKey(this.modid)) {
                    ModConfigParser.modConfigHelpers.get(this.modid).onConfigChanged(this.name, this.category);
                }
            }
        }
        
        public void unlockServerValue() {
            LogHelperBC.dev((Object)("Unlocking Property: " + this.name));
            this.serverLock = false;
            if (this.changedByServer) {
                this.changedByServer = false;
                this.setPropValue(this.clientValue, this.clientValues);
                this.writeToField();
                ReflectionHelper.setPrivateValue((Class)Property.class, (Object)this.property, (Object)false, new String[] { "changed" });
                if (ModConfigParser.modConfigHelpers.containsKey(this.modid)) {
                    ModConfigParser.modConfigHelpers.get(this.modid).onConfigChanged(this.name, this.category);
                }
            }
        }
        
        public void saveServerValue(final String value, final String[] values) {
            this.serverLock = true;
            if (this.isArray) {
                this.clientValues = values;
                this.property.setValues(values);
            }
            else {
                this.clientValue = value;
                this.property.setValue(value);
            }
            this.writeToField();
        }
        
        private void setPropValue(final String value, final String[] values) {
            if (this.isArray) {
                this.property.setValues(values);
            }
            else {
                this.property.setValue(value);
            }
        }
        
        public void writeToField() {
            if (this.propField == null) {
                return;
            }
            try {
                switch (this.type) {
                    case STRING: {
                        if (this.isArray) {
                            this.propField.set(null, this.property.getStringList());
                            break;
                        }
                        this.propField.set(null, this.property.getString());
                        break;
                    }
                    case INTEGER: {
                        if (this.isArray) {
                            this.propField.set(null, this.property.getIntList());
                            break;
                        }
                        this.propField.set(null, this.property.getInt());
                        break;
                    }
                    case BOOLEAN: {
                        if (this.isArray) {
                            this.propField.set(null, this.property.getBooleanList());
                            break;
                        }
                        this.propField.set(null, this.property.getBoolean());
                        break;
                    }
                    case DOUBLE: {
                        if (this.isArray) {
                            this.propField.set(null, this.property.getDoubleList());
                            break;
                        }
                        this.propField.set(null, this.property.getDouble());
                        break;
                    }
                }
            }
            catch (final Exception e) {
                LogHelperBC.error((Object)("An error occurred while trying to set config property: " + this.name + " for mod: " + this.modid));
                e.printStackTrace();
            }
        }
        
        public void writeToBytes(final MCDataOutput output) {
            output.writeString(this.modid + ":" + this.name);
            if (this.isArray) {
                output.writeVarInt(this.property.getStringList().length);
                for (final String s : this.property.getStringList()) {
                    output.writeString(s);
                }
            }
            else {
                output.writeString(this.property.getString());
            }
        }
    }
}
