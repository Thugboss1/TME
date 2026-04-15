// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config;

import java.lang.reflect.ParameterizedType;
import com.creativemd.creativecore.common.gui.controls.gui.GuiButton;
import com.creativemd.creativecore.common.gui.controls.gui.GuiComboBox;
import com.creativemd.creativecore.common.gui.controls.gui.GuiListBoxBase;
import com.creativemd.creativecore.common.config.gui.GuiConfigSubControl;
import java.lang.reflect.Array;
import com.google.gson.JsonArray;
import com.creativemd.creativecore.common.config.holder.ConfigHolderDynamic;
import com.google.gson.JsonObject;
import net.minecraft.util.math.MathHelper;
import com.creativemd.creativecore.common.gui.controls.gui.GuiTextfield;
import com.creativemd.creativecore.common.gui.controls.gui.GuiSteppedSlider;
import com.creativemd.creativecore.common.gui.controls.gui.GuiAnalogeSlider;
import com.creativemd.creativecore.common.gui.GuiControl;
import com.creativemd.creativecore.common.gui.controls.gui.GuiStateButton;
import com.creativemd.creativecore.common.utils.mc.ChatFormatting;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.List;
import com.creativemd.creativecore.common.config.holder.ConfigHolderObject;
import com.creativemd.creativecore.common.config.sync.ConfigSynchronization;
import com.creativemd.creativecore.common.config.holder.ICreativeConfigHolder;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.gui.container.GuiParent;
import javax.annotation.Nullable;
import com.creativemd.creativecore.common.config.holder.ConfigKey;
import net.minecraftforge.fml.relauncher.Side;
import com.google.gson.JsonElement;
import com.creativemd.creativecore.common.utils.type.Pair;
import com.creativemd.creativecore.common.config.api.CreativeConfig;
import java.util.function.Predicate;
import com.creativemd.creativecore.common.utils.type.PairList;
import java.util.HashMap;

public abstract class ConfigTypeConveration<T>
{
    private static HashMap<Class, ConfigTypeConveration> types;
    private static PairList<Predicate<Class>, ConfigTypeConveration> specialTypes;
    
    public static <T, U extends T> void registerType(final Class<U> clazz, final ConfigTypeConveration<T> type) {
        ConfigTypeConveration.types.put(clazz, type);
    }
    
    public static void registerSpecialType(final Predicate<Class> predicate, final ConfigTypeConveration type) {
        ConfigTypeConveration.specialTypes.add(predicate, type);
    }
    
    public static boolean has(final Class typeClass) {
        if (ConfigTypeConveration.types.containsKey(typeClass)) {
            return true;
        }
        if (typeClass.isAnnotationPresent(CreativeConfig.class)) {
            return false;
        }
        for (int i = 0; i < ConfigTypeConveration.specialTypes.size(); ++i) {
            if (((Predicate)ConfigTypeConveration.specialTypes.get(i).key).test(typeClass)) {
                return true;
            }
        }
        return false;
    }
    
    public static ConfigTypeConveration get(final Class typeClass) {
        final ConfigTypeConveration converation = ConfigTypeConveration.types.get(typeClass);
        if (converation != null) {
            return converation;
        }
        for (int i = 0; i < ConfigTypeConveration.specialTypes.size(); ++i) {
            if (((Predicate)ConfigTypeConveration.specialTypes.get(i).key).test(typeClass)) {
                return (ConfigTypeConveration)ConfigTypeConveration.specialTypes.get(i).value;
            }
        }
        throw new RuntimeException("Could not find converation for " + typeClass.getName());
    }
    
    public static Object read(final Class typeClass, final Object defaultValue, final boolean loadDefault, final boolean ignoreRestart, final JsonElement element, final Side side, @Nullable final ConfigKey.ConfigKeyField key) {
        return get(typeClass).readElement(defaultValue, loadDefault, ignoreRestart, element, side, key);
    }
    
