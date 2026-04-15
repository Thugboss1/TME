// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.stats;

import java.util.function.Function;
import net.minecraftforge.advancements.critereon.ItemPredicates;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonObject;
import appeng.items.parts.ItemPart;
import net.minecraft.item.ItemStack;
import appeng.items.parts.PartType;
import net.minecraft.advancements.critereon.ItemPredicate;

public class PartItemPredicate extends ItemPredicate
{
    private final PartType partType;
    
    public PartItemPredicate(final String partName) {
        this.partType = PartType.valueOf(partName.toUpperCase());
    }
    
    public boolean func_192493_a(final ItemStack item) {
        return ItemPart.instance != null && item.func_77973_b() == ItemPart.instance && ItemPart.instance.getTypeByStack(item) == this.partType;
    }
    
    public static ItemPredicate deserialize(final JsonObject jsonobject) {
        if (jsonobject.has("part")) {
            return new PartItemPredicate(JsonUtils.func_151200_h(jsonobject, "part"));
        }
        return ItemPredicate.field_192495_a;
    }
    
    public static void register() {
        ItemPredicates.register(new ResourceLocation("appliedenergistics2", "part"), (Function)PartItemPredicate::deserialize);
    }
}
