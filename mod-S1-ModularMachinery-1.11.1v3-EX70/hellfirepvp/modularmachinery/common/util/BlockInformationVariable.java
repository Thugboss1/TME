// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util;

import com.google.gson.JsonArray;
import java.util.Iterator;
import com.google.gson.JsonObject;
import java.util.List;
import com.google.gson.JsonParseException;
import com.google.common.collect.Lists;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.google.gson.JsonDeserializer;
import java.util.HashMap;
import java.util.Map;

public class BlockInformationVariable
{
    private Map<String, BlockArray.BlockInformation> variables;
    
    public BlockInformationVariable() {
        this.variables = new HashMap<String, BlockArray.BlockInformation>();
    }
    
    public Map<String, BlockArray.BlockInformation> getDefinedVariables() {
        return this.variables;
    }
    
    public static class Deserializer implements JsonDeserializer<BlockInformationVariable>
    {
        public BlockInformationVariable deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
            final BlockInformationVariable var = new BlockInformationVariable();
            final JsonObject root = json.getAsJsonObject();
            for (final Map.Entry<String, JsonElement> entry : root.entrySet()) {
                final JsonElement variableElement = entry.getValue();
                if (variableElement.isJsonArray()) {
                    final List<BlockArray.IBlockStateDescriptor> descriptors = Lists.newArrayList();
                    final JsonArray elements = variableElement.getAsJsonArray();
                    for (int i = 0; i < elements.size(); ++i) {
                        final JsonElement p = elements.get(i);
                        if (!p.isJsonPrimitive() || !p.getAsJsonPrimitive().isString()) {
                            throw new JsonParseException("Elements of a variable have to be Blockstate descriptions! You cannot nest variables!");
                        }
                        descriptors.add(BlockArray.BlockInformation.getDescriptor(p.getAsString()));
                    }
                    var.variables.put(entry.getKey(), new BlockArray.BlockInformation(descriptors));
                }
                else {
                    if (!variableElement.isJsonPrimitive() || !variableElement.getAsJsonPrimitive().isString()) {
                        throw new JsonParseException("Variable '" + entry.getKey() + "' has as its value neither an array of BlockState definitions nor a single BlockState as String!");
                    }
                    var.variables.put(entry.getKey(), new BlockArray.BlockInformation(Lists.newArrayList((Object[])new BlockArray.IBlockStateDescriptor[] { BlockArray.BlockInformation.getDescriptor(variableElement.getAsString()) })));
                }
            }
            return var;
        }
    }
}
