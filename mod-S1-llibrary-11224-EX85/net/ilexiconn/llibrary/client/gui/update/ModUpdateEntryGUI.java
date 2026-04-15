// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.update;

import net.minecraft.util.text.TextComponentString;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.client.gui.GuiUtilRenderComponents;
import net.minecraftforge.common.ForgeHooks;
import java.util.ArrayList;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.text.ITextComponent;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.client.GuiScrollingList;

@SideOnly(Side.CLIENT)
public class ModUpdateEntryGUI extends GuiScrollingList
{
    private ModUpdateGUI parent;
    private List<ITextComponent> textList;
    
    public ModUpdateEntryGUI(final ModUpdateGUI parent, final int width, final List<String> textList) {
        super(parent.field_146297_k, width, parent.field_146295_m, 32, parent.field_146295_m - 55, parent.getModList().getWidth() + 20, 60, parent.field_146294_l, parent.field_146295_m);
        this.textList = null;
        this.parent = parent;
        this.textList = this.resizeContent(textList);
        this.setHeaderInfo(true, this.getHeaderHeight());
    }
    
    protected int getSize() {
        return 0;
    }
    
    protected void elementClicked(final int index, final boolean doubleClick) {
    }
    
    protected boolean isSelected(final int index) {
        return false;
    }
    
    protected void drawBackground() {
    }
    
    protected void drawSlot(final int slotIdx, final int entryRight, final int slotTop, final int slotBuffer, final Tessellator tessellator) {
    }
    
    private List<ITextComponent> resizeContent(final List<String> textList) {
        final List<ITextComponent> list = new ArrayList<ITextComponent>();
        for (final String text : textList) {
            if (text == null) {
                list.add(null);
            }
            else {
                final ITextComponent chat = ForgeHooks.newChatWithLinks(text, false);
                list.addAll(GuiUtilRenderComponents.func_178908_a(chat, this.listWidth - 8, this.parent.field_146297_k.field_71466_p, false, true));
            }
        }
        return list;
    }
    
    private int getHeaderHeight() {
        int height = this.textList.size() * 10;
        if (height < this.bottom - this.top - 8) {
            height = this.bottom - this.top - 8;
        }
        return height;
    }
    
    protected void drawHeader(final int entryRight, final int relativeY, final Tessellator tess) {
        int top = relativeY;
        for (final ITextComponent text : this.textList) {
            if (text != null) {
                GlStateManager.func_179147_l();
                this.parent.field_146297_k.field_71466_p.func_175063_a(text.func_150254_d(), (float)(this.left + 4), (float)top, 16777215);
                GlStateManager.func_179118_c();
                GlStateManager.func_179084_k();
            }
            top += 10;
        }
    }
    
    protected void clickHeader(final int x, final int y) {
        if (y <= 0) {
            return;
        }
        final int lineIdx = y / 10;
        if (lineIdx >= this.textList.size()) {
            return;
        }
        final ITextComponent text = this.textList.get(lineIdx);
        if (text != null) {
            int k = -4;
            for (final ITextComponent part : text) {
                if (!(part instanceof TextComponentString)) {
                    continue;
                }
                k += this.parent.field_146297_k.field_71466_p.func_78256_a(((TextComponentString)part).func_150265_g());
                if (k >= x) {
                    this.parent.func_175276_a(part);
                    break;
                }
            }
        }
    }
}
