// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.actions;

import java.io.InputStream;
import net.minecraft.util.text.translation.LanguageMap;
import java.io.ByteArrayInputStream;
import crafttweaker.api.item.IItemStack;
import java.nio.charset.Charset;
import crafttweaker.IAction;

public class ActionSetStackTranslation implements IAction
{
    private static final Charset UTF8;
    private final IItemStack stack;
    private final String key;
    private final String newValue;
    
    public ActionSetStackTranslation(final IItemStack stack, final String key, final String value) {
        this.stack = stack;
        this.key = key;
        this.newValue = value;
    }
    
    private static void set(final IItemStack stack, final String key, String value) {
        if (value.contains("\\\"")) {
            value = value.replace("\\\"", "\"");
        }
        LanguageMap.inject((InputStream)new ByteArrayInputStream((key + "=" + value).getBytes(ActionSetStackTranslation.UTF8)));
    }
    
    @Override
    public void apply() {
        set(this.stack, this.key, this.newValue);
    }
    
    @Override
    public String describe() {
        return "Translating " + this.key + " to " + this.newValue;
    }
    
    static {
        UTF8 = Charset.forName("utf-8");
    }
}
