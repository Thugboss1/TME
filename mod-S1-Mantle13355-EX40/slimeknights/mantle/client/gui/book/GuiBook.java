// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui.book;

import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.Advancement;
import java.util.HashMap;
import net.minecraft.entity.player.EntityPlayer;
import slimeknights.mantle.client.book.BookLoader;
import java.util.List;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import java.util.Iterator;
import slimeknights.mantle.client.book.data.PageData;
import slimeknights.mantle.client.book.action.StringActionProcessor;
import slimeknights.mantle.client.book.data.element.ItemStackData;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.RenderHelper;
import org.lwjgl.input.Mouse;
import net.minecraft.client.renderer.GlStateManager;
import slimeknights.mantle.client.book.BookHelper;
import net.minecraft.client.multiplayer.ClientAdvancementManager;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import slimeknights.mantle.client.gui.book.element.BookElement;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import slimeknights.mantle.client.book.data.BookData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;

@SideOnly(Side.CLIENT)
public class GuiBook extends GuiScreen
{
    public static boolean debug;
    public static final int TEX_SIZE = 512;
    public static int PAGE_MARGIN;
    public static int PAGE_PADDING_TOP;
    public static int PAGE_PADDING_BOT;
    public static int PAGE_PADDING_LEFT;
    public static int PAGE_PADDING_RIGHT;
    public static float PAGE_SCALE;
    public static int PAGE_WIDTH_UNSCALED;
    public static int PAGE_HEIGHT_UNSCALED;
    public static int PAGE_WIDTH;
    public static int PAGE_HEIGHT;
    private GuiArrow previousArrow;
    private GuiArrow nextArrow;
    private GuiArrow backArrow;
    private GuiArrow indexArrow;
    public final BookData book;
    private ItemStack item;
    private int page;
    private int oldPage;
    private ArrayList<BookElement> leftElements;
    private ArrayList<BookElement> rightElements;
    public AdvancementCache advancementCache;
    
    public static void init() {
        GuiBook.PAGE_WIDTH = (int)((GuiBook.PAGE_WIDTH_UNSCALED - (GuiBook.PAGE_PADDING_LEFT + GuiBook.PAGE_PADDING_RIGHT + GuiBook.PAGE_MARGIN + GuiBook.PAGE_MARGIN)) / GuiBook.PAGE_SCALE);
        GuiBook.PAGE_HEIGHT = (int)((GuiBook.PAGE_HEIGHT_UNSCALED - (GuiBook.PAGE_PADDING_TOP + GuiBook.PAGE_PADDING_BOT + GuiBook.PAGE_MARGIN + GuiBook.PAGE_MARGIN)) / GuiBook.PAGE_SCALE);
    }
    
    public GuiBook(final BookData book, @Nullable final ItemStack item) {
        this.page = -1;
        this.oldPage = -2;
        this.leftElements = new ArrayList<BookElement>();
        this.rightElements = new ArrayList<BookElement>();
        this.book = book;
        this.item = item;
        this.field_146297_k = Minecraft.func_71410_x();
        this.field_146289_q = this.field_146297_k.field_71466_p;
        init();
        this.advancementCache = new AdvancementCache();
        this.field_146297_k.field_71439_g.field_71174_a.func_191982_f().func_192798_a((ClientAdvancementManager.IListener)this.advancementCache);
        this.openPage(book.findPageNumber(BookHelper.getSavedPage(item), this.advancementCache));
    }
    
    public void drawerTransform(final boolean rightSide) {
        if (rightSide) {
            GlStateManager.func_179109_b((float)(this.field_146294_l / 2 + GuiBook.PAGE_PADDING_RIGHT + GuiBook.PAGE_MARGIN), (float)(this.field_146295_m / 2 - GuiBook.PAGE_HEIGHT_UNSCALED / 2 + GuiBook.PAGE_PADDING_TOP + GuiBook.PAGE_MARGIN), 0.0f);
        }
        else {
            GlStateManager.func_179109_b((float)(this.field_146294_l / 2 - GuiBook.PAGE_WIDTH_UNSCALED + GuiBook.PAGE_PADDING_LEFT + GuiBook.PAGE_MARGIN), (float)(this.field_146295_m / 2 - GuiBook.PAGE_HEIGHT_UNSCALED / 2 + GuiBook.PAGE_PADDING_TOP + GuiBook.PAGE_MARGIN), 0.0f);
        }
    }
    
