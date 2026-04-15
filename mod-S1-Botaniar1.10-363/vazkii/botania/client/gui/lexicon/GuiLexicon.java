// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.lexicon;

import java.util.ArrayDeque;
import java.util.HashMap;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChatAllowedCharacters;
import org.lwjgl.input.Keyboard;
import java.io.IOException;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraftforge.fml.common.eventhandler.Event;
import vazkii.botania.api.lexicon.BotaniaTutorialStartEvent;
import net.minecraftforge.common.MinecraftForge;
import vazkii.botania.common.Botania;
import java.util.Iterator;
import vazkii.botania.client.gui.lexicon.button.GuiButtonHistory;
import vazkii.botania.client.gui.lexicon.button.GuiButtonBookmark;
import java.net.URI;
import java.awt.Desktop;
import net.minecraft.client.gui.advancements.GuiScreenAdvancements;
import vazkii.botania.client.gui.GuiBotaniaConfig;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.client.gui.lexicon.button.GuiButtonChallengeInfo;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.Minecraft;
import vazkii.botania.common.lexicon.page.PageText;
import vazkii.botania.client.core.helper.RenderHelper;
import java.util.Arrays;
import net.minecraft.util.text.TextFormatting;
import vazkii.botania.client.core.proxy.ClientProxy;
import net.minecraft.client.resources.I18n;
import org.lwjgl.input.Mouse;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.client.gui.lexicon.button.GuiButtonNotes;
import vazkii.botania.client.gui.lexicon.button.GuiButtonDoot;
import java.time.Month;
import java.time.LocalDateTime;
import vazkii.botania.client.gui.lexicon.button.GuiButtonUpdateWarning;
import vazkii.botania.client.gui.lexicon.button.GuiButtonScaleChange;
import vazkii.botania.client.gui.lexicon.button.GuiButtonChallenges;
import vazkii.botania.client.gui.lexicon.button.GuiButtonAchievement;
import vazkii.botania.client.gui.lexicon.button.GuiButtonOptions;
import vazkii.botania.client.gui.lexicon.button.GuiButtonCategory;
import java.util.Collections;
import java.util.Collection;
import vazkii.botania.api.lexicon.LexiconCategory;
import java.util.ArrayList;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.client.gui.lexicon.button.GuiButtonInvisible;
import vazkii.botania.common.item.ItemLexicon;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.gui.ScaledResolution;
import vazkii.botania.client.core.handler.PersistentVariableHelper;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.Queue;
import java.util.List;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.GuiScreen;

public class GuiLexicon extends GuiScreen
{
    public static GuiLexicon currentOpenLexicon;
    public static ItemStack stackUsed;
    public static final Map<String, String> notes;
    private static final String TAG_TYPE = "type";
    private static final int[] KONAMI_CODE;
    public static final int BOOKMARK_START = 1337;
    public static final int NOTES_BUTTON_ID = 1336;
    public static final int MAX_BOOKMARK_COUNT = 8;
    public static final List<GuiLexicon> bookmarks;
    public static final List<String> bookmarkKeys;
    private boolean bookmarksNeedPopulation;
    public static final Queue<LexiconEntry> tutorial;
    public static final ResourceLocation texture;
    public static final ResourceLocation textureToff;
    public float lastTime;
    public float partialTicks;
    public float timeDelta;
    private static final int TUTORIAL_ARROW_WIDTH = 10;
    private static final int TUTORIAL_ARROW_HEIGHT = 12;
    boolean hasTutorialArrow;
    int tutorialArrowX;
    int tutorialArrowY;
    int konamiIndex;
    int konamiTime;
    private static final int NOTE_TWEEN_TIME = 5;
    public static boolean notesEnabled;
    static int notesMoveTime;
    public String note;
    public String categoryHighlight;
    String title;
    final int guiWidth = 146;
    final int guiHeight = 180;
    int left;
    int top;
    
    public GuiLexicon() {
        this.bookmarksNeedPopulation = false;
        this.lastTime = 0.0f;
        this.partialTicks = 0.0f;
        this.timeDelta = 0.0f;
        this.note = "";
        this.categoryHighlight = "";
    }
    
    public final void func_73866_w_() {
        super.func_73866_w_();
        if (PersistentVariableHelper.firstLoad) {
            PersistentVariableHelper.firstLoad = false;
            PersistentVariableHelper.saveSafe();
        }
        final String key = this.getNotesKey();
        if (GuiLexicon.notes.containsKey(key)) {
            this.note = GuiLexicon.notes.get(key);
        }
        this.onInitGui();
        this.putTutorialArrow();
    }
    
