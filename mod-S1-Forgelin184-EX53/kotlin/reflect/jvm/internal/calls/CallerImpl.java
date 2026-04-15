// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Field;
import kotlin.Unit;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import java.lang.reflect.Member;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u001e*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\b\u001b\u001c\u001d\u001e\u001f !\"B3\b\u0002\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0002\u0010\u000bJ\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0004R\u0017\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u0082\u0001\u0007#$%&'()¨\u0006*" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "M", "Ljava/lang/reflect/Member;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "member", "returnType", "Ljava/lang/reflect/Type;", "instanceClass", "Ljava/lang/Class;", "valueParameterTypes", "", "(Ljava/lang/reflect/Member;Ljava/lang/reflect/Type;Ljava/lang/Class;[Ljava/lang/reflect/Type;)V", "getInstanceClass", "()Ljava/lang/Class;", "getMember", "()Ljava/lang/reflect/Member;", "Ljava/lang/reflect/Member;", "parameterTypes", "", "getParameterTypes", "()Ljava/util/List;", "getReturnType", "()Ljava/lang/reflect/Type;", "checkObjectInstance", "", "obj", "", "AccessorForHiddenBoundConstructor", "AccessorForHiddenConstructor", "BoundConstructor", "Companion", "Constructor", "FieldGetter", "FieldSetter", "Method", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Constructor;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$BoundConstructor;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenConstructor;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenBoundConstructor;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "kotlin-reflection" })
public abstract class CallerImpl<M extends Member> implements Caller<M>
{
    @NotNull
    private final List<Type> parameterTypes;
    @NotNull
    private final M member;
    @NotNull
    private final Type returnType;
    @Nullable
    private final Class<?> instanceClass;
    public static final Companion Companion;
    
    @NotNull
    @Override
    public List<Type> getParameterTypes() {
        return this.parameterTypes;
    }
    
    protected final void checkObjectInstance(@Nullable final Object obj) {
        if (obj == null || !this.member.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }
    
    @NotNull
    @Override
    public final M getMember() {
        return this.member;
    }
    
    @NotNull
    @Override
    public final Type getReturnType() {
        return this.returnType;
    }
    
    @Nullable
    public final Class<?> getInstanceClass() {
        return this.instanceClass;
    }
    
    private CallerImpl(final M member, final Type returnType, final Class<?> instanceClass, final Type[] valueParameterTypes) {
        this.member = member;
        this.returnType = returnType;
        this.instanceClass = instanceClass;
        CallerImpl callerImpl = this;
        final Class<?> instanceClass2 = this.instanceClass;
        List<Type> list2 = null;
        Label_0103: {
            if (instanceClass2 != null) {
                final Class it = instanceClass2;
                final int n = 0;
                final SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                spreadBuilder.add(it);
                spreadBuilder.addSpread(valueParameterTypes);
                final List<Type> list = CollectionsKt__CollectionsKt.listOf((Type[])spreadBuilder.toArray(new Type[spreadBuilder.size()]));
                callerImpl = this;
                if ((list2 = list) != null) {
                    break Label_0103;
                }
            }
            list2 = ArraysKt___ArraysKt.toList(valueParameterTypes);
        }
        callerImpl.parameterTypes = list2;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public void checkArguments(@NotNull final Object[] args) {
        Intrinsics.checkParameterIsNotNull(args, "args");
        DefaultImpls.checkArguments((Caller<? extends Member>)this, args);
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0011\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\n" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Constructor;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Constructor;", "constructor", "(Ljava/lang/reflect/Constructor;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection" })
    public static final class Constructor extends CallerImpl<java.lang.reflect.Constructor<?>>
    {
        @Nullable
        @Override
        public Object call(@NotNull final Object[] args) {
            Intrinsics.checkParameterIsNotNull(args, "args");
            this.checkArguments(args);
            return ((CallerImpl<java.lang.reflect.Constructor<Object>>)this).getMember().newInstance(Arrays.copyOf(args, args.length));
        }
        
        public Constructor(@NotNull final java.lang.reflect.Constructor<?> constructor) {
            Intrinsics.checkParameterIsNotNull(constructor, "constructor");
            final Member member = constructor;
            final Class declaringClass = constructor.getDeclaringClass();
            Intrinsics.checkExpressionValueIsNotNull(declaringClass, "constructor.declaringClass");
            final Type type = declaringClass;
            final Class declaringClass2 = constructor.getDeclaringClass();
            final Type type2 = type;
            final Member member2 = member;
            final Class klass = declaringClass2;
            final int n = 0;
            final Class value = klass;
            Intrinsics.checkExpressionValueIsNotNull(value, "klass");
            final Class outerClass = value.getDeclaringClass();
            final Class clazz = (outerClass != null && !Modifier.isStatic(klass.getModifiers())) ? outerClass : null;
            final Member member3 = member2;
            final Type returnType = type2;
            final Class instanceClass = clazz;
            final Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkExpressionValueIsNotNull(genericParameterTypes, "constructor.genericParameterTypes");
            super(member3, returnType, instanceClass, genericParameterTypes, null);
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002B\u001b\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0002\u0010\u000bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$BoundConstructor;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Constructor;", "constructor", "boundReceiver", "", "(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection" })
    public static final class BoundConstructor extends CallerImpl<java.lang.reflect.Constructor<?>> implements BoundCaller
    {
        private final Object boundReceiver;
        
        @Nullable
        @Override
        public Object call(@NotNull final Object[] args) {
            Intrinsics.checkParameterIsNotNull(args, "args");
            this.checkArguments(args);
            final java.lang.reflect.Constructor constructor = ((CallerImpl<java.lang.reflect.Constructor>)this).getMember();
            final SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.add(this.boundReceiver);
            spreadBuilder.addSpread(args);
            return constructor.newInstance(spreadBuilder.toArray(new Object[spreadBuilder.size()]));
        }
        
        public BoundConstructor(@NotNull final java.lang.reflect.Constructor<?> constructor, @Nullable final Object boundReceiver) {
            Intrinsics.checkParameterIsNotNull(constructor, "constructor");
            final Member member = constructor;
            final Class declaringClass = constructor.getDeclaringClass();
            Intrinsics.checkExpressionValueIsNotNull(declaringClass, "constructor.declaringClass");
            final Type returnType = declaringClass;
            final Class instanceClass = null;
            final Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkExpressionValueIsNotNull(genericParameterTypes, "constructor.genericParameterTypes");
            super(member, returnType, instanceClass, genericParameterTypes, null);
            this.boundReceiver = boundReceiver;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0011\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\n" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenConstructor;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Constructor;", "constructor", "(Ljava/lang/reflect/Constructor;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection" })
    public static final class AccessorForHiddenConstructor extends CallerImpl<java.lang.reflect.Constructor<?>>
    {
        @Nullable
        @Override
        public Object call(@NotNull final Object[] args) {
            Intrinsics.checkParameterIsNotNull(args, "args");
            this.checkArguments(args);
            final java.lang.reflect.Constructor constructor = ((CallerImpl<java.lang.reflect.Constructor>)this).getMember();
            final SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.addSpread(args);
            spreadBuilder.add(null);
            return constructor.newInstance(spreadBuilder.toArray(new Object[spreadBuilder.size()]));
        }
        
        public AccessorForHiddenConstructor(@NotNull final java.lang.reflect.Constructor<?> constructor) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "constructor"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_0         /* this */
            //     7: aload_1         /* constructor */
            //     8: checkcast       Ljava/lang/reflect/Member;
            //    11: aload_1         /* constructor */
            //    12: invokevirtual   java/lang/reflect/Constructor.getDeclaringClass:()Ljava/lang/Class;
            //    15: dup            
            //    16: ldc             "constructor.declaringClass"
            //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    21: checkcast       Ljava/lang/reflect/Type;
            //    24: aconst_null    
            //    25: getstatic       kotlin/reflect/jvm/internal/calls/CallerImpl.Companion:Lkotlin/reflect/jvm/internal/calls/CallerImpl$Companion;
            //    28: aload_1         /* constructor */
            //    29: invokevirtual   java/lang/reflect/Constructor.getGenericParameterTypes:()[Ljava/lang/reflect/Type;
            //    32: dup            
            //    33: ldc             "constructor.genericParameterTypes"
            //    35: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    38: astore_3       
            //    39: astore_2       
            //    40: astore          12
            //    42: astore          11
            //    44: astore          10
            //    46: astore          9
            //    48: iconst_0       
            //    49: istore          $i$f$dropLast
            //    51: aload_3         /* $this$dropLast$iv */
            //    52: arraylength    
            //    53: iconst_1       
            //    54: if_icmpgt       64
            //    57: iconst_0       
            //    58: anewarray       Ljava/lang/reflect/Type;
            //    61: goto            102
            //    64: aload_3         /* $this$dropLast$iv */
            //    65: astore          5
            //    67: iconst_0       
            //    68: istore          6
            //    70: aload_3         /* $this$dropLast$iv */
            //    71: arraylength    
            //    72: iconst_1       
            //    73: isub           
            //    74: istore          7
            //    76: iconst_0       
            //    77: istore          8
            //    79: aload           5
            //    81: iload           6
            //    83: iload           7
            //    85: invokestatic    kotlin/collections/ArraysKt.copyOfRange:([Ljava/lang/Object;II)[Ljava/lang/Object;
            //    88: dup            
            //    89: ifnonnull       102
            //    92: new             Lkotlin/TypeCastException;
            //    95: dup            
            //    96: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
            //    98: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
            //   101: athrow         
            //   102: astore          13
            //   104: aload           9
            //   106: aload           10
            //   108: aload           11
            //   110: aload           12
            //   112: aload           13
            //   114: checkcast       [Ljava/lang/reflect/Type;
            //   117: aconst_null    
            //   118: invokespecial   kotlin/reflect/jvm/internal/calls/CallerImpl.<init>:(Ljava/lang/reflect/Member;Ljava/lang/reflect/Type;Ljava/lang/Class;[Ljava/lang/reflect/Type;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
            //   121: return         
            //    Signature:
            //  (Ljava/lang/reflect/Constructor<*>;)V
            //    StackMapTable: 00 02 FF 00 40 00 0D 06 00 00 07 00 65 00 00 00 00 00 06 07 00 4E 07 00 59 05 00 00 FF 00 25 00 0D 06 00 00 00 00 00 00 00 00 06 07 00 4E 07 00 59 05 00 01 07 00 73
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
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00012\u00020\u0003B\u001b\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0002\u0010\u000bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenBoundConstructor;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Constructor;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "constructor", "boundReceiver", "", "(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection" })
    public static final class AccessorForHiddenBoundConstructor extends CallerImpl<java.lang.reflect.Constructor<?>> implements BoundCaller
    {
        private final Object boundReceiver;
        
        @Nullable
        @Override
        public Object call(@NotNull final Object[] args) {
            Intrinsics.checkParameterIsNotNull(args, "args");
            this.checkArguments(args);
            final java.lang.reflect.Constructor constructor = ((CallerImpl<java.lang.reflect.Constructor>)this).getMember();
            final SpreadBuilder spreadBuilder = new SpreadBuilder(3);
            spreadBuilder.add(this.boundReceiver);
            spreadBuilder.addSpread(args);
            spreadBuilder.add(null);
            return constructor.newInstance(spreadBuilder.toArray(new Object[spreadBuilder.size()]));
        }
        
        public AccessorForHiddenBoundConstructor(@NotNull final java.lang.reflect.Constructor<?> constructor, @Nullable final Object boundReceiver) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "constructor"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_0         /* this */
            //     7: aload_1         /* constructor */
            //     8: checkcast       Ljava/lang/reflect/Member;
            //    11: aload_1         /* constructor */
            //    12: invokevirtual   java/lang/reflect/Constructor.getDeclaringClass:()Ljava/lang/Class;
            //    15: dup            
            //    16: ldc             "constructor.declaringClass"
            //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    21: checkcast       Ljava/lang/reflect/Type;
            //    24: aconst_null    
            //    25: getstatic       kotlin/reflect/jvm/internal/calls/CallerImpl.Companion:Lkotlin/reflect/jvm/internal/calls/CallerImpl$Companion;
            //    28: aload_1         /* constructor */
            //    29: invokevirtual   java/lang/reflect/Constructor.getGenericParameterTypes:()[Ljava/lang/reflect/Type;
            //    32: dup            
            //    33: ldc             "constructor.genericParameterTypes"
            //    35: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    38: astore          4
            //    40: astore_3       
            //    41: astore          13
            //    43: astore          12
            //    45: astore          11
            //    47: astore          10
            //    49: iconst_0       
            //    50: istore          $i$f$dropFirstAndLast
            //    52: aload           $this$dropFirstAndLast$iv
            //    54: arraylength    
            //    55: iconst_2       
            //    56: if_icmpgt       66
            //    59: iconst_0       
            //    60: anewarray       Ljava/lang/reflect/Type;
            //    63: goto            106
            //    66: aload           $this$dropFirstAndLast$iv
            //    68: astore          6
            //    70: iconst_1       
            //    71: istore          7
            //    73: aload           $this$dropFirstAndLast$iv
            //    75: arraylength    
            //    76: iconst_1       
            //    77: isub           
            //    78: istore          8
            //    80: iconst_0       
            //    81: istore          9
            //    83: aload           6
            //    85: iload           7
            //    87: iload           8
            //    89: invokestatic    kotlin/collections/ArraysKt.copyOfRange:([Ljava/lang/Object;II)[Ljava/lang/Object;
            //    92: dup            
            //    93: ifnonnull       106
            //    96: new             Lkotlin/TypeCastException;
            //    99: dup            
            //   100: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
            //   102: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
            //   105: athrow         
            //   106: astore          14
            //   108: aload           10
            //   110: aload           11
            //   112: aload           12
            //   114: aload           13
            //   116: aload           14
            //   118: checkcast       [Ljava/lang/reflect/Type;
            //   121: aconst_null    
            //   122: invokespecial   kotlin/reflect/jvm/internal/calls/CallerImpl.<init>:(Ljava/lang/reflect/Member;Ljava/lang/reflect/Type;Ljava/lang/Class;[Ljava/lang/reflect/Type;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
            //   125: aload_0         /* this */
            //   126: aload_2         /* boundReceiver */
            //   127: putfield        kotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenBoundConstructor.boundReceiver:Ljava/lang/Object;
            //   130: return         
            //    Signature:
            //  (Ljava/lang/reflect/Constructor<*>;Ljava/lang/Object;)V
            //    StackMapTable: 00 02 FF 00 42 00 0E 06 00 07 00 49 00 07 00 6C 00 00 00 00 00 06 07 00 55 07 00 60 05 00 00 FF 00 27 00 0E 06 00 07 00 49 00 00 00 00 00 00 00 06 07 00 55 07 00 60 05 00 01 07 00 7A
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
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006\u0010\u0011\u0012\u0013\u0014\u0015B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ%\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0004¢\u0006\u0002\u0010\u000fR\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u0006\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Method;", "method", "requiresInstance", "", "parameterTypes", "", "Ljava/lang/reflect/Type;", "(Ljava/lang/reflect/Method;Z[Ljava/lang/reflect/Type;)V", "isVoidMethod", "callMethod", "", "instance", "args", "(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;", "BoundInstance", "BoundJvmStaticInObject", "BoundStatic", "Instance", "JvmStaticInObject", "Static", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$Static;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$Instance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$JvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundInstance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundJvmStaticInObject;", "kotlin-reflection" })
    public abstract static class Method extends CallerImpl<java.lang.reflect.Method>
    {
        private final boolean isVoidMethod;
        
        @Nullable
        protected final Object callMethod(@Nullable final Object instance, @NotNull final Object[] args) {
            Intrinsics.checkParameterIsNotNull(args, "args");
            final Object result = this.getMember().invoke(instance, Arrays.copyOf(args, args.length));
            return this.isVoidMethod ? Unit.INSTANCE : result;
        }
        
        private Method(final java.lang.reflect.Method method, final boolean requiresInstance, final Type[] parameterTypes) {
            final Member member = method;
            final Type genericReturnType = method.getGenericReturnType();
            Intrinsics.checkExpressionValueIsNotNull(genericReturnType, "method.genericReturnType");
            super(member, genericReturnType, requiresInstance ? method.getDeclaringClass() : null, parameterTypes, null);
            this.isVoidMethod = Intrinsics.areEqual(this.getReturnType(), Void.TYPE);
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\n" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$Static;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "(Ljava/lang/reflect/Method;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection" })
        public static final class Static extends Method
        {
            @Nullable
            @Override
            public Object call(@NotNull final Object[] args) {
                Intrinsics.checkParameterIsNotNull(args, "args");
                this.checkArguments(args);
                return this.callMethod(null, args);
            }
            
            public Static(@NotNull final java.lang.reflect.Method method) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                super(method, false, null, 6, null);
            }
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\n" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$Instance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "(Ljava/lang/reflect/Method;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection" })
        public static final class Instance extends Method
        {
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
                //     8: invokevirtual   kotlin/reflect/jvm/internal/calls/CallerImpl$Method$Instance.checkArguments:([Ljava/lang/Object;)V
                //    11: aload_0         /* this */
                //    12: aload_1         /* args */
                //    13: iconst_0       
                //    14: aaload         
                //    15: getstatic       kotlin/reflect/jvm/internal/calls/CallerImpl.Companion:Lkotlin/reflect/jvm/internal/calls/CallerImpl$Companion;
                //    18: aload_1         /* args */
                //    19: astore_3       
                //    20: astore_2       
                //    21: astore          10
                //    23: astore          9
                //    25: iconst_0       
                //    26: istore          $i$f$dropFirst
                //    28: aload_3         /* $this$dropFirst$iv */
                //    29: arraylength    
                //    30: iconst_1       
                //    31: if_icmpgt       41
                //    34: iconst_0       
                //    35: anewarray       Ljava/lang/Object;
                //    38: goto            77
                //    41: aload_3         /* $this$dropFirst$iv */
                //    42: astore          5
                //    44: iconst_1       
                //    45: istore          6
                //    47: aload_3         /* $this$dropFirst$iv */
                //    48: arraylength    
                //    49: istore          7
                //    51: iconst_0       
                //    52: istore          8
                //    54: aload           5
                //    56: iload           6
                //    58: iload           7
                //    60: invokestatic    kotlin/collections/ArraysKt.copyOfRange:([Ljava/lang/Object;II)[Ljava/lang/Object;
                //    63: dup            
                //    64: ifnonnull       77
                //    67: new             Lkotlin/TypeCastException;
                //    70: dup            
                //    71: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
                //    73: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
                //    76: athrow         
                //    77: astore          11
                //    79: aload           9
                //    81: aload           10
                //    83: aload           11
                //    85: invokevirtual   kotlin/reflect/jvm/internal/calls/CallerImpl$Method$Instance.callMethod:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
                //    88: areturn        
                //    StackMapTable: 00 02 FF 00 29 00 0B 00 00 00 07 00 33 00 00 00 00 00 07 00 02 07 00 31 00 00 FF 00 23 00 0B 00 00 00 00 00 00 00 00 00 07 00 02 07 00 31 00 01 07 00 33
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
            
            public Instance(@NotNull final java.lang.reflect.Method method) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                super(method, false, null, 6, null);
            }
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\n" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$JvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "(Ljava/lang/reflect/Method;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection" })
        public static final class JvmStaticInObject extends Method
        {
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
                //     8: invokevirtual   kotlin/reflect/jvm/internal/calls/CallerImpl$Method$JvmStaticInObject.checkArguments:([Ljava/lang/Object;)V
                //    11: aload_0         /* this */
                //    12: aload_1         /* args */
                //    13: invokestatic    kotlin/collections/ArraysKt.firstOrNull:([Ljava/lang/Object;)Ljava/lang/Object;
                //    16: invokevirtual   kotlin/reflect/jvm/internal/calls/CallerImpl$Method$JvmStaticInObject.checkObjectInstance:(Ljava/lang/Object;)V
                //    19: aload_0         /* this */
                //    20: aconst_null    
                //    21: getstatic       kotlin/reflect/jvm/internal/calls/CallerImpl.Companion:Lkotlin/reflect/jvm/internal/calls/CallerImpl$Companion;
                //    24: aload_1         /* args */
                //    25: astore_3       
                //    26: astore_2       
                //    27: astore          10
                //    29: astore          9
                //    31: iconst_0       
                //    32: istore          $i$f$dropFirst
                //    34: aload_3         /* $this$dropFirst$iv */
                //    35: arraylength    
                //    36: iconst_1       
                //    37: if_icmpgt       47
                //    40: iconst_0       
                //    41: anewarray       Ljava/lang/Object;
                //    44: goto            83
                //    47: aload_3         /* $this$dropFirst$iv */
                //    48: astore          5
                //    50: iconst_1       
                //    51: istore          6
                //    53: aload_3         /* $this$dropFirst$iv */
                //    54: arraylength    
                //    55: istore          7
                //    57: iconst_0       
                //    58: istore          8
                //    60: aload           5
                //    62: iload           6
                //    64: iload           7
                //    66: invokestatic    kotlin/collections/ArraysKt.copyOfRange:([Ljava/lang/Object;II)[Ljava/lang/Object;
                //    69: dup            
                //    70: ifnonnull       83
                //    73: new             Lkotlin/TypeCastException;
                //    76: dup            
                //    77: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
                //    79: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
                //    82: athrow         
                //    83: astore          11
                //    85: aload           9
                //    87: aload           10
                //    89: aload           11
                //    91: invokevirtual   kotlin/reflect/jvm/internal/calls/CallerImpl$Method$JvmStaticInObject.callMethod:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
                //    94: areturn        
                //    StackMapTable: 00 02 FF 00 2F 00 0B 00 00 00 07 00 3C 00 00 00 00 00 07 00 02 05 00 00 FF 00 23 00 0B 00 00 00 00 00 00 00 00 00 07 00 02 05 00 01 07 00 3C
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
            
            public JvmStaticInObject(@NotNull final java.lang.reflect.Method method) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                super(method, true, null, 4, null);
            }
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0002\u0010\u000bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "boundReceiver", "", "(Ljava/lang/reflect/Method;Ljava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection" })
        public static final class BoundStatic extends Method implements BoundCaller
        {
            private final Object boundReceiver;
            
            @Nullable
            @Override
            public Object call(@NotNull final Object[] args) {
                Intrinsics.checkParameterIsNotNull(args, "args");
                this.checkArguments(args);
                final Object instance = null;
                final SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                spreadBuilder.add(this.boundReceiver);
                spreadBuilder.addSpread(args);
                return this.callMethod(instance, spreadBuilder.toArray(new Object[spreadBuilder.size()]));
            }
            
            public BoundStatic(@NotNull final java.lang.reflect.Method method, @Nullable final Object boundReceiver) {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: ldc             "method"
                //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
                //     6: aload_0         /* this */
                //     7: aload_1         /* method */
                //     8: iconst_0       
                //     9: getstatic       kotlin/reflect/jvm/internal/calls/CallerImpl.Companion:Lkotlin/reflect/jvm/internal/calls/CallerImpl$Companion;
                //    12: aload_1         /* method */
                //    13: invokevirtual   java/lang/reflect/Method.getGenericParameterTypes:()[Ljava/lang/reflect/Type;
                //    16: dup            
                //    17: ldc             "method.genericParameterTypes"
                //    19: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
                //    22: astore          4
                //    24: astore_3       
                //    25: istore          12
                //    27: astore          11
                //    29: astore          10
                //    31: iconst_0       
                //    32: istore          $i$f$dropFirst
                //    34: aload           $this$dropFirst$iv
                //    36: arraylength    
                //    37: iconst_1       
                //    38: if_icmpgt       48
                //    41: iconst_0       
                //    42: anewarray       Ljava/lang/reflect/Type;
                //    45: goto            86
                //    48: aload           $this$dropFirst$iv
                //    50: astore          6
                //    52: iconst_1       
                //    53: istore          7
                //    55: aload           $this$dropFirst$iv
                //    57: arraylength    
                //    58: istore          8
                //    60: iconst_0       
                //    61: istore          9
                //    63: aload           6
                //    65: iload           7
                //    67: iload           8
                //    69: invokestatic    kotlin/collections/ArraysKt.copyOfRange:([Ljava/lang/Object;II)[Ljava/lang/Object;
                //    72: dup            
                //    73: ifnonnull       86
                //    76: new             Lkotlin/TypeCastException;
                //    79: dup            
                //    80: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
                //    82: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
                //    85: athrow         
                //    86: astore          13
                //    88: aload           10
                //    90: aload           11
                //    92: iload           12
                //    94: aload           13
                //    96: checkcast       [Ljava/lang/reflect/Type;
                //    99: aconst_null    
                //   100: invokespecial   kotlin/reflect/jvm/internal/calls/CallerImpl$Method.<init>:(Ljava/lang/reflect/Method;Z[Ljava/lang/reflect/Type;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
                //   103: aload_0         /* this */
                //   104: aload_2         /* boundReceiver */
                //   105: putfield        kotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic.boundReceiver:Ljava/lang/Object;
                //   108: return         
                //    StackMapTable: 00 02 FF 00 30 00 0D 06 00 07 00 45 00 07 00 63 00 00 00 00 00 06 07 00 56 01 00 00 FF 00 25 00 0D 06 00 07 00 45 00 00 00 00 00 00 00 06 07 00 56 01 00 01 07 00 71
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
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0002\u0010\u000bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundInstance;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "boundReceiver", "", "(Ljava/lang/reflect/Method;Ljava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection" })
        public static final class BoundInstance extends Method implements BoundCaller
        {
            private final Object boundReceiver;
            
            @Nullable
            @Override
            public Object call(@NotNull final Object[] args) {
                Intrinsics.checkParameterIsNotNull(args, "args");
                this.checkArguments(args);
                return this.callMethod(this.boundReceiver, args);
            }
            
            public BoundInstance(@NotNull final java.lang.reflect.Method method, @Nullable final Object boundReceiver) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                super(method, false, null, 4, null);
                this.boundReceiver = boundReceiver;
            }
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0002\u0010\n¨\u0006\u000b" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundJvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "(Ljava/lang/reflect/Method;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection" })
        public static final class BoundJvmStaticInObject extends Method implements BoundCaller
        {
            @Nullable
            @Override
            public Object call(@NotNull final Object[] args) {
                Intrinsics.checkParameterIsNotNull(args, "args");
                this.checkArguments(args);
                return this.callMethod(null, args);
            }
            
            public BoundJvmStaticInObject(@NotNull final java.lang.reflect.Method method) {
                Intrinsics.checkParameterIsNotNull(method, "method");
                super(method, false, null, 4, null);
            }
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005\f\r\u000e\u000f\u0010B\u0017\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0002\u0010\u000b\u0082\u0001\u0005\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Field;", "field", "requiresInstance", "", "(Ljava/lang/reflect/Field;Z)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "BoundInstance", "BoundJvmStaticInObject", "Instance", "JvmStaticInObject", "Static", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$Static;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$Instance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$JvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$BoundInstance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$BoundJvmStaticInObject;", "kotlin-reflection" })
    public abstract static class FieldGetter extends CallerImpl<Field>
    {
        @Nullable
        @Override
        public Object call(@NotNull final Object[] args) {
            Intrinsics.checkParameterIsNotNull(args, "args");
            this.checkArguments(args);
            return this.getMember().get((this.getInstanceClass() != null) ? ArraysKt___ArraysKt.first(args) : null);
        }
        
        private FieldGetter(final Field field, final boolean requiresInstance) {
            final Member member = field;
            final Type genericType = field.getGenericType();
            Intrinsics.checkExpressionValueIsNotNull(genericType, "field.genericType");
            super(member, genericType, requiresInstance ? field.getDeclaringClass() : null, new Type[0], null);
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$Static;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "field", "Ljava/lang/reflect/Field;", "(Ljava/lang/reflect/Field;)V", "kotlin-reflection" })
        public static final class Static extends FieldGetter
        {
            public Static(@NotNull final Field field) {
                Intrinsics.checkParameterIsNotNull(field, "field");
                super(field, false, null);
            }
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$Instance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "field", "Ljava/lang/reflect/Field;", "(Ljava/lang/reflect/Field;)V", "kotlin-reflection" })
        public static final class Instance extends FieldGetter
        {
            public Instance(@NotNull final Field field) {
                Intrinsics.checkParameterIsNotNull(field, "field");
                super(field, true, null);
            }
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\n" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$JvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "field", "Ljava/lang/reflect/Field;", "(Ljava/lang/reflect/Field;)V", "checkArguments", "", "args", "", "([Ljava/lang/Object;)V", "kotlin-reflection" })
        public static final class JvmStaticInObject extends FieldGetter
        {
            @Override
            public void checkArguments(@NotNull final Object[] args) {
                Intrinsics.checkParameterIsNotNull(args, "args");
                super.checkArguments(args);
                this.checkObjectInstance(ArraysKt___ArraysKt.firstOrNull(args));
            }
            
            public JvmStaticInObject(@NotNull final Field field) {
                Intrinsics.checkParameterIsNotNull(field, "field");
                super(field, true, null);
            }
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0002\u0010\u000bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$BoundInstance;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "field", "Ljava/lang/reflect/Field;", "boundReceiver", "", "(Ljava/lang/reflect/Field;Ljava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection" })
        public static final class BoundInstance extends FieldGetter implements BoundCaller
        {
            private final Object boundReceiver;
            
            @Nullable
            @Override
            public Object call(@NotNull final Object[] args) {
                Intrinsics.checkParameterIsNotNull(args, "args");
                this.checkArguments(args);
                return this.getMember().get(this.boundReceiver);
            }
            
            public BoundInstance(@NotNull final Field field, @Nullable final Object boundReceiver) {
                Intrinsics.checkParameterIsNotNull(field, "field");
                super(field, false, null);
                this.boundReceiver = boundReceiver;
            }
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$BoundJvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "field", "Ljava/lang/reflect/Field;", "(Ljava/lang/reflect/Field;)V", "kotlin-reflection" })
        public static final class BoundJvmStaticInObject extends FieldGetter implements BoundCaller
        {
            public BoundJvmStaticInObject(@NotNull final Field field) {
                Intrinsics.checkParameterIsNotNull(field, "field");
                super(field, false, null);
            }
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005\u0010\u0011\u0012\u0013\u0014B\u001f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0002\u0010\fJ\u0019\u0010\r\u001a\u00020\u000e2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u0005\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Field;", "field", "notNull", "", "requiresInstance", "(Ljava/lang/reflect/Field;ZZ)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "checkArguments", "", "([Ljava/lang/Object;)V", "BoundInstance", "BoundJvmStaticInObject", "Instance", "JvmStaticInObject", "Static", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$Static;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$Instance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$JvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$BoundInstance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$BoundJvmStaticInObject;", "kotlin-reflection" })
    public abstract static class FieldSetter extends CallerImpl<Field>
    {
        private final boolean notNull;
        
        @Override
        public void checkArguments(@NotNull final Object[] args) {
            Intrinsics.checkParameterIsNotNull(args, "args");
            super.checkArguments(args);
            if (this.notNull && ArraysKt___ArraysKt.last(args) == null) {
                throw new IllegalArgumentException("null is not allowed as a value for this property.");
            }
        }
        
        @Nullable
        @Override
        public Object call(@NotNull final Object[] args) {
            Intrinsics.checkParameterIsNotNull(args, "args");
            this.checkArguments(args);
            this.getMember().set((this.getInstanceClass() != null) ? ArraysKt___ArraysKt.first(args) : null, ArraysKt___ArraysKt.last(args));
            return Unit.INSTANCE;
        }
        
        private FieldSetter(final Field field, final boolean notNull, final boolean requiresInstance) {
            final Member member = field;
            final Class<Void> type = Void.TYPE;
            Intrinsics.checkExpressionValueIsNotNull(type, "Void.TYPE");
            final Type returnType = type;
            final Class<?> instanceClass = requiresInstance ? field.getDeclaringClass() : null;
            final Type[] valueParameterTypes = { null };
            final int n = 0;
            final Type genericType = field.getGenericType();
            Intrinsics.checkExpressionValueIsNotNull(genericType, "field.genericType");
            valueParameterTypes[n] = genericType;
            super(member, returnType, instanceClass, valueParameterTypes, null);
            this.notNull = notNull;
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$Static;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "field", "Ljava/lang/reflect/Field;", "notNull", "", "(Ljava/lang/reflect/Field;Z)V", "kotlin-reflection" })
        public static final class Static extends FieldSetter
        {
            public Static(@NotNull final Field field, final boolean notNull) {
                Intrinsics.checkParameterIsNotNull(field, "field");
                super(field, notNull, false, null);
            }
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$Instance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "field", "Ljava/lang/reflect/Field;", "notNull", "", "(Ljava/lang/reflect/Field;Z)V", "kotlin-reflection" })
        public static final class Instance extends FieldSetter
        {
            public Instance(@NotNull final Field field, final boolean notNull) {
                Intrinsics.checkParameterIsNotNull(field, "field");
                super(field, notNull, true, null);
            }
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$JvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "field", "Ljava/lang/reflect/Field;", "notNull", "", "(Ljava/lang/reflect/Field;Z)V", "checkArguments", "", "args", "", "([Ljava/lang/Object;)V", "kotlin-reflection" })
        public static final class JvmStaticInObject extends FieldSetter
        {
            @Override
            public void checkArguments(@NotNull final Object[] args) {
                Intrinsics.checkParameterIsNotNull(args, "args");
                super.checkArguments(args);
                this.checkObjectInstance(ArraysKt___ArraysKt.firstOrNull(args));
            }
            
            public JvmStaticInObject(@NotNull final Field field, final boolean notNull) {
                Intrinsics.checkParameterIsNotNull(field, "field");
                super(field, notNull, true, null);
            }
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u001b\u0010\n\u001a\u0004\u0018\u00010\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0016¢\u0006\u0002\u0010\rR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$BoundInstance;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "field", "Ljava/lang/reflect/Field;", "notNull", "", "boundReceiver", "", "(Ljava/lang/reflect/Field;ZLjava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection" })
        public static final class BoundInstance extends FieldSetter implements BoundCaller
        {
            private final Object boundReceiver;
            
            @Nullable
            @Override
            public Object call(@NotNull final Object[] args) {
                Intrinsics.checkParameterIsNotNull(args, "args");
                this.checkArguments(args);
                this.getMember().set(this.boundReceiver, ArraysKt___ArraysKt.first(args));
                return Unit.INSTANCE;
            }
            
            public BoundInstance(@NotNull final Field field, final boolean notNull, @Nullable final Object boundReceiver) {
                Intrinsics.checkParameterIsNotNull(field, "field");
                super(field, notNull, false, null);
                this.boundReceiver = boundReceiver;
            }
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$BoundJvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "field", "Ljava/lang/reflect/Field;", "notNull", "", "(Ljava/lang/reflect/Field;Z)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection" })
        public static final class BoundJvmStaticInObject extends FieldSetter implements BoundCaller
        {
            @Nullable
            @Override
            public Object call(@NotNull final Object[] args) {
                Intrinsics.checkParameterIsNotNull(args, "args");
                this.checkArguments(args);
                this.getMember().set(null, ArraysKt___ArraysKt.last(args));
                return Unit.INSTANCE;
            }
            
            public BoundJvmStaticInObject(@NotNull final Field field, final boolean notNull) {
                Intrinsics.checkParameterIsNotNull(field, "field");
                super(field, notNull, false, null);
            }
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0006\b\u0001\u0010\u0005\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u0002H\u00050\u0004H\u0086\b¢\u0006\u0002\u0010\u0006J(\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0006\b\u0001\u0010\u0005\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u0002H\u00050\u0004H\u0086\b¢\u0006\u0002\u0010\u0006J(\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0006\b\u0001\u0010\u0005\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u0002H\u00050\u0004H\u0086\b¢\u0006\u0002\u0010\u0006¨\u0006\t" }, d2 = { "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Companion;", "", "()V", "dropFirst", "", "T", "([Ljava/lang/Object;)[Ljava/lang/Object;", "dropFirstAndLast", "dropLast", "kotlin-reflection" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
