// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.lexicon;

import vazkii.botania.client.challenge.ModChallenges;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.client.core.handler.PersistentVariableHelper;
import java.io.IOException;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.gui.GuiScreen;
import vazkii.botania.common.lexicon.page.PageText;
import vazkii.botania.common.item.ModItems;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import vazkii.botania.client.gui.lexicon.button.GuiButtonBack;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiButton;
import vazkii.botania.client.challenge.Challenge;

public class GuiLexiconChallenge extends GuiLexicon implements IParented
{
    private static final String TAG_CHALLENGE = "challenge";
    private Challenge challenge;
    private GuiLexicon parent;
    private GuiButton backButton;
    private GuiButton completeButton;
    
    public GuiLexiconChallenge(final GuiLexicon parent, final Challenge challenge) {
        this.parent = parent;
        this.challenge = challenge;
        this.setTitle();
    }
    
    private void setTitle() {
        this.title = ((this.challenge == null) ? "(null)" : I18n.func_135052_a(this.challenge.unlocalizedName, new Object[0]));
    }
    
    @Override
    public void onInitGui() {
        super.onInitGui();
        this.setTitle();
        this.field_146292_n.add(this.backButton = new GuiButtonBack(12, this.left + 73 - 8, this.top + 180 + 2));
        this.field_146292_n.add(this.completeButton = new GuiButton(13, this.left + 20, this.top + 180 - 35, 106, 20, ""));
        this.setCompleteButtonTitle();
    }
    
    @Override
    public void drawScreenAfterScale(final int xCoord, final int yCoord, final float newPartialTicks) {
        super.drawScreenAfterScale(xCoord, yCoord, newPartialTicks);
        RenderHelper.func_74520_c();
        GlStateManager.func_179091_B();
        this.field_146297_k.func_175599_af().func_175042_a(this.challenge.icon, this.left + 18, this.top + 15);
        RenderHelper.func_74518_a();
        GlStateManager.func_179147_l();
        final boolean unicode = this.field_146289_q.func_82883_a();
        this.field_146289_q.func_78264_a(true);
        this.field_146289_q.func_78276_b(TextFormatting.BOLD + I18n.func_135052_a(this.challenge.unlocalizedName, new Object[0]), this.left + 38, this.top + 13, 0);
        this.field_146289_q.func_78276_b(I18n.func_135052_a(this.challenge.level.getName(), new Object[0]) + ((this.challenge.icon.func_77973_b() == ModItems.rune) ? "+" : "") + " / " + (this.challenge.complete ? TextFormatting.DARK_GREEN : TextFormatting.DARK_RED) + I18n.func_135052_a(this.challenge.complete ? "botaniamisc.completed" : "botaniamisc.notCompleted", new Object[0]), this.left + 38, this.top + 23, 0);
        final int width = 116;
        final int x = this.left + 16;
        final int y = this.top + 28;
        PageText.renderText(x, y, width, 180, this.challenge.unlocalizedName + ".desc");
        this.field_146289_q.func_78264_a(unicode);
    }
    
    @Override
    protected void func_73869_a(final char par1, final int par2) throws IOException {
        if (par2 == 14 && !GuiLexiconChallenge.notesEnabled) {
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
        else if (par1GuiButton.field_146127_k == 13) {
            this.challenge.complete = !this.challenge.complete;
            this.setCompleteButtonTitle();
            PersistentVariableHelper.saveSafe();
        }
        else if (par1GuiButton.field_146127_k == 1336) {
            GuiLexiconChallenge.notesEnabled = !GuiLexiconChallenge.notesEnabled;
        }
    }
    
    private void setCompleteButtonTitle() {
        this.completeButton.field_146126_j = I18n.func_135052_a(this.challenge.complete ? "botaniamisc.markNotCompleted" : "botaniamisc.markCompleted", new Object[0]);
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
        return new GuiLexiconChallenge(this.parent, this.challenge);
    }
    
    @Override
    public void serialize(final NBTTagCompound cmp) {
        super.serialize(cmp);
        cmp.func_74778_a("challenge", this.challenge.unlocalizedName);
    }
    
    @Override
    public void load(final NBTTagCompound cmp) {
        super.load(cmp);
        final String challengeName = cmp.func_74779_i("challenge");
        this.challenge = ModChallenges.challengeLookup.get(challengeName);
        this.setTitle();
    }
    
    @Override
    public String getNotesKey() {
        return "challenge_" + this.challenge.unlocalizedName;
    }
}
