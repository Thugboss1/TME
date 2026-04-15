// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.lexicon;

import net.minecraft.util.text.TextFormatting;

public class KnowledgeType
{
    public final String id;
    public final TextFormatting color;
    public final boolean autoUnlock;
    
    public KnowledgeType(final String id, final TextFormatting color, final boolean autoUnlock) {
        this.id = id;
        this.color = color;
        this.autoUnlock = autoUnlock;
    }
    
    public String getUnlocalizedName() {
        return "botania.knowledge." + this.id;
    }
}
