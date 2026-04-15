// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.init;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.bookAPI.fancy.pages.ManualTextPage;
import com.zeitheron.hammercore.bookAPI.fancy.ManualPage;
import com.zeitheron.hammercore.bookAPI.fancy.ManualEntry;
import com.zeitheron.hammercore.bookAPI.fancy.ManualCategories;
import net.minecraft.util.ResourceLocation;

public class ManualHC
{
    public static void register() {
        ManualCategories.registerCategory("hammercore", new ResourceLocation("hammercore", "textures/hammer.png"));
        new ManualEntry("hammercore", "hammercore", 0, 0, new ResourceLocation("hammercore", "textures/hammer.png")).setPages(new ManualTextPage("hc.manual_desc.hammercore")).setShape(ManualEntry.EnumEntryShape.ROUND).registerEntry();
        if (ItemsHC.WRENCH != null) {
            new ManualEntry("wrench", "hammercore", 0, 2, new ItemStack((Item)ItemsHC.WRENCH)).setPages(new ManualTextPage("hc.manual_desc.wrench")).setShape(ManualEntry.EnumEntryShape.ROUND).registerEntry();
        }
    }
}
