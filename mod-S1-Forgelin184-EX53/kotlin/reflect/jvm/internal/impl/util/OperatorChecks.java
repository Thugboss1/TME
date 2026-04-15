// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public final class OperatorChecks extends AbstractModifierChecks
{
    @NotNull
    private static final List<Checks> checks;
    public static final OperatorChecks INSTANCE;
    
    @NotNull
    @Override
    public List<Checks> getChecks$descriptors() {
        return OperatorChecks.checks;
    }
    
    private OperatorChecks() {
    }
    
    static {
        INSTANCE = new OperatorChecks();
        checks = CollectionsKt__CollectionsKt.listOf(new Checks[] { new Checks(OperatorNameConventions.GET, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, new ValueParameterCountCheck.AtLeast(1) }, null, 4, null), new Checks(OperatorNameConventions.SET, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, new ValueParameterCountCheck.AtLeast(2) }, (Function1<? super FunctionDescriptor, String>)OperatorChecks$checks.OperatorChecks$checks$1.INSTANCE), new Checks(OperatorNameConventions.GET_VALUE, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE, new ValueParameterCountCheck.AtLeast(2), IsKPropertyCheck.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.SET_VALUE, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE, new ValueParameterCountCheck.AtLeast(3), IsKPropertyCheck.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.PROVIDE_DELEGATE, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE, new ValueParameterCountCheck.Equals(2), IsKPropertyCheck.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.INVOKE, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.CONTAINS, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE, ReturnsCheck.ReturnsBoolean.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.ITERATOR, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.NoValueParameters.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.NEXT, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.NoValueParameters.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.HAS_NEXT, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.NoValueParameters.INSTANCE, ReturnsCheck.ReturnsBoolean.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.RANGE_TO, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.EQUALS, new Check[] { MemberKindCheck.Member.INSTANCE }, (Function1<? super FunctionDescriptor, String>)OperatorChecks$checks.OperatorChecks$checks$2.INSTANCE), new Checks(OperatorNameConventions.COMPARE_TO, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ReturnsCheck.ReturnsInt.INSTANCE, ValueParameterCountCheck.SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.BINARY_OPERATION_NAMES, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.SIMPLE_UNARY_OPERATION_NAMES, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.NoValueParameters.INSTANCE }, null, 4, null), new Checks(CollectionsKt__CollectionsKt.listOf(new Name[] { OperatorNameConventions.INC, OperatorNameConventions.DEC }), new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE }, (Function1<? super FunctionDescriptor, String>)OperatorChecks$checks.OperatorChecks$checks$3.INSTANCE), new Checks(OperatorNameConventions.ASSIGNMENT_OPERATIONS, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ReturnsCheck.ReturnsUnit.INSTANCE, ValueParameterCountCheck.SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE }, null, 4, null), new Checks(OperatorNameConventions.COMPONENT_REGEX, new Check[] { MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.NoValueParameters.INSTANCE }, null, 4, null) });
    }
}
