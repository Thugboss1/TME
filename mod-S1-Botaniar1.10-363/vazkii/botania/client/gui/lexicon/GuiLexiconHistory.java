// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.lexicon;

import java.util.ArrayList;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.api.lexicon.ILexicon;
import net.minecraft.client.resources.I18n;
import vazkii.botania.api.lexicon.LexiconCategory;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.List;

public class GuiLexiconHistory extends GuiLexiconIndex
{
    public static final List<LexiconEntry> history;
    
    public GuiLexiconHistory() {
        super(null);
        this.title = I18n.func_135052_a("botaniamisc.historyLong", new Object[0]);
    }
    
    @Override
    void buildEntries() {
        this.entriesToDisplay.clear();
        final ILexicon lex = (ILexicon)GuiLexiconHistory.stackUsed.func_77973_b();
        for (int i = GuiLexiconHistory.history.size() - 1; i >= 0; --i) {
            final LexiconEntry entry = GuiLexiconHistory.history.get(i);
            if (lex.isKnowledgeUnlocked(GuiLexiconHistory.stackUsed, entry.getKnowledgeType()) && I18n.func_135052_a(entry.getUnlocalizedName(), new Object[0]).toLowerCase().contains(this.searchField.func_146179_b().toLowerCase().trim())) {
                this.entriesToDisplay.add(entry);
            }
        }
    }
    
    public static void visit(final LexiconEntry entry) {
        GuiLexiconHistory.history.remove(entry);
        GuiLexiconHistory.history.add(entry);
    }
    
    @Override
    public GuiLexicon copy() {
        return new GuiLexiconHistory();
    }
    
    @Override
    public void load(final NBTTagCompound cmp) {
    }
    
    @Override
    public String getNotesKey() {
        return "history";
    }
    
    static {
        history = new ArrayList<LexiconEntry>();
    }
}
