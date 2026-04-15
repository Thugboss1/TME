// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei.util;

import thaumcraft.api.research.ResearchEntry;
import thaumcraft.api.research.ResearchCategories;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.TextFormatting;
import java.util.ArrayList;
import java.util.List;

public class ResearchUtils
{
    public static List<String> generateMissingResearchList(final String... research) {
        final List<String> list = new ArrayList<String>();
        list.add(TextFormatting.GOLD + "Missing research:");
        for (final String string : research) {
            for (final String s : string.split("&&")) {
                if (!ThaumcraftCapabilities.knowsResearch((EntityPlayer)Minecraft.func_71410_x().field_71439_g, new String[] { s })) {
                    final ResearchEntry entry = ResearchCategories.getResearch(s.contains("@") ? s.split("@")[0] : s);
                    if (entry != null) {
                        list.add("- " + TextFormatting.RED + entry.getLocalizedName());
                    }
                    else {
                        list.add("- " + TextFormatting.RED + s);
                    }
                }
            }
        }
        return list;
    }
}
