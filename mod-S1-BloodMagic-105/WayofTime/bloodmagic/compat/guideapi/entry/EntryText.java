// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.guideapi.entry;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collections;
import amerifrance.guideapi.api.util.GuiHelper;
import net.minecraft.client.Minecraft;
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
    public EntryText(final List<IPage> pageList, final String unlocEntryName, final boolean unicode) {
        super((List)pageList, unlocEntryName, new ResourceLocation("bloodmagicguide", "textures/gui/bullet_point.png"), unicode);
    }
    
    public EntryText(final List<IPage> pageList, final String unlocEntryName) {
        this(pageList, unlocEntryName, false);
    }
    
    @SideOnly(Side.CLIENT)
    public void drawExtras(final Book book, final CategoryAbstract category, final int entryX, final int entryY, final int entryWidth, final int entryHeight, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.image);
        GuiHelper.drawSizedIconWithoutColor(entryX + 4, entryY + 2, 8, 8, 1.0f);
        final boolean startFlag = fontRendererObj.func_82883_a();
        fontRendererObj.func_78264_a(false);
        final int strWidth = fontRendererObj.func_78256_a(this.getLocalizedName());
        boolean cutString = false;
        if (strWidth > guiBase.xSize - 80 && strWidth > fontRendererObj.func_78256_a("...")) {
            cutString = true;
        }
        if (GuiHelper.isMouseBetween(mouseX, mouseY, entryX, entryY, entryWidth, entryHeight) && cutString) {
            guiBase.func_146283_a((List)Collections.singletonList(this.getLocalizedName()), entryX, entryY + 12);
            fontRendererObj.func_78264_a(this.unicode);
        }
        fontRendererObj.func_78264_a(startFlag);
    }
}
