// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.gui;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import amerifrance.guideapi.network.PacketSyncEntry;
import amerifrance.guideapi.network.PacketHandler;
import java.util.Map;
import net.minecraft.client.gui.GuiButton;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import net.minecraft.client.gui.GuiScreen;
import java.awt.Color;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import amerifrance.guideapi.api.IPage;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import amerifrance.guideapi.button.ButtonSearch;
import amerifrance.guideapi.button.ButtonPrev;
import amerifrance.guideapi.button.ButtonNext;
import amerifrance.guideapi.button.ButtonBack;
import amerifrance.guideapi.wrapper.PageWrapper;
import java.util.List;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import net.minecraft.util.ResourceLocation;

public class GuiEntry extends GuiBase
{
    public ResourceLocation outlineTexture;
    public ResourceLocation pageTexture;
    public Book book;
    public CategoryAbstract category;
    public EntryAbstract entry;
    public List<PageWrapper> pageWrapperList;
    public ButtonBack buttonBack;
    public ButtonNext buttonNext;
    public ButtonPrev buttonPrev;
    public ButtonSearch buttonSearch;
    public int pageNumber;
    
    public GuiEntry(final Book book, final CategoryAbstract category, final EntryAbstract entry, final EntityPlayer player, final ItemStack bookStack) {
        super(player, bookStack);
        this.pageWrapperList = new ArrayList<PageWrapper>();
        this.book = book;
        this.category = category;
        this.entry = entry;
        this.pageTexture = book.getPageTexture();
        this.outlineTexture = book.getOutlineTexture();
        this.pageNumber = 0;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.entry.onInit(this.book, this.category, null, this.player, this.bookStack);
        this.field_146292_n.clear();
        this.pageWrapperList.clear();
        this.guiLeft = (this.field_146294_l - this.xSize) / 2;
        this.guiTop = (this.field_146295_m - this.ySize) / 2;
        this.field_146292_n.add(this.buttonBack = new ButtonBack(0, this.guiLeft + this.xSize / 6, this.guiTop, this));
        this.field_146292_n.add(this.buttonNext = new ButtonNext(1, this.guiLeft + 4 * this.xSize / 6, this.guiTop + 5 * this.ySize / 6, this));
        this.field_146292_n.add(this.buttonPrev = new ButtonPrev(2, this.guiLeft + this.xSize / 5, this.guiTop + 5 * this.ySize / 6, this));
        this.field_146292_n.add(this.buttonSearch = new ButtonSearch(3, this.guiLeft + this.xSize / 6 - 25, this.guiTop + 5, this));
        for (final IPage page : this.entry.pageList) {
            page.onInit(this.book, this.category, this.entry, this.player, this.bookStack, this);
            this.pageWrapperList.add(new PageWrapper(this, this.book, this.category, this.entry, page, this.guiLeft, this.guiTop, this.player, this.field_146289_q, this.bookStack));
        }
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float renderPartialTicks) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.pageTexture);
        this.func_73729_b(this.guiLeft, this.guiTop, 0, 0, this.xSize, this.ySize);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.outlineTexture);
        this.drawTexturedModalRectWithColor(this.guiLeft, this.guiTop, 0, 0, this.xSize, this.ySize, this.book.getColor());
        this.pageNumber = MathHelper.func_76125_a(this.pageNumber, 0, this.pageWrapperList.size() - 1);
        if (this.pageNumber < this.pageWrapperList.size() && this.pageWrapperList.get(this.pageNumber).canPlayerSee()) {
            this.pageWrapperList.get(this.pageNumber).draw(mouseX, mouseY, this);
            this.pageWrapperList.get(this.pageNumber).drawExtras(mouseX, mouseY, this);
        }
        this.func_73732_a(this.field_146289_q, String.format("%d/%d", this.pageNumber + 1, this.pageWrapperList.size()), this.guiLeft + this.xSize / 2, this.guiTop + 5 * this.ySize / 6, 0);
        this.drawCenteredStringWithShadow(this.field_146289_q, this.entry.getLocalizedName(), this.guiLeft + this.xSize / 2, this.guiTop - 10, Color.WHITE.getRGB());
        this.buttonPrev.field_146125_m = (this.pageNumber != 0);
        this.buttonNext.field_146125_m = (this.pageNumber != this.pageWrapperList.size() - 1 && !this.pageWrapperList.isEmpty());
        super.func_73863_a(mouseX, mouseY, renderPartialTicks);
    }
    
    public void func_73864_a(final int mouseX, final int mouseY, final int typeofClick) throws IOException {
        super.func_73864_a(mouseX, mouseY, typeofClick);
        for (final PageWrapper wrapper : this.pageWrapperList) {
            if (wrapper.isMouseOnWrapper(mouseX, mouseY) && wrapper.canPlayerSee()) {
                if (typeofClick == 0) {
                    this.pageWrapperList.get(this.pageNumber).page.onLeftClicked(this.book, this.category, this.entry, mouseX, mouseY, this.player, this);
                }
                if (typeofClick != 1) {
                    continue;
                }
                this.pageWrapperList.get(this.pageNumber).page.onRightClicked(this.book, this.category, this.entry, mouseX, mouseY, this.player, this);
            }
        }
        if (typeofClick == 1) {
            this.field_146297_k.func_147108_a((GuiScreen)new GuiCategory(this.book, this.category, this.player, this.bookStack, this.entry));
        }
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        final int movement = Mouse.getEventDWheel();
        if (movement < 0) {
            this.nextPage();
        }
        else if (movement > 0) {
            this.prevPage();
        }
    }
    
    @Override
    public void func_73869_a(final char typedChar, final int keyCode) {
        super.func_73869_a(typedChar, keyCode);
        if (keyCode == 14 || keyCode == this.field_146297_k.field_71474_y.field_74313_G.func_151463_i()) {
            this.field_146297_k.func_147108_a((GuiScreen)new GuiCategory(this.book, this.category, this.player, this.bookStack, this.entry));
        }
        if ((keyCode == 200 || keyCode == 205) && this.pageNumber + 1 < this.pageWrapperList.size()) {
            this.nextPage();
        }
        if ((keyCode == 208 || keyCode == 203) && this.pageNumber > 0) {
            this.prevPage();
        }
    }
    
    public void func_146284_a(final GuiButton button) {
        if (button.field_146127_k == 0) {
            this.field_146297_k.func_147108_a((GuiScreen)new GuiCategory(this.book, this.category, this.player, this.bookStack, this.entry));
        }
        else if (button.field_146127_k == 1 && this.pageNumber + 1 < this.pageWrapperList.size()) {
            this.nextPage();
        }
        else if (button.field_146127_k == 2 && this.pageNumber > 0) {
            this.prevPage();
        }
        else if (button.field_146127_k == 3) {
            this.field_146297_k.func_147108_a((GuiScreen)new GuiSearch(this.book, this.player, this.bookStack, this));
        }
    }
    
    @Override
    public void func_146281_b() {
        super.func_146281_b();
        ResourceLocation key = null;
        for (final Map.Entry<ResourceLocation, EntryAbstract> mapEntry : this.category.entries.entrySet()) {
            if (mapEntry.getValue().equals(this.entry)) {
                key = mapEntry.getKey();
            }
        }
        if (key != null) {
            PacketHandler.INSTANCE.sendToServer((IMessage)new PacketSyncEntry(this.book.getCategoryList().indexOf(this.category), key, this.pageNumber));
        }
    }
    
    public void nextPage() {
        if (this.pageNumber != this.pageWrapperList.size() - 1 && !this.pageWrapperList.isEmpty()) {
            ++this.pageNumber;
        }
    }
    
    public void prevPage() {
        if (this.pageNumber != 0) {
            --this.pageNumber;
        }
    }
}
