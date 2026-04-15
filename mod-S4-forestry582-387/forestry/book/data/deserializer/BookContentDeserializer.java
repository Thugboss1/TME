// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data.deserializer;

import com.google.gson.JsonParseException;
import com.google.gson.JsonObject;
import forestry.book.data.content.TextContent;
import forestry.book.BookLoader;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.book.BookContent;
import com.google.gson.JsonDeserializer;

@SideOnly(Side.CLIENT)
public class BookContentDeserializer implements JsonDeserializer<BookContent>
{
    public BookContent deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) {
        final JsonObject object = json.getAsJsonObject();
        final String type = JsonUtils.func_151219_a(object, "type", "text");
        final Class<? extends BookContent> typeClass = BookLoader.INSTANCE.getContentType(type);
        final BookContent content = (BookContent)context.deserialize((JsonElement)object, (Type)((typeClass == null) ? TextContent.class : typeClass));
        content.type = type;
        if (content.getDataClass() != null) {
            content.data = (D)context.deserialize((JsonElement)object, (Type)content.getDataClass());
        }
        content.onDeserialization();
        return content;
    }
}