    protected float leftOffset(final boolean rightSide) {
        if (rightSide) {
            return (float)(this.field_146294_l / 2 + GuiBook.PAGE_PADDING_RIGHT + GuiBook.PAGE_MARGIN);
        }
        return (float)(this.field_146294_l / 2 - GuiBook.PAGE_WIDTH_UNSCALED + GuiBook.PAGE_PADDING_LEFT + GuiBook.PAGE_MARGIN);
    }
    
    protected float topOffset() {
        return (float)(this.field_146295_m / 2 - GuiBook.PAGE_HEIGHT_UNSCALED / 2 + GuiBook.PAGE_PADDING_TOP + GuiBook.PAGE_MARGIN);
    }
    
    protected int getMouseX(final boolean rightSide) {
        return (int)((Mouse.getX() * this.field_146294_l / this.field_146297_k.field_71443_c - this.leftOffset(rightSide)) / GuiBook.PAGE_SCALE);
    }
    
    protected int getMouseY() {
        return (int)((this.field_146295_m - Mouse.getY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1 - this.topOffset()) / GuiBook.PAGE_SCALE);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        init();
        FontRenderer fontRenderer = this.book.fontRenderer;
        if (fontRenderer == null) {
            fontRenderer = this.field_146297_k.field_71466_p;
        }
        if (GuiBook.debug) {
            func_73734_a(0, 0, fontRenderer.func_78256_a("DEBUG") + 4, fontRenderer.field_78288_b + 4, 1426063360);
            fontRenderer.func_78276_b("DEBUG", 2, 2, -1);
        }
        GlStateManager.func_179141_d();
        GlStateManager.func_179147_l();
        GlStateManager.func_179094_E();
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        final float coverR = (this.book.appearance.coverColor >> 16 & 0xFF) / 255.0f;
        final float coverG = (this.book.appearance.coverColor >> 8 & 0xFF) / 255.0f;
        final float coverB = (this.book.appearance.coverColor & 0xFF) / 255.0f;
        final TextureManager render = this.field_146297_k.field_71446_o;
        if (this.page == -1) {
            render.func_110577_a(Textures.TEX_BOOKFRONT);
            RenderHelper.func_74518_a();
            GlStateManager.func_179124_c(coverR, coverG, coverB);
            func_146110_a(this.field_146294_l / 2 - GuiBook.PAGE_WIDTH_UNSCALED / 2, this.field_146295_m / 2 - GuiBook.PAGE_HEIGHT_UNSCALED / 2, 0.0f, 0.0f, GuiBook.PAGE_WIDTH_UNSCALED, GuiBook.PAGE_HEIGHT_UNSCALED, 512.0f, 512.0f);
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            if (!this.book.appearance.title.isEmpty()) {
                func_146110_a(this.field_146294_l / 2 - GuiBook.PAGE_WIDTH_UNSCALED / 2, this.field_146295_m / 2 - GuiBook.PAGE_HEIGHT_UNSCALED / 2, 0.0f, (float)GuiBook.PAGE_HEIGHT_UNSCALED, GuiBook.PAGE_WIDTH_UNSCALED, GuiBook.PAGE_HEIGHT_UNSCALED, 512.0f, 512.0f);
                GlStateManager.func_179094_E();
                final float scale = (fontRenderer.func_78256_a(this.book.appearance.title) <= 67) ? 2.5f : 2.0f;
                GlStateManager.func_179152_a(scale, scale, 1.0f);
                fontRenderer.func_175065_a(this.book.appearance.title, this.field_146294_l / 2 / scale + 3.0f - fontRenderer.func_78256_a(this.book.appearance.title) / 2, (this.field_146295_m / 2 - fontRenderer.field_78288_b / 2) / scale - 4.0f, 11436032, true);
                GlStateManager.func_179121_F();
            }
            if (!this.book.appearance.subtitle.isEmpty()) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179152_a(1.5f, 1.5f, 1.0f);
                fontRenderer.func_175065_a(this.book.appearance.subtitle, this.field_146294_l / 2 / 1.5f + 7.0f - fontRenderer.func_78256_a(this.book.appearance.subtitle) / 2, (this.field_146295_m / 2 + 100 - fontRenderer.field_78288_b * 2) / 1.5f, 11436032, true);
                GlStateManager.func_179121_F();
            }
        }
        else {
            render.func_110577_a(Textures.TEX_BOOK);
            RenderHelper.func_74518_a();
            GlStateManager.func_179124_c(coverR, coverG, coverB);
            func_146110_a(this.field_146294_l / 2 - GuiBook.PAGE_WIDTH_UNSCALED, this.field_146295_m / 2 - GuiBook.PAGE_HEIGHT_UNSCALED / 2, 0.0f, 0.0f, GuiBook.PAGE_WIDTH_UNSCALED * 2, GuiBook.PAGE_HEIGHT_UNSCALED, 512.0f, 512.0f);
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            if (this.page != 0) {
                func_146110_a(this.field_146294_l / 2 - GuiBook.PAGE_WIDTH_UNSCALED, this.field_146295_m / 2 - GuiBook.PAGE_HEIGHT_UNSCALED / 2, 0.0f, (float)GuiBook.PAGE_HEIGHT_UNSCALED, GuiBook.PAGE_WIDTH_UNSCALED, GuiBook.PAGE_HEIGHT_UNSCALED, 512.0f, 512.0f);
                GlStateManager.func_179094_E();
                this.drawerTransform(false);
                GlStateManager.func_179152_a(GuiBook.PAGE_SCALE, GuiBook.PAGE_SCALE, 1.0f);
                if (this.book.appearance.drawPageNumbers) {
                    final String pNum = (this.page - 1) * 2 + 2 + "";
                    fontRenderer.func_175065_a(pNum, (float)(GuiBook.PAGE_WIDTH / 2 - fontRenderer.func_78256_a(pNum) / 2), (float)(GuiBook.PAGE_HEIGHT - 10), -5592406, false);
                }
                final int mX = this.getMouseX(false);
                final int mY = this.getMouseY();
                for (int i = 0; i < this.leftElements.size(); ++i) {
                    final BookElement element = this.leftElements.get(i);
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    element.draw(mX, mY, partialTicks, fontRenderer);
                }
                for (int i = 0; i < this.leftElements.size(); ++i) {
                    final BookElement element = this.leftElements.get(i);
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    element.drawOverlay(mX, mY, partialTicks, fontRenderer);
                }
                GlStateManager.func_179121_F();
            }
            render.func_110577_a(Textures.TEX_BOOK);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            RenderHelper.func_74518_a();
            final int fullPageCount = this.book.getFullPageCount(this.advancementCache);
            if (this.page < fullPageCount - 1 || this.book.getPageCount(this.advancementCache) % 2 != 0) {
                func_146110_a(this.field_146294_l / 2, this.field_146295_m / 2 - GuiBook.PAGE_HEIGHT_UNSCALED / 2, (float)GuiBook.PAGE_WIDTH_UNSCALED, (float)GuiBook.PAGE_HEIGHT_UNSCALED, GuiBook.PAGE_WIDTH_UNSCALED, GuiBook.PAGE_HEIGHT_UNSCALED, 512.0f, 512.0f);
                GlStateManager.func_179094_E();
                this.drawerTransform(true);
                GlStateManager.func_179152_a(GuiBook.PAGE_SCALE, GuiBook.PAGE_SCALE, 1.0f);
                if (this.book.appearance.drawPageNumbers) {
                    final String pNum2 = (this.page - 1) * 2 + 3 + "";
                    fontRenderer.func_175065_a(pNum2, (float)(GuiBook.PAGE_WIDTH / 2 - fontRenderer.func_78256_a(pNum2) / 2), (float)(GuiBook.PAGE_HEIGHT - 10), -5592406, false);
                }
                final int mX2 = this.getMouseX(true);
                final int mY2 = this.getMouseY();
                for (int j = 0; j < this.rightElements.size(); ++j) {
                    final BookElement element2 = this.rightElements.get(j);
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    element2.draw(mX2, mY2, partialTicks, fontRenderer);
                }
                for (int j = 0; j < this.rightElements.size(); ++j) {
                    final BookElement element2 = this.rightElements.get(j);
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    element2.drawOverlay(mX2, mY2, partialTicks, fontRenderer);
                }
                GlStateManager.func_179121_F();
            }
        }
        super.func_73863_a(mouseX, mouseY, partialTicks);
        GlStateManager.func_179121_F();
    }
    
    public int openPage(final int page) {
        return this.openPage(page, false);
    }
    
    public int openPage(final int page, final boolean returner) {
        if (page < 0) {
            return -1;
        }
        int bookPage;
        if (page == 1) {
            bookPage = 0;
        }
        else if (page % 2 == 0) {
            bookPage = (page - 1) / 2 + 1;
        }
        else {
            bookPage = (page - 2) / 2 + 1;
        }
        if (bookPage >= -1 && bookPage < this.book.getFullPageCount(this.advancementCache)) {
            if (returner) {
                this.oldPage = this.page;
            }
            this._setPage(bookPage);
        }
        return (page % 2 != 0) ? 1 : 0;
    }
    
    public void _setPage(final int page) {
        this.page = page;
        this.buildPages();
    }
    
    public int getPage(final int side) {
        if (this.page == 0 && side == 0) {
            return -1;
        }
        if (this.page == 0 && side == 1) {
            return 0;
        }
        if (side == 0) {
            return (this.page - 1) * 2 + 1;
        }
        if (side == 1) {
            return (this.page - 2) * 2 + 2;
        }
        return -1;
    }
    
    public int getPage_() {
        return this.page;
    }
    
    public ArrayList<BookElement> getElements(final int side) {
        return (side == 0) ? this.leftElements : ((side == 1) ? this.rightElements : null);
    }
    
    public void openCover() {
        this._setPage(-1);
        this.leftElements.clear();
        this.rightElements.clear();
        this.buildPages();
    }
    
    public void itemClicked(final ItemStack item) {
        StringActionProcessor.process(this.book.getItemAction(ItemStackData.getItemStackData(item, true)), this);
    }
    
    private void buildPages() {
        this.leftElements.clear();
        this.rightElements.clear();
        if (this.page == -1) {
            return;
        }
        if (this.page == 0) {
            final PageData page = this.book.findPage(0, this.advancementCache);
            if (page != null) {
                page.content.build(this.book, this.rightElements, false);
            }
        }
        else {
            final PageData leftPage = this.book.findPage((this.page - 1) * 2 + 1, this.advancementCache);
            final PageData rightPage = this.book.findPage((this.page - 1) * 2 + 2, this.advancementCache);
            if (leftPage != null) {
                leftPage.content.build(this.book, this.leftElements, false);
            }
            if (rightPage != null) {
                rightPage.content.build(this.book, this.rightElements, true);
            }
        }
        for (final BookElement element : this.leftElements) {
            element.parent = this;
        }
        for (final BookElement element : this.rightElements) {
            element.parent = this;
        }
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.previousArrow = new GuiArrow(0, -50, -50, GuiArrow.ArrowType.PREV, this.book.appearance.arrowColor, this.book.appearance.arrowColorHover);
        this.nextArrow = new GuiArrow(1, -50, -50, GuiArrow.ArrowType.NEXT, this.book.appearance.arrowColor, this.book.appearance.arrowColorHover);
        this.backArrow = new GuiArrow(2, this.field_146294_l / 2 - 9, this.field_146295_m / 2 + 5 + GuiBook.PAGE_HEIGHT / 2, GuiArrow.ArrowType.LEFT, this.book.appearance.arrowColor, this.book.appearance.arrowColorHover);
        this.indexArrow = new GuiArrow(3, this.field_146294_l / 2 - GuiBook.PAGE_WIDTH_UNSCALED - 9, this.field_146295_m / 2 - GuiBook.PAGE_HEIGHT_UNSCALED / 2, GuiArrow.ArrowType.BACK_UP, this.book.appearance.arrowColor, this.book.appearance.arrowColorHover);
        this.field_146292_n.clear();
        this.field_146292_n.add(this.previousArrow);
        this.field_146292_n.add(this.nextArrow);
        this.field_146292_n.add(this.backArrow);
        this.field_146292_n.add(this.indexArrow);
        this.buildPages();
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.previousArrow.field_146125_m = (this.page != -1);
        this.nextArrow.field_146125_m = (this.page + 1 < this.book.getFullPageCount(this.advancementCache));
        this.backArrow.field_146125_m = (this.oldPage >= -1);
        if (this.page == -1) {
            this.nextArrow.field_146128_h = this.field_146294_l / 2 + 80;
            this.indexArrow.field_146125_m = false;
        }
        else {
            this.previousArrow.field_146128_h = this.field_146294_l / 2 - 184;
            this.nextArrow.field_146128_h = this.field_146294_l / 2 + 165;
            this.indexArrow.field_146125_m = (this.book.findSection("index") != null && (this.page - 1) * 2 + 2 > this.book.findSection("index").getPageCount());
        }
        this.previousArrow.field_146129_i = this.field_146295_m / 2 + 75;
        this.nextArrow.field_146129_i = this.field_146295_m / 2 + 75;
    }
    
    public void func_146284_a(final GuiButton button) {
        if (button instanceof GuiBookmark) {
            this.openPage(this.book.findPageNumber(((GuiBookmark)button).data.page, this.advancementCache));
            return;
        }
        if (button == this.previousArrow) {
            --this.page;
            if (this.page < -1) {
                this.page = -1;
            }
        }
        else if (button == this.nextArrow) {
            ++this.page;
            final int fullPageCount = this.book.getFullPageCount(this.advancementCache);
            if (this.page >= fullPageCount) {
                this.page = fullPageCount - 1;
            }
        }
        else if (button == this.backArrow) {
            if (this.oldPage >= -1) {
                this.page = this.oldPage;
            }
        }
        else if (button == this.indexArrow) {
            this.openPage(this.book.findPageNumber("index.page1"));
        }
        this.oldPage = -2;
        this.buildPages();
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        super.func_73869_a(typedChar, keyCode);
        switch (keyCode) {
            case 30:
            case 203: {
                this.func_146284_a(this.previousArrow);
                break;
            }
            case 32:
            case 205: {
                this.func_146284_a(this.nextArrow);
                break;
            }
            case 61: {
                GuiBook.debug = !GuiBook.debug;
                break;
            }
        }
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        final int scroll = Mouse.getDWheel();
        if (scroll < 0) {
            this.func_146284_a(this.nextArrow);
        }
        else if (scroll > 0) {
            this.func_146284_a(this.previousArrow);
        }
    }
    
    protected void func_73864_a(int mouseX, int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        boolean right = false;
        mouseX = this.getMouseX(false);
        mouseY = this.getMouseY();
        if (mouseX > GuiBook.PAGE_WIDTH + (GuiBook.PAGE_MARGIN + GuiBook.PAGE_PADDING_LEFT) / GuiBook.PAGE_SCALE) {
            mouseX = this.getMouseX(true);
            right = true;
        }
        final int oldPage = this.page;
        final List<BookElement> elementList = (List<BookElement>)ImmutableList.copyOf((Collection)(right ? this.rightElements : this.leftElements));
        for (final BookElement element : elementList) {
            element.mouseClicked(mouseX, mouseY, mouseButton);
            if (this.page != oldPage) {
                break;
            }
        }
    }
    
    protected void func_146286_b(int mouseX, int mouseY, final int state) {
        super.func_146286_b(mouseX, mouseY, state);
        boolean right = false;
        mouseX = this.getMouseX(false);
        mouseY = this.getMouseY();
        if (mouseX > GuiBook.PAGE_WIDTH + (GuiBook.PAGE_MARGIN + GuiBook.PAGE_PADDING_LEFT) / GuiBook.PAGE_SCALE) {
            mouseX = this.getMouseX(true);
            right = true;
        }
        int i = 0;
        while (true) {
            if (right) {
                if (i >= this.rightElements.size()) {
                    break;
                }
            }
            else if (i >= this.leftElements.size()) {
                break;
            }
            final BookElement element = right ? this.rightElements.get(i) : this.leftElements.get(i);
            element.mouseReleased(mouseX, mouseY, state);
            ++i;
        }
    }
    
    protected void func_146273_a(int mouseX, int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        boolean right = false;
        mouseX = this.getMouseX(false);
        mouseY = this.getMouseY();
        if (mouseX > GuiBook.PAGE_WIDTH + (GuiBook.PAGE_MARGIN + GuiBook.PAGE_PADDING_LEFT) / GuiBook.PAGE_SCALE) {
            mouseX = this.getMouseX(true);
            right = true;
        }
        int i = 0;
        while (true) {
            if (right) {
                if (i >= this.rightElements.size()) {
                    break;
                }
            }
            else if (i >= this.leftElements.size()) {
                break;
            }
            final BookElement element = right ? this.rightElements.get(i) : this.leftElements.get(i);
            element.mouseClickMove(mouseX, mouseY, clickedMouseButton);
            ++i;
        }
    }
    
    public void func_146281_b() {
        if (this.field_146297_k.field_71439_g == null) {
            return;
        }
        PageData page = (this.page == 0) ? this.book.findPage(0, this.advancementCache) : this.book.findPage((this.page - 1) * 2 + 1, this.advancementCache);
        if (page == null) {
            page = this.book.findPage((this.page - 1) * 2 + 2, this.advancementCache);
        }
        if (this.page == -1) {
            BookLoader.updateSavedPage((EntityPlayer)this.field_146297_k.field_71439_g, this.item, "");
        }
        else if (page != null && page.parent != null) {
            BookLoader.updateSavedPage((EntityPlayer)this.field_146297_k.field_71439_g, this.item, page.parent.name + "." + page.name);
        }
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    static {
        GuiBook.debug = false;
        GuiBook.PAGE_MARGIN = 8;
        GuiBook.PAGE_PADDING_TOP = 4;
        GuiBook.PAGE_PADDING_BOT = 4;
        GuiBook.PAGE_PADDING_LEFT = 8;
        GuiBook.PAGE_PADDING_RIGHT = 0;
        GuiBook.PAGE_SCALE = 1.0f;
        GuiBook.PAGE_WIDTH_UNSCALED = 206;
        GuiBook.PAGE_HEIGHT_UNSCALED = 200;
        init();
    }
    
    public class AdvancementCache implements ClientAdvancementManager.IListener
    {
        private HashMap<Advancement, AdvancementProgress> progress;
        private HashMap<ResourceLocation, Advancement> nameCache;
        
        public AdvancementCache() {
            this.progress = new HashMap<Advancement, AdvancementProgress>();
            this.nameCache = new HashMap<ResourceLocation, Advancement>();
        }
        
        public AdvancementProgress getProgress(final String id) {
            return this.getProgress(this.getAdvancement(id));
        }
        
        public AdvancementProgress getProgress(final Advancement advancement) {
            return this.progress.get(advancement);
        }
        
        public Advancement getAdvancement(final String id) {
            return this.nameCache.get(new ResourceLocation(id));
        }
        
        public void func_191933_a(final Advancement advancement, final AdvancementProgress advancementProgress) {
            this.progress.put(advancement, advancementProgress);
        }
        
        public void func_193982_e(@Nullable final Advancement advancement) {
        }
        
        public void func_191931_a(final Advancement advancement) {
            this.nameCache.put(advancement.func_192067_g(), advancement);
        }
        
        public void func_191928_b(final Advancement advancement) {
            this.progress.remove(advancement);
            this.nameCache.remove(advancement.func_192067_g());
        }
        
        public void func_191932_c(final Advancement advancement) {
            this.nameCache.put(advancement.func_192067_g(), advancement);
        }
        
        public void func_191929_d(final Advancement advancement) {
            this.progress.remove(advancement);
            this.nameCache.remove(advancement.func_192067_g());
        }
        
        public void func_191930_a() {
            this.progress.clear();
            this.nameCache.clear();
        }
    }
}
