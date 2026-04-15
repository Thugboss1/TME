// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.config;

import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;
import java.lang.reflect.Field;

@Deprecated
public abstract class EntryProperty
{
    protected final ConfigEntry entry;
    protected final Object wrappedConfig;
    protected final Field wrappedField;
    protected final Property forgeConfigurationProperty;
    protected final Object defaultValue;
    
    protected EntryProperty(final Object wrappedConfig, final Field wrappedField, final Configuration forgeConfiguration) {
        this.entry = wrappedField.getAnnotation(ConfigEntry.class);
        this.wrappedConfig = wrappedConfig;
        this.wrappedField = wrappedField;
        this.forgeConfigurationProperty = this.createForgeConfigurationProperty(forgeConfiguration);
        this.defaultValue = this.get();
        this.load();
    }
    
    public String getName() {
        return this.entry.name().isEmpty() ? this.wrappedField.getName() : this.entry.name();
    }
    
    public Object get() {
        try {
            return this.wrappedField.get(this.wrappedConfig);
        }
        catch (final IllegalAccessException e) {
            throw new RuntimeException("Cannot access ConfigEntry field. Is it not public?");
        }
    }
    
    public void set(final Object value) {
        try {
            this.wrappedField.set(this.wrappedConfig, value);
        }
        catch (final IllegalAccessException e) {
            throw new RuntimeException("Cannot access ConfigEntry field. Is it not public?");
        }
    }
    
    public void reset() {
        this.set(this.defaultValue);
    }
    
    public abstract void save();
    
    public abstract void load();
    
    protected abstract Property createForgeConfigurationProperty(final Configuration p0);
    
    public static Class<? extends EntryProperty> getBuiltInPropertyClass(final Class<?> type) {
        if (Integer.class.isAssignableFrom(type) || Integer.TYPE.isAssignableFrom(type)) {
            return IntegerEntryProperty.class;
        }
        if (Boolean.class.isAssignableFrom(type) || Boolean.TYPE.isAssignableFrom(type)) {
            return BooleanEntryProperty.class;
        }
        if (String.class.isAssignableFrom(type)) {
            return StringEntryProperty.class;
        }
        if (Float.class.isAssignableFrom(type) || Float.TYPE.isAssignableFrom(type)) {
            return FloatEntryProperty.class;
        }
        if (Double.class.isAssignableFrom(type) || Double.TYPE.isAssignableFrom(type)) {
            return DoubleEntryProperty.class;
        }
        if (Integer[].class.isAssignableFrom(type) || int[].class.isAssignableFrom(type)) {
            return IntegerArrayEntryProperty.class;
        }
        if (Boolean[].class.isAssignableFrom(type) || boolean[].class.isAssignableFrom(type)) {
            return BooleanArrayEntryProperty.class;
        }
        if (String[].class.isAssignableFrom(type)) {
            return StringArrayEntryProperty.class;
        }
        if (Float[].class.isAssignableFrom(type) || float[].class.isAssignableFrom(type)) {
            return FloatArrayEntryProperty.class;
        }
        if (Double[].class.isAssignableFrom(type) || double[].class.isAssignableFrom(type)) {
            return DoubleArrayEntryProperty.class;
        }
        return null;
    }
    
    public static class IntegerEntryProperty extends EntryProperty
    {
        public IntegerEntryProperty(final Object wrappedConfig, final Field field, final Configuration forgeConfiguration) {
            super(wrappedConfig, field, forgeConfiguration);
        }
        
        @Override
        protected Property createForgeConfigurationProperty(final Configuration forgeConfiguration) {
            final int minInt = this.entry.minValue().isEmpty() ? Integer.MIN_VALUE : Integer.parseInt(this.entry.minValue());
            final int maxInt = this.entry.maxValue().isEmpty() ? Integer.MAX_VALUE : Integer.parseInt(this.entry.maxValue());
            return forgeConfiguration.get(this.entry.category(), this.getName(), (int)this.get(), this.entry.comment(), minInt, maxInt);
        }
        
