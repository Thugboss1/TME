// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.player;

import net.minecraft.util.math.MathHelper;
import noppes.npcs.client.NoppesUtil;
import noppes.npcs.api.handler.data.IQuestObjective;
import net.minecraft.util.text.ITextComponent;
import noppes.npcs.client.CustomNpcResourceListener;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiButton;
import java.util.Iterator;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.client.gui.util.GuiButtonNextPage;
import net.minecraft.client.gui.GuiScreen;
import java.util.Comparator;
import java.util.Collections;
import noppes.npcs.util.NaturalOrderComparator;
import java.util.Collection;
import micdoodle8.mods.galacticraft.api.client.tabs.TabRegistry;
import micdoodle8.mods.galacticraft.api.client.tabs.InventoryTabQuests;
import java.util.ArrayList;
import noppes.npcs.controllers.PlayerQuestController;
import net.minecraft.client.Minecraft;
import noppes.npcs.client.TextBlockClient;
import noppes.npcs.client.gui.util.GuiMenuSideButton;
import noppes.npcs.client.gui.util.GuiCustomScroll;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.controllers.data.Quest;
import java.util.List;
import java.util.HashMap;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.client.gui.util.ICustomScrollListener;
import noppes.npcs.client.gui.util.ITopButtonListener;
import noppes.npcs.client.gui.util.GuiNPCInterface;

public class GuiQuestLog extends GuiNPCInterface implements ITopButtonListener, ICustomScrollListener
{
    private final ResourceLocation resource;
    public HashMap<String, List<Quest>> activeQuests;
    private HashMap<String, Quest> categoryQuests;
    public Quest selectedQuest;
    public String selectedCategory;
    private EntityPlayer player;
    private GuiCustomScroll scroll;
    private HashMap<Integer, GuiMenuSideButton> sideButtons;
    private boolean noQuests;
    private final int maxLines = 10;
    private int currentPage;
    private int maxPages;
    TextBlockClient textblock;
    private Minecraft mc;
    
    public GuiQuestLog(final EntityPlayer player) {
        this.resource = new ResourceLocation("customnpcs", "textures/gui/standardbg.png");
        this.activeQuests = new HashMap<String, List<Quest>>();
        this.categoryQuests = new HashMap<String, Quest>();
        this.selectedQuest = null;
        this.selectedCategory = "";
        this.sideButtons = new HashMap<Integer, GuiMenuSideButton>();
        this.noQuests = false;
        this.currentPage = 0;
        this.maxPages = 1;
        this.textblock = null;
        this.mc = Minecraft.func_71410_x();
        this.player = player;
        this.xSize = 280;
        this.ySize = 180;
        this.drawDefaultBackground = false;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        for (final Quest quest : PlayerQuestController.getActiveQuests(this.player)) {
            final String category = quest.category.title;
            if (!this.activeQuests.containsKey(category)) {
                this.activeQuests.put(category, new ArrayList<Quest>());
            }
            final List<Quest> list = this.activeQuests.get(category);
            list.add(quest);
        }
        this.sideButtons.clear();
        this.guiTop += 10;
        TabRegistry.updateTabValues(this.guiLeft, this.guiTop, InventoryTabQuests.class);
        TabRegistry.addTabsToList(this.field_146292_n);
        this.noQuests = false;
        if (this.activeQuests.isEmpty()) {
            this.noQuests = true;
            return;
        }
        final List<String> categories = new ArrayList<String>();
        categories.addAll(this.activeQuests.keySet());
        Collections.sort(categories, new NaturalOrderComparator());
        int i = 0;
        for (final String category2 : categories) {
            if (this.selectedCategory.isEmpty()) {
                this.selectedCategory = category2;
            }
            this.sideButtons.put(i, new GuiMenuSideButton(i, this.guiLeft - 69, this.guiTop + 2 + i * 21, 70, 22, category2));
            ++i;
        }
        this.sideButtons.get(categories.indexOf(this.selectedCategory)).active = true;
        if (this.scroll == null) {
            this.scroll = new GuiCustomScroll(this, 0);
        }
        final HashMap<String, Quest> categoryQuests = new HashMap<String, Quest>();
        for (final Quest q : this.activeQuests.get(this.selectedCategory)) {
            categoryQuests.put(q.title, q);
        }
        this.categoryQuests = categoryQuests;
        this.scroll.setList(new ArrayList<String>(categoryQuests.keySet()));
        this.scroll.setSize(134, 174);
        this.scroll.guiLeft = this.guiLeft + 5;
        this.scroll.guiTop = this.guiTop + 15;
        this.addScroll(this.scroll);
        this.addButton(new GuiButtonNextPage(1, this.guiLeft + 286, this.guiTop + 114, true));
        this.addButton(new GuiButtonNextPage(2, this.guiLeft + 144, this.guiTop + 114, false));
        this.getButton(1).field_146125_m = (this.selectedQuest != null && this.currentPage < this.maxPages - 1);
        this.getButton(2).field_146125_m = (this.selectedQuest != null && this.currentPage > 0);
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
        if (!(guibutton instanceof GuiButtonNextPage)) {
            return;
        }
        if (guibutton.field_146127_k == 1) {
            ++this.currentPage;
            this.func_73866_w_();
        }
        if (guibutton.field_146127_k == 2) {
            --this.currentPage;
            this.func_73866_w_();
        }
    }
    
