// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.ArrayList;
import java.util.Map;
import java.util.Iterator;
import java.util.List;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.io.IOException;
import java.io.Serializable;

public abstract class GeneratedMessageLite extends AbstractMessageLite implements Serializable
{
    protected GeneratedMessageLite() {
    }
    
    protected GeneratedMessageLite(final Builder builder) {
    }
    
    @Override
    public Parser<? extends MessageLite> getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }
    
    protected boolean parseUnknownField(final CodedInputStream input, final CodedOutputStream unknownFieldsCodedOutput, final ExtensionRegistryLite extensionRegistry, final int tag) throws IOException {
        return input.skipField(tag, unknownFieldsCodedOutput);
    }
    
    protected void makeExtensionsImmutable() {
    }
    
    private static <MessageType extends MessageLite> boolean parseUnknownField(final FieldSet<ExtensionDescriptor> extensions, final MessageType defaultInstance, final CodedInputStream input, final CodedOutputStream unknownFieldsCodedOutput, final ExtensionRegistryLite extensionRegistry, final int tag) throws IOException {
        final int wireType = WireFormat.getTagWireType(tag);
        final int fieldNumber = WireFormat.getTagFieldNumber(tag);
        final GeneratedExtension<MessageType, ?> extension = extensionRegistry.findLiteExtensionByNumber(defaultInstance, fieldNumber);
        boolean unknown = false;
        boolean packed = false;
        if (extension == null) {
            unknown = true;
        }
        else if (wireType == FieldSet.getWireFormatForFieldType(extension.descriptor.getLiteType(), false)) {
            packed = false;
        }
        else if (extension.descriptor.isRepeated && extension.descriptor.type.isPackable() && wireType == FieldSet.getWireFormatForFieldType(extension.descriptor.getLiteType(), true)) {
            packed = true;
        }
        else {
            unknown = true;
        }
        if (unknown) {
            return input.skipField(tag, unknownFieldsCodedOutput);
        }
        if (packed) {
            final int length = input.readRawVarint32();
            final int limit = input.pushLimit(length);
            if (extension.descriptor.getLiteType() == WireFormat.FieldType.ENUM) {
                while (input.getBytesUntilLimit() > 0) {
                    final int rawValue = input.readEnum();
                    final Object value = extension.descriptor.getEnumType().findValueByNumber(rawValue);
                    if (value == null) {
                        return true;
                    }
                    extensions.addRepeatedField(extension.descriptor, extension.singularToFieldSetType(value));
                }
            }
            else {
                while (input.getBytesUntilLimit() > 0) {
                    final Object value2 = FieldSet.readPrimitiveField(input, extension.descriptor.getLiteType(), false);
                    extensions.addRepeatedField(extension.descriptor, value2);
                }
            }
            input.popLimit(limit);
        }
        else {
            Object value3 = null;
            switch (extension.descriptor.getLiteJavaType()) {
                case MESSAGE: {
                    MessageLite.Builder subBuilder = null;
                    if (!extension.descriptor.isRepeated()) {
                        final MessageLite existingValue = (MessageLite)extensions.getField(extension.descriptor);
                        if (existingValue != null) {
                            subBuilder = existingValue.toBuilder();
                        }
                    }
                    if (subBuilder == null) {
                        subBuilder = extension.getMessageDefaultInstance().newBuilderForType();
                    }
                    if (extension.descriptor.getLiteType() == WireFormat.FieldType.GROUP) {
                        input.readGroup(extension.getNumber(), subBuilder, extensionRegistry);
                    }
                    else {
                        input.readMessage(subBuilder, extensionRegistry);
                    }
                    value3 = subBuilder.build();
                    break;
                }
                case ENUM: {
                    final int rawValue2 = input.readEnum();
                    value3 = extension.descriptor.getEnumType().findValueByNumber(rawValue2);
                    if (value3 == null) {
                        unknownFieldsCodedOutput.writeRawVarint32(tag);
                        unknownFieldsCodedOutput.writeUInt32NoTag(rawValue2);
                        return true;
                    }
                    break;
                }
                default: {
                    value3 = FieldSet.readPrimitiveField(input, extension.descriptor.getLiteType(), false);
                    break;
                }
            }
            if (extension.descriptor.isRepeated()) {
                extensions.addRepeatedField(extension.descriptor, extension.singularToFieldSetType(value3));
            }
            else {
                extensions.setField(extension.descriptor, extension.singularToFieldSetType(value3));
            }
        }
        return true;
    }
    
    public static <ContainingType extends MessageLite, Type> GeneratedExtension<ContainingType, Type> newSingularGeneratedExtension(final ContainingType containingTypeDefaultInstance, final Type defaultValue, final MessageLite messageDefaultInstance, final Internal.EnumLiteMap<?> enumTypeMap, final int number, final WireFormat.FieldType type, final Class singularType) {
        return new GeneratedExtension<ContainingType, Type>(containingTypeDefaultInstance, defaultValue, messageDefaultInstance, new ExtensionDescriptor(enumTypeMap, number, type, false, false), singularType);
    }
    
    public static <ContainingType extends MessageLite, Type> GeneratedExtension<ContainingType, Type> newRepeatedGeneratedExtension(final ContainingType containingTypeDefaultInstance, final MessageLite messageDefaultInstance, final Internal.EnumLiteMap<?> enumTypeMap, final int number, final WireFormat.FieldType type, final boolean isPacked, final Class singularType) {
        final Type emptyList = (Type)Collections.emptyList();
        return new GeneratedExtension<ContainingType, Type>(containingTypeDefaultInstance, emptyList, messageDefaultInstance, new ExtensionDescriptor(enumTypeMap, number, type, true, isPacked), singularType);
    }
    
    static Method getMethodOrDie(final Class clazz, final String name, final Class... params) {
        try {
            return clazz.getMethod(name, (Class[])params);
        }
        catch (final NoSuchMethodException e) {
            final String value = String.valueOf(String.valueOf(clazz.getName()));
            final String value2 = String.valueOf(String.valueOf(name));
            throw new RuntimeException(new StringBuilder(45 + value.length() + value2.length()).append("Generated message class \"").append(value).append("\" missing method \"").append(value2).append("\".").toString(), e);
        }
    }
    
    static Object invokeOrDie(final Method method, final Object object, final Object... params) {
        try {
            return method.invoke(object, params);
        }
        catch (final IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        }
        catch (final InvocationTargetException e2) {
            final Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw (RuntimeException)cause;
            }
            if (cause instanceof Error) {
                throw (Error)cause;
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }
    
    public abstract static class Builder<MessageType extends GeneratedMessageLite, BuilderType extends Builder> extends AbstractMessageLite.Builder<BuilderType>
    {
        private ByteString unknownFields;
        
        protected Builder() {
            this.unknownFields = ByteString.EMPTY;
        }
        
        @Override
        public BuilderType clone() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }
        
        public abstract BuilderType mergeFrom(final MessageType p0);
        
        @Override
        public abstract MessageType getDefaultInstanceForType();
        
        public final ByteString getUnknownFields() {
            return this.unknownFields;
        }
        
        public final BuilderType setUnknownFields(final ByteString unknownFields) {
            this.unknownFields = unknownFields;
            return (BuilderType)this;
        }
    }
    
    public abstract static class ExtendableMessage<MessageType extends ExtendableMessage<MessageType>> extends GeneratedMessageLite implements ExtendableMessageOrBuilder<MessageType>
    {
        private final FieldSet<ExtensionDescriptor> extensions;
        
        protected ExtendableMessage() {
            this.extensions = FieldSet.newFieldSet();
        }
        
        protected ExtendableMessage(final ExtendableBuilder<MessageType, ?> builder) {
            this.extensions = ((ExtendableBuilder<ExtendableMessage, ExtendableBuilder>)builder).buildExtensions();
        }
        
        private void verifyExtensionContainingType(final GeneratedExtension<MessageType, ?> extension) {
            if (extension.getContainingTypeDefaultInstance() != this.getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }
        
        public final <Type> boolean hasExtension(final GeneratedExtension<MessageType, Type> extension) {
            this.verifyExtensionContainingType(extension);
            return this.extensions.hasField(extension.descriptor);
        }
        
        public final <Type> int getExtensionCount(final GeneratedExtension<MessageType, List<Type>> extension) {
            this.verifyExtensionContainingType(extension);
            return this.extensions.getRepeatedFieldCount(extension.descriptor);
        }
        
        public final <Type> Type getExtension(final GeneratedExtension<MessageType, Type> extension) {
            this.verifyExtensionContainingType(extension);
            final Object value = this.extensions.getField(extension.descriptor);
            if (value == null) {
                return extension.defaultValue;
            }
            return (Type)extension.fromFieldSetType(value);
        }
        
        public final <Type> Type getExtension(final GeneratedExtension<MessageType, List<Type>> extension, final int index) {
            this.verifyExtensionContainingType(extension);
            return (Type)extension.singularFromFieldSetType(this.extensions.getRepeatedField(extension.descriptor, index));
        }
        
        protected boolean extensionsAreInitialized() {
            return this.extensions.isInitialized();
        }
        
        @Override
        protected boolean parseUnknownField(final CodedInputStream input, final CodedOutputStream unknownFieldsCodedOutput, final ExtensionRegistryLite extensionRegistry, final int tag) throws IOException {
            return parseUnknownField(this.extensions, this.getDefaultInstanceForType(), input, unknownFieldsCodedOutput, extensionRegistry, tag);
        }
        
        @Override
        protected void makeExtensionsImmutable() {
            this.extensions.makeImmutable();
        }
        
        protected ExtensionWriter newExtensionWriter() {
            return new ExtensionWriter(false);
        }
        
        protected int extensionsSerializedSize() {
            return this.extensions.getSerializedSize();
        }
        
        protected class ExtensionWriter
        {
            private final Iterator<Map.Entry<ExtensionDescriptor, Object>> iter;
            private Map.Entry<ExtensionDescriptor, Object> next;
            private final boolean messageSetWireFormat;
            
            private ExtensionWriter(final boolean messageSetWireFormat) {
                this.iter = ExtendableMessage.this.extensions.iterator();
                if (this.iter.hasNext()) {
                    this.next = this.iter.next();
                }
                this.messageSetWireFormat = messageSetWireFormat;
            }
            
            public void writeUntil(final int end, final CodedOutputStream output) throws IOException {
                while (this.next != null && this.next.getKey().getNumber() < end) {
                    final ExtensionDescriptor extension = this.next.getKey();
                    if (this.messageSetWireFormat && extension.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !extension.isRepeated()) {
                        output.writeMessageSetExtension(extension.getNumber(), this.next.getValue());
                    }
                    else {
                        FieldSet.writeField(extension, this.next.getValue(), output);
                    }
                    if (this.iter.hasNext()) {
                        this.next = this.iter.next();
                    }
                    else {
                        this.next = null;
                    }
                }
            }
        }
    }
    
    public abstract static class ExtendableBuilder<MessageType extends ExtendableMessage<MessageType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends Builder<MessageType, BuilderType> implements ExtendableMessageOrBuilder<MessageType>
    {
        private FieldSet<ExtensionDescriptor> extensions;
        private boolean extensionsIsMutable;
        
        protected ExtendableBuilder() {
            this.extensions = FieldSet.emptySet();
        }
        
        private void ensureExtensionsIsMutable() {
            if (!this.extensionsIsMutable) {
                this.extensions = this.extensions.clone();
                this.extensionsIsMutable = true;
            }
        }
        
        private FieldSet<ExtensionDescriptor> buildExtensions() {
            this.extensions.makeImmutable();
            this.extensionsIsMutable = false;
            return this.extensions;
        }
        
        @Override
        public BuilderType clone() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }
        
        protected boolean extensionsAreInitialized() {
            return this.extensions.isInitialized();
        }
        
        protected final void mergeExtensionFields(final MessageType other) {
            this.ensureExtensionsIsMutable();
            this.extensions.mergeFrom(((ExtendableMessage<ExtendableMessage>)other).extensions);
        }
    }
    
    static final class ExtensionDescriptor implements FieldSet.FieldDescriptorLite<ExtensionDescriptor>
    {
        final Internal.EnumLiteMap<?> enumTypeMap;
        final int number;
        final WireFormat.FieldType type;
        final boolean isRepeated;
        final boolean isPacked;
        
        ExtensionDescriptor(final Internal.EnumLiteMap<?> enumTypeMap, final int number, final WireFormat.FieldType type, final boolean isRepeated, final boolean isPacked) {
            this.enumTypeMap = enumTypeMap;
            this.number = number;
            this.type = type;
            this.isRepeated = isRepeated;
            this.isPacked = isPacked;
        }
        
        @Override
        public int getNumber() {
            return this.number;
        }
        
        @Override
        public WireFormat.FieldType getLiteType() {
            return this.type;
        }
        
        @Override
        public WireFormat.JavaType getLiteJavaType() {
            return this.type.getJavaType();
        }
        
        @Override
        public boolean isRepeated() {
            return this.isRepeated;
        }
        
        @Override
        public boolean isPacked() {
            return this.isPacked;
        }
        
        public Internal.EnumLiteMap<?> getEnumType() {
            return this.enumTypeMap;
        }
        
        @Override
        public MessageLite.Builder internalMergeFrom(final MessageLite.Builder to, final MessageLite from) {
            return ((Builder)to).mergeFrom((GeneratedMessageLite)from);
        }
        
        @Override
        public int compareTo(final ExtensionDescriptor other) {
            return this.number - other.number;
        }
    }
    
    public static class GeneratedExtension<ContainingType extends MessageLite, Type>
    {
        final ContainingType containingTypeDefaultInstance;
        final Type defaultValue;
        final MessageLite messageDefaultInstance;
        final ExtensionDescriptor descriptor;
        final Class singularType;
        final Method enumValueOf;
        
        GeneratedExtension(final ContainingType containingTypeDefaultInstance, final Type defaultValue, final MessageLite messageDefaultInstance, final ExtensionDescriptor descriptor, final Class singularType) {
            if (containingTypeDefaultInstance == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (descriptor.getLiteType() == WireFormat.FieldType.MESSAGE && messageDefaultInstance == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.containingTypeDefaultInstance = containingTypeDefaultInstance;
            this.defaultValue = defaultValue;
            this.messageDefaultInstance = messageDefaultInstance;
            this.descriptor = descriptor;
            this.singularType = singularType;
            if (Internal.EnumLite.class.isAssignableFrom(singularType)) {
                this.enumValueOf = GeneratedMessageLite.getMethodOrDie(singularType, "valueOf", Integer.TYPE);
            }
            else {
                this.enumValueOf = null;
            }
        }
        
        public ContainingType getContainingTypeDefaultInstance() {
            return this.containingTypeDefaultInstance;
        }
        
        public int getNumber() {
            return this.descriptor.getNumber();
        }
        
        public MessageLite getMessageDefaultInstance() {
            return this.messageDefaultInstance;
        }
        
        Object fromFieldSetType(final Object value) {
            if (!this.descriptor.isRepeated()) {
                return this.singularFromFieldSetType(value);
            }
            if (this.descriptor.getLiteJavaType() == WireFormat.JavaType.ENUM) {
                final List result = new ArrayList();
                for (final Object element : (List)value) {
                    result.add(this.singularFromFieldSetType(element));
                }
                return result;
            }
            return value;
        }
        
        Object singularFromFieldSetType(final Object value) {
            if (this.descriptor.getLiteJavaType() == WireFormat.JavaType.ENUM) {
                return GeneratedMessageLite.invokeOrDie(this.enumValueOf, null, value);
            }
            return value;
        }
        
        Object singularToFieldSetType(final Object value) {
            if (this.descriptor.getLiteJavaType() == WireFormat.JavaType.ENUM) {
                return ((Internal.EnumLite)value).getNumber();
            }
            return value;
        }
    }
    
    public interface ExtendableMessageOrBuilder<MessageType extends ExtendableMessage> extends MessageLiteOrBuilder
    {
    }
}
