// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public abstract class ReturnsCheck implements Check
{
    @NotNull
    private final String description;
    @NotNull
    private final String name;
    @NotNull
    private final Function1<KotlinBuiltIns, KotlinType> type;
    
    @NotNull
    @Override
    public String getDescription() {
        return this.description;
    }
    
    @Override
    public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
        return Intrinsics.areEqual(functionDescriptor.getReturnType(), this.type.invoke(DescriptorUtilsKt.getBuiltIns(functionDescriptor)));
    }
    
    private ReturnsCheck(final String name, final Function1<? super KotlinBuiltIns, ? extends KotlinType> type) {
        this.name = name;
        this.type = (Function1<KotlinBuiltIns, KotlinType>)type;
        this.description = "must return " + this.name;
    }
    
    @Nullable
    @Override
    public String invoke(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
        return DefaultImpls.invoke(this, functionDescriptor);
    }
    
    public static final class ReturnsBoolean extends ReturnsCheck
    {
        public static final ReturnsBoolean INSTANCE;
        
        private ReturnsBoolean() {
            super("Boolean", ReturnsCheck$ReturnsBoolean$1.INSTANCE, null);
        }
        
        static {
            INSTANCE = new ReturnsBoolean();
        }
    }
    
    public static final class ReturnsInt extends ReturnsCheck
    {
        public static final ReturnsInt INSTANCE;
        
        private ReturnsInt() {
            super("Int", ReturnsCheck$ReturnsInt$1.INSTANCE, null);
        }
        
        static {
            INSTANCE = new ReturnsInt();
        }
    }
    
    public static final class ReturnsUnit extends ReturnsCheck
    {
        public static final ReturnsUnit INSTANCE;
        
        private ReturnsUnit() {
            super("Unit", ReturnsCheck$ReturnsUnit$1.INSTANCE, null);
        }
        
        static {
            INSTANCE = new ReturnsUnit();
        }
    }
}
