// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.guide.client;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.gui.GuiEntry;

public class GuiLinkedEntry extends GuiEntry
{
    private final EntryAbstract from;
    private final int fromPage;
    
    public GuiLinkedEntry(final Book book, final CategoryAbstract category, final EntryAbstract entry, final EntityPlayer player, final ItemStack bookStack, final EntryAbstract from, final int fromPage) {
        super(book, category, entry, player, bookStack);
        this.from = from;
        this.fromPage = fromPage;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_146284_a(final GuiButton button) {
        if (button.field_146127_k == 0) {
            final GuiEntry e = new GuiEntry(this.book, this.category, this.from, this.player, this.bookStack);
            e.pageNumber = this.fromPage;
            Minecraft.func_71410_x().func_147108_a((GuiScreen)e);
        }
        else {
            super.func_146284_a(button);
        }
    }
}
