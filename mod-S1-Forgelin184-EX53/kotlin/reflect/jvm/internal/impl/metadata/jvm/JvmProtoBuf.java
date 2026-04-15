// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.jvm;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractParser;
import java.io.InputStream;
import java.util.Collections;
import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import java.util.ArrayList;
import java.io.OutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.WireFormat;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

public final class JvmProtoBuf
{
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Constructor, JvmMethodSignature> constructorSignature;
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Function, JvmMethodSignature> methodSignature;
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Function, Integer> lambdaClassOriginName;
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, JvmPropertySignature> propertySignature;
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, Integer> flags;
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Type, List<ProtoBuf.Annotation>> typeAnnotation;
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Type, Boolean> isRaw;
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.TypeParameter, List<ProtoBuf.Annotation>> typeParameterAnnotation;
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, Integer> classModuleName;
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, List<ProtoBuf.Property>> classLocalVariable;
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, Integer> anonymousObjectOriginName;
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Package, Integer> packageModuleName;
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Package, List<ProtoBuf.Property>> packageLocalVariable;
    
    public static void registerAllExtensions(final ExtensionRegistryLite registry) {
        registry.add(JvmProtoBuf.constructorSignature);
        registry.add(JvmProtoBuf.methodSignature);
        registry.add(JvmProtoBuf.lambdaClassOriginName);
        registry.add(JvmProtoBuf.propertySignature);
        registry.add(JvmProtoBuf.flags);
        registry.add(JvmProtoBuf.typeAnnotation);
        registry.add(JvmProtoBuf.isRaw);
        registry.add(JvmProtoBuf.typeParameterAnnotation);
        registry.add(JvmProtoBuf.classModuleName);
        registry.add(JvmProtoBuf.classLocalVariable);
        registry.add(JvmProtoBuf.anonymousObjectOriginName);
        registry.add(JvmProtoBuf.packageModuleName);
        registry.add(JvmProtoBuf.packageLocalVariable);
    }
    
