// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data.deserializer;

import com.google.gson.JsonParseException;
import com.google.gson.JsonObject;
import forestry.core.utils.JsonUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.book.BookCategory;
import com.google.gson.JsonDeserializer;

@SideOnly(Side.CLIENT)
public class BookCategoryDeserializer implements JsonDeserializer<BookCategory>
{
    public BookCategory deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) {
        final JsonObject object = json.getAsJsonObject();
        final String name = JsonUtils.func_151200_h(object, "name");
        final ItemStack stack = JsonUtil.deserializeItemStack(JsonUtils.func_152754_s(object, "icon"), ItemStack.field_190927_a);
        final BookCategory category = new BookCategory(name);
        category.setStack(stack);
        return category;
    }
}
