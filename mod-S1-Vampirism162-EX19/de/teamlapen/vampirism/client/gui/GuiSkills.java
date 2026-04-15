// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.gui;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.util.SoundEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.block.properties.IProperty;
import de.teamlapen.vampirism.blocks.BlockCastleBlock;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import java.util.Random;
import java.util.Iterator;
import net.minecraft.init.SoundEvents;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillHandler;
import de.teamlapen.vampirism.client.core.ModKeys;
import net.minecraft.client.resources.I18n;
import java.io.IOException;
import net.minecraft.client.gui.GuiYesNo;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import net.minecraft.client.gui.GuiButton;
import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.player.skills.SkillManager;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.input.Mouse;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import de.teamlapen.vampirism.network.InputEventPacket;
import de.teamlapen.vampirism.VampirismMod;
import java.util.ArrayList;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import de.teamlapen.vampirism.player.skills.SkillHandler;
import de.teamlapen.vampirism.api.entity.player.skills.SkillNode;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.gui.GuiScreen;

@SideOnly(Side.CLIENT)
public class GuiSkills extends GuiScreen implements GuiYesNoCallback
{
    private static final ResourceLocation BACKGROUND;
    private static final ResourceLocation defaultIcons;
    private static final int ICON_TEXTURE_WIDTH = 256;
    private static final int ICON_TEXTURE_HEIGHT = 80;
    private final int area_min_y = -77;
    private final int skill_width = 24;
    private final List<SkillNode> skillNodes;
    private int display_width;
    private int display_height;
    private int area_min_x;
    private int area_max_x;
    private int area_max_y;
    private int field_146563_h;
    private int field_146564_i;
    private float zoomOut;
    private double displayX;
    private double displayY;
    private double displayXNew;
    private double displayYNew;
    private double field_146565_w;
    private double field_146573_x;
    private SkillHandler skillHandler;
    private boolean display;
    private ISkill selected;
    private int field_146554_D;
    
    public GuiSkills() {
        this.skillNodes = new ArrayList<SkillNode>();
        this.display_width = 256;
        this.display_height = 202;
        this.area_min_x = 0;
        this.area_max_x = 0;
        this.zoomOut = 1.0f;
    }
    
    public void func_73878_a(final boolean result, final int id) {
        super.func_73878_a(result, id);
        if (id == 10) {
            if (result) {
                VampirismMod.dispatcher.sendToServer((IMessage)new InputEventPacket("rs", ""));
                this.field_146297_k.func_147108_a((GuiScreen)null);
            }
            else {
                this.field_146297_k.func_147108_a((GuiScreen)this);
            }
        }
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        if (!this.display) {
            this.func_146276_q_();
            super.func_73863_a(mouseX, mouseY, partialTicks);
            return;
        }
        if (Mouse.isButtonDown(0)) {
            final int centerX = (this.field_146294_l - this.display_width) / 2;
            final int centerY = (this.field_146295_m - this.display_height) / 2;
            final int k = centerX + 8;
            final int l = centerY + 17;
            if ((this.field_146554_D == 0 || this.field_146554_D == 1) && mouseX >= k && mouseX < k + 224 && mouseY >= l && mouseY < l + 155) {
                if (this.field_146554_D == 0) {
                    this.field_146554_D = 1;
                }
                else {
                    this.displayXNew -= (mouseX - this.field_146563_h) * this.zoomOut;
                    this.displayYNew -= (mouseY - this.field_146564_i) * this.zoomOut;
                    final double displayXNew = this.displayXNew;
                    this.displayX = displayXNew;
                    this.field_146565_w = displayXNew;
                    final double displayYNew = this.displayYNew;
                    this.displayY = displayYNew;
                    this.field_146573_x = displayYNew;
                }
                this.field_146563_h = mouseX;
                this.field_146564_i = mouseY;
            }
        }
        else {
            this.field_146554_D = 0;
        }
        final int mdmovement = Mouse.getDWheel();
        final float zoomOutOld = this.zoomOut;
        if (mdmovement < 0) {
            this.zoomOut += 0.25f;
        }
        else if (mdmovement > 0) {
            this.zoomOut -= 0.25f;
        }
        this.zoomOut = MathHelper.func_76131_a(this.zoomOut, 1.0f, 2.0f);
        if (this.zoomOut != zoomOutOld) {
            final float f5 = zoomOutOld - this.zoomOut;
            final float f6 = zoomOutOld * this.display_width;
            final float f7 = zoomOutOld * this.display_height;
            final float f8 = this.zoomOut * this.display_width;
            final float f9 = this.zoomOut * this.display_height;
            this.displayXNew -= (f8 - f6) * 0.5f;
            this.displayYNew -= (f9 - f7) * 0.5f;
            final double displayXNew2 = this.displayXNew;
            this.displayX = displayXNew2;
            this.field_146565_w = displayXNew2;
            final double displayYNew2 = this.displayYNew;
            this.displayY = displayYNew2;
            this.field_146573_x = displayYNew2;
        }
        if (this.field_146565_w < this.area_min_x) {
            this.field_146565_w = this.area_min_x;
        }
        if (this.field_146573_x < -77.0) {
            this.field_146573_x = -77.0;
        }
        if (this.field_146565_w >= this.area_max_x) {
            this.field_146565_w = this.area_max_x - 1;
        }
        if (this.field_146573_x >= this.area_max_y) {
            this.field_146573_x = this.area_max_y - 1;
        }
        this.func_146276_q_();
        this.drawSkills(mouseX, mouseY, partialTicks);
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        this.drawTitle();
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
    }
    
