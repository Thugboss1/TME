// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.gui;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import amerifrance.guideapi.network.PacketSyncHome;
import amerifrance.guideapi.network.PacketHandler;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import java.awt.Color;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import amerifrance.guideapi.button.ButtonSearch;
import amerifrance.guideapi.button.ButtonPrev;
import amerifrance.guideapi.button.ButtonNext;
import amerifrance.guideapi.wrapper.CategoryWrapper;
import com.google.common.collect.HashMultimap;
import amerifrance.guideapi.api.impl.Book;
import net.minecraft.util.ResourceLocation;

public class GuiHome extends GuiBase
{
    public ResourceLocation outlineTexture;
    public ResourceLocation pageTexture;
    public Book book;
    public HashMultimap<Integer, CategoryWrapper> categoryWrapperMap;
    public ButtonNext buttonNext;
    public ButtonPrev buttonPrev;
    public ButtonSearch buttonSearch;
    public int categoryPage;
    
    public GuiHome(final Book book, final EntityPlayer player, final ItemStack bookStack) {
        super(player, bookStack);
        this.categoryWrapperMap = (HashMultimap<Integer, CategoryWrapper>)HashMultimap.create();
        this.book = book;
        this.pageTexture = book.getPageTexture();
        this.outlineTexture = book.getOutlineTexture();
        this.categoryPage = 0;
    }
    
