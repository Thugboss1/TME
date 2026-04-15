// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import kotlin.jvm.JvmStatic;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmBytecodeBinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import org.jetbrains.annotations.NotNull;

public final class KotlinClassHeader
{
    @NotNull
    private final Kind kind;
    @NotNull
    private final JvmMetadataVersion metadataVersion;
    @NotNull
    private final JvmBytecodeBinaryVersion bytecodeVersion;
    @Nullable
    private final String[] data;
    @Nullable
    private final String[] incompatibleData;
    @Nullable
    private final String[] strings;
    private final String extraString;
    private final int extraInt;
    @Nullable
    private final String packageName;
    
    @Nullable
    public final String getMultifileClassName() {
        final String it = this.extraString;
        final int n = 0;
        return (this.kind == Kind.MULTIFILE_CLASS_PART) ? it : null;
    }
    
    @NotNull
    public final List<String> getMultifilePartNames() {
        final String[] it = this.data;
        final int n = 0;
        final String[] $this$asList = (String[])((this.kind == Kind.MULTIFILE_CLASS) ? it : null);
        Object emptyList;
        if ((emptyList = (($this$asList != null) ? ArraysKt___ArraysJvmKt.asList($this$asList) : null)) == null) {
            emptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return (List<String>)emptyList;
    }
    
    public final boolean isPreRelease() {
        return (this.extraInt & 0x2) != 0x0;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.kind + " version=" + this.metadataVersion;
    }
    
    @NotNull
    public final Kind getKind() {
        return this.kind;
    }
    
    @NotNull
    public final JvmMetadataVersion getMetadataVersion() {
        return this.metadataVersion;
    }
    
    @Nullable
    public final String[] getData() {
        return this.data;
    }
    
    @Nullable
    public final String[] getIncompatibleData() {
        return this.incompatibleData;
    }
    
    @Nullable
    public final String[] getStrings() {
        return this.strings;
    }
    
    public KotlinClassHeader(@NotNull final Kind kind, @NotNull final JvmMetadataVersion metadataVersion, @NotNull final JvmBytecodeBinaryVersion bytecodeVersion, @Nullable final String[] data, @Nullable final String[] incompatibleData, @Nullable final String[] strings, @Nullable final String extraString, final int extraInt, @Nullable final String packageName) {
        Intrinsics.checkParameterIsNotNull(kind, "kind");
        Intrinsics.checkParameterIsNotNull(metadataVersion, "metadataVersion");
        Intrinsics.checkParameterIsNotNull(bytecodeVersion, "bytecodeVersion");
        this.kind = kind;
        this.metadataVersion = metadataVersion;
        this.bytecodeVersion = bytecodeVersion;
        this.data = data;
        this.incompatibleData = incompatibleData;
        this.strings = strings;
        this.extraString = extraString;
        this.extraInt = extraInt;
        this.packageName = packageName;
    }
    
    public enum Kind
    {
        public static final enum Kind UNKNOWN;
        public static final enum Kind CLASS;
        public static final enum Kind FILE_FACADE;
        public static final enum Kind SYNTHETIC_CLASS;
        public static final enum Kind MULTIFILE_CLASS;
        public static final enum Kind MULTIFILE_CLASS_PART;
        private final int id;
        private static final Map<Integer, Kind> entryById;
        public static final Companion Companion;
        
        static {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     2: anewarray       Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //     5: dup            
            //     6: dup            
            //     7: iconst_0       
            //     8: new             Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    11: dup            
            //    12: ldc             "UNKNOWN"
            //    14: iconst_0       
            //    15: iconst_0       
            //    16: invokespecial   kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.<init>:(Ljava/lang/String;II)V
            //    19: dup            
            //    20: putstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.UNKNOWN:Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    23: aastore        
            //    24: dup            
            //    25: iconst_1       
            //    26: new             Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    29: dup            
            //    30: ldc             "CLASS"
            //    32: iconst_1       
            //    33: iconst_1       
            //    34: invokespecial   kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.<init>:(Ljava/lang/String;II)V
            //    37: dup            
            //    38: putstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.CLASS:Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    41: aastore        
            //    42: dup            
            //    43: iconst_2       
            //    44: new             Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    47: dup            
            //    48: ldc             "FILE_FACADE"
            //    50: iconst_2       
            //    51: iconst_2       
            //    52: invokespecial   kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.<init>:(Ljava/lang/String;II)V
            //    55: dup            
            //    56: putstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.FILE_FACADE:Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    59: aastore        
            //    60: dup            
            //    61: iconst_3       
            //    62: new             Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    65: dup            
            //    66: ldc             "SYNTHETIC_CLASS"
            //    68: iconst_3       
            //    69: iconst_3       
            //    70: invokespecial   kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.<init>:(Ljava/lang/String;II)V
            //    73: dup            
            //    74: putstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.SYNTHETIC_CLASS:Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    77: aastore        
            //    78: dup            
            //    79: iconst_4       
            //    80: new             Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    83: dup            
            //    84: ldc             "MULTIFILE_CLASS"
            //    86: iconst_4       
            //    87: iconst_4       
            //    88: invokespecial   kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.<init>:(Ljava/lang/String;II)V
            //    91: dup            
            //    92: putstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.MULTIFILE_CLASS:Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //    95: aastore        
            //    96: dup            
            //    97: iconst_5       
            //    98: new             Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //   101: dup            
            //   102: ldc             "MULTIFILE_CLASS_PART"
            //   104: iconst_5       
            //   105: iconst_5       
            //   106: invokespecial   kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.<init>:(Ljava/lang/String;II)V
            //   109: dup            
            //   110: putstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.MULTIFILE_CLASS_PART:Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //   113: aastore        
            //   114: putstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.$VALUES:[Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //   117: new             Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind$Companion;
            //   120: dup            
            //   121: aconst_null    
            //   122: invokespecial   kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind$Companion.<init>:(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
            //   125: putstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.Companion:Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind$Companion;
            //   128: invokestatic    kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.values:()[Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
            //   131: astore_0       
            //   132: astore          12
            //   134: iconst_0       
            //   135: istore_1        /* $i$f$associateBy */
            //   136: aload_0         /* $this$associateBy$iv */
            //   137: arraylength    
            //   138: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
            //   141: bipush          16
            //   143: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
            //   146: istore_2        /* capacity$iv */
            //   147: aload_0         /* $this$associateBy$iv */
            //   148: astore_3       
            //   149: new             Ljava/util/LinkedHashMap;
            //   152: dup            
            //   153: iload_2         /* capacity$iv */
            //   154: invokespecial   java/util/LinkedHashMap.<init>:(I)V
            //   157: checkcast       Ljava/util/Map;
            //   160: astore          destination$iv$iv
            //   162: iconst_0       
            //   163: istore          $i$f$associateByTo
            //   165: aload_3         /* $this$associateByTo$iv$iv */
            //   166: astore          6
            //   168: aload           6
            //   170: arraylength    
            //   171: istore          7
            //   173: iconst_0       
            //   174: istore          8
            //   176: iload           8
            //   178: iload           7
            //   180: if_icmpge       229
            //   183: aload           6
            //   185: iload           8
            //   187: aaload         
            //   188: astore          element$iv$iv
            //   190: aload           destination$iv$iv
            //   192: aload           element$iv$iv
            //   194: astore          10
            //   196: astore          13
            //   198: iconst_0       
            //   199: istore          $i$a$-unknown-Object
            //   201: aload           receiver
            //   203: getfield        kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.id:I
            //   206: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
            //   209: astore          14
            //   211: aload           13
            //   213: aload           14
            //   215: aload           element$iv$iv
            //   217: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
            //   222: pop            
            //   223: iinc            8, 1
            //   226: goto            176
            //   229: aload           destination$iv$iv
            //   231: nop            
            //   232: astore          13
            //   234: aload           12
            //   236: aload           13
            //   238: putstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.entryById:Ljava/util/Map;
            //   241: return         
            //    StackMapTable: 00 02 FF 00 B0 00 0D 00 00 00 00 07 00 51 00 07 00 52 01 01 00 00 00 07 00 52 00 00 FF 00 34 00 0D 00 00 00 00 07 00 51 00 00 00 00 00 00 00 07 00 52 00 00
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
        
        private Kind(final int id) {
            this.id = id;
        }
        
        public static final /* synthetic */ Map access$getEntryById$cp() {
            return Kind.entryById;
        }
        
        @JvmStatic
        @NotNull
        public static final Kind getById(final int id) {
            return Kind.Companion.getById(id);
        }
        
        public static final class Companion
        {
            @JvmStatic
            @NotNull
            public final Kind getById(final int id) {
                Kind unknown;
                if ((unknown = Kind.access$getEntryById$cp().get(id)) == null) {
                    unknown = Kind.UNKNOWN;
                }
                return unknown;
            }
            
            private Companion() {
            }
        }
    }
}
