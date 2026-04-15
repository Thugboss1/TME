// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.InputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractParser;
import kotlin.reflect.jvm.internal.impl.protobuf.ProtocolStringList;
import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringArrayList;
import java.io.OutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;

public final class ProtoBuf
{
    public enum Modality implements Internal.EnumLite
    {
        FINAL(0, 0), 
        OPEN(1, 1), 
        ABSTRACT(2, 2), 
        SEALED(3, 3);
        
        private static Internal.EnumLiteMap<Modality> internalValueMap;
        private final int value;
        
        @Override
        public final int getNumber() {
            return this.value;
        }
        
        public static Modality valueOf(final int value) {
            switch (value) {
                case 0: {
                    return Modality.FINAL;
                }
                case 1: {
                    return Modality.OPEN;
                }
                case 2: {
                    return Modality.ABSTRACT;
                }
                case 3: {
                    return Modality.SEALED;
                }
                default: {
                    return null;
                }
            }
        }
        
        private Modality(final int index, final int value) {
            this.value = value;
        }
        
        static {
            Modality.internalValueMap = new Internal.EnumLiteMap<Modality>() {
                @Override
                public Modality findValueByNumber(final int number) {
                    return Modality.valueOf(number);
                }
            };
        }
    }
    
    public enum Visibility implements Internal.EnumLite
    {
        INTERNAL(0, 0), 
        PRIVATE(1, 1), 
        PROTECTED(2, 2), 
        PUBLIC(3, 3), 
        PRIVATE_TO_THIS(4, 4), 
        LOCAL(5, 5);
        
        private static Internal.EnumLiteMap<Visibility> internalValueMap;
        private final int value;
        
        @Override
        public final int getNumber() {
            return this.value;
        }
        
        public static Visibility valueOf(final int value) {
            switch (value) {
                case 0: {
                    return Visibility.INTERNAL;
                }
                case 1: {
                    return Visibility.PRIVATE;
                }
                case 2: {
                    return Visibility.PROTECTED;
                }
                case 3: {
                    return Visibility.PUBLIC;
                }
                case 4: {
                    return Visibility.PRIVATE_TO_THIS;
                }
                case 5: {
                    return Visibility.LOCAL;
                }
                default: {
                    return null;
                }
            }
        }
        
        private Visibility(final int index, final int value) {
            this.value = value;
        }
        
        static {
            Visibility.internalValueMap = new Internal.EnumLiteMap<Visibility>() {
                @Override
                public Visibility findValueByNumber(final int number) {
                    return Visibility.valueOf(number);
                }
            };
        }
    }
    
    public enum MemberKind implements Internal.EnumLite
    {
        DECLARATION(0, 0), 
        FAKE_OVERRIDE(1, 1), 
        DELEGATION(2, 2), 
        SYNTHESIZED(3, 3);
        
        private static Internal.EnumLiteMap<MemberKind> internalValueMap;
        private final int value;
        
        @Override
        public final int getNumber() {
            return this.value;
        }
        
        public static MemberKind valueOf(final int value) {
            switch (value) {
                case 0: {
                    return MemberKind.DECLARATION;
                }
                case 1: {
                    return MemberKind.FAKE_OVERRIDE;
                }
                case 2: {
                    return MemberKind.DELEGATION;
                }
                case 3: {
                    return MemberKind.SYNTHESIZED;
                }
                default: {
                    return null;
                }
            }
        }
        
        private MemberKind(final int index, final int value) {
            this.value = value;
        }
        
        static {
            MemberKind.internalValueMap = new Internal.EnumLiteMap<MemberKind>() {
                @Override
                public MemberKind findValueByNumber(final int number) {
                    return MemberKind.valueOf(number);
                }
            };
        }
    }
    
