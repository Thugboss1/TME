// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Iterator;
import kotlin.Unit;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;

public final class OverridingUtilsKt
{
    @NotNull
    public static final <H> Collection<H> selectMostSpecificInEachOverridableGroup(@NotNull final Collection<? extends H> $this$selectMostSpecificInEachOverridableGroup, @NotNull final Function1<? super H, ? extends CallableDescriptor> descriptorByHandle) {
        Intrinsics.checkParameterIsNotNull($this$selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        Intrinsics.checkParameterIsNotNull(descriptorByHandle, "descriptorByHandle");
        if ($this$selectMostSpecificInEachOverridableGroup.size() <= 1) {
            return (Collection<H>)$this$selectMostSpecificInEachOverridableGroup;
        }
        final LinkedList queue = new LinkedList((Collection<? extends E>)$this$selectMostSpecificInEachOverridableGroup);
        final SmartSet result = SmartSet.Companion.create();
        while (!queue.isEmpty()) {
            final Object nextHandle = CollectionsKt___CollectionsKt.first((List<?>)queue);
            final SmartSet conflictedHandles = SmartSet.Companion.create();
            final Collection<Object> membersOverridableInBothWays = OverridingUtil.extractMembersOverridableInBothWays(nextHandle, queue, (Function1<Object, CallableDescriptor>)descriptorByHandle, (Function1<Object, Unit>)new OverridingUtilsKt$selectMostSpecificInEachOverridableGroup$overridableGroup.OverridingUtilsKt$selectMostSpecificInEachOverridableGroup$overridableGroup$1(conflictedHandles));
            Intrinsics.checkExpressionValueIsNotNull(membersOverridableInBothWays, "OverridingUtil.extractMe\u2026nflictedHandles.add(it) }");
            final Collection overridableGroup = membersOverridableInBothWays;
            if (overridableGroup.size() == 1 && conflictedHandles.isEmpty()) {
                final SmartSet set = result;
                final Object single = CollectionsKt___CollectionsKt.single((Iterable<?>)overridableGroup);
                Intrinsics.checkExpressionValueIsNotNull(single, "overridableGroup.single()");
                set.add(single);
            }
            else {
                final H selectMostSpecificMember = OverridingUtil.selectMostSpecificMember(overridableGroup, (Function1<H, CallableDescriptor>)descriptorByHandle);
                Intrinsics.checkExpressionValueIsNotNull(selectMostSpecificMember, "OverridingUtil.selectMos\u2026roup, descriptorByHandle)");
                final Object mostSpecific = selectMostSpecificMember;
                final CallableDescriptor mostSpecificDescriptor = descriptorByHandle.invoke(mostSpecific);
                final Iterable $this$filterNotTo$iv = overridableGroup;
                final int $i$f$filterNotTo = 0;
                for (final Object it : $this$filterNotTo$iv) {
                    final Object element$iv = it;
                    final int n = 0;
                    final CallableDescriptor a = mostSpecificDescriptor;
                    final Object value = it;
                    Intrinsics.checkExpressionValueIsNotNull(value, "it");
                    if (!OverridingUtil.isMoreSpecific(a, descriptorByHandle.invoke((H)value))) {
                        conflictedHandles.add(element$iv);
                    }
                }
                final Collection collection = conflictedHandles;
                if (!conflictedHandles.isEmpty()) {
                    result.addAll(conflictedHandles);
                }
                result.add(mostSpecific);
            }
        }
        return result;
    }
    
    public static final <D extends CallableDescriptor> void retainMostSpecificInEachOverridableGroup(@NotNull final Collection<D> $this$retainMostSpecificInEachOverridableGroup) {
        Intrinsics.checkParameterIsNotNull($this$retainMostSpecificInEachOverridableGroup, "$this$retainMostSpecificInEachOverridableGroup");
        final Collection newResult = selectMostSpecificInEachOverridableGroup((Collection<?>)$this$retainMostSpecificInEachOverridableGroup, (Function1<? super Object, ? extends CallableDescriptor>)OverridingUtilsKt$retainMostSpecificInEachOverridableGroup$newResult.OverridingUtilsKt$retainMostSpecificInEachOverridableGroup$newResult$1.INSTANCE);
        if ($this$retainMostSpecificInEachOverridableGroup.size() == newResult.size()) {
            return;
        }
        $this$retainMostSpecificInEachOverridableGroup.retainAll(newResult);
    }
}
