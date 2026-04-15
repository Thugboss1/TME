// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.configuration;

import com.google.common.collect.Sets;
import codechicken.lib.data.MCDataOutput;
import codechicken.lib.data.MCDataInput;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.Collection;
import java.util.ArrayList;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.io.PrintWriter;
import com.google.common.collect.Iterables;
import com.google.common.base.Joiner;
import java.util.Locale;
import java.io.IOException;
import java.util.regex.Matcher;
import java.io.EOFException;
import java.io.BufferedReader;
import java.util.LinkedList;
import java.util.LinkedHashMap;
import codechicken.lib.util.ThrowingBiConsumer;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

public class ConfigTag implements IConfigTag<ConfigTag>
{
    private static Pattern QUOTE_PATTERN;
    private static Pattern STRING_MATCHER;
    private static final Set<String> validTrue;
    private static final Set<String> validFalse;
    protected String name;
    protected String version;
    protected Map<String, ConfigTag> children;
    protected ConfigTag parent;
    protected boolean dirty;
    protected List<String> comment;
    private TagType type;
    protected TagType listType;
    protected Object value;
    protected Object defaultValue;
    protected boolean syncToClient;
    protected ThrowingBiConsumer<ConfigTag, SyncType, SyncException> syncCallback;
    
    protected ConfigTag(final String name, final ConfigTag parent) {
        this.name = name;
        this.parent = parent;
        this.children = new LinkedHashMap<String, ConfigTag>();
        this.comment = new LinkedList<String>();
    }
    
    protected void parseTag(final ConfigFile.ConfigReader reader) throws IOException {
        while (true) {
            final String line = readLine(reader);
            if (line == null) {
                break;
            }
            if (line.isEmpty() || line.startsWith("//")) {
                continue;
            }
            if (line.startsWith("#")) {
                continue;
            }
            if (line.startsWith("}")) {
                break;
            }
            if (line.startsWith("~")) {
                this.version = line.substring(1);
            }
            else if (line.startsWith("\"") && line.endsWith("{")) {
                final Matcher matcher = ConfigTag.QUOTE_PATTERN.matcher(line);
                if (!matcher.find()) {
                    throw new ConfigParseException("Malformed line! @%s, %s", new Object[] { reader.getCurrLine(), line });
                }
                final String name = matcher.group();
                final ConfigTag tag = this.getTag(name);
                tag.parseTag(reader);
            }
            else {
                final boolean isList = line.endsWith("<");
                final char first = line.charAt(0);
                final TagType type = TagType.fromChar(first);
                if (type == null) {
                    throw new ConfigParseException("Invalid value type %s, @Line:%s, %s", new Object[] { first, reader.getCurrLine(), line });
                }
                final Matcher matcher2 = ((type != TagType.STRING || isList) ? ConfigTag.QUOTE_PATTERN : ConfigTag.STRING_MATCHER).matcher(line);
                if (!matcher2.find()) {
                    throw new ConfigParseException("Malformed line! @%s, %s", new Object[] { reader.getCurrLine(), line });
                }
                final String name2 = matcher2.group(1);
                final ConfigTag tag2 = this.getTag(name2);
                if (!isList) {
                    String value;
                    if (type == TagType.STRING) {
                        value = matcher2.group(3);
                    }
                    else {
                        final int equals = line.indexOf(61);
                        value = line.substring(equals + 1);
                    }
                    switch (type) {
                        case BOOLEAN: {
                            tag2.setBoolean(parseBoolean(value, reader.getCurrLine()));
                            continue;
                        }
                        case STRING: {
                            tag2.setString(value);
                            continue;
                        }
                        case INT: {
                            tag2.setInt(Integer.parseInt(value));
                            continue;
                        }
                        case HEX: {
                            tag2.setHex((int)Long.parseLong(value.replace("0x", ""), 16));
                            continue;
                        }
                        case DOUBLE: {
                            tag2.setDouble(Double.parseDouble(value));
                            continue;
                        }
                    }
                }
                final List list = new LinkedList();
                while (true) {
                    final String listLine = readLine(reader);
                    if (listLine == null) {
                        throw new EOFException("End of line reached whilst parsing list?");
                    }
                    if (listLine.isEmpty() || line.startsWith("//")) {
                        continue;
                    }
                    if (line.startsWith("#")) {
                        continue;
                    }
                    if (listLine.startsWith(">")) {
                        switch (type) {
                            case BOOLEAN: {
                                tag2.setBooleanList((List<Boolean>)list);
                                break;
                            }
                            case STRING: {
                                tag2.setStringList((List<String>)list);
                                break;
                            }
                            case INT: {
                                tag2.setIntList((List<Integer>)list);
                                break;
                            }
                            case HEX: {
                                tag2.setHexList((List<Integer>)list);
                                break;
                            }
                            case DOUBLE: {
                                tag2.setDoubleList((List<Double>)list);
                                break;
                            }
                        }
                        break;
                    }
                    switch (type) {
                        case BOOLEAN: {
                            list.add(parseBoolean(listLine, reader.getCurrLine()));
                            continue;
                        }
                        case STRING: {
                            list.add(listLine);
                            continue;
                        }
                        case INT: {
                            list.add(Integer.parseInt(listLine));
                            continue;
                        }
                        case HEX: {
                            list.add((int)Long.parseLong(listLine.replace("0x", ""), 16));
                            continue;
                        }
                        case DOUBLE: {
                            list.add(Double.parseDouble(listLine));
                            continue;
                        }
                        default: {
                            throw new ConfigParseException("Invalid type state at list parsing?? %s", new Object[] { line });
                        }
                    }
                }
            }
        }
    }
    
