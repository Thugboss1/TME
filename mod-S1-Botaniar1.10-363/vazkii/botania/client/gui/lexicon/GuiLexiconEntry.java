// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.lexicon;

import java.util.Iterator;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import java.net.URI;
import java.awt.Desktop;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.TextFormatting;
import vazkii.botania.api.lexicon.LexiconPage;
import vazkii.botania.client.core.handler.ClientTickHandler;
import vazkii.botania.client.gui.lexicon.button.GuiButtonViewOnline;
import vazkii.botania.client.gui.lexicon.button.GuiButtonShare;
import vazkii.botania.client.gui.lexicon.button.GuiButtonPage;
import vazkii.botania.client.gui.lexicon.button.GuiButtonBackWithShift;
import vazkii.botania.api.lexicon.IAddonEntry;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.internal.IGuiLexiconEntry;

public class GuiLexiconEntry extends GuiLexicon implements IGuiLexiconEntry, IParented
{
    private static final String TAG_ENTRY = "entry";
    private static final String TAG_PAGE = "page";
    public int page;
    private boolean firstEntry;
    LexiconEntry entry;
    private GuiScreen parent;
    private String title;
    private String subtitle;
    private GuiButton leftButton;
    private GuiButton rightButton;
    private GuiButton backButton;
    private int fx;
    private boolean swiped;
    
    public GuiLexiconEntry() {
        this.page = 0;
        this.firstEntry = false;
        this.fx = 0;
        this.swiped = false;
        this.parent = new GuiLexicon();
        this.setTitle();
    }
    
    public GuiLexiconEntry(final LexiconEntry entry, final GuiScreen parent) {
        this.page = 0;
        this.firstEntry = false;
        this.fx = 0;
        this.swiped = false;
        this.entry = entry;
        this.parent = parent;
        this.setTitle();
    }
    
    private void setTitle() {
        if (this.entry == null) {
            this.title = "(null)";
            return;
        }
        this.title = I18n.func_135052_a(this.entry.getUnlocalizedName(), new Object[0]);
        if (this.entry instanceof IAddonEntry) {
            this.subtitle = I18n.func_135052_a(((IAddonEntry)this.entry).getSubtitle(), new Object[0]);
        }
        else {
            this.subtitle = null;
        }
    }
    
    @Override
    public void onInitGui() {
        super.onInitGui();
        this.field_146292_n.add(this.backButton = new GuiButtonBackWithShift(0, this.left + 73 - 8, this.top + 180 + 2));
        this.field_146292_n.add(this.leftButton = new GuiButtonPage(1, this.left, this.top + 180 - 10, false));
        this.field_146292_n.add(this.rightButton = new GuiButtonPage(2, this.left + 146 - 18, this.top + 180 - 10, true));
        this.field_146292_n.add(new GuiButtonShare(3, this.left + 146 - 6, this.top - 2));
        if (this.entry.getWebLink() != null) {
            this.field_146292_n.add(new GuiButtonViewOnline(4, this.left - 8, this.top + 12));
        }
        if (!GuiLexicon.isValidLexiconGui(this)) {
            GuiLexiconEntry.currentOpenLexicon = new GuiLexicon();
            this.field_146297_k.func_147108_a((GuiScreen)GuiLexiconEntry.currentOpenLexicon);
            ClientTickHandler.notifyPageChange();
            return;
        }
        final LexiconPage page = this.entry.pages.get(this.page);
        page.onOpened(this);
        this.updatePageButtons();
        GuiLexiconHistory.visit(this.entry);
    }
    
    @Override
    public LexiconEntry getEntry() {
        return this.entry;
    }
    
    @Override
    public int getPageOn() {
        return this.page;
    }
    
    @Override
    boolean isMainPage() {
        return false;
    }
    
    @Override
    String getTitle() {
        return String.format("%s " + TextFormatting.ITALIC + "(%s/%s)", this.title, this.page + 1, this.entry.pages.size());
    }
    
    @Override
    String getSubtitle() {
        return this.subtitle;
    }
    
    @Override
    boolean isCategoryIndex() {
        return false;
    }
    
