// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.configuration;

import java.util.Iterator;
import java.util.Collection;
import java.util.LinkedList;
import codechicken.lib.data.MCDataOutput;
import codechicken.lib.data.MCDataInput;
import codechicken.lib.util.ThrowingBiConsumer;
import java.util.function.Consumer;
import java.util.List;
import javax.annotation.Nullable;

public interface IConfigTag<E extends IConfigTag> extends IConfigValue<E>, ISerializableConfigTag<E>
{
    boolean hasParent();
    
    @Nullable
    E getParent();
    
    boolean isCategory();
    
    boolean isValue();
    
    String getName();
    
    String getUnlocalizedName();
    
    boolean isDirty();
    
    E markDirty();
    
    void clear();
    
    boolean hasTag(final String p0);
    
    E getTag(final String p0);
    
    @Nullable
    E getTagIfPresent(final String p0);
    
    E deleteTag(final String p0);
    
    List<String> getChildNames();
    
    void walkTags(final Consumer<E> p0);
    
    E resetToDefault();
    
    String getTagVersion();
    
    E setTagVersion(final String p0);
    
    TagType getTagType();
    
    E setComment(final String p0);
    
    E setComment(final String... p0);
    
    E setComment(final List<String> p0);
    
    default void save() {
        if (this.hasParent()) {
            this.getParent().save();
        }
    }
    
    E setSyncToClient();
    
    E setSyncCallback(final ThrowingBiConsumer<E, SyncType, SyncException> p0);
    
    boolean requiresSync();
    
    default void runSync() {
        try {
            this.runSync(SyncType.MANUAL);
        }
        catch (final SyncException e) {
            throw new RuntimeException("Sync exception caught on manual sync.", e);
        }
    }
    
    void runSync(final SyncType p0) throws SyncException;
    
    Object getRawValue();
    
    public enum TagType
    {
        BOOLEAN {
            @Override
            public char getChar() {
                return 'B';
            }
            
            @Override
            public Object copy(final Object value) {
                return value;
            }
            
            @Override
            public Object read(final MCDataInput in, final TagType listType) {
                return in.readBoolean();
            }
            
            @Override
            public void write(final MCDataOutput out, final TagType listType, final Object value) {
                out.writeBoolean((boolean)value);
            }
        }, 
        STRING {
            @Override
            public char getChar() {
                return 'S';
            }
            
            @Override
            public Object copy(final Object value) {
                return value;
            }
            
            @Override
            public Object read(final MCDataInput in, final TagType listType) {
                return in.readString();
            }
            
            @Override
            public void write(final MCDataOutput out, final TagType listType, final Object value) {
                out.writeString((String)value);
            }
        }, 
        INT {
            @Override
            public char getChar() {
                return 'I';
            }
            
            @Override
            public Object copy(final Object value) {
                return value;
            }
            
            @Override
            public Object read(final MCDataInput in, final TagType listType) {
                return in.readVarInt();
            }
            
            @Override
            public void write(final MCDataOutput out, final TagType listType, final Object value) {
                out.writeVarInt((int)value);
            }
        }, 
        HEX {
            @Override
            public char getChar() {
                return 'H';
            }
            
            @Override
            protected String processLine(final Object obj) {
                final Integer hex = (Integer)obj;
                return "0x" + Long.toString((long)hex << 32 >>> 32, 16).toUpperCase();
            }
            
            @Override
            public Object read(final MCDataInput in, final TagType listType) {
                return IConfigTag$TagType$4.INT.read(in, listType);
            }
            
            @Override
            public void write(final MCDataOutput out, final TagType listType, final Object value) {
                IConfigTag$TagType$4.INT.write(out, listType, value);
            }
            
            @Override
            public Object copy(final Object value) {
                return value;
            }
        }, 
        DOUBLE {
            @Override
            public char getChar() {
                return 'D';
            }
            
            @Override
            public Object copy(final Object value) {
                return value;
            }
            
            @Override
            public Object read(final MCDataInput in, final TagType listType) {
                return in.readDouble();
            }
            
            @Override
            public void write(final MCDataOutput out, final TagType listType, final Object value) {
                out.writeDouble((double)value);
            }
        }, 
        LIST {
            @Override
            public char getChar() {
                return '#';
            }
            
            @Override
            public Object copy(final Object value) {
                return new LinkedList((Collection<?>)value);
            }
            
            @Override
            public Object read(final MCDataInput in, final TagType listType) {
                final List list = new LinkedList();
                for (int num = in.readVarInt(), i = 0; i < num; ++i) {
                    list.add(listType.read(in, listType));
                }
                return list;
            }
            
            @Override
            public void write(final MCDataOutput out, final TagType listType, final Object value) {
                final List list = (List)value;
                out.writeVarInt(list.size());
                for (final Object o : list) {
                    listType.write(out, listType, o);
                }
            }
        };
        
        public abstract char getChar();
        
        public abstract Object copy(final Object p0);
        
        protected String processLine(final Object obj) {
            return obj.toString();
        }
        
        public static TagType fromChar(final char c) {
            switch (c) {
                case 'B': {
                    return TagType.BOOLEAN;
                }
                case 'S': {
                    return TagType.STRING;
                }
                case 'I': {
                    return TagType.INT;
                }
                case 'D': {
                    return TagType.DOUBLE;
                }
                case 'H': {
                    return TagType.HEX;
                }
                default: {
                    return null;
                }
            }
        }
        
        public abstract Object read(final MCDataInput p0, final TagType p1);
        
        public abstract void write(final MCDataOutput p0, final TagType p1, final Object p2);
    }
    
    public enum SyncType
    {
        MANUAL, 
        CONNECT, 
        DISCONNECT;
    }
    
    public static class SyncException extends Exception
    {
        public SyncException(final String reason) {
            super(reason);
        }
    }
}
