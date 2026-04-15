// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json;

import com.google.gson.JsonParseException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import java.lang.reflect.Type;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import com.google.gson.JsonElement;
import net.minecraft.util.ResourceLocation;
import alexiil.mc.mod.load.baked.BakedConfigurable;

public abstract class JsonConfigurable<C extends JsonConfigurable<C, B>, B extends BakedConfigurable>
{
    public transient ResourceLocation resourceLocation;
    private transient String rawText;
    
    public void setLocation(final ResourceLocation location) {
        if (this.resourceLocation == null) {
            this.resourceLocation = location;
        }
    }
    
    public final void setSource(final String src) {
        if (this.rawText == null) {
            this.rawText = src;
        }
    }
    
    public final void setSource(final JsonElement json) {
        if (this.rawText == null) {
            this.rawText = ConfigManager.GSON_DEFAULT.toJson(json);
        }
    }
    
    public String getRawText() {
        return this.rawText;
    }
    
    public final B bake(final FunctionContext context) throws InvalidExpressionException {
        if (this.resourceLocation == null) {
            throw new NullPointerException("resourcelocation");
        }
        if (this.rawText == null) {
            throw new NullPointerException("src in " + this.resourceLocation);
        }
        try {
            final B b = this.actuallyBake(context);
            b.setOrigin(this.resourceLocation, this.rawText);
            return b;
        }
        catch (final InvalidExpressionException iee) {
            throw new InvalidSourceException(this.resourceLocation, this.rawText, iee);
        }
    }
    
    protected abstract B actuallyBake(final FunctionContext p0) throws InvalidExpressionException;
    
    protected static <O> O deserialiseObject(final JsonObject obj, final String memeber, final JsonDeserializationContext ctx, final Class<O> clazz) {
        if (obj.has(memeber)) {
            return (O)ctx.deserialize(obj.get(memeber), (Type)clazz);
        }
        return null;
    }
    
    protected static String consolidateFunction(final JsonObject obj, final String memeber, final JsonDeserializationContext ctx, final String parent, final String defaultF) {
        return consolidateFunction(deserialiseObject(obj, memeber, ctx, String.class), parent, defaultF);
    }
    
    protected static String consolidateFunction(final String in, final String parent, final String defaultF) {
        if (in == null) {
            if (parent == null) {
                return defaultF;
            }
            return parent;
        }
        else {
            if (parent == null) {
                return in;
            }
            return in.replaceAll("super", "(" + parent + ")");
        }
    }
    
    protected static <O> O overrideObject(final JsonObject obj, final String memeber, final JsonDeserializationContext ctx, final Class<O> clazz, final O parent, final O defaultO) {
        final O in = deserialiseObject(obj, memeber, ctx, clazz);
        if (in != null) {
            return in;
        }
        if (parent != null) {
            return parent;
        }
        return defaultO;
    }
    
    protected static JsonVariable[] overrideVariables(final JsonObject obj, final String memeber, final JsonDeserializationContext ctx, final JsonVariable[] parent) {
        final JsonVariable[] in = deserialiseObject(obj, memeber, ctx, JsonVariable[].class);
        if (in == null) {
            return (parent == null) ? new JsonVariable[0] : parent;
        }
        if (parent == null) {
            return in;
        }
        final List<JsonVariable> vars = new ArrayList<JsonVariable>(in.length + parent.length);
        Collections.addAll(vars, in);
        for (final JsonVariable vParent : parent) {
            boolean found = false;
            for (final JsonVariable vChild : vars) {
                if (vChild.name.equalsIgnoreCase(vParent.name)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                vars.add(vParent);
            }
        }
        return vars.toArray(new JsonVariable[vars.size()]);
    }
    
    protected static void ensureExists(final Object obj, final String name) throws InvalidExpressionException {
        if (obj == null) {
            throw new InvalidExpressionException("Missing element '" + name + "'");
        }
    }
    
    protected static <O> O[] consolidateArray(final O[] first, final O[] last) {
        if (first == null || first.length == 0) {
            return (last != null) ? last : first;
        }
        if (last == null || last.length == 0) {
            return first;
        }
        final O[] array = Arrays.copyOf(first, first.length + last.length);
        System.arraycopy(last, 0, array, first.length, last.length);
        return array;
    }
    
    protected static Area consolidateArea(final JsonObject obj, final String member, final JsonDeserializationContext ctx, final Area parent) {
        if (!obj.has(member)) {
            return parent;
        }
        final JsonElement memberJson = obj.get(member);
        Area in;
        try {
            in = (Area)ctx.deserialize(memberJson, (Type)Area.class);
            if (in == null) {
                return parent;
            }
        }
        catch (final JsonParseException e) {
            throw new JsonParseException("Failed to read '" + member + " json as an area\n" + memberJson, (Throwable)e);
        }
        if (parent == null) {
            return in;
        }
        final String x = consolidateFunction(in.x, parent.x, "");
        final String y = consolidateFunction(in.y, parent.y, "");
        final String width = consolidateFunction(in.width, parent.width, "");
        final String height = consolidateFunction(in.height, parent.height, "");
        final Area a = new Area(x, y, width, height);
        return a;
    }
}
