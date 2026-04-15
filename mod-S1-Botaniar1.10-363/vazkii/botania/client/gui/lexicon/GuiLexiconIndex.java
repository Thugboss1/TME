// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.lexicon;

import net.minecraft.nbt.NBTTagCompound;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import net.minecraft.init.Items;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.common.lexicon.DogLexiconEntry;
import net.minecraft.util.text.TextFormatting;
import vazkii.botania.client.gui.lexicon.button.GuiButtonInvisible;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.Collections;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.api.lexicon.ILexicon;
import vazkii.botania.client.gui.lexicon.button.GuiButtonPage;
import vazkii.botania.client.gui.lexicon.button.GuiButtonBack;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import java.util.ArrayList;
import java.util.List;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.GuiButton;
import vazkii.botania.api.lexicon.LexiconCategory;

public class GuiLexiconIndex extends GuiLexicon implements IParented
{
    private static final String TAG_CATEGORY = "category";
    private static final String TAG_PAGE = "page";
    LexiconCategory category;
    String title;
    private int page;
    private int tutPage;
    private GuiButton leftButton;
    private GuiButton rightButton;
    private GuiButton backButton;
    private GuiLexicon parent;
    GuiTextField searchField;
    private GuiButton currentButton;
    private LexiconEntry currentEntry;
    private float infoTime;
    final List<LexiconEntry> entriesToDisplay;
    private int fx;
    private boolean swiped;
    
    public GuiLexiconIndex(final LexiconCategory category) {
        this.page = 0;
        this.tutPage = -1;
        this.entriesToDisplay = new ArrayList<LexiconEntry>();
        this.fx = 0;
        this.swiped = false;
        this.category = category;
        this.parent = new GuiLexicon();
        this.setTitle();
    }
    
    private void setTitle() {
        this.title = I18n.func_135052_a((this.category == null) ? "botaniamisc.lexiconIndex" : this.category.getUnlocalizedName(), new Object[0]);
    }
    
    @Override
    boolean isMainPage() {
        return false;
    }
    
    @Override
    String getTitle() {
        return this.title;
    }
    
    @Override
    boolean isIndex() {
        return true;
    }
    
    @Override
    boolean isCategoryIndex() {
        return false;
    }
    
    @Override
    public void onInitGui() {
        super.onInitGui();
        if (!GuiLexicon.isValidLexiconGui(this)) {
            GuiLexiconIndex.currentOpenLexicon = new GuiLexicon();
            this.field_146297_k.func_147108_a((GuiScreen)GuiLexiconIndex.currentOpenLexicon);
            ClientTickHandler.notifyPageChange();
            return;
        }
        this.field_146292_n.add(this.backButton = new GuiButtonBack(12, this.left + 73 - 8, this.top + 180 + 2));
        this.field_146292_n.add(this.leftButton = new GuiButtonPage(13, this.left, this.top + 180 - 10, false));
        this.field_146292_n.add(this.rightButton = new GuiButtonPage(14, this.left + 146 - 18, this.top + 180 - 10, true));
        (this.searchField = new GuiTextField(15, this.field_146289_q, this.left + 73 + 28, this.top + 180 + 6, 200, 10)).func_146205_d(false);
        this.searchField.func_146195_b(true);
        this.searchField.func_146185_a(false);
        this.updateAll();
    }
    
    private void updateAll() {
        this.buildEntries();
        this.updatePageButtons();
        this.populateIndex();
    }
    
    void buildEntries() {
        this.entriesToDisplay.clear();
        final ILexicon lex = (ILexicon)GuiLexiconIndex.stackUsed.func_77973_b();
        for (final LexiconEntry entry : (this.category == null) ? BotaniaAPI.getAllEntries() : this.category.entries) {
            if (entry.isVisible() && lex.isKnowledgeUnlocked(GuiLexiconIndex.stackUsed, entry.getKnowledgeType()) && this.matchesSearch(entry)) {
                this.entriesToDisplay.add(entry);
            }
        }
        Collections.sort(this.entriesToDisplay);
    }
    
