// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.calls;

import kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Member;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0002 !B?\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\u0002\u0010\u000eJ\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u00102\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0016¢\u0006\u0002\u0010\u001fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\"" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "", "jClass", "Ljava/lang/Class;", "parameterNames", "", "", "callMode", "Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;", "origin", "Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;", "methods", "Ljava/lang/reflect/Method;", "(Ljava/lang/Class;Ljava/util/List;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;Ljava/util/List;)V", "defaultValues", "", "erasedParameterTypes", "member", "getMember", "()Ljava/lang/Void;", "parameterTypes", "Ljava/lang/reflect/Type;", "getParameterTypes", "()Ljava/util/List;", "returnType", "getReturnType", "()Ljava/lang/reflect/Type;", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "CallMode", "Origin", "kotlin-reflection" })
public final class AnnotationConstructorCaller implements Caller
{
    @NotNull
    private final List<Type> parameterTypes;
    private final List<Class<?>> erasedParameterTypes;
    private final List<Object> defaultValues;
    private final Class<?> jClass;
    private final List<String> parameterNames;
    private final CallMode callMode;
    private final List<Method> methods;
    
    @Nullable
    public Void getMember() {
        return null;
    }
    
    @NotNull
    @Override
    public Type getReturnType() {
        return this.jClass;
    }
    
    @NotNull
    @Override
    public List<Type> getParameterTypes() {
        return this.parameterTypes;
    }
    
    @Nullable
    @Override
    public Object call(@NotNull final Object[] args) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "args"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: aload_1         /* args */
        //     8: invokevirtual   kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.checkArguments:([Ljava/lang/Object;)V
        //    11: aload_1         /* args */
        //    12: astore_3        /* $this$mapIndexed$iv */
        //    13: iconst_0       
        //    14: istore          $i$f$mapIndexed
        //    16: aload_3         /* $this$mapIndexed$iv */
        //    17: astore          5
        //    19: new             Ljava/util/ArrayList;
        //    22: dup            
        //    23: aload_3         /* $this$mapIndexed$iv */
        //    24: arraylength    
        //    25: invokespecial   java/util/ArrayList.<init>:(I)V
        //    28: checkcast       Ljava/util/Collection;
        //    31: astore          destination$iv$iv
        //    33: iconst_0       
        //    34: istore          $i$f$mapIndexedTo
        //    36: iconst_0       
        //    37: istore          index$iv$iv
        //    39: aload           $this$mapIndexedTo$iv$iv
        //    41: astore          9
        //    43: aload           9
        //    45: arraylength    
        //    46: istore          10
        //    48: iconst_0       
        //    49: istore          11
        //    51: iload           11
        //    53: iload           10
        //    55: if_icmpge       197
        //    58: aload           9
        //    60: iload           11
        //    62: aaload         
        //    63: astore          item$iv$iv
        //    65: aload           destination$iv$iv
        //    67: iload           index$iv$iv
        //    69: iinc            index$iv$iv, 1
        //    72: aload           item$iv$iv
        //    74: astore          13
        //    76: istore          14
        //    78: astore          17
        //    80: iconst_0       
        //    81: istore          $i$a$-mapIndexed-AnnotationConstructorCaller$call$values$1
        //    83: aload           arg
        //    85: ifnonnull       112
        //    88: aload_0         /* this */
        //    89: getfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.callMode:Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //    92: getstatic       kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode.CALL_BY_NAME:Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //    95: if_acmpne       112
        //    98: aload_0         /* this */
        //    99: getfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.defaultValues:Ljava/util/List;
        //   102: iload           index
        //   104: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   109: goto            131
        //   112: aload           arg
        //   114: aload_0         /* this */
        //   115: getfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.erasedParameterTypes:Ljava/util/List;
        //   118: iload           index
        //   120: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   125: checkcast       Ljava/lang/Class;
        //   128: invokestatic    kotlin/reflect/jvm/internal/calls/AnnotationConstructorCallerKt.access$transformKotlinToJvm:(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;
        //   131: astore          value
        //   133: aload           value
        //   135: dup            
        //   136: ifnull          142
        //   139: goto            178
        //   142: pop            
        //   143: iload           index
        //   145: aload_0         /* this */
        //   146: getfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.parameterNames:Ljava/util/List;
        //   149: iload           index
        //   151: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   156: checkcast       Ljava/lang/String;
        //   159: aload_0         /* this */
        //   160: getfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.erasedParameterTypes:Ljava/util/List;
        //   163: iload           index
        //   165: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   170: checkcast       Ljava/lang/Class;
        //   173: invokestatic    kotlin/reflect/jvm/internal/calls/AnnotationConstructorCallerKt.access$throwIllegalArgumentType:(ILjava/lang/String;Ljava/lang/Class;)Ljava/lang/Void;
        //   176: aconst_null    
        //   177: athrow         
        //   178: nop            
        //   179: astore          18
        //   181: aload           17
        //   183: aload           18
        //   185: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   190: pop            
        //   191: iinc            11, 1
        //   194: goto            51
        //   197: aload           destination$iv$iv
        //   199: checkcast       Ljava/util/List;
        //   202: astore_2        /* values */
        //   203: aload_0         /* this */
        //   204: getfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.jClass:Ljava/lang/Class;
        //   207: aload_0         /* this */
        //   208: getfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.parameterNames:Ljava/util/List;
        //   211: checkcast       Ljava/lang/Iterable;
        //   214: aload_2         /* values */
        //   215: checkcast       Ljava/lang/Iterable;
        //   218: invokestatic    kotlin/collections/CollectionsKt.zip:(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
        //   221: checkcast       Ljava/lang/Iterable;
        //   224: invokestatic    kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   227: aload_0         /* this */
        //   228: getfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.methods:Ljava/util/List;
        //   231: invokestatic    kotlin/reflect/jvm/internal/calls/AnnotationConstructorCallerKt.createAnnotationInstance:(Ljava/lang/Class;Ljava/util/Map;Ljava/util/List;)Ljava/lang/Object;
        //   234: areturn        
        //    StackMapTable: 00 06 FF 00 33 00 0C 07 00 02 00 00 00 00 00 07 00 5D 00 01 07 00 5F 01 01 00 00 FF 00 3C 00 12 07 00 02 00 00 00 00 00 07 00 5D 00 01 07 00 5F 01 01 00 07 00 04 01 00 00 07 00 5D 00 00 FF 00 12 00 12 07 00 02 00 00 00 00 00 07 00 5D 00 01 07 00 5F 01 01 00 00 01 00 00 07 00 5D 00 01 07 00 04 FF 00 0A 00 0F 07 00 02 00 00 00 00 00 00 00 00 00 00 00 00 00 01 00 01 07 00 04 FF 00 23 00 12 07 00 02 00 00 00 00 00 07 00 5D 00 01 07 00 5F 01 01 00 00 00 00 00 07 00 5D 00 01 07 00 04 FF 00 12 00 07 07 00 02 00 00 00 00 00 07 00 5D 00 00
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
    