    public static final class StringTable extends GeneratedMessageLite implements ProtoBuf$StringTableOrBuilder
    {
        private static final StringTable defaultInstance;
        private final ByteString unknownFields;
        public static Parser<StringTable> PARSER;
        private LazyStringList string_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private StringTable(final GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private StringTable(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static StringTable getDefaultInstance() {
            return StringTable.defaultInstance;
        }
        
        @Override
        public StringTable getDefaultInstanceForType() {
            return StringTable.defaultInstance;
        }
        
        private StringTable(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                            final ByteString bs = input.readBytes();
                            if ((mutable_bitField0_ & 0x1) != 0x1) {
                                this.string_ = new LazyStringArrayList();
                                mutable_bitField0_ |= 0x1;
                            }
                            this.string_.add(bs);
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
                    this.string_ = this.string_.getUnmodifiableView();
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
        public Parser<StringTable> getParserForType() {
            return StringTable.PARSER;
        }
        
        public ProtocolStringList getStringList() {
            return this.string_;
        }
        
        public String getString(final int index) {
            return this.string_.get(index);
        }
        
        private void initFields() {
            this.string_ = LazyStringArrayList.EMPTY;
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
            for (int i = 0; i < this.string_.size(); ++i) {
                output.writeBytes(1, this.string_.getByteString(i));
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
            int dataSize = 0;
            for (int i = 0; i < this.string_.size(); ++i) {
                dataSize += CodedOutputStream.computeBytesSizeNoTag(this.string_.getByteString(i));
            }
            size += dataSize;
            size += 1 * this.getStringList().size();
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
        
        public static Builder newBuilder(final StringTable prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            StringTable.PARSER = new AbstractParser<StringTable>() {
                @Override
                public StringTable parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new StringTable(input, extensionRegistry);
                }
            };
            (defaultInstance = new StringTable(true)).initFields();
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<StringTable, Builder> implements ProtoBuf$StringTableOrBuilder
        {
            private int bitField0_;
            private LazyStringList string_;
            
            private Builder() {
                this.string_ = LazyStringArrayList.EMPTY;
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
            public StringTable getDefaultInstanceForType() {
                return StringTable.getDefaultInstance();
            }
            
            @Override
            public StringTable build() {
                final StringTable result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public StringTable buildPartial() {
                final StringTable result = new StringTable((GeneratedMessageLite.Builder)this);
                final int from_bitField0_ = this.bitField0_;
                if ((this.bitField0_ & 0x1) == 0x1) {
                    this.string_ = this.string_.getUnmodifiableView();
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                result.string_ = this.string_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final StringTable other) {
                if (other == StringTable.getDefaultInstance()) {
                    return this;
                }
                if (!other.string_.isEmpty()) {
                    if (this.string_.isEmpty()) {
                        this.string_ = other.string_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    }
                    else {
                        this.ensureStringIsMutable();
                        this.string_.addAll(other.string_);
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
                StringTable parsedMessage = null;
                try {
                    parsedMessage = StringTable.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (StringTable)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            private void ensureStringIsMutable() {
                if ((this.bitField0_ & 0x1) != 0x1) {
                    this.string_ = new LazyStringArrayList(this.string_);
                    this.bitField0_ |= 0x1;
                }
            }
        }
    }
    
    public static final class QualifiedNameTable extends GeneratedMessageLite implements ProtoBuf$QualifiedNameTableOrBuilder
    {
        private static final QualifiedNameTable defaultInstance;
        private final ByteString unknownFields;
        public static Parser<QualifiedNameTable> PARSER;
        private List<QualifiedName> qualifiedName_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private QualifiedNameTable(final GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private QualifiedNameTable(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static QualifiedNameTable getDefaultInstance() {
            return QualifiedNameTable.defaultInstance;
        }
        
        @Override
        public QualifiedNameTable getDefaultInstanceForType() {
            return QualifiedNameTable.defaultInstance;
        }
        
        private QualifiedNameTable(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                                this.qualifiedName_ = new ArrayList<QualifiedName>();
                                mutable_bitField0_ |= 0x1;
                            }
                            this.qualifiedName_.add(input.readMessage(QualifiedName.PARSER, extensionRegistry));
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
                    this.qualifiedName_ = Collections.unmodifiableList((List<? extends QualifiedName>)this.qualifiedName_);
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
        public Parser<QualifiedNameTable> getParserForType() {
            return QualifiedNameTable.PARSER;
        }
        
        public int getQualifiedNameCount() {
            return this.qualifiedName_.size();
        }
        
        public QualifiedName getQualifiedName(final int index) {
            return this.qualifiedName_.get(index);
        }
        
        private void initFields() {
            this.qualifiedName_ = Collections.emptyList();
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
            for (int i = 0; i < this.getQualifiedNameCount(); ++i) {
                if (!this.getQualifiedName(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            for (int i = 0; i < this.qualifiedName_.size(); ++i) {
                output.writeMessage(1, this.qualifiedName_.get(i));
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
            for (int i = 0; i < this.qualifiedName_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(1, this.qualifiedName_.get(i));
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
        
        public static Builder newBuilder(final QualifiedNameTable prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            QualifiedNameTable.PARSER = new AbstractParser<QualifiedNameTable>() {
                @Override
                public QualifiedNameTable parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new QualifiedNameTable(input, extensionRegistry);
                }
            };
            (defaultInstance = new QualifiedNameTable(true)).initFields();
        }
        
        public static final class QualifiedName extends GeneratedMessageLite implements ProtoBuf$QualifiedNameTable$QualifiedNameOrBuilder
        {
            private static final QualifiedName defaultInstance;
            private final ByteString unknownFields;
            public static Parser<QualifiedName> PARSER;
            private int bitField0_;
            private int parentQualifiedName_;
            private int shortName_;
            private Kind kind_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            
            private QualifiedName(final GeneratedMessageLite.Builder builder) {
                super(builder);
                this.memoizedIsInitialized = -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = builder.getUnknownFields();
            }
            
            private QualifiedName(final boolean noInit) {
                this.memoizedIsInitialized = -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = ByteString.EMPTY;
            }
            
            public static QualifiedName getDefaultInstance() {
                return QualifiedName.defaultInstance;
            }
            
            @Override
            public QualifiedName getDefaultInstanceForType() {
                return QualifiedName.defaultInstance;
            }
            
            private QualifiedName(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                                this.parentQualifiedName_ = input.readInt32();
                                continue;
                            }
                            case 16: {
                                this.bitField0_ |= 0x2;
                                this.shortName_ = input.readInt32();
                                continue;
                            }
                            case 24: {
                                final int rawValue = input.readEnum();
                                final Kind value = Kind.valueOf(rawValue);
                                if (value == null) {
                                    unknownFieldsCodedOutput.writeRawVarint32(tag);
                                    unknownFieldsCodedOutput.writeRawVarint32(rawValue);
                                    continue;
                                }
                                this.bitField0_ |= 0x4;
                                this.kind_ = value;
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
            public Parser<QualifiedName> getParserForType() {
                return QualifiedName.PARSER;
            }
            
            public boolean hasParentQualifiedName() {
                return (this.bitField0_ & 0x1) == 0x1;
            }
            
            public int getParentQualifiedName() {
                return this.parentQualifiedName_;
            }
            
            public boolean hasShortName() {
                return (this.bitField0_ & 0x2) == 0x2;
            }
            
            public int getShortName() {
                return this.shortName_;
            }
            
            public boolean hasKind() {
                return (this.bitField0_ & 0x4) == 0x4;
            }
            
            public Kind getKind() {
                return this.kind_;
            }
            
            private void initFields() {
                this.parentQualifiedName_ = -1;
                this.shortName_ = 0;
                this.kind_ = Kind.PACKAGE;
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
                if (!this.hasShortName()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
                this.memoizedIsInitialized = 1;
                return true;
            }
            
            @Override
            public void writeTo(final CodedOutputStream output) throws IOException {
                this.getSerializedSize();
                if ((this.bitField0_ & 0x1) == 0x1) {
                    output.writeInt32(1, this.parentQualifiedName_);
                }
                if ((this.bitField0_ & 0x2) == 0x2) {
                    output.writeInt32(2, this.shortName_);
                }
                if ((this.bitField0_ & 0x4) == 0x4) {
                    output.writeEnum(3, this.kind_.getNumber());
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
                    size += CodedOutputStream.computeInt32Size(1, this.parentQualifiedName_);
                }
                if ((this.bitField0_ & 0x2) == 0x2) {
                    size += CodedOutputStream.computeInt32Size(2, this.shortName_);
                }
                if ((this.bitField0_ & 0x4) == 0x4) {
                    size += CodedOutputStream.computeEnumSize(3, this.kind_.getNumber());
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
            
            public static Builder newBuilder(final QualifiedName prototype) {
                return newBuilder().mergeFrom(prototype);
            }
            
            @Override
            public Builder toBuilder() {
                return newBuilder(this);
            }
            
            static {
                QualifiedName.PARSER = new AbstractParser<QualifiedName>() {
                    @Override
                    public QualifiedName parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                        return new QualifiedName(input, extensionRegistry);
                    }
                };
                (defaultInstance = new QualifiedName(true)).initFields();
            }
            
            public enum Kind implements Internal.EnumLite
            {
                CLASS(0, 0), 
                PACKAGE(1, 1), 
                LOCAL(2, 2);
                
                private static Internal.EnumLiteMap<Kind> internalValueMap;
                private final int value;
                
                @Override
                public final int getNumber() {
                    return this.value;
                }
                
                public static Kind valueOf(final int value) {
                    switch (value) {
                        case 0: {
                            return Kind.CLASS;
                        }
                        case 1: {
                            return Kind.PACKAGE;
                        }
                        case 2: {
                            return Kind.LOCAL;
                        }
                        default: {
                            return null;
                        }
                    }
                }
                
                private Kind(final int index, final int value) {
                    this.value = value;
                }
                
                static {
                    Kind.internalValueMap = new Internal.EnumLiteMap<Kind>() {
                        @Override
                        public Kind findValueByNumber(final int number) {
                            return Kind.valueOf(number);
                        }
                    };
                }
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<QualifiedName, Builder> implements ProtoBuf$QualifiedNameTable$QualifiedNameOrBuilder
            {
                private int bitField0_;
                private int parentQualifiedName_;
                private int shortName_;
                private Kind kind_;
                
                private Builder() {
                    this.parentQualifiedName_ = -1;
                    this.kind_ = Kind.PACKAGE;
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
                public QualifiedName getDefaultInstanceForType() {
                    return QualifiedName.getDefaultInstance();
                }
                
                @Override
                public QualifiedName build() {
                    final QualifiedName result = this.buildPartial();
                    if (!result.isInitialized()) {
                        throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                    }
                    return result;
                }
                
                public QualifiedName buildPartial() {
                    final QualifiedName result = new QualifiedName((GeneratedMessageLite.Builder)this);
                    final int from_bitField0_ = this.bitField0_;
                    int to_bitField0_ = 0;
                    if ((from_bitField0_ & 0x1) == 0x1) {
                        to_bitField0_ |= 0x1;
                    }
                    result.parentQualifiedName_ = this.parentQualifiedName_;
                    if ((from_bitField0_ & 0x2) == 0x2) {
                        to_bitField0_ |= 0x2;
                    }
                    result.shortName_ = this.shortName_;
                    if ((from_bitField0_ & 0x4) == 0x4) {
                        to_bitField0_ |= 0x4;
                    }
                    result.kind_ = this.kind_;
                    result.bitField0_ = to_bitField0_;
                    return result;
                }
                
                @Override
                public Builder mergeFrom(final QualifiedName other) {
                    if (other == QualifiedName.getDefaultInstance()) {
                        return this;
                    }
                    if (other.hasParentQualifiedName()) {
                        this.setParentQualifiedName(other.getParentQualifiedName());
                    }
                    if (other.hasShortName()) {
                        this.setShortName(other.getShortName());
                    }
                    if (other.hasKind()) {
                        this.setKind(other.getKind());
                    }
                    this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                    return this;
                }
                
                @Override
                public final boolean isInitialized() {
                    return this.hasShortName();
                }
                
                @Override
                public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                    QualifiedName parsedMessage = null;
                    try {
                        parsedMessage = QualifiedName.PARSER.parsePartialFrom(input, extensionRegistry);
                    }
                    catch (final InvalidProtocolBufferException e) {
                        parsedMessage = (QualifiedName)e.getUnfinishedMessage();
                        throw e;
                    }
                    finally {
                        if (parsedMessage != null) {
                            this.mergeFrom(parsedMessage);
                        }
                    }
                    return this;
                }
                
                public Builder setParentQualifiedName(final int value) {
                    this.bitField0_ |= 0x1;
                    this.parentQualifiedName_ = value;
                    return this;
                }
                
                public boolean hasShortName() {
                    return (this.bitField0_ & 0x2) == 0x2;
                }
                
                public Builder setShortName(final int value) {
                    this.bitField0_ |= 0x2;
                    this.shortName_ = value;
                    return this;
                }
                
                public Builder setKind(final Kind value) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    this.bitField0_ |= 0x4;
                    this.kind_ = value;
                    return this;
                }
            }
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<QualifiedNameTable, Builder> implements ProtoBuf$QualifiedNameTableOrBuilder
        {
            private int bitField0_;
            private List<QualifiedName> qualifiedName_;
            
            private Builder() {
                this.qualifiedName_ = Collections.emptyList();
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
            public QualifiedNameTable getDefaultInstanceForType() {
                return QualifiedNameTable.getDefaultInstance();
            }
            
            @Override
            public QualifiedNameTable build() {
                final QualifiedNameTable result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public QualifiedNameTable buildPartial() {
                final QualifiedNameTable result = new QualifiedNameTable((GeneratedMessageLite.Builder)this);
                final int from_bitField0_ = this.bitField0_;
                if ((this.bitField0_ & 0x1) == 0x1) {
                    this.qualifiedName_ = Collections.unmodifiableList((List<? extends QualifiedName>)this.qualifiedName_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                result.qualifiedName_ = this.qualifiedName_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final QualifiedNameTable other) {
                if (other == QualifiedNameTable.getDefaultInstance()) {
                    return this;
                }
                if (!other.qualifiedName_.isEmpty()) {
                    if (this.qualifiedName_.isEmpty()) {
                        this.qualifiedName_ = other.qualifiedName_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    }
                    else {
                        this.ensureQualifiedNameIsMutable();
                        this.qualifiedName_.addAll(other.qualifiedName_);
                    }
                }
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                for (int i = 0; i < this.getQualifiedNameCount(); ++i) {
                    if (!this.getQualifiedName(i).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                QualifiedNameTable parsedMessage = null;
                try {
                    parsedMessage = QualifiedNameTable.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (QualifiedNameTable)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            private void ensureQualifiedNameIsMutable() {
                if ((this.bitField0_ & 0x1) != 0x1) {
                    this.qualifiedName_ = new ArrayList<QualifiedName>(this.qualifiedName_);
                    this.bitField0_ |= 0x1;
                }
            }
            
            public int getQualifiedNameCount() {
                return this.qualifiedName_.size();
            }
            
            public QualifiedName getQualifiedName(final int index) {
                return this.qualifiedName_.get(index);
            }
        }
    }
    
    public static final class Annotation extends GeneratedMessageLite implements ProtoBuf$AnnotationOrBuilder
    {
        private static final Annotation defaultInstance;
        private final ByteString unknownFields;
        public static Parser<Annotation> PARSER;
        private int bitField0_;
        private int id_;
        private List<Argument> argument_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private Annotation(final GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private Annotation(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static Annotation getDefaultInstance() {
            return Annotation.defaultInstance;
        }
        
        @Override
        public Annotation getDefaultInstanceForType() {
            return Annotation.defaultInstance;
        }
        
        private Annotation(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                            this.id_ = input.readInt32();
                            continue;
                        }
                        case 18: {
                            if ((mutable_bitField0_ & 0x2) != 0x2) {
                                this.argument_ = new ArrayList<Argument>();
                                mutable_bitField0_ |= 0x2;
                            }
                            this.argument_.add(input.readMessage(Argument.PARSER, extensionRegistry));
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
                if ((mutable_bitField0_ & 0x2) == 0x2) {
                    this.argument_ = Collections.unmodifiableList((List<? extends Argument>)this.argument_);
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
        public Parser<Annotation> getParserForType() {
            return Annotation.PARSER;
        }
        
        public boolean hasId() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public int getId() {
            return this.id_;
        }
        
        public List<Argument> getArgumentList() {
            return this.argument_;
        }
        
        public int getArgumentCount() {
            return this.argument_.size();
        }
        
        public Argument getArgument(final int index) {
            return this.argument_.get(index);
        }
        
        private void initFields() {
            this.id_ = 0;
            this.argument_ = Collections.emptyList();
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
            if (!this.hasId()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            for (int i = 0; i < this.getArgumentCount(); ++i) {
                if (!this.getArgument(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeInt32(1, this.id_);
            }
            for (int i = 0; i < this.argument_.size(); ++i) {
                output.writeMessage(2, this.argument_.get(i));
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
                size += CodedOutputStream.computeInt32Size(1, this.id_);
            }
            for (int i = 0; i < this.argument_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(2, this.argument_.get(i));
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
        
        public static Builder newBuilder(final Annotation prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            Annotation.PARSER = new AbstractParser<Annotation>() {
                @Override
                public Annotation parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new Annotation(input, extensionRegistry);
                }
            };
            (defaultInstance = new Annotation(true)).initFields();
        }
        
        public static final class Argument extends GeneratedMessageLite implements ProtoBuf$Annotation$ArgumentOrBuilder
        {
            private static final Argument defaultInstance;
            private final ByteString unknownFields;
            public static Parser<Argument> PARSER;
            private int bitField0_;
            private int nameId_;
            private Value value_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            
            private Argument(final GeneratedMessageLite.Builder builder) {
                super(builder);
                this.memoizedIsInitialized = -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = builder.getUnknownFields();
            }
            
            private Argument(final boolean noInit) {
                this.memoizedIsInitialized = -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = ByteString.EMPTY;
            }
            
            public static Argument getDefaultInstance() {
                return Argument.defaultInstance;
            }
            
            @Override
            public Argument getDefaultInstanceForType() {
                return Argument.defaultInstance;
            }
            
            private Argument(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                                this.nameId_ = input.readInt32();
                                continue;
                            }
                            case 18: {
                                Value.Builder subBuilder = null;
                                if ((this.bitField0_ & 0x2) == 0x2) {
                                    subBuilder = this.value_.toBuilder();
                                }
                                this.value_ = input.readMessage(Value.PARSER, extensionRegistry);
                                if (subBuilder != null) {
                                    subBuilder.mergeFrom(this.value_);
                                    this.value_ = subBuilder.buildPartial();
                                }
                                this.bitField0_ |= 0x2;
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
            public Parser<Argument> getParserForType() {
                return Argument.PARSER;
            }
            
            public boolean hasNameId() {
                return (this.bitField0_ & 0x1) == 0x1;
            }
            
            public int getNameId() {
                return this.nameId_;
            }
            
            public boolean hasValue() {
                return (this.bitField0_ & 0x2) == 0x2;
            }
            
            public Value getValue() {
                return this.value_;
            }
            
            private void initFields() {
                this.nameId_ = 0;
                this.value_ = Value.getDefaultInstance();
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
                if (!this.hasNameId()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
                if (!this.hasValue()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
                if (!this.getValue().isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
                this.memoizedIsInitialized = 1;
                return true;
            }
            
            @Override
            public void writeTo(final CodedOutputStream output) throws IOException {
                this.getSerializedSize();
                if ((this.bitField0_ & 0x1) == 0x1) {
                    output.writeInt32(1, this.nameId_);
                }
                if ((this.bitField0_ & 0x2) == 0x2) {
                    output.writeMessage(2, this.value_);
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
                    size += CodedOutputStream.computeInt32Size(1, this.nameId_);
                }
                if ((this.bitField0_ & 0x2) == 0x2) {
                    size += CodedOutputStream.computeMessageSize(2, this.value_);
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
            
            public static Builder newBuilder(final Argument prototype) {
                return newBuilder().mergeFrom(prototype);
            }
            
            @Override
            public Builder toBuilder() {
                return newBuilder(this);
            }
            
            static {
                Argument.PARSER = new AbstractParser<Argument>() {
                    @Override
                    public Argument parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                        return new Argument(input, extensionRegistry);
                    }
                };
                (defaultInstance = new Argument(true)).initFields();
            }
            
            public static final class Value extends GeneratedMessageLite implements ProtoBuf$Annotation$Argument$ValueOrBuilder
            {
                private static final Value defaultInstance;
                private final ByteString unknownFields;
                public static Parser<Value> PARSER;
                private int bitField0_;
                private Type type_;
                private long intValue_;
                private float floatValue_;
                private double doubleValue_;
                private int stringValue_;
                private int classId_;
                private int enumValueId_;
                private Annotation annotation_;
                private List<Value> arrayElement_;
                private int arrayDimensionCount_;
                private int flags_;
                private byte memoizedIsInitialized;
                private int memoizedSerializedSize;
                
                private Value(final GeneratedMessageLite.Builder builder) {
                    super(builder);
                    this.memoizedIsInitialized = -1;
                    this.memoizedSerializedSize = -1;
                    this.unknownFields = builder.getUnknownFields();
                }
                
                private Value(final boolean noInit) {
                    this.memoizedIsInitialized = -1;
                    this.memoizedSerializedSize = -1;
                    this.unknownFields = ByteString.EMPTY;
                }
                
                public static Value getDefaultInstance() {
                    return Value.defaultInstance;
                }
                
                @Override
                public Value getDefaultInstanceForType() {
                    return Value.defaultInstance;
                }
                
                private Value(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                                    final int rawValue = input.readEnum();
                                    final Type value = Type.valueOf(rawValue);
                                    if (value == null) {
                                        unknownFieldsCodedOutput.writeRawVarint32(tag);
                                        unknownFieldsCodedOutput.writeRawVarint32(rawValue);
                                        continue;
                                    }
                                    this.bitField0_ |= 0x1;
                                    this.type_ = value;
                                    continue;
                                }
                                case 16: {
                                    this.bitField0_ |= 0x2;
                                    this.intValue_ = input.readSInt64();
                                    continue;
                                }
                                case 29: {
                                    this.bitField0_ |= 0x4;
                                    this.floatValue_ = input.readFloat();
                                    continue;
                                }
                                case 33: {
                                    this.bitField0_ |= 0x8;
                                    this.doubleValue_ = input.readDouble();
                                    continue;
                                }
                                case 40: {
                                    this.bitField0_ |= 0x10;
                                    this.stringValue_ = input.readInt32();
                                    continue;
                                }
                                case 48: {
                                    this.bitField0_ |= 0x20;
                                    this.classId_ = input.readInt32();
                                    continue;
                                }
                                case 56: {
                                    this.bitField0_ |= 0x40;
                                    this.enumValueId_ = input.readInt32();
                                    continue;
                                }
                                case 66: {
                                    Annotation.Builder subBuilder = null;
                                    if ((this.bitField0_ & 0x80) == 0x80) {
                                        subBuilder = this.annotation_.toBuilder();
                                    }
                                    this.annotation_ = input.readMessage(Annotation.PARSER, extensionRegistry);
                                    if (subBuilder != null) {
                                        subBuilder.mergeFrom(this.annotation_);
                                        this.annotation_ = subBuilder.buildPartial();
                                    }
                                    this.bitField0_ |= 0x80;
                                    continue;
                                }
                                case 74: {
                                    if ((mutable_bitField0_ & 0x100) != 0x100) {
                                        this.arrayElement_ = new ArrayList<Value>();
                                        mutable_bitField0_ |= 0x100;
                                    }
                                    this.arrayElement_.add(input.readMessage(Value.PARSER, extensionRegistry));
                                    continue;
                                }
                                case 80: {
                                    this.bitField0_ |= 0x200;
                                    this.flags_ = input.readInt32();
                                    continue;
                                }
                                case 88: {
                                    this.bitField0_ |= 0x100;
                                    this.arrayDimensionCount_ = input.readInt32();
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
                        if ((mutable_bitField0_ & 0x100) == 0x100) {
                            this.arrayElement_ = Collections.unmodifiableList((List<? extends Value>)this.arrayElement_);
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
                public Parser<Value> getParserForType() {
                    return Value.PARSER;
                }
                
                public boolean hasType() {
                    return (this.bitField0_ & 0x1) == 0x1;
                }
                
                public Type getType() {
                    return this.type_;
                }
                
                public boolean hasIntValue() {
                    return (this.bitField0_ & 0x2) == 0x2;
                }
                
                public long getIntValue() {
                    return this.intValue_;
                }
                
                public boolean hasFloatValue() {
                    return (this.bitField0_ & 0x4) == 0x4;
                }
                
                public float getFloatValue() {
                    return this.floatValue_;
                }
                
                public boolean hasDoubleValue() {
                    return (this.bitField0_ & 0x8) == 0x8;
                }
                
                public double getDoubleValue() {
                    return this.doubleValue_;
                }
                
                public boolean hasStringValue() {
                    return (this.bitField0_ & 0x10) == 0x10;
                }
                
                public int getStringValue() {
                    return this.stringValue_;
                }
                
                public boolean hasClassId() {
                    return (this.bitField0_ & 0x20) == 0x20;
                }
                
                public int getClassId() {
                    return this.classId_;
                }
                
                public boolean hasEnumValueId() {
                    return (this.bitField0_ & 0x40) == 0x40;
                }
                
                public int getEnumValueId() {
                    return this.enumValueId_;
                }
                
                public boolean hasAnnotation() {
                    return (this.bitField0_ & 0x80) == 0x80;
                }
                
                public Annotation getAnnotation() {
                    return this.annotation_;
                }
                
                public List<Value> getArrayElementList() {
                    return this.arrayElement_;
                }
                
                public int getArrayElementCount() {
                    return this.arrayElement_.size();
                }
                
                public Value getArrayElement(final int index) {
                    return this.arrayElement_.get(index);
                }
                
                public boolean hasArrayDimensionCount() {
                    return (this.bitField0_ & 0x100) == 0x100;
                }
                
                public int getArrayDimensionCount() {
                    return this.arrayDimensionCount_;
                }
                
                public boolean hasFlags() {
                    return (this.bitField0_ & 0x200) == 0x200;
                }
                
                public int getFlags() {
                    return this.flags_;
                }
                
                private void initFields() {
                    this.type_ = Type.BYTE;
                    this.intValue_ = 0L;
                    this.floatValue_ = 0.0f;
                    this.doubleValue_ = 0.0;
                    this.stringValue_ = 0;
                    this.classId_ = 0;
                    this.enumValueId_ = 0;
                    this.annotation_ = Annotation.getDefaultInstance();
                    this.arrayElement_ = Collections.emptyList();
                    this.arrayDimensionCount_ = 0;
                    this.flags_ = 0;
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
                    if (this.hasAnnotation() && !this.getAnnotation().isInitialized()) {
                        this.memoizedIsInitialized = 0;
                        return false;
                    }
                    for (int i = 0; i < this.getArrayElementCount(); ++i) {
                        if (!this.getArrayElement(i).isInitialized()) {
                            this.memoizedIsInitialized = 0;
                            return false;
                        }
                    }
                    this.memoizedIsInitialized = 1;
                    return true;
                }
                
                @Override
                public void writeTo(final CodedOutputStream output) throws IOException {
                    this.getSerializedSize();
                    if ((this.bitField0_ & 0x1) == 0x1) {
                        output.writeEnum(1, this.type_.getNumber());
                    }
                    if ((this.bitField0_ & 0x2) == 0x2) {
                        output.writeSInt64(2, this.intValue_);
                    }
                    if ((this.bitField0_ & 0x4) == 0x4) {
                        output.writeFloat(3, this.floatValue_);
                    }
                    if ((this.bitField0_ & 0x8) == 0x8) {
                        output.writeDouble(4, this.doubleValue_);
                    }
                    if ((this.bitField0_ & 0x10) == 0x10) {
                        output.writeInt32(5, this.stringValue_);
                    }
                    if ((this.bitField0_ & 0x20) == 0x20) {
                        output.writeInt32(6, this.classId_);
                    }
                    if ((this.bitField0_ & 0x40) == 0x40) {
                        output.writeInt32(7, this.enumValueId_);
                    }
                    if ((this.bitField0_ & 0x80) == 0x80) {
                        output.writeMessage(8, this.annotation_);
                    }
                    for (int i = 0; i < this.arrayElement_.size(); ++i) {
                        output.writeMessage(9, this.arrayElement_.get(i));
                    }
                    if ((this.bitField0_ & 0x200) == 0x200) {
                        output.writeInt32(10, this.flags_);
                    }
                    if ((this.bitField0_ & 0x100) == 0x100) {
                        output.writeInt32(11, this.arrayDimensionCount_);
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
                        size += CodedOutputStream.computeEnumSize(1, this.type_.getNumber());
                    }
                    if ((this.bitField0_ & 0x2) == 0x2) {
                        size += CodedOutputStream.computeSInt64Size(2, this.intValue_);
                    }
                    if ((this.bitField0_ & 0x4) == 0x4) {
                        size += CodedOutputStream.computeFloatSize(3, this.floatValue_);
                    }
                    if ((this.bitField0_ & 0x8) == 0x8) {
                        size += CodedOutputStream.computeDoubleSize(4, this.doubleValue_);
                    }
                    if ((this.bitField0_ & 0x10) == 0x10) {
                        size += CodedOutputStream.computeInt32Size(5, this.stringValue_);
                    }
                    if ((this.bitField0_ & 0x20) == 0x20) {
                        size += CodedOutputStream.computeInt32Size(6, this.classId_);
                    }
                    if ((this.bitField0_ & 0x40) == 0x40) {
                        size += CodedOutputStream.computeInt32Size(7, this.enumValueId_);
                    }
                    if ((this.bitField0_ & 0x80) == 0x80) {
                        size += CodedOutputStream.computeMessageSize(8, this.annotation_);
                    }
                    for (int i = 0; i < this.arrayElement_.size(); ++i) {
                        size += CodedOutputStream.computeMessageSize(9, this.arrayElement_.get(i));
                    }
                    if ((this.bitField0_ & 0x200) == 0x200) {
                        size += CodedOutputStream.computeInt32Size(10, this.flags_);
                    }
                    if ((this.bitField0_ & 0x100) == 0x100) {
                        size += CodedOutputStream.computeInt32Size(11, this.arrayDimensionCount_);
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
                
                public static Builder newBuilder(final Value prototype) {
                    return newBuilder().mergeFrom(prototype);
                }
                
                @Override
                public Builder toBuilder() {
                    return newBuilder(this);
                }
                
                static {
                    Value.PARSER = new AbstractParser<Value>() {
                        @Override
                        public Value parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                            return new Value(input, extensionRegistry);
                        }
                    };
                    (defaultInstance = new Value(true)).initFields();
                }
                
                public enum Type implements Internal.EnumLite
                {
                    BYTE(0, 0), 
                    CHAR(1, 1), 
                    SHORT(2, 2), 
                    INT(3, 3), 
                    LONG(4, 4), 
                    FLOAT(5, 5), 
                    DOUBLE(6, 6), 
                    BOOLEAN(7, 7), 
                    STRING(8, 8), 
                    CLASS(9, 9), 
                    ENUM(10, 10), 
                    ANNOTATION(11, 11), 
                    ARRAY(12, 12);
                    
                    private static Internal.EnumLiteMap<Type> internalValueMap;
                    private final int value;
                    
                    @Override
                    public final int getNumber() {
                        return this.value;
                    }
                    
                    public static Type valueOf(final int value) {
                        switch (value) {
                            case 0: {
                                return Type.BYTE;
                            }
                            case 1: {
                                return Type.CHAR;
                            }
                            case 2: {
                                return Type.SHORT;
                            }
                            case 3: {
                                return Type.INT;
                            }
                            case 4: {
                                return Type.LONG;
                            }
                            case 5: {
                                return Type.FLOAT;
                            }
                            case 6: {
                                return Type.DOUBLE;
                            }
                            case 7: {
                                return Type.BOOLEAN;
                            }
                            case 8: {
                                return Type.STRING;
                            }
                            case 9: {
                                return Type.CLASS;
                            }
                            case 10: {
                                return Type.ENUM;
                            }
                            case 11: {
                                return Type.ANNOTATION;
                            }
                            case 12: {
                                return Type.ARRAY;
                            }
                            default: {
                                return null;
                            }
                        }
                    }
                    
                    private Type(final int index, final int value) {
                        this.value = value;
                    }
                    
                    static {
                        Type.internalValueMap = new Internal.EnumLiteMap<Type>() {
                            @Override
                            public Type findValueByNumber(final int number) {
                                return Type.valueOf(number);
                            }
                        };
                    }
                }
                
                public static final class Builder extends GeneratedMessageLite.Builder<Value, Builder> implements ProtoBuf$Annotation$Argument$ValueOrBuilder
                {
                    private int bitField0_;
                    private Type type_;
                    private long intValue_;
                    private float floatValue_;
                    private double doubleValue_;
                    private int stringValue_;
                    private int classId_;
                    private int enumValueId_;
                    private Annotation annotation_;
                    private List<Value> arrayElement_;
                    private int arrayDimensionCount_;
                    private int flags_;
                    
                    private Builder() {
                        this.type_ = Type.BYTE;
                        this.annotation_ = Annotation.getDefaultInstance();
                        this.arrayElement_ = Collections.emptyList();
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
                    public Value getDefaultInstanceForType() {
                        return Value.getDefaultInstance();
                    }
                    
                    @Override
                    public Value build() {
                        final Value result = this.buildPartial();
                        if (!result.isInitialized()) {
                            throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                        }
                        return result;
                    }
                    
                    public Value buildPartial() {
                        final Value result = new Value((GeneratedMessageLite.Builder)this);
                        final int from_bitField0_ = this.bitField0_;
                        int to_bitField0_ = 0;
                        if ((from_bitField0_ & 0x1) == 0x1) {
                            to_bitField0_ |= 0x1;
                        }
                        result.type_ = this.type_;
                        if ((from_bitField0_ & 0x2) == 0x2) {
                            to_bitField0_ |= 0x2;
                        }
                        result.intValue_ = this.intValue_;
                        if ((from_bitField0_ & 0x4) == 0x4) {
                            to_bitField0_ |= 0x4;
                        }
                        result.floatValue_ = this.floatValue_;
                        if ((from_bitField0_ & 0x8) == 0x8) {
                            to_bitField0_ |= 0x8;
                        }
                        result.doubleValue_ = this.doubleValue_;
                        if ((from_bitField0_ & 0x10) == 0x10) {
                            to_bitField0_ |= 0x10;
                        }
                        result.stringValue_ = this.stringValue_;
                        if ((from_bitField0_ & 0x20) == 0x20) {
                            to_bitField0_ |= 0x20;
                        }
                        result.classId_ = this.classId_;
                        if ((from_bitField0_ & 0x40) == 0x40) {
                            to_bitField0_ |= 0x40;
                        }
                        result.enumValueId_ = this.enumValueId_;
                        if ((from_bitField0_ & 0x80) == 0x80) {
                            to_bitField0_ |= 0x80;
                        }
                        result.annotation_ = this.annotation_;
                        if ((this.bitField0_ & 0x100) == 0x100) {
                            this.arrayElement_ = Collections.unmodifiableList((List<? extends Value>)this.arrayElement_);
                            this.bitField0_ &= 0xFFFFFEFF;
                        }
                        result.arrayElement_ = this.arrayElement_;
                        if ((from_bitField0_ & 0x200) == 0x200) {
                            to_bitField0_ |= 0x100;
                        }
                        result.arrayDimensionCount_ = this.arrayDimensionCount_;
                        if ((from_bitField0_ & 0x400) == 0x400) {
                            to_bitField0_ |= 0x200;
                        }
                        result.flags_ = this.flags_;
                        result.bitField0_ = to_bitField0_;
                        return result;
                    }
                    
                    @Override
                    public Builder mergeFrom(final Value other) {
                        if (other == Value.getDefaultInstance()) {
                            return this;
                        }
                        if (other.hasType()) {
                            this.setType(other.getType());
                        }
                        if (other.hasIntValue()) {
                            this.setIntValue(other.getIntValue());
                        }
                        if (other.hasFloatValue()) {
                            this.setFloatValue(other.getFloatValue());
                        }
                        if (other.hasDoubleValue()) {
                            this.setDoubleValue(other.getDoubleValue());
                        }
                        if (other.hasStringValue()) {
                            this.setStringValue(other.getStringValue());
                        }
                        if (other.hasClassId()) {
                            this.setClassId(other.getClassId());
                        }
                        if (other.hasEnumValueId()) {
                            this.setEnumValueId(other.getEnumValueId());
                        }
                        if (other.hasAnnotation()) {
                            this.mergeAnnotation(other.getAnnotation());
                        }
                        if (!other.arrayElement_.isEmpty()) {
                            if (this.arrayElement_.isEmpty()) {
                                this.arrayElement_ = other.arrayElement_;
                                this.bitField0_ &= 0xFFFFFEFF;
                            }
                            else {
                                this.ensureArrayElementIsMutable();
                                this.arrayElement_.addAll(other.arrayElement_);
                            }
                        }
                        if (other.hasArrayDimensionCount()) {
                            this.setArrayDimensionCount(other.getArrayDimensionCount());
                        }
                        if (other.hasFlags()) {
                            this.setFlags(other.getFlags());
                        }
                        this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                        return this;
                    }
                    
                    @Override
                    public final boolean isInitialized() {
                        if (this.hasAnnotation() && !this.getAnnotation().isInitialized()) {
                            return false;
                        }
                        for (int i = 0; i < this.getArrayElementCount(); ++i) {
                            if (!this.getArrayElement(i).isInitialized()) {
                                return false;
                            }
                        }
                        return true;
                    }
                    
                    @Override
                    public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                        Value parsedMessage = null;
                        try {
                            parsedMessage = Value.PARSER.parsePartialFrom(input, extensionRegistry);
                        }
                        catch (final InvalidProtocolBufferException e) {
                            parsedMessage = (Value)e.getUnfinishedMessage();
                            throw e;
                        }
                        finally {
                            if (parsedMessage != null) {
                                this.mergeFrom(parsedMessage);
                            }
                        }
                        return this;
                    }
                    
                    public Builder setType(final Type value) {
                        if (value == null) {
                            throw new NullPointerException();
                        }
                        this.bitField0_ |= 0x1;
                        this.type_ = value;
                        return this;
                    }
                    
                    public Builder setIntValue(final long value) {
                        this.bitField0_ |= 0x2;
                        this.intValue_ = value;
                        return this;
                    }
                    
                    public Builder setFloatValue(final float value) {
                        this.bitField0_ |= 0x4;
                        this.floatValue_ = value;
                        return this;
                    }
                    
                    public Builder setDoubleValue(final double value) {
                        this.bitField0_ |= 0x8;
                        this.doubleValue_ = value;
                        return this;
                    }
                    
                    public Builder setStringValue(final int value) {
                        this.bitField0_ |= 0x10;
                        this.stringValue_ = value;
                        return this;
                    }
                    
                    public Builder setClassId(final int value) {
                        this.bitField0_ |= 0x20;
                        this.classId_ = value;
                        return this;
                    }
                    
                    public Builder setEnumValueId(final int value) {
                        this.bitField0_ |= 0x40;
                        this.enumValueId_ = value;
                        return this;
                    }
                    
                    public boolean hasAnnotation() {
                        return (this.bitField0_ & 0x80) == 0x80;
                    }
                    
                    public Annotation getAnnotation() {
                        return this.annotation_;
                    }
                    
                    public Builder mergeAnnotation(final Annotation value) {
                        if ((this.bitField0_ & 0x80) == 0x80 && this.annotation_ != Annotation.getDefaultInstance()) {
                            this.annotation_ = Annotation.newBuilder(this.annotation_).mergeFrom(value).buildPartial();
                        }
                        else {
                            this.annotation_ = value;
                        }
                        this.bitField0_ |= 0x80;
                        return this;
                    }
                    
                    private void ensureArrayElementIsMutable() {
                        if ((this.bitField0_ & 0x100) != 0x100) {
                            this.arrayElement_ = new ArrayList<Value>(this.arrayElement_);
                            this.bitField0_ |= 0x100;
                        }
                    }
                    
                    public int getArrayElementCount() {
                        return this.arrayElement_.size();
                    }
                    
                    public Value getArrayElement(final int index) {
                        return this.arrayElement_.get(index);
                    }
                    
                    public Builder setArrayDimensionCount(final int value) {
                        this.bitField0_ |= 0x200;
                        this.arrayDimensionCount_ = value;
                        return this;
                    }
                    
                    public Builder setFlags(final int value) {
                        this.bitField0_ |= 0x400;
                        this.flags_ = value;
                        return this;
                    }
                }
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<Argument, Builder> implements ProtoBuf$Annotation$ArgumentOrBuilder
            {
                private int bitField0_;
                private int nameId_;
                private Value value_;
                
                private Builder() {
                    this.value_ = Value.getDefaultInstance();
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
                public Argument getDefaultInstanceForType() {
                    return Argument.getDefaultInstance();
                }
                
                @Override
                public Argument build() {
                    final Argument result = this.buildPartial();
                    if (!result.isInitialized()) {
                        throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                    }
                    return result;
                }
                
                public Argument buildPartial() {
                    final Argument result = new Argument((GeneratedMessageLite.Builder)this);
                    final int from_bitField0_ = this.bitField0_;
                    int to_bitField0_ = 0;
                    if ((from_bitField0_ & 0x1) == 0x1) {
                        to_bitField0_ |= 0x1;
                    }
                    result.nameId_ = this.nameId_;
                    if ((from_bitField0_ & 0x2) == 0x2) {
                        to_bitField0_ |= 0x2;
                    }
                    result.value_ = this.value_;
                    result.bitField0_ = to_bitField0_;
                    return result;
                }
                
                @Override
                public Builder mergeFrom(final Argument other) {
                    if (other == Argument.getDefaultInstance()) {
                        return this;
                    }
                    if (other.hasNameId()) {
                        this.setNameId(other.getNameId());
                    }
                    if (other.hasValue()) {
                        this.mergeValue(other.getValue());
                    }
                    this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                    return this;
                }
                
                @Override
                public final boolean isInitialized() {
                    return this.hasNameId() && this.hasValue() && this.getValue().isInitialized();
                }
                
                @Override
                public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                    Argument parsedMessage = null;
                    try {
                        parsedMessage = Argument.PARSER.parsePartialFrom(input, extensionRegistry);
                    }
                    catch (final InvalidProtocolBufferException e) {
                        parsedMessage = (Argument)e.getUnfinishedMessage();
                        throw e;
                    }
                    finally {
                        if (parsedMessage != null) {
                            this.mergeFrom(parsedMessage);
                        }
                    }
                    return this;
                }
                
                public boolean hasNameId() {
                    return (this.bitField0_ & 0x1) == 0x1;
                }
                
                public Builder setNameId(final int value) {
                    this.bitField0_ |= 0x1;
                    this.nameId_ = value;
                    return this;
                }
                
                public boolean hasValue() {
                    return (this.bitField0_ & 0x2) == 0x2;
                }
                
                public Value getValue() {
                    return this.value_;
                }
                
                public Builder mergeValue(final Value value) {
                    if ((this.bitField0_ & 0x2) == 0x2 && this.value_ != Value.getDefaultInstance()) {
                        this.value_ = Value.newBuilder(this.value_).mergeFrom(value).buildPartial();
                    }
                    else {
                        this.value_ = value;
                    }
                    this.bitField0_ |= 0x2;
                    return this;
                }
            }
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<Annotation, Builder> implements ProtoBuf$AnnotationOrBuilder
        {
            private int bitField0_;
            private int id_;
            private List<Argument> argument_;
            
            private Builder() {
                this.argument_ = Collections.emptyList();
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
            public Annotation getDefaultInstanceForType() {
                return Annotation.getDefaultInstance();
            }
            
            @Override
            public Annotation build() {
                final Annotation result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public Annotation buildPartial() {
                final Annotation result = new Annotation((GeneratedMessageLite.Builder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 0x1) == 0x1) {
                    to_bitField0_ |= 0x1;
                }
                result.id_ = this.id_;
                if ((this.bitField0_ & 0x2) == 0x2) {
                    this.argument_ = Collections.unmodifiableList((List<? extends Argument>)this.argument_);
                    this.bitField0_ &= 0xFFFFFFFD;
                }
                result.argument_ = this.argument_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final Annotation other) {
                if (other == Annotation.getDefaultInstance()) {
                    return this;
                }
                if (other.hasId()) {
                    this.setId(other.getId());
                }
                if (!other.argument_.isEmpty()) {
                    if (this.argument_.isEmpty()) {
                        this.argument_ = other.argument_;
                        this.bitField0_ &= 0xFFFFFFFD;
                    }
                    else {
                        this.ensureArgumentIsMutable();
                        this.argument_.addAll(other.argument_);
                    }
                }
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                if (!this.hasId()) {
                    return false;
                }
                for (int i = 0; i < this.getArgumentCount(); ++i) {
                    if (!this.getArgument(i).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                Annotation parsedMessage = null;
                try {
                    parsedMessage = Annotation.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (Annotation)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            public boolean hasId() {
                return (this.bitField0_ & 0x1) == 0x1;
            }
            
            public Builder setId(final int value) {
                this.bitField0_ |= 0x1;
                this.id_ = value;
                return this;
            }
            
            private void ensureArgumentIsMutable() {
                if ((this.bitField0_ & 0x2) != 0x2) {
                    this.argument_ = new ArrayList<Argument>(this.argument_);
                    this.bitField0_ |= 0x2;
                }
            }
            
            public int getArgumentCount() {
                return this.argument_.size();
            }
            
            public Argument getArgument(final int index) {
                return this.argument_.get(index);
            }
        }
    }
    
    public static final class Type extends ExtendableMessage<Type> implements ProtoBuf$TypeOrBuilder
    {
        private static final Type defaultInstance;
        private final ByteString unknownFields;
        public static Parser<Type> PARSER;
        private int bitField0_;
        private List<Argument> argument_;
        private boolean nullable_;
        private int flexibleTypeCapabilitiesId_;
        private Type flexibleUpperBound_;
        private int flexibleUpperBoundId_;
        private int className_;
        private int typeParameter_;
        private int typeParameterName_;
        private int typeAliasName_;
        private Type outerType_;
        private int outerTypeId_;
        private Type abbreviatedType_;
        private int abbreviatedTypeId_;
        private int flags_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private Type(final ExtendableBuilder<Type, ?> builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private Type(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static Type getDefaultInstance() {
            return Type.defaultInstance;
        }
        
        @Override
        public Type getDefaultInstanceForType() {
            return Type.defaultInstance;
        }
        
        private Type(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                            this.bitField0_ |= 0x1000;
                            this.flags_ = input.readInt32();
                            continue;
                        }
                        case 18: {
                            if ((mutable_bitField0_ & 0x1) != 0x1) {
                                this.argument_ = new ArrayList<Argument>();
                                mutable_bitField0_ |= 0x1;
                            }
                            this.argument_.add(input.readMessage(Argument.PARSER, extensionRegistry));
                            continue;
                        }
                        case 24: {
                            this.bitField0_ |= 0x1;
                            this.nullable_ = input.readBool();
                            continue;
                        }
                        case 32: {
                            this.bitField0_ |= 0x2;
                            this.flexibleTypeCapabilitiesId_ = input.readInt32();
                            continue;
                        }
                        case 42: {
                            Builder subBuilder = null;
                            if ((this.bitField0_ & 0x4) == 0x4) {
                                subBuilder = this.flexibleUpperBound_.toBuilder();
                            }
                            this.flexibleUpperBound_ = input.readMessage(Type.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(this.flexibleUpperBound_);
                                this.flexibleUpperBound_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 0x4;
                            continue;
                        }
                        case 48: {
                            this.bitField0_ |= 0x10;
                            this.className_ = input.readInt32();
                            continue;
                        }
                        case 56: {
                            this.bitField0_ |= 0x20;
                            this.typeParameter_ = input.readInt32();
                            continue;
                        }
                        case 64: {
                            this.bitField0_ |= 0x8;
                            this.flexibleUpperBoundId_ = input.readInt32();
                            continue;
                        }
                        case 72: {
                            this.bitField0_ |= 0x40;
                            this.typeParameterName_ = input.readInt32();
                            continue;
                        }
                        case 82: {
                            Builder subBuilder = null;
                            if ((this.bitField0_ & 0x100) == 0x100) {
                                subBuilder = this.outerType_.toBuilder();
                            }
                            this.outerType_ = input.readMessage(Type.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(this.outerType_);
                                this.outerType_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 0x100;
                            continue;
                        }
                        case 88: {
                            this.bitField0_ |= 0x200;
                            this.outerTypeId_ = input.readInt32();
                            continue;
                        }
                        case 96: {
                            this.bitField0_ |= 0x80;
                            this.typeAliasName_ = input.readInt32();
                            continue;
                        }
                        case 106: {
                            Builder subBuilder = null;
                            if ((this.bitField0_ & 0x400) == 0x400) {
                                subBuilder = this.abbreviatedType_.toBuilder();
                            }
                            this.abbreviatedType_ = input.readMessage(Type.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(this.abbreviatedType_);
                                this.abbreviatedType_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 0x400;
                            continue;
                        }
                        case 112: {
                            this.bitField0_ |= 0x800;
                            this.abbreviatedTypeId_ = input.readInt32();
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
                    this.argument_ = Collections.unmodifiableList((List<? extends Argument>)this.argument_);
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
        public Parser<Type> getParserForType() {
            return Type.PARSER;
        }
        
        public List<Argument> getArgumentList() {
            return this.argument_;
        }
        
        public int getArgumentCount() {
            return this.argument_.size();
        }
        
        public Argument getArgument(final int index) {
            return this.argument_.get(index);
        }
        
        public boolean hasNullable() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public boolean getNullable() {
            return this.nullable_;
        }
        
        public boolean hasFlexibleTypeCapabilitiesId() {
            return (this.bitField0_ & 0x2) == 0x2;
        }
        
        public int getFlexibleTypeCapabilitiesId() {
            return this.flexibleTypeCapabilitiesId_;
        }
        
        public boolean hasFlexibleUpperBound() {
            return (this.bitField0_ & 0x4) == 0x4;
        }
        
        public Type getFlexibleUpperBound() {
            return this.flexibleUpperBound_;
        }
        
        public boolean hasFlexibleUpperBoundId() {
            return (this.bitField0_ & 0x8) == 0x8;
        }
        
        public int getFlexibleUpperBoundId() {
            return this.flexibleUpperBoundId_;
        }
        
        public boolean hasClassName() {
            return (this.bitField0_ & 0x10) == 0x10;
        }
        
        public int getClassName() {
            return this.className_;
        }
        
        public boolean hasTypeParameter() {
            return (this.bitField0_ & 0x20) == 0x20;
        }
        
        public int getTypeParameter() {
            return this.typeParameter_;
        }
        
        public boolean hasTypeParameterName() {
            return (this.bitField0_ & 0x40) == 0x40;
        }
        
        public int getTypeParameterName() {
            return this.typeParameterName_;
        }
        
        public boolean hasTypeAliasName() {
            return (this.bitField0_ & 0x80) == 0x80;
        }
        
        public int getTypeAliasName() {
            return this.typeAliasName_;
        }
        
        public boolean hasOuterType() {
            return (this.bitField0_ & 0x100) == 0x100;
        }
        
        public Type getOuterType() {
            return this.outerType_;
        }
        
        public boolean hasOuterTypeId() {
            return (this.bitField0_ & 0x200) == 0x200;
        }
        
        public int getOuterTypeId() {
            return this.outerTypeId_;
        }
        
        public boolean hasAbbreviatedType() {
            return (this.bitField0_ & 0x400) == 0x400;
        }
        
        public Type getAbbreviatedType() {
            return this.abbreviatedType_;
        }
        
        public boolean hasAbbreviatedTypeId() {
            return (this.bitField0_ & 0x800) == 0x800;
        }
        
        public int getAbbreviatedTypeId() {
            return this.abbreviatedTypeId_;
        }
        
        public boolean hasFlags() {
            return (this.bitField0_ & 0x1000) == 0x1000;
        }
        
        public int getFlags() {
            return this.flags_;
        }
        
        private void initFields() {
            this.argument_ = Collections.emptyList();
            this.nullable_ = false;
            this.flexibleTypeCapabilitiesId_ = 0;
            this.flexibleUpperBound_ = getDefaultInstance();
            this.flexibleUpperBoundId_ = 0;
            this.className_ = 0;
            this.typeParameter_ = 0;
            this.typeParameterName_ = 0;
            this.typeAliasName_ = 0;
            this.outerType_ = getDefaultInstance();
            this.outerTypeId_ = 0;
            this.abbreviatedType_ = getDefaultInstance();
            this.abbreviatedTypeId_ = 0;
            this.flags_ = 0;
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
            for (int i = 0; i < this.getArgumentCount(); ++i) {
                if (!this.getArgument(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            if (this.hasFlexibleUpperBound() && !this.getFlexibleUpperBound().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (this.hasOuterType() && !this.getOuterType().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (this.hasAbbreviatedType() && !this.getAbbreviatedType().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (!this.extensionsAreInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            final ExtensionWriter extensionWriter = this.newExtensionWriter();
            if ((this.bitField0_ & 0x1000) == 0x1000) {
                output.writeInt32(1, this.flags_);
            }
            for (int i = 0; i < this.argument_.size(); ++i) {
                output.writeMessage(2, this.argument_.get(i));
            }
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeBool(3, this.nullable_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                output.writeInt32(4, this.flexibleTypeCapabilitiesId_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                output.writeMessage(5, this.flexibleUpperBound_);
            }
            if ((this.bitField0_ & 0x10) == 0x10) {
                output.writeInt32(6, this.className_);
            }
            if ((this.bitField0_ & 0x20) == 0x20) {
                output.writeInt32(7, this.typeParameter_);
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                output.writeInt32(8, this.flexibleUpperBoundId_);
            }
            if ((this.bitField0_ & 0x40) == 0x40) {
                output.writeInt32(9, this.typeParameterName_);
            }
            if ((this.bitField0_ & 0x100) == 0x100) {
                output.writeMessage(10, this.outerType_);
            }
            if ((this.bitField0_ & 0x200) == 0x200) {
                output.writeInt32(11, this.outerTypeId_);
            }
            if ((this.bitField0_ & 0x80) == 0x80) {
                output.writeInt32(12, this.typeAliasName_);
            }
            if ((this.bitField0_ & 0x400) == 0x400) {
                output.writeMessage(13, this.abbreviatedType_);
            }
            if ((this.bitField0_ & 0x800) == 0x800) {
                output.writeInt32(14, this.abbreviatedTypeId_);
            }
            extensionWriter.writeUntil(200, output);
            output.writeRawBytes(this.unknownFields);
        }
        
        @Override
        public int getSerializedSize() {
            int size = this.memoizedSerializedSize;
            if (size != -1) {
                return size;
            }
            size = 0;
            if ((this.bitField0_ & 0x1000) == 0x1000) {
                size += CodedOutputStream.computeInt32Size(1, this.flags_);
            }
            for (int i = 0; i < this.argument_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(2, this.argument_.get(i));
            }
            if ((this.bitField0_ & 0x1) == 0x1) {
                size += CodedOutputStream.computeBoolSize(3, this.nullable_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                size += CodedOutputStream.computeInt32Size(4, this.flexibleTypeCapabilitiesId_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                size += CodedOutputStream.computeMessageSize(5, this.flexibleUpperBound_);
            }
            if ((this.bitField0_ & 0x10) == 0x10) {
                size += CodedOutputStream.computeInt32Size(6, this.className_);
            }
            if ((this.bitField0_ & 0x20) == 0x20) {
                size += CodedOutputStream.computeInt32Size(7, this.typeParameter_);
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                size += CodedOutputStream.computeInt32Size(8, this.flexibleUpperBoundId_);
            }
            if ((this.bitField0_ & 0x40) == 0x40) {
                size += CodedOutputStream.computeInt32Size(9, this.typeParameterName_);
            }
            if ((this.bitField0_ & 0x100) == 0x100) {
                size += CodedOutputStream.computeMessageSize(10, this.outerType_);
            }
            if ((this.bitField0_ & 0x200) == 0x200) {
                size += CodedOutputStream.computeInt32Size(11, this.outerTypeId_);
            }
            if ((this.bitField0_ & 0x80) == 0x80) {
                size += CodedOutputStream.computeInt32Size(12, this.typeAliasName_);
            }
            if ((this.bitField0_ & 0x400) == 0x400) {
                size += CodedOutputStream.computeMessageSize(13, this.abbreviatedType_);
            }
            if ((this.bitField0_ & 0x800) == 0x800) {
                size += CodedOutputStream.computeInt32Size(14, this.abbreviatedTypeId_);
            }
            size += this.extensionsSerializedSize();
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
        
        public static Builder newBuilder(final Type prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            Type.PARSER = new AbstractParser<Type>() {
                @Override
                public Type parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new Type(input, extensionRegistry);
                }
            };
            (defaultInstance = new Type(true)).initFields();
        }
        
        public static final class Argument extends GeneratedMessageLite implements ProtoBuf$Type$ArgumentOrBuilder
        {
            private static final Argument defaultInstance;
            private final ByteString unknownFields;
            public static Parser<Argument> PARSER;
            private int bitField0_;
            private Projection projection_;
            private Type type_;
            private int typeId_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            
            private Argument(final GeneratedMessageLite.Builder builder) {
                super(builder);
                this.memoizedIsInitialized = -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = builder.getUnknownFields();
            }
            
            private Argument(final boolean noInit) {
                this.memoizedIsInitialized = -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = ByteString.EMPTY;
            }
            
            public static Argument getDefaultInstance() {
                return Argument.defaultInstance;
            }
            
            @Override
            public Argument getDefaultInstanceForType() {
                return Argument.defaultInstance;
            }
            
            private Argument(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                                final int rawValue = input.readEnum();
                                final Projection value = Projection.valueOf(rawValue);
                                if (value == null) {
                                    unknownFieldsCodedOutput.writeRawVarint32(tag);
                                    unknownFieldsCodedOutput.writeRawVarint32(rawValue);
                                    continue;
                                }
                                this.bitField0_ |= 0x1;
                                this.projection_ = value;
                                continue;
                            }
                            case 18: {
                                Type.Builder subBuilder = null;
                                if ((this.bitField0_ & 0x2) == 0x2) {
                                    subBuilder = this.type_.toBuilder();
                                }
                                this.type_ = input.readMessage(Type.PARSER, extensionRegistry);
                                if (subBuilder != null) {
                                    subBuilder.mergeFrom(this.type_);
                                    this.type_ = subBuilder.buildPartial();
                                }
                                this.bitField0_ |= 0x2;
                                continue;
                            }
                            case 24: {
                                this.bitField0_ |= 0x4;
                                this.typeId_ = input.readInt32();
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
            public Parser<Argument> getParserForType() {
                return Argument.PARSER;
            }
            
            public boolean hasProjection() {
                return (this.bitField0_ & 0x1) == 0x1;
            }
            
            public Projection getProjection() {
                return this.projection_;
            }
            
            public boolean hasType() {
                return (this.bitField0_ & 0x2) == 0x2;
            }
            
            public Type getType() {
                return this.type_;
            }
            
            public boolean hasTypeId() {
                return (this.bitField0_ & 0x4) == 0x4;
            }
            
            public int getTypeId() {
                return this.typeId_;
            }
            
            private void initFields() {
                this.projection_ = Projection.INV;
                this.type_ = Type.getDefaultInstance();
                this.typeId_ = 0;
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
                if (this.hasType() && !this.getType().isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
                this.memoizedIsInitialized = 1;
                return true;
            }
            
            @Override
            public void writeTo(final CodedOutputStream output) throws IOException {
                this.getSerializedSize();
                if ((this.bitField0_ & 0x1) == 0x1) {
                    output.writeEnum(1, this.projection_.getNumber());
                }
                if ((this.bitField0_ & 0x2) == 0x2) {
                    output.writeMessage(2, this.type_);
                }
                if ((this.bitField0_ & 0x4) == 0x4) {
                    output.writeInt32(3, this.typeId_);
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
                    size += CodedOutputStream.computeEnumSize(1, this.projection_.getNumber());
                }
                if ((this.bitField0_ & 0x2) == 0x2) {
                    size += CodedOutputStream.computeMessageSize(2, this.type_);
                }
                if ((this.bitField0_ & 0x4) == 0x4) {
                    size += CodedOutputStream.computeInt32Size(3, this.typeId_);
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
            
            public static Builder newBuilder(final Argument prototype) {
                return newBuilder().mergeFrom(prototype);
            }
            
            @Override
            public Builder toBuilder() {
                return newBuilder(this);
            }
            
            static {
                Argument.PARSER = new AbstractParser<Argument>() {
                    @Override
                    public Argument parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                        return new Argument(input, extensionRegistry);
                    }
                };
                (defaultInstance = new Argument(true)).initFields();
            }
            
            public enum Projection implements Internal.EnumLite
            {
                IN(0, 0), 
                OUT(1, 1), 
                INV(2, 2), 
                STAR(3, 3);
                
                private static Internal.EnumLiteMap<Projection> internalValueMap;
                private final int value;
                
                @Override
                public final int getNumber() {
                    return this.value;
                }
                
                public static Projection valueOf(final int value) {
                    switch (value) {
                        case 0: {
                            return Projection.IN;
                        }
                        case 1: {
                            return Projection.OUT;
                        }
                        case 2: {
                            return Projection.INV;
                        }
                        case 3: {
                            return Projection.STAR;
                        }
                        default: {
                            return null;
                        }
                    }
                }
                
                private Projection(final int index, final int value) {
                    this.value = value;
                }
                
                static {
                    Projection.internalValueMap = new Internal.EnumLiteMap<Projection>() {
                        @Override
                        public Projection findValueByNumber(final int number) {
                            return Projection.valueOf(number);
                        }
                    };
                }
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<Argument, Builder> implements ProtoBuf$Type$ArgumentOrBuilder
            {
                private int bitField0_;
                private Projection projection_;
                private Type type_;
                private int typeId_;
                
                private Builder() {
                    this.projection_ = Projection.INV;
                    this.type_ = Type.getDefaultInstance();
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
                public Argument getDefaultInstanceForType() {
                    return Argument.getDefaultInstance();
                }
                
                @Override
                public Argument build() {
                    final Argument result = this.buildPartial();
                    if (!result.isInitialized()) {
                        throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                    }
                    return result;
                }
                
                public Argument buildPartial() {
                    final Argument result = new Argument((GeneratedMessageLite.Builder)this);
                    final int from_bitField0_ = this.bitField0_;
                    int to_bitField0_ = 0;
                    if ((from_bitField0_ & 0x1) == 0x1) {
                        to_bitField0_ |= 0x1;
                    }
                    result.projection_ = this.projection_;
                    if ((from_bitField0_ & 0x2) == 0x2) {
                        to_bitField0_ |= 0x2;
                    }
                    result.type_ = this.type_;
                    if ((from_bitField0_ & 0x4) == 0x4) {
                        to_bitField0_ |= 0x4;
                    }
                    result.typeId_ = this.typeId_;
                    result.bitField0_ = to_bitField0_;
                    return result;
                }
                
                @Override
                public Builder mergeFrom(final Argument other) {
                    if (other == Argument.getDefaultInstance()) {
                        return this;
                    }
                    if (other.hasProjection()) {
                        this.setProjection(other.getProjection());
                    }
                    if (other.hasType()) {
                        this.mergeType(other.getType());
                    }
                    if (other.hasTypeId()) {
                        this.setTypeId(other.getTypeId());
                    }
                    this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                    return this;
                }
                
                @Override
                public final boolean isInitialized() {
                    return !this.hasType() || this.getType().isInitialized();
                }
                
                @Override
                public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                    Argument parsedMessage = null;
                    try {
                        parsedMessage = Argument.PARSER.parsePartialFrom(input, extensionRegistry);
                    }
                    catch (final InvalidProtocolBufferException e) {
                        parsedMessage = (Argument)e.getUnfinishedMessage();
                        throw e;
                    }
                    finally {
                        if (parsedMessage != null) {
                            this.mergeFrom(parsedMessage);
                        }
                    }
                    return this;
                }
                
                public Builder setProjection(final Projection value) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    this.bitField0_ |= 0x1;
                    this.projection_ = value;
                    return this;
                }
                
                public boolean hasType() {
                    return (this.bitField0_ & 0x2) == 0x2;
                }
                
                public Type getType() {
                    return this.type_;
                }
                
                public Builder mergeType(final Type value) {
                    if ((this.bitField0_ & 0x2) == 0x2 && this.type_ != Type.getDefaultInstance()) {
                        this.type_ = Type.newBuilder(this.type_).mergeFrom(value).buildPartial();
                    }
                    else {
                        this.type_ = value;
                    }
                    this.bitField0_ |= 0x2;
                    return this;
                }
                
                public Builder setTypeId(final int value) {
                    this.bitField0_ |= 0x4;
                    this.typeId_ = value;
                    return this;
                }
            }
        }
        
        public static final class Builder extends ExtendableBuilder<Type, Builder> implements ProtoBuf$TypeOrBuilder
        {
            private int bitField0_;
            private List<Argument> argument_;
            private boolean nullable_;
            private int flexibleTypeCapabilitiesId_;
            private Type flexibleUpperBound_;
            private int flexibleUpperBoundId_;
            private int className_;
            private int typeParameter_;
            private int typeParameterName_;
            private int typeAliasName_;
            private Type outerType_;
            private int outerTypeId_;
            private Type abbreviatedType_;
            private int abbreviatedTypeId_;
            private int flags_;
            
            private Builder() {
                this.argument_ = Collections.emptyList();
                this.flexibleUpperBound_ = Type.getDefaultInstance();
                this.outerType_ = Type.getDefaultInstance();
                this.abbreviatedType_ = Type.getDefaultInstance();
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
            public Type getDefaultInstanceForType() {
                return Type.getDefaultInstance();
            }
            
            @Override
            public Type build() {
                final Type result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public Type buildPartial() {
                final Type result = new Type((ExtendableBuilder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((this.bitField0_ & 0x1) == 0x1) {
                    this.argument_ = Collections.unmodifiableList((List<? extends Argument>)this.argument_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                result.argument_ = this.argument_;
                if ((from_bitField0_ & 0x2) == 0x2) {
                    to_bitField0_ |= 0x1;
                }
                result.nullable_ = this.nullable_;
                if ((from_bitField0_ & 0x4) == 0x4) {
                    to_bitField0_ |= 0x2;
                }
                result.flexibleTypeCapabilitiesId_ = this.flexibleTypeCapabilitiesId_;
                if ((from_bitField0_ & 0x8) == 0x8) {
                    to_bitField0_ |= 0x4;
                }
                result.flexibleUpperBound_ = this.flexibleUpperBound_;
                if ((from_bitField0_ & 0x10) == 0x10) {
                    to_bitField0_ |= 0x8;
                }
                result.flexibleUpperBoundId_ = this.flexibleUpperBoundId_;
                if ((from_bitField0_ & 0x20) == 0x20) {
                    to_bitField0_ |= 0x10;
                }
                result.className_ = this.className_;
                if ((from_bitField0_ & 0x40) == 0x40) {
                    to_bitField0_ |= 0x20;
                }
                result.typeParameter_ = this.typeParameter_;
                if ((from_bitField0_ & 0x80) == 0x80) {
                    to_bitField0_ |= 0x40;
                }
                result.typeParameterName_ = this.typeParameterName_;
                if ((from_bitField0_ & 0x100) == 0x100) {
                    to_bitField0_ |= 0x80;
                }
                result.typeAliasName_ = this.typeAliasName_;
                if ((from_bitField0_ & 0x200) == 0x200) {
                    to_bitField0_ |= 0x100;
                }
                result.outerType_ = this.outerType_;
                if ((from_bitField0_ & 0x400) == 0x400) {
                    to_bitField0_ |= 0x200;
                }
                result.outerTypeId_ = this.outerTypeId_;
                if ((from_bitField0_ & 0x800) == 0x800) {
                    to_bitField0_ |= 0x400;
                }
                result.abbreviatedType_ = this.abbreviatedType_;
                if ((from_bitField0_ & 0x1000) == 0x1000) {
                    to_bitField0_ |= 0x800;
                }
                result.abbreviatedTypeId_ = this.abbreviatedTypeId_;
                if ((from_bitField0_ & 0x2000) == 0x2000) {
                    to_bitField0_ |= 0x1000;
                }
                result.flags_ = this.flags_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final Type other) {
                if (other == Type.getDefaultInstance()) {
                    return this;
                }
                if (!other.argument_.isEmpty()) {
                    if (this.argument_.isEmpty()) {
                        this.argument_ = other.argument_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    }
                    else {
                        this.ensureArgumentIsMutable();
                        this.argument_.addAll(other.argument_);
                    }
                }
                if (other.hasNullable()) {
                    this.setNullable(other.getNullable());
                }
                if (other.hasFlexibleTypeCapabilitiesId()) {
                    this.setFlexibleTypeCapabilitiesId(other.getFlexibleTypeCapabilitiesId());
                }
                if (other.hasFlexibleUpperBound()) {
                    this.mergeFlexibleUpperBound(other.getFlexibleUpperBound());
                }
                if (other.hasFlexibleUpperBoundId()) {
                    this.setFlexibleUpperBoundId(other.getFlexibleUpperBoundId());
                }
                if (other.hasClassName()) {
                    this.setClassName(other.getClassName());
                }
                if (other.hasTypeParameter()) {
                    this.setTypeParameter(other.getTypeParameter());
                }
                if (other.hasTypeParameterName()) {
                    this.setTypeParameterName(other.getTypeParameterName());
                }
                if (other.hasTypeAliasName()) {
                    this.setTypeAliasName(other.getTypeAliasName());
                }
                if (other.hasOuterType()) {
                    this.mergeOuterType(other.getOuterType());
                }
                if (other.hasOuterTypeId()) {
                    this.setOuterTypeId(other.getOuterTypeId());
                }
                if (other.hasAbbreviatedType()) {
                    this.mergeAbbreviatedType(other.getAbbreviatedType());
                }
                if (other.hasAbbreviatedTypeId()) {
                    this.setAbbreviatedTypeId(other.getAbbreviatedTypeId());
                }
                if (other.hasFlags()) {
                    this.setFlags(other.getFlags());
                }
                ((ExtendableBuilder<Type, BuilderType>)this).mergeExtensionFields(other);
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                for (int i = 0; i < this.getArgumentCount(); ++i) {
                    if (!this.getArgument(i).isInitialized()) {
                        return false;
                    }
                }
                return (!this.hasFlexibleUpperBound() || this.getFlexibleUpperBound().isInitialized()) && (!this.hasOuterType() || this.getOuterType().isInitialized()) && (!this.hasAbbreviatedType() || this.getAbbreviatedType().isInitialized()) && this.extensionsAreInitialized();
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                Type parsedMessage = null;
                try {
                    parsedMessage = Type.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (Type)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            private void ensureArgumentIsMutable() {
                if ((this.bitField0_ & 0x1) != 0x1) {
                    this.argument_ = new ArrayList<Argument>(this.argument_);
                    this.bitField0_ |= 0x1;
                }
            }
            
            public int getArgumentCount() {
                return this.argument_.size();
            }
            
            public Argument getArgument(final int index) {
                return this.argument_.get(index);
            }
            
            public Builder setNullable(final boolean value) {
                this.bitField0_ |= 0x2;
                this.nullable_ = value;
                return this;
            }
            
            public Builder setFlexibleTypeCapabilitiesId(final int value) {
                this.bitField0_ |= 0x4;
                this.flexibleTypeCapabilitiesId_ = value;
                return this;
            }
            
            public boolean hasFlexibleUpperBound() {
                return (this.bitField0_ & 0x8) == 0x8;
            }
            
            public Type getFlexibleUpperBound() {
                return this.flexibleUpperBound_;
            }
            
            public Builder mergeFlexibleUpperBound(final Type value) {
                if ((this.bitField0_ & 0x8) == 0x8 && this.flexibleUpperBound_ != Type.getDefaultInstance()) {
                    this.flexibleUpperBound_ = Type.newBuilder(this.flexibleUpperBound_).mergeFrom(value).buildPartial();
                }
                else {
                    this.flexibleUpperBound_ = value;
                }
                this.bitField0_ |= 0x8;
                return this;
            }
            
            public Builder setFlexibleUpperBoundId(final int value) {
                this.bitField0_ |= 0x10;
                this.flexibleUpperBoundId_ = value;
                return this;
            }
            
            public Builder setClassName(final int value) {
                this.bitField0_ |= 0x20;
                this.className_ = value;
                return this;
            }
            
            public Builder setTypeParameter(final int value) {
                this.bitField0_ |= 0x40;
                this.typeParameter_ = value;
                return this;
            }
            
            public Builder setTypeParameterName(final int value) {
                this.bitField0_ |= 0x80;
                this.typeParameterName_ = value;
                return this;
            }
            
            public Builder setTypeAliasName(final int value) {
                this.bitField0_ |= 0x100;
                this.typeAliasName_ = value;
                return this;
            }
            
            public boolean hasOuterType() {
                return (this.bitField0_ & 0x200) == 0x200;
            }
            
            public Type getOuterType() {
                return this.outerType_;
            }
            
            public Builder mergeOuterType(final Type value) {
                if ((this.bitField0_ & 0x200) == 0x200 && this.outerType_ != Type.getDefaultInstance()) {
                    this.outerType_ = Type.newBuilder(this.outerType_).mergeFrom(value).buildPartial();
                }
                else {
                    this.outerType_ = value;
                }
                this.bitField0_ |= 0x200;
                return this;
            }
            
            public Builder setOuterTypeId(final int value) {
                this.bitField0_ |= 0x400;
                this.outerTypeId_ = value;
                return this;
            }
            
            public boolean hasAbbreviatedType() {
                return (this.bitField0_ & 0x800) == 0x800;
            }
            
            public Type getAbbreviatedType() {
                return this.abbreviatedType_;
            }
            
            public Builder mergeAbbreviatedType(final Type value) {
                if ((this.bitField0_ & 0x800) == 0x800 && this.abbreviatedType_ != Type.getDefaultInstance()) {
                    this.abbreviatedType_ = Type.newBuilder(this.abbreviatedType_).mergeFrom(value).buildPartial();
                }
                else {
                    this.abbreviatedType_ = value;
                }
                this.bitField0_ |= 0x800;
                return this;
            }
            
            public Builder setAbbreviatedTypeId(final int value) {
                this.bitField0_ |= 0x1000;
                this.abbreviatedTypeId_ = value;
                return this;
            }
            
            public Builder setFlags(final int value) {
                this.bitField0_ |= 0x2000;
                this.flags_ = value;
                return this;
            }
        }
    }
    
    public static final class TypeParameter extends ExtendableMessage<TypeParameter> implements ProtoBuf$TypeParameterOrBuilder
    {
        private static final TypeParameter defaultInstance;
        private final ByteString unknownFields;
        public static Parser<TypeParameter> PARSER;
        private int bitField0_;
        private int id_;
        private int name_;
        private boolean reified_;
        private Variance variance_;
        private List<Type> upperBound_;
        private List<Integer> upperBoundId_;
        private int upperBoundIdMemoizedSerializedSize;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private TypeParameter(final ExtendableBuilder<TypeParameter, ?> builder) {
            super(builder);
            this.upperBoundIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private TypeParameter(final boolean noInit) {
            this.upperBoundIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static TypeParameter getDefaultInstance() {
            return TypeParameter.defaultInstance;
        }
        
        @Override
        public TypeParameter getDefaultInstanceForType() {
            return TypeParameter.defaultInstance;
        }
        
        private TypeParameter(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            this.upperBoundIdMemoizedSerializedSize = -1;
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
                            this.id_ = input.readInt32();
                            continue;
                        }
                        case 16: {
                            this.bitField0_ |= 0x2;
                            this.name_ = input.readInt32();
                            continue;
                        }
                        case 24: {
                            this.bitField0_ |= 0x4;
                            this.reified_ = input.readBool();
                            continue;
                        }
                        case 32: {
                            final int rawValue = input.readEnum();
                            final Variance value = Variance.valueOf(rawValue);
                            if (value == null) {
                                unknownFieldsCodedOutput.writeRawVarint32(tag);
                                unknownFieldsCodedOutput.writeRawVarint32(rawValue);
                                continue;
                            }
                            this.bitField0_ |= 0x8;
                            this.variance_ = value;
                            continue;
                        }
                        case 42: {
                            if ((mutable_bitField0_ & 0x10) != 0x10) {
                                this.upperBound_ = new ArrayList<Type>();
                                mutable_bitField0_ |= 0x10;
                            }
                            this.upperBound_.add(input.readMessage(Type.PARSER, extensionRegistry));
                            continue;
                        }
                        case 48: {
                            if ((mutable_bitField0_ & 0x20) != 0x20) {
                                this.upperBoundId_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x20;
                            }
                            this.upperBoundId_.add(input.readInt32());
                            continue;
                        }
                        case 50: {
                            final int length = input.readRawVarint32();
                            final int limit = input.pushLimit(length);
                            if ((mutable_bitField0_ & 0x20) != 0x20 && input.getBytesUntilLimit() > 0) {
                                this.upperBoundId_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x20;
                            }
                            while (input.getBytesUntilLimit() > 0) {
                                this.upperBoundId_.add(input.readInt32());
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
                if ((mutable_bitField0_ & 0x10) == 0x10) {
                    this.upperBound_ = Collections.unmodifiableList((List<? extends Type>)this.upperBound_);
                }
                if ((mutable_bitField0_ & 0x20) == 0x20) {
                    this.upperBoundId_ = Collections.unmodifiableList((List<? extends Integer>)this.upperBoundId_);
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
        public Parser<TypeParameter> getParserForType() {
            return TypeParameter.PARSER;
        }
        
        public boolean hasId() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public int getId() {
            return this.id_;
        }
        
        public boolean hasName() {
            return (this.bitField0_ & 0x2) == 0x2;
        }
        
        public int getName() {
            return this.name_;
        }
        
        public boolean hasReified() {
            return (this.bitField0_ & 0x4) == 0x4;
        }
        
        public boolean getReified() {
            return this.reified_;
        }
        
        public boolean hasVariance() {
            return (this.bitField0_ & 0x8) == 0x8;
        }
        
        public Variance getVariance() {
            return this.variance_;
        }
        
        public List<Type> getUpperBoundList() {
            return this.upperBound_;
        }
        
        public int getUpperBoundCount() {
            return this.upperBound_.size();
        }
        
        public Type getUpperBound(final int index) {
            return this.upperBound_.get(index);
        }
        
        public List<Integer> getUpperBoundIdList() {
            return this.upperBoundId_;
        }
        
        private void initFields() {
            this.id_ = 0;
            this.name_ = 0;
            this.reified_ = false;
            this.variance_ = Variance.INV;
            this.upperBound_ = Collections.emptyList();
            this.upperBoundId_ = Collections.emptyList();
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
            if (!this.hasId()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (!this.hasName()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            for (int i = 0; i < this.getUpperBoundCount(); ++i) {
                if (!this.getUpperBound(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            if (!this.extensionsAreInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            final ExtensionWriter extensionWriter = this.newExtensionWriter();
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeInt32(1, this.id_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                output.writeInt32(2, this.name_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                output.writeBool(3, this.reified_);
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                output.writeEnum(4, this.variance_.getNumber());
            }
            for (int i = 0; i < this.upperBound_.size(); ++i) {
                output.writeMessage(5, this.upperBound_.get(i));
            }
            if (this.getUpperBoundIdList().size() > 0) {
                output.writeRawVarint32(50);
                output.writeRawVarint32(this.upperBoundIdMemoizedSerializedSize);
            }
            for (int i = 0; i < this.upperBoundId_.size(); ++i) {
                output.writeInt32NoTag(this.upperBoundId_.get(i));
            }
            extensionWriter.writeUntil(1000, output);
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
                size += CodedOutputStream.computeInt32Size(1, this.id_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                size += CodedOutputStream.computeInt32Size(2, this.name_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                size += CodedOutputStream.computeBoolSize(3, this.reified_);
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                size += CodedOutputStream.computeEnumSize(4, this.variance_.getNumber());
            }
            for (int i = 0; i < this.upperBound_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(5, this.upperBound_.get(i));
            }
            int dataSize = 0;
            for (int j = 0; j < this.upperBoundId_.size(); ++j) {
                dataSize += CodedOutputStream.computeInt32SizeNoTag(this.upperBoundId_.get(j));
            }
            size += dataSize;
            if (!this.getUpperBoundIdList().isEmpty()) {
                size = ++size + CodedOutputStream.computeInt32SizeNoTag(dataSize);
            }
            this.upperBoundIdMemoizedSerializedSize = dataSize;
            size += this.extensionsSerializedSize();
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
        
        public static Builder newBuilder(final TypeParameter prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            TypeParameter.PARSER = new AbstractParser<TypeParameter>() {
                @Override
                public TypeParameter parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new TypeParameter(input, extensionRegistry);
                }
            };
            (defaultInstance = new TypeParameter(true)).initFields();
        }
        
        public enum Variance implements Internal.EnumLite
        {
            IN(0, 0), 
            OUT(1, 1), 
            INV(2, 2);
            
            private static Internal.EnumLiteMap<Variance> internalValueMap;
            private final int value;
            
            @Override
            public final int getNumber() {
                return this.value;
            }
            
            public static Variance valueOf(final int value) {
                switch (value) {
                    case 0: {
                        return Variance.IN;
                    }
                    case 1: {
                        return Variance.OUT;
                    }
                    case 2: {
                        return Variance.INV;
                    }
                    default: {
                        return null;
                    }
                }
            }
            
            private Variance(final int index, final int value) {
                this.value = value;
            }
            
            static {
                Variance.internalValueMap = new Internal.EnumLiteMap<Variance>() {
                    @Override
                    public Variance findValueByNumber(final int number) {
                        return Variance.valueOf(number);
                    }
                };
            }
        }
        
        public static final class Builder extends ExtendableBuilder<TypeParameter, Builder> implements ProtoBuf$TypeParameterOrBuilder
        {
            private int bitField0_;
            private int id_;
            private int name_;
            private boolean reified_;
            private Variance variance_;
            private List<Type> upperBound_;
            private List<Integer> upperBoundId_;
            
            private Builder() {
                this.variance_ = Variance.INV;
                this.upperBound_ = Collections.emptyList();
                this.upperBoundId_ = Collections.emptyList();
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
            public TypeParameter getDefaultInstanceForType() {
                return TypeParameter.getDefaultInstance();
            }
            
            @Override
            public TypeParameter build() {
                final TypeParameter result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public TypeParameter buildPartial() {
                final TypeParameter result = new TypeParameter((ExtendableBuilder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 0x1) == 0x1) {
                    to_bitField0_ |= 0x1;
                }
                result.id_ = this.id_;
                if ((from_bitField0_ & 0x2) == 0x2) {
                    to_bitField0_ |= 0x2;
                }
                result.name_ = this.name_;
                if ((from_bitField0_ & 0x4) == 0x4) {
                    to_bitField0_ |= 0x4;
                }
                result.reified_ = this.reified_;
                if ((from_bitField0_ & 0x8) == 0x8) {
                    to_bitField0_ |= 0x8;
                }
                result.variance_ = this.variance_;
                if ((this.bitField0_ & 0x10) == 0x10) {
                    this.upperBound_ = Collections.unmodifiableList((List<? extends Type>)this.upperBound_);
                    this.bitField0_ &= 0xFFFFFFEF;
                }
                result.upperBound_ = this.upperBound_;
                if ((this.bitField0_ & 0x20) == 0x20) {
                    this.upperBoundId_ = Collections.unmodifiableList((List<? extends Integer>)this.upperBoundId_);
                    this.bitField0_ &= 0xFFFFFFDF;
                }
                result.upperBoundId_ = this.upperBoundId_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final TypeParameter other) {
                if (other == TypeParameter.getDefaultInstance()) {
                    return this;
                }
                if (other.hasId()) {
                    this.setId(other.getId());
                }
                if (other.hasName()) {
                    this.setName(other.getName());
                }
                if (other.hasReified()) {
                    this.setReified(other.getReified());
                }
                if (other.hasVariance()) {
                    this.setVariance(other.getVariance());
                }
                if (!other.upperBound_.isEmpty()) {
                    if (this.upperBound_.isEmpty()) {
                        this.upperBound_ = other.upperBound_;
                        this.bitField0_ &= 0xFFFFFFEF;
                    }
                    else {
                        this.ensureUpperBoundIsMutable();
                        this.upperBound_.addAll(other.upperBound_);
                    }
                }
                if (!other.upperBoundId_.isEmpty()) {
                    if (this.upperBoundId_.isEmpty()) {
                        this.upperBoundId_ = other.upperBoundId_;
                        this.bitField0_ &= 0xFFFFFFDF;
                    }
                    else {
                        this.ensureUpperBoundIdIsMutable();
                        this.upperBoundId_.addAll(other.upperBoundId_);
                    }
                }
                ((ExtendableBuilder<TypeParameter, BuilderType>)this).mergeExtensionFields(other);
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                if (!this.hasId()) {
                    return false;
                }
                if (!this.hasName()) {
                    return false;
                }
                for (int i = 0; i < this.getUpperBoundCount(); ++i) {
                    if (!this.getUpperBound(i).isInitialized()) {
                        return false;
                    }
                }
                return this.extensionsAreInitialized();
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                TypeParameter parsedMessage = null;
                try {
                    parsedMessage = TypeParameter.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (TypeParameter)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            public boolean hasId() {
                return (this.bitField0_ & 0x1) == 0x1;
            }
            
            public Builder setId(final int value) {
                this.bitField0_ |= 0x1;
                this.id_ = value;
                return this;
            }
            
            public boolean hasName() {
                return (this.bitField0_ & 0x2) == 0x2;
            }
            
            public Builder setName(final int value) {
                this.bitField0_ |= 0x2;
                this.name_ = value;
                return this;
            }
            
            public Builder setReified(final boolean value) {
                this.bitField0_ |= 0x4;
                this.reified_ = value;
                return this;
            }
            
            public Builder setVariance(final Variance value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.bitField0_ |= 0x8;
                this.variance_ = value;
                return this;
            }
            
            private void ensureUpperBoundIsMutable() {
                if ((this.bitField0_ & 0x10) != 0x10) {
                    this.upperBound_ = new ArrayList<Type>(this.upperBound_);
                    this.bitField0_ |= 0x10;
                }
            }
            
            public int getUpperBoundCount() {
                return this.upperBound_.size();
            }
            
            public Type getUpperBound(final int index) {
                return this.upperBound_.get(index);
            }
            
            private void ensureUpperBoundIdIsMutable() {
                if ((this.bitField0_ & 0x20) != 0x20) {
                    this.upperBoundId_ = new ArrayList<Integer>(this.upperBoundId_);
                    this.bitField0_ |= 0x20;
                }
            }
        }
    }
    
    public static final class Class extends ExtendableMessage<Class> implements ProtoBuf$ClassOrBuilder
    {
        private static final Class defaultInstance;
        private final ByteString unknownFields;
        public static Parser<Class> PARSER;
        private int bitField0_;
        private int flags_;
        private int fqName_;
        private int companionObjectName_;
        private List<TypeParameter> typeParameter_;
        private List<Type> supertype_;
        private List<Integer> supertypeId_;
        private int supertypeIdMemoizedSerializedSize;
        private List<Integer> nestedClassName_;
        private int nestedClassNameMemoizedSerializedSize;
        private List<Constructor> constructor_;
        private List<Function> function_;
        private List<Property> property_;
        private List<TypeAlias> typeAlias_;
        private List<EnumEntry> enumEntry_;
        private List<Integer> sealedSubclassFqName_;
        private int sealedSubclassFqNameMemoizedSerializedSize;
        private TypeTable typeTable_;
        private List<Integer> versionRequirement_;
        private VersionRequirementTable versionRequirementTable_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private Class(final ExtendableBuilder<Class, ?> builder) {
            super(builder);
            this.supertypeIdMemoizedSerializedSize = -1;
            this.nestedClassNameMemoizedSerializedSize = -1;
            this.sealedSubclassFqNameMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private Class(final boolean noInit) {
            this.supertypeIdMemoizedSerializedSize = -1;
            this.nestedClassNameMemoizedSerializedSize = -1;
            this.sealedSubclassFqNameMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static Class getDefaultInstance() {
            return Class.defaultInstance;
        }
        
        @Override
        public Class getDefaultInstanceForType() {
            return Class.defaultInstance;
        }
        
        private Class(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            this.supertypeIdMemoizedSerializedSize = -1;
            this.nestedClassNameMemoizedSerializedSize = -1;
            this.sealedSubclassFqNameMemoizedSerializedSize = -1;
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
                            this.flags_ = input.readInt32();
                            continue;
                        }
                        case 16: {
                            if ((mutable_bitField0_ & 0x20) != 0x20) {
                                this.supertypeId_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x20;
                            }
                            this.supertypeId_.add(input.readInt32());
                            continue;
                        }
                        case 18: {
                            final int length = input.readRawVarint32();
                            final int limit = input.pushLimit(length);
                            if ((mutable_bitField0_ & 0x20) != 0x20 && input.getBytesUntilLimit() > 0) {
                                this.supertypeId_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x20;
                            }
                            while (input.getBytesUntilLimit() > 0) {
                                this.supertypeId_.add(input.readInt32());
                            }
                            input.popLimit(limit);
                            continue;
                        }
                        case 24: {
                            this.bitField0_ |= 0x2;
                            this.fqName_ = input.readInt32();
                            continue;
                        }
                        case 32: {
                            this.bitField0_ |= 0x4;
                            this.companionObjectName_ = input.readInt32();
                            continue;
                        }
                        case 42: {
                            if ((mutable_bitField0_ & 0x8) != 0x8) {
                                this.typeParameter_ = new ArrayList<TypeParameter>();
                                mutable_bitField0_ |= 0x8;
                            }
                            this.typeParameter_.add(input.readMessage(TypeParameter.PARSER, extensionRegistry));
                            continue;
                        }
                        case 50: {
                            if ((mutable_bitField0_ & 0x10) != 0x10) {
                                this.supertype_ = new ArrayList<Type>();
                                mutable_bitField0_ |= 0x10;
                            }
                            this.supertype_.add(input.readMessage(Type.PARSER, extensionRegistry));
                            continue;
                        }
                        case 56: {
                            if ((mutable_bitField0_ & 0x40) != 0x40) {
                                this.nestedClassName_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x40;
                            }
                            this.nestedClassName_.add(input.readInt32());
                            continue;
                        }
                        case 58: {
                            final int length = input.readRawVarint32();
                            final int limit = input.pushLimit(length);
                            if ((mutable_bitField0_ & 0x40) != 0x40 && input.getBytesUntilLimit() > 0) {
                                this.nestedClassName_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x40;
                            }
                            while (input.getBytesUntilLimit() > 0) {
                                this.nestedClassName_.add(input.readInt32());
                            }
                            input.popLimit(limit);
                            continue;
                        }
                        case 66: {
                            if ((mutable_bitField0_ & 0x80) != 0x80) {
                                this.constructor_ = new ArrayList<Constructor>();
                                mutable_bitField0_ |= 0x80;
                            }
                            this.constructor_.add(input.readMessage(Constructor.PARSER, extensionRegistry));
                            continue;
                        }
                        case 74: {
                            if ((mutable_bitField0_ & 0x100) != 0x100) {
                                this.function_ = new ArrayList<Function>();
                                mutable_bitField0_ |= 0x100;
                            }
                            this.function_.add(input.readMessage(Function.PARSER, extensionRegistry));
                            continue;
                        }
                        case 82: {
                            if ((mutable_bitField0_ & 0x200) != 0x200) {
                                this.property_ = new ArrayList<Property>();
                                mutable_bitField0_ |= 0x200;
                            }
                            this.property_.add(input.readMessage(Property.PARSER, extensionRegistry));
                            continue;
                        }
                        case 90: {
                            if ((mutable_bitField0_ & 0x400) != 0x400) {
                                this.typeAlias_ = new ArrayList<TypeAlias>();
                                mutable_bitField0_ |= 0x400;
                            }
                            this.typeAlias_.add(input.readMessage(TypeAlias.PARSER, extensionRegistry));
                            continue;
                        }
                        case 106: {
                            if ((mutable_bitField0_ & 0x800) != 0x800) {
                                this.enumEntry_ = new ArrayList<EnumEntry>();
                                mutable_bitField0_ |= 0x800;
                            }
                            this.enumEntry_.add(input.readMessage(EnumEntry.PARSER, extensionRegistry));
                            continue;
                        }
                        case 128: {
                            if ((mutable_bitField0_ & 0x1000) != 0x1000) {
                                this.sealedSubclassFqName_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x1000;
                            }
                            this.sealedSubclassFqName_.add(input.readInt32());
                            continue;
                        }
                        case 130: {
                            final int length = input.readRawVarint32();
                            final int limit = input.pushLimit(length);
                            if ((mutable_bitField0_ & 0x1000) != 0x1000 && input.getBytesUntilLimit() > 0) {
                                this.sealedSubclassFqName_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x1000;
                            }
                            while (input.getBytesUntilLimit() > 0) {
                                this.sealedSubclassFqName_.add(input.readInt32());
                            }
                            input.popLimit(limit);
                            continue;
                        }
                        case 242: {
                            TypeTable.Builder subBuilder = null;
                            if ((this.bitField0_ & 0x8) == 0x8) {
                                subBuilder = this.typeTable_.toBuilder();
                            }
                            this.typeTable_ = input.readMessage(TypeTable.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(this.typeTable_);
                                this.typeTable_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 0x8;
                            continue;
                        }
                        case 248: {
                            if ((mutable_bitField0_ & 0x4000) != 0x4000) {
                                this.versionRequirement_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x4000;
                            }
                            this.versionRequirement_.add(input.readInt32());
                            continue;
                        }
                        case 250: {
                            final int length = input.readRawVarint32();
                            final int limit = input.pushLimit(length);
                            if ((mutable_bitField0_ & 0x4000) != 0x4000 && input.getBytesUntilLimit() > 0) {
                                this.versionRequirement_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x4000;
                            }
                            while (input.getBytesUntilLimit() > 0) {
                                this.versionRequirement_.add(input.readInt32());
                            }
                            input.popLimit(limit);
                            continue;
                        }
                        case 258: {
                            VersionRequirementTable.Builder subBuilder2 = null;
                            if ((this.bitField0_ & 0x10) == 0x10) {
                                subBuilder2 = this.versionRequirementTable_.toBuilder();
                            }
                            this.versionRequirementTable_ = input.readMessage(VersionRequirementTable.PARSER, extensionRegistry);
                            if (subBuilder2 != null) {
                                subBuilder2.mergeFrom(this.versionRequirementTable_);
                                this.versionRequirementTable_ = subBuilder2.buildPartial();
                            }
                            this.bitField0_ |= 0x10;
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
                if ((mutable_bitField0_ & 0x20) == 0x20) {
                    this.supertypeId_ = Collections.unmodifiableList((List<? extends Integer>)this.supertypeId_);
                }
                if ((mutable_bitField0_ & 0x8) == 0x8) {
                    this.typeParameter_ = Collections.unmodifiableList((List<? extends TypeParameter>)this.typeParameter_);
                }
                if ((mutable_bitField0_ & 0x10) == 0x10) {
                    this.supertype_ = Collections.unmodifiableList((List<? extends Type>)this.supertype_);
                }
                if ((mutable_bitField0_ & 0x40) == 0x40) {
                    this.nestedClassName_ = Collections.unmodifiableList((List<? extends Integer>)this.nestedClassName_);
                }
                if ((mutable_bitField0_ & 0x80) == 0x80) {
                    this.constructor_ = Collections.unmodifiableList((List<? extends Constructor>)this.constructor_);
                }
                if ((mutable_bitField0_ & 0x100) == 0x100) {
                    this.function_ = Collections.unmodifiableList((List<? extends Function>)this.function_);
                }
                if ((mutable_bitField0_ & 0x200) == 0x200) {
                    this.property_ = Collections.unmodifiableList((List<? extends Property>)this.property_);
                }
                if ((mutable_bitField0_ & 0x400) == 0x400) {
                    this.typeAlias_ = Collections.unmodifiableList((List<? extends TypeAlias>)this.typeAlias_);
                }
                if ((mutable_bitField0_ & 0x800) == 0x800) {
                    this.enumEntry_ = Collections.unmodifiableList((List<? extends EnumEntry>)this.enumEntry_);
                }
                if ((mutable_bitField0_ & 0x1000) == 0x1000) {
                    this.sealedSubclassFqName_ = Collections.unmodifiableList((List<? extends Integer>)this.sealedSubclassFqName_);
                }
                if ((mutable_bitField0_ & 0x4000) == 0x4000) {
                    this.versionRequirement_ = Collections.unmodifiableList((List<? extends Integer>)this.versionRequirement_);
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
        public Parser<Class> getParserForType() {
            return Class.PARSER;
        }
        
        public boolean hasFlags() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public int getFlags() {
            return this.flags_;
        }
        
        public boolean hasFqName() {
            return (this.bitField0_ & 0x2) == 0x2;
        }
        
        public int getFqName() {
            return this.fqName_;
        }
        
        public boolean hasCompanionObjectName() {
            return (this.bitField0_ & 0x4) == 0x4;
        }
        
        public int getCompanionObjectName() {
            return this.companionObjectName_;
        }
        
        public List<TypeParameter> getTypeParameterList() {
            return this.typeParameter_;
        }
        
        public int getTypeParameterCount() {
            return this.typeParameter_.size();
        }
        
        public TypeParameter getTypeParameter(final int index) {
            return this.typeParameter_.get(index);
        }
        
        public List<Type> getSupertypeList() {
            return this.supertype_;
        }
        
        public int getSupertypeCount() {
            return this.supertype_.size();
        }
        
        public Type getSupertype(final int index) {
            return this.supertype_.get(index);
        }
        
        public List<Integer> getSupertypeIdList() {
            return this.supertypeId_;
        }
        
        public List<Integer> getNestedClassNameList() {
            return this.nestedClassName_;
        }
        
        public List<Constructor> getConstructorList() {
            return this.constructor_;
        }
        
        public int getConstructorCount() {
            return this.constructor_.size();
        }
        
        public Constructor getConstructor(final int index) {
            return this.constructor_.get(index);
        }
        
        public List<Function> getFunctionList() {
            return this.function_;
        }
        
        public int getFunctionCount() {
            return this.function_.size();
        }
        
        public Function getFunction(final int index) {
            return this.function_.get(index);
        }
        
        public List<Property> getPropertyList() {
            return this.property_;
        }
        
        public int getPropertyCount() {
            return this.property_.size();
        }
        
        public Property getProperty(final int index) {
            return this.property_.get(index);
        }
        
        public List<TypeAlias> getTypeAliasList() {
            return this.typeAlias_;
        }
        
        public int getTypeAliasCount() {
            return this.typeAlias_.size();
        }
        
        public TypeAlias getTypeAlias(final int index) {
            return this.typeAlias_.get(index);
        }
        
        public List<EnumEntry> getEnumEntryList() {
            return this.enumEntry_;
        }
        
        public int getEnumEntryCount() {
            return this.enumEntry_.size();
        }
        
        public EnumEntry getEnumEntry(final int index) {
            return this.enumEntry_.get(index);
        }
        
        public List<Integer> getSealedSubclassFqNameList() {
            return this.sealedSubclassFqName_;
        }
        
        public boolean hasTypeTable() {
            return (this.bitField0_ & 0x8) == 0x8;
        }
        
        public TypeTable getTypeTable() {
            return this.typeTable_;
        }
        
        public List<Integer> getVersionRequirementList() {
            return this.versionRequirement_;
        }
        
        public boolean hasVersionRequirementTable() {
            return (this.bitField0_ & 0x10) == 0x10;
        }
        
        public VersionRequirementTable getVersionRequirementTable() {
            return this.versionRequirementTable_;
        }
        
        private void initFields() {
            this.flags_ = 6;
            this.fqName_ = 0;
            this.companionObjectName_ = 0;
            this.typeParameter_ = Collections.emptyList();
            this.supertype_ = Collections.emptyList();
            this.supertypeId_ = Collections.emptyList();
            this.nestedClassName_ = Collections.emptyList();
            this.constructor_ = Collections.emptyList();
            this.function_ = Collections.emptyList();
            this.property_ = Collections.emptyList();
            this.typeAlias_ = Collections.emptyList();
            this.enumEntry_ = Collections.emptyList();
            this.sealedSubclassFqName_ = Collections.emptyList();
            this.typeTable_ = TypeTable.getDefaultInstance();
            this.versionRequirement_ = Collections.emptyList();
            this.versionRequirementTable_ = VersionRequirementTable.getDefaultInstance();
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
            if (!this.hasFqName()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            for (int i = 0; i < this.getTypeParameterCount(); ++i) {
                if (!this.getTypeParameter(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            for (int i = 0; i < this.getSupertypeCount(); ++i) {
                if (!this.getSupertype(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            for (int i = 0; i < this.getConstructorCount(); ++i) {
                if (!this.getConstructor(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            for (int i = 0; i < this.getFunctionCount(); ++i) {
                if (!this.getFunction(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            for (int i = 0; i < this.getPropertyCount(); ++i) {
                if (!this.getProperty(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            for (int i = 0; i < this.getTypeAliasCount(); ++i) {
                if (!this.getTypeAlias(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            for (int i = 0; i < this.getEnumEntryCount(); ++i) {
                if (!this.getEnumEntry(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            if (this.hasTypeTable() && !this.getTypeTable().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (!this.extensionsAreInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            final ExtensionWriter extensionWriter = this.newExtensionWriter();
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeInt32(1, this.flags_);
            }
            if (this.getSupertypeIdList().size() > 0) {
                output.writeRawVarint32(18);
                output.writeRawVarint32(this.supertypeIdMemoizedSerializedSize);
            }
            for (int i = 0; i < this.supertypeId_.size(); ++i) {
                output.writeInt32NoTag(this.supertypeId_.get(i));
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                output.writeInt32(3, this.fqName_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                output.writeInt32(4, this.companionObjectName_);
            }
            for (int i = 0; i < this.typeParameter_.size(); ++i) {
                output.writeMessage(5, this.typeParameter_.get(i));
            }
            for (int i = 0; i < this.supertype_.size(); ++i) {
                output.writeMessage(6, this.supertype_.get(i));
            }
            if (this.getNestedClassNameList().size() > 0) {
                output.writeRawVarint32(58);
                output.writeRawVarint32(this.nestedClassNameMemoizedSerializedSize);
            }
            for (int i = 0; i < this.nestedClassName_.size(); ++i) {
                output.writeInt32NoTag(this.nestedClassName_.get(i));
            }
            for (int i = 0; i < this.constructor_.size(); ++i) {
                output.writeMessage(8, this.constructor_.get(i));
            }
            for (int i = 0; i < this.function_.size(); ++i) {
                output.writeMessage(9, this.function_.get(i));
            }
            for (int i = 0; i < this.property_.size(); ++i) {
                output.writeMessage(10, this.property_.get(i));
            }
            for (int i = 0; i < this.typeAlias_.size(); ++i) {
                output.writeMessage(11, this.typeAlias_.get(i));
            }
            for (int i = 0; i < this.enumEntry_.size(); ++i) {
                output.writeMessage(13, this.enumEntry_.get(i));
            }
            if (this.getSealedSubclassFqNameList().size() > 0) {
                output.writeRawVarint32(130);
                output.writeRawVarint32(this.sealedSubclassFqNameMemoizedSerializedSize);
            }
            for (int i = 0; i < this.sealedSubclassFqName_.size(); ++i) {
                output.writeInt32NoTag(this.sealedSubclassFqName_.get(i));
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                output.writeMessage(30, this.typeTable_);
            }
            for (int i = 0; i < this.versionRequirement_.size(); ++i) {
                output.writeInt32(31, this.versionRequirement_.get(i));
            }
            if ((this.bitField0_ & 0x10) == 0x10) {
                output.writeMessage(32, this.versionRequirementTable_);
            }
            extensionWriter.writeUntil(19000, output);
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
                size += CodedOutputStream.computeInt32Size(1, this.flags_);
            }
            int dataSize = 0;
            for (int i = 0; i < this.supertypeId_.size(); ++i) {
                dataSize += CodedOutputStream.computeInt32SizeNoTag(this.supertypeId_.get(i));
            }
            size += dataSize;
            if (!this.getSupertypeIdList().isEmpty()) {
                size = ++size + CodedOutputStream.computeInt32SizeNoTag(dataSize);
            }
            this.supertypeIdMemoizedSerializedSize = dataSize;
            if ((this.bitField0_ & 0x2) == 0x2) {
                size += CodedOutputStream.computeInt32Size(3, this.fqName_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                size += CodedOutputStream.computeInt32Size(4, this.companionObjectName_);
            }
            for (int j = 0; j < this.typeParameter_.size(); ++j) {
                size += CodedOutputStream.computeMessageSize(5, this.typeParameter_.get(j));
            }
            for (int j = 0; j < this.supertype_.size(); ++j) {
                size += CodedOutputStream.computeMessageSize(6, this.supertype_.get(j));
            }
            dataSize = 0;
            for (int i = 0; i < this.nestedClassName_.size(); ++i) {
                dataSize += CodedOutputStream.computeInt32SizeNoTag(this.nestedClassName_.get(i));
            }
            size += dataSize;
            if (!this.getNestedClassNameList().isEmpty()) {
                size = ++size + CodedOutputStream.computeInt32SizeNoTag(dataSize);
            }
            this.nestedClassNameMemoizedSerializedSize = dataSize;
            for (int j = 0; j < this.constructor_.size(); ++j) {
                size += CodedOutputStream.computeMessageSize(8, this.constructor_.get(j));
            }
            for (int j = 0; j < this.function_.size(); ++j) {
                size += CodedOutputStream.computeMessageSize(9, this.function_.get(j));
            }
            for (int j = 0; j < this.property_.size(); ++j) {
                size += CodedOutputStream.computeMessageSize(10, this.property_.get(j));
            }
            for (int j = 0; j < this.typeAlias_.size(); ++j) {
                size += CodedOutputStream.computeMessageSize(11, this.typeAlias_.get(j));
            }
            for (int j = 0; j < this.enumEntry_.size(); ++j) {
                size += CodedOutputStream.computeMessageSize(13, this.enumEntry_.get(j));
            }
            dataSize = 0;
            for (int i = 0; i < this.sealedSubclassFqName_.size(); ++i) {
                dataSize += CodedOutputStream.computeInt32SizeNoTag(this.sealedSubclassFqName_.get(i));
            }
            size += dataSize;
            if (!this.getSealedSubclassFqNameList().isEmpty()) {
                size += 2;
                size += CodedOutputStream.computeInt32SizeNoTag(dataSize);
            }
            this.sealedSubclassFqNameMemoizedSerializedSize = dataSize;
            if ((this.bitField0_ & 0x8) == 0x8) {
                size += CodedOutputStream.computeMessageSize(30, this.typeTable_);
            }
            dataSize = 0;
            for (int i = 0; i < this.versionRequirement_.size(); ++i) {
                dataSize += CodedOutputStream.computeInt32SizeNoTag(this.versionRequirement_.get(i));
            }
            size += dataSize;
            size += 2 * this.getVersionRequirementList().size();
            if ((this.bitField0_ & 0x10) == 0x10) {
                size += CodedOutputStream.computeMessageSize(32, this.versionRequirementTable_);
            }
            size += this.extensionsSerializedSize();
            size += this.unknownFields.size();
            return this.memoizedSerializedSize = size;
        }
        
        public static Class parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return Class.PARSER.parseFrom(input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return create();
        }
        
        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }
        
        public static Builder newBuilder(final Class prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            Class.PARSER = new AbstractParser<Class>() {
                @Override
                public Class parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new Class(input, extensionRegistry);
                }
            };
            (defaultInstance = new Class(true)).initFields();
        }
        
        public enum Kind implements Internal.EnumLite
        {
            CLASS(0, 0), 
            INTERFACE(1, 1), 
            ENUM_CLASS(2, 2), 
            ENUM_ENTRY(3, 3), 
            ANNOTATION_CLASS(4, 4), 
            OBJECT(5, 5), 
            COMPANION_OBJECT(6, 6);
            
            private static Internal.EnumLiteMap<Kind> internalValueMap;
            private final int value;
            
            @Override
            public final int getNumber() {
                return this.value;
            }
            
            public static Kind valueOf(final int value) {
                switch (value) {
                    case 0: {
                        return Kind.CLASS;
                    }
                    case 1: {
                        return Kind.INTERFACE;
                    }
                    case 2: {
                        return Kind.ENUM_CLASS;
                    }
                    case 3: {
                        return Kind.ENUM_ENTRY;
                    }
                    case 4: {
                        return Kind.ANNOTATION_CLASS;
                    }
                    case 5: {
                        return Kind.OBJECT;
                    }
                    case 6: {
                        return Kind.COMPANION_OBJECT;
                    }
                    default: {
                        return null;
                    }
                }
            }
            
            private Kind(final int index, final int value) {
                this.value = value;
            }
            
            static {
                Kind.internalValueMap = new Internal.EnumLiteMap<Kind>() {
                    @Override
                    public Kind findValueByNumber(final int number) {
                        return Kind.valueOf(number);
                    }
                };
            }
        }
        
        public static final class Builder extends ExtendableBuilder<Class, Builder> implements ProtoBuf$ClassOrBuilder
        {
            private int bitField0_;
            private int flags_;
            private int fqName_;
            private int companionObjectName_;
            private List<TypeParameter> typeParameter_;
            private List<Type> supertype_;
            private List<Integer> supertypeId_;
            private List<Integer> nestedClassName_;
            private List<Constructor> constructor_;
            private List<Function> function_;
            private List<Property> property_;
            private List<TypeAlias> typeAlias_;
            private List<EnumEntry> enumEntry_;
            private List<Integer> sealedSubclassFqName_;
            private TypeTable typeTable_;
            private List<Integer> versionRequirement_;
            private VersionRequirementTable versionRequirementTable_;
            
            private Builder() {
                this.flags_ = 6;
                this.typeParameter_ = Collections.emptyList();
                this.supertype_ = Collections.emptyList();
                this.supertypeId_ = Collections.emptyList();
                this.nestedClassName_ = Collections.emptyList();
                this.constructor_ = Collections.emptyList();
                this.function_ = Collections.emptyList();
                this.property_ = Collections.emptyList();
                this.typeAlias_ = Collections.emptyList();
                this.enumEntry_ = Collections.emptyList();
                this.sealedSubclassFqName_ = Collections.emptyList();
                this.typeTable_ = TypeTable.getDefaultInstance();
                this.versionRequirement_ = Collections.emptyList();
                this.versionRequirementTable_ = VersionRequirementTable.getDefaultInstance();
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
            public Class getDefaultInstanceForType() {
                return Class.getDefaultInstance();
            }
            
            @Override
            public Class build() {
                final Class result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public Class buildPartial() {
                final Class result = new Class((ExtendableBuilder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 0x1) == 0x1) {
                    to_bitField0_ |= 0x1;
                }
                result.flags_ = this.flags_;
                if ((from_bitField0_ & 0x2) == 0x2) {
                    to_bitField0_ |= 0x2;
                }
                result.fqName_ = this.fqName_;
                if ((from_bitField0_ & 0x4) == 0x4) {
                    to_bitField0_ |= 0x4;
                }
                result.companionObjectName_ = this.companionObjectName_;
                if ((this.bitField0_ & 0x8) == 0x8) {
                    this.typeParameter_ = Collections.unmodifiableList((List<? extends TypeParameter>)this.typeParameter_);
                    this.bitField0_ &= 0xFFFFFFF7;
                }
                result.typeParameter_ = this.typeParameter_;
                if ((this.bitField0_ & 0x10) == 0x10) {
                    this.supertype_ = Collections.unmodifiableList((List<? extends Type>)this.supertype_);
                    this.bitField0_ &= 0xFFFFFFEF;
                }
                result.supertype_ = this.supertype_;
                if ((this.bitField0_ & 0x20) == 0x20) {
                    this.supertypeId_ = Collections.unmodifiableList((List<? extends Integer>)this.supertypeId_);
                    this.bitField0_ &= 0xFFFFFFDF;
                }
                result.supertypeId_ = this.supertypeId_;
                if ((this.bitField0_ & 0x40) == 0x40) {
                    this.nestedClassName_ = Collections.unmodifiableList((List<? extends Integer>)this.nestedClassName_);
                    this.bitField0_ &= 0xFFFFFFBF;
                }
                result.nestedClassName_ = this.nestedClassName_;
                if ((this.bitField0_ & 0x80) == 0x80) {
                    this.constructor_ = Collections.unmodifiableList((List<? extends Constructor>)this.constructor_);
                    this.bitField0_ &= 0xFFFFFF7F;
                }
                result.constructor_ = this.constructor_;
                if ((this.bitField0_ & 0x100) == 0x100) {
                    this.function_ = Collections.unmodifiableList((List<? extends Function>)this.function_);
                    this.bitField0_ &= 0xFFFFFEFF;
                }
                result.function_ = this.function_;
                if ((this.bitField0_ & 0x200) == 0x200) {
                    this.property_ = Collections.unmodifiableList((List<? extends Property>)this.property_);
                    this.bitField0_ &= 0xFFFFFDFF;
                }
                result.property_ = this.property_;
                if ((this.bitField0_ & 0x400) == 0x400) {
                    this.typeAlias_ = Collections.unmodifiableList((List<? extends TypeAlias>)this.typeAlias_);
                    this.bitField0_ &= 0xFFFFFBFF;
                }
                result.typeAlias_ = this.typeAlias_;
                if ((this.bitField0_ & 0x800) == 0x800) {
                    this.enumEntry_ = Collections.unmodifiableList((List<? extends EnumEntry>)this.enumEntry_);
                    this.bitField0_ &= 0xFFFFF7FF;
                }
                result.enumEntry_ = this.enumEntry_;
                if ((this.bitField0_ & 0x1000) == 0x1000) {
                    this.sealedSubclassFqName_ = Collections.unmodifiableList((List<? extends Integer>)this.sealedSubclassFqName_);
                    this.bitField0_ &= 0xFFFFEFFF;
                }
                result.sealedSubclassFqName_ = this.sealedSubclassFqName_;
                if ((from_bitField0_ & 0x2000) == 0x2000) {
                    to_bitField0_ |= 0x8;
                }
                result.typeTable_ = this.typeTable_;
                if ((this.bitField0_ & 0x4000) == 0x4000) {
                    this.versionRequirement_ = Collections.unmodifiableList((List<? extends Integer>)this.versionRequirement_);
                    this.bitField0_ &= 0xFFFFBFFF;
                }
                result.versionRequirement_ = this.versionRequirement_;
                if ((from_bitField0_ & 0x8000) == 0x8000) {
                    to_bitField0_ |= 0x10;
                }
                result.versionRequirementTable_ = this.versionRequirementTable_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final Class other) {
                if (other == Class.getDefaultInstance()) {
                    return this;
                }
                if (other.hasFlags()) {
                    this.setFlags(other.getFlags());
                }
                if (other.hasFqName()) {
                    this.setFqName(other.getFqName());
                }
                if (other.hasCompanionObjectName()) {
                    this.setCompanionObjectName(other.getCompanionObjectName());
                }
                if (!other.typeParameter_.isEmpty()) {
                    if (this.typeParameter_.isEmpty()) {
                        this.typeParameter_ = other.typeParameter_;
                        this.bitField0_ &= 0xFFFFFFF7;
                    }
                    else {
                        this.ensureTypeParameterIsMutable();
                        this.typeParameter_.addAll(other.typeParameter_);
                    }
                }
                if (!other.supertype_.isEmpty()) {
                    if (this.supertype_.isEmpty()) {
                        this.supertype_ = other.supertype_;
                        this.bitField0_ &= 0xFFFFFFEF;
                    }
                    else {
                        this.ensureSupertypeIsMutable();
                        this.supertype_.addAll(other.supertype_);
                    }
                }
                if (!other.supertypeId_.isEmpty()) {
                    if (this.supertypeId_.isEmpty()) {
                        this.supertypeId_ = other.supertypeId_;
                        this.bitField0_ &= 0xFFFFFFDF;
                    }
                    else {
                        this.ensureSupertypeIdIsMutable();
                        this.supertypeId_.addAll(other.supertypeId_);
                    }
                }
                if (!other.nestedClassName_.isEmpty()) {
                    if (this.nestedClassName_.isEmpty()) {
                        this.nestedClassName_ = other.nestedClassName_;
                        this.bitField0_ &= 0xFFFFFFBF;
                    }
                    else {
                        this.ensureNestedClassNameIsMutable();
                        this.nestedClassName_.addAll(other.nestedClassName_);
                    }
                }
                if (!other.constructor_.isEmpty()) {
                    if (this.constructor_.isEmpty()) {
                        this.constructor_ = other.constructor_;
                        this.bitField0_ &= 0xFFFFFF7F;
                    }
                    else {
                        this.ensureConstructorIsMutable();
                        this.constructor_.addAll(other.constructor_);
                    }
                }
                if (!other.function_.isEmpty()) {
                    if (this.function_.isEmpty()) {
                        this.function_ = other.function_;
                        this.bitField0_ &= 0xFFFFFEFF;
                    }
                    else {
                        this.ensureFunctionIsMutable();
                        this.function_.addAll(other.function_);
                    }
                }
                if (!other.property_.isEmpty()) {
                    if (this.property_.isEmpty()) {
                        this.property_ = other.property_;
                        this.bitField0_ &= 0xFFFFFDFF;
                    }
                    else {
                        this.ensurePropertyIsMutable();
                        this.property_.addAll(other.property_);
                    }
                }
                if (!other.typeAlias_.isEmpty()) {
                    if (this.typeAlias_.isEmpty()) {
                        this.typeAlias_ = other.typeAlias_;
                        this.bitField0_ &= 0xFFFFFBFF;
                    }
                    else {
                        this.ensureTypeAliasIsMutable();
                        this.typeAlias_.addAll(other.typeAlias_);
                    }
                }
                if (!other.enumEntry_.isEmpty()) {
                    if (this.enumEntry_.isEmpty()) {
                        this.enumEntry_ = other.enumEntry_;
                        this.bitField0_ &= 0xFFFFF7FF;
                    }
                    else {
                        this.ensureEnumEntryIsMutable();
                        this.enumEntry_.addAll(other.enumEntry_);
                    }
                }
                if (!other.sealedSubclassFqName_.isEmpty()) {
                    if (this.sealedSubclassFqName_.isEmpty()) {
                        this.sealedSubclassFqName_ = other.sealedSubclassFqName_;
                        this.bitField0_ &= 0xFFFFEFFF;
                    }
                    else {
                        this.ensureSealedSubclassFqNameIsMutable();
                        this.sealedSubclassFqName_.addAll(other.sealedSubclassFqName_);
                    }
                }
                if (other.hasTypeTable()) {
                    this.mergeTypeTable(other.getTypeTable());
                }
                if (!other.versionRequirement_.isEmpty()) {
                    if (this.versionRequirement_.isEmpty()) {
                        this.versionRequirement_ = other.versionRequirement_;
                        this.bitField0_ &= 0xFFFFBFFF;
                    }
                    else {
                        this.ensureVersionRequirementIsMutable();
                        this.versionRequirement_.addAll(other.versionRequirement_);
                    }
                }
                if (other.hasVersionRequirementTable()) {
                    this.mergeVersionRequirementTable(other.getVersionRequirementTable());
                }
                ((ExtendableBuilder<Class, BuilderType>)this).mergeExtensionFields(other);
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                if (!this.hasFqName()) {
                    return false;
                }
                for (int i = 0; i < this.getTypeParameterCount(); ++i) {
                    if (!this.getTypeParameter(i).isInitialized()) {
                        return false;
                    }
                }
                for (int i = 0; i < this.getSupertypeCount(); ++i) {
                    if (!this.getSupertype(i).isInitialized()) {
                        return false;
                    }
                }
                for (int i = 0; i < this.getConstructorCount(); ++i) {
                    if (!this.getConstructor(i).isInitialized()) {
                        return false;
                    }
                }
                for (int i = 0; i < this.getFunctionCount(); ++i) {
                    if (!this.getFunction(i).isInitialized()) {
                        return false;
                    }
                }
                for (int i = 0; i < this.getPropertyCount(); ++i) {
                    if (!this.getProperty(i).isInitialized()) {
                        return false;
                    }
                }
                for (int i = 0; i < this.getTypeAliasCount(); ++i) {
                    if (!this.getTypeAlias(i).isInitialized()) {
                        return false;
                    }
                }
                for (int i = 0; i < this.getEnumEntryCount(); ++i) {
                    if (!this.getEnumEntry(i).isInitialized()) {
                        return false;
                    }
                }
                return (!this.hasTypeTable() || this.getTypeTable().isInitialized()) && this.extensionsAreInitialized();
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                Class parsedMessage = null;
                try {
                    parsedMessage = Class.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (Class)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            public Builder setFlags(final int value) {
                this.bitField0_ |= 0x1;
                this.flags_ = value;
                return this;
            }
            
            public boolean hasFqName() {
                return (this.bitField0_ & 0x2) == 0x2;
            }
            
            public Builder setFqName(final int value) {
                this.bitField0_ |= 0x2;
                this.fqName_ = value;
                return this;
            }
            
            public Builder setCompanionObjectName(final int value) {
                this.bitField0_ |= 0x4;
                this.companionObjectName_ = value;
                return this;
            }
            
            private void ensureTypeParameterIsMutable() {
                if ((this.bitField0_ & 0x8) != 0x8) {
                    this.typeParameter_ = new ArrayList<TypeParameter>(this.typeParameter_);
                    this.bitField0_ |= 0x8;
                }
            }
            
            public int getTypeParameterCount() {
                return this.typeParameter_.size();
            }
            
            public TypeParameter getTypeParameter(final int index) {
                return this.typeParameter_.get(index);
            }
            
            private void ensureSupertypeIsMutable() {
                if ((this.bitField0_ & 0x10) != 0x10) {
                    this.supertype_ = new ArrayList<Type>(this.supertype_);
                    this.bitField0_ |= 0x10;
                }
            }
            
            public int getSupertypeCount() {
                return this.supertype_.size();
            }
            
            public Type getSupertype(final int index) {
                return this.supertype_.get(index);
            }
            
            private void ensureSupertypeIdIsMutable() {
                if ((this.bitField0_ & 0x20) != 0x20) {
                    this.supertypeId_ = new ArrayList<Integer>(this.supertypeId_);
                    this.bitField0_ |= 0x20;
                }
            }
            
            private void ensureNestedClassNameIsMutable() {
                if ((this.bitField0_ & 0x40) != 0x40) {
                    this.nestedClassName_ = new ArrayList<Integer>(this.nestedClassName_);
                    this.bitField0_ |= 0x40;
                }
            }
            
            private void ensureConstructorIsMutable() {
                if ((this.bitField0_ & 0x80) != 0x80) {
                    this.constructor_ = new ArrayList<Constructor>(this.constructor_);
                    this.bitField0_ |= 0x80;
                }
            }
            
            public int getConstructorCount() {
                return this.constructor_.size();
            }
            
            public Constructor getConstructor(final int index) {
                return this.constructor_.get(index);
            }
            
            private void ensureFunctionIsMutable() {
                if ((this.bitField0_ & 0x100) != 0x100) {
                    this.function_ = new ArrayList<Function>(this.function_);
                    this.bitField0_ |= 0x100;
                }
            }
            
            public int getFunctionCount() {
                return this.function_.size();
            }
            
            public Function getFunction(final int index) {
                return this.function_.get(index);
            }
            
            private void ensurePropertyIsMutable() {
                if ((this.bitField0_ & 0x200) != 0x200) {
                    this.property_ = new ArrayList<Property>(this.property_);
                    this.bitField0_ |= 0x200;
                }
            }
            
            public int getPropertyCount() {
                return this.property_.size();
            }
            
            public Property getProperty(final int index) {
                return this.property_.get(index);
            }
            
            private void ensureTypeAliasIsMutable() {
                if ((this.bitField0_ & 0x400) != 0x400) {
                    this.typeAlias_ = new ArrayList<TypeAlias>(this.typeAlias_);
                    this.bitField0_ |= 0x400;
                }
            }
            
            public int getTypeAliasCount() {
                return this.typeAlias_.size();
            }
            
            public TypeAlias getTypeAlias(final int index) {
                return this.typeAlias_.get(index);
            }
            
            private void ensureEnumEntryIsMutable() {
                if ((this.bitField0_ & 0x800) != 0x800) {
                    this.enumEntry_ = new ArrayList<EnumEntry>(this.enumEntry_);
                    this.bitField0_ |= 0x800;
                }
            }
            
            public int getEnumEntryCount() {
                return this.enumEntry_.size();
            }
            
            public EnumEntry getEnumEntry(final int index) {
                return this.enumEntry_.get(index);
            }
            
            private void ensureSealedSubclassFqNameIsMutable() {
                if ((this.bitField0_ & 0x1000) != 0x1000) {
                    this.sealedSubclassFqName_ = new ArrayList<Integer>(this.sealedSubclassFqName_);
                    this.bitField0_ |= 0x1000;
                }
            }
            
            public boolean hasTypeTable() {
                return (this.bitField0_ & 0x2000) == 0x2000;
            }
            
            public TypeTable getTypeTable() {
                return this.typeTable_;
            }
            
            public Builder mergeTypeTable(final TypeTable value) {
                if ((this.bitField0_ & 0x2000) == 0x2000 && this.typeTable_ != TypeTable.getDefaultInstance()) {
                    this.typeTable_ = TypeTable.newBuilder(this.typeTable_).mergeFrom(value).buildPartial();
                }
                else {
                    this.typeTable_ = value;
                }
                this.bitField0_ |= 0x2000;
                return this;
            }
            
            private void ensureVersionRequirementIsMutable() {
                if ((this.bitField0_ & 0x4000) != 0x4000) {
                    this.versionRequirement_ = new ArrayList<Integer>(this.versionRequirement_);
                    this.bitField0_ |= 0x4000;
                }
            }
            
            public Builder mergeVersionRequirementTable(final VersionRequirementTable value) {
                if ((this.bitField0_ & 0x8000) == 0x8000 && this.versionRequirementTable_ != VersionRequirementTable.getDefaultInstance()) {
                    this.versionRequirementTable_ = VersionRequirementTable.newBuilder(this.versionRequirementTable_).mergeFrom(value).buildPartial();
                }
                else {
                    this.versionRequirementTable_ = value;
                }
                this.bitField0_ |= 0x8000;
                return this;
            }
        }
    }
    
    public static final class Package extends ExtendableMessage<Package> implements ProtoBuf$PackageOrBuilder
    {
        private static final Package defaultInstance;
        private final ByteString unknownFields;
        public static Parser<Package> PARSER;
        private int bitField0_;
        private List<Function> function_;
        private List<Property> property_;
        private List<TypeAlias> typeAlias_;
        private TypeTable typeTable_;
        private VersionRequirementTable versionRequirementTable_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private Package(final ExtendableBuilder<Package, ?> builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private Package(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static Package getDefaultInstance() {
            return Package.defaultInstance;
        }
        
        @Override
        public Package getDefaultInstanceForType() {
            return Package.defaultInstance;
        }
        
        private Package(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                        case 26: {
                            if ((mutable_bitField0_ & 0x1) != 0x1) {
                                this.function_ = new ArrayList<Function>();
                                mutable_bitField0_ |= 0x1;
                            }
                            this.function_.add(input.readMessage(Function.PARSER, extensionRegistry));
                            continue;
                        }
                        case 34: {
                            if ((mutable_bitField0_ & 0x2) != 0x2) {
                                this.property_ = new ArrayList<Property>();
                                mutable_bitField0_ |= 0x2;
                            }
                            this.property_.add(input.readMessage(Property.PARSER, extensionRegistry));
                            continue;
                        }
                        case 42: {
                            if ((mutable_bitField0_ & 0x4) != 0x4) {
                                this.typeAlias_ = new ArrayList<TypeAlias>();
                                mutable_bitField0_ |= 0x4;
                            }
                            this.typeAlias_.add(input.readMessage(TypeAlias.PARSER, extensionRegistry));
                            continue;
                        }
                        case 242: {
                            TypeTable.Builder subBuilder = null;
                            if ((this.bitField0_ & 0x1) == 0x1) {
                                subBuilder = this.typeTable_.toBuilder();
                            }
                            this.typeTable_ = input.readMessage(TypeTable.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(this.typeTable_);
                                this.typeTable_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 0x1;
                            continue;
                        }
                        case 258: {
                            VersionRequirementTable.Builder subBuilder2 = null;
                            if ((this.bitField0_ & 0x2) == 0x2) {
                                subBuilder2 = this.versionRequirementTable_.toBuilder();
                            }
                            this.versionRequirementTable_ = input.readMessage(VersionRequirementTable.PARSER, extensionRegistry);
                            if (subBuilder2 != null) {
                                subBuilder2.mergeFrom(this.versionRequirementTable_);
                                this.versionRequirementTable_ = subBuilder2.buildPartial();
                            }
                            this.bitField0_ |= 0x2;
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
                    this.function_ = Collections.unmodifiableList((List<? extends Function>)this.function_);
                }
                if ((mutable_bitField0_ & 0x2) == 0x2) {
                    this.property_ = Collections.unmodifiableList((List<? extends Property>)this.property_);
                }
                if ((mutable_bitField0_ & 0x4) == 0x4) {
                    this.typeAlias_ = Collections.unmodifiableList((List<? extends TypeAlias>)this.typeAlias_);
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
        public Parser<Package> getParserForType() {
            return Package.PARSER;
        }
        
        public List<Function> getFunctionList() {
            return this.function_;
        }
        
        public int getFunctionCount() {
            return this.function_.size();
        }
        
        public Function getFunction(final int index) {
            return this.function_.get(index);
        }
        
        public List<Property> getPropertyList() {
            return this.property_;
        }
        
        public int getPropertyCount() {
            return this.property_.size();
        }
        
        public Property getProperty(final int index) {
            return this.property_.get(index);
        }
        
        public List<TypeAlias> getTypeAliasList() {
            return this.typeAlias_;
        }
        
        public int getTypeAliasCount() {
            return this.typeAlias_.size();
        }
        
        public TypeAlias getTypeAlias(final int index) {
            return this.typeAlias_.get(index);
        }
        
        public boolean hasTypeTable() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public TypeTable getTypeTable() {
            return this.typeTable_;
        }
        
        public boolean hasVersionRequirementTable() {
            return (this.bitField0_ & 0x2) == 0x2;
        }
        
        public VersionRequirementTable getVersionRequirementTable() {
            return this.versionRequirementTable_;
        }
        
        private void initFields() {
            this.function_ = Collections.emptyList();
            this.property_ = Collections.emptyList();
            this.typeAlias_ = Collections.emptyList();
            this.typeTable_ = TypeTable.getDefaultInstance();
            this.versionRequirementTable_ = VersionRequirementTable.getDefaultInstance();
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
            for (int i = 0; i < this.getFunctionCount(); ++i) {
                if (!this.getFunction(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            for (int i = 0; i < this.getPropertyCount(); ++i) {
                if (!this.getProperty(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            for (int i = 0; i < this.getTypeAliasCount(); ++i) {
                if (!this.getTypeAlias(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            if (this.hasTypeTable() && !this.getTypeTable().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (!this.extensionsAreInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            final ExtensionWriter extensionWriter = this.newExtensionWriter();
            for (int i = 0; i < this.function_.size(); ++i) {
                output.writeMessage(3, this.function_.get(i));
            }
            for (int i = 0; i < this.property_.size(); ++i) {
                output.writeMessage(4, this.property_.get(i));
            }
            for (int i = 0; i < this.typeAlias_.size(); ++i) {
                output.writeMessage(5, this.typeAlias_.get(i));
            }
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeMessage(30, this.typeTable_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                output.writeMessage(32, this.versionRequirementTable_);
            }
            extensionWriter.writeUntil(200, output);
            output.writeRawBytes(this.unknownFields);
        }
        
        @Override
        public int getSerializedSize() {
            int size = this.memoizedSerializedSize;
            if (size != -1) {
                return size;
            }
            size = 0;
            for (int i = 0; i < this.function_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(3, this.function_.get(i));
            }
            for (int i = 0; i < this.property_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(4, this.property_.get(i));
            }
            for (int i = 0; i < this.typeAlias_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(5, this.typeAlias_.get(i));
            }
            if ((this.bitField0_ & 0x1) == 0x1) {
                size += CodedOutputStream.computeMessageSize(30, this.typeTable_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                size += CodedOutputStream.computeMessageSize(32, this.versionRequirementTable_);
            }
            size += this.extensionsSerializedSize();
            size += this.unknownFields.size();
            return this.memoizedSerializedSize = size;
        }
        
        public static Package parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return Package.PARSER.parseFrom(input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return create();
        }
        
        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }
        
        public static Builder newBuilder(final Package prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            Package.PARSER = new AbstractParser<Package>() {
                @Override
                public Package parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new Package(input, extensionRegistry);
                }
            };
            (defaultInstance = new Package(true)).initFields();
        }
        
        public static final class Builder extends ExtendableBuilder<Package, Builder> implements ProtoBuf$PackageOrBuilder
        {
            private int bitField0_;
            private List<Function> function_;
            private List<Property> property_;
            private List<TypeAlias> typeAlias_;
            private TypeTable typeTable_;
            private VersionRequirementTable versionRequirementTable_;
            
            private Builder() {
                this.function_ = Collections.emptyList();
                this.property_ = Collections.emptyList();
                this.typeAlias_ = Collections.emptyList();
                this.typeTable_ = TypeTable.getDefaultInstance();
                this.versionRequirementTable_ = VersionRequirementTable.getDefaultInstance();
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
            public Package getDefaultInstanceForType() {
                return Package.getDefaultInstance();
            }
            
            @Override
            public Package build() {
                final Package result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public Package buildPartial() {
                final Package result = new Package((ExtendableBuilder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((this.bitField0_ & 0x1) == 0x1) {
                    this.function_ = Collections.unmodifiableList((List<? extends Function>)this.function_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                result.function_ = this.function_;
                if ((this.bitField0_ & 0x2) == 0x2) {
                    this.property_ = Collections.unmodifiableList((List<? extends Property>)this.property_);
                    this.bitField0_ &= 0xFFFFFFFD;
                }
                result.property_ = this.property_;
                if ((this.bitField0_ & 0x4) == 0x4) {
                    this.typeAlias_ = Collections.unmodifiableList((List<? extends TypeAlias>)this.typeAlias_);
                    this.bitField0_ &= 0xFFFFFFFB;
                }
                result.typeAlias_ = this.typeAlias_;
                if ((from_bitField0_ & 0x8) == 0x8) {
                    to_bitField0_ |= 0x1;
                }
                result.typeTable_ = this.typeTable_;
                if ((from_bitField0_ & 0x10) == 0x10) {
                    to_bitField0_ |= 0x2;
                }
                result.versionRequirementTable_ = this.versionRequirementTable_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final Package other) {
                if (other == Package.getDefaultInstance()) {
                    return this;
                }
                if (!other.function_.isEmpty()) {
                    if (this.function_.isEmpty()) {
                        this.function_ = other.function_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    }
                    else {
                        this.ensureFunctionIsMutable();
                        this.function_.addAll(other.function_);
                    }
                }
                if (!other.property_.isEmpty()) {
                    if (this.property_.isEmpty()) {
                        this.property_ = other.property_;
                        this.bitField0_ &= 0xFFFFFFFD;
                    }
                    else {
                        this.ensurePropertyIsMutable();
                        this.property_.addAll(other.property_);
                    }
                }
                if (!other.typeAlias_.isEmpty()) {
                    if (this.typeAlias_.isEmpty()) {
                        this.typeAlias_ = other.typeAlias_;
                        this.bitField0_ &= 0xFFFFFFFB;
                    }
                    else {
                        this.ensureTypeAliasIsMutable();
                        this.typeAlias_.addAll(other.typeAlias_);
                    }
                }
                if (other.hasTypeTable()) {
                    this.mergeTypeTable(other.getTypeTable());
                }
                if (other.hasVersionRequirementTable()) {
                    this.mergeVersionRequirementTable(other.getVersionRequirementTable());
                }
                ((ExtendableBuilder<Package, BuilderType>)this).mergeExtensionFields(other);
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                for (int i = 0; i < this.getFunctionCount(); ++i) {
                    if (!this.getFunction(i).isInitialized()) {
                        return false;
                    }
                }
                for (int i = 0; i < this.getPropertyCount(); ++i) {
                    if (!this.getProperty(i).isInitialized()) {
                        return false;
                    }
                }
                for (int i = 0; i < this.getTypeAliasCount(); ++i) {
                    if (!this.getTypeAlias(i).isInitialized()) {
                        return false;
                    }
                }
                return (!this.hasTypeTable() || this.getTypeTable().isInitialized()) && this.extensionsAreInitialized();
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                Package parsedMessage = null;
                try {
                    parsedMessage = Package.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (Package)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            private void ensureFunctionIsMutable() {
                if ((this.bitField0_ & 0x1) != 0x1) {
                    this.function_ = new ArrayList<Function>(this.function_);
                    this.bitField0_ |= 0x1;
                }
            }
            
            public int getFunctionCount() {
                return this.function_.size();
            }
            
            public Function getFunction(final int index) {
                return this.function_.get(index);
            }
            
            private void ensurePropertyIsMutable() {
                if ((this.bitField0_ & 0x2) != 0x2) {
                    this.property_ = new ArrayList<Property>(this.property_);
                    this.bitField0_ |= 0x2;
                }
            }
            
            public int getPropertyCount() {
                return this.property_.size();
            }
            
            public Property getProperty(final int index) {
                return this.property_.get(index);
            }
            
            private void ensureTypeAliasIsMutable() {
                if ((this.bitField0_ & 0x4) != 0x4) {
                    this.typeAlias_ = new ArrayList<TypeAlias>(this.typeAlias_);
                    this.bitField0_ |= 0x4;
                }
            }
            
            public int getTypeAliasCount() {
                return this.typeAlias_.size();
            }
            
            public TypeAlias getTypeAlias(final int index) {
                return this.typeAlias_.get(index);
            }
            
            public boolean hasTypeTable() {
                return (this.bitField0_ & 0x8) == 0x8;
            }
            
            public TypeTable getTypeTable() {
                return this.typeTable_;
            }
            
            public Builder mergeTypeTable(final TypeTable value) {
                if ((this.bitField0_ & 0x8) == 0x8 && this.typeTable_ != TypeTable.getDefaultInstance()) {
                    this.typeTable_ = TypeTable.newBuilder(this.typeTable_).mergeFrom(value).buildPartial();
                }
                else {
                    this.typeTable_ = value;
                }
                this.bitField0_ |= 0x8;
                return this;
            }
            
            public Builder mergeVersionRequirementTable(final VersionRequirementTable value) {
                if ((this.bitField0_ & 0x10) == 0x10 && this.versionRequirementTable_ != VersionRequirementTable.getDefaultInstance()) {
                    this.versionRequirementTable_ = VersionRequirementTable.newBuilder(this.versionRequirementTable_).mergeFrom(value).buildPartial();
                }
                else {
                    this.versionRequirementTable_ = value;
                }
                this.bitField0_ |= 0x10;
                return this;
            }
        }
    }
    
    public static final class TypeTable extends GeneratedMessageLite implements ProtoBuf$TypeTableOrBuilder
    {
        private static final TypeTable defaultInstance;
        private final ByteString unknownFields;
        public static Parser<TypeTable> PARSER;
        private int bitField0_;
        private List<Type> type_;
        private int firstNullable_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private TypeTable(final GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private TypeTable(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static TypeTable getDefaultInstance() {
            return TypeTable.defaultInstance;
        }
        
        @Override
        public TypeTable getDefaultInstanceForType() {
            return TypeTable.defaultInstance;
        }
        
        private TypeTable(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                                this.type_ = new ArrayList<Type>();
                                mutable_bitField0_ |= 0x1;
                            }
                            this.type_.add(input.readMessage(Type.PARSER, extensionRegistry));
                            continue;
                        }
                        case 16: {
                            this.bitField0_ |= 0x1;
                            this.firstNullable_ = input.readInt32();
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
                    this.type_ = Collections.unmodifiableList((List<? extends Type>)this.type_);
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
        public Parser<TypeTable> getParserForType() {
            return TypeTable.PARSER;
        }
        
        public List<Type> getTypeList() {
            return this.type_;
        }
        
        public int getTypeCount() {
            return this.type_.size();
        }
        
        public Type getType(final int index) {
            return this.type_.get(index);
        }
        
        public boolean hasFirstNullable() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public int getFirstNullable() {
            return this.firstNullable_;
        }
        
        private void initFields() {
            this.type_ = Collections.emptyList();
            this.firstNullable_ = -1;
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
            for (int i = 0; i < this.getTypeCount(); ++i) {
                if (!this.getType(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            for (int i = 0; i < this.type_.size(); ++i) {
                output.writeMessage(1, this.type_.get(i));
            }
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeInt32(2, this.firstNullable_);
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
            for (int i = 0; i < this.type_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(1, this.type_.get(i));
            }
            if ((this.bitField0_ & 0x1) == 0x1) {
                size += CodedOutputStream.computeInt32Size(2, this.firstNullable_);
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
        
        public static Builder newBuilder(final TypeTable prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            TypeTable.PARSER = new AbstractParser<TypeTable>() {
                @Override
                public TypeTable parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new TypeTable(input, extensionRegistry);
                }
            };
            (defaultInstance = new TypeTable(true)).initFields();
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<TypeTable, Builder> implements ProtoBuf$TypeTableOrBuilder
        {
            private int bitField0_;
            private List<Type> type_;
            private int firstNullable_;
            
            private Builder() {
                this.type_ = Collections.emptyList();
                this.firstNullable_ = -1;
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
            public TypeTable getDefaultInstanceForType() {
                return TypeTable.getDefaultInstance();
            }
            
            @Override
            public TypeTable build() {
                final TypeTable result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public TypeTable buildPartial() {
                final TypeTable result = new TypeTable((GeneratedMessageLite.Builder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((this.bitField0_ & 0x1) == 0x1) {
                    this.type_ = Collections.unmodifiableList((List<? extends Type>)this.type_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                result.type_ = this.type_;
                if ((from_bitField0_ & 0x2) == 0x2) {
                    to_bitField0_ |= 0x1;
                }
                result.firstNullable_ = this.firstNullable_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final TypeTable other) {
                if (other == TypeTable.getDefaultInstance()) {
                    return this;
                }
                if (!other.type_.isEmpty()) {
                    if (this.type_.isEmpty()) {
                        this.type_ = other.type_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    }
                    else {
                        this.ensureTypeIsMutable();
                        this.type_.addAll(other.type_);
                    }
                }
                if (other.hasFirstNullable()) {
                    this.setFirstNullable(other.getFirstNullable());
                }
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                for (int i = 0; i < this.getTypeCount(); ++i) {
                    if (!this.getType(i).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                TypeTable parsedMessage = null;
                try {
                    parsedMessage = TypeTable.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (TypeTable)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            private void ensureTypeIsMutable() {
                if ((this.bitField0_ & 0x1) != 0x1) {
                    this.type_ = new ArrayList<Type>(this.type_);
                    this.bitField0_ |= 0x1;
                }
            }
            
            public int getTypeCount() {
                return this.type_.size();
            }
            
            public Type getType(final int index) {
                return this.type_.get(index);
            }
            
            public Builder setFirstNullable(final int value) {
                this.bitField0_ |= 0x2;
                this.firstNullable_ = value;
                return this;
            }
        }
    }
    
    public static final class Constructor extends ExtendableMessage<Constructor> implements ProtoBuf$ConstructorOrBuilder
    {
        private static final Constructor defaultInstance;
        private final ByteString unknownFields;
        public static Parser<Constructor> PARSER;
        private int bitField0_;
        private int flags_;
        private List<ValueParameter> valueParameter_;
        private List<Integer> versionRequirement_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private Constructor(final ExtendableBuilder<Constructor, ?> builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private Constructor(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static Constructor getDefaultInstance() {
            return Constructor.defaultInstance;
        }
        
        @Override
        public Constructor getDefaultInstanceForType() {
            return Constructor.defaultInstance;
        }
        
        private Constructor(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                            this.flags_ = input.readInt32();
                            continue;
                        }
                        case 18: {
                            if ((mutable_bitField0_ & 0x2) != 0x2) {
                                this.valueParameter_ = new ArrayList<ValueParameter>();
                                mutable_bitField0_ |= 0x2;
                            }
                            this.valueParameter_.add(input.readMessage(ValueParameter.PARSER, extensionRegistry));
                            continue;
                        }
                        case 248: {
                            if ((mutable_bitField0_ & 0x4) != 0x4) {
                                this.versionRequirement_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x4;
                            }
                            this.versionRequirement_.add(input.readInt32());
                            continue;
                        }
                        case 250: {
                            final int length = input.readRawVarint32();
                            final int limit = input.pushLimit(length);
                            if ((mutable_bitField0_ & 0x4) != 0x4 && input.getBytesUntilLimit() > 0) {
                                this.versionRequirement_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x4;
                            }
                            while (input.getBytesUntilLimit() > 0) {
                                this.versionRequirement_.add(input.readInt32());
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
                if ((mutable_bitField0_ & 0x2) == 0x2) {
                    this.valueParameter_ = Collections.unmodifiableList((List<? extends ValueParameter>)this.valueParameter_);
                }
                if ((mutable_bitField0_ & 0x4) == 0x4) {
                    this.versionRequirement_ = Collections.unmodifiableList((List<? extends Integer>)this.versionRequirement_);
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
        public Parser<Constructor> getParserForType() {
            return Constructor.PARSER;
        }
        
        public boolean hasFlags() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public int getFlags() {
            return this.flags_;
        }
        
        public List<ValueParameter> getValueParameterList() {
            return this.valueParameter_;
        }
        
        public int getValueParameterCount() {
            return this.valueParameter_.size();
        }
        
        public ValueParameter getValueParameter(final int index) {
            return this.valueParameter_.get(index);
        }
        
        public List<Integer> getVersionRequirementList() {
            return this.versionRequirement_;
        }
        
        private void initFields() {
            this.flags_ = 6;
            this.valueParameter_ = Collections.emptyList();
            this.versionRequirement_ = Collections.emptyList();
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
            for (int i = 0; i < this.getValueParameterCount(); ++i) {
                if (!this.getValueParameter(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            if (!this.extensionsAreInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            final ExtensionWriter extensionWriter = this.newExtensionWriter();
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeInt32(1, this.flags_);
            }
            for (int i = 0; i < this.valueParameter_.size(); ++i) {
                output.writeMessage(2, this.valueParameter_.get(i));
            }
            for (int i = 0; i < this.versionRequirement_.size(); ++i) {
                output.writeInt32(31, this.versionRequirement_.get(i));
            }
            extensionWriter.writeUntil(19000, output);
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
                size += CodedOutputStream.computeInt32Size(1, this.flags_);
            }
            for (int i = 0; i < this.valueParameter_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(2, this.valueParameter_.get(i));
            }
            int dataSize = 0;
            for (int j = 0; j < this.versionRequirement_.size(); ++j) {
                dataSize += CodedOutputStream.computeInt32SizeNoTag(this.versionRequirement_.get(j));
            }
            size += dataSize;
            size += 2 * this.getVersionRequirementList().size();
            size += this.extensionsSerializedSize();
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
        
        public static Builder newBuilder(final Constructor prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            Constructor.PARSER = new AbstractParser<Constructor>() {
                @Override
                public Constructor parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new Constructor(input, extensionRegistry);
                }
            };
            (defaultInstance = new Constructor(true)).initFields();
        }
        
        public static final class Builder extends ExtendableBuilder<Constructor, Builder> implements ProtoBuf$ConstructorOrBuilder
        {
            private int bitField0_;
            private int flags_;
            private List<ValueParameter> valueParameter_;
            private List<Integer> versionRequirement_;
            
            private Builder() {
                this.flags_ = 6;
                this.valueParameter_ = Collections.emptyList();
                this.versionRequirement_ = Collections.emptyList();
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
            public Constructor getDefaultInstanceForType() {
                return Constructor.getDefaultInstance();
            }
            
            @Override
            public Constructor build() {
                final Constructor result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public Constructor buildPartial() {
                final Constructor result = new Constructor((ExtendableBuilder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 0x1) == 0x1) {
                    to_bitField0_ |= 0x1;
                }
                result.flags_ = this.flags_;
                if ((this.bitField0_ & 0x2) == 0x2) {
                    this.valueParameter_ = Collections.unmodifiableList((List<? extends ValueParameter>)this.valueParameter_);
                    this.bitField0_ &= 0xFFFFFFFD;
                }
                result.valueParameter_ = this.valueParameter_;
                if ((this.bitField0_ & 0x4) == 0x4) {
                    this.versionRequirement_ = Collections.unmodifiableList((List<? extends Integer>)this.versionRequirement_);
                    this.bitField0_ &= 0xFFFFFFFB;
                }
                result.versionRequirement_ = this.versionRequirement_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final Constructor other) {
                if (other == Constructor.getDefaultInstance()) {
                    return this;
                }
                if (other.hasFlags()) {
                    this.setFlags(other.getFlags());
                }
                if (!other.valueParameter_.isEmpty()) {
                    if (this.valueParameter_.isEmpty()) {
                        this.valueParameter_ = other.valueParameter_;
                        this.bitField0_ &= 0xFFFFFFFD;
                    }
                    else {
                        this.ensureValueParameterIsMutable();
                        this.valueParameter_.addAll(other.valueParameter_);
                    }
                }
                if (!other.versionRequirement_.isEmpty()) {
                    if (this.versionRequirement_.isEmpty()) {
                        this.versionRequirement_ = other.versionRequirement_;
                        this.bitField0_ &= 0xFFFFFFFB;
                    }
                    else {
                        this.ensureVersionRequirementIsMutable();
                        this.versionRequirement_.addAll(other.versionRequirement_);
                    }
                }
                ((ExtendableBuilder<Constructor, BuilderType>)this).mergeExtensionFields(other);
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                for (int i = 0; i < this.getValueParameterCount(); ++i) {
                    if (!this.getValueParameter(i).isInitialized()) {
                        return false;
                    }
                }
                return this.extensionsAreInitialized();
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                Constructor parsedMessage = null;
                try {
                    parsedMessage = Constructor.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (Constructor)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            public Builder setFlags(final int value) {
                this.bitField0_ |= 0x1;
                this.flags_ = value;
                return this;
            }
            
            private void ensureValueParameterIsMutable() {
                if ((this.bitField0_ & 0x2) != 0x2) {
                    this.valueParameter_ = new ArrayList<ValueParameter>(this.valueParameter_);
                    this.bitField0_ |= 0x2;
                }
            }
            
            public int getValueParameterCount() {
                return this.valueParameter_.size();
            }
            
            public ValueParameter getValueParameter(final int index) {
                return this.valueParameter_.get(index);
            }
            
            private void ensureVersionRequirementIsMutable() {
                if ((this.bitField0_ & 0x4) != 0x4) {
                    this.versionRequirement_ = new ArrayList<Integer>(this.versionRequirement_);
                    this.bitField0_ |= 0x4;
                }
            }
        }
    }
    
    public static final class Function extends ExtendableMessage<Function> implements ProtoBuf$FunctionOrBuilder
    {
        private static final Function defaultInstance;
        private final ByteString unknownFields;
        public static Parser<Function> PARSER;
        private int bitField0_;
        private int flags_;
        private int oldFlags_;
        private int name_;
        private Type returnType_;
        private int returnTypeId_;
        private List<TypeParameter> typeParameter_;
        private Type receiverType_;
        private int receiverTypeId_;
        private List<ValueParameter> valueParameter_;
        private TypeTable typeTable_;
        private List<Integer> versionRequirement_;
        private Contract contract_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private Function(final ExtendableBuilder<Function, ?> builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private Function(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static Function getDefaultInstance() {
            return Function.defaultInstance;
        }
        
        @Override
        public Function getDefaultInstanceForType() {
            return Function.defaultInstance;
        }
        
        private Function(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                            this.bitField0_ |= 0x2;
                            this.oldFlags_ = input.readInt32();
                            continue;
                        }
                        case 16: {
                            this.bitField0_ |= 0x4;
                            this.name_ = input.readInt32();
                            continue;
                        }
                        case 26: {
                            Type.Builder subBuilder = null;
                            if ((this.bitField0_ & 0x8) == 0x8) {
                                subBuilder = this.returnType_.toBuilder();
                            }
                            this.returnType_ = input.readMessage(Type.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(this.returnType_);
                                this.returnType_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 0x8;
                            continue;
                        }
                        case 34: {
                            if ((mutable_bitField0_ & 0x20) != 0x20) {
                                this.typeParameter_ = new ArrayList<TypeParameter>();
                                mutable_bitField0_ |= 0x20;
                            }
                            this.typeParameter_.add(input.readMessage(TypeParameter.PARSER, extensionRegistry));
                            continue;
                        }
                        case 42: {
                            Type.Builder subBuilder = null;
                            if ((this.bitField0_ & 0x20) == 0x20) {
                                subBuilder = this.receiverType_.toBuilder();
                            }
                            this.receiverType_ = input.readMessage(Type.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(this.receiverType_);
                                this.receiverType_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 0x20;
                            continue;
                        }
                        case 50: {
                            if ((mutable_bitField0_ & 0x100) != 0x100) {
                                this.valueParameter_ = new ArrayList<ValueParameter>();
                                mutable_bitField0_ |= 0x100;
                            }
                            this.valueParameter_.add(input.readMessage(ValueParameter.PARSER, extensionRegistry));
                            continue;
                        }
                        case 56: {
                            this.bitField0_ |= 0x10;
                            this.returnTypeId_ = input.readInt32();
                            continue;
                        }
                        case 64: {
                            this.bitField0_ |= 0x40;
                            this.receiverTypeId_ = input.readInt32();
                            continue;
                        }
                        case 72: {
                            this.bitField0_ |= 0x1;
                            this.flags_ = input.readInt32();
                            continue;
                        }
                        case 242: {
                            TypeTable.Builder subBuilder2 = null;
                            if ((this.bitField0_ & 0x80) == 0x80) {
                                subBuilder2 = this.typeTable_.toBuilder();
                            }
                            this.typeTable_ = input.readMessage(TypeTable.PARSER, extensionRegistry);
                            if (subBuilder2 != null) {
                                subBuilder2.mergeFrom(this.typeTable_);
                                this.typeTable_ = subBuilder2.buildPartial();
                            }
                            this.bitField0_ |= 0x80;
                            continue;
                        }
                        case 248: {
                            if ((mutable_bitField0_ & 0x400) != 0x400) {
                                this.versionRequirement_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x400;
                            }
                            this.versionRequirement_.add(input.readInt32());
                            continue;
                        }
                        case 250: {
                            final int length = input.readRawVarint32();
                            final int limit = input.pushLimit(length);
                            if ((mutable_bitField0_ & 0x400) != 0x400 && input.getBytesUntilLimit() > 0) {
                                this.versionRequirement_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x400;
                            }
                            while (input.getBytesUntilLimit() > 0) {
                                this.versionRequirement_.add(input.readInt32());
                            }
                            input.popLimit(limit);
                            continue;
                        }
                        case 258: {
                            Contract.Builder subBuilder3 = null;
                            if ((this.bitField0_ & 0x100) == 0x100) {
                                subBuilder3 = this.contract_.toBuilder();
                            }
                            this.contract_ = input.readMessage(Contract.PARSER, extensionRegistry);
                            if (subBuilder3 != null) {
                                subBuilder3.mergeFrom(this.contract_);
                                this.contract_ = subBuilder3.buildPartial();
                            }
                            this.bitField0_ |= 0x100;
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
                if ((mutable_bitField0_ & 0x20) == 0x20) {
                    this.typeParameter_ = Collections.unmodifiableList((List<? extends TypeParameter>)this.typeParameter_);
                }
                if ((mutable_bitField0_ & 0x100) == 0x100) {
                    this.valueParameter_ = Collections.unmodifiableList((List<? extends ValueParameter>)this.valueParameter_);
                }
                if ((mutable_bitField0_ & 0x400) == 0x400) {
                    this.versionRequirement_ = Collections.unmodifiableList((List<? extends Integer>)this.versionRequirement_);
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
        public Parser<Function> getParserForType() {
            return Function.PARSER;
        }
        
        public boolean hasFlags() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public int getFlags() {
            return this.flags_;
        }
        
        public boolean hasOldFlags() {
            return (this.bitField0_ & 0x2) == 0x2;
        }
        
        public int getOldFlags() {
            return this.oldFlags_;
        }
        
        public boolean hasName() {
            return (this.bitField0_ & 0x4) == 0x4;
        }
        
        public int getName() {
            return this.name_;
        }
        
        public boolean hasReturnType() {
            return (this.bitField0_ & 0x8) == 0x8;
        }
        
        public Type getReturnType() {
            return this.returnType_;
        }
        
        public boolean hasReturnTypeId() {
            return (this.bitField0_ & 0x10) == 0x10;
        }
        
        public int getReturnTypeId() {
            return this.returnTypeId_;
        }
        
        public List<TypeParameter> getTypeParameterList() {
            return this.typeParameter_;
        }
        
        public int getTypeParameterCount() {
            return this.typeParameter_.size();
        }
        
        public TypeParameter getTypeParameter(final int index) {
            return this.typeParameter_.get(index);
        }
        
        public boolean hasReceiverType() {
            return (this.bitField0_ & 0x20) == 0x20;
        }
        
        public Type getReceiverType() {
            return this.receiverType_;
        }
        
        public boolean hasReceiverTypeId() {
            return (this.bitField0_ & 0x40) == 0x40;
        }
        
        public int getReceiverTypeId() {
            return this.receiverTypeId_;
        }
        
        public List<ValueParameter> getValueParameterList() {
            return this.valueParameter_;
        }
        
        public int getValueParameterCount() {
            return this.valueParameter_.size();
        }
        
        public ValueParameter getValueParameter(final int index) {
            return this.valueParameter_.get(index);
        }
        
        public boolean hasTypeTable() {
            return (this.bitField0_ & 0x80) == 0x80;
        }
        
        public TypeTable getTypeTable() {
            return this.typeTable_;
        }
        
        public List<Integer> getVersionRequirementList() {
            return this.versionRequirement_;
        }
        
        public boolean hasContract() {
            return (this.bitField0_ & 0x100) == 0x100;
        }
        
        public Contract getContract() {
            return this.contract_;
        }
        
        private void initFields() {
            this.flags_ = 6;
            this.oldFlags_ = 6;
            this.name_ = 0;
            this.returnType_ = Type.getDefaultInstance();
            this.returnTypeId_ = 0;
            this.typeParameter_ = Collections.emptyList();
            this.receiverType_ = Type.getDefaultInstance();
            this.receiverTypeId_ = 0;
            this.valueParameter_ = Collections.emptyList();
            this.typeTable_ = TypeTable.getDefaultInstance();
            this.versionRequirement_ = Collections.emptyList();
            this.contract_ = Contract.getDefaultInstance();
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
            if (!this.hasName()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (this.hasReturnType() && !this.getReturnType().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            for (int i = 0; i < this.getTypeParameterCount(); ++i) {
                if (!this.getTypeParameter(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            if (this.hasReceiverType() && !this.getReceiverType().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            for (int i = 0; i < this.getValueParameterCount(); ++i) {
                if (!this.getValueParameter(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            if (this.hasTypeTable() && !this.getTypeTable().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (this.hasContract() && !this.getContract().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (!this.extensionsAreInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            final ExtensionWriter extensionWriter = this.newExtensionWriter();
            if ((this.bitField0_ & 0x2) == 0x2) {
                output.writeInt32(1, this.oldFlags_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                output.writeInt32(2, this.name_);
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                output.writeMessage(3, this.returnType_);
            }
            for (int i = 0; i < this.typeParameter_.size(); ++i) {
                output.writeMessage(4, this.typeParameter_.get(i));
            }
            if ((this.bitField0_ & 0x20) == 0x20) {
                output.writeMessage(5, this.receiverType_);
            }
            for (int i = 0; i < this.valueParameter_.size(); ++i) {
                output.writeMessage(6, this.valueParameter_.get(i));
            }
            if ((this.bitField0_ & 0x10) == 0x10) {
                output.writeInt32(7, this.returnTypeId_);
            }
            if ((this.bitField0_ & 0x40) == 0x40) {
                output.writeInt32(8, this.receiverTypeId_);
            }
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeInt32(9, this.flags_);
            }
            if ((this.bitField0_ & 0x80) == 0x80) {
                output.writeMessage(30, this.typeTable_);
            }
            for (int i = 0; i < this.versionRequirement_.size(); ++i) {
                output.writeInt32(31, this.versionRequirement_.get(i));
            }
            if ((this.bitField0_ & 0x100) == 0x100) {
                output.writeMessage(32, this.contract_);
            }
            extensionWriter.writeUntil(19000, output);
            output.writeRawBytes(this.unknownFields);
        }
        
        @Override
        public int getSerializedSize() {
            int size = this.memoizedSerializedSize;
            if (size != -1) {
                return size;
            }
            size = 0;
            if ((this.bitField0_ & 0x2) == 0x2) {
                size += CodedOutputStream.computeInt32Size(1, this.oldFlags_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                size += CodedOutputStream.computeInt32Size(2, this.name_);
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                size += CodedOutputStream.computeMessageSize(3, this.returnType_);
            }
            for (int i = 0; i < this.typeParameter_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(4, this.typeParameter_.get(i));
            }
            if ((this.bitField0_ & 0x20) == 0x20) {
                size += CodedOutputStream.computeMessageSize(5, this.receiverType_);
            }
            for (int i = 0; i < this.valueParameter_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(6, this.valueParameter_.get(i));
            }
            if ((this.bitField0_ & 0x10) == 0x10) {
                size += CodedOutputStream.computeInt32Size(7, this.returnTypeId_);
            }
            if ((this.bitField0_ & 0x40) == 0x40) {
                size += CodedOutputStream.computeInt32Size(8, this.receiverTypeId_);
            }
            if ((this.bitField0_ & 0x1) == 0x1) {
                size += CodedOutputStream.computeInt32Size(9, this.flags_);
            }
            if ((this.bitField0_ & 0x80) == 0x80) {
                size += CodedOutputStream.computeMessageSize(30, this.typeTable_);
            }
            int dataSize = 0;
            for (int j = 0; j < this.versionRequirement_.size(); ++j) {
                dataSize += CodedOutputStream.computeInt32SizeNoTag(this.versionRequirement_.get(j));
            }
            size += dataSize;
            size += 2 * this.getVersionRequirementList().size();
            if ((this.bitField0_ & 0x100) == 0x100) {
                size += CodedOutputStream.computeMessageSize(32, this.contract_);
            }
            size += this.extensionsSerializedSize();
            size += this.unknownFields.size();
            return this.memoizedSerializedSize = size;
        }
        
        public static Function parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return Function.PARSER.parseFrom(input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return create();
        }
        
        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }
        
        public static Builder newBuilder(final Function prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            Function.PARSER = new AbstractParser<Function>() {
                @Override
                public Function parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new Function(input, extensionRegistry);
                }
            };
            (defaultInstance = new Function(true)).initFields();
        }
        
        public static final class Builder extends ExtendableBuilder<Function, Builder> implements ProtoBuf$FunctionOrBuilder
        {
            private int bitField0_;
            private int flags_;
            private int oldFlags_;
            private int name_;
            private Type returnType_;
            private int returnTypeId_;
            private List<TypeParameter> typeParameter_;
            private Type receiverType_;
            private int receiverTypeId_;
            private List<ValueParameter> valueParameter_;
            private TypeTable typeTable_;
            private List<Integer> versionRequirement_;
            private Contract contract_;
            
            private Builder() {
                this.flags_ = 6;
                this.oldFlags_ = 6;
                this.returnType_ = Type.getDefaultInstance();
                this.typeParameter_ = Collections.emptyList();
                this.receiverType_ = Type.getDefaultInstance();
                this.valueParameter_ = Collections.emptyList();
                this.typeTable_ = TypeTable.getDefaultInstance();
                this.versionRequirement_ = Collections.emptyList();
                this.contract_ = Contract.getDefaultInstance();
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
            public Function getDefaultInstanceForType() {
                return Function.getDefaultInstance();
            }
            
            @Override
            public Function build() {
                final Function result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public Function buildPartial() {
                final Function result = new Function((ExtendableBuilder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 0x1) == 0x1) {
                    to_bitField0_ |= 0x1;
                }
                result.flags_ = this.flags_;
                if ((from_bitField0_ & 0x2) == 0x2) {
                    to_bitField0_ |= 0x2;
                }
                result.oldFlags_ = this.oldFlags_;
                if ((from_bitField0_ & 0x4) == 0x4) {
                    to_bitField0_ |= 0x4;
                }
                result.name_ = this.name_;
                if ((from_bitField0_ & 0x8) == 0x8) {
                    to_bitField0_ |= 0x8;
                }
                result.returnType_ = this.returnType_;
                if ((from_bitField0_ & 0x10) == 0x10) {
                    to_bitField0_ |= 0x10;
                }
                result.returnTypeId_ = this.returnTypeId_;
                if ((this.bitField0_ & 0x20) == 0x20) {
                    this.typeParameter_ = Collections.unmodifiableList((List<? extends TypeParameter>)this.typeParameter_);
                    this.bitField0_ &= 0xFFFFFFDF;
                }
                result.typeParameter_ = this.typeParameter_;
                if ((from_bitField0_ & 0x40) == 0x40) {
                    to_bitField0_ |= 0x20;
                }
                result.receiverType_ = this.receiverType_;
                if ((from_bitField0_ & 0x80) == 0x80) {
                    to_bitField0_ |= 0x40;
                }
                result.receiverTypeId_ = this.receiverTypeId_;
                if ((this.bitField0_ & 0x100) == 0x100) {
                    this.valueParameter_ = Collections.unmodifiableList((List<? extends ValueParameter>)this.valueParameter_);
                    this.bitField0_ &= 0xFFFFFEFF;
                }
                result.valueParameter_ = this.valueParameter_;
                if ((from_bitField0_ & 0x200) == 0x200) {
                    to_bitField0_ |= 0x80;
                }
                result.typeTable_ = this.typeTable_;
                if ((this.bitField0_ & 0x400) == 0x400) {
                    this.versionRequirement_ = Collections.unmodifiableList((List<? extends Integer>)this.versionRequirement_);
                    this.bitField0_ &= 0xFFFFFBFF;
                }
                result.versionRequirement_ = this.versionRequirement_;
                if ((from_bitField0_ & 0x800) == 0x800) {
                    to_bitField0_ |= 0x100;
                }
                result.contract_ = this.contract_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final Function other) {
                if (other == Function.getDefaultInstance()) {
                    return this;
                }
                if (other.hasFlags()) {
                    this.setFlags(other.getFlags());
                }
                if (other.hasOldFlags()) {
                    this.setOldFlags(other.getOldFlags());
                }
                if (other.hasName()) {
                    this.setName(other.getName());
                }
                if (other.hasReturnType()) {
                    this.mergeReturnType(other.getReturnType());
                }
                if (other.hasReturnTypeId()) {
                    this.setReturnTypeId(other.getReturnTypeId());
                }
                if (!other.typeParameter_.isEmpty()) {
                    if (this.typeParameter_.isEmpty()) {
                        this.typeParameter_ = other.typeParameter_;
                        this.bitField0_ &= 0xFFFFFFDF;
                    }
                    else {
                        this.ensureTypeParameterIsMutable();
                        this.typeParameter_.addAll(other.typeParameter_);
                    }
                }
                if (other.hasReceiverType()) {
                    this.mergeReceiverType(other.getReceiverType());
                }
                if (other.hasReceiverTypeId()) {
                    this.setReceiverTypeId(other.getReceiverTypeId());
                }
                if (!other.valueParameter_.isEmpty()) {
                    if (this.valueParameter_.isEmpty()) {
                        this.valueParameter_ = other.valueParameter_;
                        this.bitField0_ &= 0xFFFFFEFF;
                    }
                    else {
                        this.ensureValueParameterIsMutable();
                        this.valueParameter_.addAll(other.valueParameter_);
                    }
                }
                if (other.hasTypeTable()) {
                    this.mergeTypeTable(other.getTypeTable());
                }
                if (!other.versionRequirement_.isEmpty()) {
                    if (this.versionRequirement_.isEmpty()) {
                        this.versionRequirement_ = other.versionRequirement_;
                        this.bitField0_ &= 0xFFFFFBFF;
                    }
                    else {
                        this.ensureVersionRequirementIsMutable();
                        this.versionRequirement_.addAll(other.versionRequirement_);
                    }
                }
                if (other.hasContract()) {
                    this.mergeContract(other.getContract());
                }
                ((ExtendableBuilder<Function, BuilderType>)this).mergeExtensionFields(other);
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                if (!this.hasName()) {
                    return false;
                }
                if (this.hasReturnType() && !this.getReturnType().isInitialized()) {
                    return false;
                }
                for (int i = 0; i < this.getTypeParameterCount(); ++i) {
                    if (!this.getTypeParameter(i).isInitialized()) {
                        return false;
                    }
                }
                if (this.hasReceiverType() && !this.getReceiverType().isInitialized()) {
                    return false;
                }
                for (int i = 0; i < this.getValueParameterCount(); ++i) {
                    if (!this.getValueParameter(i).isInitialized()) {
                        return false;
                    }
                }
                return (!this.hasTypeTable() || this.getTypeTable().isInitialized()) && (!this.hasContract() || this.getContract().isInitialized()) && this.extensionsAreInitialized();
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                Function parsedMessage = null;
                try {
                    parsedMessage = Function.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (Function)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            public Builder setFlags(final int value) {
                this.bitField0_ |= 0x1;
                this.flags_ = value;
                return this;
            }
            
            public Builder setOldFlags(final int value) {
                this.bitField0_ |= 0x2;
                this.oldFlags_ = value;
                return this;
            }
            
            public boolean hasName() {
                return (this.bitField0_ & 0x4) == 0x4;
            }
            
            public Builder setName(final int value) {
                this.bitField0_ |= 0x4;
                this.name_ = value;
                return this;
            }
            
            public boolean hasReturnType() {
                return (this.bitField0_ & 0x8) == 0x8;
            }
            
            public Type getReturnType() {
                return this.returnType_;
            }
            
            public Builder mergeReturnType(final Type value) {
                if ((this.bitField0_ & 0x8) == 0x8 && this.returnType_ != Type.getDefaultInstance()) {
                    this.returnType_ = Type.newBuilder(this.returnType_).mergeFrom(value).buildPartial();
                }
                else {
                    this.returnType_ = value;
                }
                this.bitField0_ |= 0x8;
                return this;
            }
            
            public Builder setReturnTypeId(final int value) {
                this.bitField0_ |= 0x10;
                this.returnTypeId_ = value;
                return this;
            }
            
            private void ensureTypeParameterIsMutable() {
                if ((this.bitField0_ & 0x20) != 0x20) {
                    this.typeParameter_ = new ArrayList<TypeParameter>(this.typeParameter_);
                    this.bitField0_ |= 0x20;
                }
            }
            
            public int getTypeParameterCount() {
                return this.typeParameter_.size();
            }
            
            public TypeParameter getTypeParameter(final int index) {
                return this.typeParameter_.get(index);
            }
            
            public boolean hasReceiverType() {
                return (this.bitField0_ & 0x40) == 0x40;
            }
            
            public Type getReceiverType() {
                return this.receiverType_;
            }
            
            public Builder mergeReceiverType(final Type value) {
                if ((this.bitField0_ & 0x40) == 0x40 && this.receiverType_ != Type.getDefaultInstance()) {
                    this.receiverType_ = Type.newBuilder(this.receiverType_).mergeFrom(value).buildPartial();
                }
                else {
                    this.receiverType_ = value;
                }
                this.bitField0_ |= 0x40;
                return this;
            }
            
            public Builder setReceiverTypeId(final int value) {
                this.bitField0_ |= 0x80;
                this.receiverTypeId_ = value;
                return this;
            }
            
            private void ensureValueParameterIsMutable() {
                if ((this.bitField0_ & 0x100) != 0x100) {
                    this.valueParameter_ = new ArrayList<ValueParameter>(this.valueParameter_);
                    this.bitField0_ |= 0x100;
                }
            }
            
            public int getValueParameterCount() {
                return this.valueParameter_.size();
            }
            
            public ValueParameter getValueParameter(final int index) {
                return this.valueParameter_.get(index);
            }
            
            public boolean hasTypeTable() {
                return (this.bitField0_ & 0x200) == 0x200;
            }
            
            public TypeTable getTypeTable() {
                return this.typeTable_;
            }
            
            public Builder mergeTypeTable(final TypeTable value) {
                if ((this.bitField0_ & 0x200) == 0x200 && this.typeTable_ != TypeTable.getDefaultInstance()) {
                    this.typeTable_ = TypeTable.newBuilder(this.typeTable_).mergeFrom(value).buildPartial();
                }
                else {
                    this.typeTable_ = value;
                }
                this.bitField0_ |= 0x200;
                return this;
            }
            
            private void ensureVersionRequirementIsMutable() {
                if ((this.bitField0_ & 0x400) != 0x400) {
                    this.versionRequirement_ = new ArrayList<Integer>(this.versionRequirement_);
                    this.bitField0_ |= 0x400;
                }
            }
            
            public boolean hasContract() {
                return (this.bitField0_ & 0x800) == 0x800;
            }
            
            public Contract getContract() {
                return this.contract_;
            }
            
            public Builder mergeContract(final Contract value) {
                if ((this.bitField0_ & 0x800) == 0x800 && this.contract_ != Contract.getDefaultInstance()) {
                    this.contract_ = Contract.newBuilder(this.contract_).mergeFrom(value).buildPartial();
                }
                else {
                    this.contract_ = value;
                }
                this.bitField0_ |= 0x800;
                return this;
            }
        }
    }
    
    public static final class Property extends ExtendableMessage<Property> implements ProtoBuf$PropertyOrBuilder
    {
        private static final Property defaultInstance;
        private final ByteString unknownFields;
        public static Parser<Property> PARSER;
        private int bitField0_;
        private int flags_;
        private int oldFlags_;
        private int name_;
        private Type returnType_;
        private int returnTypeId_;
        private List<TypeParameter> typeParameter_;
        private Type receiverType_;
        private int receiverTypeId_;
        private ValueParameter setterValueParameter_;
        private int getterFlags_;
        private int setterFlags_;
        private List<Integer> versionRequirement_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private Property(final ExtendableBuilder<Property, ?> builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private Property(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static Property getDefaultInstance() {
            return Property.defaultInstance;
        }
        
        @Override
        public Property getDefaultInstanceForType() {
            return Property.defaultInstance;
        }
        
        private Property(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                            this.bitField0_ |= 0x2;
                            this.oldFlags_ = input.readInt32();
                            continue;
                        }
                        case 16: {
                            this.bitField0_ |= 0x4;
                            this.name_ = input.readInt32();
                            continue;
                        }
                        case 26: {
                            Type.Builder subBuilder = null;
                            if ((this.bitField0_ & 0x8) == 0x8) {
                                subBuilder = this.returnType_.toBuilder();
                            }
                            this.returnType_ = input.readMessage(Type.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(this.returnType_);
                                this.returnType_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 0x8;
                            continue;
                        }
                        case 34: {
                            if ((mutable_bitField0_ & 0x20) != 0x20) {
                                this.typeParameter_ = new ArrayList<TypeParameter>();
                                mutable_bitField0_ |= 0x20;
                            }
                            this.typeParameter_.add(input.readMessage(TypeParameter.PARSER, extensionRegistry));
                            continue;
                        }
                        case 42: {
                            Type.Builder subBuilder = null;
                            if ((this.bitField0_ & 0x20) == 0x20) {
                                subBuilder = this.receiverType_.toBuilder();
                            }
                            this.receiverType_ = input.readMessage(Type.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(this.receiverType_);
                                this.receiverType_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 0x20;
                            continue;
                        }
                        case 50: {
                            ValueParameter.Builder subBuilder2 = null;
                            if ((this.bitField0_ & 0x80) == 0x80) {
                                subBuilder2 = this.setterValueParameter_.toBuilder();
                            }
                            this.setterValueParameter_ = input.readMessage(ValueParameter.PARSER, extensionRegistry);
                            if (subBuilder2 != null) {
                                subBuilder2.mergeFrom(this.setterValueParameter_);
                                this.setterValueParameter_ = subBuilder2.buildPartial();
                            }
                            this.bitField0_ |= 0x80;
                            continue;
                        }
                        case 56: {
                            this.bitField0_ |= 0x100;
                            this.getterFlags_ = input.readInt32();
                            continue;
                        }
                        case 64: {
                            this.bitField0_ |= 0x200;
                            this.setterFlags_ = input.readInt32();
                            continue;
                        }
                        case 72: {
                            this.bitField0_ |= 0x10;
                            this.returnTypeId_ = input.readInt32();
                            continue;
                        }
                        case 80: {
                            this.bitField0_ |= 0x40;
                            this.receiverTypeId_ = input.readInt32();
                            continue;
                        }
                        case 88: {
                            this.bitField0_ |= 0x1;
                            this.flags_ = input.readInt32();
                            continue;
                        }
                        case 248: {
                            if ((mutable_bitField0_ & 0x800) != 0x800) {
                                this.versionRequirement_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x800;
                            }
                            this.versionRequirement_.add(input.readInt32());
                            continue;
                        }
                        case 250: {
                            final int length = input.readRawVarint32();
                            final int limit = input.pushLimit(length);
                            if ((mutable_bitField0_ & 0x800) != 0x800 && input.getBytesUntilLimit() > 0) {
                                this.versionRequirement_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x800;
                            }
                            while (input.getBytesUntilLimit() > 0) {
                                this.versionRequirement_.add(input.readInt32());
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
                if ((mutable_bitField0_ & 0x20) == 0x20) {
                    this.typeParameter_ = Collections.unmodifiableList((List<? extends TypeParameter>)this.typeParameter_);
                }
                if ((mutable_bitField0_ & 0x800) == 0x800) {
                    this.versionRequirement_ = Collections.unmodifiableList((List<? extends Integer>)this.versionRequirement_);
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
        public Parser<Property> getParserForType() {
            return Property.PARSER;
        }
        
        public boolean hasFlags() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public int getFlags() {
            return this.flags_;
        }
        
        public boolean hasOldFlags() {
            return (this.bitField0_ & 0x2) == 0x2;
        }
        
        public int getOldFlags() {
            return this.oldFlags_;
        }
        
        public boolean hasName() {
            return (this.bitField0_ & 0x4) == 0x4;
        }
        
        public int getName() {
            return this.name_;
        }
        
        public boolean hasReturnType() {
            return (this.bitField0_ & 0x8) == 0x8;
        }
        
        public Type getReturnType() {
            return this.returnType_;
        }
        
        public boolean hasReturnTypeId() {
            return (this.bitField0_ & 0x10) == 0x10;
        }
        
        public int getReturnTypeId() {
            return this.returnTypeId_;
        }
        
        public List<TypeParameter> getTypeParameterList() {
            return this.typeParameter_;
        }
        
        public int getTypeParameterCount() {
            return this.typeParameter_.size();
        }
        
        public TypeParameter getTypeParameter(final int index) {
            return this.typeParameter_.get(index);
        }
        
        public boolean hasReceiverType() {
            return (this.bitField0_ & 0x20) == 0x20;
        }
        
        public Type getReceiverType() {
            return this.receiverType_;
        }
        
        public boolean hasReceiverTypeId() {
            return (this.bitField0_ & 0x40) == 0x40;
        }
        
        public int getReceiverTypeId() {
            return this.receiverTypeId_;
        }
        
        public boolean hasSetterValueParameter() {
            return (this.bitField0_ & 0x80) == 0x80;
        }
        
        public ValueParameter getSetterValueParameter() {
            return this.setterValueParameter_;
        }
        
        public boolean hasGetterFlags() {
            return (this.bitField0_ & 0x100) == 0x100;
        }
        
        public int getGetterFlags() {
            return this.getterFlags_;
        }
        
        public boolean hasSetterFlags() {
            return (this.bitField0_ & 0x200) == 0x200;
        }
        
        public int getSetterFlags() {
            return this.setterFlags_;
        }
        
        public List<Integer> getVersionRequirementList() {
            return this.versionRequirement_;
        }
        
        private void initFields() {
            this.flags_ = 518;
            this.oldFlags_ = 2054;
            this.name_ = 0;
            this.returnType_ = Type.getDefaultInstance();
            this.returnTypeId_ = 0;
            this.typeParameter_ = Collections.emptyList();
            this.receiverType_ = Type.getDefaultInstance();
            this.receiverTypeId_ = 0;
            this.setterValueParameter_ = ValueParameter.getDefaultInstance();
            this.getterFlags_ = 0;
            this.setterFlags_ = 0;
            this.versionRequirement_ = Collections.emptyList();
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
            if (!this.hasName()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (this.hasReturnType() && !this.getReturnType().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            for (int i = 0; i < this.getTypeParameterCount(); ++i) {
                if (!this.getTypeParameter(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            if (this.hasReceiverType() && !this.getReceiverType().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (this.hasSetterValueParameter() && !this.getSetterValueParameter().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (!this.extensionsAreInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            final ExtensionWriter extensionWriter = this.newExtensionWriter();
            if ((this.bitField0_ & 0x2) == 0x2) {
                output.writeInt32(1, this.oldFlags_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                output.writeInt32(2, this.name_);
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                output.writeMessage(3, this.returnType_);
            }
            for (int i = 0; i < this.typeParameter_.size(); ++i) {
                output.writeMessage(4, this.typeParameter_.get(i));
            }
            if ((this.bitField0_ & 0x20) == 0x20) {
                output.writeMessage(5, this.receiverType_);
            }
            if ((this.bitField0_ & 0x80) == 0x80) {
                output.writeMessage(6, this.setterValueParameter_);
            }
            if ((this.bitField0_ & 0x100) == 0x100) {
                output.writeInt32(7, this.getterFlags_);
            }
            if ((this.bitField0_ & 0x200) == 0x200) {
                output.writeInt32(8, this.setterFlags_);
            }
            if ((this.bitField0_ & 0x10) == 0x10) {
                output.writeInt32(9, this.returnTypeId_);
            }
            if ((this.bitField0_ & 0x40) == 0x40) {
                output.writeInt32(10, this.receiverTypeId_);
            }
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeInt32(11, this.flags_);
            }
            for (int i = 0; i < this.versionRequirement_.size(); ++i) {
                output.writeInt32(31, this.versionRequirement_.get(i));
            }
            extensionWriter.writeUntil(19000, output);
            output.writeRawBytes(this.unknownFields);
        }
        
        @Override
        public int getSerializedSize() {
            int size = this.memoizedSerializedSize;
            if (size != -1) {
                return size;
            }
            size = 0;
            if ((this.bitField0_ & 0x2) == 0x2) {
                size += CodedOutputStream.computeInt32Size(1, this.oldFlags_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                size += CodedOutputStream.computeInt32Size(2, this.name_);
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                size += CodedOutputStream.computeMessageSize(3, this.returnType_);
            }
            for (int i = 0; i < this.typeParameter_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(4, this.typeParameter_.get(i));
            }
            if ((this.bitField0_ & 0x20) == 0x20) {
                size += CodedOutputStream.computeMessageSize(5, this.receiverType_);
            }
            if ((this.bitField0_ & 0x80) == 0x80) {
                size += CodedOutputStream.computeMessageSize(6, this.setterValueParameter_);
            }
            if ((this.bitField0_ & 0x100) == 0x100) {
                size += CodedOutputStream.computeInt32Size(7, this.getterFlags_);
            }
            if ((this.bitField0_ & 0x200) == 0x200) {
                size += CodedOutputStream.computeInt32Size(8, this.setterFlags_);
            }
            if ((this.bitField0_ & 0x10) == 0x10) {
                size += CodedOutputStream.computeInt32Size(9, this.returnTypeId_);
            }
            if ((this.bitField0_ & 0x40) == 0x40) {
                size += CodedOutputStream.computeInt32Size(10, this.receiverTypeId_);
            }
            if ((this.bitField0_ & 0x1) == 0x1) {
                size += CodedOutputStream.computeInt32Size(11, this.flags_);
            }
            int dataSize = 0;
            for (int j = 0; j < this.versionRequirement_.size(); ++j) {
                dataSize += CodedOutputStream.computeInt32SizeNoTag(this.versionRequirement_.get(j));
            }
            size += dataSize;
            size += 2 * this.getVersionRequirementList().size();
            size += this.extensionsSerializedSize();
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
        
        public static Builder newBuilder(final Property prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            Property.PARSER = new AbstractParser<Property>() {
                @Override
                public Property parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new Property(input, extensionRegistry);
                }
            };
            (defaultInstance = new Property(true)).initFields();
        }
        
        public static final class Builder extends ExtendableBuilder<Property, Builder> implements ProtoBuf$PropertyOrBuilder
        {
            private int bitField0_;
            private int flags_;
            private int oldFlags_;
            private int name_;
            private Type returnType_;
            private int returnTypeId_;
            private List<TypeParameter> typeParameter_;
            private Type receiverType_;
            private int receiverTypeId_;
            private ValueParameter setterValueParameter_;
            private int getterFlags_;
            private int setterFlags_;
            private List<Integer> versionRequirement_;
            
            private Builder() {
                this.flags_ = 518;
                this.oldFlags_ = 2054;
                this.returnType_ = Type.getDefaultInstance();
                this.typeParameter_ = Collections.emptyList();
                this.receiverType_ = Type.getDefaultInstance();
                this.setterValueParameter_ = ValueParameter.getDefaultInstance();
                this.versionRequirement_ = Collections.emptyList();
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
            public Property getDefaultInstanceForType() {
                return Property.getDefaultInstance();
            }
            
            @Override
            public Property build() {
                final Property result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public Property buildPartial() {
                final Property result = new Property((ExtendableBuilder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 0x1) == 0x1) {
                    to_bitField0_ |= 0x1;
                }
                result.flags_ = this.flags_;
                if ((from_bitField0_ & 0x2) == 0x2) {
                    to_bitField0_ |= 0x2;
                }
                result.oldFlags_ = this.oldFlags_;
                if ((from_bitField0_ & 0x4) == 0x4) {
                    to_bitField0_ |= 0x4;
                }
                result.name_ = this.name_;
                if ((from_bitField0_ & 0x8) == 0x8) {
                    to_bitField0_ |= 0x8;
                }
                result.returnType_ = this.returnType_;
                if ((from_bitField0_ & 0x10) == 0x10) {
                    to_bitField0_ |= 0x10;
                }
                result.returnTypeId_ = this.returnTypeId_;
                if ((this.bitField0_ & 0x20) == 0x20) {
                    this.typeParameter_ = Collections.unmodifiableList((List<? extends TypeParameter>)this.typeParameter_);
                    this.bitField0_ &= 0xFFFFFFDF;
                }
                result.typeParameter_ = this.typeParameter_;
                if ((from_bitField0_ & 0x40) == 0x40) {
                    to_bitField0_ |= 0x20;
                }
                result.receiverType_ = this.receiverType_;
                if ((from_bitField0_ & 0x80) == 0x80) {
                    to_bitField0_ |= 0x40;
                }
                result.receiverTypeId_ = this.receiverTypeId_;
                if ((from_bitField0_ & 0x100) == 0x100) {
                    to_bitField0_ |= 0x80;
                }
                result.setterValueParameter_ = this.setterValueParameter_;
                if ((from_bitField0_ & 0x200) == 0x200) {
                    to_bitField0_ |= 0x100;
                }
                result.getterFlags_ = this.getterFlags_;
                if ((from_bitField0_ & 0x400) == 0x400) {
                    to_bitField0_ |= 0x200;
                }
                result.setterFlags_ = this.setterFlags_;
                if ((this.bitField0_ & 0x800) == 0x800) {
                    this.versionRequirement_ = Collections.unmodifiableList((List<? extends Integer>)this.versionRequirement_);
                    this.bitField0_ &= 0xFFFFF7FF;
                }
                result.versionRequirement_ = this.versionRequirement_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final Property other) {
                if (other == Property.getDefaultInstance()) {
                    return this;
                }
                if (other.hasFlags()) {
                    this.setFlags(other.getFlags());
                }
                if (other.hasOldFlags()) {
                    this.setOldFlags(other.getOldFlags());
                }
                if (other.hasName()) {
                    this.setName(other.getName());
                }
                if (other.hasReturnType()) {
                    this.mergeReturnType(other.getReturnType());
                }
                if (other.hasReturnTypeId()) {
                    this.setReturnTypeId(other.getReturnTypeId());
                }
                if (!other.typeParameter_.isEmpty()) {
                    if (this.typeParameter_.isEmpty()) {
                        this.typeParameter_ = other.typeParameter_;
                        this.bitField0_ &= 0xFFFFFFDF;
                    }
                    else {
                        this.ensureTypeParameterIsMutable();
                        this.typeParameter_.addAll(other.typeParameter_);
                    }
                }
                if (other.hasReceiverType()) {
                    this.mergeReceiverType(other.getReceiverType());
                }
                if (other.hasReceiverTypeId()) {
                    this.setReceiverTypeId(other.getReceiverTypeId());
                }
                if (other.hasSetterValueParameter()) {
                    this.mergeSetterValueParameter(other.getSetterValueParameter());
                }
                if (other.hasGetterFlags()) {
                    this.setGetterFlags(other.getGetterFlags());
                }
                if (other.hasSetterFlags()) {
                    this.setSetterFlags(other.getSetterFlags());
                }
                if (!other.versionRequirement_.isEmpty()) {
                    if (this.versionRequirement_.isEmpty()) {
                        this.versionRequirement_ = other.versionRequirement_;
                        this.bitField0_ &= 0xFFFFF7FF;
                    }
                    else {
                        this.ensureVersionRequirementIsMutable();
                        this.versionRequirement_.addAll(other.versionRequirement_);
                    }
                }
                ((ExtendableBuilder<Property, BuilderType>)this).mergeExtensionFields(other);
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                if (!this.hasName()) {
                    return false;
                }
                if (this.hasReturnType() && !this.getReturnType().isInitialized()) {
                    return false;
                }
                for (int i = 0; i < this.getTypeParameterCount(); ++i) {
                    if (!this.getTypeParameter(i).isInitialized()) {
                        return false;
                    }
                }
                return (!this.hasReceiverType() || this.getReceiverType().isInitialized()) && (!this.hasSetterValueParameter() || this.getSetterValueParameter().isInitialized()) && this.extensionsAreInitialized();
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                Property parsedMessage = null;
                try {
                    parsedMessage = Property.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (Property)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            public Builder setFlags(final int value) {
                this.bitField0_ |= 0x1;
                this.flags_ = value;
                return this;
            }
            
            public Builder setOldFlags(final int value) {
                this.bitField0_ |= 0x2;
                this.oldFlags_ = value;
                return this;
            }
            
            public boolean hasName() {
                return (this.bitField0_ & 0x4) == 0x4;
            }
            
            public Builder setName(final int value) {
                this.bitField0_ |= 0x4;
                this.name_ = value;
                return this;
            }
            
            public boolean hasReturnType() {
                return (this.bitField0_ & 0x8) == 0x8;
            }
            
            public Type getReturnType() {
                return this.returnType_;
            }
            
            public Builder mergeReturnType(final Type value) {
                if ((this.bitField0_ & 0x8) == 0x8 && this.returnType_ != Type.getDefaultInstance()) {
                    this.returnType_ = Type.newBuilder(this.returnType_).mergeFrom(value).buildPartial();
                }
                else {
                    this.returnType_ = value;
                }
                this.bitField0_ |= 0x8;
                return this;
            }
            
            public Builder setReturnTypeId(final int value) {
                this.bitField0_ |= 0x10;
                this.returnTypeId_ = value;
                return this;
            }
            
            private void ensureTypeParameterIsMutable() {
                if ((this.bitField0_ & 0x20) != 0x20) {
                    this.typeParameter_ = new ArrayList<TypeParameter>(this.typeParameter_);
                    this.bitField0_ |= 0x20;
                }
            }
            
            public int getTypeParameterCount() {
                return this.typeParameter_.size();
            }
            
            public TypeParameter getTypeParameter(final int index) {
                return this.typeParameter_.get(index);
            }
            
            public boolean hasReceiverType() {
                return (this.bitField0_ & 0x40) == 0x40;
            }
            
            public Type getReceiverType() {
                return this.receiverType_;
            }
            
            public Builder mergeReceiverType(final Type value) {
                if ((this.bitField0_ & 0x40) == 0x40 && this.receiverType_ != Type.getDefaultInstance()) {
                    this.receiverType_ = Type.newBuilder(this.receiverType_).mergeFrom(value).buildPartial();
                }
                else {
                    this.receiverType_ = value;
                }
                this.bitField0_ |= 0x40;
                return this;
            }
            
            public Builder setReceiverTypeId(final int value) {
                this.bitField0_ |= 0x80;
                this.receiverTypeId_ = value;
                return this;
            }
            
            public boolean hasSetterValueParameter() {
                return (this.bitField0_ & 0x100) == 0x100;
            }
            
            public ValueParameter getSetterValueParameter() {
                return this.setterValueParameter_;
            }
            
            public Builder mergeSetterValueParameter(final ValueParameter value) {
                if ((this.bitField0_ & 0x100) == 0x100 && this.setterValueParameter_ != ValueParameter.getDefaultInstance()) {
                    this.setterValueParameter_ = ValueParameter.newBuilder(this.setterValueParameter_).mergeFrom(value).buildPartial();
                }
                else {
                    this.setterValueParameter_ = value;
                }
                this.bitField0_ |= 0x100;
                return this;
            }
            
            public Builder setGetterFlags(final int value) {
                this.bitField0_ |= 0x200;
                this.getterFlags_ = value;
                return this;
            }
            
            public Builder setSetterFlags(final int value) {
                this.bitField0_ |= 0x400;
                this.setterFlags_ = value;
                return this;
            }
            
            private void ensureVersionRequirementIsMutable() {
                if ((this.bitField0_ & 0x800) != 0x800) {
                    this.versionRequirement_ = new ArrayList<Integer>(this.versionRequirement_);
                    this.bitField0_ |= 0x800;
                }
            }
        }
    }
    
    public static final class ValueParameter extends ExtendableMessage<ValueParameter> implements ProtoBuf$ValueParameterOrBuilder
    {
        private static final ValueParameter defaultInstance;
        private final ByteString unknownFields;
        public static Parser<ValueParameter> PARSER;
        private int bitField0_;
        private int flags_;
        private int name_;
        private Type type_;
        private int typeId_;
        private Type varargElementType_;
        private int varargElementTypeId_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private ValueParameter(final ExtendableBuilder<ValueParameter, ?> builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private ValueParameter(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static ValueParameter getDefaultInstance() {
            return ValueParameter.defaultInstance;
        }
        
        @Override
        public ValueParameter getDefaultInstanceForType() {
            return ValueParameter.defaultInstance;
        }
        
        private ValueParameter(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                            this.flags_ = input.readInt32();
                            continue;
                        }
                        case 16: {
                            this.bitField0_ |= 0x2;
                            this.name_ = input.readInt32();
                            continue;
                        }
                        case 26: {
                            Type.Builder subBuilder = null;
                            if ((this.bitField0_ & 0x4) == 0x4) {
                                subBuilder = this.type_.toBuilder();
                            }
                            this.type_ = input.readMessage(Type.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(this.type_);
                                this.type_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 0x4;
                            continue;
                        }
                        case 34: {
                            Type.Builder subBuilder = null;
                            if ((this.bitField0_ & 0x10) == 0x10) {
                                subBuilder = this.varargElementType_.toBuilder();
                            }
                            this.varargElementType_ = input.readMessage(Type.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(this.varargElementType_);
                                this.varargElementType_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 0x10;
                            continue;
                        }
                        case 40: {
                            this.bitField0_ |= 0x8;
                            this.typeId_ = input.readInt32();
                            continue;
                        }
                        case 48: {
                            this.bitField0_ |= 0x20;
                            this.varargElementTypeId_ = input.readInt32();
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
        public Parser<ValueParameter> getParserForType() {
            return ValueParameter.PARSER;
        }
        
        public boolean hasFlags() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public int getFlags() {
            return this.flags_;
        }
        
        public boolean hasName() {
            return (this.bitField0_ & 0x2) == 0x2;
        }
        
        public int getName() {
            return this.name_;
        }
        
        public boolean hasType() {
            return (this.bitField0_ & 0x4) == 0x4;
        }
        
        public Type getType() {
            return this.type_;
        }
        
        public boolean hasTypeId() {
            return (this.bitField0_ & 0x8) == 0x8;
        }
        
        public int getTypeId() {
            return this.typeId_;
        }
        
        public boolean hasVarargElementType() {
            return (this.bitField0_ & 0x10) == 0x10;
        }
        
        public Type getVarargElementType() {
            return this.varargElementType_;
        }
        
        public boolean hasVarargElementTypeId() {
            return (this.bitField0_ & 0x20) == 0x20;
        }
        
        public int getVarargElementTypeId() {
            return this.varargElementTypeId_;
        }
        
        private void initFields() {
            this.flags_ = 0;
            this.name_ = 0;
            this.type_ = Type.getDefaultInstance();
            this.typeId_ = 0;
            this.varargElementType_ = Type.getDefaultInstance();
            this.varargElementTypeId_ = 0;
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
            if (!this.hasName()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (this.hasType() && !this.getType().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (this.hasVarargElementType() && !this.getVarargElementType().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (!this.extensionsAreInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            final ExtensionWriter extensionWriter = this.newExtensionWriter();
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeInt32(1, this.flags_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                output.writeInt32(2, this.name_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                output.writeMessage(3, this.type_);
            }
            if ((this.bitField0_ & 0x10) == 0x10) {
                output.writeMessage(4, this.varargElementType_);
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                output.writeInt32(5, this.typeId_);
            }
            if ((this.bitField0_ & 0x20) == 0x20) {
                output.writeInt32(6, this.varargElementTypeId_);
            }
            extensionWriter.writeUntil(200, output);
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
                size += CodedOutputStream.computeInt32Size(1, this.flags_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                size += CodedOutputStream.computeInt32Size(2, this.name_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                size += CodedOutputStream.computeMessageSize(3, this.type_);
            }
            if ((this.bitField0_ & 0x10) == 0x10) {
                size += CodedOutputStream.computeMessageSize(4, this.varargElementType_);
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                size += CodedOutputStream.computeInt32Size(5, this.typeId_);
            }
            if ((this.bitField0_ & 0x20) == 0x20) {
                size += CodedOutputStream.computeInt32Size(6, this.varargElementTypeId_);
            }
            size += this.extensionsSerializedSize();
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
        
        public static Builder newBuilder(final ValueParameter prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            ValueParameter.PARSER = new AbstractParser<ValueParameter>() {
                @Override
                public ValueParameter parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new ValueParameter(input, extensionRegistry);
                }
            };
            (defaultInstance = new ValueParameter(true)).initFields();
        }
        
        public static final class Builder extends ExtendableBuilder<ValueParameter, Builder> implements ProtoBuf$ValueParameterOrBuilder
        {
            private int bitField0_;
            private int flags_;
            private int name_;
            private Type type_;
            private int typeId_;
            private Type varargElementType_;
            private int varargElementTypeId_;
            
            private Builder() {
                this.type_ = Type.getDefaultInstance();
                this.varargElementType_ = Type.getDefaultInstance();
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
            public ValueParameter getDefaultInstanceForType() {
                return ValueParameter.getDefaultInstance();
            }
            
            @Override
            public ValueParameter build() {
                final ValueParameter result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public ValueParameter buildPartial() {
                final ValueParameter result = new ValueParameter((ExtendableBuilder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 0x1) == 0x1) {
                    to_bitField0_ |= 0x1;
                }
                result.flags_ = this.flags_;
                if ((from_bitField0_ & 0x2) == 0x2) {
                    to_bitField0_ |= 0x2;
                }
                result.name_ = this.name_;
                if ((from_bitField0_ & 0x4) == 0x4) {
                    to_bitField0_ |= 0x4;
                }
                result.type_ = this.type_;
                if ((from_bitField0_ & 0x8) == 0x8) {
                    to_bitField0_ |= 0x8;
                }
                result.typeId_ = this.typeId_;
                if ((from_bitField0_ & 0x10) == 0x10) {
                    to_bitField0_ |= 0x10;
                }
                result.varargElementType_ = this.varargElementType_;
                if ((from_bitField0_ & 0x20) == 0x20) {
                    to_bitField0_ |= 0x20;
                }
                result.varargElementTypeId_ = this.varargElementTypeId_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final ValueParameter other) {
                if (other == ValueParameter.getDefaultInstance()) {
                    return this;
                }
                if (other.hasFlags()) {
                    this.setFlags(other.getFlags());
                }
                if (other.hasName()) {
                    this.setName(other.getName());
                }
                if (other.hasType()) {
                    this.mergeType(other.getType());
                }
                if (other.hasTypeId()) {
                    this.setTypeId(other.getTypeId());
                }
                if (other.hasVarargElementType()) {
                    this.mergeVarargElementType(other.getVarargElementType());
                }
                if (other.hasVarargElementTypeId()) {
                    this.setVarargElementTypeId(other.getVarargElementTypeId());
                }
                ((ExtendableBuilder<ValueParameter, BuilderType>)this).mergeExtensionFields(other);
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                return this.hasName() && (!this.hasType() || this.getType().isInitialized()) && (!this.hasVarargElementType() || this.getVarargElementType().isInitialized()) && this.extensionsAreInitialized();
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                ValueParameter parsedMessage = null;
                try {
                    parsedMessage = ValueParameter.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (ValueParameter)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            public Builder setFlags(final int value) {
                this.bitField0_ |= 0x1;
                this.flags_ = value;
                return this;
            }
            
            public boolean hasName() {
                return (this.bitField0_ & 0x2) == 0x2;
            }
            
            public Builder setName(final int value) {
                this.bitField0_ |= 0x2;
                this.name_ = value;
                return this;
            }
            
            public boolean hasType() {
                return (this.bitField0_ & 0x4) == 0x4;
            }
            
            public Type getType() {
                return this.type_;
            }
            
            public Builder mergeType(final Type value) {
                if ((this.bitField0_ & 0x4) == 0x4 && this.type_ != Type.getDefaultInstance()) {
                    this.type_ = Type.newBuilder(this.type_).mergeFrom(value).buildPartial();
                }
                else {
                    this.type_ = value;
                }
                this.bitField0_ |= 0x4;
                return this;
            }
            
            public Builder setTypeId(final int value) {
                this.bitField0_ |= 0x8;
                this.typeId_ = value;
                return this;
            }
            
            public boolean hasVarargElementType() {
                return (this.bitField0_ & 0x10) == 0x10;
            }
            
            public Type getVarargElementType() {
                return this.varargElementType_;
            }
            
            public Builder mergeVarargElementType(final Type value) {
                if ((this.bitField0_ & 0x10) == 0x10 && this.varargElementType_ != Type.getDefaultInstance()) {
                    this.varargElementType_ = Type.newBuilder(this.varargElementType_).mergeFrom(value).buildPartial();
                }
                else {
                    this.varargElementType_ = value;
                }
                this.bitField0_ |= 0x10;
                return this;
            }
            
            public Builder setVarargElementTypeId(final int value) {
                this.bitField0_ |= 0x20;
                this.varargElementTypeId_ = value;
                return this;
            }
        }
    }
    
    public static final class TypeAlias extends ExtendableMessage<TypeAlias> implements ProtoBuf$TypeAliasOrBuilder
    {
        private static final TypeAlias defaultInstance;
        private final ByteString unknownFields;
        public static Parser<TypeAlias> PARSER;
        private int bitField0_;
        private int flags_;
        private int name_;
        private List<TypeParameter> typeParameter_;
        private Type underlyingType_;
        private int underlyingTypeId_;
        private Type expandedType_;
        private int expandedTypeId_;
        private List<Annotation> annotation_;
        private List<Integer> versionRequirement_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private TypeAlias(final ExtendableBuilder<TypeAlias, ?> builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private TypeAlias(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static TypeAlias getDefaultInstance() {
            return TypeAlias.defaultInstance;
        }
        
        @Override
        public TypeAlias getDefaultInstanceForType() {
            return TypeAlias.defaultInstance;
        }
        
        private TypeAlias(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                            this.flags_ = input.readInt32();
                            continue;
                        }
                        case 16: {
                            this.bitField0_ |= 0x2;
                            this.name_ = input.readInt32();
                            continue;
                        }
                        case 26: {
                            if ((mutable_bitField0_ & 0x4) != 0x4) {
                                this.typeParameter_ = new ArrayList<TypeParameter>();
                                mutable_bitField0_ |= 0x4;
                            }
                            this.typeParameter_.add(input.readMessage(TypeParameter.PARSER, extensionRegistry));
                            continue;
                        }
                        case 34: {
                            Type.Builder subBuilder = null;
                            if ((this.bitField0_ & 0x4) == 0x4) {
                                subBuilder = this.underlyingType_.toBuilder();
                            }
                            this.underlyingType_ = input.readMessage(Type.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(this.underlyingType_);
                                this.underlyingType_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 0x4;
                            continue;
                        }
                        case 40: {
                            this.bitField0_ |= 0x8;
                            this.underlyingTypeId_ = input.readInt32();
                            continue;
                        }
                        case 50: {
                            Type.Builder subBuilder = null;
                            if ((this.bitField0_ & 0x10) == 0x10) {
                                subBuilder = this.expandedType_.toBuilder();
                            }
                            this.expandedType_ = input.readMessage(Type.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(this.expandedType_);
                                this.expandedType_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 0x10;
                            continue;
                        }
                        case 56: {
                            this.bitField0_ |= 0x20;
                            this.expandedTypeId_ = input.readInt32();
                            continue;
                        }
                        case 66: {
                            if ((mutable_bitField0_ & 0x80) != 0x80) {
                                this.annotation_ = new ArrayList<Annotation>();
                                mutable_bitField0_ |= 0x80;
                            }
                            this.annotation_.add(input.readMessage(Annotation.PARSER, extensionRegistry));
                            continue;
                        }
                        case 248: {
                            if ((mutable_bitField0_ & 0x100) != 0x100) {
                                this.versionRequirement_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x100;
                            }
                            this.versionRequirement_.add(input.readInt32());
                            continue;
                        }
                        case 250: {
                            final int length = input.readRawVarint32();
                            final int limit = input.pushLimit(length);
                            if ((mutable_bitField0_ & 0x100) != 0x100 && input.getBytesUntilLimit() > 0) {
                                this.versionRequirement_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x100;
                            }
                            while (input.getBytesUntilLimit() > 0) {
                                this.versionRequirement_.add(input.readInt32());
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
                if ((mutable_bitField0_ & 0x4) == 0x4) {
                    this.typeParameter_ = Collections.unmodifiableList((List<? extends TypeParameter>)this.typeParameter_);
                }
                if ((mutable_bitField0_ & 0x80) == 0x80) {
                    this.annotation_ = Collections.unmodifiableList((List<? extends Annotation>)this.annotation_);
                }
                if ((mutable_bitField0_ & 0x100) == 0x100) {
                    this.versionRequirement_ = Collections.unmodifiableList((List<? extends Integer>)this.versionRequirement_);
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
        public Parser<TypeAlias> getParserForType() {
            return TypeAlias.PARSER;
        }
        
        public boolean hasFlags() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public int getFlags() {
            return this.flags_;
        }
        
        public boolean hasName() {
            return (this.bitField0_ & 0x2) == 0x2;
        }
        
        public int getName() {
            return this.name_;
        }
        
        public List<TypeParameter> getTypeParameterList() {
            return this.typeParameter_;
        }
        
        public int getTypeParameterCount() {
            return this.typeParameter_.size();
        }
        
        public TypeParameter getTypeParameter(final int index) {
            return this.typeParameter_.get(index);
        }
        
        public boolean hasUnderlyingType() {
            return (this.bitField0_ & 0x4) == 0x4;
        }
        
        public Type getUnderlyingType() {
            return this.underlyingType_;
        }
        
        public boolean hasUnderlyingTypeId() {
            return (this.bitField0_ & 0x8) == 0x8;
        }
        
        public int getUnderlyingTypeId() {
            return this.underlyingTypeId_;
        }
        
        public boolean hasExpandedType() {
            return (this.bitField0_ & 0x10) == 0x10;
        }
        
        public Type getExpandedType() {
            return this.expandedType_;
        }
        
        public boolean hasExpandedTypeId() {
            return (this.bitField0_ & 0x20) == 0x20;
        }
        
        public int getExpandedTypeId() {
            return this.expandedTypeId_;
        }
        
        public List<Annotation> getAnnotationList() {
            return this.annotation_;
        }
        
        public int getAnnotationCount() {
            return this.annotation_.size();
        }
        
        public Annotation getAnnotation(final int index) {
            return this.annotation_.get(index);
        }
        
        public List<Integer> getVersionRequirementList() {
            return this.versionRequirement_;
        }
        
        private void initFields() {
            this.flags_ = 6;
            this.name_ = 0;
            this.typeParameter_ = Collections.emptyList();
            this.underlyingType_ = Type.getDefaultInstance();
            this.underlyingTypeId_ = 0;
            this.expandedType_ = Type.getDefaultInstance();
            this.expandedTypeId_ = 0;
            this.annotation_ = Collections.emptyList();
            this.versionRequirement_ = Collections.emptyList();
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
            if (!this.hasName()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            for (int i = 0; i < this.getTypeParameterCount(); ++i) {
                if (!this.getTypeParameter(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            if (this.hasUnderlyingType() && !this.getUnderlyingType().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (this.hasExpandedType() && !this.getExpandedType().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            for (int i = 0; i < this.getAnnotationCount(); ++i) {
                if (!this.getAnnotation(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            if (!this.extensionsAreInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            final ExtensionWriter extensionWriter = this.newExtensionWriter();
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeInt32(1, this.flags_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                output.writeInt32(2, this.name_);
            }
            for (int i = 0; i < this.typeParameter_.size(); ++i) {
                output.writeMessage(3, this.typeParameter_.get(i));
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                output.writeMessage(4, this.underlyingType_);
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                output.writeInt32(5, this.underlyingTypeId_);
            }
            if ((this.bitField0_ & 0x10) == 0x10) {
                output.writeMessage(6, this.expandedType_);
            }
            if ((this.bitField0_ & 0x20) == 0x20) {
                output.writeInt32(7, this.expandedTypeId_);
            }
            for (int i = 0; i < this.annotation_.size(); ++i) {
                output.writeMessage(8, this.annotation_.get(i));
            }
            for (int i = 0; i < this.versionRequirement_.size(); ++i) {
                output.writeInt32(31, this.versionRequirement_.get(i));
            }
            extensionWriter.writeUntil(200, output);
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
                size += CodedOutputStream.computeInt32Size(1, this.flags_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                size += CodedOutputStream.computeInt32Size(2, this.name_);
            }
            for (int i = 0; i < this.typeParameter_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(3, this.typeParameter_.get(i));
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                size += CodedOutputStream.computeMessageSize(4, this.underlyingType_);
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                size += CodedOutputStream.computeInt32Size(5, this.underlyingTypeId_);
            }
            if ((this.bitField0_ & 0x10) == 0x10) {
                size += CodedOutputStream.computeMessageSize(6, this.expandedType_);
            }
            if ((this.bitField0_ & 0x20) == 0x20) {
                size += CodedOutputStream.computeInt32Size(7, this.expandedTypeId_);
            }
            for (int i = 0; i < this.annotation_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(8, this.annotation_.get(i));
            }
            int dataSize = 0;
            for (int j = 0; j < this.versionRequirement_.size(); ++j) {
                dataSize += CodedOutputStream.computeInt32SizeNoTag(this.versionRequirement_.get(j));
            }
            size += dataSize;
            size += 2 * this.getVersionRequirementList().size();
            size += this.extensionsSerializedSize();
            size += this.unknownFields.size();
            return this.memoizedSerializedSize = size;
        }
        
        public static TypeAlias parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return TypeAlias.PARSER.parseDelimitedFrom(input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return create();
        }
        
        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }
        
        public static Builder newBuilder(final TypeAlias prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            TypeAlias.PARSER = new AbstractParser<TypeAlias>() {
                @Override
                public TypeAlias parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new TypeAlias(input, extensionRegistry);
                }
            };
            (defaultInstance = new TypeAlias(true)).initFields();
        }
        
        public static final class Builder extends ExtendableBuilder<TypeAlias, Builder> implements ProtoBuf$TypeAliasOrBuilder
        {
            private int bitField0_;
            private int flags_;
            private int name_;
            private List<TypeParameter> typeParameter_;
            private Type underlyingType_;
            private int underlyingTypeId_;
            private Type expandedType_;
            private int expandedTypeId_;
            private List<Annotation> annotation_;
            private List<Integer> versionRequirement_;
            
            private Builder() {
                this.flags_ = 6;
                this.typeParameter_ = Collections.emptyList();
                this.underlyingType_ = Type.getDefaultInstance();
                this.expandedType_ = Type.getDefaultInstance();
                this.annotation_ = Collections.emptyList();
                this.versionRequirement_ = Collections.emptyList();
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
            public TypeAlias getDefaultInstanceForType() {
                return TypeAlias.getDefaultInstance();
            }
            
            @Override
            public TypeAlias build() {
                final TypeAlias result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public TypeAlias buildPartial() {
                final TypeAlias result = new TypeAlias((ExtendableBuilder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 0x1) == 0x1) {
                    to_bitField0_ |= 0x1;
                }
                result.flags_ = this.flags_;
                if ((from_bitField0_ & 0x2) == 0x2) {
                    to_bitField0_ |= 0x2;
                }
                result.name_ = this.name_;
                if ((this.bitField0_ & 0x4) == 0x4) {
                    this.typeParameter_ = Collections.unmodifiableList((List<? extends TypeParameter>)this.typeParameter_);
                    this.bitField0_ &= 0xFFFFFFFB;
                }
                result.typeParameter_ = this.typeParameter_;
                if ((from_bitField0_ & 0x8) == 0x8) {
                    to_bitField0_ |= 0x4;
                }
                result.underlyingType_ = this.underlyingType_;
                if ((from_bitField0_ & 0x10) == 0x10) {
                    to_bitField0_ |= 0x8;
                }
                result.underlyingTypeId_ = this.underlyingTypeId_;
                if ((from_bitField0_ & 0x20) == 0x20) {
                    to_bitField0_ |= 0x10;
                }
                result.expandedType_ = this.expandedType_;
                if ((from_bitField0_ & 0x40) == 0x40) {
                    to_bitField0_ |= 0x20;
                }
                result.expandedTypeId_ = this.expandedTypeId_;
                if ((this.bitField0_ & 0x80) == 0x80) {
                    this.annotation_ = Collections.unmodifiableList((List<? extends Annotation>)this.annotation_);
                    this.bitField0_ &= 0xFFFFFF7F;
                }
                result.annotation_ = this.annotation_;
                if ((this.bitField0_ & 0x100) == 0x100) {
                    this.versionRequirement_ = Collections.unmodifiableList((List<? extends Integer>)this.versionRequirement_);
                    this.bitField0_ &= 0xFFFFFEFF;
                }
                result.versionRequirement_ = this.versionRequirement_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final TypeAlias other) {
                if (other == TypeAlias.getDefaultInstance()) {
                    return this;
                }
                if (other.hasFlags()) {
                    this.setFlags(other.getFlags());
                }
                if (other.hasName()) {
                    this.setName(other.getName());
                }
                if (!other.typeParameter_.isEmpty()) {
                    if (this.typeParameter_.isEmpty()) {
                        this.typeParameter_ = other.typeParameter_;
                        this.bitField0_ &= 0xFFFFFFFB;
                    }
                    else {
                        this.ensureTypeParameterIsMutable();
                        this.typeParameter_.addAll(other.typeParameter_);
                    }
                }
                if (other.hasUnderlyingType()) {
                    this.mergeUnderlyingType(other.getUnderlyingType());
                }
                if (other.hasUnderlyingTypeId()) {
                    this.setUnderlyingTypeId(other.getUnderlyingTypeId());
                }
                if (other.hasExpandedType()) {
                    this.mergeExpandedType(other.getExpandedType());
                }
                if (other.hasExpandedTypeId()) {
                    this.setExpandedTypeId(other.getExpandedTypeId());
                }
                if (!other.annotation_.isEmpty()) {
                    if (this.annotation_.isEmpty()) {
                        this.annotation_ = other.annotation_;
                        this.bitField0_ &= 0xFFFFFF7F;
                    }
                    else {
                        this.ensureAnnotationIsMutable();
                        this.annotation_.addAll(other.annotation_);
                    }
                }
                if (!other.versionRequirement_.isEmpty()) {
                    if (this.versionRequirement_.isEmpty()) {
                        this.versionRequirement_ = other.versionRequirement_;
                        this.bitField0_ &= 0xFFFFFEFF;
                    }
                    else {
                        this.ensureVersionRequirementIsMutable();
                        this.versionRequirement_.addAll(other.versionRequirement_);
                    }
                }
                ((ExtendableBuilder<TypeAlias, BuilderType>)this).mergeExtensionFields(other);
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                if (!this.hasName()) {
                    return false;
                }
                for (int i = 0; i < this.getTypeParameterCount(); ++i) {
                    if (!this.getTypeParameter(i).isInitialized()) {
                        return false;
                    }
                }
                if (this.hasUnderlyingType() && !this.getUnderlyingType().isInitialized()) {
                    return false;
                }
                if (this.hasExpandedType() && !this.getExpandedType().isInitialized()) {
                    return false;
                }
                for (int i = 0; i < this.getAnnotationCount(); ++i) {
                    if (!this.getAnnotation(i).isInitialized()) {
                        return false;
                    }
                }
                return this.extensionsAreInitialized();
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                TypeAlias parsedMessage = null;
                try {
                    parsedMessage = TypeAlias.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (TypeAlias)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            public Builder setFlags(final int value) {
                this.bitField0_ |= 0x1;
                this.flags_ = value;
                return this;
            }
            
            public boolean hasName() {
                return (this.bitField0_ & 0x2) == 0x2;
            }
            
            public Builder setName(final int value) {
                this.bitField0_ |= 0x2;
                this.name_ = value;
                return this;
            }
            
            private void ensureTypeParameterIsMutable() {
                if ((this.bitField0_ & 0x4) != 0x4) {
                    this.typeParameter_ = new ArrayList<TypeParameter>(this.typeParameter_);
                    this.bitField0_ |= 0x4;
                }
            }
            
            public int getTypeParameterCount() {
                return this.typeParameter_.size();
            }
            
            public TypeParameter getTypeParameter(final int index) {
                return this.typeParameter_.get(index);
            }
            
            public boolean hasUnderlyingType() {
                return (this.bitField0_ & 0x8) == 0x8;
            }
            
            public Type getUnderlyingType() {
                return this.underlyingType_;
            }
            
            public Builder mergeUnderlyingType(final Type value) {
                if ((this.bitField0_ & 0x8) == 0x8 && this.underlyingType_ != Type.getDefaultInstance()) {
                    this.underlyingType_ = Type.newBuilder(this.underlyingType_).mergeFrom(value).buildPartial();
                }
                else {
                    this.underlyingType_ = value;
                }
                this.bitField0_ |= 0x8;
                return this;
            }
            
            public Builder setUnderlyingTypeId(final int value) {
                this.bitField0_ |= 0x10;
                this.underlyingTypeId_ = value;
                return this;
            }
            
            public boolean hasExpandedType() {
                return (this.bitField0_ & 0x20) == 0x20;
            }
            
            public Type getExpandedType() {
                return this.expandedType_;
            }
            
            public Builder mergeExpandedType(final Type value) {
                if ((this.bitField0_ & 0x20) == 0x20 && this.expandedType_ != Type.getDefaultInstance()) {
                    this.expandedType_ = Type.newBuilder(this.expandedType_).mergeFrom(value).buildPartial();
                }
                else {
                    this.expandedType_ = value;
                }
                this.bitField0_ |= 0x20;
                return this;
            }
            
            public Builder setExpandedTypeId(final int value) {
                this.bitField0_ |= 0x40;
                this.expandedTypeId_ = value;
                return this;
            }
            
            private void ensureAnnotationIsMutable() {
                if ((this.bitField0_ & 0x80) != 0x80) {
                    this.annotation_ = new ArrayList<Annotation>(this.annotation_);
                    this.bitField0_ |= 0x80;
                }
            }
            
            public int getAnnotationCount() {
                return this.annotation_.size();
            }
            
            public Annotation getAnnotation(final int index) {
                return this.annotation_.get(index);
            }
            
            private void ensureVersionRequirementIsMutable() {
                if ((this.bitField0_ & 0x100) != 0x100) {
                    this.versionRequirement_ = new ArrayList<Integer>(this.versionRequirement_);
                    this.bitField0_ |= 0x100;
                }
            }
        }
    }
    
    public static final class EnumEntry extends ExtendableMessage<EnumEntry> implements ProtoBuf$EnumEntryOrBuilder
    {
        private static final EnumEntry defaultInstance;
        private final ByteString unknownFields;
        public static Parser<EnumEntry> PARSER;
        private int bitField0_;
        private int name_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private EnumEntry(final ExtendableBuilder<EnumEntry, ?> builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private EnumEntry(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static EnumEntry getDefaultInstance() {
            return EnumEntry.defaultInstance;
        }
        
        @Override
        public EnumEntry getDefaultInstanceForType() {
            return EnumEntry.defaultInstance;
        }
        
        private EnumEntry(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
        public Parser<EnumEntry> getParserForType() {
            return EnumEntry.PARSER;
        }
        
        public boolean hasName() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public int getName() {
            return this.name_;
        }
        
        private void initFields() {
            this.name_ = 0;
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
            if (!this.extensionsAreInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            final ExtensionWriter extensionWriter = this.newExtensionWriter();
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeInt32(1, this.name_);
            }
            extensionWriter.writeUntil(200, output);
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
            size += this.extensionsSerializedSize();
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
        
        public static Builder newBuilder(final EnumEntry prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            EnumEntry.PARSER = new AbstractParser<EnumEntry>() {
                @Override
                public EnumEntry parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new EnumEntry(input, extensionRegistry);
                }
            };
            (defaultInstance = new EnumEntry(true)).initFields();
        }
        
        public static final class Builder extends ExtendableBuilder<EnumEntry, Builder> implements ProtoBuf$EnumEntryOrBuilder
        {
            private int bitField0_;
            private int name_;
            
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
            public EnumEntry getDefaultInstanceForType() {
                return EnumEntry.getDefaultInstance();
            }
            
            @Override
            public EnumEntry build() {
                final EnumEntry result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public EnumEntry buildPartial() {
                final EnumEntry result = new EnumEntry((ExtendableBuilder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 0x1) == 0x1) {
                    to_bitField0_ |= 0x1;
                }
                result.name_ = this.name_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final EnumEntry other) {
                if (other == EnumEntry.getDefaultInstance()) {
                    return this;
                }
                if (other.hasName()) {
                    this.setName(other.getName());
                }
                ((ExtendableBuilder<EnumEntry, BuilderType>)this).mergeExtensionFields(other);
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                return this.extensionsAreInitialized();
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                EnumEntry parsedMessage = null;
                try {
                    parsedMessage = EnumEntry.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (EnumEntry)e.getUnfinishedMessage();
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
        }
    }
    
    public static final class VersionRequirement extends GeneratedMessageLite implements ProtoBuf$VersionRequirementOrBuilder
    {
        private static final VersionRequirement defaultInstance;
        private final ByteString unknownFields;
        public static Parser<VersionRequirement> PARSER;
        private int bitField0_;
        private int version_;
        private int versionFull_;
        private Level level_;
        private int errorCode_;
        private int message_;
        private VersionKind versionKind_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private VersionRequirement(final GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private VersionRequirement(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static VersionRequirement getDefaultInstance() {
            return VersionRequirement.defaultInstance;
        }
        
        @Override
        public VersionRequirement getDefaultInstanceForType() {
            return VersionRequirement.defaultInstance;
        }
        
        private VersionRequirement(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                            this.version_ = input.readInt32();
                            continue;
                        }
                        case 16: {
                            this.bitField0_ |= 0x2;
                            this.versionFull_ = input.readInt32();
                            continue;
                        }
                        case 24: {
                            final int rawValue = input.readEnum();
                            final Level value = Level.valueOf(rawValue);
                            if (value == null) {
                                unknownFieldsCodedOutput.writeRawVarint32(tag);
                                unknownFieldsCodedOutput.writeRawVarint32(rawValue);
                                continue;
                            }
                            this.bitField0_ |= 0x4;
                            this.level_ = value;
                            continue;
                        }
                        case 32: {
                            this.bitField0_ |= 0x8;
                            this.errorCode_ = input.readInt32();
                            continue;
                        }
                        case 40: {
                            this.bitField0_ |= 0x10;
                            this.message_ = input.readInt32();
                            continue;
                        }
                        case 48: {
                            final int rawValue = input.readEnum();
                            final VersionKind value2 = VersionKind.valueOf(rawValue);
                            if (value2 == null) {
                                unknownFieldsCodedOutput.writeRawVarint32(tag);
                                unknownFieldsCodedOutput.writeRawVarint32(rawValue);
                                continue;
                            }
                            this.bitField0_ |= 0x20;
                            this.versionKind_ = value2;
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
        public Parser<VersionRequirement> getParserForType() {
            return VersionRequirement.PARSER;
        }
        
        public boolean hasVersion() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public int getVersion() {
            return this.version_;
        }
        
        public boolean hasVersionFull() {
            return (this.bitField0_ & 0x2) == 0x2;
        }
        
        public int getVersionFull() {
            return this.versionFull_;
        }
        
        public boolean hasLevel() {
            return (this.bitField0_ & 0x4) == 0x4;
        }
        
        public Level getLevel() {
            return this.level_;
        }
        
        public boolean hasErrorCode() {
            return (this.bitField0_ & 0x8) == 0x8;
        }
        
        public int getErrorCode() {
            return this.errorCode_;
        }
        
        public boolean hasMessage() {
            return (this.bitField0_ & 0x10) == 0x10;
        }
        
        public int getMessage() {
            return this.message_;
        }
        
        public boolean hasVersionKind() {
            return (this.bitField0_ & 0x20) == 0x20;
        }
        
        public VersionKind getVersionKind() {
            return this.versionKind_;
        }
        
        private void initFields() {
            this.version_ = 0;
            this.versionFull_ = 0;
            this.level_ = Level.ERROR;
            this.errorCode_ = 0;
            this.message_ = 0;
            this.versionKind_ = VersionKind.LANGUAGE_VERSION;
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
                output.writeInt32(1, this.version_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                output.writeInt32(2, this.versionFull_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                output.writeEnum(3, this.level_.getNumber());
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                output.writeInt32(4, this.errorCode_);
            }
            if ((this.bitField0_ & 0x10) == 0x10) {
                output.writeInt32(5, this.message_);
            }
            if ((this.bitField0_ & 0x20) == 0x20) {
                output.writeEnum(6, this.versionKind_.getNumber());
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
                size += CodedOutputStream.computeInt32Size(1, this.version_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                size += CodedOutputStream.computeInt32Size(2, this.versionFull_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                size += CodedOutputStream.computeEnumSize(3, this.level_.getNumber());
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                size += CodedOutputStream.computeInt32Size(4, this.errorCode_);
            }
            if ((this.bitField0_ & 0x10) == 0x10) {
                size += CodedOutputStream.computeInt32Size(5, this.message_);
            }
            if ((this.bitField0_ & 0x20) == 0x20) {
                size += CodedOutputStream.computeEnumSize(6, this.versionKind_.getNumber());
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
        
        public static Builder newBuilder(final VersionRequirement prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            VersionRequirement.PARSER = new AbstractParser<VersionRequirement>() {
                @Override
                public VersionRequirement parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new VersionRequirement(input, extensionRegistry);
                }
            };
            (defaultInstance = new VersionRequirement(true)).initFields();
        }
        
        public enum Level implements Internal.EnumLite
        {
            WARNING(0, 0), 
            ERROR(1, 1), 
            HIDDEN(2, 2);
            
            private static Internal.EnumLiteMap<Level> internalValueMap;
            private final int value;
            
            @Override
            public final int getNumber() {
                return this.value;
            }
            
            public static Level valueOf(final int value) {
                switch (value) {
                    case 0: {
                        return Level.WARNING;
                    }
                    case 1: {
                        return Level.ERROR;
                    }
                    case 2: {
                        return Level.HIDDEN;
                    }
                    default: {
                        return null;
                    }
                }
            }
            
            private Level(final int index, final int value) {
                this.value = value;
            }
            
            static {
                Level.internalValueMap = new Internal.EnumLiteMap<Level>() {
                    @Override
                    public Level findValueByNumber(final int number) {
                        return Level.valueOf(number);
                    }
                };
            }
        }
        
        public enum VersionKind implements Internal.EnumLite
        {
            LANGUAGE_VERSION(0, 0), 
            COMPILER_VERSION(1, 1), 
            API_VERSION(2, 2);
            
            private static Internal.EnumLiteMap<VersionKind> internalValueMap;
            private final int value;
            
            @Override
            public final int getNumber() {
                return this.value;
            }
            
            public static VersionKind valueOf(final int value) {
                switch (value) {
                    case 0: {
                        return VersionKind.LANGUAGE_VERSION;
                    }
                    case 1: {
                        return VersionKind.COMPILER_VERSION;
                    }
                    case 2: {
                        return VersionKind.API_VERSION;
                    }
                    default: {
                        return null;
                    }
                }
            }
            
            private VersionKind(final int index, final int value) {
                this.value = value;
            }
            
            static {
                VersionKind.internalValueMap = new Internal.EnumLiteMap<VersionKind>() {
                    @Override
                    public VersionKind findValueByNumber(final int number) {
                        return VersionKind.valueOf(number);
                    }
                };
            }
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<VersionRequirement, Builder> implements ProtoBuf$VersionRequirementOrBuilder
        {
            private int bitField0_;
            private int version_;
            private int versionFull_;
            private Level level_;
            private int errorCode_;
            private int message_;
            private VersionKind versionKind_;
            
            private Builder() {
                this.level_ = Level.ERROR;
                this.versionKind_ = VersionKind.LANGUAGE_VERSION;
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
            public VersionRequirement getDefaultInstanceForType() {
                return VersionRequirement.getDefaultInstance();
            }
            
            @Override
            public VersionRequirement build() {
                final VersionRequirement result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public VersionRequirement buildPartial() {
                final VersionRequirement result = new VersionRequirement((GeneratedMessageLite.Builder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 0x1) == 0x1) {
                    to_bitField0_ |= 0x1;
                }
                result.version_ = this.version_;
                if ((from_bitField0_ & 0x2) == 0x2) {
                    to_bitField0_ |= 0x2;
                }
                result.versionFull_ = this.versionFull_;
                if ((from_bitField0_ & 0x4) == 0x4) {
                    to_bitField0_ |= 0x4;
                }
                result.level_ = this.level_;
                if ((from_bitField0_ & 0x8) == 0x8) {
                    to_bitField0_ |= 0x8;
                }
                result.errorCode_ = this.errorCode_;
                if ((from_bitField0_ & 0x10) == 0x10) {
                    to_bitField0_ |= 0x10;
                }
                result.message_ = this.message_;
                if ((from_bitField0_ & 0x20) == 0x20) {
                    to_bitField0_ |= 0x20;
                }
                result.versionKind_ = this.versionKind_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final VersionRequirement other) {
                if (other == VersionRequirement.getDefaultInstance()) {
                    return this;
                }
                if (other.hasVersion()) {
                    this.setVersion(other.getVersion());
                }
                if (other.hasVersionFull()) {
                    this.setVersionFull(other.getVersionFull());
                }
                if (other.hasLevel()) {
                    this.setLevel(other.getLevel());
                }
                if (other.hasErrorCode()) {
                    this.setErrorCode(other.getErrorCode());
                }
                if (other.hasMessage()) {
                    this.setMessage(other.getMessage());
                }
                if (other.hasVersionKind()) {
                    this.setVersionKind(other.getVersionKind());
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
                VersionRequirement parsedMessage = null;
                try {
                    parsedMessage = VersionRequirement.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (VersionRequirement)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            public Builder setVersion(final int value) {
                this.bitField0_ |= 0x1;
                this.version_ = value;
                return this;
            }
            
            public Builder setVersionFull(final int value) {
                this.bitField0_ |= 0x2;
                this.versionFull_ = value;
                return this;
            }
            
            public Builder setLevel(final Level value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.bitField0_ |= 0x4;
                this.level_ = value;
                return this;
            }
            
            public Builder setErrorCode(final int value) {
                this.bitField0_ |= 0x8;
                this.errorCode_ = value;
                return this;
            }
            
            public Builder setMessage(final int value) {
                this.bitField0_ |= 0x10;
                this.message_ = value;
                return this;
            }
            
            public Builder setVersionKind(final VersionKind value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.bitField0_ |= 0x20;
                this.versionKind_ = value;
                return this;
            }
        }
    }
    
    public static final class VersionRequirementTable extends GeneratedMessageLite implements ProtoBuf$VersionRequirementTableOrBuilder
    {
        private static final VersionRequirementTable defaultInstance;
        private final ByteString unknownFields;
        public static Parser<VersionRequirementTable> PARSER;
        private List<VersionRequirement> requirement_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private VersionRequirementTable(final GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private VersionRequirementTable(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static VersionRequirementTable getDefaultInstance() {
            return VersionRequirementTable.defaultInstance;
        }
        
        @Override
        public VersionRequirementTable getDefaultInstanceForType() {
            return VersionRequirementTable.defaultInstance;
        }
        
        private VersionRequirementTable(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                                this.requirement_ = new ArrayList<VersionRequirement>();
                                mutable_bitField0_ |= 0x1;
                            }
                            this.requirement_.add(input.readMessage(VersionRequirement.PARSER, extensionRegistry));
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
                    this.requirement_ = Collections.unmodifiableList((List<? extends VersionRequirement>)this.requirement_);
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
        public Parser<VersionRequirementTable> getParserForType() {
            return VersionRequirementTable.PARSER;
        }
        
        public List<VersionRequirement> getRequirementList() {
            return this.requirement_;
        }
        
        public int getRequirementCount() {
            return this.requirement_.size();
        }
        
        private void initFields() {
            this.requirement_ = Collections.emptyList();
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
            for (int i = 0; i < this.requirement_.size(); ++i) {
                output.writeMessage(1, this.requirement_.get(i));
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
            for (int i = 0; i < this.requirement_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(1, this.requirement_.get(i));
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
        
        public static Builder newBuilder(final VersionRequirementTable prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            VersionRequirementTable.PARSER = new AbstractParser<VersionRequirementTable>() {
                @Override
                public VersionRequirementTable parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new VersionRequirementTable(input, extensionRegistry);
                }
            };
            (defaultInstance = new VersionRequirementTable(true)).initFields();
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<VersionRequirementTable, Builder> implements ProtoBuf$VersionRequirementTableOrBuilder
        {
            private int bitField0_;
            private List<VersionRequirement> requirement_;
            
            private Builder() {
                this.requirement_ = Collections.emptyList();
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
            public VersionRequirementTable getDefaultInstanceForType() {
                return VersionRequirementTable.getDefaultInstance();
            }
            
            @Override
            public VersionRequirementTable build() {
                final VersionRequirementTable result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public VersionRequirementTable buildPartial() {
                final VersionRequirementTable result = new VersionRequirementTable((GeneratedMessageLite.Builder)this);
                final int from_bitField0_ = this.bitField0_;
                if ((this.bitField0_ & 0x1) == 0x1) {
                    this.requirement_ = Collections.unmodifiableList((List<? extends VersionRequirement>)this.requirement_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                result.requirement_ = this.requirement_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final VersionRequirementTable other) {
                if (other == VersionRequirementTable.getDefaultInstance()) {
                    return this;
                }
                if (!other.requirement_.isEmpty()) {
                    if (this.requirement_.isEmpty()) {
                        this.requirement_ = other.requirement_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    }
                    else {
                        this.ensureRequirementIsMutable();
                        this.requirement_.addAll(other.requirement_);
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
                VersionRequirementTable parsedMessage = null;
                try {
                    parsedMessage = VersionRequirementTable.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (VersionRequirementTable)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            private void ensureRequirementIsMutable() {
                if ((this.bitField0_ & 0x1) != 0x1) {
                    this.requirement_ = new ArrayList<VersionRequirement>(this.requirement_);
                    this.bitField0_ |= 0x1;
                }
            }
        }
    }
    
    public static final class PackageFragment extends ExtendableMessage<PackageFragment> implements ProtoBuf$PackageFragmentOrBuilder
    {
        private static final PackageFragment defaultInstance;
        private final ByteString unknownFields;
        public static Parser<PackageFragment> PARSER;
        private int bitField0_;
        private StringTable strings_;
        private QualifiedNameTable qualifiedNames_;
        private Package package_;
        private List<Class> class__;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private PackageFragment(final ExtendableBuilder<PackageFragment, ?> builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private PackageFragment(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static PackageFragment getDefaultInstance() {
            return PackageFragment.defaultInstance;
        }
        
        @Override
        public PackageFragment getDefaultInstanceForType() {
            return PackageFragment.defaultInstance;
        }
        
        private PackageFragment(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                            StringTable.Builder subBuilder = null;
                            if ((this.bitField0_ & 0x1) == 0x1) {
                                subBuilder = this.strings_.toBuilder();
                            }
                            this.strings_ = input.readMessage(StringTable.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(this.strings_);
                                this.strings_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 0x1;
                            continue;
                        }
                        case 18: {
                            QualifiedNameTable.Builder subBuilder2 = null;
                            if ((this.bitField0_ & 0x2) == 0x2) {
                                subBuilder2 = this.qualifiedNames_.toBuilder();
                            }
                            this.qualifiedNames_ = input.readMessage(QualifiedNameTable.PARSER, extensionRegistry);
                            if (subBuilder2 != null) {
                                subBuilder2.mergeFrom(this.qualifiedNames_);
                                this.qualifiedNames_ = subBuilder2.buildPartial();
                            }
                            this.bitField0_ |= 0x2;
                            continue;
                        }
                        case 26: {
                            Package.Builder subBuilder3 = null;
                            if ((this.bitField0_ & 0x4) == 0x4) {
                                subBuilder3 = this.package_.toBuilder();
                            }
                            this.package_ = input.readMessage(Package.PARSER, extensionRegistry);
                            if (subBuilder3 != null) {
                                subBuilder3.mergeFrom(this.package_);
                                this.package_ = subBuilder3.buildPartial();
                            }
                            this.bitField0_ |= 0x4;
                            continue;
                        }
                        case 34: {
                            if ((mutable_bitField0_ & 0x8) != 0x8) {
                                this.class__ = new ArrayList<Class>();
                                mutable_bitField0_ |= 0x8;
                            }
                            this.class__.add(input.readMessage(Class.PARSER, extensionRegistry));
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
                if ((mutable_bitField0_ & 0x8) == 0x8) {
                    this.class__ = Collections.unmodifiableList((List<? extends Class>)this.class__);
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
        public Parser<PackageFragment> getParserForType() {
            return PackageFragment.PARSER;
        }
        
        public boolean hasStrings() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public StringTable getStrings() {
            return this.strings_;
        }
        
        public boolean hasQualifiedNames() {
            return (this.bitField0_ & 0x2) == 0x2;
        }
        
        public QualifiedNameTable getQualifiedNames() {
            return this.qualifiedNames_;
        }
        
        public boolean hasPackage() {
            return (this.bitField0_ & 0x4) == 0x4;
        }
        
        public Package getPackage() {
            return this.package_;
        }
        
        public List<Class> getClass_List() {
            return this.class__;
        }
        
        public int getClass_Count() {
            return this.class__.size();
        }
        
        public Class getClass_(final int index) {
            return this.class__.get(index);
        }
        
        private void initFields() {
            this.strings_ = StringTable.getDefaultInstance();
            this.qualifiedNames_ = QualifiedNameTable.getDefaultInstance();
            this.package_ = Package.getDefaultInstance();
            this.class__ = Collections.emptyList();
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
            if (this.hasQualifiedNames() && !this.getQualifiedNames().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (this.hasPackage() && !this.getPackage().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            for (int i = 0; i < this.getClass_Count(); ++i) {
                if (!this.getClass_(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            if (!this.extensionsAreInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            final ExtensionWriter extensionWriter = this.newExtensionWriter();
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeMessage(1, this.strings_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                output.writeMessage(2, this.qualifiedNames_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                output.writeMessage(3, this.package_);
            }
            for (int i = 0; i < this.class__.size(); ++i) {
                output.writeMessage(4, this.class__.get(i));
            }
            extensionWriter.writeUntil(200, output);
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
                size += CodedOutputStream.computeMessageSize(1, this.strings_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                size += CodedOutputStream.computeMessageSize(2, this.qualifiedNames_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                size += CodedOutputStream.computeMessageSize(3, this.package_);
            }
            for (int i = 0; i < this.class__.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(4, this.class__.get(i));
            }
            size += this.extensionsSerializedSize();
            size += this.unknownFields.size();
            return this.memoizedSerializedSize = size;
        }
        
        public static PackageFragment parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return PackageFragment.PARSER.parseFrom(input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return create();
        }
        
        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }
        
        public static Builder newBuilder(final PackageFragment prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            PackageFragment.PARSER = new AbstractParser<PackageFragment>() {
                @Override
                public PackageFragment parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new PackageFragment(input, extensionRegistry);
                }
            };
            (defaultInstance = new PackageFragment(true)).initFields();
        }
        
        public static final class Builder extends ExtendableBuilder<PackageFragment, Builder> implements ProtoBuf$PackageFragmentOrBuilder
        {
            private int bitField0_;
            private StringTable strings_;
            private QualifiedNameTable qualifiedNames_;
            private Package package_;
            private List<Class> class__;
            
            private Builder() {
                this.strings_ = StringTable.getDefaultInstance();
                this.qualifiedNames_ = QualifiedNameTable.getDefaultInstance();
                this.package_ = Package.getDefaultInstance();
                this.class__ = Collections.emptyList();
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
            public PackageFragment getDefaultInstanceForType() {
                return PackageFragment.getDefaultInstance();
            }
            
            @Override
            public PackageFragment build() {
                final PackageFragment result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public PackageFragment buildPartial() {
                final PackageFragment result = new PackageFragment((ExtendableBuilder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 0x1) == 0x1) {
                    to_bitField0_ |= 0x1;
                }
                result.strings_ = this.strings_;
                if ((from_bitField0_ & 0x2) == 0x2) {
                    to_bitField0_ |= 0x2;
                }
                result.qualifiedNames_ = this.qualifiedNames_;
                if ((from_bitField0_ & 0x4) == 0x4) {
                    to_bitField0_ |= 0x4;
                }
                result.package_ = this.package_;
                if ((this.bitField0_ & 0x8) == 0x8) {
                    this.class__ = Collections.unmodifiableList((List<? extends Class>)this.class__);
                    this.bitField0_ &= 0xFFFFFFF7;
                }
                result.class__ = this.class__;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final PackageFragment other) {
                if (other == PackageFragment.getDefaultInstance()) {
                    return this;
                }
                if (other.hasStrings()) {
                    this.mergeStrings(other.getStrings());
                }
                if (other.hasQualifiedNames()) {
                    this.mergeQualifiedNames(other.getQualifiedNames());
                }
                if (other.hasPackage()) {
                    this.mergePackage(other.getPackage());
                }
                if (!other.class__.isEmpty()) {
                    if (this.class__.isEmpty()) {
                        this.class__ = other.class__;
                        this.bitField0_ &= 0xFFFFFFF7;
                    }
                    else {
                        this.ensureClass_IsMutable();
                        this.class__.addAll(other.class__);
                    }
                }
                ((ExtendableBuilder<PackageFragment, BuilderType>)this).mergeExtensionFields(other);
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                if (this.hasQualifiedNames() && !this.getQualifiedNames().isInitialized()) {
                    return false;
                }
                if (this.hasPackage() && !this.getPackage().isInitialized()) {
                    return false;
                }
                for (int i = 0; i < this.getClass_Count(); ++i) {
                    if (!this.getClass_(i).isInitialized()) {
                        return false;
                    }
                }
                return this.extensionsAreInitialized();
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                PackageFragment parsedMessage = null;
                try {
                    parsedMessage = PackageFragment.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (PackageFragment)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            public Builder mergeStrings(final StringTable value) {
                if ((this.bitField0_ & 0x1) == 0x1 && this.strings_ != StringTable.getDefaultInstance()) {
                    this.strings_ = StringTable.newBuilder(this.strings_).mergeFrom(value).buildPartial();
                }
                else {
                    this.strings_ = value;
                }
                this.bitField0_ |= 0x1;
                return this;
            }
            
            public boolean hasQualifiedNames() {
                return (this.bitField0_ & 0x2) == 0x2;
            }
            
            public QualifiedNameTable getQualifiedNames() {
                return this.qualifiedNames_;
            }
            
            public Builder mergeQualifiedNames(final QualifiedNameTable value) {
                if ((this.bitField0_ & 0x2) == 0x2 && this.qualifiedNames_ != QualifiedNameTable.getDefaultInstance()) {
                    this.qualifiedNames_ = QualifiedNameTable.newBuilder(this.qualifiedNames_).mergeFrom(value).buildPartial();
                }
                else {
                    this.qualifiedNames_ = value;
                }
                this.bitField0_ |= 0x2;
                return this;
            }
            
            public boolean hasPackage() {
                return (this.bitField0_ & 0x4) == 0x4;
            }
            
            public Package getPackage() {
                return this.package_;
            }
            
            public Builder mergePackage(final Package value) {
                if ((this.bitField0_ & 0x4) == 0x4 && this.package_ != Package.getDefaultInstance()) {
                    this.package_ = Package.newBuilder(this.package_).mergeFrom(value).buildPartial();
                }
                else {
                    this.package_ = value;
                }
                this.bitField0_ |= 0x4;
                return this;
            }
            
            private void ensureClass_IsMutable() {
                if ((this.bitField0_ & 0x8) != 0x8) {
                    this.class__ = new ArrayList<Class>(this.class__);
                    this.bitField0_ |= 0x8;
                }
            }
            
            public int getClass_Count() {
                return this.class__.size();
            }
            
            public Class getClass_(final int index) {
                return this.class__.get(index);
            }
        }
    }
    
    public static final class Contract extends GeneratedMessageLite implements ProtoBuf$ContractOrBuilder
    {
        private static final Contract defaultInstance;
        private final ByteString unknownFields;
        public static Parser<Contract> PARSER;
        private List<Effect> effect_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private Contract(final GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private Contract(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static Contract getDefaultInstance() {
            return Contract.defaultInstance;
        }
        
        @Override
        public Contract getDefaultInstanceForType() {
            return Contract.defaultInstance;
        }
        
        private Contract(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                                this.effect_ = new ArrayList<Effect>();
                                mutable_bitField0_ |= 0x1;
                            }
                            this.effect_.add(input.readMessage(Effect.PARSER, extensionRegistry));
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
                    this.effect_ = Collections.unmodifiableList((List<? extends Effect>)this.effect_);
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
        public Parser<Contract> getParserForType() {
            return Contract.PARSER;
        }
        
        public int getEffectCount() {
            return this.effect_.size();
        }
        
        public Effect getEffect(final int index) {
            return this.effect_.get(index);
        }
        
        private void initFields() {
            this.effect_ = Collections.emptyList();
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
            for (int i = 0; i < this.getEffectCount(); ++i) {
                if (!this.getEffect(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            for (int i = 0; i < this.effect_.size(); ++i) {
                output.writeMessage(1, this.effect_.get(i));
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
            for (int i = 0; i < this.effect_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(1, this.effect_.get(i));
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
        
        public static Builder newBuilder(final Contract prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            Contract.PARSER = new AbstractParser<Contract>() {
                @Override
                public Contract parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new Contract(input, extensionRegistry);
                }
            };
            (defaultInstance = new Contract(true)).initFields();
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<Contract, Builder> implements ProtoBuf$ContractOrBuilder
        {
            private int bitField0_;
            private List<Effect> effect_;
            
            private Builder() {
                this.effect_ = Collections.emptyList();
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
            public Contract getDefaultInstanceForType() {
                return Contract.getDefaultInstance();
            }
            
            @Override
            public Contract build() {
                final Contract result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public Contract buildPartial() {
                final Contract result = new Contract((GeneratedMessageLite.Builder)this);
                final int from_bitField0_ = this.bitField0_;
                if ((this.bitField0_ & 0x1) == 0x1) {
                    this.effect_ = Collections.unmodifiableList((List<? extends Effect>)this.effect_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                result.effect_ = this.effect_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final Contract other) {
                if (other == Contract.getDefaultInstance()) {
                    return this;
                }
                if (!other.effect_.isEmpty()) {
                    if (this.effect_.isEmpty()) {
                        this.effect_ = other.effect_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    }
                    else {
                        this.ensureEffectIsMutable();
                        this.effect_.addAll(other.effect_);
                    }
                }
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                for (int i = 0; i < this.getEffectCount(); ++i) {
                    if (!this.getEffect(i).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                Contract parsedMessage = null;
                try {
                    parsedMessage = Contract.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (Contract)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            private void ensureEffectIsMutable() {
                if ((this.bitField0_ & 0x1) != 0x1) {
                    this.effect_ = new ArrayList<Effect>(this.effect_);
                    this.bitField0_ |= 0x1;
                }
            }
            
            public int getEffectCount() {
                return this.effect_.size();
            }
            
            public Effect getEffect(final int index) {
                return this.effect_.get(index);
            }
        }
    }
    
    public static final class Effect extends GeneratedMessageLite implements ProtoBuf$EffectOrBuilder
    {
        private static final Effect defaultInstance;
        private final ByteString unknownFields;
        public static Parser<Effect> PARSER;
        private int bitField0_;
        private EffectType effectType_;
        private List<Expression> effectConstructorArgument_;
        private Expression conclusionOfConditionalEffect_;
        private InvocationKind kind_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private Effect(final GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private Effect(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static Effect getDefaultInstance() {
            return Effect.defaultInstance;
        }
        
        @Override
        public Effect getDefaultInstanceForType() {
            return Effect.defaultInstance;
        }
        
        private Effect(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                            final int rawValue = input.readEnum();
                            final EffectType value = EffectType.valueOf(rawValue);
                            if (value == null) {
                                unknownFieldsCodedOutput.writeRawVarint32(tag);
                                unknownFieldsCodedOutput.writeRawVarint32(rawValue);
                                continue;
                            }
                            this.bitField0_ |= 0x1;
                            this.effectType_ = value;
                            continue;
                        }
                        case 18: {
                            if ((mutable_bitField0_ & 0x2) != 0x2) {
                                this.effectConstructorArgument_ = new ArrayList<Expression>();
                                mutable_bitField0_ |= 0x2;
                            }
                            this.effectConstructorArgument_.add(input.readMessage(Expression.PARSER, extensionRegistry));
                            continue;
                        }
                        case 26: {
                            Expression.Builder subBuilder = null;
                            if ((this.bitField0_ & 0x2) == 0x2) {
                                subBuilder = this.conclusionOfConditionalEffect_.toBuilder();
                            }
                            this.conclusionOfConditionalEffect_ = input.readMessage(Expression.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(this.conclusionOfConditionalEffect_);
                                this.conclusionOfConditionalEffect_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 0x2;
                            continue;
                        }
                        case 32: {
                            final int rawValue = input.readEnum();
                            final InvocationKind value2 = InvocationKind.valueOf(rawValue);
                            if (value2 == null) {
                                unknownFieldsCodedOutput.writeRawVarint32(tag);
                                unknownFieldsCodedOutput.writeRawVarint32(rawValue);
                                continue;
                            }
                            this.bitField0_ |= 0x4;
                            this.kind_ = value2;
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
                if ((mutable_bitField0_ & 0x2) == 0x2) {
                    this.effectConstructorArgument_ = Collections.unmodifiableList((List<? extends Expression>)this.effectConstructorArgument_);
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
        public Parser<Effect> getParserForType() {
            return Effect.PARSER;
        }
        
        public boolean hasEffectType() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public EffectType getEffectType() {
            return this.effectType_;
        }
        
        public int getEffectConstructorArgumentCount() {
            return this.effectConstructorArgument_.size();
        }
        
        public Expression getEffectConstructorArgument(final int index) {
            return this.effectConstructorArgument_.get(index);
        }
        
        public boolean hasConclusionOfConditionalEffect() {
            return (this.bitField0_ & 0x2) == 0x2;
        }
        
        public Expression getConclusionOfConditionalEffect() {
            return this.conclusionOfConditionalEffect_;
        }
        
        public boolean hasKind() {
            return (this.bitField0_ & 0x4) == 0x4;
        }
        
        public InvocationKind getKind() {
            return this.kind_;
        }
        
        private void initFields() {
            this.effectType_ = EffectType.RETURNS_CONSTANT;
            this.effectConstructorArgument_ = Collections.emptyList();
            this.conclusionOfConditionalEffect_ = Expression.getDefaultInstance();
            this.kind_ = InvocationKind.AT_MOST_ONCE;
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
            for (int i = 0; i < this.getEffectConstructorArgumentCount(); ++i) {
                if (!this.getEffectConstructorArgument(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            if (this.hasConclusionOfConditionalEffect() && !this.getConclusionOfConditionalEffect().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeEnum(1, this.effectType_.getNumber());
            }
            for (int i = 0; i < this.effectConstructorArgument_.size(); ++i) {
                output.writeMessage(2, this.effectConstructorArgument_.get(i));
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                output.writeMessage(3, this.conclusionOfConditionalEffect_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                output.writeEnum(4, this.kind_.getNumber());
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
                size += CodedOutputStream.computeEnumSize(1, this.effectType_.getNumber());
            }
            for (int i = 0; i < this.effectConstructorArgument_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(2, this.effectConstructorArgument_.get(i));
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                size += CodedOutputStream.computeMessageSize(3, this.conclusionOfConditionalEffect_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                size += CodedOutputStream.computeEnumSize(4, this.kind_.getNumber());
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
        
        public static Builder newBuilder(final Effect prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            Effect.PARSER = new AbstractParser<Effect>() {
                @Override
                public Effect parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new Effect(input, extensionRegistry);
                }
            };
            (defaultInstance = new Effect(true)).initFields();
        }
        
        public enum EffectType implements Internal.EnumLite
        {
            RETURNS_CONSTANT(0, 0), 
            CALLS(1, 1), 
            RETURNS_NOT_NULL(2, 2);
            
            private static Internal.EnumLiteMap<EffectType> internalValueMap;
            private final int value;
            
            @Override
            public final int getNumber() {
                return this.value;
            }
            
            public static EffectType valueOf(final int value) {
                switch (value) {
                    case 0: {
                        return EffectType.RETURNS_CONSTANT;
                    }
                    case 1: {
                        return EffectType.CALLS;
                    }
                    case 2: {
                        return EffectType.RETURNS_NOT_NULL;
                    }
                    default: {
                        return null;
                    }
                }
            }
            
            private EffectType(final int index, final int value) {
                this.value = value;
            }
            
            static {
                EffectType.internalValueMap = new Internal.EnumLiteMap<EffectType>() {
                    @Override
                    public EffectType findValueByNumber(final int number) {
                        return EffectType.valueOf(number);
                    }
                };
            }
        }
        
        public enum InvocationKind implements Internal.EnumLite
        {
            AT_MOST_ONCE(0, 0), 
            EXACTLY_ONCE(1, 1), 
            AT_LEAST_ONCE(2, 2);
            
            private static Internal.EnumLiteMap<InvocationKind> internalValueMap;
            private final int value;
            
            @Override
            public final int getNumber() {
                return this.value;
            }
            
            public static InvocationKind valueOf(final int value) {
                switch (value) {
                    case 0: {
                        return InvocationKind.AT_MOST_ONCE;
                    }
                    case 1: {
                        return InvocationKind.EXACTLY_ONCE;
                    }
                    case 2: {
                        return InvocationKind.AT_LEAST_ONCE;
                    }
                    default: {
                        return null;
                    }
                }
            }
            
            private InvocationKind(final int index, final int value) {
                this.value = value;
            }
            
            static {
                InvocationKind.internalValueMap = new Internal.EnumLiteMap<InvocationKind>() {
                    @Override
                    public InvocationKind findValueByNumber(final int number) {
                        return InvocationKind.valueOf(number);
                    }
                };
            }
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<Effect, Builder> implements ProtoBuf$EffectOrBuilder
        {
            private int bitField0_;
            private EffectType effectType_;
            private List<Expression> effectConstructorArgument_;
            private Expression conclusionOfConditionalEffect_;
            private InvocationKind kind_;
            
            private Builder() {
                this.effectType_ = EffectType.RETURNS_CONSTANT;
                this.effectConstructorArgument_ = Collections.emptyList();
                this.conclusionOfConditionalEffect_ = Expression.getDefaultInstance();
                this.kind_ = InvocationKind.AT_MOST_ONCE;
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
            public Effect getDefaultInstanceForType() {
                return Effect.getDefaultInstance();
            }
            
            @Override
            public Effect build() {
                final Effect result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public Effect buildPartial() {
                final Effect result = new Effect((GeneratedMessageLite.Builder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 0x1) == 0x1) {
                    to_bitField0_ |= 0x1;
                }
                result.effectType_ = this.effectType_;
                if ((this.bitField0_ & 0x2) == 0x2) {
                    this.effectConstructorArgument_ = Collections.unmodifiableList((List<? extends Expression>)this.effectConstructorArgument_);
                    this.bitField0_ &= 0xFFFFFFFD;
                }
                result.effectConstructorArgument_ = this.effectConstructorArgument_;
                if ((from_bitField0_ & 0x4) == 0x4) {
                    to_bitField0_ |= 0x2;
                }
                result.conclusionOfConditionalEffect_ = this.conclusionOfConditionalEffect_;
                if ((from_bitField0_ & 0x8) == 0x8) {
                    to_bitField0_ |= 0x4;
                }
                result.kind_ = this.kind_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final Effect other) {
                if (other == Effect.getDefaultInstance()) {
                    return this;
                }
                if (other.hasEffectType()) {
                    this.setEffectType(other.getEffectType());
                }
                if (!other.effectConstructorArgument_.isEmpty()) {
                    if (this.effectConstructorArgument_.isEmpty()) {
                        this.effectConstructorArgument_ = other.effectConstructorArgument_;
                        this.bitField0_ &= 0xFFFFFFFD;
                    }
                    else {
                        this.ensureEffectConstructorArgumentIsMutable();
                        this.effectConstructorArgument_.addAll(other.effectConstructorArgument_);
                    }
                }
                if (other.hasConclusionOfConditionalEffect()) {
                    this.mergeConclusionOfConditionalEffect(other.getConclusionOfConditionalEffect());
                }
                if (other.hasKind()) {
                    this.setKind(other.getKind());
                }
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                for (int i = 0; i < this.getEffectConstructorArgumentCount(); ++i) {
                    if (!this.getEffectConstructorArgument(i).isInitialized()) {
                        return false;
                    }
                }
                return !this.hasConclusionOfConditionalEffect() || this.getConclusionOfConditionalEffect().isInitialized();
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                Effect parsedMessage = null;
                try {
                    parsedMessage = Effect.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (Effect)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            public Builder setEffectType(final EffectType value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.bitField0_ |= 0x1;
                this.effectType_ = value;
                return this;
            }
            
            private void ensureEffectConstructorArgumentIsMutable() {
                if ((this.bitField0_ & 0x2) != 0x2) {
                    this.effectConstructorArgument_ = new ArrayList<Expression>(this.effectConstructorArgument_);
                    this.bitField0_ |= 0x2;
                }
            }
            
            public int getEffectConstructorArgumentCount() {
                return this.effectConstructorArgument_.size();
            }
            
            public Expression getEffectConstructorArgument(final int index) {
                return this.effectConstructorArgument_.get(index);
            }
            
            public boolean hasConclusionOfConditionalEffect() {
                return (this.bitField0_ & 0x4) == 0x4;
            }
            
            public Expression getConclusionOfConditionalEffect() {
                return this.conclusionOfConditionalEffect_;
            }
            
            public Builder mergeConclusionOfConditionalEffect(final Expression value) {
                if ((this.bitField0_ & 0x4) == 0x4 && this.conclusionOfConditionalEffect_ != Expression.getDefaultInstance()) {
                    this.conclusionOfConditionalEffect_ = Expression.newBuilder(this.conclusionOfConditionalEffect_).mergeFrom(value).buildPartial();
                }
                else {
                    this.conclusionOfConditionalEffect_ = value;
                }
                this.bitField0_ |= 0x4;
                return this;
            }
            
            public Builder setKind(final InvocationKind value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.bitField0_ |= 0x8;
                this.kind_ = value;
                return this;
            }
        }
    }
    
    public static final class Expression extends GeneratedMessageLite implements ProtoBuf$ExpressionOrBuilder
    {
        private static final Expression defaultInstance;
        private final ByteString unknownFields;
        public static Parser<Expression> PARSER;
        private int bitField0_;
        private int flags_;
        private int valueParameterReference_;
        private ConstantValue constantValue_;
        private Type isInstanceType_;
        private int isInstanceTypeId_;
        private List<Expression> andArgument_;
        private List<Expression> orArgument_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        
        private Expression(final GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }
        
        private Expression(final boolean noInit) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }
        
        public static Expression getDefaultInstance() {
            return Expression.defaultInstance;
        }
        
        @Override
        public Expression getDefaultInstanceForType() {
            return Expression.defaultInstance;
        }
        
        private Expression(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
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
                            this.flags_ = input.readInt32();
                            continue;
                        }
                        case 16: {
                            this.bitField0_ |= 0x2;
                            this.valueParameterReference_ = input.readInt32();
                            continue;
                        }
                        case 24: {
                            final int rawValue = input.readEnum();
                            final ConstantValue value = ConstantValue.valueOf(rawValue);
                            if (value == null) {
                                unknownFieldsCodedOutput.writeRawVarint32(tag);
                                unknownFieldsCodedOutput.writeRawVarint32(rawValue);
                                continue;
                            }
                            this.bitField0_ |= 0x4;
                            this.constantValue_ = value;
                            continue;
                        }
                        case 34: {
                            Type.Builder subBuilder = null;
                            if ((this.bitField0_ & 0x8) == 0x8) {
                                subBuilder = this.isInstanceType_.toBuilder();
                            }
                            this.isInstanceType_ = input.readMessage(Type.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(this.isInstanceType_);
                                this.isInstanceType_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 0x8;
                            continue;
                        }
                        case 40: {
                            this.bitField0_ |= 0x10;
                            this.isInstanceTypeId_ = input.readInt32();
                            continue;
                        }
                        case 50: {
                            if ((mutable_bitField0_ & 0x20) != 0x20) {
                                this.andArgument_ = new ArrayList<Expression>();
                                mutable_bitField0_ |= 0x20;
                            }
                            this.andArgument_.add(input.readMessage(Expression.PARSER, extensionRegistry));
                            continue;
                        }
                        case 58: {
                            if ((mutable_bitField0_ & 0x40) != 0x40) {
                                this.orArgument_ = new ArrayList<Expression>();
                                mutable_bitField0_ |= 0x40;
                            }
                            this.orArgument_.add(input.readMessage(Expression.PARSER, extensionRegistry));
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
                if ((mutable_bitField0_ & 0x20) == 0x20) {
                    this.andArgument_ = Collections.unmodifiableList((List<? extends Expression>)this.andArgument_);
                }
                if ((mutable_bitField0_ & 0x40) == 0x40) {
                    this.orArgument_ = Collections.unmodifiableList((List<? extends Expression>)this.orArgument_);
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
        public Parser<Expression> getParserForType() {
            return Expression.PARSER;
        }
        
        public boolean hasFlags() {
            return (this.bitField0_ & 0x1) == 0x1;
        }
        
        public int getFlags() {
            return this.flags_;
        }
        
        public boolean hasValueParameterReference() {
            return (this.bitField0_ & 0x2) == 0x2;
        }
        
        public int getValueParameterReference() {
            return this.valueParameterReference_;
        }
        
        public boolean hasConstantValue() {
            return (this.bitField0_ & 0x4) == 0x4;
        }
        
        public ConstantValue getConstantValue() {
            return this.constantValue_;
        }
        
        public boolean hasIsInstanceType() {
            return (this.bitField0_ & 0x8) == 0x8;
        }
        
        public Type getIsInstanceType() {
            return this.isInstanceType_;
        }
        
        public boolean hasIsInstanceTypeId() {
            return (this.bitField0_ & 0x10) == 0x10;
        }
        
        public int getIsInstanceTypeId() {
            return this.isInstanceTypeId_;
        }
        
        public int getAndArgumentCount() {
            return this.andArgument_.size();
        }
        
        public Expression getAndArgument(final int index) {
            return this.andArgument_.get(index);
        }
        
        public int getOrArgumentCount() {
            return this.orArgument_.size();
        }
        
        public Expression getOrArgument(final int index) {
            return this.orArgument_.get(index);
        }
        
        private void initFields() {
            this.flags_ = 0;
            this.valueParameterReference_ = 0;
            this.constantValue_ = ConstantValue.TRUE;
            this.isInstanceType_ = Type.getDefaultInstance();
            this.isInstanceTypeId_ = 0;
            this.andArgument_ = Collections.emptyList();
            this.orArgument_ = Collections.emptyList();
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
            if (this.hasIsInstanceType() && !this.getIsInstanceType().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            for (int i = 0; i < this.getAndArgumentCount(); ++i) {
                if (!this.getAndArgument(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            for (int i = 0; i < this.getOrArgumentCount(); ++i) {
                if (!this.getOrArgument(i).isInitialized()) {
                    this.memoizedIsInitialized = 0;
                    return false;
                }
            }
            this.memoizedIsInitialized = 1;
            return true;
        }
        
        @Override
        public void writeTo(final CodedOutputStream output) throws IOException {
            this.getSerializedSize();
            if ((this.bitField0_ & 0x1) == 0x1) {
                output.writeInt32(1, this.flags_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                output.writeInt32(2, this.valueParameterReference_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                output.writeEnum(3, this.constantValue_.getNumber());
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                output.writeMessage(4, this.isInstanceType_);
            }
            if ((this.bitField0_ & 0x10) == 0x10) {
                output.writeInt32(5, this.isInstanceTypeId_);
            }
            for (int i = 0; i < this.andArgument_.size(); ++i) {
                output.writeMessage(6, this.andArgument_.get(i));
            }
            for (int i = 0; i < this.orArgument_.size(); ++i) {
                output.writeMessage(7, this.orArgument_.get(i));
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
                size += CodedOutputStream.computeInt32Size(1, this.flags_);
            }
            if ((this.bitField0_ & 0x2) == 0x2) {
                size += CodedOutputStream.computeInt32Size(2, this.valueParameterReference_);
            }
            if ((this.bitField0_ & 0x4) == 0x4) {
                size += CodedOutputStream.computeEnumSize(3, this.constantValue_.getNumber());
            }
            if ((this.bitField0_ & 0x8) == 0x8) {
                size += CodedOutputStream.computeMessageSize(4, this.isInstanceType_);
            }
            if ((this.bitField0_ & 0x10) == 0x10) {
                size += CodedOutputStream.computeInt32Size(5, this.isInstanceTypeId_);
            }
            for (int i = 0; i < this.andArgument_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(6, this.andArgument_.get(i));
            }
            for (int i = 0; i < this.orArgument_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(7, this.orArgument_.get(i));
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
        
        public static Builder newBuilder(final Expression prototype) {
            return newBuilder().mergeFrom(prototype);
        }
        
        @Override
        public Builder toBuilder() {
            return newBuilder(this);
        }
        
        static {
            Expression.PARSER = new AbstractParser<Expression>() {
                @Override
                public Expression parsePartialFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new Expression(input, extensionRegistry);
                }
            };
            (defaultInstance = new Expression(true)).initFields();
        }
        
        public enum ConstantValue implements Internal.EnumLite
        {
            TRUE(0, 0), 
            FALSE(1, 1), 
            NULL(2, 2);
            
            private static Internal.EnumLiteMap<ConstantValue> internalValueMap;
            private final int value;
            
            @Override
            public final int getNumber() {
                return this.value;
            }
            
            public static ConstantValue valueOf(final int value) {
                switch (value) {
                    case 0: {
                        return ConstantValue.TRUE;
                    }
                    case 1: {
                        return ConstantValue.FALSE;
                    }
                    case 2: {
                        return ConstantValue.NULL;
                    }
                    default: {
                        return null;
                    }
                }
            }
            
            private ConstantValue(final int index, final int value) {
                this.value = value;
            }
            
            static {
                ConstantValue.internalValueMap = new Internal.EnumLiteMap<ConstantValue>() {
                    @Override
                    public ConstantValue findValueByNumber(final int number) {
                        return ConstantValue.valueOf(number);
                    }
                };
            }
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<Expression, Builder> implements ProtoBuf$ExpressionOrBuilder
        {
            private int bitField0_;
            private int flags_;
            private int valueParameterReference_;
            private ConstantValue constantValue_;
            private Type isInstanceType_;
            private int isInstanceTypeId_;
            private List<Expression> andArgument_;
            private List<Expression> orArgument_;
            
            private Builder() {
                this.constantValue_ = ConstantValue.TRUE;
                this.isInstanceType_ = Type.getDefaultInstance();
                this.andArgument_ = Collections.emptyList();
                this.orArgument_ = Collections.emptyList();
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
            public Expression getDefaultInstanceForType() {
                return Expression.getDefaultInstance();
            }
            
            @Override
            public Expression build() {
                final Expression result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(result);
                }
                return result;
            }
            
            public Expression buildPartial() {
                final Expression result = new Expression((GeneratedMessageLite.Builder)this);
                final int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 0x1) == 0x1) {
                    to_bitField0_ |= 0x1;
                }
                result.flags_ = this.flags_;
                if ((from_bitField0_ & 0x2) == 0x2) {
                    to_bitField0_ |= 0x2;
                }
                result.valueParameterReference_ = this.valueParameterReference_;
                if ((from_bitField0_ & 0x4) == 0x4) {
                    to_bitField0_ |= 0x4;
                }
                result.constantValue_ = this.constantValue_;
                if ((from_bitField0_ & 0x8) == 0x8) {
                    to_bitField0_ |= 0x8;
                }
                result.isInstanceType_ = this.isInstanceType_;
                if ((from_bitField0_ & 0x10) == 0x10) {
                    to_bitField0_ |= 0x10;
                }
                result.isInstanceTypeId_ = this.isInstanceTypeId_;
                if ((this.bitField0_ & 0x20) == 0x20) {
                    this.andArgument_ = Collections.unmodifiableList((List<? extends Expression>)this.andArgument_);
                    this.bitField0_ &= 0xFFFFFFDF;
                }
                result.andArgument_ = this.andArgument_;
                if ((this.bitField0_ & 0x40) == 0x40) {
                    this.orArgument_ = Collections.unmodifiableList((List<? extends Expression>)this.orArgument_);
                    this.bitField0_ &= 0xFFFFFFBF;
                }
                result.orArgument_ = this.orArgument_;
                result.bitField0_ = to_bitField0_;
                return result;
            }
            
            @Override
            public Builder mergeFrom(final Expression other) {
                if (other == Expression.getDefaultInstance()) {
                    return this;
                }
                if (other.hasFlags()) {
                    this.setFlags(other.getFlags());
                }
                if (other.hasValueParameterReference()) {
                    this.setValueParameterReference(other.getValueParameterReference());
                }
                if (other.hasConstantValue()) {
                    this.setConstantValue(other.getConstantValue());
                }
                if (other.hasIsInstanceType()) {
                    this.mergeIsInstanceType(other.getIsInstanceType());
                }
                if (other.hasIsInstanceTypeId()) {
                    this.setIsInstanceTypeId(other.getIsInstanceTypeId());
                }
                if (!other.andArgument_.isEmpty()) {
                    if (this.andArgument_.isEmpty()) {
                        this.andArgument_ = other.andArgument_;
                        this.bitField0_ &= 0xFFFFFFDF;
                    }
                    else {
                        this.ensureAndArgumentIsMutable();
                        this.andArgument_.addAll(other.andArgument_);
                    }
                }
                if (!other.orArgument_.isEmpty()) {
                    if (this.orArgument_.isEmpty()) {
                        this.orArgument_ = other.orArgument_;
                        this.bitField0_ &= 0xFFFFFFBF;
                    }
                    else {
                        this.ensureOrArgumentIsMutable();
                        this.orArgument_.addAll(other.orArgument_);
                    }
                }
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }
            
            @Override
            public final boolean isInitialized() {
                if (this.hasIsInstanceType() && !this.getIsInstanceType().isInitialized()) {
                    return false;
                }
                for (int i = 0; i < this.getAndArgumentCount(); ++i) {
                    if (!this.getAndArgument(i).isInitialized()) {
                        return false;
                    }
                }
                for (int i = 0; i < this.getOrArgumentCount(); ++i) {
                    if (!this.getOrArgument(i).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }
            
            @Override
            public Builder mergeFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                Expression parsedMessage = null;
                try {
                    parsedMessage = Expression.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (final InvalidProtocolBufferException e) {
                    parsedMessage = (Expression)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }
            
            public Builder setFlags(final int value) {
                this.bitField0_ |= 0x1;
                this.flags_ = value;
                return this;
            }
            
            public Builder setValueParameterReference(final int value) {
                this.bitField0_ |= 0x2;
                this.valueParameterReference_ = value;
                return this;
            }
            
            public Builder setConstantValue(final ConstantValue value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.bitField0_ |= 0x4;
                this.constantValue_ = value;
                return this;
            }
            
            public boolean hasIsInstanceType() {
                return (this.bitField0_ & 0x8) == 0x8;
            }
            
            public Type getIsInstanceType() {
                return this.isInstanceType_;
            }
            
            public Builder mergeIsInstanceType(final Type value) {
                if ((this.bitField0_ & 0x8) == 0x8 && this.isInstanceType_ != Type.getDefaultInstance()) {
                    this.isInstanceType_ = Type.newBuilder(this.isInstanceType_).mergeFrom(value).buildPartial();
                }
                else {
                    this.isInstanceType_ = value;
                }
                this.bitField0_ |= 0x8;
                return this;
            }
            
            public Builder setIsInstanceTypeId(final int value) {
                this.bitField0_ |= 0x10;
                this.isInstanceTypeId_ = value;
                return this;
            }
            
            private void ensureAndArgumentIsMutable() {
                if ((this.bitField0_ & 0x20) != 0x20) {
                    this.andArgument_ = new ArrayList<Expression>(this.andArgument_);
                    this.bitField0_ |= 0x20;
                }
            }
            
            public int getAndArgumentCount() {
                return this.andArgument_.size();
            }
            
            public Expression getAndArgument(final int index) {
                return this.andArgument_.get(index);
            }
            
            private void ensureOrArgumentIsMutable() {
                if ((this.bitField0_ & 0x40) != 0x40) {
                    this.orArgument_ = new ArrayList<Expression>(this.orArgument_);
                    this.bitField0_ |= 0x40;
                }
            }
            
            public int getOrArgumentCount() {
                return this.orArgument_.size();
            }
            
            public Expression getOrArgument(final int index) {
                return this.orArgument_.get(index);
            }
        }
    }
}