    @Override
    public void func_73863_a(final int i, final int j, final float f) {
        if (this.scroll != null) {
            this.scroll.visible = !this.noQuests;
        }
        this.func_146276_q_();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.mc.field_71446_o.func_110577_a(this.resource);
        this.func_73729_b(this.guiLeft, this.guiTop, 0, 0, 252, 195);
        this.func_73729_b(this.guiLeft + 252, this.guiTop, 188, 0, 67, 195);
        super.func_73863_a(i, j, f);
        if (this.noQuests) {
            this.mc.field_71466_p.func_78276_b(I18n.func_74838_a("quest.noquests"), this.guiLeft + 84, this.guiTop + 80, CustomNpcResourceListener.DefaultTextColor);
            return;
        }
        for (final GuiMenuSideButton button : this.sideButtons.values().toArray(new GuiMenuSideButton[this.sideButtons.size()])) {
            button.func_191745_a(this.mc, i, j, f);
        }
        this.mc.field_71466_p.func_78276_b(this.selectedCategory, this.guiLeft + 5, this.guiTop + 5, CustomNpcResourceListener.DefaultTextColor);
        if (this.selectedQuest == null) {
            return;
        }
        this.drawProgress();
        this.drawQuestText();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(this.guiLeft + 148), (float)this.guiTop, 0.0f);
        GlStateManager.func_179152_a(1.24f, 1.24f, 1.24f);
        final String title = I18n.func_74838_a(this.selectedQuest.title);
        this.field_146289_q.func_78276_b(title, (130 - this.field_146289_q.func_78256_a(title)) / 2, 4, CustomNpcResourceListener.DefaultTextColor);
        GlStateManager.func_179121_F();
        this.func_73730_a(this.guiLeft + 142, this.guiLeft + 312, this.guiTop + 17, -16777216 + CustomNpcResourceListener.DefaultTextColor);
    }
    
    private void drawQuestText() {
        if (this.textblock == null) {
            return;
        }
        final int yoffset = this.guiTop + 5;
        for (int i = 0; i < 10; ++i) {
            final int index = i + this.currentPage * 10;
            if (index < this.textblock.lines.size()) {
                final String text = this.textblock.lines.get(index).func_150254_d();
                this.field_146289_q.func_78276_b(text, this.guiLeft + 142, this.guiTop + 20 + i * this.field_146289_q.field_78288_b, CustomNpcResourceListener.DefaultTextColor);
            }
        }
    }
    
    private void drawProgress() {
        final String title = I18n.func_74838_a("quest.objectives") + ":";
        this.mc.field_71466_p.func_78276_b(title, this.guiLeft + 142, this.guiTop + 130, CustomNpcResourceListener.DefaultTextColor);
        this.func_73730_a(this.guiLeft + 142, this.guiLeft + 312, this.guiTop + 140, -16777216 + CustomNpcResourceListener.DefaultTextColor);
        int yoffset = this.guiTop + 144;
        for (final IQuestObjective objective : this.selectedQuest.questInterface.getObjectives(this.player)) {
            this.mc.field_71466_p.func_78276_b("- " + objective.getText(), this.guiLeft + 142, yoffset, CustomNpcResourceListener.DefaultTextColor);
            yoffset += 10;
        }
        this.func_73730_a(this.guiLeft + 142, this.guiLeft + 312, this.guiTop + 178, -16777216 + CustomNpcResourceListener.DefaultTextColor);
        final String complete = this.selectedQuest.getNpcName();
        if (complete != null && !complete.isEmpty()) {
            this.mc.field_71466_p.func_78276_b(I18n.func_74837_a("quest.completewith", new Object[] { complete }), this.guiLeft + 142, this.guiTop + 182, CustomNpcResourceListener.DefaultTextColor);
        }
    }
    
    @Override
    public void func_73864_a(final int i, final int j, final int k) {
        super.func_73864_a(i, j, k);
        if (k == 0) {
            if (this.scroll != null) {
                this.scroll.func_73864_a(i, j, k);
            }
            for (final GuiMenuSideButton button : new ArrayList(this.sideButtons.values())) {
                if (button.func_146116_c(this.mc, i, j)) {
                    this.sideButtonPressed(button);
                }
            }
        }
    }
    
    private void sideButtonPressed(final GuiMenuSideButton button) {
        if (button.active) {
            return;
        }
        NoppesUtil.clickSound();
        this.selectedCategory = button.field_146126_j;
        this.selectedQuest = null;
        this.func_73866_w_();
    }
    
    @Override
    public void scrollClicked(final int i, final int j, final int k, final GuiCustomScroll scroll) {
        if (!scroll.hasSelected()) {
            return;
        }
        this.selectedQuest = this.categoryQuests.get(scroll.getSelected());
        this.textblock = new TextBlockClient(this.selectedQuest.getLogText(), 172, true, new Object[] { this.player });
        if (this.textblock.lines.size() > 10) {
            this.maxPages = MathHelper.func_76123_f(1.0f * this.textblock.lines.size() / 10.0f);
        }
        this.currentPage = 0;
        this.func_73866_w_();
    }
    
    @Override
    public void func_73869_a(final char c, final int i) {
        if (i == 1 || i == this.mc.field_71474_y.field_151445_Q.func_151463_i()) {
            this.mc.func_147108_a((GuiScreen)null);
            this.mc.func_71381_h();
        }
    }
    
    @Override
    public boolean func_73868_f() {
        return false;
    }
    
    @Override
    public void save() {
    }
    
    @Override
    public void scrollDoubleClicked(final String selection, final GuiCustomScroll scroll) {
    }
}