    public void func_73866_w_() {
        final IFactionPlayer factionPlayer = FactionPlayerHandler.get((EntityPlayer)this.field_146297_k.field_71439_g).getCurrentFactionPlayer();
        if (factionPlayer != null) {
            this.display = true;
            this.skillHandler = (SkillHandler)factionPlayer.getSkillHandler();
            final Integer[] info = ((SkillManager)VampirismAPI.skillManager()).getDisplayInfo(factionPlayer.getFaction());
            final int w = info[0] * info[1] * 24 * 2;
            this.area_max_x = w + 10 - this.display_width;
            this.area_min_x = -w - 10 - this.display_width;
            this.area_max_y = info[2] * 24 * 2;
            final double displayX = -100.0;
            this.field_146565_w = displayX;
            this.displayXNew = displayX;
            this.displayX = displayX;
            final double displayY = -10.0;
            this.field_146573_x = displayY;
            this.displayYNew = displayY;
            this.displayY = displayY;
            this.skillNodes.clear();
            this.addToList(this.skillNodes, this.skillHandler.getRootNode());
        }
        this.field_146292_n.clear();
        this.field_146292_n.add(new GuiButton(1, this.field_146294_l / 2 + 24, this.field_146295_m / 2 + 74, 80, 20, UtilLib.translate("gui.done")));
        if (this.display) {
            final GuiButton resetSkills = new GuiButton(2, (this.field_146294_l - this.display_width) / 2 + 24, this.field_146295_m / 2 + 74, 125, 20, UtilLib.translate("text.vampirism.skill.resetall"));
            if (factionPlayer.getLevel() < 2) {
                resetSkills.field_146124_l = false;
            }
            this.field_146292_n.add(resetSkills);
        }
    }
    
