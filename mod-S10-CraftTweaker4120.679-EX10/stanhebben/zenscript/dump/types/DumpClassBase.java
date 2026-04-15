// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.dump.types;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import stanhebben.zenscript.dump.DumpUtils;
import stanhebben.zenscript.dump.IDumpable;

public class DumpClassBase implements IDumpable
{
    private String classNameJava;
    private String fullPathNameJava;
    private String zsAliasPath;
    private String zsAliasClassName;
    
    public DumpClassBase(final String fullPathName, final String zsAliasPath) {
        this.fullPathNameJava = fullPathName;
        this.zsAliasPath = zsAliasPath;
        this.zsAliasClassName = DumpUtils.getClassNameFromPath(zsAliasPath);
        this.classNameJava = DumpUtils.getClassNameFromPath(this.fullPathNameJava);
    }
    
    public String getClassNameJava() {
        return this.classNameJava;
    }
    
    public String getFullPathNameJava() {
        return this.fullPathNameJava;
    }
    
    public String getZsAliasPath() {
        return this.zsAliasPath;
    }
    
    public String getZsAliasClassName() {
        return this.zsAliasClassName;
    }
    
    public JsonObject serialize(final JsonSerializationContext context) {
        final JsonObject obj = new JsonObject();
        obj.addProperty("javaPath", this.getFullPathNameJava());
        obj.addProperty("zsPath", this.getZsAliasPath());
        return obj;
    }
    
    @Override
    public String toString() {
        return "DumpClassBase: {" + this.fullPathNameJava + "}";
    }
}
