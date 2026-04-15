// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.dump.types;

import stanhebben.zenscript.type.natives.IJavaMethod;
import java.util.Iterator;
import stanhebben.zenscript.dump.IDumpable;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import stanhebben.zenscript.type.natives.ZenNativeOperator;
import stanhebben.zenscript.type.natives.ZenNativeCaster;
import java.util.List;
import stanhebben.zenscript.type.natives.ZenNativeMember;
import java.util.Map;

public class DumpZenTypeNative extends DumpZenType
{
    private final Map<String, ZenNativeMember> members;
    private final Map<String, ZenNativeMember> staticMembers;
    private final List<ZenNativeCaster> casters;
    private final List<ZenNativeOperator> trinaryOperators;
    private final List<ZenNativeOperator> binaryOperators;
    private final List<ZenNativeOperator> unaryOperators;
    
    public DumpZenTypeNative(final Class<?> clazz, final String zsAliasPath, final Map<String, ZenNativeMember> members, final Map<String, ZenNativeMember> staticMembers, final List<ZenNativeCaster> casters, final List<ZenNativeOperator> trinaryOperators, final List<ZenNativeOperator> binaryOperators, final List<ZenNativeOperator> unaryOperators) {
        super(clazz, zsAliasPath);
        this.members = members;
        this.staticMembers = staticMembers;
        this.casters = casters;
        this.trinaryOperators = trinaryOperators;
        this.binaryOperators = binaryOperators;
        this.unaryOperators = unaryOperators;
    }
    
    @Override
    public JsonObject serialize(final JsonSerializationContext context) {
        final JsonObject obj = super.serialize(context);
        final JsonObject memberMap = new JsonObject();
        final JsonArray castersArray = new JsonArray();
        this.members.forEach((name, zenNativeMember) -> this.zenTypeNativeMemberHelper(memberMap, name, zenNativeMember, false, context));
        this.staticMembers.forEach((name, zenNativeMember) -> this.zenTypeNativeMemberHelper(memberMap, name, zenNativeMember, true, context));
        obj.add("members", (JsonElement)memberMap);
        if (!this.casters.isEmpty()) {
            for (final ZenNativeCaster caster : this.casters) {
                castersArray.add(((IDumpable)caster.asDumpedObject().get(0)).serialize(context));
            }
            obj.add("casters", (JsonElement)castersArray);
        }
        final JsonArray array = new JsonArray();
        if (this.operatorHelper(array, this.unaryOperators, context) || this.operatorHelper(array, this.binaryOperators, context) || this.operatorHelper(array, this.trinaryOperators, context)) {
            obj.add("operators", (JsonElement)array);
        }
        return obj;
    }
    
    private void zenTypeNativeMemberHelper(final JsonObject memberMap, final String name, final ZenNativeMember zenNativeMember, final boolean isStatic, final JsonSerializationContext context) {
        final JsonObject jsonMember = new JsonObject();
        if (zenNativeMember.getGetter() != null) {
            jsonMember.add("getter", (JsonElement)new DumpIJavaMethod(zenNativeMember.getGetter()).withStaticOverride(isStatic).serialize(context));
        }
        if (zenNativeMember.getSetter() != null) {
            jsonMember.add("setter", (JsonElement)new DumpIJavaMethod(zenNativeMember.getSetter()).withStaticOverride(isStatic).serialize(context));
        }
        final List<IJavaMethod> methodList = zenNativeMember.getMethods();
        if (!methodList.isEmpty()) {
            final JsonArray methodArray = new JsonArray();
            for (final IJavaMethod iJavaMethod : zenNativeMember.getMethods()) {
                methodArray.add((JsonElement)new DumpIJavaMethod(iJavaMethod).serialize(context));
            }
        }
        memberMap.add(name, (JsonElement)jsonMember);
    }
    
    private boolean operatorHelper(final JsonArray obj, final List<ZenNativeOperator> operators, final JsonSerializationContext context) {
        if (operators.isEmpty()) {
            return false;
        }
        for (final ZenNativeOperator unaryOperator : operators) {
            obj.add(unaryOperator.serialize(context));
        }
        return true;
    }
}