        @Override
        public void save() {
            this.forgeConfigurationProperty.set((int)this.get());
        }
        
        @Override
        public void load() {
            this.set(this.forgeConfigurationProperty.getInt());
        }
    }
    
    public static class BooleanEntryProperty extends EntryProperty
    {
        public BooleanEntryProperty(final Object wrappedConfig, final Field field, final Configuration forgeConfiguration) {
            super(wrappedConfig, field, forgeConfiguration);
        }
        
        @Override
        protected Property createForgeConfigurationProperty(final Configuration forgeConfiguration) {
            return forgeConfiguration.get(this.entry.category(), this.getName(), (boolean)this.get(), this.entry.comment());
        }
        
        @Override
        public void save() {
            this.forgeConfigurationProperty.set((boolean)this.get());
        }
        
        @Override
        public void load() {
            this.set(this.forgeConfigurationProperty.getBoolean());
        }
    }
    
    public static class StringEntryProperty extends EntryProperty
    {
        public StringEntryProperty(final Object wrappedConfig, final Field field, final Configuration forgeConfiguration) {
            super(wrappedConfig, field, forgeConfiguration);
        }
        
        @Override
        protected Property createForgeConfigurationProperty(final Configuration forgeConfiguration) {
            return forgeConfiguration.get(this.entry.category(), this.getName(), (String)this.get(), this.entry.comment());
        }
        
        @Override
        public void save() {
            this.forgeConfigurationProperty.set((String)this.get());
        }
        
        @Override
        public void load() {
            this.set(this.forgeConfigurationProperty.getString());
        }
    }
    
    public static class FloatEntryProperty extends EntryProperty
    {
        public FloatEntryProperty(final Object wrappedConfig, final Field field, final Configuration forgeConfiguration) {
            super(wrappedConfig, field, forgeConfiguration);
        }
        
        @Override
        protected Property createForgeConfigurationProperty(final Configuration forgeConfiguration) {
            final float minFloat = this.entry.minValue().isEmpty() ? Float.MIN_VALUE : Float.parseFloat(this.entry.minValue());
            final float maxFloat = this.entry.maxValue().isEmpty() ? Float.MAX_VALUE : Float.parseFloat(this.entry.maxValue());
            return forgeConfiguration.get(this.entry.category(), this.getName(), (double)(float)this.get(), this.entry.comment(), (double)minFloat, (double)maxFloat);
        }
        
        @Override
        public void save() {
            this.forgeConfigurationProperty.set((double)(float)this.get());
        }
        
        @Override
        public void load() {
            this.set((float)this.forgeConfigurationProperty.getDouble());
        }
    }
    
    public static class DoubleEntryProperty extends EntryProperty
    {
        public DoubleEntryProperty(final Object wrappedConfig, final Field field, final Configuration forgeConfiguration) {
            super(wrappedConfig, field, forgeConfiguration);
        }
        
        @Override
        protected Property createForgeConfigurationProperty(final Configuration forgeConfiguration) {
            final double minDouble = this.entry.minValue().isEmpty() ? Double.MIN_VALUE : Double.parseDouble(this.entry.minValue());
            final double maxDouble = this.entry.maxValue().isEmpty() ? Double.MAX_VALUE : Double.parseDouble(this.entry.maxValue());
            return forgeConfiguration.get(this.entry.category(), this.getName(), (double)this.get(), this.entry.comment(), minDouble, maxDouble);
        }
        
        @Override
        public void save() {
            this.forgeConfigurationProperty.set((double)this.get());
        }
        
        @Override
        public void load() {
            this.set(this.forgeConfigurationProperty.getDouble());
        }
    }
    
    public static class IntegerArrayEntryProperty extends EntryProperty
    {
        public IntegerArrayEntryProperty(final Object wrappedConfig, final Field field, final Configuration forgeConfiguration) {
            super(wrappedConfig, field, forgeConfiguration);
        }
        
