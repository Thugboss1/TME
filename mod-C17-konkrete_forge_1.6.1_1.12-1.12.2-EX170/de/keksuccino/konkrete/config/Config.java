// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.config;

import de.keksuccino.konkrete.math.MathUtils;
import javax.annotation.Nullable;
import de.keksuccino.konkrete.config.exceptions.InvalidValueException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.io.File;

public class Config
{
    private String path;
    private File config;
    private Map<String, ConfigEntry> values;
    private List<String> registeredValues;
    private String name;
    private List<String> categorys;
    
    public Config(final String path) {
        this.values = new HashMap<String, ConfigEntry>();
        this.registeredValues = new ArrayList<String>();
        this.name = null;
        this.categorys = new ArrayList<String>();
        this.path = path;
        this.config = new File(path);
        if (this.config.isFile()) {
            final File f = this.config.getParentFile();
            if (f != null && !f.exists()) {
                f.mkdirs();
            }
        }
        this.init();
    }
    
    private void init() {
        final List<String> l = this.getTextFileData();
        if (l.isEmpty()) {
            return;
        }
        String category = null;
        String desc = null;
        String valueName = null;
        ConfigEntry.EntryType type = null;
        String value = null;
        Boolean b = false;
        for (final String s : l) {
            if (b) {
                if (new StringBuilder(s).reverse().toString().replace(" ", "").startsWith(";'")) {
                    value = value + "\n" + new StringBuilder(new StringBuilder(s).reverse().toString().split(";", 2)[1].substring(1)).reverse().toString();
                    if (category != null && valueName != null && type != null && !this.valueExists(valueName)) {
                        this.values.put(valueName, new ConfigEntry(valueName, value, type, category, desc));
                        if (!this.categorys.contains(category)) {
                            this.categorys.add(category);
                        }
                    }
                    desc = null;
                    valueName = null;
                    type = null;
                    value = null;
                    b = false;
                }
                else {
                    value = value + "\n" + s;
                }
            }
            if (s.startsWith("##[")) {
                if (!s.contains("]")) {
                    continue;
                }
                category = new StringBuilder(new StringBuilder(s.split("[\\[]", 2)[1]).reverse().toString().split("[\\]]")[1]).reverse().toString();
            }
            else if (s.startsWith("[")) {
                if (!s.contains("]")) {
                    continue;
                }
                desc = new StringBuilder(new StringBuilder(s.split("[\\[]", 2)[1]).reverse().toString().split("[\\]]")[1]).reverse().toString();
            }
            else {
                if (s.length() <= 0 || !s.substring(1).startsWith(":") || !s.contains("=") || !s.contains("'")) {
                    continue;
                }
                valueName = s.split("[:]", 2)[1].replace(" ", "").split("=")[0];
                if (s.startsWith("I:")) {
                    type = ConfigEntry.EntryType.INTEGER;
                }
                if (s.startsWith("S:")) {
                    type = ConfigEntry.EntryType.STRING;
                }
                if (s.startsWith("B:")) {
                    type = ConfigEntry.EntryType.BOOLEAN;
                }
                if (s.startsWith("L:")) {
                    type = ConfigEntry.EntryType.LONG;
                }
                if (s.startsWith("D:")) {
                    type = ConfigEntry.EntryType.DOUBLE;
                }
                if (s.startsWith("F:")) {
                    type = ConfigEntry.EntryType.FLOAT;
                }
                if (new StringBuilder(s).reverse().toString().replace(" ", "").startsWith(";'")) {
                    value = new StringBuilder(new StringBuilder(s.split("'", 2)[1]).reverse().toString().split(";", 2)[1].substring(1)).reverse().toString();
                    if (category != null && valueName != null && type != null && !this.valueExists(valueName)) {
                        this.values.put(valueName, new ConfigEntry(valueName, value, type, category, desc));
                        if (!this.categorys.contains(category)) {
                            this.categorys.add(category);
                        }
                    }
                    desc = null;
                    valueName = null;
                    type = null;
                    value = null;
                }
                else {
                    value = s.split("'", 2)[1];
                    b = true;
                }
            }
        }
    }
    
    public List<String> getCategorys() {
        final List<String> l = new ArrayList<String>();
        l.addAll(this.categorys);
        return l;
    }
    
    public String getConfigName() {
        return this.name;
    }
    
    public void setConfigName(final String name) {
        this.name = name;
    }
    
