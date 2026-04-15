// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.natives;

import com.google.gson.JsonObject;
import stanhebben.zenscript.dump.types.DumpIJavaMethod;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.dump.IDumpable;

public class ZenNativeOperator implements IDumpable
{
    private final OperatorType operator;
    private final IJavaMethod method;
    
    public ZenNativeOperator(final OperatorType operator, final IJavaMethod method) {
        this.operator = operator;
        this.method = method;
    }
    
    public OperatorType getOperator() {
        return this.operator;
    }
    
    public IJavaMethod getMethod() {
        return this.method;
    }
    
    @Override
    public JsonElement serialize(final JsonSerializationContext context) {
        final JsonObject obj = new DumpIJavaMethod(this.method).serialize(context);
        obj.addProperty("operator", this.operator.toString());
        return (JsonElement)obj;
    }
}
