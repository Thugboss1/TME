// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

public interface JavaCallableMemberDescriptor extends CallableMemberDescriptor
{
    @NotNull
    JavaCallableMemberDescriptor enhance(@Nullable final KotlinType p0, @NotNull final List<ValueParameterData> p1, @NotNull final KotlinType p2, @Nullable final Pair<CallableDescriptor.UserDataKey<?>, ?> p3);
}
