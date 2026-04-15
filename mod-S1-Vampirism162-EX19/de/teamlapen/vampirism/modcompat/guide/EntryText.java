// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.guide;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import net.minecraft.util.ResourceLocation;
import amerifrance.guideapi.api.IPage;
import java.util.List;
import amerifrance.guideapi.entry.EntryResourceLocation;

public class EntryText extends EntryResourceLocation
{
    public EntryText(final List<IPage> pageList, final String unlocEntryName) {
        this(pageList, unlocEntryName, true);
    }
    
    public EntryText(final List<IPage> pageList, final String unlocEntryName, final boolean unicode) {
        super((List)pageList, unlocEntryName, new ResourceLocation("vampirism", "textures/items/vampire_fang.png"), unicode);
    }
    
    @SideOnly(Side.CLIENT)
    public void drawExtras(final Book book, final CategoryAbstract category, final int entryX, final int entryY, final int entryWidth, final int entryHeight, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        super.drawExtras(book, category, entryX, entryY, entryWidth, entryHeight, mouseX, mouseY, guiBase, fontRendererObj);
    }
}