    private static boolean parseBoolean(final String value, final int line) throws IOException {
        Boolean bool = null;
        if (ConfigTag.validTrue.contains(value.toLowerCase(Locale.US))) {
            bool = true;
        }
        else if (ConfigTag.validFalse.contains(value.toLowerCase(Locale.US))) {
            bool = false;
        }
        if (bool == null) {
            throw new ConfigParseException("Invalid Boolean qualifier! %s on line: %s, supported: %s", new Object[] { value, line, Joiner.on(", ").join(Iterables.concat((Iterable)ConfigTag.validTrue, (Iterable)ConfigTag.validFalse)) });
        }
        return bool;
    }
    
    protected static String readLine(final BufferedReader reader) throws IOException {
        final String line = reader.readLine();
        return (line == null) ? null : line.replace("\t", "");
    }
    
    protected void writeTag(final PrintWriter writer, final int depth) {
        if (this.isCategory()) {
            if (this.version != null) {
                this.writeLine(writer, depth, "~%s", this.version);
                writer.println();
            }
            final Iterator<Map.Entry<String, ConfigTag>> iterator = this.children.entrySet().iterator();
            while (iterator.hasNext()) {
                final Map.Entry<String, ConfigTag> entry = iterator.next();
                int inc = 0;
                for (final String comment : entry.getValue().comment) {
                    this.writeLine(writer, depth, "#" + comment, new Object[0]);
                }
                if (entry.getValue().isCategory()) {
                    this.writeLine(writer, depth, "\"%s\" {", entry.getKey());
                    ++inc;
                }
                entry.getValue().writeTag(writer, depth + inc);
                if (entry.getValue().isCategory()) {
                    this.writeLine(writer, depth, "}", new Object[0]);
                }
                if (iterator.hasNext()) {
                    writer.println();
                }
            }
        }
        else {
            if (!this.isValue()) {
                throw new IllegalStateException("Somehow a tag is not a category or a value..");
            }
            switch (this.type) {
                case STRING: {
                    this.writeLine(writer, depth, "%s:\"%s\"=\"%s\"", this.type.getChar(), this.name, this.value);
                    break;
                }
                case BOOLEAN:
                case INT:
                case HEX:
                case DOUBLE: {
                    this.writeLine(writer, depth, "%s:\"%s\"=%s", this.type.getChar(), this.name, this.type.processLine(this.value));
                    break;
                }
                case LIST: {
                    this.writeLine(writer, depth, "%s:\"%s\" <", this.listType.getChar(), this.name);
                    for (final Object object : (List)this.value) {
                        this.writeLine(writer, depth + 1, "%s", this.listType.processLine(object));
                    }
                    this.writeLine(writer, depth, ">", new Object[0]);
                    break;
                }
            }
        }
    }
    
    protected void writeLine(final PrintWriter writer, final int tabs, final String line, final Object... data) {
        for (int i = 0; i < tabs; ++i) {
            writer.print('\t');
        }
        writer.println(String.format(line, data));
    }
    
    @Override
    public boolean hasParent() {
        return this.parent != null;
    }
    
    @Nullable
    @Override
    public ConfigTag getParent() {
        return this.parent;
    }
    
    @Override
    public boolean isCategory() {
        return this.value == null || !this.children.isEmpty();
    }
    