    public void onInitGui() {
        final int guiScale = this.field_146297_k.field_71474_y.field_74335_Z;
        final int persistentScale = Math.min(PersistentVariableHelper.lexiconGuiScale, getMaxAllowedScale());
        if (persistentScale > 0 && persistentScale != guiScale) {
            this.field_146297_k.field_71474_y.field_74335_Z = persistentScale;
            final ScaledResolution res = new ScaledResolution(this.field_146297_k);
            this.field_146294_l = res.func_78326_a();
            this.field_146295_m = res.func_78328_b();
            this.field_146297_k.field_71474_y.field_74335_Z = guiScale;
        }
        this.lastTime = (float)ClientTickHandler.ticksInGame;
        this.title = ItemLexicon.getTitle(GuiLexicon.stackUsed);
        GuiLexicon.currentOpenLexicon = this;
        this.left = this.field_146294_l / 2 - 73;
        this.top = this.field_146295_m / 2 - 90;
        this.field_146292_n.clear();
        if (this.isIndex()) {
            final int x = 18;
            for (int i = 0; i < 12; ++i) {
                final int y = 16 + i * 12;
                this.field_146292_n.add(new GuiButtonInvisible((GuiLexiconIndex)this, i, this.left + x, this.top + y, 110, 10, ""));
            }
            this.populateIndex();
        }
        else if (this.isCategoryIndex()) {
            final List<LexiconCategory> allCategories = new ArrayList<LexiconCategory>(BotaniaAPI.getAllCategories());
            allCategories.removeIf(cat -> !cat.isVisible(GuiLexicon.stackUsed));
            Collections.sort(allCategories);
            for (int categories = allCategories.size(), j = 0; j < categories + 1; ++j) {
                final LexiconCategory category = (j >= categories) ? null : allCategories.get(j);
                final int perline = 5;
                final int x2 = j % perline;
                final int y2 = j / perline;
                final int size = 22;
                final GuiButtonCategory button = new GuiButtonCategory(j, this.left + 18 + x2 * size, this.top + 50 + y2 * size, this, category);
                this.field_146292_n.add(button);
            }
        }
        this.populateBookmarks();
        if (this.isMainPage()) {
            this.field_146292_n.add(new GuiButtonOptions(-1, this.left + 20, this.top + 180 - 25));
            this.field_146292_n.add(new GuiButtonAchievement(-2, this.left + 33, this.top + 180 - 25));
            this.field_146292_n.add(new GuiButtonChallenges(-3, this.left + 45, this.top + 180 - 25));
            this.field_146292_n.add(new GuiButtonScaleChange(-4, this.left + 57, this.top + 180 - 25));
            final GuiButtonUpdateWarning button2 = new GuiButtonUpdateWarning(-98, this.left - 6, this.top + 180 - 70);
            this.field_146292_n.add(button2);
            if (PersistentVariableHelper.lastBotaniaVersion.equals("r1.10-363")) {
                button2.field_146124_l = false;
                button2.field_146125_m = false;
            }
            final LocalDateTime now = LocalDateTime.now();
            if (now.getMonth() == Month.NOVEMBER && now.getDayOfMonth() == 22) {
                this.field_146292_n.add(new GuiButtonDoot(-99, this.left + 100, this.top + 12));
            }
        }
        this.field_146292_n.add(new GuiButtonNotes(this, 1336, this.left - 4, this.top - 4));
    }
    
    public void func_73876_c() {
        if (GuiLexicon.notesEnabled && GuiLexicon.notesMoveTime < 5) {
            ++GuiLexicon.notesMoveTime;
        }
        else if (!GuiLexicon.notesEnabled && GuiLexicon.notesMoveTime > 0) {
            --GuiLexicon.notesMoveTime;
        }
        if (this.konamiTime > 0) {
            --this.konamiTime;
        }
    }
    
