// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.toolconfig;

import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import java.io.IOException;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.brandon3055.draconicevolution.network.PacketContributor;
import com.brandon3055.draconicevolution.DraconicEvolution;
import com.brandon3055.draconicevolution.api.itemconfig.IConfigurableItem;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import java.util.List;
import java.util.Arrays;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.gui.inventory.GuiInventory;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import com.brandon3055.draconicevolution.handlers.ContributorHandler;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.inventory.PlayerSlot;
import net.minecraft.item.ItemStack;
import com.brandon3055.brandonscore.client.gui.ButtonColourRect;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.GuiScreen;

public class GuiToolConfig extends GuiScreen
{
    private EntityPlayer player;
    private ToolButton[] armor;
    private ToolButton[] inventory;
    private ToolButton[] offHand;
    private ButtonColourRect configButton;
    
    public GuiToolConfig(final EntityPlayer player) {
        this.player = player;
        this.armor = new ToolButton[player.field_71071_by.field_70460_b.size()];
        this.inventory = new ToolButton[player.field_71071_by.field_70462_a.size()];
        this.offHand = new ToolButton[player.field_71071_by.field_184439_c.size()];
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        final int centerX = this.field_146294_l / 2;
        final int centerY = 40 + this.field_146295_m / 2;
        this.field_146292_n.clear();
        int id = 0;
        for (int i = 0; i < this.player.field_71071_by.field_70460_b.size(); ++i) {
            final ItemStack stack = (ItemStack)this.player.field_71071_by.field_70460_b.get(i);
            final int x = -81 + centerX;
            final int y = -52 + centerY - i * 18;
            this.field_146292_n.add(this.armor[i] = new ToolButton(id, x, y, 18, 18, stack, new PlayerSlot(i, PlayerSlot.EnumInvCategory.ARMOR)));
            ++id;
        }
        for (int i = 0; i < this.player.field_71071_by.field_70462_a.size(); ++i) {
            final ItemStack stack = (ItemStack)this.player.field_71071_by.field_70462_a.get(i);
            final int x = -81 + centerX + i % 9 * 18;
            int y;
            if (i < 9) {
                y = centerY + 31;
            }
            else {
                y = centerY - 24 + (i / 9 - 1) * 18;
            }
            this.field_146292_n.add(this.inventory[i] = new ToolButton(id, x, y, 18, 18, stack, new PlayerSlot(i, PlayerSlot.EnumInvCategory.MAIN)));
            ++id;
        }
        for (int i = 0; i < this.player.field_71071_by.field_184439_c.size(); ++i) {
            final ItemStack stack = (ItemStack)this.player.field_71071_by.field_184439_c.get(i);
            final int x = 24 + centerX;
            final int y = -52 + centerY + i * 18;
            this.field_146292_n.add(this.offHand[i] = new ToolButton(id, x, y, 18, 18, stack, new PlayerSlot(i, PlayerSlot.EnumInvCategory.OFF_HAND)));
            ++id;
        }
        this.field_146292_n.add(this.configButton = new ButtonColourRect(id, I18n.func_135052_a("gui.de.toolConfig.hud.txt", new Object[0]), centerX + 23, centerY - 107, 59, 16, -2013265920, -12320666, -16738048));
        if (ContributorHandler.contributors.containsKey(this.player.func_70005_c_())) {
            final ContributorHandler.Contributor contributor = ContributorHandler.contributors.get(this.player.func_70005_c_());
            if (!contributor.isUserValid(this.player)) {
                return;
            }
            if (contributor.hasWings) {
                this.field_146292_n.add(new ButtonColourRect(44, "Contributor Wings: " + (contributor.contributorWingsEnabled ? "Enabled" : "Disabled"), centerX - 240, centerY - 100, 150, 20, -2013265920, -12320666, -16738048));
            }
            if (contributor.isPatreonSupporter) {
                this.field_146292_n.add(new ButtonColourRect(45, "Patreon Badge: " + (contributor.patreonBadgeEnabled ? "Enabled" : "Disabled"), centerX - 240, centerY + 22 - 100, 150, 20, -2013265920, -12320666, -16738048));
            }
            if (contributor.isLolnetContributor) {
                this.field_146292_n.add(new ButtonColourRect(46, "Lolnet Badge: " + (contributor.lolnetBadgeEnabled ? "Enabled" : "Disabled"), centerX - 240, centerY + 44 - 100, 150, 20, -2013265920, -12320666, -16738048));
            }
        }
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        final int centerX = this.field_146294_l / 2;
        final int centerY = 40 + this.field_146295_m / 2;
        this.func_146276_q_();
        GuiHelper.drawColouredRect(centerX - 90, centerY - 115, 180, 173, -1358954496);
        final int border = -16755371;
        GuiHelper.drawColouredRect(centerX - 90, centerY - 117, 180, 2, border);
        GuiHelper.drawColouredRect(centerX - 90, centerY + 56, 180, 2, border);
        GuiHelper.drawColouredRect(centerX - 90, centerY - 117, 2, 175, border);
        GuiHelper.drawColouredRect(centerX + 88, centerY - 117, 2, 175, border);
        int posX = centerX - 81;
        int posY = centerY - 24;
        this.func_73733_a(posX - 1, posY - 1, posX + 163, posY + 74, -16711681, -16711681);
        this.func_73733_a(posX, posY, posX + 162, posY + 73, -16777216, -16777216);
        posY = centerY + 30;
        this.func_73733_a(posX - 1, posY, posX + 163, posY + 1, -16711681, -16711681);
        posX = centerX + 24;
        posY = centerY - 52;
        this.func_73733_a(posX - 1, posY - 1, posX + 19, posY + 19, -16711681, -16711681);
        this.func_73733_a(posX, posY, posX + 18, posY + 18, -16777216, -16777216);
        posX = centerX - 81;
        posY = centerY - 106;
        this.func_73733_a(posX - 1, posY - 1, posX + 19, posY + 73, -16711681, -16711681);
        this.func_73733_a(posX, posY, posX + 18, posY + 72, -16777216, -16777216);
        final int playerX = centerX;
        final int playerY = centerY - 42;
        this.func_73733_a(playerX - 21, playerY - 65, playerX + 21, playerY + 9, -16711681, -16711681);
        this.func_73733_a(playerX - 20, playerY - 64, playerX + 20, playerY + 8, -16777216, -16777216);
        GuiInventory.func_147046_a(playerX, playerY, 30, (float)(playerX - mouseX), (float)(playerY - 50 - mouseY), (EntityLivingBase)this.player);
        super.func_73863_a(mouseX, mouseY, partialTicks);
        for (final GuiButton button : this.field_146292_n) {
            if (button instanceof ToolButton) {
                ((ToolButton)button).drawToolTips(this.field_146297_k, mouseX, mouseY);
            }
        }
        if (GuiHelper.isInRect(centerX + 23, centerY - 107, 59, 16, mouseX, mouseY)) {
            this.func_146283_a((List)Arrays.asList(I18n.func_135052_a("gui.de.toolConfig.hudDesc.txt", new Object[0])), mouseX, mouseY);
        }
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button.field_146127_k == this.configButton.field_146127_k) {
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiHudConfig(this));
        }
        else if (button instanceof ToolButton) {
            final ToolButton toolButton = (ToolButton)button;
            if (!toolButton.stack.func_190926_b() && toolButton.stack.func_77973_b() instanceof IConfigurableItem) {
                this.field_146297_k.func_147108_a((GuiScreen)new GuiConfigureTool(this, this.player, ((ToolButton)button).stack, ((ToolButton)button).slot));
            }
        }
        if (ContributorHandler.contributors.containsKey(this.player.func_70005_c_())) {
            final ContributorHandler.Contributor contributor = ContributorHandler.contributors.get(this.player.func_70005_c_());
            if (!contributor.isUserValid(this.player)) {
                return;
            }
            if (button.field_146127_k == 44) {
                contributor.contributorWingsEnabled = !contributor.contributorWingsEnabled;
                button.field_146126_j = "Contributor Wings: " + (contributor.contributorWingsEnabled ? "Enabled" : "Disabled");
            }
            else if (button.field_146127_k == 45) {
                contributor.patreonBadgeEnabled = !contributor.patreonBadgeEnabled;
                button.field_146126_j = "Patreon Badge: " + (contributor.patreonBadgeEnabled ? "Enabled" : "Disabled");
            }
            else if (button.field_146127_k == 46) {
                contributor.lolnetBadgeEnabled = !contributor.lolnetBadgeEnabled;
                button.field_146126_j = "Lolnet Badge: " + (contributor.lolnetBadgeEnabled ? "Enabled" : "Disabled");
            }
            DraconicEvolution.network.sendToServer((IMessage)new PacketContributor(this.player.func_70005_c_(), contributor.contributorWingsEnabled, contributor.patreonBadgeEnabled, contributor.lolnetBadgeEnabled));
        }
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (keyCode == 1 || this.field_146297_k.field_71474_y.field_151445_Q.isActiveAndMatches(keyCode)) {
            this.field_146297_k.func_147108_a((GuiScreen)null);
            if (this.field_146297_k.field_71462_r == null) {
                this.field_146297_k.func_71381_h();
            }
        }
    }
    
    public boolean isItemValid(final ItemStack stack) {
        return stack.func_77973_b() instanceof IConfigurableItem;
    }
    
    static /* synthetic */ void access$000(final GuiToolConfig x0, final ItemStack x1, final int x2, final int x3) {
        x0.func_146285_a(x1, x2, x3);
    }
    
    public class ToolButton extends GuiButton
    {
        public ItemStack stack;
        public final PlayerSlot slot;
        
        public ToolButton(final int buttonId, final int x, final int y, final int widthIn, @Nonnull final int heightIn, final ItemStack stack, final PlayerSlot slot) {
            super(buttonId, x, y, widthIn, heightIn, "");
            this.stack = ItemStack.field_190927_a;
            this.stack = stack;
            this.slot = slot;
        }
        
        public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float pt) {
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            if (!this.stack.func_190926_b()) {
                if (this.field_146123_n && this.stack.func_77973_b() instanceof IConfigurableItem) {
                    GlStateManager.func_179140_f();
                    GlStateManager.func_179097_i();
                    final int j1 = this.field_146128_h;
                    final int k1 = this.field_146129_i;
                    GlStateManager.func_179135_a(true, true, true, false);
                    this.func_73733_a(j1, k1, j1 + 18, k1 + 18, 805371903, 805371903);
                    GlStateManager.func_179135_a(true, true, true, true);
                    GlStateManager.func_179145_e();
                    GlStateManager.func_179126_j();
                }
                mc.func_175599_af().func_184391_a((EntityLivingBase)mc.field_71439_g, this.stack, this.field_146128_h + 1, this.field_146129_i + 1);
                mc.func_175599_af().func_180453_a(mc.field_71466_p, this.stack, this.field_146128_h + 1, this.field_146129_i + 1, (this.stack.func_190916_E() > 1) ? String.valueOf(this.stack.func_190916_E()) : "");
            }
            GlStateManager.func_179140_f();
            GlStateManager.func_179097_i();
            GlStateManager.func_179135_a(true, true, true, false);
            if (this.stack.func_190926_b() || !(this.stack.func_77973_b() instanceof IConfigurableItem)) {
                this.func_73733_a(this.field_146128_h, this.field_146129_i, this.field_146128_h + 18, this.field_146129_i + 18, -1342177280, -1342177280);
                GuiHelper.drawColouredRect(this.field_146128_h + 1, this.field_146129_i + 1, 1, 16, 1442775040);
                GuiHelper.drawColouredRect(this.field_146128_h + 16, this.field_146129_i + 1, 1, 16, 1442775040);
                GuiHelper.drawColouredRect(this.field_146128_h + 2, this.field_146129_i + 1, 14, 1, 1442775040);
                GuiHelper.drawColouredRect(this.field_146128_h + 2, this.field_146129_i + 16, 14, 1, 1442775040);
            }
            else {
                GuiHelper.drawColouredRect(this.field_146128_h, this.field_146129_i, 1, 18, -2013200640);
                GuiHelper.drawColouredRect(this.field_146128_h + 17, this.field_146129_i, 1, 18, -2013200640);
                GuiHelper.drawColouredRect(this.field_146128_h + 1, this.field_146129_i, 16, 1, -2013200640);
                GuiHelper.drawColouredRect(this.field_146128_h + 1, this.field_146129_i + 17, 16, 1, -2013200640);
            }
            GlStateManager.func_179135_a(true, true, true, true);
            GlStateManager.func_179145_e();
            GlStateManager.func_179126_j();
        }
        
        public void drawToolTips(final Minecraft mc, final int mouseX, final int mouseY) {
            if (this.field_146123_n && !this.stack.func_190926_b() && this.stack.func_77973_b() instanceof IConfigurableItem) {
                GuiToolConfig.access$000(GuiToolConfig.this, this.stack, mouseX, mouseY);
            }
        }
        
        public void func_146113_a(final SoundHandler soundHandlerIn) {
            if (!this.stack.func_190926_b() && this.stack.func_77973_b() instanceof IConfigurableItem) {
                super.func_146113_a(soundHandlerIn);
            }
            else if (!this.stack.func_190926_b()) {
                GuiToolConfig.this.field_146297_k.field_71439_g.func_145747_a(new TextComponentTranslation("chat.toolConfig.thatItemNotConfigurable.msg", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_RED)));
            }
        }
    }
}