    @Override
    protected void func_146284_a(final GuiButton par1GuiButton) {
        final LexiconPage currentPage = this.entry.pages.get(this.page);
        if (par1GuiButton.field_146127_k >= 1337) {
            this.handleBookmark(par1GuiButton);
        }
        else if (par1GuiButton.field_146127_k == 1336) {
            GuiLexiconEntry.notesEnabled = !GuiLexiconEntry.notesEnabled;
        }
        else {
            switch (par1GuiButton.field_146127_k) {
                case 0: {
                    currentPage.onClosed(this);
                    this.field_146297_k.func_147108_a(GuiScreen.func_146272_n() ? new GuiLexicon() : this.parent);
                    ClientTickHandler.notifyPageChange();
                    break;
                }
                case 1: {
                    currentPage.onClosed(this);
                    --this.page;
                    final LexiconPage newPage = this.entry.pages.get(this.page);
                    newPage.onOpened(this);
                    ClientTickHandler.notifyPageChange();
                    break;
                }
                case 2: {
                    currentPage.onClosed(this);
                    ++this.page;
                    final LexiconPage newPage = this.entry.pages.get(this.page);
                    newPage.onOpened(this);
                    ClientTickHandler.notifyPageChange();
                    break;
                }
                case 3: {
                    final Minecraft mc = Minecraft.func_71410_x();
                    final String cmd = "/botania-share " + this.entry.getUnlocalizedName();
                    mc.field_71456_v.func_146158_b().func_146239_a(cmd);
                    mc.field_71439_g.func_71165_d(cmd);
                    break;
                }
                case 4: {
                    try {
                        if (Desktop.isDesktopSupported()) {
                            Desktop.getDesktop().browse(new URI(this.entry.getWebLink()));
                        }
                    }
                    catch (final Exception e) {
                        e.printStackTrace();
                    }
                    break;
                }
            }
        }
        this.updatePageButtons();
        currentPage.onActionPerformed(this, par1GuiButton);
    }
    
    public GuiLexiconEntry setFirstEntry() {
        this.firstEntry = true;
        return this;
    }
    
    public void updatePageButtons() {
        this.leftButton.field_146124_l = (this.page != 0);
        this.rightButton.field_146124_l = (this.page + 1 < this.entry.pages.size());
        if (this.firstEntry) {
            this.backButton.field_146124_l = !this.rightButton.field_146124_l;
        }
    }
    
    @Override
    public void drawScreenAfterScale(final int xCoord, final int yCoord, final float newPartialTicks) {
        super.drawScreenAfterScale(xCoord, yCoord, newPartialTicks);
        final LexiconPage page = this.entry.pages.get(this.page);
        page.renderScreen(this, xCoord, yCoord);
    }
    
