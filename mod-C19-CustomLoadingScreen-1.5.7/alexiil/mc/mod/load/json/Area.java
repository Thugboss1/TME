// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json;

import com.google.gson.JsonObject;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonParseException;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.baked.render.BakedArea;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import com.google.gson.JsonDeserializer;

public class Area
{
    public static final JsonDeserializer<Area> DESERIALISER;
    public final String x;
    public final String y;
    public final String width;
    public final String height;
    
    public Area(final double x, final double y, final double width, final double height) {
        this.x = Double.toString(x);
        this.y = Double.toString(y);
        this.width = Double.toString(width);
        this.height = Double.toString(height);
    }
    
    public Area(final String x, final String y, final String width, final String height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    @Override
    public String toString() {
        return "Area [x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + "]";
    }
    
    public BakedArea bake(final FunctionContext context) throws InvalidExpressionException {
        if (this.width == null) {
            throw new InvalidExpressionException("Missing 'width'!");
        }
        if (this.height == null) {
            throw new InvalidExpressionException("Missing 'height'!");
        }
        return new BakedArea((this.x == null) ? "0" : this.x, (this.y == null) ? "0" : this.y, this.width, this.height, context);
    }
    
    private static Area deserialise(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
        if (!json.isJsonObject()) {
            throw new JsonParseException("Expected an object, but got " + json);
        }
        final JsonObject obj = json.getAsJsonObject();
        final String x = JsonUtils.func_151219_a(obj, "x", (String)null);
        final String y = JsonUtils.func_151219_a(obj, "y", (String)null);
        final String width = JsonUtils.func_151219_a(obj, "width", (String)null);
        final String height = JsonUtils.func_151219_a(obj, "height", (String)null);
        return new Area(x, y, width, height);
    }
    
    static {
        DESERIALISER = Area::deserialise;
    }
}
