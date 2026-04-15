// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.dump.types;

import com.google.gson.JsonElement;
import stanhebben.zenscript.type.natives.JavaMethodGenerated;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import stanhebben.zenscript.type.natives.IJavaMethod;
import stanhebben.zenscript.dump.IDumpable;

public class DumpIJavaMethod implements IDumpable
{
    private transient IJavaMethod method;
    private boolean staticOverride;
    
    public DumpIJavaMethod(final IJavaMethod method) {
        this.staticOverride = false;
        this.method = method;
    }
    
    public JsonObject serialize(final JsonSerializationContext context) {
        final JsonObject obj = new JsonObject();
        obj.addProperty("static", Boolean.valueOf(this.method.isStatic() || this.staticOverride));
        obj.addProperty("returnClass", this.method.getReturnType().toJavaClass().getCanonicalName());
        obj.addProperty("name", this.method.toString());
        if (this.method instanceof JavaMethodGenerated) {
            obj.addProperty("isSynthetic", Boolean.valueOf(true));
        }
        return obj;
    }
    
    public DumpIJavaMethod withStaticOverride(final boolean override) {
        this.staticOverride = override;
        return this;
    }
}
