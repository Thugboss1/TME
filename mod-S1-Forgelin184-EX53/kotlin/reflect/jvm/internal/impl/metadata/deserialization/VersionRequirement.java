// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import kotlin.NoWhenBranchMatchedException;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.DeprecationLevel;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;

public final class VersionRequirement
{
    @NotNull
    private final Version version;
    @NotNull
    private final ProtoBuf.VersionRequirement.VersionKind kind;
    @NotNull
    private final DeprecationLevel level;
    @Nullable
    private final Integer errorCode;
    @Nullable
    private final String message;
    public static final Companion Companion;
    
    @NotNull
    @Override
    public String toString() {
        return "since " + this.version + ' ' + this.level + ((this.errorCode != null) ? (" error " + this.errorCode) : "") + ((this.message != null) ? (": " + this.message) : "");
    }
    
    @NotNull
    public final Version getVersion() {
        return this.version;
    }
    
    @NotNull
    public final ProtoBuf.VersionRequirement.VersionKind getKind() {
        return this.kind;
    }
    
    public VersionRequirement(@NotNull final Version version, @NotNull final ProtoBuf.VersionRequirement.VersionKind kind, @NotNull final DeprecationLevel level, @Nullable final Integer errorCode, @Nullable final String message) {
        Intrinsics.checkParameterIsNotNull(version, "version");
        Intrinsics.checkParameterIsNotNull(kind, "kind");
        Intrinsics.checkParameterIsNotNull(level, "level");
        this.version = version;
        this.kind = kind;
        this.level = level;
        this.errorCode = errorCode;
        this.message = message;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Version
    {
        private final int major;
        private final int minor;
        private final int patch;
        @JvmField
        @NotNull
        public static final Version INFINITY;
        public static final Companion Companion;
        
        @NotNull
        public final String asString() {
            return (this.patch == 0) ? new StringBuilder().append(this.major).append('.').append(this.minor).toString() : new StringBuilder().append(this.major).append('.').append(this.minor).append('.').append(this.patch).toString();
        }
        
        @NotNull
        @Override
        public String toString() {
            return this.asString();
        }
        
        public Version(final int major, final int minor, final int patch) {
            this.major = major;
            this.minor = minor;
            this.patch = patch;
        }
        
        static {
            Companion = new Companion(null);
            INFINITY = new Version(256, 256, 256);
        }
        
        @Override
        public int hashCode() {
            return (this.major * 31 + this.minor) * 31 + this.patch;
        }
        
        @Override
        public boolean equals(@Nullable final Object o) {
            if (this != o) {
                if (o instanceof Version) {
                    final Version version = (Version)o;
                    if (this.major == version.major && this.minor == version.minor && this.patch == version.patch) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
        
        public static final class Companion
        {
            @NotNull
            public final Version decode(@Nullable final Integer version, @Nullable final Integer versionFull) {
                return (versionFull != null) ? new Version(versionFull & 0xFF, versionFull >> 8 & 0xFF, versionFull >> 16 & 0xFF) : ((version != null) ? new Version(version & 0x7, version >> 3 & 0xF, version >> 7 & 0x7F) : Version.INFINITY);
            }
            
            private Companion() {
            }
        }
    }
    
    public static final class Companion
    {
        @NotNull
        public final List<VersionRequirement> create(@NotNull final MessageLite proto, @NotNull final NameResolver nameResolver, @NotNull final VersionRequirementTable table) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "proto"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* nameResolver */
            //     7: ldc             "nameResolver"
            //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload_3         /* table */
            //    13: ldc             "table"
            //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    18: aload_1         /* proto */
            //    19: astore          5
            //    21: aload           5
            //    23: instanceof      Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //    26: ifeq            39
            //    29: aload_1         /* proto */
            //    30: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //    33: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getVersionRequirementList:()Ljava/util/List;
            //    36: goto            144
            //    39: aload           5
            //    41: instanceof      Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor;
            //    44: ifeq            57
            //    47: aload_1         /* proto */
            //    48: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor;
            //    51: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.getVersionRequirementList:()Ljava/util/List;
            //    54: goto            144
            //    57: aload           5
            //    59: instanceof      Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
            //    62: ifeq            75
            //    65: aload_1         /* proto */
            //    66: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
            //    69: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getVersionRequirementList:()Ljava/util/List;
            //    72: goto            144
            //    75: aload           5
            //    77: instanceof      Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
            //    80: ifeq            93
            //    83: aload_1         /* proto */
            //    84: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
            //    87: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getVersionRequirementList:()Ljava/util/List;
            //    90: goto            144
            //    93: aload           5
            //    95: instanceof      Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias;
            //    98: ifeq            111
            //   101: aload_1         /* proto */
            //   102: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias;
            //   105: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.getVersionRequirementList:()Ljava/util/List;
            //   108: goto            144
            //   111: new             Ljava/lang/IllegalStateException;
            //   114: dup            
            //   115: new             Ljava/lang/StringBuilder;
            //   118: dup            
            //   119: invokespecial   java/lang/StringBuilder.<init>:()V
            //   122: ldc             "Unexpected declaration: "
            //   124: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   127: aload_1         /* proto */
            //   128: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
            //   131: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
            //   134: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   137: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
            //   140: checkcast       Ljava/lang/Throwable;
            //   143: athrow         
            //   144: astore          ids
            //   146: aload           ids
            //   148: dup            
            //   149: ldc             "ids"
            //   151: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   154: checkcast       Ljava/lang/Iterable;
            //   157: astore          $this$mapNotNull$iv
            //   159: iconst_0       
            //   160: istore          $i$f$mapNotNull
            //   162: aload           $this$mapNotNull$iv
            //   164: astore          7
            //   166: new             Ljava/util/ArrayList;
            //   169: dup            
            //   170: invokespecial   java/util/ArrayList.<init>:()V
            //   173: checkcast       Ljava/util/Collection;
            //   176: astore          destination$iv$iv
            //   178: iconst_0       
            //   179: istore          $i$f$mapNotNullTo
            //   181: aload           $this$mapNotNullTo$iv$iv
            //   183: astore          $this$forEach$iv$iv$iv
            //   185: iconst_0       
            //   186: istore          $i$f$forEach
            //   188: aload           $this$forEach$iv$iv$iv
            //   190: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   195: astore          12
            //   197: aload           12
            //   199: invokeinterface java/util/Iterator.hasNext:()Z
            //   204: ifeq            289
            //   207: aload           12
            //   209: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   214: astore          element$iv$iv$iv
            //   216: aload           element$iv$iv$iv
            //   218: astore          element$iv$iv
            //   220: iconst_0       
            //   221: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
            //   223: aload           element$iv$iv
            //   225: checkcast       Ljava/lang/Integer;
            //   228: astore          id
            //   230: iconst_0       
            //   231: istore          $i$a$-mapNotNull-VersionRequirement$Companion$create$1
            //   233: getstatic       kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirement.Companion:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirement$Companion;
            //   236: aload           id
            //   238: dup            
            //   239: ldc             "id"
            //   241: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   244: invokevirtual   java/lang/Integer.intValue:()I
            //   247: aload_2         /* nameResolver */
            //   248: aload_3         /* table */
            //   249: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirement$Companion.create:(ILkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;)Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirement;
            //   252: dup            
            //   253: ifnull          284
            //   256: astore          18
            //   258: iconst_0       
            //   259: istore          19
            //   261: iconst_0       
            //   262: istore          20
            //   264: aload           18
            //   266: astore          it$iv$iv
            //   268: iconst_0       
            //   269: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
            //   271: aload           destination$iv$iv
            //   273: aload           it$iv$iv
            //   275: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   280: pop            
            //   281: goto            285
            //   284: pop            
            //   285: nop            
            //   286: goto            197
            //   289: nop            
            //   290: aload           destination$iv$iv
            //   292: checkcast       Ljava/util/List;
            //   295: areturn        
            //    Signature:
            //  (Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirement;>;
            //    StackMapTable: 00 0A FF 00 27 00 06 00 07 00 1F 07 00 21 07 00 23 00 07 00 1F 00 00 11 11 11 FF 00 11 00 02 00 07 00 1F 00 00 FF 00 20 00 04 00 00 07 00 21 07 00 23 00 01 07 00 4F FF 00 34 00 0D 00 00 07 00 21 07 00 23 00 00 00 00 07 00 5B 00 00 00 07 00 61 00 00 F7 00 56 07 00 07 00 FF 00 03 00 09 00 00 00 00 00 00 00 00 07 00 5B 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
            //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
            //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
            //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
            //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
            //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @Nullable
        public final VersionRequirement create(final int id, @NotNull final NameResolver nameResolver, @NotNull final VersionRequirementTable table) {
            Intrinsics.checkParameterIsNotNull(nameResolver, "nameResolver");
            Intrinsics.checkParameterIsNotNull(table, "table");
            final ProtoBuf.VersionRequirement value = table.get(id);
            if (value != null) {
                final ProtoBuf.VersionRequirement info = value;
                final Version version = Version.Companion.decode(info.hasVersion() ? Integer.valueOf(info.getVersion()) : null, info.hasVersionFull() ? Integer.valueOf(info.getVersionFull()) : null);
                final ProtoBuf.VersionRequirement.Level level2 = info.getLevel();
                if (level2 == null) {
                    Intrinsics.throwNpe();
                }
                final DeprecationLevel level = switch (VersionRequirement$Companion$WhenMappings.$EnumSwitchMapping$0[level2.ordinal()]) {
                    case 1 -> DeprecationLevel.WARNING;
                    case 2 -> DeprecationLevel.ERROR;
                    case 3 -> DeprecationLevel.HIDDEN;
                    default -> throw new NoWhenBranchMatchedException();
                };
                final Integer errorCode = info.hasErrorCode() ? Integer.valueOf(info.getErrorCode()) : null;
                final String message = info.hasMessage() ? nameResolver.getString(info.getMessage()) : null;
                final Version version2 = version;
                final ProtoBuf.VersionRequirement.VersionKind versionKind = info.getVersionKind();
                Intrinsics.checkExpressionValueIsNotNull(versionKind, "info.versionKind");
                return new VersionRequirement(version2, versionKind, level, errorCode, message);
            }
            return null;
        }
        
        private Companion() {
        }
    }
}