    static {
        constructorSignature = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Constructor.getDefaultInstance(), JvmMethodSignature.getDefaultInstance(), JvmMethodSignature.getDefaultInstance(), null, 100, WireFormat.FieldType.MESSAGE, JvmMethodSignature.class);
        methodSignature = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Function.getDefaultInstance(), JvmMethodSignature.getDefaultInstance(), JvmMethodSignature.getDefaultInstance(), null, 100, WireFormat.FieldType.MESSAGE, JvmMethodSignature.class);
        lambdaClassOriginName = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Function.getDefaultInstance(), 0, null, null, 101, WireFormat.FieldType.INT32, Integer.class);
        propertySignature = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Property.getDefaultInstance(), JvmPropertySignature.getDefaultInstance(), JvmPropertySignature.getDefaultInstance(), null, 100, WireFormat.FieldType.MESSAGE, JvmPropertySignature.class);
        flags = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Property.getDefaultInstance(), 0, null, null, 101, WireFormat.FieldType.INT32, Integer.class);
        typeAnnotation = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf.Type.getDefaultInstance(), ProtoBuf.Annotation.getDefaultInstance(), null, 100, WireFormat.FieldType.MESSAGE, false, ProtoBuf.Annotation.class);
        isRaw = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Type.getDefaultInstance(), false, null, null, 101, WireFormat.FieldType.BOOL, Boolean.class);
        typeParameterAnnotation = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf.TypeParameter.getDefaultInstance(), ProtoBuf.Annotation.getDefaultInstance(), null, 100, WireFormat.FieldType.MESSAGE, false, ProtoBuf.Annotation.class);
        classModuleName = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Class.getDefaultInstance(), 0, null, null, 101, WireFormat.FieldType.INT32, Integer.class);
        classLocalVariable = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf.Class.getDefaultInstance(), ProtoBuf.Property.getDefaultInstance(), null, 102, WireFormat.FieldType.MESSAGE, false, ProtoBuf.Property.class);
        anonymousObjectOriginName = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Class.getDefaultInstance(), 0, null, null, 103, WireFormat.FieldType.INT32, Integer.class);
        packageModuleName = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Package.getDefaultInstance(), 0, null, null, 101, WireFormat.FieldType.INT32, Integer.class);
        packageLocalVariable = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf.Package.getDefaultInstance(), ProtoBuf.Property.getDefaultInstance(), null, 102, WireFormat.FieldType.MESSAGE, false, ProtoBuf.Property.class);
    }
    
    public static final class StringTableTypes extends GeneratedMessageLite implements JvmProtoBuf$StringTableTypesOrBuilder
    {
        private static final StringTableTypes defaultInstance;
        private final ByteString unknownFields;
        public static Parser<StringTableTypes> PARSER;
        private List<Record> record_;
        private List<Integer> localName_;
        private int localNameMemoizedSerializedSize;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private StringTableTypes(final GeneratedMessageLite.Builder builder) {
            super(builder);
            this.localNameMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private StringTableTypes(final boolean noInit) {
            this.localNameMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static StringTableTypes getDefaultInstance() {
            return StringTableTypes.defaultInstance;
        }
        
        @Override
        public StringTableTypes getDefaultInstanceForType() {
            return StringTableTypes.defaultInstance;
        }
        
        private StringTableTypes(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            this.localNameMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.initFields();
            int mutable_bitField0_ = 0;
            final ByteString.Output unknownFieldsOutput = ByteString.newOutput();
            final CodedOutputStream unknownFieldsCodedOutput = CodedOutputStream.newInstance(unknownFieldsOutput, 1);
            try {
                boolean done = false;
                while (!done) {
                    final int tag = input.readTag();
                    switch (tag) {
                        case 0: {
                            done = true;
                            continue;
                        }
                        default: {
                            if (!this.parseUnknownField(input, unknownFieldsCodedOutput, extensionRegistry, tag)) {
                                done = true;
                                continue;
                            }
                            continue;
                        }
                        case 10: {
                            if ((mutable_bitField0_ & 0x1) != 0x1) {
                                this.record_ = new ArrayList<Record>();
                                mutable_bitField0_ |= 0x1;
                            }
                            this.record_.add(input.readMessage(Record.PARSER, extensionRegistry));
                            continue;
                        }
                        case 40: {
                            if ((mutable_bitField0_ & 0x2) != 0x2) {
                                this.localName_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x2;
                            }
                            this.localName_.add(input.readInt32());
                            continue;
                        }
                        case 42: {
                            final int length = input.readRawVarint32();
                            final int limit = input.pushLimit(length);
                            if ((mutable_bitField0_ & 0x2) != 0x2 && input.getBytesUntilLimit() > 0) {
                                this.localName_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x2;
                            }
                            while (input.getBytesUntilLimit() > 0) {
                                this.localName_.add(input.readInt32());
                            }
                            input.popLimit(limit);
                            continue;
                        }
                    }
                }
            }
            catch (final InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(this);
            }
            catch (final IOException e2) {
                throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
            }
            finally {
                if ((mutable_bitField0_ & 0x1) == 0x1) {
                    this.record_ = Collections.unmodifiableList((List<? extends Record>)this.record_);
                }
                if ((mutable_bitField0_ & 0x2) == 0x2) {
                    this.localName_ = Collections.unmodifiableList((List<? extends Integer>)this.localName_);
                }
                try {
                    unknownFieldsCodedOutput.flush();
                }
                catch (final IOException ex) {
                    this.unknownFields = unknownFieldsOutput.toByteString();
                }
                finally {
                    this.unknownFields = unknownFieldsOutput.toByteString();
                }
                this.makeExtensionsImmutable();
            }
        }
        
        @Override
        public Parser<StringTableTypes> getParserForType() {
            return StringTableTypes.PARSER;
        }
        
        public List<Record> getRecordList() {
            return this.record_;
        }
        
        public List<Integer> getLocalNameList() {
            return this.localName_;
        }
        
        private void initFields() {
            this.record_ = Collections.emptyList();
            this.localName_ = Collections.emptyList();
        }
        
        @Override
        public final boolean isInitialized() {
            final byte isInitialized = this.memoizedIsInitialized;
            if (isInitialized == 1) {
                return true;
            }
            if (isInitialized == 0) {
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            for (int i = 0; i < this.record_.size(); ++i) {
                output.writeMessage(1, this.record_.get(i));
            }
            if (this.getLocalNameList().size() > 0) {
                output.writeRawVarint32(42);
                output.writeRawVarint32(this.localNameMemoizedSerializedSize);
            }
            for (int i = 0; i < this.localName_.size(); ++i) {
                output.writeInt32NoTag(this.localName_.get(i));
            }
            output.writeRawBytes(this.unknownFields);
        }
        
        @Override
        public int getSerializedSize() {
            int size = this.memoizedSerializedSize;
            if (size != -1) {
                return size;
            }
            size = 0;
            for (int i = 0; i < this.record_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(1, this.record_.get(i));
            }
            int dataSize = 0;
            for (int j = 0; j < this.localName_.size(); ++j) {
                dataSize += CodedOutputStream.computeInt32SizeNoTag(this.localName_.get(j));
            }
            size += dataSize;
            if (!this.getLocalNameList().isEmpty()) {
                size = ++size + CodedOutputStream.computeInt32SizeNoTag(dataSize);
            }
            this.localNameMemoizedSerializedSize = dataSize;
            size += this.unknownFields.size();
            return this.memoizedSerializedSize = size;
        }
        
        public static StringTableTypes parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return StringTableTypes.PARSER.parseDelimitedFrom(input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return create();
        }
        
        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }
        
        public static Builder newBuilder(final StringTableTypes prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            StringTableTypes.PARSER = new AbstractParser<StringTableTypes>() {
                @Override
                public StringTableTypes parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new StringTableTypes(input, extensionRegistry);
                }
            };
            (defaultInstance = new StringTableTypes(true)).initFields();
        }
        
        public static final class Record extends GeneratedMessageLite implements JvmProtoBuf$StringTableTypes$RecordOrBuilder
        {
            private static final Record defaultInstance;
            private final ByteString unknownFields;
            public static Parser<Record> PARSER;
            private int bitField0_;
            private int range_;
            private int predefinedIndex_;
            private Object string_;
            private Operation operation_;
            private List<Integer> substringIndex_;
            private int substringIndexMemoizedSerializedSize;
            private List<Integer> replaceChar_;
            private int replaceCharMemoizedSerializedSize;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            
            private Record(final GeneratedMessageLite.Builder builder) {
                super(builder);
                this.substringIndexMemoizedSerializedSize = -1;
                this.replaceCharMemoizedSerializedSize = -1;
                this.memoizedIsInitialized = -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = builder.getUnknownFields();
            }
            
            private Record(final boolean noInit) {
                this.substringIndexMemoizedSerializedSize = -1;
                this.replaceCharMemoizedSerializedSize = -1;
                this.memoizedIsInitialized = -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = ByteString.EMPTY;
            }
            
            public static Record getDefaultInstance() {
                return Record.defaultInstance;
            }
            
            @Override
            public Record getDefaultInstanceForType() {
                return Record.defaultInstance;
            }
            
            private Record(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                this.substringIndexMemoizedSerializedSize = -1;
                this.replaceCharMemoizedSerializedSize = -1;
                this.memoizedIsInitialized = -1;
                this.memoizedSerializedSize = -1;
                this.initFields();
                int mutable_bitField0_ = 0;
                final ByteString.Output unknownFieldsOutput = ByteString.newOutput();
                final CodedOutputStream unknownFieldsCodedOutput = CodedOutputStream.newInstance(unknownFieldsOutput, 1);
                try {
                    boolean done = false;
                    while (!done) {
                        final int tag = input.readTag();
                        switch (tag) {
                            case 0: {
                                done = true;
                                continue;
                            }
                            default: {
                                if (!this.parseUnknownField(input, unknownFieldsCodedOutput, extensionRegistry, tag)) {
                                    done = true;
                                    continue;
                                }
                                continue;
                            }
                            case 8: {
                                this.bitField0_ |= 0x1;
                                this.range_ = input.readInt32();
                                continue;
                            }
                            case 16: {
                                this.bitField0_ |= 0x2;
                                this.predefinedIndex_ = input.readInt32();
                                continue;
                            }
                            case 24: {
                                final int rawValue = input.readEnum();
                                final Operation value = Operation.valueOf(rawValue);
                                if (value == null) {
                                    unknownFieldsCodedOutput.writeRawVarint32(tag);
                                    unknownFieldsCodedOutput.writeRawVarint32(rawValue);
                                    continue;
                                }
                                this.bitField0_ |= 0x8;
                                this.operation_ = value;
                                continue;
                            }
                            case 32: {
                                if ((mutable_bitField0_ & 0x10) != 0x10) {
                                    this.substringIndex_ = new ArrayList<Integer>();
                                    mutable_bitField0_ |= 0x10;
                                }
                                this.substringIndex_.add(input.readInt32());
                                continue;
                            }
                            case 34: {
                                final int length = input.readRawVarint32();
                                final int limit = input.pushLimit(length);
                                if ((mutable_bitField0_ & 0x10) != 0x10 && input.getBytesUntilLimit() > 0) {
                                    this.substringIndex_ = new ArrayList<Integer>();
                                    mutable_bitField0_ |= 0x10;
                                }
                                while (input.getBytesUntilLimit() > 0) {
                                    this.substringIndex_.add(input.readInt32());
                                }
                                input.popLimit(limit);
                                continue;
                            }
                            case 40: {
                                if ((mutable_bitField0_ & 0x20) != 0x20) {
                                    this.replaceChar_ = new ArrayList<Integer>();
                                    mutable_bitField0_ |= 0x20;
                                }
                                this.replaceChar_.add(input.readInt32());
                                continue;
                            }
                            case 42: {
                                final int length = input.readRawVarint32();
                                final int limit = input.pushLimit(length);
                                if ((mutable_bitField0_ & 0x20) != 0x20 && input.getBytesUntilLimit() > 0) {
                                    this.replaceChar_ = new ArrayList<Integer>();
                                    mutable_bitField0_ |= 0x20;
                                }
                                while (input.getBytesUntilLimit() > 0) {
                                    this.replaceChar_.add(input.readInt32());
                                }
                                input.popLimit(limit);
                                continue;
                            }
                            case 50: {
                                final ByteString bs = input.readBytes();
                                this.bitField0_ |= 0x4;
                                this.string_ = bs;
                                continue;
                            }
                        }
                    }
                }
                catch (final InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(this);
                }
                catch (final IOException e2) {
                    throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
                }
                finally {
                    if ((mutable_bitField0_ & 0x10) == 0x10) {
                        this.substringIndex_ = Collections.unmodifiableList((List<? extends Integer>)this.substringIndex_);
                    }
                    if ((mutable_bitField0_ & 0x20) == 0x20) {
                        this.replaceChar_ = Collections.unmodifiableList((List<? extends Integer>)this.replaceChar_);
                    }
                    try {
                        unknownFieldsCodedOutput.flush();
                    }
                    catch (final IOException ex) {
                        this.unknownFields = unknownFieldsOutput.toByteString();
                    }
                    finally {
                        this.unknownFields = unknownFieldsOutput.toByteString();
                    }
                    this.makeExtensionsImmutable();
                }
            }
            
            @Override
            public Parser<Record> getParserForType() {
                return Record.PARSER;
            }
            
            public boolean hasRange() {
                return (this.bitField0_ & 0x1) == 0x1;
            }
            
            public int getRange() {
                return this.range_;
            }
            
            public boolean hasPredefinedIndex() {
                return (this.bitField0_ & 0x2) == 0x2;
            }
            
            public int getPredefinedIndex() {
                return this.predefinedIndex_;
            }
            
            public boolean hasString() {
                return (this.bitField0_ & 0x4) == 0x4;
            }
            
            public String getString() {
                final Object ref = this.string_;
                if (ref instanceof String) {
                    return (String)ref;
                }
                final ByteString bs = (ByteString)ref;
                final String s = bs.toStringUtf8();
                if (bs.isValidUtf8()) {
                    this.string_ = s;
                }
                return s;
            }
            
            public ByteString getStringBytes() {
                final Object ref = this.string_;
                if (ref instanceof String) {
                    final ByteString b = ByteString.copyFromUtf8((String)ref);
                    return (ByteString)(this.string_ = b);
                }
                return (ByteString)ref;
            }
            
            public boolean hasOperation() {
                return (this.bitField0_ & 0x8) == 0x8;
            }
            
            public Operation getOperation() {
                return this.operation_;
            }
            
            public List<Integer> getSubstringIndexList() {
                return this.substringIndex_;
            }
            
            public int getSubstringIndexCount() {
                return this.substringIndex_.size();
            }
            
            public List<Integer> getReplaceCharList() {
                return this.replaceChar_;
            }
            
            public int getReplaceCharCount() {
                return this.replaceChar_.size();
            }
            
            private void initFields() {
                this.range_ = 1;
                this.predefinedIndex_ = 0;
                this.string_ = "";
                this.operation_ = Operation.NONE;
                this.substringIndex_ = Collections.emptyList();
                this.replaceChar_ = Collections.emptyList();
            }
            
            @Override
            public final boolean isInitialized() {
                final byte isInitialized = this.memoizedIsInitialized;
                if (isInitialized == 1) {
                    return true;
                }
                if (isInitialized == 0) {
                    return false;
                }
                this.memoizedIsInitialized = 1;
                return true;
            }
            
            @Override
            public void writeTo(final CodedOutputStream output) throws IOException {
                this.getSerializedSize();
                if ((this.bitField0_ & 0x1) == 0x1) {
                    output.writeInt32(1, this.range_);
                }
                if ((this.bitField0_ & 0x2) == 0x2) {
                    output.writeInt32(2, this.predefinedIndex_);
                }
                if ((this.bitField0_ & 0x8) == 0x8) {
                    output.writeEnum(3, this.operation_.getNumber());
                }
                if (this.getSubstringIndexList().size() > 0) {
                    output.writeRawVarint32(34);
                    output.writeRawVarint32(this.substringIndexMemoizedSerializedSize);
                }
                for (int i = 0; i < this.substringIndex_.size(); ++i) {
                    output.writeInt32NoTag(this.substringIndex_.get(i));
                }
                if (this.getReplaceCharList().size() > 0) {
                    output.writeRawVarint32(42);
                    output.writeRawVarint32(this.replaceCharMemoizedSerializedSize);
                }
                for (int i = 0; i < this.replaceChar_.size(); ++i) {
                    output.writeInt32NoTag(this.replaceChar_.get(i));
                }
                if ((this.bitField0_ & 0x4) == 0x4) {
                    output.writeBytes(6, this.getStringBytes());
                }
                output.writeRawBytes(this.unknownFields);
            }
            
            @Override
            public int getSerializedSize() {
                int size = this.memoizedSerializedSize;
                if (size != -1) {
                    return size;
                }
                size = 0;
                if ((this.bitField0_ & 0x1) == 0x1) {
                    size += CodedOutputStream.computeInt32Size(1, this.range_);
                }
                if ((this.bitField0_ & 0x2) == 0x2) {
                    size += CodedOutputStream.computeInt32Size(2, this.predefinedIndex_);
                }
                if ((this.bitField0_ & 0x8) == 0x8) {
                    size += CodedOutputStream.computeEnumSize(3, this.operation_.getNumber());
                }
                int dataSize = 0;
                for (int i = 0; i < this.substringIndex_.size(); ++i) {
                    dataSize += CodedOutputStream.computeInt32SizeNoTag(this.substringIndex_.get(i));
                }
                size += dataSize;
                if (!this.getSubstringIndexList().isEmpty()) {
                    size = ++size + CodedOutputStream.computeInt32SizeNoTag(dataSize);
                }
                this.substringIndexMemoizedSerializedSize = dataSize;
                dataSize = 0;
                for (int i = 0; i < this.replaceChar_.size(); ++i) {
                    dataSize += CodedOutputStream.computeInt32SizeNoTag(this.replaceChar_.get(i));
                }
                size += dataSize;
                if (!this.getReplaceCharList().isEmpty()) {
                    size = ++size + CodedOutputStream.computeInt32SizeNoTag(dataSize);
                }
                this.replaceCharMemoizedSerializedSize = dataSize;
                if ((this.bitField0_ & 0x4) == 0x4) {
                    size += CodedOutputStream.computeBytesSize(6, this.getStringBytes());
                }
                size += this.unknownFields.size();
                return this.memoizedSerializedSize = size;
            }
            
            public static Builder newBuilder() {
                return create();
            }
            
            @Override
            public Builder newBuilderForType() {
                return newBuilder();
            }
            
            public static Builder newBuilder(final Record prototype) {
                return newBuilder().mergeFrom(prototype);
            }
            
            @Override
            public Builder toBuilder() {
                return newBuilder(this);
            }
            
            static {
                Record.PARSER = new AbstractParser<Record>() {
                    @Override
                    public Record parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                        return new Record(input, extensionRegistry);
                    }
                };
                (defaultInstance = new Record(true)).initFields();
            }
            
            public enum Operation implements Internal.EnumLite
            {
                NONE(0, 0), 
                INTERNAL_TO_CLASS_ID(1, 1), 
                DESC_TO_CLASS_ID(2, 2);
                
                private static Internal.EnumLiteMap<Operation> internalValueMap;
                private final int value;
                
                @Override
                public final int getNumber() {
                    return this.value;
                }
                
                public static Operation valueOf(final int value) {
                    switch (value) {
                        case 0: {
                            return Operation.NONE;
                        }
                        case 1: {
                            return Operation.INTERNAL_TO_CLASS_ID;
                        }
                        case 2: {
                            return Operation.DESC_TO_CLASS_ID;
                        }
                        default: {
                            return null;
                        }
                    }
                }
                
                private Operation(final int index, final int value) {
                    this.value = value;
                }
                
                static {
                    Operation.internalValueMap = new Internal.EnumLiteMap<Operation>() {
                        @Override
                        public Operation findValueByNumber(final int number) {
                            return Operation.valueOf(number);
                        }
                    };
                }
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<Record, Builder> implements JvmProtoBuf$StringTableTypes$RecordOrBuilder
            {
                private int bitField0_;
                private int range_;
                private int predefinedIndex_;
                private Object string_;
                private Operation operation_;
                private List<Integer> substringIndex_;
                private List<Integer> replaceChar_;
                
                private Builder() {
                    this.range_ = 1;
                    this.string_ = "";
                    this.operation_ = Operation.NONE;
                    this.substringIndex_ = Collections.emptyList();
                    this.replaceChar_ = Collections.emptyList();
                    this.maybeForceBuilderInitialization();
                }
                
                private void maybeForceBuilderInitialization() {
                }
                
                private static Builder create() {
                    return new Builder();
                }
                
                @Override
                public Builder clone() {
                    return create().mergeFrom(this.buildPartial());
                }
                
                @Override
                public Record getDefaultInstanceForType() {
                    return Record.getDefaultInstance();
                }
                
                @Override
                public Record build() {
                    final Record result = this.buildPartial();
                    if (!result.isInitialized()) {
                        throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                    }
                    return result;
                }
                
                public Record buildPartial() {
                    final Record result = new Record((GeneratedMessageLite.Builder)this);
                    final int from_bitField0_ = this.bitField0_;
                    int to_bitField0_ = 0;
                    if ((from_bitField0_ & 0x1) == 0x1) {
                        to_bitField0_ |= 0x1;
                    }
                    result.range_ = this.range_;
                    if ((from_bitField0_ & 0x2) == 0x2) {
                        to_bitField0_ |= 0x2;
                    }
                    result.predefinedIndex_ = this.predefinedIndex_;
                    if ((from_bitField0_ & 0x4) == 0x4) {
                        to_bitField0_ |= 0x4;
                    }
                    result.string_ = this.string_;
                    if ((from_bitField0_ & 0x8) == 0x8) {
                        to_bitField0_ |= 0x8;
                    }
                    result.operation_ = this.operation_;
                    if ((this.bitField0_ & 0x10) == 0x10) {
                        this.substringIndex_ = Collections.unmodifiableList((List<? extends Integer>)this.substringIndex_);
                        this.bitField0_ &= 0xFFFFFFEF;
                    }
                    result.substringIndex_ = this.substringIndex_;
                    if ((this.bitField0_ & 0x20) == 0x20) {
                        this.replaceChar_ = Collections.unmodifiableList((List<? extends Integer>)this.replaceChar_);
                        this.bitField0_ &= 0xFFFFFFDF;
                    }
                    result.replaceChar_ = this.replaceChar_;
                    result.bitField0_ = to_bitField0_;
                    return result;
                }
                
                @Override
                public Builder mergeFrom(final Record other) {
                    if (other == Record.getDefaultInstance()) {
                        return this;
                    }
                    if (other.hasRange()) {
                        this.setRange(other.getRange());
                    }
                    if (other.hasPredefinedIndex()) {
                        this.setPredefinedIndex(other.getPredefinedIndex());
                    }
                    if (other.hasString()) {
                        this.bitField0_ |= 0x4;
                        this.string_ = other.string_;
                    }
                    if (other.hasOperation()) {
                        this.setOperation(other.getOperation());
                    }
                    if (!other.substringIndex_.isEmpty()) {
                        if (this.substringIndex_.isEmpty()) {
                            this.substringIndex_ = other.substringIndex_;
                            this.bitField0_ &= 0xFFFFFFEF;
                        }
                        else {
                            this.ensureSubstringIndexIsMutable();
                            this.substringIndex_.addAll(other.substringIndex_);
                        }
                    }
                    if (!other.replaceChar_.isEmpty()) {
                        if (this.replaceChar_.isEmpty()) {
                            this.replaceChar_ = other.replaceChar_;
                            this.bitField0_ &= 0xFFFFFFDF;
                        }
                        else {
                            this.ensureReplaceCharIsMutable();
                            this.replaceChar_.addAll(other.replaceChar_);
                        }
                    }
                    this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                    return this;
                }
                
                @Override
                public final boolean isInitialized() {
                    return true;
                }
                
                @Override
                public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                    Record parsedMessage = null;
                    try {
                        parsedMessage = Record.PARSER.parsePartialFrom(input, extensionRegistry);
                    }
                    catch (final InvalidProtocolBufferException e) {
                        parsedMessage = (Record)e.getUnfinishedMessage();
                        throw e;
                    }
                    finally {
                        if (parsedMessage != null) {
                            this.mergeFrom(parsedMessage);
                        }
                    }
                    return this;
                }
                
                public Builder setRange(final int value) {
                    this.bitField0_ |= 0x1;
                    this.range_ = value;
                    return this;
                }
                
                public Builder setPredefinedIndex(final int value) {
                    this.bitField0_ |= 0x2;
                    this.predefinedIndex_ = value;
                    return this;
                }
                
                public Builder setOperation(final Operation value) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    this.bitField0_ |= 0x8;
                    this.operation_ = value;
                    return this;
                }
                
                private void ensureSubstringIndexIsMutable() {
                    if ((this.bitField0_ & 0x10) != 0x10) {
                        this.substringIndex_ = new ArrayList<Integer>(this.substringIndex_);
                        this.bitField0_ |= 0x10;
                    }
                }
                
                private void ensureReplaceCharIsMutable() {
                    if ((this.bitField0_ & 0x20) != 0x20) {
                        this.replaceChar_ = new ArrayList<Integer>(this.replaceChar_);
                        this.bitField0_ |= 0x20;
                    }
                }
            }
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<StringTableTypes, Builder> implements JvmProtoBuf$StringTableTypesOrBuilder
        {
            private int bitField0_;
            private List<Record> record_;
            private List<Integer> localName_;
            
            private Builder() {
                this.record_ = Collections.emptyList();
                this.localName_ = Collections.emptyList();
                this.maybeForceBuilderInitialization();
            }
            
            private void maybeForceBuilderInitialization() {
            }
            
            private static Builder create() {
                return new Builder();
            }
            
            @Override
            public Builder clone() {
                return create().mergeFrom(this.buildPartial());
            }
            
            @Override
            public StringTableTypes getDefaultInstanceForType() {
                return StringTableTypes.getDefaultInstance();
            }
            
            @Override
            public StringTableTypes build() {
                final StringTableTypes result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public StringTableTypes buildPartial() {
                final StringTableTypes result = new StringTableTypes((GeneratedMessageLite.Builder)this);
                final int from_bitField0_ = this.bitField0_;
                if ((this.bitField0_ & 0x1) == 0x1) {
                    this.record_ = Collections.unmodifiableList((List<? extends Record>)this.record_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                result.record_ = this.record_;
                if ((this.bitField0_ & 0x2) == 0x2) {
                    this.localName_ = Collections.unmodifiableList((List<? extends Integer>)this.localName_);
                    this.bitField0_ &= 0xFFFFFFFD;
                }
                result.localName_ = this.localName_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final StringTableTypes other) {
                if (other == StringTableTypes.getDefaultInstance()) {
                    return this;
                }
                if (!other.record_.isEmpty()) {
                    if (this.record_.isEmpty()) {
                        this.record_ = other.record_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    }
                    else {
                        this.ensureRecordIsMutable();
                        this.record_.addAll(other.record_);
                    }
                }
                if (!other.localName_.isEmpty()) {
                    if (this.localName_.isEmpty()) {
                        this.localName_ = other.localName_;
                        this.bitField0_ &= 0xFFFFFFFD;
                    }
                    else {
                        this.ensureLocalNameIsMutable();
                        this.localName_.addAll(other.localName_);
                    }
                }
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                return true;
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                StringTableTypes parsedMessage = null;
                try {
                    parsedMessage = StringTableTypes.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (StringTableTypes)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            private void ensureRecordIsMutable() {
                if ((this.bitField0_ & 0x1) != 0x1) {
                    this.record_ = new ArrayList<Record>(this.record_);
                    this.bitField0_ |= 0x1;
                }
            }
            
            private void ensureLocalNameIsMutable() {
                if ((this.bitField0_ & 0x2) != 0x2) {
                    this.localName_ = new ArrayList<Integer>(this.localName_);
                    this.bitField0_ |= 0x2;
                }
            }
        }
    }
    
    public static final class JvmMethodSignature extends GeneratedMessageLite implements JvmProtoBuf$JvmMethodSignatureOrBuilder
    {
        private static final JvmMethodSignature defaultInstance;
        private final ByteString unknownFields;
        public static Parser<JvmMethodSignature> PARSER;
        private int bitField0_;
        private int name_;
        private int desc_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private JvmMethodSignature(final GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private JvmMethodSignature(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static JvmMethodSignature getDefaultInstance() {
            return JvmMethodSignature.defaultInstance;
        }
        
        @Override
        public JvmMethodSignature getDefaultInstanceForType() {
            return JvmMethodSignature.defaultInstance;
        }
        
        private JvmMethodSignature(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.initFields();
            final int mutable_bitField0_ = 0;
            final ByteString.Output unknownFieldsOutput = ByteString.newOutput();
            final CodedOutputStream unknownFieldsCodedOutput = CodedOutputStream.newInstance(unknownFieldsOutput, 1);
            try {
                boolean done = false;
                while (!done) {
                    final int tag = input.readTag();
                    switch (tag) {
                        case 0: {
                            done = true;
                            continue;
                        }
                        default: {
                            if (!this.parseUnknownField(input, unknownFieldsCodedOutput, extensionRegistry, tag)) {
                                done = true;
                                continue;
                            }
                            continue;
                        }
                        case 8: {
                            this.bitField0_ |= 0x1;
                            this.name_ = input.readInt32();
                            continue;
                        }
                        case 16: {
                            this.bitField0_ |= 0x2;
                            this.desc_ = input.readInt32();
                            continue;
                        }
                    }
                }
            }
            catch (final InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(this);
            }
            catch (final IOException e2) {
                throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
            }
            finally {
                try {
                    unknownFieldsCodedOutput.flush();
                }
                catch (final IOException ex) {
                    this.unknownFields = unknownFieldsOutput.toByteString();
                }
                finally {
                    this.unknownFields = unknownFieldsOutput.toByteString();
                }
                this.makeExtensionsImmutable();
            }
        }
        
        @Override
        public Parser<JvmMethodSignature> getParserForType() {
            return JvmMethodSignature.PARSER;
        }
        
        public boolean hasName() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public int getName() {
            return this.name_;
        }
        
        public boolean hasDesc() {
            return (this.bitField0_ & 0x2) == 0x2;
        }
        
        public int getDesc() {
            return this.desc_;
        }
        
        private void initFields() {
            this.name_ = 0;
            this.desc_ = 0;
        }
        
        @Override
        public final boolean isInitialized() {
            final byte isInitialized = this.memoizedIsInitialized;
            if (isInitialized == 1) {
                return true;
            }
            if (isInitialized == 0) {
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeInt32(1, this.name_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                output.writeInt32(2, this.desc_);
            }
            output.writeRawBytes(this.unknownFields);
        }
        
        @Override
        public int getSerializedSize() {
            int size = this.memoizedSerializedSize;
            if (size != -1) {
                return size;
            }
            size = 0;
            if ((this.bitField0_ & 0x1) == 0x1) {
                size += CodedOutputStream.computeInt32Size(1, this.name_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                size += CodedOutputStream.computeInt32Size(2, this.desc_);
            }
            size += this.unknownFields.size();
            return this.memoizedSerializedSize = size;
        }
        
        public static Builder newBuilder() {
            return create();
        }
        
        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }
        
        public static Builder newBuilder(final JvmMethodSignature prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            JvmMethodSignature.PARSER = new AbstractParser<JvmMethodSignature>() {
                @Override
                public JvmMethodSignature parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new JvmMethodSignature(input, extensionRegistry);
                }
            };
            (defaultInstance = new JvmMethodSignature(true)).initFields();
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<JvmMethodSignature, Builder> implements JvmProtoBuf$JvmMethodSignatureOrBuilder
        {
            private int bitField0_;
            private int name_;
            private int desc_;
            
            private Builder() {
                this.maybeForceBuilderInitialization();
            }
            
            private void maybeForceBuilderInitialization() {
            }
            
            private static Builder create() {
                return new Builder();
            }
            
            @Override
            public Builder clone() {
                return create().mergeFrom(this.buildPartial());
            }
            
            @Override
            public JvmMethodSignature getDefaultInstanceForType() {
                return JvmMethodSignature.getDefaultInstance();
            }
            
            @Override
            public JvmMethodSignature build() {
                final JvmMethodSignature result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public JvmMethodSignature buildPartial() {
                final JvmMethodSignature result = new JvmMethodSignature((GeneratedMessageLite.Builder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 0x1) == 0x1) {
                    to_bitField0_ |= 0x1;
                }
                result.name_ = this.name_;
                if ((from_bitField0_ & 0x2) == 0x2) {
                    to_bitField0_ |= 0x2;
                }
                result.desc_ = this.desc_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final JvmMethodSignature other) {
                if (other == JvmMethodSignature.getDefaultInstance()) {
                    return this;
                }
                if (other.hasName()) {
                    this.setName(other.getName());
                }
                if (other.hasDesc()) {
                    this.setDesc(other.getDesc());
                }
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                return true;
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                JvmMethodSignature parsedMessage = null;
                try {
                    parsedMessage = JvmMethodSignature.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (JvmMethodSignature)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            public Builder setName(final int value) {
                this.bitField0_ |= 0x1;
                this.name_ = value;
                return this;
            }
            
            public Builder setDesc(final int value) {
                this.bitField0_ |= 0x2;
                this.desc_ = value;
                return this;
            }
        }
    }
    
    public static final class JvmFieldSignature extends GeneratedMessageLite implements JvmProtoBuf$JvmFieldSignatureOrBuilder
    {
        private static final JvmFieldSignature defaultInstance;
        private final ByteString unknownFields;
        public static Parser<JvmFieldSignature> PARSER;
        private int bitField0_;
        private int name_;
        private int desc_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private JvmFieldSignature(final GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private JvmFieldSignature(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static JvmFieldSignature getDefaultInstance() {
            return JvmFieldSignature.defaultInstance;
        }
        
        @Override
        public JvmFieldSignature getDefaultInstanceForType() {
            return JvmFieldSignature.defaultInstance;
        }
        
        private JvmFieldSignature(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.initFields();
            final int mutable_bitField0_ = 0;
            final ByteString.Output unknownFieldsOutput = ByteString.newOutput();
            final CodedOutputStream unknownFieldsCodedOutput = CodedOutputStream.newInstance(unknownFieldsOutput, 1);
            try {
                boolean done = false;
                while (!done) {
                    final int tag = input.readTag();
                    switch (tag) {
                        case 0: {
                            done = true;
                            continue;
                        }
                        default: {
                            if (!this.parseUnknownField(input, unknownFieldsCodedOutput, extensionRegistry, tag)) {
                                done = true;
                                continue;
                            }
                            continue;
                        }
                        case 8: {
                            this.bitField0_ |= 0x1;
                            this.name_ = input.readInt32();
                            continue;
                        }
                        case 16: {
                            this.bitField0_ |= 0x2;
                            this.desc_ = input.readInt32();
                            continue;
                        }
                    }
                }
            }
            catch (final InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(this);
            }
            catch (final IOException e2) {
                throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
            }
            finally {
                try {
                    unknownFieldsCodedOutput.flush();
                }
                catch (final IOException ex) {
                    this.unknownFields = unknownFieldsOutput.toByteString();
                }
                finally {
                    this.unknownFields = unknownFieldsOutput.toByteString();
                }
                this.makeExtensionsImmutable();
            }
        }
        
        @Override
        public Parser<JvmFieldSignature> getParserForType() {
            return JvmFieldSignature.PARSER;
        }
        
        public boolean hasName() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public int getName() {
            return this.name_;
        }
        
        public boolean hasDesc() {
            return (this.bitField0_ & 0x2) == 0x2;
        }
        
        public int getDesc() {
            return this.desc_;
        }
        
        private void initFields() {
            this.name_ = 0;
            this.desc_ = 0;
        }
        
        @Override
        public final boolean isInitialized() {
            final byte isInitialized = this.memoizedIsInitialized;
            if (isInitialized == 1) {
                return true;
            }
            if (isInitialized == 0) {
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeInt32(1, this.name_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                output.writeInt32(2, this.desc_);
            }
            output.writeRawBytes(this.unknownFields);
        }
        
        @Override
        public int getSerializedSize() {
            int size = this.memoizedSerializedSize;
            if (size != -1) {
                return size;
            }
            size = 0;
            if ((this.bitField0_ & 0x1) == 0x1) {
                size += CodedOutputStream.computeInt32Size(1, this.name_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                size += CodedOutputStream.computeInt32Size(2, this.desc_);
            }
            size += this.unknownFields.size();
            return this.memoizedSerializedSize = size;
        }
        
        public static Builder newBuilder() {
            return create();
        }
        
        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }
        
        public static Builder newBuilder(final JvmFieldSignature prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            JvmFieldSignature.PARSER = new AbstractParser<JvmFieldSignature>() {
                @Override
                public JvmFieldSignature parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new JvmFieldSignature(input, extensionRegistry);
                }
            };
            (defaultInstance = new JvmFieldSignature(true)).initFields();
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<JvmFieldSignature, Builder> implements JvmProtoBuf$JvmFieldSignatureOrBuilder
        {
            private int bitField0_;
            private int name_;
            private int desc_;
            
            private Builder() {
                this.maybeForceBuilderInitialization();
            }
            
            private void maybeForceBuilderInitialization() {
            }
            
            private static Builder create() {
                return new Builder();
            }
            
            @Override
            public Builder clone() {
                return create().mergeFrom(this.buildPartial());
            }
            
            @Override
            public JvmFieldSignature getDefaultInstanceForType() {
                return JvmFieldSignature.getDefaultInstance();
            }
            
            @Override
            public JvmFieldSignature build() {
                final JvmFieldSignature result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public JvmFieldSignature buildPartial() {
                final JvmFieldSignature result = new JvmFieldSignature((GeneratedMessageLite.Builder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 0x1) == 0x1) {
                    to_bitField0_ |= 0x1;
                }
                result.name_ = this.name_;
                if ((from_bitField0_ & 0x2) == 0x2) {
                    to_bitField0_ |= 0x2;
                }
                result.desc_ = this.desc_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final JvmFieldSignature other) {
                if (other == JvmFieldSignature.getDefaultInstance()) {
                    return this;
                }
                if (other.hasName()) {
                    this.setName(other.getName());
                }
                if (other.hasDesc()) {
                    this.setDesc(other.getDesc());
                }
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                return true;
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                JvmFieldSignature parsedMessage = null;
                try {
                    parsedMessage = JvmFieldSignature.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (JvmFieldSignature)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            public Builder setName(final int value) {
                this.bitField0_ |= 0x1;
                this.name_ = value;
                return this;
            }
            
            public Builder setDesc(final int value) {
                this.bitField0_ |= 0x2;
                this.desc_ = value;
                return this;
            }
        }
    }
    
    public static final class JvmPropertySignature extends GeneratedMessageLite implements JvmProtoBuf$JvmPropertySignatureOrBuilder
    {
        private static final JvmPropertySignature defaultInstance;
        private final ByteString unknownFields;
        public static Parser<JvmPropertySignature> PARSER;
        private int bitField0_;
        private JvmFieldSignature field_;
        private JvmMethodSignature syntheticMethod_;
        private JvmMethodSignature getter_;
        private JvmMethodSignature setter_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private JvmPropertySignature(final GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private JvmPropertySignature(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static JvmPropertySignature getDefaultInstance() {
            return JvmPropertySignature.defaultInstance;
        }
        
        @Override
        public JvmPropertySignature getDefaultInstanceForType() {
            return JvmPropertySignature.defaultInstance;
        }
        
        private JvmPropertySignature(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.initFields();
            final int mutable_bitField0_ = 0;
            final ByteString.Output unknownFieldsOutput = ByteString.newOutput();
            final CodedOutputStream unknownFieldsCodedOutput = CodedOutputStream.newInstance(unknownFieldsOutput, 1);
            try {
                boolean done = false;
                while (!done) {
                    final int tag = input.readTag();
                    switch (tag) {
                        case 0: {
                            done = true;
                            continue;
                        }
                        default: {
                            if (!this.parseUnknownField(input, unknownFieldsCodedOutput, extensionRegistry, tag)) {
                                done = true;
                                continue;
                            }
                            continue;
                        }
                        case 10: {
                            JvmFieldSignature.Builder subBuilder = null;
                            if ((this.bitField0_ & 0x1) == 0x1) {
                                subBuilder = this.field_.toBuilder();
                            }
                            this.field_ = input.readMessage(JvmFieldSignature.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(this.field_);
                                this.field_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 0x1;
                            continue;
                        }
                        case 18: {
                            JvmMethodSignature.Builder subBuilder2 = null;
                            if ((this.bitField0_ & 0x2) == 0x2) {
                                subBuilder2 = this.syntheticMethod_.toBuilder();
                            }
                            this.syntheticMethod_ = input.readMessage(JvmMethodSignature.PARSER, extensionRegistry);
                            if (subBuilder2 != null) {
                                subBuilder2.mergeFrom(this.syntheticMethod_);
                                this.syntheticMethod_ = subBuilder2.buildPartial();
                            }
                            this.bitField0_ |= 0x2;
                            continue;
                        }
                        case 26: {
                            JvmMethodSignature.Builder subBuilder2 = null;
                            if ((this.bitField0_ & 0x4) == 0x4) {
                                subBuilder2 = this.getter_.toBuilder();
                            }
                            this.getter_ = input.readMessage(JvmMethodSignature.PARSER, extensionRegistry);
                            if (subBuilder2 != null) {
                                subBuilder2.mergeFrom(this.getter_);
                                this.getter_ = subBuilder2.buildPartial();
                            }
                            this.bitField0_ |= 0x4;
                            continue;
                        }
                        case 34: {
                            JvmMethodSignature.Builder subBuilder2 = null;
                            if ((this.bitField0_ & 0x8) == 0x8) {
                                subBuilder2 = this.setter_.toBuilder();
                            }
                            this.setter_ = input.readMessage(JvmMethodSignature.PARSER, extensionRegistry);
                            if (subBuilder2 != null) {
                                subBuilder2.mergeFrom(this.setter_);
                                this.setter_ = subBuilder2.buildPartial();
                            }
                            this.bitField0_ |= 0x8;
                            continue;
                        }
                    }
                }
            }
            catch (final InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(this);
            }
            catch (final IOException e2) {
                throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
            }
            finally {
                try {
                    unknownFieldsCodedOutput.flush();
                }
                catch (final IOException ex) {
                    this.unknownFields = unknownFieldsOutput.toByteString();
                }
                finally {
                    this.unknownFields = unknownFieldsOutput.toByteString();
                }
                this.makeExtensionsImmutable();
            }
        }
        
        @Override
        public Parser<JvmPropertySignature> getParserForType() {
            return JvmPropertySignature.PARSER;
        }
        
        public boolean hasField() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public JvmFieldSignature getField() {
            return this.field_;
        }
        
        public boolean hasSyntheticMethod() {
            return (this.bitField0_ & 0x2) == 0x2;
        }
        
        public JvmMethodSignature getSyntheticMethod() {
            return this.syntheticMethod_;
        }
        
        public boolean hasGetter() {
            return (this.bitField0_ & 0x4) == 0x4;
        }
        
        public JvmMethodSignature getGetter() {
            return this.getter_;
        }
        
        public boolean hasSetter() {
            return (this.bitField0_ & 0x8) == 0x8;
        }
        
        public JvmMethodSignature getSetter() {
            return this.setter_;
        }
        
        private void initFields() {
            this.field_ = JvmFieldSignature.getDefaultInstance();
            this.syntheticMethod_ = JvmMethodSignature.getDefaultInstance();
            this.getter_ = JvmMethodSignature.getDefaultInstance();
            this.setter_ = JvmMethodSignature.getDefaultInstance();
        }
        
        @Override
        public final boolean isInitialized() {
            final byte isInitialized = this.memoizedIsInitialized;
            if (isInitialized == 1) {
                return true;
            }
            if (isInitialized == 0) {
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeMessage(1, this.field_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                output.writeMessage(2, this.syntheticMethod_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                output.writeMessage(3, this.getter_);
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                output.writeMessage(4, this.setter_);
            }
            output.writeRawBytes(this.unknownFields);
        }
        
        @Override
        public int getSerializedSize() {
            int size = this.memoizedSerializedSize;
            if (size != -1) {
                return size;
            }
            size = 0;
            if ((this.bitField0_ & 0x1) == 0x1) {
                size += CodedOutputStream.computeMessageSize(1, this.field_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                size += CodedOutputStream.computeMessageSize(2, this.syntheticMethod_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                size += CodedOutputStream.computeMessageSize(3, this.getter_);
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                size += CodedOutputStream.computeMessageSize(4, this.setter_);
            }
            size += this.unknownFields.size();
            return this.memoizedSerializedSize = size;
        }
        
        public static Builder newBuilder() {
            return create();
        }
        
        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }
        
        public static Builder newBuilder(final JvmPropertySignature prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            JvmPropertySignature.PARSER = new AbstractParser<JvmPropertySignature>() {
                @Override
                public JvmPropertySignature parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new JvmPropertySignature(input, extensionRegistry);
                }
            };
            (defaultInstance = new JvmPropertySignature(true)).initFields();
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<JvmPropertySignature, Builder> implements JvmProtoBuf$JvmPropertySignatureOrBuilder
        {
            private int bitField0_;
            private JvmFieldSignature field_;
            private JvmMethodSignature syntheticMethod_;
            private JvmMethodSignature getter_;
            private JvmMethodSignature setter_;
            
            private Builder() {
                this.field_ = JvmFieldSignature.getDefaultInstance();
                this.syntheticMethod_ = JvmMethodSignature.getDefaultInstance();
                this.getter_ = JvmMethodSignature.getDefaultInstance();
                this.setter_ = JvmMethodSignature.getDefaultInstance();
                this.maybeForceBuilderInitialization();
            }
            
            private void maybeForceBuilderInitialization() {
            }
            
            private static Builder create() {
                return new Builder();
            }
            
            @Override
            public Builder clone() {
                return create().mergeFrom(this.buildPartial());
            }
            
            @Override
            public JvmPropertySignature getDefaultInstanceForType() {
                return JvmPropertySignature.getDefaultInstance();
            }
            
            @Override
            public JvmPropertySignature build() {
                final JvmPropertySignature result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public JvmPropertySignature buildPartial() {
                final JvmPropertySignature result = new JvmPropertySignature((GeneratedMessageLite.Builder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 0x1) == 0x1) {
                    to_bitField0_ |= 0x1;
                }
                result.field_ = this.field_;
                if ((from_bitField0_ & 0x2) == 0x2) {
                    to_bitField0_ |= 0x2;
                }
                result.syntheticMethod_ = this.syntheticMethod_;
                if ((from_bitField0_ & 0x4) == 0x4) {
                    to_bitField0_ |= 0x4;
                }
                result.getter_ = this.getter_;
                if ((from_bitField0_ & 0x8) == 0x8) {
                    to_bitField0_ |= 0x8;
                }
                result.setter_ = this.setter_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final JvmPropertySignature other) {
                if (other == JvmPropertySignature.getDefaultInstance()) {
                    return this;
                }
                if (other.hasField()) {
                    this.mergeField(other.getField());
                }
                if (other.hasSyntheticMethod()) {
                    this.mergeSyntheticMethod(other.getSyntheticMethod());
                }
                if (other.hasGetter()) {
                    this.mergeGetter(other.getGetter());
                }
                if (other.hasSetter()) {
                    this.mergeSetter(other.getSetter());
                }
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                return true;
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                JvmPropertySignature parsedMessage = null;
                try {
                    parsedMessage = JvmPropertySignature.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (JvmPropertySignature)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            public Builder mergeField(final JvmFieldSignature value) {
                if ((this.bitField0_ & 0x1) == 0x1 && this.field_ != JvmFieldSignature.getDefaultInstance()) {
                    this.field_ = JvmFieldSignature.newBuilder(this.field_).mergeFrom(value).buildPartial();
                }
                else {
                    this.field_ = value;
                }
                this.bitField0_ |= 0x1;
                return this;
            }
            
            public Builder mergeSyntheticMethod(final JvmMethodSignature value) {
                if ((this.bitField0_ & 0x2) == 0x2 && this.syntheticMethod_ != JvmMethodSignature.getDefaultInstance()) {
                    this.syntheticMethod_ = JvmMethodSignature.newBuilder(this.syntheticMethod_).mergeFrom(value).buildPartial();
                }
                else {
                    this.syntheticMethod_ = value;
                }
                this.bitField0_ |= 0x2;
                return this;
            }
            
            public Builder mergeGetter(final JvmMethodSignature value) {
                if ((this.bitField0_ & 0x4) == 0x4 && this.getter_ != JvmMethodSignature.getDefaultInstance()) {
                    this.getter_ = JvmMethodSignature.newBuilder(this.getter_).mergeFrom(value).buildPartial();
                }
                else {
                    this.getter_ = value;
                }
                this.bitField0_ |= 0x4;
                return this;
            }
            
            public Builder mergeSetter(final JvmMethodSignature value) {
                if ((this.bitField0_ & 0x8) == 0x8 && this.setter_ != JvmMethodSignature.getDefaultInstance()) {
                    this.setter_ = JvmMethodSignature.newBuilder(this.setter_).mergeFrom(value).buildPartial();
                }
                else {
                    this.setter_ = value;
                }
                this.bitField0_ |= 0x8;
                return this;
            }
        }
    }
}