    public void func_73876_c() {
        if (this.display) {
            this.displayX = this.displayXNew;
            this.displayY = this.displayYNew;
            final double d0 = this.field_146565_w - this.displayXNew;
            final double d2 = this.field_146573_x - this.displayYNew;
            if (d0 * d0 + d2 * d2 < 4.0) {
                this.displayXNew += d0;
                this.displayYNew += d2;
            }
            else {
                this.displayXNew += d0 * 0.85;
                this.displayYNew += d2 * 0.85;
            }
        }
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button.field_146127_k == 1) {
            this.field_146297_k.func_147108_a((GuiScreen)null);
        }
        if (button.field_146127_k == 2) {
            final boolean test = VampirismMod.inDev || VampirismMod.instance.getVersionInfo().getCurrentVersion().isTestVersion();
            final GuiYesNo resetGui = new GuiYesNo((GuiYesNoCallback)this, UtilLib.translate("gui.vampirism.reset_skills.title"), UtilLib.translate("gui.vampirism.reset_skills." + (test ? "desc_test" : "desc")), 10);
            this.field_146297_k.func_147108_a((GuiScreen)resetGui);
        }
    }
    
    protected void drawTitle() {
        final String title = I18n.func_135052_a("text.vampirism.skills.gui_title", new Object[0]);
        int x = (this.field_146294_l - this.display_width) / 2;
        final int y = (this.field_146295_m - this.display_height) / 2;
        this.field_146289_q.func_78276_b(title, x + 15, y + 5, -1);
        final String points = I18n.func_135052_a("text.vampirism.skills.points_left", new Object[] { this.skillHandler.getLeftSkillPoints() });
        x = (this.field_146294_l + this.display_width) / 2 - this.field_146289_q.func_78256_a(points);
        this.field_146289_q.func_78276_b(points, x - 15, y + 5, -1);
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (ModKeys.getKeyBinding(ModKeys.KEY.SKILL).func_151463_i() == keyCode) {
            this.field_146297_k.func_147108_a((GuiScreen)null);
            this.field_146297_k.func_71381_h();
        }
        else {
            super.func_73869_a(typedChar, keyCode);
        }
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        if (mouseButton == 0 && this.selected != null) {
            if (this.skillHandler.canSkillBeEnabled(this.selected) == ISkillHandler.Result.OK) {
                VampirismMod.dispatcher.sendToServer((IMessage)new InputEventPacket("us", this.selected.getRegistryName().toString()));
                this.playSoundEffect(SoundEvents.field_187802_ec, 0.7f);
            }
            else {
                this.playSoundEffect(SoundEvents.field_187679_dF, 0.5f);
            }
        }
    }
    
    private void addToList(final List<SkillNode> list, final SkillNode root) {
        list.add(root);
        for (final SkillNode node : root.getChildren()) {
            this.addToList(list, node);
        }
    }
    
    private void drawSkills(final int mouseX, final int mouseY, final float partialTicks) {
        int offsetX = MathHelper.func_76128_c(this.displayX + (this.displayXNew - this.displayX) * partialTicks);
        int offsetY = MathHelper.func_76128_c(this.displayY + (this.displayYNew - this.displayY) * partialTicks);
        if (offsetX < this.area_min_x) {
            offsetX = this.area_min_x;
        }
        if (offsetY < -77) {
            offsetY = -77;
        }
        if (offsetX >= this.area_max_x) {
            offsetX = this.area_max_x - 1;
        }
        if (offsetY >= this.area_max_y) {
            offsetY = this.area_max_y - 1;
        }
        final int k = (this.field_146294_l - this.display_width) / 2;
        final int l = (this.field_146295_m - this.display_height) / 2;
        final int i1 = k + 16;
        final int j1 = l + 17;
        this.field_73735_i = 0.0f;
        GlStateManager.func_179143_c(518);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)i1, (float)j1, -200.0f);
        GlStateManager.func_179152_a(1.0f / this.zoomOut, 1.0f / this.zoomOut, 1.0f);
        GlStateManager.func_179098_w();
        GlStateManager.func_179140_f();
        GlStateManager.func_179091_B();
        GlStateManager.func_179142_g();
        final int k2 = offsetX + 288 >> 4;
        final int l2 = offsetY + 288 >> 4;
        final int i2 = (offsetX + this.display_width * 2) % 16;
        final int j2 = (offsetY + 288) % 16;
        final Random random = new Random();
        final float f = 16.0f / this.zoomOut;
        final float f2 = 16.0f / this.zoomOut;
        for (int y = 0; y * f - j2 < 155.0f; ++y) {
            final float f3 = 0.6f - (l2 + y) / 25.0f * 0.3f;
            GlStateManager.func_179131_c(f3, f3, f3, 1.0f);
            for (int x = 0; x * f2 - i2 < 224.0f; ++x) {
                random.setSeed(this.field_146297_k.func_110432_I().func_148255_b().hashCode() + k2 + x + (l2 + y) * 16);
                final int j3 = random.nextInt(1 + l2 + y) + (l2 + y) / 2;
                TextureAtlasSprite textureatlassprite = this.getTexture((Block)Blocks.field_150354_m);
                if (j3 <= 37 && l2 + y != 35) {
                    if (j3 == 22) {
                        if (random.nextInt(2) == 0) {
                            textureatlassprite = this.getTexture(Blocks.field_150402_ci);
                        }
                        else {
                            textureatlassprite = this.getTexture(Blocks.field_150451_bX);
                        }
                    }
                    else if (j3 == 10) {
                        textureatlassprite = this.getTexture(ModBlocks.castle_block.func_176223_P().func_177226_a((IProperty)BlockCastleBlock.VARIANT, (Comparable)BlockCastleBlock.EnumType.DARK_BRICK_BLOODY));
                    }
                    else if (j3 == 8) {
                        textureatlassprite = this.getTexture(Blocks.field_150417_aV);
                    }
                    else if (j3 > 4) {
                        textureatlassprite = this.getTexture(ModBlocks.castle_block);
                    }
                    else if (j3 > 0) {
                        textureatlassprite = this.getTexture(Blocks.field_150346_d);
                    }
                }
                else {
                    final Block block = Blocks.field_150357_h;
                    textureatlassprite = this.getTexture(block);
                }
                this.field_146297_k.func_110434_K().func_110577_a(TextureMap.field_110575_b);
                this.func_175175_a(x * 16 - i2, y * 16 - j2, textureatlassprite, 16, 16);
            }
        }
        GlStateManager.func_179126_j();
        GlStateManager.func_179143_c(515);
        this.field_146297_k.func_110434_K().func_110577_a(GuiSkills.BACKGROUND);
        for (final SkillNode node : this.skillNodes) {
            if (node.getParent() != null) {
                final int xs = this.findHorizontalNodeCenter(node) - offsetX + 11;
                final int ys = node.getElements()[0].getRenderRow() * 24 - offsetY + 11;
                final int xp = this.findHorizontalNodeCenter(node.getParent()) - offsetX + 11;
                final int yp = node.getParent().getElements()[0].getRenderRow() * 24 - offsetY + 11;
                final int unlockstate = this.skillHandler.isNodeEnabled(node) ? 0 : (this.skillHandler.isNodeEnabled(node.getParent()) ? 1 : -1);
                int color = -16777216;
                if (unlockstate == 0) {
                    color = -6250336;
                }
                else if (unlockstate == 1) {
                    color = -16738048;
                }
                this.func_73730_a(xs, xp, yp, color);
                this.func_73728_b(xs, ys - 11, yp, color);
                if (ys > yp) {
                    this.func_73729_b(xs - 5, ys - 11 - 7, 96, 234, 11, 7);
                }
                else if (ys < yp) {
                    this.func_73729_b(xs - 5, ys + 11, 96, 241, 11, 7);
                }
                else if (xs > xp) {
                    this.func_73729_b(xs - 11 - 7, ys - 5, 114, 234, 7, 11);
                }
                else {
                    if (xs >= xp) {
                        continue;
                    }
                    this.func_73729_b(xs + 11, ys - 5, 107, 234, 7, 11);
                }
            }
        }
        final float mMouseX = (mouseX - i1) * this.zoomOut;
        final float mMouseY = (mouseY - j1) * this.zoomOut;
        RenderHelper.func_74520_c();
        GlStateManager.func_179140_f();
        GlStateManager.func_179091_B();
        GlStateManager.func_179142_g();
        ISkill newselected = null;
        for (final SkillNode node2 : this.skillNodes) {
            final ISkill[] elements = node2.getElements();
            if (elements.length > 1) {
                final int minX = elements[0].getRenderColumn() * 24 - offsetX;
                final int maxX = elements[elements.length - 1].getRenderColumn() * 24 - offsetX;
                final int y2 = elements[0].getRenderRow() * 24 - offsetY;
                if (maxX >= -24 && y2 >= -24 && minX <= 224.0f * this.zoomOut && y2 <= 155.0f * this.zoomOut) {
                    GlStateManager.func_179147_l();
                    this.func_73733_a(minX - 1, y2 - 1, maxX + 23, y2 + 23, -6578783, -6578783);
                    GlStateManager.func_179084_k();
                }
            }
            for (int m = 0; m < elements.length; ++m) {
                final ISkill skill = elements[m];
                final int x2 = skill.getRenderColumn() * 24 - offsetX;
                final int y3 = skill.getRenderRow() * 24 - offsetY;
                if (x2 >= -24 && y3 >= -24 && x2 <= 224.0f * this.zoomOut && y3 <= 155.0f * this.zoomOut) {
                    final int unlockstate2 = this.skillHandler.isSkillEnabled(skill) ? 0 : (this.skillHandler.isNodeEnabled(node2) ? -1 : ((this.skillHandler.canSkillBeEnabled(skill) == ISkillHandler.Result.OK) ? 1 : 2));
                    if (unlockstate2 == 0) {
                        final float f4 = 1.0f;
                        GlStateManager.func_179131_c(f4, f4, f4, 1.0f);
                    }
                    else if (unlockstate2 == 1) {
                        final float f5 = 0.6f;
                        GlStateManager.func_179131_c(f5, f5, f5, 1.0f);
                    }
                    else if (unlockstate2 == 2) {
                        final float f6 = 0.3f;
                        GlStateManager.func_179131_c(f6, f6, f6, 1.0f);
                    }
                    else if (unlockstate2 == -1) {
                        final float f7 = 0.2f;
                        GlStateManager.func_179131_c(f7, f7, f7, 1.0f);
                    }
                    this.field_146297_k.func_110434_K().func_110577_a(GuiSkills.BACKGROUND);
                    GlStateManager.func_179147_l();
                    this.func_73729_b(x2 - 2, y3 - 2, 0, 202, 26, 26);
                    GlStateManager.func_179084_k();
                    this.field_146297_k.func_110434_K().func_110577_a(this.getIconLoc(skill));
                    GlStateManager.func_179140_f();
                    GlStateManager.func_179147_l();
                    UtilLib.drawTexturedModalRect(this.field_73735_i, x2 + 3, y3 + 3, skill.getMinU(), skill.getMinV(), 16, 16, 256, 80);
                    GlStateManager.func_179140_f();
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    if (mMouseX >= x2 && mMouseX <= x2 + 22 && mMouseY >= y3 && mMouseY <= y3 + 22) {
                        newselected = skill;
                    }
                    if (m + 1 < elements.length) {
                        this.func_73732_a(this.field_146289_q, "OR", x2 + 24 + 12, y3 + 1 + (24 - this.field_146289_q.field_78288_b) / 2, 16777215);
                    }
                }
            }
        }
        GlStateManager.func_179097_i();
        GlStateManager.func_179147_l();
        GlStateManager.func_179121_F();
        final int color2 = this.skillHandler.getPlayer().getFaction().getColor();
        final int r = color2 >> 16 & 0xFF;
        final int g = color2 >> 8 & 0xFF;
        final int b = color2 & 0xFF;
        GlStateManager.func_179131_c(r / 255.0f, g / 255.0f, b / 255.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiSkills.BACKGROUND);
        this.func_73729_b(k, l, 0, 0, this.display_width, this.display_height);
        this.field_73735_i = 0.0f;
        GlStateManager.func_179143_c(515);
        GlStateManager.func_179097_i();
        GlStateManager.func_179098_w();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.selected = newselected;
        if (this.selected != null) {
            final int m2MouseX = mouseX + 12;
            final int m2MouseY = mouseY - 4;
            final String name = I18n.func_135052_a(this.selected.getUnlocalizedName(), new Object[0]);
            final String desc = this.selected.getLocalizedDescription();
            final ISkillHandler.Result result = this.skillHandler.canSkillBeEnabled(this.selected);
            final int width_name = Math.max(this.field_146289_q.func_78256_a(name), 110);
            int height_desc = (desc == null) ? 0 : this.field_146289_q.func_78267_b(desc, width_name);
            if (result == ISkillHandler.Result.ALREADY_ENABLED || result == ISkillHandler.Result.PARENT_NOT_ENABLED) {
                height_desc += 12;
            }
            this.func_73733_a(m2MouseX - 3, m2MouseY - 3, m2MouseX + width_name + 3, m2MouseY + height_desc + 3 + 12, -1073741824, -1073741824);
            this.field_146289_q.func_175063_a(name, (float)m2MouseX, (float)m2MouseY, -8355712);
            if (desc != null) {
                this.field_146289_q.func_78279_b(desc, m2MouseX, m2MouseY + 12, width_name, -11513776);
            }
            if (result == ISkillHandler.Result.ALREADY_ENABLED) {
                this.field_146289_q.func_175063_a(I18n.func_135052_a("text.vampirism.skill.unlocked", new Object[0]), (float)m2MouseX, (float)(m2MouseY + height_desc + 3), -283136);
            }
            else if (result == ISkillHandler.Result.PARENT_NOT_ENABLED) {
                this.field_146289_q.func_175063_a(I18n.func_135052_a("text.vampirism.skill.unlock_parent_first", new Object[0]), (float)m2MouseX, (float)(m2MouseY + height_desc + 3), -6086104);
            }
        }
        GlStateManager.func_179126_j();
        GlStateManager.func_179145_e();
        RenderHelper.func_74518_a();
    }
    
    private int findHorizontalNodeCenter(final SkillNode node) {
        final int width = (node.getElements().length - 1) * 2 * 24;
        return node.getElements()[0].getRenderColumn() * 24 + width / 2;
    }
    
    private ResourceLocation getIconLoc(final ISkill skill) {
        return (skill.getIconLoc() == null) ? GuiSkills.defaultIcons : skill.getIconLoc();
    }
    
    private TextureAtlasSprite getTexture(final IBlockState blockstate) {
        return Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178122_a(blockstate);
    }
    
    private TextureAtlasSprite getTexture(final Block block) {
        return this.getTexture(block.func_176223_P());
    }
    
    private void playSoundEffect(final SoundEvent event, final float pitch) {
        this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(event, 1.0f));
    }
    
    static {
        BACKGROUND = new ResourceLocation("vampirism", "textures/gui/skills_window.png");
        defaultIcons = new ResourceLocation("vampirism", "textures/gui/skills.png");
    }
}