        @Override
        protected Property createForgeConfigurationProperty(final Configuration forgeConfiguration) {
            final Property property = forgeConfiguration.get(this.entry.category(), this.getName(), (int[])this.get(), this.entry.comment());
            property.setValidValues(this.entry.validValues());
            return property;
        }
        
        @Override
        public void save() {
            this.forgeConfigurationProperty.set((int[])this.get());
        }
        
        @Override
        public void load() {
            this.set(this.forgeConfigurationProperty.getIntList());
        }
    }
    
    public static class BooleanArrayEntryProperty extends EntryProperty
    {
        public BooleanArrayEntryProperty(final Object wrappedConfig, final Field field, final Configuration forgeConfiguration) {
            super(wrappedConfig, field, forgeConfiguration);
        }
        
        @Override
        protected Property createForgeConfigurationProperty(final Configuration forgeConfiguration) {
            final Property property = forgeConfiguration.get(this.entry.category(), this.getName(), (boolean[])this.get(), this.entry.comment());
            property.setValidValues(this.entry.validValues());
            return property;
        }
        
        @Override
        public void save() {
            this.forgeConfigurationProperty.set((boolean[])this.get());
        }
        
        @Override
        public void load() {
            this.set(this.forgeConfigurationProperty.getBooleanList());
        }
    }
    
    public static class StringArrayEntryProperty extends EntryProperty
    {
        public StringArrayEntryProperty(final Object wrappedConfig, final Field field, final Configuration forgeConfiguration) {
            super(wrappedConfig, field, forgeConfiguration);
        }
        
        @Override
        protected Property createForgeConfigurationProperty(final Configuration forgeConfiguration) {
            final Property property = forgeConfiguration.get(this.entry.category(), this.getName(), (String[])this.get(), this.entry.comment());
            property.setValidValues(this.entry.validValues());
            return property;
        }
        
        @Override
        public void save() {
            this.forgeConfigurationProperty.set((String[])this.get());
        }
        
        @Override
        public void load() {
            this.set(this.forgeConfigurationProperty.getStringList());
        }
    }
    
    public static class FloatArrayEntryProperty extends EntryProperty
    {
        public FloatArrayEntryProperty(final Object wrappedConfig, final Field field, final Configuration forgeConfiguration) {
            super(wrappedConfig, field, forgeConfiguration);
        }
        
        @Override
        protected Property createForgeConfigurationProperty(final Configuration forgeConfiguration) {
            final Property property = forgeConfiguration.get(this.entry.category(), this.getName(), this.getDoubleArray(), this.entry.comment());
            property.setValidValues(this.entry.validValues());
            return property;
        }
        
        @Override
        public void save() {
            this.forgeConfigurationProperty.set(this.getDoubleArray());
        }
        
        @Override
        public void load() {
            this.setDoubleArray(this.forgeConfigurationProperty.getDoubleList());
        }
        
        public double[] getDoubleArray() {
            final float[] floats = (float[])this.get();
            final double[] doubles = new double[floats.length];
            for (int i = 0; i < floats.length; ++i) {
                floats[i] = (float)doubles[i];
            }
            return doubles;
        }
        
        public void setDoubleArray(final double[] doubles) {
            final float[] floats = new float[doubles.length];
            for (int i = 0; i < doubles.length; ++i) {
                floats[i] = (float)doubles[i];
            }
            this.set(floats);
        }
    }
    
    public static class DoubleArrayEntryProperty extends EntryProperty
    {
        public DoubleArrayEntryProperty(final Object wrappedConfig, final Field field, final Configuration forgeConfiguration) {
            super(wrappedConfig, field, forgeConfiguration);
        }
        
        @Override
        protected Property createForgeConfigurationProperty(final Configuration forgeConfiguration) {
            final Property property = forgeConfiguration.get(this.entry.category(), this.getName(), (double[])this.get(), this.entry.comment());
            property.setValidValues(this.entry.validValues());
            return property;
        }
        
        @Override
        public void save() {
            this.forgeConfigurationProperty.set((double[])this.get());
        }
        
        @Override
        public void load() {
            this.set(this.forgeConfigurationProperty.getDoubleList());
        }
    }
}
