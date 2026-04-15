// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.page;

import amerifrance.guideapi.GuideMod;
import amerifrance.guideapi.gui.GuiEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import net.minecraft.util.SoundEvent;
import amerifrance.guideapi.api.IPage;
import amerifrance.guideapi.api.impl.Page;

public class PageSound extends Page
{
    public IPage pageToEmulate;
    public SoundEvent sound;
    
    public PageSound(final IPage pageToEmulate, final SoundEvent sound) {
        this.pageToEmulate = pageToEmulate;
        this.sound = sound;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        this.pageToEmulate.draw(book, category, entry, guiLeft, guiTop, mouseX, mouseY, guiBase, fontRendererObj);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawExtras(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        this.pageToEmulate.drawExtras(book, category, entry, guiLeft, guiTop, mouseX, mouseY, guiBase, fontRendererObj);
    }
    
    @Override
    public boolean canSee(final Book book, final CategoryAbstract category, final EntryAbstract entry, final EntityPlayer player, final ItemStack bookStack, final GuiEntry guiEntry) {
        return this.pageToEmulate.canSee(book, category, entry, player, bookStack, guiEntry);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onLeftClicked(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int mouseX, final int mouseY, final EntityPlayer player, final GuiEntry guiEntry) {
        GuideMod.PROXY.playSound(this.sound);
        this.pageToEmulate.onLeftClicked(book, category, entry, mouseX, mouseY, player, guiEntry);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRightClicked(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int mouseX, final int mouseY, final EntityPlayer player, final GuiEntry guiEntry) {
        this.pageToEmulate.onRightClicked(book, category, entry, mouseX, mouseY, player, guiEntry);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PageSound)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final PageSound pageSound = (PageSound)o;
        if (this.pageToEmulate != null) {
            if (this.pageToEmulate.equals(pageSound.pageToEmulate)) {
                return (this.sound != null) ? this.sound.equals(pageSound.sound) : (pageSound.sound == null);
            }
        }
        else if (pageSound.pageToEmulate == null) {
            return (this.sound != null) ? this.sound.equals(pageSound.sound) : (pageSound.sound == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.pageToEmulate != null) ? this.pageToEmulate.hashCode() : 0;
        result = 31 * result + ((this.sound != null) ? this.sound.hashCode() : 0);
        return result;
    }
}