    private boolean matchesSearch(final LexiconEntry e) {
        String search = this.searchField.func_146179_b().trim();
        if (search.isEmpty()) {
            return true;
        }
        search = search.toLowerCase();
        if (I18n.func_135052_a(e.getUnlocalizedName(), new Object[0]).toLowerCase().contains(search)) {
            return true;
        }
        for (final ItemStack stack : e.getDisplayedRecipes()) {
            final String stackName = stack.func_82833_r().toLowerCase().trim();
            if (stackName.contains(search)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    void populateIndex() {
        final LexiconEntry tutEntry = (GuiLexiconIndex.tutorial != null && !GuiLexiconIndex.tutorial.isEmpty()) ? GuiLexiconIndex.tutorial.peek() : null;
        for (int i = this.page * 12; i < (this.page + 1) * 12; ++i) {
            final GuiButtonInvisible button = this.field_146292_n.get(i - this.page * 12);
            final LexiconEntry entry = (i >= this.entriesToDisplay.size()) ? null : this.entriesToDisplay.get(i);
            if (entry != null) {
                button.field_146126_j = entry.getKnowledgeType().color + "" + (entry.isPriority() ? TextFormatting.ITALIC : "") + I18n.func_135052_a(entry.getUnlocalizedName(), new Object[0]);
                button.displayStack = entry.getIcon();
                if (entry == tutEntry) {
                    this.tutPage = this.page;
                }
                if (entry instanceof DogLexiconEntry) {
                    button.dog = true;
                }
            }
            else {
                button.field_146126_j = "";
            }
        }
    }
    
    public void setHoveredButton(final GuiButtonInvisible b) {
        if (b == null) {
            this.currentEntry = null;
        }
        else {
            this.currentEntry = this.entriesToDisplay.get(b.field_146127_k + this.page * 12);
        }
        this.currentButton = b;
    }
    
    @Override
    public void drawScreenAfterScale(final int xCoord, final int yCoord, final float newPartialTicks) {
        super.drawScreenAfterScale(xCoord, yCoord, newPartialTicks);
        if (!this.searchField.func_146179_b().isEmpty()) {
            this.drawBookmark(this.left + 138, this.top + 180 - 24, "  " + this.searchField.func_146179_b(), false);
            this.field_146297_k.field_71446_o.func_110577_a(GuiLexiconIndex.texture);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.func_73729_b(this.left + 134, this.top + 180 - 26, 86, 180, 12, 12);
            if (this.entriesToDisplay.size() == 1) {
                final boolean unicode = this.field_146297_k.field_71466_p.func_82883_a();
                this.field_146297_k.field_71466_p.func_78264_a(true);
                final String s = I18n.func_135052_a("botaniamisc.enterToView", new Object[0]);
                this.field_146297_k.field_71466_p.func_78276_b(s, this.left + 73 - this.field_146297_k.field_71466_p.func_78256_a(s) / 2, this.top + 30, 6710886);
                this.field_146297_k.field_71466_p.func_78264_a(unicode);
            }
        }
        else {
            final boolean unicode = this.field_146297_k.field_71466_p.func_82883_a();
            this.field_146297_k.field_71466_p.func_78264_a(true);
            final String s = I18n.func_135052_a("botaniamisc.typeToSearch", new Object[0]);
            this.field_146297_k.field_71466_p.func_78276_b(s, this.left + 120 - this.field_146297_k.field_71466_p.func_78256_a(s), this.top + 180 - 18, 6710886);
            this.field_146297_k.field_71466_p.func_78264_a(unicode);
        }
        final float animationTime = 4.0f;
        if (func_146272_n()) {
            if (this.currentButton != null) {
                this.infoTime = Math.min(animationTime, this.infoTime + this.timeDelta);
            }
        }
        else {
            this.infoTime = Math.max(0.0f, this.infoTime - this.timeDelta);
            if (this.currentButton != null && this.infoTime == 0.0f) {
                final int x = this.currentButton.field_146128_h - 20;
                final int y = this.currentButton.field_146129_i;
                this.field_146297_k.field_71466_p.func_175063_a("?", (float)x, (float)y, 16777215);
                GlStateManager.func_179152_a(0.5f, 0.5f, 1.0f);
                this.field_146297_k.field_71466_p.func_175063_a(TextFormatting.BOLD + "Shift", (float)(x * 2 - 6), (float)(y * 2 + 20), 16777215);
                GlStateManager.func_179152_a(2.0f, 2.0f, 1.0f);
            }
        }
        if (this.currentButton != null && this.infoTime > 0.0f) {
            final float fract = this.infoTime / animationTime;
            final int x2 = this.currentButton.field_146128_h;
            final int y2 = this.currentButton.field_146129_i;
            final String s2 = I18n.func_135052_a(this.currentEntry.getTagline(), new Object[0]);
            final boolean unicode2 = this.field_146297_k.field_71466_p.func_82883_a();
            this.field_146297_k.field_71466_p.func_78264_a(true);
            final int width = this.field_146297_k.field_71466_p.func_78256_a(s2);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)x2, (float)y2, 0.0f);
            GlStateManager.func_179152_a(fract, 1.0f, 1.0f);
            Gui.func_73734_a(12, -30, width + 20, -2, 1140850688);
            Gui.func_73734_a(10, -32, width + 22, -2, 1140850688);
            this.drawBookmark(width / 2 + 16, -8, s2, true, 16777215, 180);
            this.field_146297_k.field_71466_p.func_78264_a(unicode2);
            RenderHelper.func_74520_c();
            GlStateManager.func_179091_B();
            final ItemStack paper = new ItemStack(Items.field_151121_aF, this.currentEntry.pages.size());
            this.field_146297_k.func_175599_af().func_180450_b(paper, 14, -28);
            this.field_146297_k.func_175599_af().func_175030_a(this.field_146297_k.field_71466_p, paper, 14, -28);
            final List<ItemStack> stacks = this.currentEntry.getDisplayedRecipes();
            if (stacks.size() > 0) {
                final int spaceForEach = Math.min(18, (width - 30) / stacks.size());
                for (int i = 0; i < stacks.size(); ++i) {
                    final ItemStack stack = stacks.get(i);
                    this.field_146297_k.func_175599_af().func_180450_b(stack, 38 + spaceForEach * i, -28);
                }
            }
            RenderHelper.func_74518_a();
            GlStateManager.func_179121_F();
        }
        this.setHoveredButton(null);
    }
    
    @Override
    public void positionTutorialArrow() {
        final LexiconEntry entry = GuiLexiconIndex.tutorial.peek();
        final LexiconCategory category = entry.category;
        if (category != this.category) {
            this.orientTutorialArrowWithButton(this.backButton);
            return;
        }
        if (this.tutPage != -1 && this.tutPage != this.page) {
            this.orientTutorialArrowWithButton((this.tutPage < this.page) ? this.leftButton : this.rightButton);
            return;
        }
        final List<GuiButton> buttons = this.field_146292_n;
        for (final GuiButton button : buttons) {
            final int id = button.field_146127_k;
            final int index = id + this.page * 12;
            if (index >= this.entriesToDisplay.size()) {
                continue;
            }
            if (entry == this.entriesToDisplay.get(index)) {
                this.orientTutorialArrowWithButton((id >= 12) ? this.rightButton : button);
                break;
            }
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton par1GuiButton) {
        if (par1GuiButton.field_146127_k >= 1337) {
            this.handleBookmark(par1GuiButton);
        }
        else if (par1GuiButton.field_146127_k == 1336) {
            GuiLexiconIndex.notesEnabled = !GuiLexiconIndex.notesEnabled;
        }
        else {
            switch (par1GuiButton.field_146127_k) {
                case 12: {
                    this.field_146297_k.func_147108_a((GuiScreen)this.parent);
                    ClientTickHandler.notifyPageChange();
                    break;
                }
                case 13: {
                    --this.page;
                    this.updatePageButtons();
                    this.populateIndex();
                    ClientTickHandler.notifyPageChange();
                    break;
                }
                case 14: {
                    ++this.page;
                    this.updatePageButtons();
                    this.populateIndex();
                    ClientTickHandler.notifyPageChange();
                    break;
                }
                default: {
                    if (par1GuiButton instanceof GuiButtonInvisible && ((GuiButtonInvisible)par1GuiButton).dog) {
                        ((GuiButtonInvisible)par1GuiButton).click();
                        break;
                    }
                    final int index = par1GuiButton.field_146127_k + this.page * 12;
                    this.openEntry(index);
                    break;
                }
            }
        }
    }
    
    private void openEntry(final int index) {
        if (index >= this.entriesToDisplay.size()) {
            return;
        }
        final LexiconEntry entry = this.entriesToDisplay.get(index);
        this.field_146297_k.func_147108_a((GuiScreen)new GuiLexiconEntry(entry, this));
        ClientTickHandler.notifyPageChange();
    }
    
    private void updatePageButtons() {
        this.leftButton.field_146124_l = (this.page != 0);
        this.rightButton.field_146124_l = (this.page < (this.entriesToDisplay.size() - 1) / 12);
        this.putTutorialArrow();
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
        this.searchField.func_146192_a(par1, par2, par3);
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
    boolean closeScreenOnInvKey() {
        return false;
    }
    
    @Override
    protected void func_73869_a(final char par1, final int par2) throws IOException {
        if (par2 == 203 || par2 == 200 || par2 == 201) {
            this.prevPage();
        }
        else if (par2 == 205 || par2 == 208 || par2 == 209) {
            this.nextPage();
        }
        else if (par2 == 14 && !GuiLexiconIndex.notesEnabled && this.searchField.func_146179_b().isEmpty()) {
            this.back();
        }
        else if (par2 == 199) {
            this.field_146297_k.func_147108_a((GuiScreen)new GuiLexicon());
            ClientTickHandler.notifyPageChange();
        }
        else if (par2 == 28 && this.entriesToDisplay.size() == 1) {
            this.openEntry(0);
        }
        if (!GuiLexiconIndex.notesEnabled) {
            final String search = this.searchField.func_146179_b();
            this.searchField.func_146201_a(par1, par2);
            if (!this.searchField.func_146179_b().equalsIgnoreCase(search)) {
                this.updateAll();
            }
        }
        super.func_73869_a(par1, par2);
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
        }
    }
    
    private void prevPage() {
        if (this.leftButton.field_146124_l) {
            this.func_146284_a(this.leftButton);
            this.leftButton.func_146113_a(this.field_146297_k.func_147118_V());
        }
    }
    
    @Override
    public void serialize(final NBTTagCompound cmp) {
        super.serialize(cmp);
        cmp.func_74778_a("category", (this.category == null) ? "" : this.category.getUnlocalizedName());
        cmp.func_74768_a("page", this.page);
    }
    
    @Override
    public void load(final NBTTagCompound cmp) {
        super.load(cmp);
        final String categoryStr = cmp.func_74779_i("category");
        if (categoryStr.isEmpty()) {
            this.category = null;
        }
        else {
            for (final LexiconCategory cat : BotaniaAPI.getAllCategories()) {
                if (cat.getUnlocalizedName().equals(categoryStr)) {
                    this.category = cat;
                    break;
                }
            }
        }
        this.page = cmp.func_74762_e("page");
        this.setTitle();
    }
    
    @Override
    public GuiLexicon copy() {
        final GuiLexiconIndex gui = new GuiLexiconIndex(this.category);
        gui.page = this.page;
        gui.setTitle();
        return gui;
    }
    
    @Override
    public String getNotesKey() {
        return "category_" + ((this.category == null) ? "lexindex" : this.category.unlocalizedName);
    }
}
