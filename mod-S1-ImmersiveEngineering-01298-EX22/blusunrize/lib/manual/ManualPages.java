// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.lib.manual;

import java.util.Collection;
import java.util.Set;
import net.minecraft.util.ResourceLocation;
import java.util.HashSet;
import net.minecraftforge.oredict.OreDictionary;
import blusunrize.lib.manual.gui.GuiButtonManualNavigation;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.CraftingManager;
import com.google.common.collect.ArrayListMultimap;
import java.util.Locale;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.util.NonNullList;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import java.util.ArrayList;
import blusunrize.lib.manual.gui.GuiButtonManualLink;
import net.minecraft.client.gui.GuiButton;
import blusunrize.lib.manual.gui.GuiManual;
import net.minecraft.item.ItemStack;
import java.util.List;

public abstract class ManualPages implements IManualPage
{
    protected ManualInstance manual;
    protected String text;
    protected String localizedText;
    protected List<ItemStack> providedItems;
    protected ItemStack highlighted;
    
    public ManualPages(final ManualInstance manual, final String text) {
        this.highlighted = ItemStack.field_190927_a;
        this.manual = manual;
        this.text = text;
    }
    
    @Override
    public void initPage(final GuiManual gui, final int x, final int y, final List<GuiButton> pageButtons) {
        this.highlighted = ItemStack.field_190927_a;
        if (this.text != null && !this.text.isEmpty()) {
            final boolean uni = this.manual.fontRenderer.func_82883_a();
            this.manual.fontRenderer.func_78264_a(true);
            this.localizedText = this.manual.formatText(this.text);
            this.localizedText = addLinks(this.manual, gui, this.localizedText, x, y, 120, pageButtons);
            if (this.localizedText == null) {
                this.localizedText = "";
            }
            this.manual.fontRenderer.func_78264_a(uni);
        }
    }
    
    @Override
    public void buttonPressed(final GuiManual gui, final GuiButton button) {
        if (button instanceof GuiButtonManualLink) {
            ((GuiButtonManualLink)button).link.changePage(gui);
        }
    }
    
    @Override
    public ManualInstance getManualHelper() {
        return this.manual;
    }
    
    @Override
    public void mouseDragged(final int x, final int y, final int clickX, final int clickY, final int mx, final int my, final int lastX, final int lastY, final int button) {
    }
    
    @Override
    public void recalculateCraftingRecipes() {
    }
    
    public void addProvidedItem(final ItemStack s) {
        if (this.providedItems == null) {
            this.providedItems = new ArrayList<ItemStack>(1);
        }
        this.providedItems.add(s);
    }
    
    @Override
    public ItemStack[] getProvidedRecipes() {
        return (this.providedItems != null) ? this.providedItems.toArray(new ItemStack[this.providedItems.size()]) : new ItemStack[0];
    }
    
    @Override
    public ItemStack getHighlightedStack() {
        return this.highlighted;
    }
    
    public static String addLinks(final ManualInstance helper, final GuiManual gui, String text, final int x, final int y, final int width, final List<GuiButton> pageButtons) {
        final List<String[]> repList = new ArrayList<String[]>();
        int overflow;
        int start;
        String rep;
        String result;
        for (overflow = 0; (start = text.indexOf("<link")) >= 0 && overflow < 50; text = text.replaceFirst(rep, result)) {
            ++overflow;
            final int end = text.indexOf(">", start);
            rep = text.substring(start, end + 1);
            final String[] segment = rep.substring(0, rep.length() - 1).split(";");
            if (segment.length < 3) {
                break;
            }
            final String page = (segment.length > 3) ? segment[3] : "0";
            final String[] resultParts = segment[2].split(" ");
            result = "";
            for (int iPart = 0; iPart < resultParts.length; ++iPart) {
                final String part = '§' + String.valueOf((char)(128 + repList.size())) + resultParts[iPart];
                repList.add(new String[] { part, segment[1], page });
                result = result + ((iPart > 0) ? " " : "") + part;
            }
        }
        final List<String> list = helper.fontRenderer.func_78271_c(text, width);
        for (final String[] rep2 : repList) {
            for (int yOff = 0; yOff < list.size(); ++yOff) {
                final String s = list.get(yOff);
                if ((start = s.indexOf(rep2[0])) >= 0) {
                    final String formatIdent = rep2[0].substring(0, 2);
                    rep2[0] = rep2[0].substring(2);
                    final int bx = helper.fontRenderer.func_78256_a(s.substring(0, start));
                    final int by = yOff * helper.fontRenderer.field_78288_b;
                    final String bkey = rep2[1];
                    final int bw = helper.fontRenderer.func_78256_a(rep2[0]);
                    int bpage = 0;
                    try {
                        bpage = Integer.parseInt(rep2[2]);
                    }
                    catch (final Exception ex) {}
                    pageButtons.add(new GuiButtonManualLink(gui, 900 + overflow, x + bx, y + by, bw, (int)(helper.fontRenderer.field_78288_b * 1.5), new ManualInstance.ManualLink(bkey, bpage), rep2[0]));
                    text = text.replaceFirst(formatIdent, "");
                    break;
                }
            }
        }
        return text;
    }
    