    public AnnotationConstructorCaller(@NotNull final Class<?> jClass, @NotNull final List<String> parameterNames, @NotNull final CallMode callMode, @NotNull final Origin origin, @NotNull final List<Method> methods) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "jClass"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* parameterNames */
        //     7: ldc             "parameterNames"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* callMode */
        //    13: ldc             "callMode"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload           origin
        //    20: ldc             "origin"
        //    22: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: aload           methods
        //    27: ldc             "methods"
        //    29: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    32: aload_0         /* this */
        //    33: invokespecial   java/lang/Object.<init>:()V
        //    36: aload_0         /* this */
        //    37: aload_1         /* jClass */
        //    38: putfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.jClass:Ljava/lang/Class;
        //    41: aload_0         /* this */
        //    42: aload_2         /* parameterNames */
        //    43: putfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.parameterNames:Ljava/util/List;
        //    46: aload_0         /* this */
        //    47: aload_3         /* callMode */
        //    48: putfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.callMode:Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //    51: aload_0         /* this */
        //    52: aload           methods
        //    54: putfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.methods:Ljava/util/List;
        //    57: aload_0         /* this */
        //    58: aload_0         /* this */
        //    59: getfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.methods:Ljava/util/List;
        //    62: checkcast       Ljava/lang/Iterable;
        //    65: astore          6
        //    67: astore          20
        //    69: iconst_0       
        //    70: istore          $i$f$map
        //    72: aload           $this$map$iv
        //    74: astore          8
        //    76: new             Ljava/util/ArrayList;
        //    79: dup            
        //    80: aload           $this$map$iv
        //    82: bipush          10
        //    84: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    87: invokespecial   java/util/ArrayList.<init>:(I)V
        //    90: checkcast       Ljava/util/Collection;
        //    93: astore          destination$iv$iv
        //    95: iconst_0       
        //    96: istore          $i$f$mapTo
        //    98: aload           $this$mapTo$iv$iv
        //   100: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   105: astore          11
        //   107: aload           11
        //   109: invokeinterface java/util/Iterator.hasNext:()Z
        //   114: ifeq            160
        //   117: aload           11
        //   119: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   124: astore          item$iv$iv
        //   126: aload           destination$iv$iv
        //   128: aload           item$iv$iv
        //   130: checkcast       Ljava/lang/reflect/Method;
        //   133: astore          13
        //   135: astore          21
        //   137: iconst_0       
        //   138: istore          $i$a$-map-AnnotationConstructorCaller$parameterTypes$1
        //   140: aload           it
        //   142: invokevirtual   java/lang/reflect/Method.getGenericReturnType:()Ljava/lang/reflect/Type;
        //   145: astore          22
        //   147: aload           21
        //   149: aload           22
        //   151: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   156: pop            
        //   157: goto            107
        //   160: aload           destination$iv$iv
        //   162: checkcast       Ljava/util/List;
        //   165: astore          21
        //   167: aload           20
        //   169: aload           21
        //   171: putfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.parameterTypes:Ljava/util/List;
        //   174: aload_0         /* this */
        //   175: aload_0         /* this */
        //   176: getfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.methods:Ljava/util/List;
        //   179: checkcast       Ljava/lang/Iterable;
        //   182: astore          6
        //   184: astore          20
        //   186: iconst_0       
        //   187: istore          $i$f$map
        //   189: aload           $this$map$iv
        //   191: astore          8
        //   193: new             Ljava/util/ArrayList;
        //   196: dup            
        //   197: aload           $this$map$iv
        //   199: bipush          10
        //   201: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   204: invokespecial   java/util/ArrayList.<init>:(I)V
        //   207: checkcast       Ljava/util/Collection;
        //   210: astore          destination$iv$iv
        //   212: iconst_0       
        //   213: istore          $i$f$mapTo
        //   215: aload           $this$mapTo$iv$iv
        //   217: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   222: astore          11
        //   224: aload           11
        //   226: invokeinterface java/util/Iterator.hasNext:()Z
        //   231: ifeq            314
        //   234: aload           11
        //   236: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   241: astore          item$iv$iv
        //   243: aload           destination$iv$iv
        //   245: aload           item$iv$iv
        //   247: checkcast       Ljava/lang/reflect/Method;
        //   250: astore          13
        //   252: astore          21
        //   254: iconst_0       
        //   255: istore          $i$a$-map-AnnotationConstructorCaller$erasedParameterTypes$1
        //   257: aload           method
        //   259: invokevirtual   java/lang/reflect/Method.getReturnType:()Ljava/lang/Class;
        //   262: astore          15
        //   264: iconst_0       
        //   265: istore          16
        //   267: iconst_0       
        //   268: istore          17
        //   270: aload           15
        //   272: astore          it
        //   274: iconst_0       
        //   275: istore          $i$a$-let-AnnotationConstructorCaller$erasedParameterTypes$1$1
        //   277: aload           it
        //   279: dup            
        //   280: ldc             "it"
        //   282: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   285: invokestatic    kotlin/reflect/jvm/internal/structure/ReflectClassUtilKt.getWrapperByPrimitive:(Ljava/lang/Class;)Ljava/lang/Class;
        //   288: dup            
        //   289: ifnull          295
        //   292: goto            298
        //   295: pop            
        //   296: aload           it
        //   298: nop            
        //   299: astore          22
        //   301: aload           21
        //   303: aload           22
        //   305: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   310: pop            
        //   311: goto            224
        //   314: aload           destination$iv$iv
        //   316: checkcast       Ljava/util/List;
        //   319: astore          21
        //   321: aload           20
        //   323: aload           21
        //   325: putfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.erasedParameterTypes:Ljava/util/List;
        //   328: aload_0         /* this */
        //   329: aload_0         /* this */
        //   330: getfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.methods:Ljava/util/List;
        //   333: checkcast       Ljava/lang/Iterable;
        //   336: astore          6
        //   338: astore          20
        //   340: iconst_0       
        //   341: istore          $i$f$map
        //   343: aload           $this$map$iv
        //   345: astore          8
        //   347: new             Ljava/util/ArrayList;
        //   350: dup            
        //   351: aload           $this$map$iv
        //   353: bipush          10
        //   355: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   358: invokespecial   java/util/ArrayList.<init>:(I)V
        //   361: checkcast       Ljava/util/Collection;
        //   364: astore          destination$iv$iv
        //   366: iconst_0       
        //   367: istore          $i$f$mapTo
        //   369: aload           $this$mapTo$iv$iv
        //   371: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   376: astore          11
        //   378: aload           11
        //   380: invokeinterface java/util/Iterator.hasNext:()Z
        //   385: ifeq            431
        //   388: aload           11
        //   390: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   395: astore          item$iv$iv
        //   397: aload           destination$iv$iv
        //   399: aload           item$iv$iv
        //   401: checkcast       Ljava/lang/reflect/Method;
        //   404: astore          13
        //   406: astore          21
        //   408: iconst_0       
        //   409: istore          $i$a$-map-AnnotationConstructorCaller$defaultValues$1
        //   411: aload           method
        //   413: invokevirtual   java/lang/reflect/Method.getDefaultValue:()Ljava/lang/Object;
        //   416: astore          22
        //   418: aload           21
        //   420: aload           22
        //   422: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   427: pop            
        //   428: goto            378
        //   431: aload           destination$iv$iv
        //   433: checkcast       Ljava/util/List;
        //   436: astore          21
        //   438: aload           20
        //   440: aload           21
        //   442: putfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.defaultValues:Ljava/util/List;
        //   445: aload_0         /* this */
        //   446: getfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.callMode:Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //   449: getstatic       kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode.POSITIONAL_CALL:Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;
        //   452: if_acmpne       514
        //   455: aload           origin
        //   457: getstatic       kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin.JAVA:Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;
        //   460: if_acmpne       514
        //   463: aload_0         /* this */
        //   464: getfield        kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller.parameterNames:Ljava/util/List;
        //   467: checkcast       Ljava/lang/Iterable;
        //   470: ldc             "value"
        //   472: invokestatic    kotlin/collections/CollectionsKt.minus:(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;
        //   475: checkcast       Ljava/util/Collection;
        //   478: astore          6
        //   480: iconst_0       
        //   481: istore          7
        //   483: aload           6
        //   485: invokeinterface java/util/Collection.isEmpty:()Z
        //   490: ifne            497
        //   493: iconst_1       
        //   494: goto            498
        //   497: iconst_0       
        //   498: ifeq            514
        //   501: new             Ljava/lang/UnsupportedOperationException;
        //   504: dup            
        //   505: ldc             "Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead."
        //   507: invokespecial   java/lang/UnsupportedOperationException.<init>:(Ljava/lang/String;)V
        //   510: checkcast       Ljava/lang/Throwable;
        //   513: athrow         
        //   514: return         
        //    Signature:
        //  (Ljava/lang/Class<*>;Ljava/util/List<Ljava/lang/String;>;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;Ljava/util/List<Ljava/lang/reflect/Method;>;)V
        //    StackMapTable: 00 0B FF 00 6B 00 15 07 00 02 00 00 00 07 00 35 00 00 00 00 07 00 5D 00 07 00 B7 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 34 00 15 07 00 02 00 00 00 07 00 35 00 00 00 00 07 00 5D 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 3F 00 15 07 00 02 00 00 00 07 00 35 00 00 00 00 07 00 5D 00 07 00 B7 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 46 00 16 07 00 02 00 00 00 07 00 35 00 00 00 00 07 00 5D 00 07 00 B7 00 00 00 00 00 00 07 00 70 00 07 00 02 07 00 5D 00 01 07 00 70 FF 00 02 00 16 07 00 02 00 00 00 07 00 35 00 00 00 00 07 00 5D 00 07 00 B7 00 00 00 00 00 00 00 00 07 00 02 07 00 5D 00 01 07 00 70 FF 00 0F 00 15 07 00 02 00 00 00 07 00 35 00 00 00 00 07 00 5D 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 3F 00 15 07 00 02 00 00 00 07 00 35 00 00 00 00 07 00 5D 00 07 00 B7 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 34 00 15 07 00 02 00 00 00 07 00 35 00 00 00 00 07 00 5D 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 41 00 00 00 00 40 01 0F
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
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
    
    public void checkArguments(@NotNull final Object[] args) {
        Intrinsics.checkParameterIsNotNull(args, "args");
        DefaultImpls.checkArguments((Caller<? extends Member>)this, args);
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;", "", "(Ljava/lang/String;I)V", "CALL_BY_NAME", "POSITIONAL_CALL", "kotlin-reflection" })
    public enum CallMode
    {
        CALL_BY_NAME, 
        POSITIONAL_CALL;
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;", "", "(Ljava/lang/String;I)V", "JAVA", "KOTLIN", "kotlin-reflection" })
    public enum Origin
    {
        JAVA, 
        KOTLIN;
    }
}
