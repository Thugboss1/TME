// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.lexicon;

import java.io.IOException;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.text.TextFormatting;
import java.util.Iterator;
import vazkii.botania.client.gui.lexicon.button.GuiButtonChallengeIcon;
import vazkii.botania.client.challenge.Challenge;
import vazkii.botania.client.challenge.ModChallenges;
import java.util.List;
import vazkii.botania.client.challenge.EnumChallengeLevel;
import vazkii.botania.client.gui.lexicon.button.GuiButtonBack;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiButton;

public class GuiLexiconChallengesList extends GuiLexicon implements IParented
{
    private GuiLexicon parent;
    private GuiButton backButton;
    
    public GuiLexiconChallengesList() {
        this.parent = new GuiLexicon();
        this.title = I18n.func_135052_a("botaniamisc.challenges", new Object[0]);
    }
    
    @Override
    public void onInitGui() {
        super.onInitGui();
        this.title = I18n.func_135052_a("botaniamisc.challenges", new Object[0]);
        this.field_146292_n.add(this.backButton = new GuiButtonBack(12, this.left + 73 - 8, this.top + 180 + 2));
        final int perline = 6;
        int i = 13;
        int y = this.top + 20;
        for (final EnumChallengeLevel level : EnumChallengeLevel.class.getEnumConstants()) {
            int j = 0;
            for (final Challenge c : ModChallenges.challenges.get(level)) {
                this.field_146292_n.add(new GuiButtonChallengeIcon(i, this.left + 20 + j % perline * 18, y + j / perline * 17, c));
                ++i;
                ++j;
            }
            y += 44;
        }
    }
    
    @Override
    public void drawScreenAfterScale(final int xCoord, final int yCoord, final float newPartialTicks) {
        super.drawScreenAfterScale(xCoord, yCoord, newPartialTicks);
        final boolean unicode = this.field_146289_q.func_82883_a();
        this.field_146289_q.func_78264_a(true);
        for (final EnumChallengeLevel level : EnumChallengeLevel.class.getEnumConstants()) {
            final List<Challenge> list = ModChallenges.challenges.get(level);
            int complete = 0;
            for (final Challenge c : list) {
                if (c.complete) {
                    ++complete;
                }
            }
            this.field_146289_q.func_78276_b(TextFormatting.BOLD + I18n.func_135052_a(level.getName(), new Object[0]) + TextFormatting.RESET + " (" + complete + "/" + list.size() + ")", this.left + 20, this.top + 11 + level.ordinal() * 44, 0);
        }
        this.field_146289_q.func_78264_a(unicode);
    }
    
    @Override
    protected void func_73869_a(final char par1, final int par2) throws IOException {
        if (par2 == 14 && !GuiLexiconChallengesList.notesEnabled) {
            this.back();
        }
        else if (par2 == 199) {
            this.field_146297_k.func_147108_a((GuiScreen)new GuiLexicon());
            ClientTickHandler.notifyPageChange();
        }
        super.func_73869_a(par1, par2);
    }
    
    protected void func_73864_a(final int par1, final int par2, final int par3) throws IOException {
        super.func_73864_a(par1, par2, par3);
        if (par3 == 1) {
            this.back();
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton par1GuiButton) {
        if (par1GuiButton.field_146127_k >= 1337) {
            super.func_146284_a(par1GuiButton);
        }
        else if (par1GuiButton.field_146127_k == 12) {
            this.field_146297_k.func_147108_a((GuiScreen)this.parent);
            ClientTickHandler.notifyPageChange();
        }
        else if (par1GuiButton instanceof GuiButtonChallengeIcon) {
            final GuiButtonChallengeIcon cbutton = (GuiButtonChallengeIcon)par1GuiButton;
            this.field_146297_k.func_147108_a((GuiScreen)new GuiLexiconChallenge(this, cbutton.challenge));
        }
        else if (par1GuiButton.field_146127_k == 1336) {
            GuiLexiconChallengesList.notesEnabled = !GuiLexiconChallengesList.notesEnabled;
        }
    }
    
    private void back() {
        if (this.backButton.field_146124_l) {
            this.func_146284_a(this.backButton);
            this.backButton.func_146113_a(this.field_146297_k.func_147118_V());
        }
    }
    
    @Override
    public void setParent(final GuiLexicon gui) {
        this.parent = gui;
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
    boolean isChallenge() {
        return true;
    }
    
    @Override
    boolean isCategoryIndex() {
        return false;
    }
    
    @Override
    public GuiLexicon copy() {
        return new GuiLexiconChallengesList();
    }
    
    @Override
    public String getNotesKey() {
        return "challengelist";
    }
}