    public static class Text extends ManualPages
    {
        public Text(final ManualInstance manual, final String text) {
            super(manual, text);
        }
        
        @Override
        public void renderPage(final GuiManual gui, final int x, final int y, final int mx, final int my) {
            if (this.localizedText != null && !this.localizedText.isEmpty()) {
                ManualUtils.drawSplitString(this.manual.fontRenderer, this.localizedText, x, y, 120, this.manual.getTextColour());
            }
            GlStateManager.func_179147_l();
        }
        
        @Override
        public boolean listForSearch(final String searchTag) {
            return false;
        }
    }
    
    public static class Image extends ManualPages
    {
        String[] resources;
        int[][] sizing;
        
        public Image(final ManualInstance helper, final String text, final String... images) {
            super(helper, text);
            this.resources = new String[images.length];
            this.sizing = new int[images.length][4];
            for (int i = 0; i < images.length; ++i) {
                final String[] split = images[i].split(";");
                if (split.length >= 5) {
                    this.resources[i] = split[0];
                    try {
                        this.sizing[i][0] = Integer.parseInt(split[1]);
                        this.sizing[i][1] = Integer.parseInt(split[2]);
                        this.sizing[i][2] = Integer.parseInt(split[3]);
                        this.sizing[i][3] = Integer.parseInt(split[4]);
                    }
                    catch (final Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        
        @Override
        public void initPage(final GuiManual gui, final int x, final int y, final List<GuiButton> pageButtons) {
            int yOff = 0;
            for (int i = 0; i < this.resources.length; ++i) {
                if (this.resources[i] != null && !this.resources[i].isEmpty()) {
                    yOff += this.sizing[i][3] + 5;
                }
            }
            super.initPage(gui, x, y + yOff, pageButtons);
        }
        
        @Override
        public void renderPage(final GuiManual gui, final int x, final int y, final int mx, final int my) {
            int yOff = 0;
            for (int i = 0; i < this.resources.length; ++i) {
                if (this.resources[i] != null && !this.resources[i].isEmpty()) {
                    final int xOff = 60 - this.sizing[i][2] / 2;
                    gui.func_73733_a(x + xOff - 2, y + yOff - 2, x + xOff + this.sizing[i][2] + 2, y + yOff + this.sizing[i][3] + 2, -1398964, -610215);
                    gui.func_73733_a(x + xOff - 1, y + yOff - 1, x + xOff + this.sizing[i][2] + 1, y + yOff + this.sizing[i][3] + 1, -3764666, -4290492);
                    yOff += this.sizing[i][3] + 5;
                }
            }
            String lastResource = "";
            yOff = 0;
            for (int j = 0; j < this.resources.length; ++j) {
                if (this.resources[j] != null && !this.resources[j].isEmpty()) {
                    if (!this.resources[j].equals(lastResource)) {
                        ManualUtils.bindTexture(this.resources[j]);
                    }
                    final int xOff2 = 60 - this.sizing[j][2] / 2;
                    ManualUtils.drawTexturedRect(x + xOff2, y + yOff, this.sizing[j][2], this.sizing[j][3], this.sizing[j][0] / 256.0f, (this.sizing[j][0] + this.sizing[j][2]) / 256.0f, this.sizing[j][1] / 256.0f, (this.sizing[j][1] + this.sizing[j][3]) / 256.0f);
                    yOff += this.sizing[j][3] + 5;
                    lastResource = this.resources[j];
                }
            }
            if (this.localizedText != null && !this.localizedText.isEmpty()) {
                ManualUtils.drawSplitString(this.manual.fontRenderer, this.localizedText, x, y + yOff, 120, this.manual.getTextColour());
            }
        }
        
        @Override
        public boolean listForSearch(final String searchTag) {
            return false;
        }
    }
    
    public static class Table extends ManualPages
    {
        String[][] table;
        String[][] localizedTable;
        int textHeight;
        int[] bars;
        boolean horizontalBars;
        
        public Table(final ManualInstance manual, final String text, final String[][] table, final boolean horizontalBars) {
            super(manual, text);
            this.horizontalBars = false;
            this.table = table;
            this.horizontalBars = horizontalBars;
        }
        
        @Override
        public void initPage(final GuiManual gui, final int x, final int y, final List<GuiButton> pageButtons) {
            super.initPage(gui, x, y, pageButtons);
            this.manual.fontRenderer.func_78264_a(true);
            final int l = (this.localizedText != null) ? this.manual.fontRenderer.func_78271_c(this.localizedText, 120).size() : 0;
            this.textHeight = l * this.manual.fontRenderer.field_78288_b + 6;
            try {
                if (this.table != null) {
                    this.localizedTable = new String[this.table.length][];
                    this.bars = new int[1];
                    for (int i = 0; i < this.table.length; ++i) {
                        this.localizedTable[i] = new String[this.table[i].length];
                        for (int j = 0; j < this.table[i].length; ++j) {
                            if (this.table[i][j] != null) {
                                this.localizedTable[i][j] = I18n.func_135052_a(this.table[i][j], new Object[0]);
                            }
                        }
                        if (this.table[i].length - 1 > this.bars.length) {
                            final int[] newBars = new int[this.table[i].length - 1];
                            System.arraycopy(this.bars, 0, newBars, 0, this.bars.length);
                            this.bars = newBars;
                        }
                        for (int j = 0; j < this.table[i].length - 1; ++j) {
                            final int fl = this.manual.fontRenderer.func_78256_a(this.localizedTable[i][j]);
                            if (fl > this.bars[j]) {
                                this.bars[j] = fl;
                            }
                        }
                    }
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            this.manual.fontRenderer.func_78264_a(false);
        }
        
        @Override
        public void renderPage(final GuiManual gui, final int x, final int y, final int mx, final int my) {
            if (this.localizedText != null && !this.localizedText.isEmpty()) {
                ManualUtils.drawSplitString(this.manual.fontRenderer, this.localizedText, x, y, 120, this.manual.getTextColour());
            }
            if (this.localizedTable != null) {
                final int col = this.manual.getHighlightColour() | 0xFF000000;
                gui.func_73733_a(x, y + this.textHeight - 2, x + 120, y + this.textHeight - 1, col, col);
                final int[] textOff = new int[(this.bars != null) ? this.bars.length : 0];
                if (this.bars != null) {
                    int xx = x;
                    for (int i = 0; i < this.bars.length; ++i) {
                        xx += this.bars[i] + 4;
                        xx += 4;
                        textOff[i] = xx;
                    }
                }
                int yOff = 0;
                for (final String[] line : this.localizedTable) {
                    if (line != null) {
                        int height = 0;
                        for (int j = 0; j < line.length; ++j) {
                            if (line[j] != null) {
                                final int xx2 = (textOff.length > 0 && j > 0) ? textOff[j - 1] : x;
                                final int w = Math.max(10, 120 - ((j > 0) ? (textOff[j - 1] - x) : 0));
                                ManualUtils.drawSplitString(this.manual.fontRenderer, line[j], xx2, y + this.textHeight + yOff, w, this.manual.getTextColour());
                                final int l = this.manual.fontRenderer.func_78271_c(line[j], w).size();
                                if (l > height) {
                                    height = l;
                                }
                            }
                        }
                        if (this.horizontalBars) {
                            final float scale = 0.5f;
                            GlStateManager.func_179152_a(1.0f, scale, 1.0f);
                            final int barHeight = (int)((y + this.textHeight + yOff + height * this.manual.fontRenderer.field_78288_b) / scale);
                            gui.func_73733_a(x, barHeight, x + 120, barHeight + 1, this.manual.getTextColour() | 0xFF000000, this.manual.getTextColour() | 0xFF000000);
                            GlStateManager.func_179152_a(1.0f, 1.0f / scale, 1.0f);
                        }
                        yOff += height * (this.manual.fontRenderer.field_78288_b + 1);
                    }
                }
                if (this.bars != null) {
                    for (int i = 0; i < this.bars.length; ++i) {
                        gui.func_73733_a(textOff[i] - 4, y + this.textHeight - 4, textOff[i] - 3, y + this.textHeight + yOff, col, col);
                    }
                }
            }
        }
        
        @Override
        public boolean listForSearch(final String searchTag) {
            return false;
        }
    }
    
    public static class ItemDisplay extends ManualPages
    {
        NonNullList<ItemStack> stacks;
        
        static NonNullList<ItemStack> parseArray(final ItemStack... stacks) {
            final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191197_a(stacks.length, (Object)ItemStack.field_190927_a);
            for (int i = 0; i < stacks.length; ++i) {
                list.set(i, (Object)stacks[i]);
            }
            return list;
        }
        
        public ItemDisplay(final ManualInstance manual, final String text, final ItemStack... stacks) {
            this(manual, text, parseArray(stacks));
        }
        
        public ItemDisplay(final ManualInstance manual, final String text, final NonNullList<ItemStack> stacks) {
            super(manual, text);
            this.stacks = stacks;
        }
        
        @Override
        public void initPage(final GuiManual gui, final int x, final int y, final List<GuiButton> pageButtons) {
            final int length = this.stacks.size();
            int yOffset = 0;
            if (length > 0) {
                final float scale = (length > 7) ? 1.0f : ((length > 4) ? 1.5f : 2.0f);
                int line0 = (int)(8.0f / scale);
                int line2 = line0 - 1;
                int lineSum = line0 + line2;
                final int lines = length / lineSum * 2 + length % lineSum / line0 + ((length % lineSum % line0 > 0) ? 1 : 0);
                final float equalPerLine = length / (float)lines;
                line2 = (int)Math.floor(equalPerLine);
                line0 = (int)Math.ceil(equalPerLine);
                lineSum = line0 + line2;
                yOffset = lines * (int)(18.0f * scale);
            }
            super.initPage(gui, x, y + yOffset, pageButtons);
        }
        
        @Override
        public void renderPage(final GuiManual gui, final int x, final int y, final int mx, final int my) {
            GlStateManager.func_179091_B();
            RenderHelper.func_74520_c();
            this.highlighted = ItemStack.field_190927_a;
            int yOffset = 0;
            final int length = this.stacks.size();
            if (length > 0) {
                final float scale = (length > 8) ? 1.0f : ((length > 3) ? 1.5f : 2.0f);
                int line0 = (int)(7.5 / scale);
                int line2 = line0 - 1;
                int lineSum = line0 + line2;
                final int lines = length / lineSum * 2 + length % lineSum / line0 + ((length % lineSum % line0 > 0) ? 1 : 0);
                final float equalPerLine = length / (float)lines;
                line2 = (int)Math.floor(equalPerLine);
                line0 = (int)Math.ceil(equalPerLine);
                lineSum = line0 + line2;
                final int lastLines = length % lineSum;
                final int lastLine = (lastLines == line0) ? line0 : ((lastLines == 0) ? line2 : (lastLines % line0));
                GlStateManager.func_179152_a(scale, scale, scale);
                yOffset = lines * (int)(18.0f * scale);
                for (int line3 = 0; line3 < lines; ++line3) {
                    int perLine = (line3 == lines - 1) ? lastLine : ((line3 % 2 == 0) ? line0 : line2);
                    if (line3 == 0 && perLine > length) {
                        perLine = length;
                    }
                    final int w2 = perLine * (int)(18.0f * scale) / 2;
                    for (int i = 0; i < perLine; ++i) {
                        final int item = line3 / 2 * lineSum + line3 % 2 * line0 + i;
                        if (item >= length) {
                            break;
                        }
                        final int xx = x + 60 - w2 + (int)(i * 18 * scale);
                        final int yy = y + ((lines < 2) ? 4 : 0) + line3 * (int)(18.0f * scale);
                        ManualUtils.renderItem().func_180450_b((ItemStack)this.stacks.get(item), (int)(xx / scale), (int)(yy / scale));
                        if (mx >= xx && mx < xx + 16.0f * scale && my >= yy && my < yy + 16.0f * scale) {
                            this.highlighted = (ItemStack)this.stacks.get(item);
                        }
                    }
                }
                GlStateManager.func_179152_a(1.0f / scale, 1.0f / scale, 1.0f / scale);
            }
            RenderHelper.func_74518_a();
            GlStateManager.func_179101_C();
            GlStateManager.func_179147_l();
            if (this.localizedText != null && !this.localizedText.isEmpty()) {
                ManualUtils.drawSplitString(this.manual.fontRenderer, this.localizedText, x, y + yOffset, 120, this.manual.getTextColour());
            }
            this.manual.fontRenderer.func_78264_a(false);
            if (!this.highlighted.func_190926_b()) {
                gui.func_146285_a(this.highlighted, mx, my);
            }
            RenderHelper.func_74518_a();
        }
        
        @Override
        public boolean listForSearch(final String searchTag) {
            for (final ItemStack stack : this.stacks) {
                if (stack.func_82833_r().toLowerCase(Locale.ENGLISH).contains(searchTag)) {
                    return true;
                }
            }
            return false;
        }
    }
    
    public static class Crafting extends ManualPages
    {
        Object[] stacks;
        ArrayListMultimap<Object, PositionedItemStack[]> recipes;
        int[] recipePage;
        int[] yOff;
        
        public Crafting(final ManualInstance manual, final String text, final Object... stacks) {
            super(manual, text);
            this.recipes = (ArrayListMultimap<Object, PositionedItemStack[]>)ArrayListMultimap.create();
            this.stacks = stacks;
            this.recipePage = new int[stacks.length];
            this.yOff = new int[stacks.length];
            this.recalculateCraftingRecipes();
        }
        
        @Override
        public void recalculateCraftingRecipes() {
            this.recipes.clear();
            for (final IRecipe recipe : CraftingManager.field_193380_a) {
                for (int iStack = 0; iStack < this.stacks.length; ++iStack) {
                    final Object stack = this.stacks[iStack];
                    if (stack instanceof ItemStack[]) {
                        for (final ItemStack subStack : (ItemStack[])stack) {
                            this.checkRecipe(recipe, stack, subStack, iStack);
                        }
                    }
                    else {
                        this.checkRecipe(recipe, stack, stack, iStack);
                    }
                }
            }
            if (this.providedItems != null) {
                this.providedItems.clear();
            }
            for (final Object stack2 : this.stacks) {
                if (stack2 instanceof ItemStack) {
                    this.addProvidedItem((ItemStack)stack2);
                }
                else if (stack2 instanceof ItemStack[]) {
                    for (final ItemStack subStack2 : (ItemStack[])stack2) {
                        this.addProvidedItem(subStack2);
                    }
                }
            }
        }
        
        void checkRecipe(final IRecipe rec, final Object key, final Object stack, final int iStack) {
            if (!rec.func_77571_b().func_190926_b() && ManualUtils.stackMatchesObject(rec.func_77571_b(), stack)) {
                final NonNullList<Ingredient> ingredientsPre = (NonNullList<Ingredient>)rec.func_192400_c();
                int w;
                int h;
                if (rec instanceof ShapelessRecipes || rec instanceof ShapelessOreRecipe) {
                    w = ((ingredientsPre.size() > 6) ? 3 : ((ingredientsPre.size() > 1) ? 2 : 1));
                    h = ((ingredientsPre.size() > 4) ? 3 : ((ingredientsPre.size() > 2) ? 2 : 1));
                }
                else if (rec instanceof ShapedOreRecipe) {
                    w = ((ShapedOreRecipe)rec).getWidth();
                    h = ((ShapedOreRecipe)rec).getHeight();
                }
                else {
                    if (!(rec instanceof ShapedRecipes)) {
                        return;
                    }
                    w = ((ShapedRecipes)rec).field_77576_b;
                    h = ((ShapedRecipes)rec).field_77577_c;
                }
                final PositionedItemStack[] pIngredients = new PositionedItemStack[ingredientsPre.size() + 1];
                final int xBase = (120 - (w + 2) * 18) / 2;
                for (int hh = 0; hh < h; ++hh) {
                    for (int ww = 0; ww < w; ++ww) {
                        if (hh * w + ww < ingredientsPre.size()) {
                            pIngredients[hh * w + ww] = new PositionedItemStack(ingredientsPre.get(hh * w + ww), xBase + ww * 18, hh * 18);
                        }
                    }
                }
                pIngredients[pIngredients.length - 1] = new PositionedItemStack(rec.func_77571_b(), xBase + w * 18 + 18, (int)(h / 2.0f * 18.0f) - 8);
                this.recipes.put(key, (Object)pIngredients);
                if (h * 18 > this.yOff[iStack]) {
                    this.yOff[iStack] = h * 18;
                }
            }
        }
        
        @Override
        public void initPage(final GuiManual gui, final int x, final int y, final List<GuiButton> pageButtons) {
            int i = 1;
            int yyOff = 0;
            for (final Object stack : this.stacks) {
                if (this.recipes.get(stack).size() > 1) {
                    pageButtons.add(new GuiButtonManualNavigation(gui, 100 * i + 0, x - 2, y + yyOff + this.yOff[i - 1] / 2 - 3, 8, 10, 0));
                    pageButtons.add(new GuiButtonManualNavigation(gui, 100 * i + 1, x + 122 - 16, y + yyOff + this.yOff[i - 1] / 2 - 3, 8, 10, 1));
                }
                if (this.recipes.get(stack).size() > 0) {
                    yyOff += this.yOff[i - 1] + 8;
                }
                ++i;
            }
            super.initPage(gui, x, y + yyOff - 2, pageButtons);
        }
        
        @Override
        public void renderPage(final GuiManual gui, final int x, final int y, final int mx, final int my) {
            GlStateManager.func_179091_B();
            RenderHelper.func_74520_c();
            int totalYOff = 0;
            this.highlighted = ItemStack.field_190927_a;
            for (int i = 0; i < this.stacks.length; ++i) {
                final Object stack = this.stacks[i];
                final List<PositionedItemStack[]> rList = this.recipes.get(stack);
                if (!rList.isEmpty() && this.recipePage[i] >= 0 && this.recipePage[i] < this.recipes.size()) {
                    int maxX = 0;
                    for (final PositionedItemStack pstack : rList.get(this.recipePage[i])) {
                        if (pstack != null) {
                            if (pstack.x > maxX) {
                                maxX = pstack.x;
                            }
                            gui.func_73733_a(x + pstack.x, y + totalYOff + pstack.y, x + pstack.x + 16, y + totalYOff + pstack.y + 16, 862348902, 862348902);
                        }
                    }
                    ManualUtils.bindTexture(this.manual.texture);
                    ManualUtils.drawTexturedRect(x + maxX - 17, y + totalYOff + this.yOff[i] / 2 - 5, 16, 10, 0.0, 0.0625, 0.8828125, 0.921875);
                    totalYOff += this.yOff[i] + 8;
                }
            }
            totalYOff = 0;
            GlStateManager.func_179109_b(0.0f, 0.0f, 300.0f);
            final boolean uni = this.manual.fontRenderer.func_82883_a();
            this.manual.fontRenderer.func_78264_a(false);
            for (int j = 0; j < this.stacks.length; ++j) {
                final Object stack2 = this.stacks[j];
                final List<PositionedItemStack[]> rList2 = this.recipes.get(stack2);
                if (!rList2.isEmpty() && this.recipePage[j] >= 0 && this.recipePage[j] < this.recipes.size()) {
                    for (final PositionedItemStack pstack : rList2.get(this.recipePage[j])) {
                        if (pstack != null && !pstack.getStack().func_190926_b()) {
                            ManualUtils.renderItem().func_180450_b(pstack.getStack(), x + pstack.x, y + totalYOff + pstack.y);
                            ManualUtils.renderItem().func_180453_a(this.manual.fontRenderer, pstack.getStack(), x + pstack.x, y + totalYOff + pstack.y, (String)null);
                            if (mx >= x + pstack.x && mx < x + pstack.x + 16 && my >= y + totalYOff + pstack.y && my < y + totalYOff + pstack.y + 16) {
                                this.highlighted = pstack.getStack();
                            }
                        }
                    }
                    totalYOff += this.yOff[j] + 8;
                }
            }
            GlStateManager.func_179109_b(0.0f, 0.0f, -300.0f);
            GlStateManager.func_179101_C();
            GlStateManager.func_179147_l();
            RenderHelper.func_74518_a();
            this.manual.fontRenderer.func_78264_a(uni);
            if (this.localizedText != null && !this.localizedText.isEmpty()) {
                ManualUtils.drawSplitString(this.manual.fontRenderer, this.localizedText, x, y + totalYOff - 2, 120, this.manual.getTextColour());
            }
            this.manual.fontRenderer.func_78264_a(false);
            if (!this.highlighted.func_190926_b()) {
                gui.func_146285_a(this.highlighted, mx, my);
            }
            GlStateManager.func_179147_l();
            RenderHelper.func_74518_a();
        }
        
        @Override
        public void buttonPressed(final GuiManual gui, final GuiButton button) {
            super.buttonPressed(gui, button);
            final int r = button.field_146127_k / 100 - 1;
            if (r >= 0 && r < this.stacks.length) {
                if (button.field_146127_k % 100 == 0) {
                    final int[] recipePage = this.recipePage;
                    final int n = r;
                    --recipePage[n];
                }
                else {
                    final int[] recipePage2 = this.recipePage;
                    final int n2 = r;
                    ++recipePage2[n2];
                }
                if (this.recipePage[r] >= this.recipes.get(this.stacks[r]).size()) {
                    this.recipePage[r] = 0;
                }
                if (this.recipePage[r] < 0) {
                    this.recipePage[r] = this.recipes.get(this.stacks[r]).size() - 1;
                }
            }
        }
        
        @Override
        public boolean listForSearch(final String searchTag) {
            for (final Object stack : this.stacks) {
                if (stack instanceof ItemStack[]) {
                    for (final ItemStack subStack : (ItemStack[])stack) {
                        if (subStack.func_82833_r().toLowerCase(Locale.ENGLISH).contains(searchTag)) {
                            return true;
                        }
                    }
                }
                else if (stack instanceof ItemStack) {
                    if (((ItemStack)stack).func_82833_r().toLowerCase(Locale.ENGLISH).contains(searchTag)) {
                        return true;
                    }
                }
                else if (stack instanceof String && ManualUtils.isExistingOreName((String)stack)) {
                    for (final ItemStack subStack2 : OreDictionary.getOres((String)stack)) {
                        if (subStack2.func_82833_r().toLowerCase(Locale.ENGLISH).contains(searchTag)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
    }
    
    public static class CraftingMulti extends ManualPages
    {
        Object[] stacks;
        ArrayList<PositionedItemStack[]> recipes;
        int recipePage;
        int yOff;
        
        public CraftingMulti(final ManualInstance manual, final String text, final Object... stacks) {
            super(manual, text);
            this.recipes = new ArrayList<PositionedItemStack[]>();
            this.stacks = stacks;
            this.recalculateCraftingRecipes();
        }
        
        @Override
        public void recalculateCraftingRecipes() {
            this.recipes.clear();
            final Set<Integer> searchCrafting = new HashSet<Integer>();
            if (this.providedItems != null) {
                this.providedItems.clear();
            }
            for (int iStack = 0; iStack < this.stacks.length; ++iStack) {
                if (this.stacks[iStack] instanceof PositionedItemStack[]) {
                    for (final PositionedItemStack[] array2 : (PositionedItemStack[][])this.stacks) {
                        final PositionedItemStack[] pisA = array2;
                        for (final PositionedItemStack pis : array2) {
                            if (pis != null && pis.y + 18 > this.yOff) {
                                this.yOff = pis.y + 18;
                            }
                        }
                        this.recipes.add(pisA);
                    }
                }
                else if (this.stacks[iStack] instanceof ResourceLocation) {
                    final IRecipe recipe = CraftingManager.func_193373_a((ResourceLocation)this.stacks[iStack]);
                    if (recipe != null) {
                        this.handleRecipe(recipe, iStack);
                    }
                }
                else {
                    searchCrafting.add(iStack);
                    if (this.stacks[iStack] instanceof ItemStack) {
                        this.addProvidedItem((ItemStack)this.stacks[iStack]);
                    }
                }
            }
            if (!searchCrafting.isEmpty()) {
                for (final IRecipe recipe : CraftingManager.field_193380_a) {
                    for (final int iStack2 : searchCrafting) {
                        if (!recipe.func_77571_b().func_190926_b() && ManualUtils.stackMatchesObject(recipe.func_77571_b(), this.stacks[iStack2])) {
                            this.handleRecipe(recipe, iStack2);
                        }
                    }
                }
            }
        }
        
        private void handleRecipe(final IRecipe recipe, final int iStack) {
            final NonNullList<Ingredient> ingredientsPre = (NonNullList<Ingredient>)recipe.func_192400_c();
            int w;
            int h;
            if (recipe instanceof ShapelessRecipes || recipe instanceof ShapelessOreRecipe) {
                w = ((ingredientsPre.size() > 6) ? 3 : ((ingredientsPre.size() > 1) ? 2 : 1));
                h = ((ingredientsPre.size() > 4) ? 3 : ((ingredientsPre.size() > 2) ? 2 : 1));
            }
            else if (recipe instanceof ShapedOreRecipe) {
                w = ((ShapedOreRecipe)recipe).getWidth();
                h = ((ShapedOreRecipe)recipe).getHeight();
            }
            else {
                if (!(recipe instanceof ShapedRecipes)) {
                    return;
                }
                w = ((ShapedRecipes)recipe).func_192403_f();
                h = ((ShapedRecipes)recipe).func_192404_g();
            }
            final PositionedItemStack[] pIngredients = new PositionedItemStack[ingredientsPre.size() + 1];
            final int xBase = (120 - (w + 2) * 18) / 2;
            for (int hh = 0; hh < h; ++hh) {
                for (int ww = 0; ww < w; ++ww) {
                    if (hh * w + ww < ingredientsPre.size()) {
                        pIngredients[hh * w + ww] = new PositionedItemStack(ingredientsPre.get(hh * w + ww), xBase + ww * 18, hh * 18);
                    }
                }
            }
            pIngredients[pIngredients.length - 1] = new PositionedItemStack(recipe.func_77571_b(), xBase + w * 18 + 18, (int)(h / 2.0f * 18.0f) - 8);
            if (iStack < this.recipes.size()) {
                this.recipes.add(iStack, pIngredients);
            }
            else {
                this.recipes.add(pIngredients);
            }
            if (h * 18 > this.yOff) {
                this.yOff = h * 18;
            }
        }
        
        @Override
        public void initPage(final GuiManual gui, final int x, final int y, final List<GuiButton> pageButtons) {
            if (this.recipes.size() > 1) {
                pageButtons.add(new GuiButtonManualNavigation(gui, 100, x - 2, y + this.yOff / 2 - 3, 8, 10, 0));
                pageButtons.add(new GuiButtonManualNavigation(gui, 101, x + 122 - 16, y + this.yOff / 2 - 3, 8, 10, 1));
            }
            super.initPage(gui, x, y + this.yOff + 2, pageButtons);
        }
        
        @Override
        public void renderPage(final GuiManual gui, final int x, final int y, final int mx, final int my) {
            GlStateManager.func_179091_B();
            RenderHelper.func_74520_c();
            this.highlighted = ItemStack.field_190927_a;
            if (!this.recipes.isEmpty() && this.recipePage >= 0 && this.recipePage < this.recipes.size()) {
                int maxX = 0;
                for (final PositionedItemStack pstack : this.recipes.get(this.recipePage)) {
                    if (pstack != null) {
                        if (pstack.x > maxX) {
                            maxX = pstack.x;
                        }
                        gui.func_73733_a(x + pstack.x, y + pstack.y, x + pstack.x + 16, y + pstack.y + 16, 862348902, 862348902);
                    }
                }
                ManualUtils.bindTexture(this.manual.texture);
                ManualUtils.drawTexturedRect(x + maxX - 17, y + this.yOff / 2 - 5, 16, 10, 0.0, 0.0625, 0.8828125, 0.921875);
            }
            GlStateManager.func_179109_b(0.0f, 0.0f, 300.0f);
            final boolean uni = this.manual.fontRenderer.func_82883_a();
            this.manual.fontRenderer.func_78264_a(false);
            if (!this.recipes.isEmpty() && this.recipePage >= 0 && this.recipePage < this.recipes.size()) {
                for (final PositionedItemStack pstack : this.recipes.get(this.recipePage)) {
                    if (pstack != null && !pstack.getStack().func_190926_b()) {
                        ManualUtils.renderItem().func_180450_b(pstack.getStack(), x + pstack.x, y + pstack.y);
                        ManualUtils.renderItem().func_180453_a(this.manual.fontRenderer, pstack.getStack(), x + pstack.x, y + pstack.y, (String)null);
                        if (mx >= x + pstack.x && mx < x + pstack.x + 16 && my >= y + pstack.y && my < y + pstack.y + 16) {
                            this.highlighted = pstack.getStack();
                        }
                    }
                }
            }
            GlStateManager.func_179109_b(0.0f, 0.0f, -300.0f);
            GlStateManager.func_179101_C();
            GlStateManager.func_179147_l();
            RenderHelper.func_74518_a();
            this.manual.fontRenderer.func_78264_a(uni);
            if (this.localizedText != null && !this.localizedText.isEmpty()) {
                ManualUtils.drawSplitString(this.manual.fontRenderer, this.localizedText, x, y + this.yOff + 2, 120, this.manual.getTextColour());
            }
            this.manual.fontRenderer.func_78264_a(false);
            if (!this.highlighted.func_190926_b()) {
                gui.func_146285_a(this.highlighted, mx, my);
            }
            GlStateManager.func_179147_l();
            RenderHelper.func_74518_a();
        }
        
        @Override
        public void buttonPressed(final GuiManual gui, final GuiButton button) {
            super.buttonPressed(gui, button);
            if (button.field_146127_k % 100 == 0) {
                --this.recipePage;
            }
            else {
                ++this.recipePage;
            }
            if (this.recipePage >= this.recipes.size()) {
                this.recipePage = 0;
            }
            if (this.recipePage < 0) {
                this.recipePage = this.recipes.size() - 1;
            }
        }
        
        @Override
        public boolean listForSearch(final String searchTag) {
            for (final PositionedItemStack[] array : this.recipes) {
                final PositionedItemStack[] recipe = array;
                for (final PositionedItemStack stack : array) {
                    if (stack.stack instanceof ItemStack[]) {
                        for (final ItemStack subStack : (ItemStack[])stack.stack) {
                            if (subStack.func_82833_r().toLowerCase(Locale.ENGLISH).contains(searchTag)) {
                                return true;
                            }
                        }
                    }
                    else if (stack.stack instanceof List) {
                        for (final ItemStack subStack2 : (List)stack.stack) {
                            if (subStack2.func_82833_r().toLowerCase(Locale.ENGLISH).contains(searchTag)) {
                                return true;
                            }
                        }
                    }
                    else if (stack.stack instanceof ItemStack) {
                        if (((ItemStack)stack.stack).func_82833_r().toLowerCase(Locale.ENGLISH).contains(searchTag)) {
                            return true;
                        }
                    }
                    else if (stack.stack instanceof String && ManualUtils.isExistingOreName((String)stack.stack)) {
                        for (final ItemStack subStack2 : OreDictionary.getOres((String)stack.stack)) {
                            if (subStack2.func_82833_r().toLowerCase(Locale.ENGLISH).contains(searchTag)) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }
    }
    
    public static class PositionedItemStack
    {
        public Object stack;
        public int x;
        public int y;
        public ArrayList<ItemStack> displayList;
        
        public PositionedItemStack(final Object stack, final int x, final int y) {
            this.stack = stack;
            this.x = x;
            this.y = y;
        }
        
        public ItemStack getStack() {
            if (this.displayList == null) {
                this.displayList = new ArrayList<ItemStack>();
                if (this.stack instanceof ItemStack) {
                    if (((ItemStack)this.stack).func_77952_i() == 32767) {
                        final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                        ((ItemStack)this.stack).func_77973_b().func_150895_a(((ItemStack)this.stack).func_77973_b().func_77640_w(), (NonNullList)list);
                        if (list.size() > 0) {
                            this.displayList.addAll((Collection<? extends ItemStack>)list);
                        }
                    }
                    else {
                        this.displayList.add((ItemStack)this.stack);
                    }
                }
                else if (this.stack instanceof Ingredient) {
                    for (final ItemStack subStack : ((Ingredient)this.stack).func_193365_a()) {
                        if (subStack.func_77952_i() == 32767) {
                            final NonNullList<ItemStack> list2 = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                            subStack.func_77973_b().func_150895_a(subStack.func_77973_b().func_77640_w(), (NonNullList)list2);
                            if (list2.size() > 0) {
                                this.displayList.addAll((Collection<? extends ItemStack>)list2);
                            }
                        }
                        else {
                            this.displayList.add(subStack);
                        }
                    }
                }
                else if (this.stack instanceof List && !((List)this.stack).isEmpty()) {
                    for (final ItemStack subStack2 : (List)this.stack) {
                        if (subStack2.func_77952_i() == 32767) {
                            final NonNullList<ItemStack> list3 = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                            subStack2.func_77973_b().func_150895_a(subStack2.func_77973_b().func_77640_w(), (NonNullList)list3);
                            if (list3.size() <= 0) {
                                continue;
                            }
                            this.displayList.addAll((Collection<? extends ItemStack>)list3);
                        }
                        else {
                            this.displayList.add(subStack2);
                        }
                    }
                }
            }
            if (this.displayList == null || this.displayList.isEmpty()) {
                return ItemStack.field_190927_a;
            }
            final int perm = (int)(System.nanoTime() / 1000000000L % this.displayList.size());
            return this.displayList.get(perm);
        }
    }
}
