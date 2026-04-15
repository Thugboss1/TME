// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.guide.pages;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import de.teamlapen.vampirism.modcompat.guide.client.GuiLinkedEntry;
import net.minecraftforge.common.ForgeHooks;
import java.net.URI;
import amerifrance.guideapi.api.util.GuiHelper;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.modcompat.guide.GuideBook;
import java.util.Iterator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.gui.GuiEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import com.google.common.collect.Lists;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import amerifrance.guideapi.api.IPage;

public class PageHolderWithLinks implements IPage
{
    private final IPage page;
    private final List<ResourceLocation> lateLinks;
    private final List<Link> links;
    private long lastLinkClick;
    
    public PageHolderWithLinks(final IPage page) {
        this.lateLinks = Lists.newArrayList();
        this.links = Lists.newArrayList();
        this.lastLinkClick = 0L;
        this.page = page;
    }
    
    public PageHolderWithLinks addLink(final EntryAbstract entry) {
        this.links.add(new EntryLink(entry));
        return this;
    }
    
    public PageHolderWithLinks addLink(final ResourceLocation entry) {
        this.lateLinks.add(entry);
        return this;
    }
    
    public PageHolderWithLinks addLink(final URLLink link) {
        this.links.add(link);
        return this;
    }
    
    public PageHolderWithLinks addLink(final String resourceLocation) {
        this.addLink(new ResourceLocation(resourceLocation));
        return this;
    }
    
    public boolean canSee(final Book book, final CategoryAbstract category, final EntryAbstract entry, final EntityPlayer player, final ItemStack bookStack, final GuiEntry guiEntry) {
        return this.page.canSee(book, category, entry, player, bookStack, guiEntry);
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        this.page.draw(book, category, entry, guiLeft, guiTop, mouseX, mouseY, guiBase, fontRendererObj);
    }
    
    @SideOnly(Side.CLIENT)
    public void drawExtras(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        final int ll = guiLeft + guiBase.xSize - 5;
        int y = guiTop + 10;
        for (final Link l : this.links) {
            fontRendererObj.func_175063_a(l.getDisplayName(), (float)ll, (float)y, 16777215);
            if (l.width == 0) {
                l.width = fontRendererObj.func_78256_a(l.getDisplayName());
            }
            y += 20;
        }
        this.page.drawExtras(book, category, entry, guiLeft, guiTop, mouseX, mouseY, guiBase, fontRendererObj);
    }
    
    @SideOnly(Side.CLIENT)
    public void onInit(final Book book, final CategoryAbstract category, final EntryAbstract entry, final EntityPlayer player, final ItemStack bookStack, final GuiEntry guiEntry) {
        while (this.lateLinks.size() > 0) {
            final ResourceLocation s = this.lateLinks.remove(0);
            final EntryAbstract e = GuideBook.getLinkedEntry(s);
            if (e == null) {
                VampirismMod.log.w("GuideBook", "Failed to find linked entry %s", s);
            }
            else {
                this.addLink(e);
            }
        }
        this.page.onInit(book, category, entry, player, bookStack, guiEntry);
    }
    
    @SideOnly(Side.CLIENT)
    public void onLeftClicked(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int mouseX, final int mouseY, final EntityPlayer player, final GuiEntry guiEntry) {
        if (mouseX > guiEntry.guiLeft + guiEntry.xSize) {
            final long lastClock = System.currentTimeMillis() / 4L;
            if (lastClock != this.lastLinkClick) {
                this.lastLinkClick = lastClock;
                for (int i = 0; i < this.links.size(); ++i) {
                    if (GuiHelper.isMouseBetween(mouseX, mouseY, guiEntry.guiLeft + guiEntry.xSize, guiEntry.guiTop + 10 + 20 * i, this.links.get(i).width, 20)) {
                        this.links.get(i).onClicked(book, category, entry, player, guiEntry.bookStack, guiEntry.pageNumber);
                        return;
                    }
                }
            }
        }
        this.page.onLeftClicked(book, category, entry, mouseX, mouseY, player, guiEntry);
    }
    
    @SideOnly(Side.CLIENT)
    public void onRightClicked(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int mouseX, final int mouseY, final EntityPlayer player, final GuiEntry guiEntry) {
        this.page.onRightClicked(book, category, entry, mouseX, mouseY, player, guiEntry);
    }
    
    private abstract static class Link
    {
        public int width;
        
        public abstract String getDisplayName();
        
        @SideOnly(Side.CLIENT)
        public abstract void onClicked(final Book p0, final CategoryAbstract p1, final EntryAbstract p2, final EntityPlayer p3, final ItemStack p4, final int p5);
    }
    
    public static class URLLink extends Link
    {
        private final String name;
        private final URI link;
        
        public URLLink(final String name, final URI link) {
            this.name = name;
            this.link = link;
        }
        
        @Override
        public String getDisplayName() {
            return this.name;
        }
        
        @Override
        public void onClicked(final Book book, final CategoryAbstract category, final EntryAbstract entry, final EntityPlayer player, final ItemStack bookStack, final int page) {
            try {
                final Class<?> oclass = Class.forName("java.awt.Desktop");
                final Object object = oclass.getMethod("getDesktop", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
                oclass.getMethod("browse", URI.class).invoke(object, this.link);
            }
            catch (final Throwable throwable1) {
                final Throwable throwable2 = throwable1.getCause();
                VampirismMod.log.e("GuideBook", throwable2, "Couldn't open link: {%s}", this.link);
                player.func_145747_a(ForgeHooks.newChatWithLinks("Couldn't open link: " + this.link.toString()));
            }
        }
    }
    
    private class EntryLink extends Link
    {
        private final EntryAbstract linkedEntry;
        
        private EntryLink(final EntryAbstract entry) {
            this.linkedEntry = entry;
        }
        
        @Override
        public String getDisplayName() {
            return this.linkedEntry.getLocalizedName();
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void onClicked(final Book book, final CategoryAbstract category, final EntryAbstract entry, final EntityPlayer player, final ItemStack bookStack, final int page) {
            this.openLinkedEntry(book, category, this.linkedEntry, player, bookStack, entry, page);
        }
        
        @SideOnly(Side.CLIENT)
        private void openLinkedEntry(final Book book, final CategoryAbstract category, final EntryAbstract entry, final EntityPlayer player, final ItemStack bookStack, final EntryAbstract from, final int fromPage) {
            final GuiScreen screen = (GuiScreen)new GuiLinkedEntry(book, category, entry, player, bookStack, from, fromPage);
            Minecraft.func_71410_x().func_147108_a(screen);
        }
    }
}
