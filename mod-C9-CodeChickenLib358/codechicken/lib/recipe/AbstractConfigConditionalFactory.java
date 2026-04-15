// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.recipe;

import codechicken.lib.configuration.ConfigTag;
import codechicken.lib.configuration.IConfigTag;
import net.minecraft.util.JsonUtils;
import java.util.function.BooleanSupplier;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import codechicken.lib.configuration.ConfigFile;
import net.minecraftforge.common.crafting.IConditionFactory;

public abstract class AbstractConfigConditionalFactory implements IConditionFactory
{
    private ConfigFile config;
    
    protected AbstractConfigConditionalFactory(final ConfigFile config) {
        this.config = config;
    }
    
    public BooleanSupplier parse(final JsonContext context, final JsonObject json) {
        String tag = JsonUtils.func_151200_h(json, "tag");
        final boolean flip = tag.startsWith("!");
        if (flip) {
            tag = tag.substring(1);
        }
        String[] parts;
        if (tag.contains(".")) {
            parts = tag.split("\\.");
        }
        else {
            parts = new String[] { tag };
        }
        ConfigTag t = this.config;
        for (final String p : parts) {
            if (!t.hasTag(p)) {
                throw new RuntimeException("Tag: " + tag + " does not exist in the specified config.");
            }
            t = t.getTagIfPresent(p);
        }
        if (t.getType() != IConfigTag.TagType.BOOLEAN) {
            throw new RuntimeException("Unable to use non boolean tag as conditional.");
        }
        final boolean value = t.getBoolean();
        return () -> flip != value;
    }
}