    public static JsonElement write(final Class typeClass, final Object value, final Object defaultValue, final boolean saveDefault, final boolean ignoreRestart, final Side side, @Nullable final ConfigKey.ConfigKeyField key) {
        return get(typeClass).writeElement(value, defaultValue, saveDefault, ignoreRestart, side, key);
    }
    
    public abstract T readElement(final T p0, final boolean p1, final boolean p2, final JsonElement p3, final Side p4, @Nullable final ConfigKey.ConfigKeyField p5);
    
    public abstract JsonElement writeElement(final T p0, final T p1, final boolean p2, final boolean p3, final Side p4, @Nullable final ConfigKey.ConfigKeyField p5);
    
    @SideOnly(Side.CLIENT)
    public abstract void createControls(final GuiParent p0, @Nullable final ConfigKey.ConfigKeyField p1, final Class p2, final int p3);
    
    @SideOnly(Side.CLIENT)
    public abstract void loadValue(final T p0, final GuiParent p1, @Nullable final ConfigKey.ConfigKeyField p2);
    
    @SideOnly(Side.CLIENT)
    protected abstract T saveValue(final GuiParent p0, final Class p1, @Nullable final ConfigKey.ConfigKeyField p2);
    
    public abstract T set(final ConfigKey.ConfigKeyField p0, final T p1);
    
    @SideOnly(Side.CLIENT)
    public T save(final GuiParent parent, final Class clazz, @Nullable final ConfigKey.ConfigKeyField key) {
        final T value = this.saveValue(parent, clazz, key);
        if (value != null && key != null) {
            return this.set(key, value);
        }
        return value;
    }
    
    public boolean areEqual(final T one, final T two) {
        return one.equals(two);
    }
    
    public static Object parseObject(final ICreativeConfigHolder parent, final ConfigSynchronization synchronization, final String key, final Object object) {
        if (has(object.getClass())) {
            return object;
        }
        return new ConfigHolderObject(parent, synchronization, key, object);
    }
    
