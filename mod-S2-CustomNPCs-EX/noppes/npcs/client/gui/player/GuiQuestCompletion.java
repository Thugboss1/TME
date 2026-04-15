// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.player;

import noppes.npcs.NoppesUtilPlayer;
import noppes.npcs.constants.EnumPlayerPacket;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.text.ITextComponent;
import noppes.npcs.client.TextBlockClient;
import noppes.npcs.client.CustomNpcResourceListener;
import net.minecraft.client.renderer.GlStateManager;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.client.gui.util.GuiNpcLabel;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.api.handler.data.IQuest;
import noppes.npcs.client.gui.util.ITopButtonListener;
import noppes.npcs.client.gui.util.GuiNPCInterface;

public class GuiQuestCompletion extends GuiNPCInterface implements ITopButtonListener
{
    private IQuest quest;
    private final ResourceLocation resource;
    
    public GuiQuestCompletion(final IQuest quest) {
        this.resource = new ResourceLocation("customnpcs", "textures/gui/smallbg.png");
        this.xSize = 176;
        this.ySize = 222;
        this.quest = quest;
        this.drawDefaultBackground = false;
        this.title = "";
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        final String questTitle = I18n.func_74838_a(this.quest.getName());
        final int left = (this.xSize - this.field_146289_q.func_78256_a(questTitle)) / 2;
        this.addLabel(new GuiNpcLabel(0, questTitle, this.guiLeft + left, this.guiTop + 4));
        this.addButton(new GuiNpcButton(0, this.guiLeft + 38, this.guiTop + this.ySize - 24, 100, 20, I18n.func_74838_a("quest.complete")));
    }
    
    @Override
    public void func_73863_a(final int i, final int j, final float f) {
        this.func_146276_q_();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(this.resource);
        this.func_73729_b(this.guiLeft, this.guiTop, 0, 0, this.xSize, this.ySize);
        this.func_73730_a(this.guiLeft + 4, this.guiLeft + 170, this.guiTop + 13, -16777216 + CustomNpcResourceListener.DefaultTextColor);
        this.drawQuestText();
        super.func_73863_a(i, j, f);
    }
    
    private void drawQuestText() {
        final int xoffset = this.guiLeft + 4;
        final TextBlockClient block = new TextBlockClient(this.quest.getCompleteText(), 172, true, new Object[] { this.player });
        final int yoffset = this.guiTop + 20;
        for (int i = 0; i < block.lines.size(); ++i) {
            final String text = block.lines.get(i).func_150254_d();
            this.field_146289_q.func_78276_b(text, this.guiLeft + 4, this.guiTop + 16 + i * this.field_146289_q.field_78288_b, CustomNpcResourceListener.DefaultTextColor);
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
        if (guibutton.field_146127_k == 0) {
            NoppesUtilPlayer.sendData(EnumPlayerPacket.QuestCompletion, this.quest.getId());
            this.close();
        }
    }
    
    @Override
    public void func_73869_a(final char c, final int i) {
        if (i == 1 || this.isInventoryKey(i)) {
            this.close();
        }
    }
    
    @Override
    public void save() {
        NoppesUtilPlayer.sendData(EnumPlayerPacket.QuestCompletion, this.quest.getId());
    }
}