    public void func_73866_w_() {
        this.field_146292_n.clear();
        this.categoryWrapperMap.clear();
        this.guiLeft = (this.field_146294_l - this.xSize) / 2;
        this.guiTop = (this.field_146295_m - this.ySize) / 2;
        this.func_189646_b((GuiButton)(this.buttonNext = new ButtonNext(0, this.guiLeft + 4 * this.xSize / 6, this.guiTop + 5 * this.ySize / 6, this)));
        this.func_189646_b((GuiButton)(this.buttonPrev = new ButtonPrev(1, this.guiLeft + this.xSize / 5, this.guiTop + 5 * this.ySize / 6, this)));
        this.func_189646_b((GuiButton)(this.buttonSearch = new ButtonSearch(2, this.guiLeft + this.xSize / 6 - 25, this.guiTop + 5, this)));
        int cX = this.guiLeft + 45;
        int cY = this.guiTop + 40;
        int drawLoc = 0;
        int i = 0;
        int pageNumber = 0;
        for (final CategoryAbstract category : this.book.getCategoryList()) {
            if (category.entries.isEmpty()) {
                continue;
            }
            category.onInit(this.book, this, this.player, this.bookStack);
            switch (drawLoc) {
                case 0: {
                    this.categoryWrapperMap.put((Object)pageNumber, (Object)new CategoryWrapper(this.book, category, cX, cY, 23, 23, this.player, this.field_146289_q, this.field_146296_j, false, this.bookStack));
                    cX += 27;
                    drawLoc = 1;
                    break;
                }
                case 1: {
                    this.categoryWrapperMap.put((Object)pageNumber, (Object)new CategoryWrapper(this.book, category, cX, cY, 23, 23, this.player, this.field_146289_q, this.field_146296_j, false, this.bookStack));
                    cX += 27;
                    drawLoc = 2;
                    break;
                }
                case 2: {
                    this.categoryWrapperMap.put((Object)pageNumber, (Object)new CategoryWrapper(this.book, category, cX, cY, 23, 23, this.player, this.field_146289_q, this.field_146296_j, false, this.bookStack));
                    cX += 27;
                    drawLoc = 3;
                    break;
                }
                case 3: {
                    this.categoryWrapperMap.put((Object)pageNumber, (Object)new CategoryWrapper(this.book, category, cX, cY, 23, 23, this.player, this.field_146289_q, this.field_146296_j, false, this.bookStack));
                    drawLoc = 0;
                    cX = this.guiLeft + 45;
                    cY += 30;
                    break;
                }
            }
            if (++i < 16) {
                continue;
            }
            i = 0;
            cX = this.guiLeft + 45;
            cY = this.guiTop + 40;
            ++pageNumber;
        }
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float renderPartialTicks) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.pageTexture);
        this.func_73729_b(this.guiLeft, this.guiTop, 0, 0, this.xSize, this.ySize);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.outlineTexture);
        this.drawTexturedModalRectWithColor(this.guiLeft, this.guiTop, 0, 0, this.xSize, this.ySize, this.book.getColor());
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a(this.book.getHeader(), new Object[0]).replace("\\n", "\n").replace("&", "§"), this.guiLeft + this.xSize / 2 + 1, this.guiTop + 15, 0);
        this.categoryPage = MathHelper.func_76125_a(this.categoryPage, 0, this.categoryWrapperMap.size() - 1);
        for (final CategoryWrapper wrapper : this.categoryWrapperMap.get((Object)this.categoryPage)) {
            if (wrapper.canPlayerSee()) {
                wrapper.draw(mouseX, mouseY, this);
            }
        }
        for (final CategoryWrapper wrapper : this.categoryWrapperMap.get((Object)this.categoryPage)) {
            if (wrapper.canPlayerSee()) {
                wrapper.drawExtras(mouseX, mouseY, this);
            }
        }
        this.func_73732_a(this.field_146289_q, String.format("%d/%d", this.categoryPage + 1, this.categoryWrapperMap.asMap().size()), this.guiLeft + this.xSize / 2, this.guiTop + 5 * this.ySize / 6, 0);
        this.drawCenteredStringWithShadow(this.field_146289_q, I18n.func_135052_a(this.book.getTitle(), new Object[0]), this.guiLeft + this.xSize / 2, this.guiTop - 10, Color.WHITE.getRGB());
        this.buttonPrev.field_146125_m = (this.categoryPage != 0);
        this.buttonNext.field_146125_m = (this.categoryPage != this.categoryWrapperMap.asMap().size() - 1 && !this.categoryWrapperMap.asMap().isEmpty());
        for (final GuiButton button : this.field_146292_n) {
            button.func_191745_a(this.field_146297_k, mouseX, mouseY, renderPartialTicks);
        }
    }
    
    public void func_73864_a(final int mouseX, final int mouseY, final int typeofClick) throws IOException {
        super.func_73864_a(mouseX, mouseY, typeofClick);
        for (final CategoryWrapper wrapper : this.categoryWrapperMap.get((Object)this.categoryPage)) {
            if (wrapper.isMouseOnWrapper(mouseX, mouseY) && wrapper.canPlayerSee()) {
                if (typeofClick == 0) {
                    wrapper.category.onLeftClicked(this.book, mouseX, mouseY, this.player, this.bookStack);
                }
                else {
                    if (typeofClick != 1) {
                        continue;
                    }
                    wrapper.category.onRightClicked(this.book, mouseX, mouseY, this.player, this.bookStack);
                }
            }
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
        if ((keyCode == 200 || keyCode == 205) && this.categoryPage + 1 < this.categoryWrapperMap.asMap().size()) {
            this.nextPage();
        }
        if ((keyCode == 208 || keyCode == 203) && this.categoryPage > 0) {
            this.prevPage();
        }
    }
    
    public void func_146284_a(final GuiButton button) {
        if (button.field_146127_k == 0 && this.categoryPage + 1 < this.categoryWrapperMap.asMap().size()) {
            this.nextPage();
        }
        else if (button.field_146127_k == 1 && this.categoryPage > 0) {
            this.prevPage();
        }
        switch (button.field_146127_k) {
            case 0: {
                if (this.categoryPage + 1 < this.categoryWrapperMap.asMap().size()) {
                    this.nextPage();
                    break;
                }
                break;
            }
            case 1: {
                if (this.categoryPage > 0) {
                    this.nextPage();
                    break;
                }
                break;
            }
            case 2: {
                this.field_146297_k.func_147108_a((GuiScreen)new GuiSearch(this.book, this.player, this.bookStack, this));
                break;
            }
        }
    }
    
    @Override
    public void func_146281_b() {
        super.func_146281_b();
        PacketHandler.INSTANCE.sendToServer((IMessage)new PacketSyncHome(this.categoryPage));
    }
    
    public void nextPage() {
        if (this.categoryPage != this.categoryWrapperMap.asMap().size() - 1 && !this.categoryWrapperMap.asMap().isEmpty()) {
            ++this.categoryPage;
        }
    }
    
    public void prevPage() {
        if (this.categoryPage != 0) {
            --this.categoryPage;
        }
    }
}