    public void syncConfig() {
        String data = "";
        Boolean b = false;
        if (this.name != null) {
            data = data + "//" + this.name + "\n";
            b = true;
        }
        for (final String s : this.getCategorys()) {
            final List<ConfigEntry> l = this.getEntrysForCategory(s);
            if (l.isEmpty()) {
                this.categorys.remove(s);
            }
            else {
                if (!b) {
                    b = true;
                }
                else {
                    data += "\n\n\n";
                }
                data = data + "##[" + s + "]\n";
                for (final ConfigEntry e : l) {
                    final String value = e.getValue();
                    final String valueName = e.getName();
                    final String desc = e.getDescription();
                    final ConfigEntry.EntryType type = e.getType();
                    if (value != null && valueName != null && type != null) {
                        if (desc != null) {
                            data = data + "\n[" + desc + "]";
                        }
                        if (type == ConfigEntry.EntryType.STRING) {
                            data = data + "\nS:" + valueName + " = '";
                        }
                        if (type == ConfigEntry.EntryType.INTEGER) {
                            data = data + "\nI:" + valueName + " = '";
                        }
                        if (type == ConfigEntry.EntryType.BOOLEAN) {
                            data = data + "\nB:" + valueName + " = '";
                        }
                        if (type == ConfigEntry.EntryType.LONG) {
                            data = data + "\nL:" + valueName + " = '";
                        }
                        if (type == ConfigEntry.EntryType.DOUBLE) {
                            data = data + "\nD:" + valueName + " = '";
                        }
                        if (type == ConfigEntry.EntryType.FLOAT) {
                            data = data + "\nF:" + valueName + " = '";
                        }
                        data = data + value + "';";
                    }
                }
            }
        }
        final File oldConfig = this.backupConfig();
        if (oldConfig == null) {
            System.out.println("############################################");
            System.out.println("WARNING: CONFIG BACKUP NOT SUCCESSFULL! (" + this.path + ")");
            System.out.println("############################################");
        }
        if (!this.config.exists()) {
            try {
                this.config.createNewFile();
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.config), StandardCharsets.UTF_8));
            writer.write(data);
            writer.flush();
            oldConfig.delete();
        }
        catch (final Exception e3) {
            e3.printStackTrace();
        }
        if (writer != null) {
            try {
                writer.close();
            }
            catch (final IOException e4) {
                e4.printStackTrace();
            }
        }
    }
    
    private File backupConfig() {
        final File back = new File(this.config.getAbsolutePath() + ".backup");
        final List<String> data = this.getTextFileData();
        String data2 = "";
        if (!back.exists()) {
            try {
                back.createNewFile();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        Boolean b = false;
        for (final String s : data) {
            if (!b) {
                b = true;
            }
            else {
                data2 += "\n";
            }
            data2 += s;
        }
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(back), StandardCharsets.UTF_8));
            writer.write(data2);
            writer.flush();
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
        if (writer != null) {
            try {
                writer.close();
            }
            catch (final IOException e3) {
                e3.printStackTrace();
            }
        }
        if (back.exists()) {
            return back;
        }
        return null;
    }
    
    public List<ConfigEntry> getEntrysForCategory(final String category) {
        final List<ConfigEntry> l = new ArrayList<ConfigEntry>();
        for (final Map.Entry<String, ConfigEntry> m : this.values.entrySet()) {
            if (m.getValue().getCategory().equals(category)) {
                l.add(m.getValue());
            }
        }
        return l;
    }
    
    private List<String> getTextFileData() {
        final List<String> l = new ArrayList<String>();
        if (this.config.exists()) {
            try {
                final BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(this.config), StandardCharsets.UTF_8));
                String line;
                while ((line = reader.readLine()) != null) {
                    l.add(line);
                }
                reader.close();
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
        }
        return l;
    }
    
    public void registerValue(final String uniqueName, final Integer defaultValue, final String category) throws InvalidValueException {
        this.registerRawValue(uniqueName, String.valueOf(defaultValue), category, ConfigEntry.EntryType.INTEGER, null);
    }
    
    public void registerValue(final String uniqueName, final Double defaultValue, final String category) throws InvalidValueException {
        this.registerRawValue(uniqueName, String.valueOf(defaultValue), category, ConfigEntry.EntryType.DOUBLE, null);
    }
    
    public void registerValue(final String uniqueName, final Long defaultValue, final String category) throws InvalidValueException {
        this.registerRawValue(uniqueName, String.valueOf(defaultValue), category, ConfigEntry.EntryType.LONG, null);
    }
    
    public void registerValue(final String uniqueName, final Float defaultValue, final String category) throws InvalidValueException {
        this.registerRawValue(uniqueName, String.valueOf(defaultValue), category, ConfigEntry.EntryType.FLOAT, null);
    }
    
    public void registerValue(final String uniqueName, final Boolean defaultValue, final String category) throws InvalidValueException {
        this.registerRawValue(uniqueName, String.valueOf(defaultValue), category, ConfigEntry.EntryType.BOOLEAN, null);
    }
    
    public void registerValue(final String uniqueName, final String defaultValue, final String category) throws InvalidValueException {
        this.registerRawValue(uniqueName, defaultValue, category, ConfigEntry.EntryType.STRING, null);
    }
    
    public void registerValue(final String uniqueName, final Integer defaultValue, final String category, @Nullable final String description) throws InvalidValueException {
        this.registerRawValue(uniqueName, String.valueOf(defaultValue), category, ConfigEntry.EntryType.INTEGER, description);
    }
    
    public void registerValue(final String uniqueName, final Double defaultValue, final String category, @Nullable final String description) throws InvalidValueException {
        this.registerRawValue(uniqueName, String.valueOf(defaultValue), category, ConfigEntry.EntryType.DOUBLE, description);
    }
    
    public void registerValue(final String uniqueName, final Float defaultValue, final String category, @Nullable final String description) throws InvalidValueException {
        this.registerRawValue(uniqueName, String.valueOf(defaultValue), category, ConfigEntry.EntryType.FLOAT, description);
    }
    
    public void registerValue(final String uniqueName, final Long defaultValue, final String category, @Nullable final String description) throws InvalidValueException {
        this.registerRawValue(uniqueName, String.valueOf(defaultValue), category, ConfigEntry.EntryType.LONG, description);
    }
    
    public void registerValue(final String uniqueName, final Boolean defaultValue, final String category, @Nullable final String description) throws InvalidValueException {
        this.registerRawValue(uniqueName, String.valueOf(defaultValue), category, ConfigEntry.EntryType.BOOLEAN, description);
    }
    
    public void registerValue(final String uniqueName, final String defaultValue, final String category, @Nullable final String description) throws InvalidValueException {
        this.registerRawValue(uniqueName, defaultValue, category, ConfigEntry.EntryType.STRING, description);
    }
    
    private void registerRawValue(final String uniqueName, final String defaultValue, final String category, final ConfigEntry.EntryType type, @Nullable final String description) throws InvalidValueException {
        if (uniqueName == null) {
            throw new InvalidValueException("Value name cannot be null!");
        }
        if (defaultValue == null) {
            throw new InvalidValueException("Default value cannot be null!");
        }
        if (category == null) {
            throw new InvalidValueException("Category cannot be null!");
        }
        if (type == null) {
            throw new InvalidValueException("Type cannot be null!");
        }
        if (!this.categorys.contains(category)) {
            this.categorys.add(category);
        }
        if (type == ConfigEntry.EntryType.BOOLEAN && !defaultValue.equalsIgnoreCase("true") && !defaultValue.equalsIgnoreCase("false")) {
            throw new InvalidValueException("This value is not a valid BOOLEAN! (" + defaultValue + ")");
        }
        if (type == ConfigEntry.EntryType.INTEGER && !MathUtils.isInteger(defaultValue)) {
            throw new InvalidValueException("This value is not a valid INTEGER! (" + defaultValue + ")");
        }
        if (type == ConfigEntry.EntryType.DOUBLE && !MathUtils.isDouble(defaultValue)) {
            throw new InvalidValueException("This value is not a valid DOUBLE! (" + defaultValue + ")");
        }
        if (type == ConfigEntry.EntryType.FLOAT && !MathUtils.isFloat(defaultValue)) {
            throw new InvalidValueException("This value is not a valid FLOAT! (" + defaultValue + ")");
        }
        if (type == ConfigEntry.EntryType.LONG && !MathUtils.isLong(defaultValue)) {
            throw new InvalidValueException("This value is not a valid LONG! (" + defaultValue + ")");
        }
        if (!this.valueExists(uniqueName)) {
            this.values.put(uniqueName, new ConfigEntry(uniqueName, defaultValue, type, category, description));
        }
        this.registeredValues.add(uniqueName);
    }
    
    public ConfigEntry getAsEntry(final String name) {
        if (this.valueExists(name)) {
            return this.values.get(name);
        }
        return null;
    }
    
    public List<ConfigEntry> getAllAsEntry() {
        final List<ConfigEntry> l = new ArrayList<ConfigEntry>();
        l.addAll(this.values.values());
        return l;
    }
    
    public void setValue(final String name, final String value) throws InvalidValueException {
        if (!this.valueExists(name)) {
            return;
        }
        final ConfigEntry e = this.getAsEntry(name);
        if (e.getType() == ConfigEntry.EntryType.STRING) {
            e.setValue(value);
            this.syncConfig();
            return;
        }
        throw new InvalidValueException("This value's type is " + e.getType() + "! It isn't possible to set a STRING value to it!");
    }
    
    public void setValue(final String name, final Integer value) throws InvalidValueException {
        if (!this.valueExists(name)) {
            return;
        }
        final ConfigEntry e = this.getAsEntry(name);
        if (e.getType() == ConfigEntry.EntryType.INTEGER) {
            e.setValue(String.valueOf(value));
            this.syncConfig();
            return;
        }
        throw new InvalidValueException("This value's type is " + e.getType() + "! It isn't possible to set an INTEGER value to it!");
    }
    
    public void setValue(final String name, final Boolean value) throws InvalidValueException {
        if (!this.valueExists(name)) {
            return;
        }
        final ConfigEntry e = this.getAsEntry(name);
        if (e.getType() == ConfigEntry.EntryType.BOOLEAN) {
            e.setValue(String.valueOf(value));
            this.syncConfig();
            return;
        }
        throw new InvalidValueException("This value's type is " + e.getType() + "! It isn't possible to set a BOOLEAN value to it!");
    }
    
    public void setValue(final String name, final Float value) throws InvalidValueException {
        if (!this.valueExists(name)) {
            return;
        }
        final ConfigEntry e = this.getAsEntry(name);
        if (e.getType() == ConfigEntry.EntryType.FLOAT) {
            e.setValue(String.valueOf(value));
            this.syncConfig();
            return;
        }
        throw new InvalidValueException("This value's type is " + e.getType() + "! It isn't possible to set a FLOAT value to it!");
    }
    
    public void setValue(final String name, final Double value) throws InvalidValueException {
        if (!this.valueExists(name)) {
            return;
        }
        final ConfigEntry e = this.getAsEntry(name);
        if (e.getType() == ConfigEntry.EntryType.DOUBLE) {
            e.setValue(String.valueOf(value));
            this.syncConfig();
            return;
        }
        throw new InvalidValueException("This value's type is " + e.getType() + "! It isn't possible to set a DOUBLE value to it!");
    }
    
    public void setValue(final String name, final Long value) throws InvalidValueException {
        if (!this.valueExists(name)) {
            return;
        }
        final ConfigEntry e = this.getAsEntry(name);
        if (e.getType() == ConfigEntry.EntryType.LONG) {
            e.setValue(String.valueOf(value));
            this.syncConfig();
            return;
        }
        throw new InvalidValueException("This value's type is " + e.getType() + "! It isn't possible to set a LONG value to it!");
    }
    
    public void unregisterValue(final String name) {
        if (this.valueExists(name)) {
            this.values.remove(name);
            if (this.registeredValues.contains(name)) {
                this.registeredValues.remove(name);
            }
        }
    }
    
    public Boolean getBoolean(final String name) throws InvalidValueException {
        if (!this.valueExists(name)) {
            throw new InvalidValueException("This value does not exist! (" + name + ")");
        }
        final ConfigEntry e = this.getAsEntry(name);
        if (e.getType() != ConfigEntry.EntryType.BOOLEAN) {
            throw new InvalidValueException("This value's type is not BOOLEAN!");
        }
        if (e.getValue().equalsIgnoreCase("true")) {
            return true;
        }
        if (e.getValue().equalsIgnoreCase("false")) {
            return false;
        }
        throw new InvalidValueException("This value is not a valid BOOLEAN value!");
    }
    
    public String getString(final String name) throws InvalidValueException {
        if (!this.valueExists(name)) {
            throw new InvalidValueException("This value does not exist! (" + name + ")");
        }
        final ConfigEntry e = this.getAsEntry(name);
        if (e.getType() == ConfigEntry.EntryType.STRING) {
            return e.getValue();
        }
        throw new InvalidValueException("This value's type is not STRING!");
    }
    
    public Integer getInteger(final String name) throws InvalidValueException {
        if (!this.valueExists(name)) {
            throw new InvalidValueException("This value does not exist! (" + name + ")");
        }
        final ConfigEntry e = this.getAsEntry(name);
        if (e.getType() != ConfigEntry.EntryType.INTEGER) {
            throw new InvalidValueException("This value's type is not INTEGER!");
        }
        if (MathUtils.isInteger(e.getValue())) {
            return Integer.parseInt(e.getValue());
        }
        throw new InvalidValueException("This value is not a valid INTEGER value!");
    }
    
    public Double getDouble(final String name) throws InvalidValueException {
        if (!this.valueExists(name)) {
            throw new InvalidValueException("This value does not exist! (" + name + ")");
        }
        final ConfigEntry e = this.getAsEntry(name);
        if (e.getType() != ConfigEntry.EntryType.DOUBLE) {
            throw new InvalidValueException("This value's type is not DOUBLE!");
        }
        if (MathUtils.isDouble(e.getValue())) {
            return Double.parseDouble(e.getValue());
        }
        throw new InvalidValueException("This value is not a valid DOUBLE value!");
    }
    
    public Long getLong(final String name) throws InvalidValueException {
        if (!this.valueExists(name)) {
            throw new InvalidValueException("This value does not exist! (" + name + ")");
        }
        final ConfigEntry e = this.getAsEntry(name);
        if (e.getType() != ConfigEntry.EntryType.LONG) {
            throw new InvalidValueException("This value's type is not LONG!");
        }
        if (MathUtils.isLong(e.getValue())) {
            return Long.parseLong(e.getValue());
        }
        throw new InvalidValueException("This value is not a valid LONG value!");
    }
    
    public Float getFloat(final String name) throws InvalidValueException {
        if (!this.valueExists(name)) {
            throw new InvalidValueException("This value does not exist! (" + name + ")");
        }
        final ConfigEntry e = this.getAsEntry(name);
        if (e.getType() != ConfigEntry.EntryType.FLOAT) {
            throw new InvalidValueException("This value's type is not LONG!");
        }
        if (MathUtils.isFloat(e.getValue())) {
            return Float.parseFloat(e.getValue());
        }
        throw new InvalidValueException("This value is not a valid LONG value!");
    }
    
    public void setCategory(final String valueName, final String category) throws InvalidValueException {
        if (this.valueExists(valueName)) {
            final ConfigEntry e = this.getAsEntry(valueName);
            e.setCategory(category);
            if (!this.categorys.contains(category)) {
                this.categorys.add(category);
            }
            this.syncConfig();
            return;
        }
        throw new InvalidValueException("This values does not exist! (" + valueName + ")");
    }
    
    public void setDescription(final String valueName, final String description) throws InvalidValueException {
        if (this.valueExists(valueName)) {
            final ConfigEntry e = this.getAsEntry(valueName);
            e.setDescription(description);
            this.syncConfig();
            return;
        }
        throw new InvalidValueException("This values does not exist! (" + valueName + ")");
    }
    
    public boolean valueExists(final String name) {
        return this.values.containsKey(name);
    }
    
    public void clearUnusedValues() {
        final List<String> l = new ArrayList<String>();
        for (final Map.Entry<String, ConfigEntry> m : this.values.entrySet()) {
            if (!this.registeredValues.contains(m.getKey())) {
                l.add(m.getKey());
            }
        }
        for (final String s : l) {
            this.unregisterValue(s);
        }
        this.syncConfig();
    }
    
    public <T> T getOrDefault(final String valueName, final T defaultValue) {
        try {
            if (defaultValue instanceof Integer) {
                return (T)this.getInteger(valueName);
            }
            if (defaultValue instanceof Boolean) {
                return (T)this.getBoolean(valueName);
            }
            if (defaultValue instanceof String) {
                return (T)this.getString(valueName);
            }
            if (defaultValue instanceof Long) {
                return (T)this.getLong(valueName);
            }
            if (defaultValue instanceof Double) {
                return (T)this.getDouble(valueName);
            }
            if (defaultValue instanceof Float) {
                return (T)this.getFloat(valueName);
            }
        }
        catch (final Exception ex) {}
        return defaultValue;
    }
}