    public final void func_73863_a(int x, int y, final float partialTicks) {
        ScaledResolution res = new ScaledResolution(this.field_146297_k);
        final int guiScale = this.field_146297_k.field_71474_y.field_74335_Z;
        GlStateManager.func_179094_E();
        final int persistentScale = Math.min(PersistentVariableHelper.lexiconGuiScale, getMaxAllowedScale());
        if (persistentScale > 0 && persistentScale != guiScale) {
            this.field_146297_k.field_71474_y.field_74335_Z = persistentScale;
            final float s = persistentScale / (float)res.func_78325_e();
            GlStateManager.func_179152_a(s, s, s);
            res = new ScaledResolution(this.field_146297_k);
            final int sw = res.func_78326_a();
            final int sh = res.func_78328_b();
            x = Mouse.getX() * sw / this.field_146297_k.field_71443_c;
            y = sh - Mouse.getY() * sh / this.field_146297_k.field_71440_d - 1;
        }
        this.drawScreenAfterScale(x, y, partialTicks);
        this.field_146297_k.field_71474_y.field_74335_Z = guiScale;
        GlStateManager.func_179121_F();
        if (this.konamiTime > 0) {
            final String meme = I18n.func_135052_a("botania.subtitle.way", new Object[0]);
            GlStateManager.func_179094_E();
            final int fullWidth = this.field_146289_q.func_78256_a(meme);
            final int left = this.field_146294_l;
            final double widthPerTick = (fullWidth + this.field_146294_l) / 240;
            final double currWidth = left - widthPerTick * (240.0f - (this.konamiTime - partialTicks)) * 3.2;
            GlStateManager.func_179137_b(currWidth, (double)(this.field_146295_m / 2 - 10), 0.0);
            GlStateManager.func_179152_a(4.0f, 4.0f, 4.0f);
            this.field_146297_k.field_71466_p.func_175063_a(meme, 0.0f, 0.0f, 16777215);
            GlStateManager.func_179121_F();
        }
    }
    
