// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.banner;

import net.minecraftforge.common.util.EnumHelper;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import net.minecraft.item.ItemStack;

public class Banner
{
    public static void init() {
        final Class<?>[] paramClasses = { String.class, String.class, ItemStack.class };
        EnumHelper.addEnum((Class)CompatHelper.getBannerEnumClass(), "ANGEL", (Class[])paramClasses, new Object[] { "angel", "ang", XU2Entries.angelBlock.newStack() });
        EnumHelper.addEnum((Class)CompatHelper.getBannerEnumClass(), "XU_LAW", (Class[])paramClasses, new Object[] { "xu_law", "xulaw", XU2Entries.lawSword.newStack() });
    }
}