    @Override
    public void func_73876_c() {
        super.func_73876_c();
        final LexiconPage page = this.entry.pages.get(this.page);
        page.updateScreen(this);
        if (this.page == this.entry.pages.size() - 1) {
            final LexiconEntry entry = GuiLexiconEntry.tutorial.peek();
            if (entry == this.entry) {
                GuiLexiconEntry.tutorial.poll();
                this.positionTutorialArrow();
                if (GuiLexiconEntry.tutorial.isEmpty()) {
                    this.field_146297_k.field_71439_g.func_145747_a(new TextComponentTranslation("botaniamisc.tutorialEnded", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
                    this.hasTutorialArrow = false;
                }
            }
        }
    }
    
    @Override
    public void positionTutorialArrow() {
        final LexiconEntry entry = GuiLexiconEntry.tutorial.peek();
        if (entry != this.entry) {
            this.orientTutorialArrowWithButton(this.backButton);
            return;
        }
        if (this.rightButton.field_146124_l && this.rightButton.field_146125_m) {
            this.orientTutorialArrowWithButton(this.rightButton);
        }
    }
    
    @Override
    public int getLeft() {
        return this.left;
    }
    
    @Override
    public int getTop() {
        return this.top;
    }
    
    @Override
    public int getWidth() {
        return 146;
    }
    
    @Override
    public int getHeight() {
        return 180;
    }
    
    @Override
    public float getZLevel() {
        return this.field_73735_i;
    }
    
    @Override
    public void setParent(final GuiLexicon gui) {
        this.parent = gui;
    }
    
    protected void func_146273_a(final int x, final int y, final int button, final long time) {
        if (button == 0 && Math.abs(x - this.fx) > 100 && this.field_146297_k.field_71474_y.field_85185_A && !this.swiped) {
            final double swipe = (x - this.fx) / Math.max(1.0, (double)time);
            if (swipe < 0.5) {
                this.nextPage();
                this.swiped = true;
            }
            else if (swipe > 0.5) {
                this.prevPage();
                this.swiped = true;
            }
        }
    }
    
    protected void func_73864_a(final int par1, final int par2, final int par3) throws IOException {
        super.func_73864_a(par1, par2, par3);
        this.fx = par1;
        switch (par3) {
            case 1: {
                this.back();
                break;
            }
            case 3: {
                this.nextPage();
                break;
            }
            case 4: {
                this.prevPage();
                break;
            }
        }
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        if (Mouse.getEventButton() == 0) {
            this.swiped = false;
        }
        final int w = Mouse.getEventDWheel();
        if (w < 0) {
            this.nextPage();
        }
        else if (w > 0) {
            this.prevPage();
        }
    }
    
    @Override
    protected void func_73869_a(final char par1, final int par2) {
        this.handleNoteKey(par1, par2);
        final LexiconPage page = this.entry.pages.get(this.page);
        page.onKeyPressed(par1, par2);
        if (par2 == 1) {
            this.field_146297_k.func_147108_a((GuiScreen)null);
            this.field_146297_k.func_71381_h();
        }
        else if (par2 == 203 || par2 == 200 || par2 == 201) {
            this.prevPage();
        }
        else if (par2 == 205 || par2 == 208 || par2 == 209) {
            this.nextPage();
        }
        if (par2 == 14 && !GuiLexiconEntry.notesEnabled) {
            this.back();
        }
        else if (par2 == 199) {
            this.field_146297_k.func_147108_a((GuiScreen)new GuiLexicon());
            ClientTickHandler.notifyPageChange();
        }
    }
    
    private void back() {
        if (this.backButton.field_146124_l) {
            this.func_146284_a(this.backButton);
            this.backButton.func_146113_a(this.field_146297_k.func_147118_V());
        }
    }
    
    private void nextPage() {
        if (this.rightButton.field_146124_l) {
            this.func_146284_a(this.rightButton);
            this.rightButton.func_146113_a(this.field_146297_k.func_147118_V());
            this.updateNote();
        }
    }
    
    private void prevPage() {
        if (this.leftButton.field_146124_l) {
            this.func_146284_a(this.leftButton);
            this.leftButton.func_146113_a(this.field_146297_k.func_147118_V());
            this.updateNote();
        }
    }
    
    private void updateNote() {
        final String key = this.getNotesKey();
        this.note = GuiLexiconEntry.notes.getOrDefault(key, "");
    }
    
    @Override
    public List<GuiButton> getButtonList() {
        return this.field_146292_n;
    }
    
    @Override
    public float getElapsedTicks() {
        return this.lastTime;
    }
    
    @Override
    public float getPartialTicks() {
        return this.partialTicks;
    }
    
    @Override
    public float getTickDelta() {
        return this.timeDelta;
    }
    
    @Override
    public void serialize(final NBTTagCompound cmp) {
        super.serialize(cmp);
        cmp.func_74778_a("entry", this.entry.getUnlocalizedName());
        cmp.func_74768_a("page", this.page);
    }
    
    @Override
    public void load(final NBTTagCompound cmp) {
        super.load(cmp);
        final String entryStr = cmp.func_74779_i("entry");
        for (final LexiconEntry entry : BotaniaAPI.getAllEntries()) {
            if (entry.getUnlocalizedName().equals(entryStr)) {
                this.entry = entry;
                break;
            }
        }
        this.page = cmp.func_74762_e("page");
        this.setTitle();
    }
    
    @Override
    public GuiLexicon copy() {
        final GuiLexiconEntry gui = new GuiLexiconEntry(this.entry, this.parent);
        gui.page = this.page;
        gui.setTitle();
        return gui;
    }
    
    @Override
    public String getNotesKey() {
        return "entry_" + this.entry.unlocalizedName + "_" + this.page;
    }
}