    @Override
    public boolean isValue() {
        return this.children.isEmpty() && this.value != null;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public String getUnlocalizedName() {
        final List<String> list = new ArrayList<String>();
        ConfigTag parent = this;
        while ((parent = parent.getParent()) != null) {
            list.add(parent.getName());
        }
        final StringBuilder s = new StringBuilder();
        for (int i = list.size() - 1; i >= 0; --i) {
            s.append(list.get(i)).append(".");
        }
        s.append(this.getName());
        return s.toString();
    }
    
    @Override
    public boolean isDirty() {
        return this.dirty || (this.hasParent() && this.parent.isDirty());
    }
    
    @Override
    public ConfigTag markDirty() {
        this.dirty = true;
        if (this.hasParent()) {
            this.parent.markDirty();
        }
        return this;
    }
    
    @Override
    public void clear() {
        if (this.isCategory()) {
            this.children.clear();
            this.markDirty();
        }
    }
    
    protected void onSave() {
        this.dirty = false;
        this.children.values().forEach(ConfigTag::onSave);
    }
    
    @Override
    public boolean hasTag(final String name) {
        return this.value == null && this.children.containsKey(name);
    }
    
    @Override
    public ConfigTag getTag(final String name) {
        this.addTagCheck();
        return this.children.computeIfAbsent(name, s -> new ConfigTag(s, this));
    }
    
    @Nullable
    @Override
    public ConfigTag getTagIfPresent(final String name) {
        this.addTagCheck();
        return this.children.get(name);
    }
    
    @Override
    public ConfigTag deleteTag(final String name) {
        if (this.isCategory()) {
            this.children.remove(name);
        }
        return this;
    }
    
    @Override
    public List<String> getChildNames() {
        return new LinkedList<String>(this.children.keySet());
    }
    
    @Override
    public void walkTags(final Consumer<ConfigTag> consumer) {
        if (!this.isCategory()) {
            throw new UnsupportedOperationException("Unable to walk a value.");
        }
        for (final ConfigTag tag : this.children.values()) {
            consumer.accept(tag);
            if (tag.isCategory()) {
                tag.walkTags(consumer);
            }
        }
    }
    
    @Override
    public ConfigTag resetToDefault() {
        if (this.isCategory()) {
            this.children.values().forEach(ConfigTag::resetToDefault);
        }
        else {
            this.value = this.defaultValue;
        }
        return this;
    }
    
    @Override
    public String getTagVersion() {
        return this.version;
    }
    
    @Override
    public ConfigTag setTagVersion(final String version) {
        this.version = version;
        return this;
    }
    
    @Override
    public TagType getTagType() {
        return this.type;
    }
    
    @Override
    public Object getRawValue() {
        return this.value;
    }
    
    @Override
    public ConfigTag setComment(final String comment) {
        (this.comment = new LinkedList<String>()).add(comment);
        this.markDirty();
        return this;
    }
    
    @Override
    public ConfigTag setComment(final String... lines) {
        return this.setComment(Arrays.asList(lines));
    }
    
    @Override
    public ConfigTag setComment(final List<String> lines) {
        this.comment = new LinkedList<String>(lines);
        this.markDirty();
        return this;
    }
    
    @Override
    public boolean getBoolean() {
        if (this.value == null) {
            throw new IllegalStateException("Tag in a weird state, value is null, did you set a default?");
        }
        if (this.type != TagType.BOOLEAN) {
            throw new UnsupportedOperationException("ConfigTag is not of a Boolean type, Actual: " + this.type);
        }
        if (!(this.value instanceof Boolean)) {
            throw new IllegalStateException(String.format("Tag appears to be in an invalid state.. Requested: %s, Current %s.", this.type, this.value.getClass()));
        }
        return (boolean)this.value;
    }
    
    @Override
    public String getString() {
        if (this.value == null) {
            throw new IllegalStateException("Tag in a weird state, value is null, did you set a default?");
        }
        if (this.type != TagType.STRING) {
            throw new UnsupportedOperationException("ConfigTag is not of a String type, Actual: " + this.type);
        }
        if (!(this.value instanceof String)) {
            throw new IllegalStateException(String.format("Tag appears to be in an invalid state.. Requested: %s, Current %s.", this.type, this.value.getClass()));
        }
        return (String)this.value;
    }
    
    @Override
    public int getInt() {
        if (this.value == null) {
            throw new IllegalStateException("Tag in a weird state, value is null, did you set a default?");
        }
        if (this.type != TagType.INT) {
            throw new UnsupportedOperationException("ConfigTag is not of a Integer type, Actual: " + this.type);
        }
        if (!(this.value instanceof Integer)) {
            throw new IllegalStateException(String.format("Tag appears to be in an invalid state.. Requested: %s, Current %s.", this.type, this.value.getClass()));
        }
        return (int)this.value;
    }
    
    @Override
    public int getHex() {
        if (this.value == null) {
            throw new IllegalStateException("Tag in a weird state, value is null, did you set a default?");
        }
        if (this.type != TagType.HEX) {
            throw new UnsupportedOperationException("ConfigTag is not of a Hex type, Actual: " + this.type);
        }
        if (!(this.value instanceof Integer)) {
            throw new IllegalStateException(String.format("Tag appears to be in an invalid state.. Requested: %s, Current %s.", this.type, this.value.getClass()));
        }
        return (int)this.value;
    }
    
    @Override
    public double getDouble() {
        if (this.value == null) {
            throw new IllegalStateException("Tag in a weird state, value is null, did you set a default?");
        }
        if (this.type != TagType.DOUBLE) {
            throw new UnsupportedOperationException("ConfigTag is not of a Double type, Actual: " + this.type);
        }
        if (!(this.value instanceof Double)) {
            throw new IllegalStateException(String.format("Tag appears to be in an invalid state.. Requested: %s, Current %s.", this.type, this.value.getClass()));
        }
        return (int)this.value;
    }
    
    @Override
    public ConfigTag setDefaultBoolean(final boolean value) {
        this.setDefaultCheck();
        this.defaultValue = value;
        if (this.value == null) {
            this.setBoolean(value);
        }
        return this;
    }
    
    @Override
    public ConfigTag setDefaultString(final String value) {
        this.setDefaultCheck();
        this.defaultValue = value;
        if (this.value == null) {
            this.setString(value);
        }
        return this;
    }
    
    @Override
    public ConfigTag setDefaultInt(final int value) {
        this.setDefaultCheck();
        this.defaultValue = value;
        if (this.value == null) {
            this.setInt(value);
        }
        return this;
    }
    
    @Override
    public ConfigTag setDefaultHex(final int value) {
        this.setDefaultCheck();
        this.defaultValue = value;
        if (this.value == null) {
            this.setHex(value);
        }
        return this;
    }
    
    @Override
    public ConfigTag setDefaultDouble(final double value) {
        this.setDefaultCheck();
        this.defaultValue = value;
        if (this.value == null) {
            this.setDouble(value);
        }
        return this;
    }
    
    @Override
    public ConfigTag setBoolean(final boolean value) {
        this.setValueCheck();
        this.type = TagType.BOOLEAN;
        this.value = value;
        this.markDirty();
        return this;
    }
    
    @Override
    public ConfigTag setString(final String value) {
        this.setValueCheck();
        this.type = TagType.STRING;
        this.value = value;
        this.markDirty();
        return this;
    }
    
    @Override
    public ConfigTag setInt(final int value) {
        this.setValueCheck();
        this.type = TagType.INT;
        this.value = value;
        this.markDirty();
        return this;
    }
    
    @Override
    public ConfigTag setHex(final int value) {
        this.setValueCheck();
        this.value = value;
        this.type = TagType.HEX;
        this.markDirty();
        return this;
    }
    
    @Override
    public ConfigTag setDouble(final double value) {
        this.setValueCheck();
        this.type = TagType.DOUBLE;
        this.value = value;
        this.markDirty();
        return this;
    }
    
    @Override
    public List<Boolean> getBooleanList() {
        if (this.value == null) {
            throw new IllegalStateException("Tag in a weird state, value is null, did you set a default?");
        }
        if (this.type != TagType.LIST) {
            throw new UnsupportedOperationException("ConfigTag is not of a List type, Actual: " + this.type);
        }
        if (this.listType != TagType.BOOLEAN) {
            throw new UnsupportedOperationException("List is not of a Boolean type, Actual: " + this.type);
        }
        if (!(this.value instanceof List)) {
            throw new IllegalStateException(String.format("Tag appears to be in an invalid state.. Requested: %s, Current %s.", this.type, this.value.getClass()));
        }
        return (List)this.value;
    }
    
    @Override
    public List<String> getStringList() {
        if (this.value == null) {
            throw new IllegalStateException("Tag in a weird state, value is null, did you set a default?");
        }
        if (this.type != TagType.LIST) {
            throw new UnsupportedOperationException("ConfigTag is not of a List type, Actual: " + this.type);
        }
        if (this.listType != TagType.STRING) {
            throw new UnsupportedOperationException("List is not of a String type, Actual: " + this.type);
        }
        if (!(this.value instanceof List)) {
            throw new IllegalStateException(String.format("Tag appears to be in an invalid state.. Requested: %s, Current %s.", this.type, this.value.getClass()));
        }
        return (List)this.value;
    }
    
    @Override
    public List<Integer> getIntList() {
        if (this.value == null) {
            throw new IllegalStateException("Tag in a weird state, value is null, did you set a default?");
        }
        if (this.type != TagType.LIST) {
            throw new UnsupportedOperationException("ConfigTag is not of a List type, Actual: " + this.type);
        }
        if (this.listType != TagType.INT) {
            throw new UnsupportedOperationException("List is not of a Integer type, Actual: " + this.type);
        }
        if (!(this.value instanceof List)) {
            throw new IllegalStateException(String.format("Tag appears to be in an invalid state.. Requested: %s, Current %s.", this.type, this.value.getClass()));
        }
        return (List)this.value;
    }
    
    @Override
    public List<Integer> getHexList() {
        if (this.value == null) {
            throw new IllegalStateException("Tag in a weird state, value is null, did you set a default?");
        }
        if (this.type != TagType.LIST) {
            throw new UnsupportedOperationException("ConfigTag is not of a List type, Actual: " + this.type);
        }
        if (this.listType != TagType.HEX) {
            throw new UnsupportedOperationException("List is not of a Hex type, Actual: " + this.type);
        }
        if (!(this.value instanceof List)) {
            throw new IllegalStateException(String.format("Tag appears to be in an invalid state.. Requested: %s, Current %s.", this.type, this.value.getClass()));
        }
        return (List)this.value;
    }
    
    @Override
    public List<Double> getDoubleList() {
        if (this.value == null) {
            throw new IllegalStateException("Tag in a weird state, value is null, did you set a default?");
        }
        if (this.type != TagType.LIST) {
            throw new UnsupportedOperationException("ConfigTag is not of a List type, Actual: " + this.type);
        }
        if (this.listType != TagType.DOUBLE) {
            throw new UnsupportedOperationException("List is not of a Double type, Actual: " + this.type);
        }
        if (!(this.value instanceof List)) {
            throw new IllegalStateException(String.format("Tag appears to be in an invalid state.. Requested: %s, Current %s.", this.type, this.value.getClass()));
        }
        return (List)this.value;
    }
    
    @Override
    public ConfigTag setDefaultBooleanList(final List<Boolean> value) {
        this.setDefaultCheck();
        this.defaultValue = value;
        if (this.value == null) {
            this.setBooleanList(value);
        }
        return this;
    }
    
    @Override
    public ConfigTag setDefaultStringList(final List<String> value) {
        this.setDefaultCheck();
        this.defaultValue = value;
        if (this.value == null) {
            this.setStringList(value);
        }
        return this;
    }
    
    @Override
    public ConfigTag setDefaultIntList(final List<Integer> value) {
        this.setDefaultCheck();
        this.defaultValue = value;
        if (this.value == null) {
            this.setIntList(value);
        }
        return this;
    }
    
    @Override
    public ConfigTag setDefaultHexList(final List<Integer> value) {
        this.setDefaultCheck();
        this.defaultValue = value;
        if (this.value == null) {
            this.setHexList(value);
        }
        return this;
    }
    
    @Override
    public ConfigTag setDefaultDoubleList(final List<Double> value) {
        this.setDefaultCheck();
        this.defaultValue = value;
        if (this.value == null) {
            this.setDoubleList(value);
        }
        return this;
    }
    
    protected void setList(final List<?> value) {
        this.setValueCheck();
        this.type = TagType.LIST;
        this.value = value;
        this.markDirty();
    }
    
    @Override
    public ConfigTag setBooleanList(final List<Boolean> value) {
        this.setList(value);
        this.listType = TagType.BOOLEAN;
        return this;
    }
    
    @Override
    public ConfigTag setStringList(final List<String> value) {
        this.setList(value);
        this.listType = TagType.STRING;
        return this;
    }
    
    @Override
    public ConfigTag setIntList(final List<Integer> value) {
        this.setList(value);
        this.listType = TagType.INT;
        return this;
    }
    
    @Override
    public ConfigTag setHexList(final List<Integer> value) {
        this.setList(value);
        this.listType = TagType.HEX;
        return this;
    }
    
    @Override
    public ConfigTag setDoubleList(final List<Double> value) {
        this.setList(value);
        this.listType = TagType.DOUBLE;
        return this;
    }
    
    @Override
    public ConfigTag copy() {
        return this.copy((ConfigTag)null);
    }
    
    @Override
    public ConfigTag copy(final ConfigTag parent) {
        final ConfigTag copy = new ConfigTag(this.name, parent);
        copy.version = this.version;
        copy.comment = new LinkedList<String>(this.comment);
        if (this.isCategory()) {
            for (final Map.Entry<String, ConfigTag> entry : this.children.entrySet()) {
                copy.children.put(entry.getKey(), entry.getValue().copy(copy));
            }
        }
        else {
            copy.type = this.type;
            copy.listType = this.listType;
            copy.value = this.type.copy(this.value);
            if (this.defaultValue != null) {
                copy.defaultValue = this.type.copy(this.defaultValue);
            }
        }
        copy.syncToClient = this.syncToClient;
        copy.syncCallback = this.syncCallback;
        return copy;
    }
    
    @Override
    public ConfigTag copyFrom(final ConfigTag other) {
        if (this.isCategory()) {
            for (final Map.Entry<String, ConfigTag> entry : this.children.entrySet()) {
                final ConfigTag otherTag = other.getTagIfPresent((String)entry.getKey());
                if (otherTag == null) {
                    throw new IllegalArgumentException("copyFrom called with a tag that does not have the same children. Missing: " + entry.getKey());
                }
                entry.getValue().copyFrom(otherTag);
            }
        }
        else {
            this.value = this.type.copy(other.value);
        }
        return this;
    }
    
    @Override
    public ConfigTag setSyncToClient() {
        this.children.values().forEach(IConfigTag::setSyncToClient);
        this.syncToClient = true;
        return this;
    }
    
    @Override
    public ConfigTag setSyncCallback(final ThrowingBiConsumer<ConfigTag, SyncType, SyncException> consumer) {
        this.syncCallback = consumer;
        return this;
    }
    
    @Override
    public boolean requiresSync() {
        for (final ConfigTag tag : this.children.values()) {
            if (tag.requiresSync()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void runSync(final SyncType type) throws SyncException {
        if (this.syncCallback != null) {
            this.syncCallback.accept(this, type);
        }
        for (final ConfigTag tag : this.children.values()) {
            tag.runSync(type);
        }
    }
    
    @Override
    public void read(final MCDataInput in) {
        if (this.isCategory()) {
            for (int numChildren = in.readVarInt(), i = 0; i < numChildren; ++i) {
                final String name = in.readString();
                final ConfigTag found = this.children.get(name);
                if (found == null) {
                    throw new IllegalArgumentException("read called with data that does not align to this tag, Missing: " + name);
                }
                found.read(in);
            }
        }
        else {
            this.value = this.type.read(in, this.listType);
        }
    }
    
    @Override
    public void write(final MCDataOutput out) {
        if (this.isCategory()) {
            out.writeVarInt(this.children.size());
            for (final Map.Entry<String, ConfigTag> entry : this.children.entrySet()) {
                out.writeString(entry.getKey());
                entry.getValue().write(out);
            }
        }
        else {
            this.type.write(out, this.listType, this.value);
        }
    }
    
    protected void addTagCheck() {
        if (this.value != null) {
            throw new UnsupportedOperationException("Unable to get a child tag for a tag that has a value.");
        }
    }
    
    protected void setValueCheck() {
        if (!this.children.isEmpty()) {
            throw new UnsupportedOperationException("Unable to set the value for a tag that has children.");
        }
    }
    
    protected void setDefaultCheck() {
        if (this.defaultValue != null) {
            throw new IllegalStateException("Unable to set the default value of a tag that already has a default value.");
        }
    }
    
    public TagType getType() {
        return this.type;
    }
    
    public TagType getListType() {
        return this.listType;
    }
    
    static {
        ConfigTag.QUOTE_PATTERN = Pattern.compile("(?<=\")(.*)(?=\")");
        ConfigTag.STRING_MATCHER = Pattern.compile("(?<=.:\")(.*)(\"=\")(.*)(?=\")");
        validTrue = Sets.newHashSet((Object[])new String[] { "true", "yes", "1" });
        validFalse = Sets.newHashSet((Object[])new String[] { "false", "no", "0" });
    }
}