    public void drawScreenAfterScale(final int xCoord, final int yCoord, final float newPartialTicks) {
        final float time = ClientTickHandler.ticksInGame + newPartialTicks;
        this.timeDelta = time - this.lastTime + this.partialTicks;
        this.lastTime = time;
        this.partialTicks = newPartialTicks;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(GuiLexicon.texture);
        this.drawNotes(newPartialTicks);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(GuiLexicon.texture);
        this.func_73729_b(this.left, this.top, 0, 0, 146, 180);
        if (ClientProxy.jingleTheBells) {
            this.func_73729_b(this.left + 3, this.top + 1, 0, 212, 138, 6);
        }
        final String subtitle = this.getSubtitle();
        if (subtitle != null) {
            this.drawBookmark(this.left + 73, this.top - this.getTitleHeight() + 10, subtitle, true, 191);
        }
        this.drawBookmark(this.left + 73, this.top - this.getTitleHeight(), this.getTitle(), true);
        if (this.isMainPage()) {
            this.drawHeader();
        }
        if (this.bookmarksNeedPopulation) {
            this.populateBookmarks();
            this.bookmarksNeedPopulation = false;
        }
        if (this.field_146297_k.field_71439_g.func_70005_c_().equals("haighyorkie")) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146297_k.field_71446_o.func_110577_a(GuiLexicon.texture);
            this.func_73729_b(this.left - 19, this.top + 42, 67, 180, 19, 26);
            if (xCoord >= this.left - 19 && xCoord < this.left && yCoord >= this.top + 62 && yCoord < this.top + 88) {
                this.field_146297_k.field_71446_o.func_110577_a(GuiLexicon.textureToff);
                GlStateManager.func_179094_E();
                GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
                GlStateManager.func_179147_l();
                GlStateManager.func_179112_b(770, 771);
                GlStateManager.func_179109_b(0.0f, 0.0f, 2.0f);
                final int w = 256;
                final int h = 152;
                final int x = (int)((ClientTickHandler.ticksInGame + newPartialTicks) * 6.0f) % (this.field_146294_l + w) - w;
                final int y = (int)(this.top + 90 - h / 4 + Math.sin((ClientTickHandler.ticksInGame + newPartialTicks) / 6.0) * 40.0);
                this.func_73729_b(x * 2, y * 2, 0, 0, w, h);
                GlStateManager.func_179084_k();
                GlStateManager.func_179121_F();
                RenderHelper.renderTooltip(xCoord, yCoord, Arrays.asList(TextFormatting.GOLD + "#goldfishchris", TextFormatting.AQUA + "IT SAYS MANUAL"));
            }
        }
        super.func_73863_a(xCoord, yCoord, newPartialTicks);
        if (this.hasTutorialArrow) {
            this.field_146297_k.field_71446_o.func_110577_a(GuiLexicon.texture);
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.7f + (float)(Math.sin((ClientTickHandler.ticksInGame + newPartialTicks) * 0.3f) + 1.0) * 0.15f);
            this.func_73729_b(this.tutorialArrowX, this.tutorialArrowY, 20, 200, 10, 12);
            GlStateManager.func_179084_k();
        }
    }
    
    public void drawNotes(final float part) {
        final int size = 105;
        float time = (float)GuiLexicon.notesMoveTime;
        if (GuiLexicon.notesMoveTime < 5 && GuiLexicon.notesEnabled) {
            time += part;
        }
        else if (GuiLexicon.notesMoveTime > 0 && !GuiLexicon.notesEnabled) {
            time -= part;
        }
        final int drawSize = (int)(size * time / 5.0f);
        final int x = this.left - drawSize;
        final int y = this.top + 10;
        this.func_73729_b(x, y, 146, 0, drawSize, 125);
        String noteDisplay = this.note;
        if (GuiLexicon.notesEnabled && ClientTickHandler.ticksInGame % 20 < 10) {
            noteDisplay += "&r_";
        }
        this.field_146289_q.func_78276_b(I18n.func_135052_a("botaniamisc.notes", new Object[0]), x + 5, y - 7, 6710886);
        final boolean unicode = this.field_146289_q.func_82883_a();
        this.field_146289_q.func_78264_a(true);
        PageText.renderText(x + 5, y - 3, 92, 120, 0, true, 0, TextFormatting.RESET + noteDisplay);
        this.field_146289_q.func_78264_a(unicode);
    }
    
    public void drawBookmark(final int x, final int y, final String s, final boolean drawLeft) {
        this.drawBookmark(x, y, s, drawLeft, 180);
    }
    
    public void drawBookmark(final int x, final int y, final String s, final boolean drawLeft, final int v) {
        this.drawBookmark(x, y, s, drawLeft, 1118481, v);
    }
    
    public void drawBookmark(int x, final int y, final String s, final boolean drawLeft, final int color, final int v) {
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        final boolean unicode = font.func_82883_a();
        font.func_78264_a(true);
        final int l = font.func_78256_a(s);
        int fontOff = 0;
        if (!drawLeft) {
            x += l / 2;
            fontOff = 2;
        }
        Minecraft.func_71410_x().field_71446_o.func_110577_a(GuiLexicon.texture);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_73729_b(x + l / 2 + 3, y - 1, 54, v, 6, 11);
        if (drawLeft) {
            this.func_73729_b(x - l / 2 - 9, y - 1, 61, v, 6, 11);
        }
        for (int i = 0; i < l + 6; ++i) {
            this.func_73729_b(x - l / 2 - 3 + i, y - 1, 60, v, 1, 11);
        }
        font.func_175065_a(s, (float)(x - l / 2 + fontOff), (float)y, color, false);
        font.func_78264_a(unicode);
    }
    
    void drawHeader() {
        GlStateManager.func_179094_E();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(GuiLexicon.texture);
        this.func_73729_b(this.left - 8, this.top + 9, 0, 224, 140, 31);
        final int color = 16765440;
        final boolean unicode = this.field_146289_q.func_82883_a();
        this.field_146289_q.func_78276_b(this.title, this.left + 18, this.top + 13, color);
        this.field_146289_q.func_78264_a(true);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("botaniamisc.edition", new Object[] { ItemLexicon.getEdition() }), this.left + 24, this.top + 22, color);
        final String s = TextFormatting.BOLD + this.categoryHighlight;
        this.field_146289_q.func_78276_b(s, this.left + 73 - this.field_146289_q.func_78256_a(s) / 2, this.top + 36, 0);
        this.field_146289_q.func_78264_a(unicode);
        GlStateManager.func_179121_F();
        this.categoryHighlight = "";
    }
    
    boolean isMainPage() {
        return true;
    }
    
    protected void func_146284_a(final GuiButton par1GuiButton) {
        if (par1GuiButton.field_146127_k >= 1337) {
            if (par1GuiButton.field_146127_k >= 1345) {
                if (par1GuiButton instanceof GuiButtonChallengeInfo) {
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiLexiconEntry(LexiconData.challenges, this));
                }
                else {
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiLexiconHistory());
                }
                ClientTickHandler.notifyPageChange();
            }
            else {
                this.handleBookmark(par1GuiButton);
            }
        }
        else if (par1GuiButton instanceof GuiButtonCategory) {
            final LexiconCategory category = ((GuiButtonCategory)par1GuiButton).getCategory();
            this.field_146297_k.func_147108_a((GuiScreen)new GuiLexiconIndex(category));
            ClientTickHandler.notifyPageChange();
        }
        else {
            switch (par1GuiButton.field_146127_k) {
                case -1: {
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiBotaniaConfig(this));
                    break;
                }
                case -2: {
                    if (this.field_146297_k.field_71439_g != null) {
                        final GuiScreenAdvancements gui = new GuiScreenAdvancements(this.field_146297_k.field_71439_g.field_71174_a.func_191982_f());
                        this.field_146297_k.func_147108_a((GuiScreen)gui);
                        final ResourceLocation tab = new ResourceLocation("botania", "main/root");
                        gui.func_193982_e(this.field_146297_k.field_71439_g.field_71174_a.func_191982_f().func_194229_a().func_192084_a(tab));
                        break;
                    }
                    break;
                }
                case -3: {
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiLexiconChallengesList());
                    break;
                }
                case -4: {
                    final int maxAllowed = getMaxAllowedScale();
                    if (PersistentVariableHelper.lexiconGuiScale >= maxAllowed) {
                        PersistentVariableHelper.lexiconGuiScale = 2;
                    }
                    else {
                        ++PersistentVariableHelper.lexiconGuiScale;
                    }
                    PersistentVariableHelper.saveSafe();
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiLexicon());
                    break;
                }
                case -98: {
                    if (func_146272_n()) {
                        try {
                            if (Desktop.isDesktopSupported()) {
                                Desktop.getDesktop().browse(new URI("http://botaniamod.net/changelog.php#" + PersistentVariableHelper.lastBotaniaVersion.replaceAll("\\.|\\s", "-")));
                            }
                        }
                        catch (final Exception e) {
                            e.printStackTrace();
                        }
                        break;
                    }
                    PersistentVariableHelper.lastBotaniaVersion = "r1.10-363";
                    PersistentVariableHelper.saveSafe();
                    par1GuiButton.field_146125_m = false;
                    par1GuiButton.field_146124_l = false;
                    break;
                }
                case 1336: {
                    GuiLexicon.notesEnabled = !GuiLexicon.notesEnabled;
                    break;
                }
            }
        }
    }
    
    public void handleBookmark(final GuiButton par1GuiButton) {
        boolean modified = false;
        final int i = par1GuiButton.field_146127_k - 1337;
        final String key = this.getNotesKey();
        if (i == GuiLexicon.bookmarks.size()) {
            if (!GuiLexicon.bookmarkKeys.contains(key)) {
                GuiLexicon.bookmarks.add(this.copy());
                GuiLexicon.bookmarkKeys.add(key);
                modified = true;
            }
        }
        else if (func_146272_n()) {
            GuiLexicon.bookmarks.remove(i);
            GuiLexicon.bookmarkKeys.remove(i);
            modified = true;
        }
        else {
            final GuiLexicon bookmark = GuiLexicon.bookmarks.get(i).copy();
            if (!bookmark.getTitle().equals(this.getTitle())) {
                Minecraft.func_71410_x().func_147108_a((GuiScreen)bookmark);
                if (bookmark instanceof IParented) {
                    ((IParented)bookmark).setParent(this);
                }
                ClientTickHandler.notifyPageChange();
            }
        }
        this.bookmarksNeedPopulation = true;
        if (modified) {
            PersistentVariableHelper.saveSafe();
        }
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    public int bookmarkWidth(final String b) {
        if (this.field_146289_q == null) {
            this.field_146289_q = Minecraft.func_71410_x().field_71466_p;
        }
        final boolean unicode = this.field_146289_q.func_82883_a();
        this.field_146289_q.func_78264_a(true);
        final int width = this.field_146289_q.func_78256_a(b) + 15;
        this.field_146289_q.func_78264_a(unicode);
        return width;
    }
    
    String getTitle() {
        return this.title;
    }
    
    String getSubtitle() {
        return null;
    }
    
    int getTitleHeight() {
        return (this.getSubtitle() == null) ? 12 : 22;
    }
    
    boolean isIndex() {
        return false;
    }
    
    boolean isChallenge() {
        return false;
    }
    
    boolean isCategoryIndex() {
        return true;
    }
    
    public static int getMaxAllowedScale() {
        final Minecraft mc = Minecraft.func_71410_x();
        final int scale = mc.field_71474_y.field_74335_Z;
        mc.field_71474_y.field_74335_Z = 0;
        final ScaledResolution res = new ScaledResolution(mc);
        mc.field_71474_y.field_74335_Z = scale;
        return res.func_78325_e();
    }
    
    void populateIndex() {
        final List<LexiconCategory> categoryList = BotaniaAPI.getAllCategories();
        int i;
        for (int shift = i = 2; i < 12; ++i) {
            final int i_ = i - shift;
            final GuiButtonInvisible button = this.field_146292_n.get(i);
            final LexiconCategory category = (i_ >= categoryList.size()) ? null : categoryList.get(i_);
            if (category == null) {
                button.field_146126_j = I18n.func_135052_a("botaniamisc.lexiconIndex", new Object[0]);
                break;
            }
            button.field_146126_j = I18n.func_135052_a(category.getUnlocalizedName(), new Object[0]);
        }
    }
    
    void populateBookmarks() {
        final List<GuiButton> remove = new ArrayList<GuiButton>();
        final List<GuiButton> buttons = this.field_146292_n;
        for (final GuiButton button : buttons) {
            if (button.field_146127_k >= 1337) {
                remove.add(button);
            }
        }
        this.field_146292_n.removeAll(remove);
        final int len = GuiLexicon.bookmarks.size();
        boolean thisExists = false;
        for (final GuiLexicon lex : GuiLexicon.bookmarks) {
            if (lex.getTitle().equals(this.getTitle())) {
                thisExists = true;
            }
        }
        final boolean addEnabled = len < 8 && this instanceof IParented && !thisExists;
        for (int i = 0; i < len + (addEnabled ? 1 : 0); ++i) {
            final boolean isAdd = i == GuiLexicon.bookmarks.size();
            final GuiLexicon gui = isAdd ? null : GuiLexicon.bookmarks.get(i);
            this.field_146292_n.add(new GuiButtonBookmark(1337 + i, this.left + 138, this.top + 18 + 14 * i, (gui == null) ? this : gui, (gui == null) ? "+" : gui.getTitle()));
        }
        if (this.isMainPage()) {
            this.field_146292_n.add(new GuiButtonHistory(1345, this.left + 138, this.top + 180 - 24, I18n.func_135052_a("botaniamisc.history", new Object[0]), this));
        }
        else if (this.isChallenge()) {
            this.field_146292_n.add(new GuiButtonChallengeInfo(1345, this.left + 138, this.top + 180 - 24, I18n.func_135052_a("botaniamisc.info", new Object[0]), this));
        }
    }
    
    public static void startTutorial() {
        GuiLexicon.tutorial.clear();
        GuiLexicon.tutorial.add(LexiconData.lexicon);
        GuiLexicon.tutorial.add(LexiconData.flowers);
        GuiLexicon.tutorial.add(LexiconData.apothecary);
        GuiLexicon.tutorial.add(LexiconData.pureDaisy);
        GuiLexicon.tutorial.add(LexiconData.wand);
        GuiLexicon.tutorial.add(LexiconData.manaIntro);
        GuiLexicon.tutorial.add(LexiconData.pool);
        GuiLexicon.tutorial.add(LexiconData.spreader);
        GuiLexicon.tutorial.add(LexiconData.generatingIntro);
        GuiLexicon.tutorial.add(LexiconData.endoflame);
        GuiLexicon.tutorial.add(LexiconData.functionalIntro);
        GuiLexicon.tutorial.add(LexiconData.runicAltar);
        if (Botania.gardenOfGlassLoaded) {
            GuiLexicon.tutorial.add(LexiconData.gardenOfGlass);
        }
        MinecraftForge.EVENT_BUS.post((Event)new BotaniaTutorialStartEvent(GuiLexicon.tutorial));
    }
    
    public final void putTutorialArrow() {
        this.hasTutorialArrow = !GuiLexicon.tutorial.isEmpty();
        if (this.hasTutorialArrow) {
            this.positionTutorialArrow();
        }
    }
    
    public void positionTutorialArrow() {
        final LexiconEntry entry = GuiLexicon.tutorial.peek();
        final LexiconCategory category = entry.category;
        final List<GuiButton> buttons = this.field_146292_n;
        for (final GuiButton button : buttons) {
            if (button instanceof GuiButtonCategory) {
                final GuiButtonCategory catButton = (GuiButtonCategory)button;
                if (catButton.getCategory() == category) {
                    this.orientTutorialArrowWithButton(button);
                    break;
                }
                continue;
            }
        }
    }
    
    public void orientTutorialArrowWithButton(final GuiButton button) {
        this.tutorialArrowX = button.field_146128_h - 10;
        this.tutorialArrowY = button.field_146129_i - 12;
    }
    
    boolean closeScreenOnInvKey() {
        return true;
    }
    
    protected void func_73869_a(final char par1, final int par2) throws IOException {
        this.handleNoteKey(par1, par2);
        if (!GuiLexicon.notesEnabled && this.closeScreenOnInvKey() && this.field_146297_k.field_71474_y.field_151445_Q.func_151463_i() == par2) {
            this.field_146297_k.func_147108_a((GuiScreen)null);
            this.field_146297_k.func_71381_h();
        }
        if (this.konamiTime == 0 && par2 == GuiLexicon.KONAMI_CODE[this.konamiIndex]) {
            ++this.konamiIndex;
            if (this.konamiIndex >= GuiLexicon.KONAMI_CODE.length) {
                this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(ModSounds.way, 1.0f));
                this.konamiIndex = 0;
                this.konamiTime = 240;
            }
        }
        else {
            this.konamiIndex = 0;
        }
        super.func_73869_a(par1, par2);
    }
    
    public void handleNoteKey(final char par1, final int par2) {
        if (GuiLexicon.notesEnabled) {
            Keyboard.enableRepeatEvents(true);
            boolean changed = false;
            if (par2 == 14 && this.note.length() > 0) {
                if (func_146271_m()) {
                    this.note = "";
                }
                else if (this.note.endsWith("<br>")) {
                    this.note = this.note.substring(0, this.note.length() - 4);
                }
                else {
                    this.note = this.note.substring(0, this.note.length() - 1);
                }
                changed = true;
            }
            if ((ChatAllowedCharacters.func_71566_a(par1) || par2 == 28) && this.note.length() < 250) {
                this.note += ((par2 == 28) ? "<br>" : Character.valueOf(par1));
                changed = true;
            }
            if (changed) {
                GuiLexicon.notes.put(this.getNotesKey(), this.note);
                PersistentVariableHelper.saveSafe();
            }
        }
        else {
            Keyboard.enableRepeatEvents(false);
        }
    }
    
    public static GuiLexicon create(final NBTTagCompound cmp) {
        final String type = cmp.func_74779_i("type");
        try {
            final GuiLexicon lex = (GuiLexicon)Class.forName(type).newInstance();
            if (lex != null) {
                lex.load(cmp);
            }
            if (isValidLexiconGui(lex)) {
                return lex;
            }
            return null;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public void serialize(final NBTTagCompound cmp) {
        cmp.func_74778_a("type", this.getClass().getName());
    }
    
    public String getNotesKey() {
        return "index";
    }
    
    public void load(final NBTTagCompound cmp) {
    }
    
    public GuiLexicon copy() {
        return new GuiLexicon();
    }
    
    public static boolean isValidLexiconGui(final GuiLexicon gui) {
        if (gui == null) {
            return false;
        }
        if (gui.isCategoryIndex() || gui.isChallenge()) {
            return true;
        }
        if (gui.isIndex()) {
            final GuiLexiconIndex indexGui = (GuiLexiconIndex)gui;
            return indexGui.category == null || BotaniaAPI.getAllCategories().contains(indexGui.category);
        }
        final GuiLexiconEntry entryGui = (GuiLexiconEntry)gui;
        return BotaniaAPI.getAllEntries().contains(entryGui.entry) && entryGui.page < entryGui.entry.pages.size();
    }
    
    static {
        GuiLexicon.currentOpenLexicon = new GuiLexicon();
        GuiLexicon.stackUsed = ItemStack.field_190927_a;
        notes = new HashMap<String, String>();
        KONAMI_CODE = new int[] { 200, 200, 208, 208, 203, 205, 203, 205, 48, 30 };
        bookmarks = new ArrayList<GuiLexicon>();
        bookmarkKeys = new ArrayList<String>();
        tutorial = new ArrayDeque<LexiconEntry>();
        texture = new ResourceLocation("botania:textures/gui/lexicon.png");
        textureToff = new ResourceLocation("botania:textures/gui/toff.png");
    }
}
