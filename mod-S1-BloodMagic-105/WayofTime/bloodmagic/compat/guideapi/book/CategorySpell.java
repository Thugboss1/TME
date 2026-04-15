// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.guideapi.book;

import WayofTime.bloodmagic.util.Constants;
import java.util.LinkedHashMap;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class CategorySpell
{
    public static Map<ResourceLocation, EntryAbstract> buildCategory() {
        final Map<ResourceLocation, EntryAbstract> entries = new LinkedHashMap<ResourceLocation, EntryAbstract>();
        final String keyBase = Constants.Mod.DOMAIN + "spell_";
        return entries;
    }
}