    static {
        ConfigTypeConveration.types = new HashMap<Class, ConfigTypeConveration>();
        ConfigTypeConveration.specialTypes = new PairList<Predicate<Class>, ConfigTypeConveration>();
        final ConfigTypeConveration<Boolean> booleanType = new SimpleConfigTypeConveration<Boolean>() {
            @Override
            public Boolean readElement(final Boolean defaultValue, final boolean loadDefault, final JsonElement element) {
                if (element.isJsonPrimitive() && ((JsonPrimitive)element).isBoolean()) {
                    return element.getAsBoolean();
                }
                return defaultValue;
            }
            
            @Override
            public JsonElement writeElement(final Boolean value, final Boolean defaultValue, final boolean saveDefault) {
                return (JsonElement)new JsonPrimitive(value);
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void createControls(final GuiParent parent, final Class clazz, final int recommendedWidth) {
                parent.addControl(new GuiStateButton("data", 0, 0, 0, recommendedWidth, new String[] { ChatFormatting.RED + "false", ChatFormatting.GREEN + "true" }));
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void loadValue(final Boolean value, final GuiParent parent) {
                final GuiStateButton button = (GuiStateButton)parent.get("data");
                button.setState(((boolean)value) ? 1 : 0);
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            protected Boolean saveValue(final GuiParent parent, final Class clazz) {
                final GuiStateButton button = (GuiStateButton)parent.get("data");
                return button.getState() == 1;
            }
            
            @Override
            public Boolean set(final ConfigKey.ConfigKeyField key, final Boolean value) {
                return value;
            }
        };
        registerType(Boolean.TYPE, booleanType);
        registerType(Boolean.class, booleanType);
        final ConfigTypeConveration<Number> numberType = new SimpleConfigTypeConveration<Number>() {
            @Override
            public Number readElement(final Number defaultValue, final boolean loadDefault, final JsonElement element) {
                if (!element.isJsonPrimitive() || !((JsonPrimitive)element).isNumber()) {
                    return defaultValue;
                }
                final Class clazz = defaultValue.getClass();
                if (clazz == Float.class || clazz == Float.TYPE) {
                    return element.getAsFloat();
                }
                if (clazz == Double.class || clazz == Double.TYPE) {
                    return element.getAsDouble();
                }
                if (clazz == Byte.class || clazz == Byte.TYPE) {
                    return element.getAsByte();
                }
                if (clazz == Short.class || clazz == Short.TYPE) {
                    return element.getAsShort();
                }
                if (clazz == Integer.class || clazz == Integer.TYPE) {
                    return element.getAsInt();
                }
                if (clazz == Long.class || clazz == Long.TYPE) {
                    return element.getAsLong();
                }
                return element.getAsNumber();
            }
            
            @Override
            public JsonElement writeElement(final Number value, final Number defaultValue, final boolean saveDefault) {
                return (JsonElement)new JsonPrimitive(value);
            }
            
            public boolean isDecimal(final Class clazz) {
                return clazz == Float.class || clazz == Float.TYPE || clazz == Double.class || clazz == Double.TYPE;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void createControls(final GuiParent parent, final Class clazz, final int recommendedWidth) {
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void createControls(final GuiParent parent, @Nullable final ConfigKey.ConfigKeyField key, final Class clazz, final int recommendedWidth) {
                final boolean decimal = this.isDecimal(clazz);
                if (key != null) {
                    if (decimal) {
                        final CreativeConfig.DecimalRange decRange = key.field.getAnnotation(CreativeConfig.DecimalRange.class);
                        if (decRange != null && decRange.slider()) {
                            parent.addControl(new GuiAnalogeSlider("data", 0, 0, recommendedWidth, 14, decRange.min(), decRange.min(), decRange.max()));
                            return;
                        }
                    }
                    else {
                        final CreativeConfig.IntRange intRange = key.field.getAnnotation(CreativeConfig.IntRange.class);
                        if (intRange != null && intRange.slider()) {
                            parent.addControl(new GuiSteppedSlider("data", 0, 0, recommendedWidth, 14, intRange.min(), intRange.min(), intRange.max()));
                            return;
                        }
                    }
                }
                final GuiTextfield textfield = new GuiTextfield("data", "", 0, 0, recommendedWidth, 14);
                if (decimal) {
                    textfield.setFloatOnly();
                }
                else {
                    textfield.setNumbersIncludingNegativeOnly();
                }
                parent.addControl(textfield);
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void loadValue(final Number value, final GuiParent parent) {
                final GuiControl control = (GuiControl)parent.get("data");
                if (control instanceof GuiSteppedSlider) {
                    final GuiSteppedSlider button = (GuiSteppedSlider)control;
                    button.setValue(value.intValue());
                }
                else if (control instanceof GuiAnalogeSlider) {
                    final GuiAnalogeSlider button2 = (GuiAnalogeSlider)control;
                    button2.setValue(value.doubleValue());
                }
                else {
                    final GuiTextfield button3 = (GuiTextfield)control;
                    button3.text = value.toString();
                    button3.setCursorPositionZero();
                }
            }
            
            public Number parseDecimal(final Class clazz, final double decimal) {
                if (clazz == Float.class || clazz == Float.TYPE) {
                    return (float)decimal;
                }
                return decimal;
            }
            
            public Number parseInt(final Class clazz, final int number) {
                if (clazz == Byte.class || clazz == Byte.TYPE) {
                    return (byte)number;
                }
                if (clazz == Short.class || clazz == Short.TYPE) {
                    return (short)number;
                }
                if (clazz == Long.class || clazz == Long.TYPE) {
                    return number;
                }
                return number;
            }
            
            public Number parseNumber(final Class clazz, final String text) {
                Label_0027: {
                    if (clazz != Float.class) {
                        if (clazz != Float.TYPE) {
                            break Label_0027;
                        }
                    }
                    try {
                        return Float.parseFloat(text);
                    }
                    catch (final NumberFormatException e) {
                        return 0.0f;
                    }
                }
                Label_0054: {
                    if (clazz != Double.class) {
                        if (clazz != Double.TYPE) {
                            break Label_0054;
                        }
                    }
                    try {
                        return Double.parseDouble(text);
                    }
                    catch (final NumberFormatException e) {
                        return 0.0;
                    }
                }
                Label_0081: {
                    if (clazz != Byte.class) {
                        if (clazz != Byte.TYPE) {
                            break Label_0081;
                        }
                    }
                    try {
                        return Byte.parseByte(text);
                    }
                    catch (final NumberFormatException e) {
                        return 0;
                    }
                }
                Label_0108: {
                    if (clazz != Short.class) {
                        if (clazz != Short.TYPE) {
                            break Label_0108;
                        }
                    }
                    try {
                        return Short.parseShort(text);
                    }
                    catch (final NumberFormatException e) {
                        return 0;
                    }
                }
                Label_0135: {
                    if (clazz != Integer.class) {
                        if (clazz != Integer.TYPE) {
                            break Label_0135;
                        }
                    }
                    try {
                        return Integer.parseInt(text);
                    }
                    catch (final NumberFormatException e) {
                        return 0;
                    }
                }
                if (clazz != Long.class) {
                    if (clazz != Long.TYPE) {
                        return 0;
                    }
                }
                try {
                    return Long.parseLong(text);
                }
                catch (final NumberFormatException e) {
                    return 0L;
                }
                return 0;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            protected Number saveValue(final GuiParent parent, final Class clazz) {
                final boolean decimal = this.isDecimal(clazz);
                final GuiControl control = (GuiControl)parent.get("data");
                String text;
                if (control instanceof GuiSteppedSlider) {
                    final GuiSteppedSlider button = (GuiSteppedSlider)control;
                    text = "" + (int)button.value;
                }
                else if (control instanceof GuiAnalogeSlider) {
                    final GuiAnalogeSlider button2 = (GuiAnalogeSlider)control;
                    text = "" + button2.value;
                }
                else {
                    final GuiTextfield button3 = (GuiTextfield)control;
                    text = button3.text;
                }
                return this.parseNumber(clazz, text);
            }
            
            @Override
            public Number set(final ConfigKey.ConfigKeyField key, final Number value) {
                final Class clazz = key.getType();
                final boolean decimal = this.isDecimal(clazz);
                if (key != null) {
                    if (decimal) {
                        final CreativeConfig.DecimalRange decRange = key.field.getAnnotation(CreativeConfig.DecimalRange.class);
                        if (decRange != null) {
                            return this.parseDecimal(clazz, MathHelper.func_151237_a(value.doubleValue(), decRange.min(), decRange.max()));
                        }
                    }
                    else {
                        final CreativeConfig.IntRange intRange = key.field.getAnnotation(CreativeConfig.IntRange.class);
                        if (intRange != null) {
                            return this.parseInt(clazz, MathHelper.func_76125_a(value.intValue(), intRange.min(), intRange.max()));
                        }
                    }
                }
                return value;
            }
        };
        registerType(Byte.TYPE, numberType);
        registerType(Byte.class, numberType);
        registerType(Short.TYPE, numberType);
        registerType(Short.class, numberType);
        registerType(Integer.TYPE, numberType);
        registerType(Integer.class, numberType);
        registerType(Long.TYPE, numberType);
        registerType(Long.class, numberType);
        registerType(Float.TYPE, numberType);
        registerType(Float.class, numberType);
        registerType(Double.TYPE, numberType);
        registerType(Double.class, numberType);
        registerType(String.class, (ConfigTypeConveration<Object>)new SimpleConfigTypeConveration<String>() {
            @Override
            public String readElement(final String defaultValue, final boolean loadDefault, final JsonElement element) {
                if (element.isJsonPrimitive() && ((JsonPrimitive)element).isString()) {
                    return element.getAsString();
                }
                return defaultValue;
            }
            
            @Override
            public JsonElement writeElement(final String value, final String defaultValue, final boolean saveDefault) {
                return (JsonElement)new JsonPrimitive(value);
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void createControls(final GuiParent parent, final Class clazz, final int recommendedWidth) {
                parent.addControl(new GuiTextfield("data", "", 0, 0, recommendedWidth, 14));
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void loadValue(final String value, final GuiParent parent) {
                final GuiTextfield button = (GuiTextfield)parent.get("data");
                button.text = value;
                button.setCursorPositionZero();
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            protected String saveValue(final GuiParent parent, final Class clazz) {
                final GuiTextfield button = (GuiTextfield)parent.get("data");
                return button.text;
            }
            
            @Override
            public String set(final ConfigKey.ConfigKeyField key, final String value) {
                return value;
            }
        });
        registerType(ConfigHolderObject.class, (ConfigTypeConveration<Object>)new ConfigTypeConveration<ConfigHolderObject>() {
            @Override
            public ConfigHolderObject readElement(final ConfigHolderObject defaultValue, final boolean loadDefault, final boolean ignoreRestart, final JsonElement element, final Side side, @Nullable final ConfigKey.ConfigKeyField key) {
                if (element.isJsonObject()) {
                    defaultValue.load(loadDefault, ignoreRestart, (JsonObject)element, side);
                }
                else {
                    defaultValue.restoreDefault(side, ignoreRestart);
                }
                return defaultValue;
            }
            
            @Override
            public JsonElement writeElement(final ConfigHolderObject value, final ConfigHolderObject defaultValue, final boolean saveDefault, final boolean ignoreRestart, final Side side, @Nullable final ConfigKey.ConfigKeyField key) {
                return (JsonElement)value.save(saveDefault, ignoreRestart, side);
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void createControls(final GuiParent parent, @Nullable final ConfigKey.ConfigKeyField key, final Class clazz, final int recommendedWidth) {
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void loadValue(final ConfigHolderObject value, final GuiParent parent, @Nullable final ConfigKey.ConfigKeyField key) {
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            protected ConfigHolderObject saveValue(final GuiParent parent, final Class clazz, @Nullable final ConfigKey.ConfigKeyField key) {
                return null;
            }
            
            @Override
            public ConfigHolderObject set(final ConfigKey.ConfigKeyField key, final ConfigHolderObject value) {
                return null;
            }
        });
        registerType(ConfigHolderDynamic.class, (ConfigTypeConveration<Object>)new ConfigTypeConveration<ConfigHolderDynamic>() {
            @Override
            public ConfigHolderDynamic readElement(final ConfigHolderDynamic defaultValue, final boolean loadDefault, final boolean ignoreRestart, final JsonElement element, final Side side, @Nullable final ConfigKey.ConfigKeyField key) {
                if (element.isJsonObject()) {
                    defaultValue.load(loadDefault, ignoreRestart, (JsonObject)element, side);
                }
                else {
                    defaultValue.restoreDefault(side, ignoreRestart);
                }
                return defaultValue;
            }
            
            @Override
            public JsonElement writeElement(final ConfigHolderDynamic value, final ConfigHolderDynamic defaultValue, final boolean saveDefault, final boolean ignoreRestart, final Side side, @Nullable final ConfigKey.ConfigKeyField key) {
                return (JsonElement)value.save(saveDefault, ignoreRestart, side);
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void createControls(final GuiParent parent, @Nullable final ConfigKey.ConfigKeyField key, final Class clazz, final int recommendedWidth) {
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void loadValue(final ConfigHolderDynamic value, final GuiParent parent, @Nullable final ConfigKey.ConfigKeyField key) {
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            protected ConfigHolderDynamic saveValue(final GuiParent parent, final Class clazz, @Nullable final ConfigKey.ConfigKeyField key) {
                return null;
            }
            
            @Override
            public ConfigHolderDynamic set(final ConfigKey.ConfigKeyField key, final ConfigHolderDynamic value) {
                return null;
            }
        });
        registerSpecialType(x -> {
            if (x.isArray()) {
                if (has(x.getComponentType())) {
                    return true;
                }
                else {
                    throw new RuntimeException("Array with holders are not permitted");
                }
            }
            else {
                return false;
            }
        }, new ConfigTypeConveration() {
            @Override
            public Object readElement(final Object defaultValue, final boolean loadDefault, final boolean ignoreRestart, final JsonElement element, final Side side, @Nullable final ConfigKey.ConfigKeyField key) {
                if (element.isJsonArray()) {
                    final JsonArray array = (JsonArray)element;
                    final int size = Math.min(array.size(), Array.getLength(defaultValue));
                    final Object object = Array.newInstance(defaultValue.getClass().getComponentType(), size);
                    for (int i = 0; i < size; ++i) {
                        Array.set(object, i, ConfigTypeConveration.read(defaultValue.getClass().getComponentType(), Array.get(defaultValue, i), loadDefault, ignoreRestart, array.get(i), side, null));
                    }
                    return object;
                }
                return defaultValue;
            }
            
            @Override
            public JsonElement writeElement(final Object value, final Object defaultValue, final boolean saveDefault, final boolean ignoreRestart, final Side side, @Nullable final ConfigKey.ConfigKeyField key) {
                final int length = Array.getLength(value);
                final JsonArray array = new JsonArray();
                for (int i = 0; i < length; ++i) {
                    array.add(ConfigTypeConveration.write(value.getClass().getComponentType(), Array.get(value, i), Array.get(defaultValue, i), saveDefault, ignoreRestart, side, null));
                }
                return (JsonElement)array;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void createControls(final GuiParent parent, @Nullable final ConfigKey.ConfigKeyField key, final Class clazz, final int recommendedWidth) {
                parent.height = 160;
                final GuiListBoxBase<GuiConfigSubControl> listBox = new GuiListBoxBase<GuiConfigSubControl>("data", 0, 0, parent.width - 10, 150, false, new ArrayList<GuiConfigSubControl>());
                parent.addControl(listBox);
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void loadValue(final Object value, final GuiParent parent, @Nullable final ConfigKey.ConfigKeyField key) {
                final GuiListBoxBase<GuiConfigSubControl> box = (GuiListBoxBase<GuiConfigSubControl>)parent.get("data");
                if (!box.isEmpty()) {
                    box.clear();
                }
                final Class clazz = value.getClass().getComponentType();
                final ConfigTypeConveration converation = ConfigTypeConveration.get(clazz);
                final int length = Array.getLength(value);
                final List<GuiConfigSubControl> controls = new ArrayList<GuiConfigSubControl>(length);
                for (int i = 0; i < length; ++i) {
                    final Object entry = Array.get(value, i);
                    final GuiConfigSubControl control = new GuiConfigSubControl("" + i, 2, 0, parent.width, 14);
                    converation.createControls(control, null, clazz, Math.min(100, control.width));
                    converation.loadValue(entry, control, null);
                    controls.add(control);
                }
                box.addAll(controls);
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            protected Object saveValue(final GuiParent parent, final Class clazz, @Nullable final ConfigKey.ConfigKeyField key) {
                final Class subClass = clazz.getComponentType();
                final ConfigTypeConveration converation = ConfigTypeConveration.get(subClass);
                final GuiListBoxBase<GuiConfigSubControl> box = (GuiListBoxBase<GuiConfigSubControl>)parent.get("data");
                final Object value = Array.newInstance(subClass, box.size());
                for (int i = 0; i < box.size(); ++i) {
                    Array.set(value, i, converation.save(box.get(i), subClass, null));
                }
                return value;
            }
            
            @Override
            public Object set(final ConfigKey.ConfigKeyField key, final Object value) {
                return value;
            }
            
            @Override
            public boolean areEqual(final Object one, final Object two) {
                final int lengthOne = Array.getLength(one);
                final int lengthTwo = Array.getLength(two);
                if (lengthOne != lengthTwo) {
                    return false;
                }
                for (int i = 0; i < lengthOne; ++i) {
                    final Object entryOne = Array.get(one, i);
                    final Object entryTwo = Array.get(two, i);
                    if (entryOne.getClass().isArray()) {
                        if (!entryTwo.getClass().isArray()) {
                            return false;
                        }
                        if (!this.areEqual(entryOne, entryTwo)) {
                            return false;
                        }
                    }
                    if (!entryOne.equals(entryTwo)) {
                        return false;
                    }
                }
                return true;
            }
        });
        registerSpecialType(x -> x.isEnum(), new SimpleConfigTypeConveration<Enum>() {
            @Override
            public Enum readElement(final Enum defaultValue, final boolean loadDefault, final JsonElement element) {
                if (element.isJsonPrimitive() && ((JsonPrimitive)element).isString()) {
                    return Enum.valueOf(defaultValue.getDeclaringClass(), element.getAsString());
                }
                return defaultValue;
            }
            
            @Override
            public JsonElement writeElement(final Enum value, final Enum defaultValue, final boolean saveDefault) {
                return (JsonElement)new JsonPrimitive(value.name());
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void createControls(final GuiParent parent, final Class clazz, final int recommendedWidth) {
                final Object[] possibleValues = clazz.getEnumConstants();
                final List<String> lines = new ArrayList<String>(possibleValues.length);
                for (int i = 0; i < possibleValues.length; ++i) {
                    lines.add(((Enum)possibleValues[i]).name());
                }
                parent.addControl(new GuiComboBox("data", 0, 0, recommendedWidth, lines));
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void loadValue(final Enum value, final GuiParent parent) {
                final GuiComboBox box = (GuiComboBox)parent.get("data");
                box.select(value.ordinal());
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            protected Enum saveValue(final GuiParent parent, final Class clazz) {
                final GuiComboBox box = (GuiComboBox)parent.get("data");
                return (Enum)clazz.getEnumConstants()[box.index];
            }
            
            @Override
            public Enum set(final ConfigKey.ConfigKeyField key, final Enum value) {
                return value;
            }
        });
        registerSpecialType(x -> List.class.isAssignableFrom(x) || x == ArrayList.class, new ConfigTypeConveration<List>() {
            @Override
            public List readElement(final List defaultValue, final boolean loadDefault, final boolean ignoreRestart, final JsonElement element, final Side side, @Nullable final ConfigKey.ConfigKeyField key) {
                if (element.isJsonArray()) {
                    final JsonArray array = (JsonArray)element;
                    final Class clazz = this.getListType(key);
                    final List list = new ArrayList(array.size());
                    for (int i = 0; i < array.size(); ++i) {
                        list.add(ConfigTypeConveration.read(clazz, null, loadDefault, ignoreRestart, array.get(i), side, null));
                    }
                    return list;
                }
                return defaultValue;
            }
            
            @Override
            public JsonElement writeElement(final List value, final List defaultValue, final boolean saveDefault, final boolean ignoreRestart, final Side side, @Nullable final ConfigKey.ConfigKeyField key) {
                final JsonArray array = new JsonArray();
                final Class clazz = this.getListType(key);
                for (int i = 0; i < value.size(); ++i) {
                    array.add(ConfigTypeConveration.write(clazz, value.get(i), null, saveDefault, ignoreRestart, side, null));
                }
                return (JsonElement)array;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void createControls(final GuiParent parent, @Nullable final ConfigKey.ConfigKeyField key, final Class clazz, final int recommendedWidth) {
                parent.height = 160;
                final GuiListBoxBase<GuiConfigSubControl> listBox = new GuiListBoxBase<GuiConfigSubControl>("data", 0, 0, parent.width - 10, 130, true, new ArrayList<GuiConfigSubControl>());
                parent.addControl(listBox);
                final Class subClass = this.getListType(key);
                final ConfigTypeConveration converation = ConfigTypeConveration.get(subClass);
                final int parentWidth = parent.width;
                parent.addControl(new GuiButton("add", 0, 140) {
                    @Override
                    public void onClicked(final int x, final int y, final int button) {
                        final GuiConfigSubControl control = new GuiConfigSubControl("0", 2, 0, parentWidth, 14);
                        converation.createControls(control, null, subClass, Math.min(100, control.width));
                        listBox.add(control);
                    }
                });
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void loadValue(final List value, final GuiParent parent, @Nullable final ConfigKey.ConfigKeyField key) {
                final GuiListBoxBase<GuiConfigSubControl> box = (GuiListBoxBase<GuiConfigSubControl>)parent.get("data");
                if (!box.isEmpty()) {
                    box.clear();
                }
                final Class clazz = this.getListType(key);
                final ConfigTypeConveration converation = ConfigTypeConveration.get(clazz);
                final List<GuiConfigSubControl> controls = new ArrayList<GuiConfigSubControl>(value.size());
                for (int i = 0; i < value.size(); ++i) {
                    final Object entry = value.get(i);
                    final GuiConfigSubControl control = new GuiConfigSubControl("" + i, 2, 0, parent.width, 14);
                    converation.createControls(control, null, clazz, Math.min(100, control.width));
                    converation.loadValue(entry, control, null);
                    controls.add(control);
                }
                box.addAll(controls);
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            protected List saveValue(final GuiParent parent, final Class clazz, @Nullable final ConfigKey.ConfigKeyField key) {
                final Class subClass = this.getListType(key);
                final ConfigTypeConveration converation = ConfigTypeConveration.get(subClass);
                final GuiListBoxBase<GuiConfigSubControl> box = (GuiListBoxBase<GuiConfigSubControl>)parent.get("data");
                final List value = new ArrayList(box.size());
                for (int i = 0; i < box.size(); ++i) {
                    value.add(converation.save(box.get(i), subClass, null));
                }
                return value;
            }
            
            @Override
            public List set(final ConfigKey.ConfigKeyField key, final List value) {
                return value;
            }
            
            public Class getListType(final ConfigKey.ConfigKeyField key) {
                final ParameterizedType type = (ParameterizedType)key.field.getGenericType();
                return (Class)type.getActualTypeArguments()[0];
            }
        });
    }
    
    public abstract static class SimpleConfigTypeConveration<T> extends ConfigTypeConveration<T>
    {
        @Override
        public T readElement(final T defaultValue, final boolean loadDefault, final boolean ignoreRestart, final JsonElement element, final Side side, @Nullable final ConfigKey.ConfigKeyField key) {
            return this.readElement(defaultValue, loadDefault, element);
        }
        
        public abstract T readElement(final T p0, final boolean p1, final JsonElement p2);
        
        @Override
        public JsonElement writeElement(final T value, final T defaultValue, final boolean ignoreRestart, final boolean saveDefault, final Side side, @Nullable final ConfigKey.ConfigKeyField key) {
            return this.writeElement(value, defaultValue, saveDefault);
        }
        
        public abstract JsonElement writeElement(final T p0, final T p1, final boolean p2);
        
        @SideOnly(Side.CLIENT)
        @Override
        public void createControls(final GuiParent parent, @Nullable final ConfigKey.ConfigKeyField key, final Class clazz, final int recommendedWidth) {
            this.createControls(parent, clazz, recommendedWidth);
        }
        
        @SideOnly(Side.CLIENT)
        public abstract void createControls(final GuiParent p0, final Class p1, final int p2);
        
        @SideOnly(Side.CLIENT)
        @Override
        public void loadValue(final T value, final GuiParent parent, @Nullable final ConfigKey.ConfigKeyField key) {
            this.loadValue(value, parent);
        }
        
        @SideOnly(Side.CLIENT)
        public abstract void loadValue(final T p0, final GuiParent p1);
        
        @SideOnly(Side.CLIENT)
        @Override
        protected T saveValue(final GuiParent parent, final Class clazz, @Nullable final ConfigKey.ConfigKeyField key) {
            return this.saveValue(parent, clazz);
        }
        
        @SideOnly(Side.CLIENT)
        protected abstract T saveValue(final GuiParent p0, final Class p1);
    }
}
