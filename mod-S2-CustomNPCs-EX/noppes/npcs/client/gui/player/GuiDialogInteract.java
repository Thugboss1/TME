// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.player;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.SoundCategory;
import noppes.npcs.client.controllers.MusicController;
import noppes.npcs.client.NoppesUtil;
import noppes.npcs.NoppesUtilPlayer;
import noppes.npcs.constants.EnumPlayerPacket;
import net.minecraft.client.gui.FontRenderer;
import noppes.npcs.NoppesStringUtils;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.controllers.data.DialogOption;
import org.lwjgl.input.Mouse;
import java.util.Iterator;
import net.minecraft.util.text.ITextComponent;
import noppes.npcs.client.ClientProxy;
import java.util.Collection;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.client.TextBlockClient;
import java.util.List;
import noppes.npcs.controllers.data.Dialog;
import noppes.npcs.client.gui.util.IGuiClose;
import noppes.npcs.client.gui.util.GuiNPCInterface;

public class GuiDialogInteract extends GuiNPCInterface implements IGuiClose
{
    private Dialog dialog;
    private int selected;
    private List<TextBlockClient> lines;
    private List<Integer> options;
    private int rowStart;
    private int rowTotal;
    private int dialogHeight;
    private ResourceLocation wheel;
    private ResourceLocation[] wheelparts;
    private ResourceLocation indicator;
    private boolean isGrabbed;
    private int selectedX;
    private int selectedY;
    
    public GuiDialogInteract(final EntityNPCInterface npc, final Dialog dialog) {
        super(npc);
        this.selected = 0;
        this.lines = new ArrayList<TextBlockClient>();
        this.options = new ArrayList<Integer>();
        this.rowStart = 0;
        this.rowTotal = 0;
        this.dialogHeight = 180;
        this.isGrabbed = false;
        this.selectedX = 0;
        this.selectedY = 0;
        this.appendDialog(this.dialog = dialog);
        this.ySize = 238;
        this.wheel = this.getResource("wheel.png");
        this.indicator = this.getResource("indicator.png");
        this.wheelparts = new ResourceLocation[] { this.getResource("wheel1.png"), this.getResource("wheel2.png"), this.getResource("wheel3.png"), this.getResource("wheel4.png"), this.getResource("wheel5.png"), this.getResource("wheel6.png") };
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.isGrabbed = false;
        this.grabMouse(this.dialog.showWheel);
        this.guiTop = this.field_146295_m - this.ySize;
        this.calculateRowHeight();
    }
    
    public void grabMouse(final boolean grab) {
        if (grab && !this.isGrabbed) {
            Minecraft.func_71410_x().field_71417_B.func_74372_a();
            this.isGrabbed = true;
        }
        else if (!grab && this.isGrabbed) {
            Minecraft.func_71410_x().field_71417_B.func_74373_b();
            this.isGrabbed = false;
        }
    }
    
    @Override
    public void func_73863_a(final int i, final int j, final float f) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_73733_a(0, 0, this.field_146294_l, this.field_146295_m, -587202560, -587202560);
        if (!this.dialog.hideNPC) {
            final int l = -70;
            final int i2 = this.ySize;
            this.drawNpc((EntityLivingBase)this.npc, l, i2, 1.4f, 0);
        }
        super.func_73863_a(i, j, f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179141_d();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, 0.5f, 100.065f);
        int count = 0;
        for (final TextBlockClient block : new ArrayList(this.lines)) {
            final int size = ClientProxy.Font.width(block.getName() + ": ");
            this.drawString(block.getName() + ": ", -4 - size, block.color, count);
            for (final ITextComponent line : block.lines) {
                this.drawString(line.func_150254_d(), 0, block.color, count);
                ++count;
            }
            ++count;
        }
        if (!this.options.isEmpty()) {
            if (!this.dialog.showWheel) {
                this.drawLinedOptions(j);
            }
            else {
                this.drawWheel();
            }
        }
        GlStateManager.func_179121_F();
    }
    
    private void drawWheel() {
        final int yoffset = this.guiTop + this.dialogHeight + 14;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(this.wheel);
        this.func_73729_b(this.field_146294_l / 2 - 31, yoffset, 0, 0, 63, 40);
        this.selectedX += Mouse.getDX();
        this.selectedY += Mouse.getDY();
        final int limit = 80;
        if (this.selectedX > limit) {
            this.selectedX = limit;
        }
        if (this.selectedX < -limit) {
            this.selectedX = -limit;
        }
        if (this.selectedY > limit) {
            this.selectedY = limit;
        }
        if (this.selectedY < -limit) {
            this.selectedY = -limit;
        }
        this.selected = 1;
        if (this.selectedY < -20) {
            ++this.selected;
        }
        if (this.selectedY > 54) {
            --this.selected;
        }
        if (this.selectedX < 0) {
            this.selected += 3;
        }
        this.field_146297_k.field_71446_o.func_110577_a(this.wheelparts[this.selected]);
        this.func_73729_b(this.field_146294_l / 2 - 31, yoffset, 0, 0, 85, 55);
        for (final int slot : this.dialog.options.keySet()) {
            final DialogOption option = this.dialog.options.get(slot);
            if (option != null && option.optionType != 2) {
                if (option.hasDialog() && !option.getDialog().availability.isAvailable((EntityPlayer)this.player)) {
                    continue;
                }
                int color = option.optionColor;
                if (slot == this.selected) {
                    color = 8622040;
                }
                final int height = ClientProxy.Font.height(option.title);
                if (slot == 0) {
                    this.func_73731_b(this.field_146289_q, option.title, this.field_146294_l / 2 + 13, yoffset - height, color);
                }
                if (slot == 1) {
                    this.func_73731_b(this.field_146289_q, option.title, this.field_146294_l / 2 + 33, yoffset - height / 2 + 14, color);
                }
                if (slot == 2) {
                    this.func_73731_b(this.field_146289_q, option.title, this.field_146294_l / 2 + 27, yoffset + 27, color);
                }
                if (slot == 3) {
                    this.func_73731_b(this.field_146289_q, option.title, this.field_146294_l / 2 - 13 - ClientProxy.Font.width(option.title), yoffset - height, color);
                }
                if (slot == 4) {
                    this.func_73731_b(this.field_146289_q, option.title, this.field_146294_l / 2 - 33 - ClientProxy.Font.width(option.title), yoffset - height / 2 + 14, color);
                }
                if (slot != 5) {
                    continue;
                }
                this.func_73731_b(this.field_146289_q, option.title, this.field_146294_l / 2 - 27 - ClientProxy.Font.width(option.title), yoffset + 27, color);
            }
        }
        this.field_146297_k.field_71446_o.func_110577_a(this.indicator);
        this.func_73729_b(this.field_146294_l / 2 + this.selectedX / 4 - 2, yoffset + 16 - this.selectedY / 6, 0, 0, 8, 8);
    }
    
    private void drawLinedOptions(final int j) {
        this.func_73730_a(this.guiLeft - 60, this.guiLeft + this.xSize + 120, this.guiTop + this.dialogHeight - ClientProxy.Font.height(null) / 3, -1);
        final int offset = this.dialogHeight;
        if (j >= this.guiTop + offset) {
            final int selected = (j - (this.guiTop + offset)) / ClientProxy.Font.height(null);
            if (selected < this.options.size()) {
                this.selected = selected;
            }
        }
        if (this.selected >= this.options.size()) {
            this.selected = 0;
        }
        if (this.selected < 0) {
            this.selected = 0;
        }
        for (int k = 0; k < this.options.size(); ++k) {
            final int id = this.options.get(k);
            final DialogOption option = this.dialog.options.get(id);
            final int y = this.guiTop + offset + k * ClientProxy.Font.height(null);
            if (this.selected == k) {
                this.func_73731_b(this.field_146289_q, ">", this.guiLeft - 60, y, 14737632);
            }
            this.func_73731_b(this.field_146289_q, NoppesStringUtils.formatText(option.title, this.player, this.npc), this.guiLeft - 30, y, option.optionColor);
        }
    }
    
    private void drawString(final String text, final int left, final int color, final int count) {
        final int height = count - this.rowStart;
        this.func_73731_b(this.field_146289_q, text, this.guiLeft + left, this.guiTop + height * ClientProxy.Font.height(null), color);
    }
    
    public void func_73731_b(final FontRenderer fontRendererIn, final String text, final int x, final int y, final int color) {
        ClientProxy.Font.drawString(text, x, y, color);
    }
    
    private int getSelected() {
        if (this.selected <= 0) {
            return 0;
        }
        if (this.selected < this.options.size()) {
            return this.selected;
        }
        return this.options.size() - 1;
    }
    
    @Override
    public void func_73869_a(final char c, final int i) {
        if (i == this.field_146297_k.field_71474_y.field_74351_w.func_151463_i() || i == 200) {
            --this.selected;
        }
        if (i == this.field_146297_k.field_71474_y.field_74368_y.func_151463_i() || i == 208) {
            ++this.selected;
        }
        if (i == 28) {
            this.handleDialogSelection();
        }
        if (this.closeOnEsc && (i == 1 || this.isInventoryKey(i))) {
            NoppesUtilPlayer.sendData(EnumPlayerPacket.Dialog, this.dialog.id, -1);
            this.closed();
            this.close();
        }
        super.func_73869_a(c, i);
    }
    
    @Override
    public void func_73864_a(final int i, final int j, final int k) {
        if (((this.selected == -1 && this.options.isEmpty()) || this.selected >= 0) && k == 0) {
            this.handleDialogSelection();
        }
    }
    
    private void handleDialogSelection() {
        int optionId = -1;
        if (this.dialog.showWheel) {
            optionId = this.selected;
        }
        else if (!this.options.isEmpty()) {
            optionId = this.options.get(this.selected);
        }
        NoppesUtilPlayer.sendData(EnumPlayerPacket.Dialog, this.dialog.id, optionId);
        if (this.dialog == null || !this.dialog.hasOtherOptions() || this.options.isEmpty()) {
            if (this.closeOnEsc) {
                this.closed();
                this.close();
            }
            return;
        }
        final DialogOption option = this.dialog.options.get(optionId);
        if (option == null || option.optionType != 1) {
            if (this.closeOnEsc) {
                this.closed();
                this.close();
            }
            return;
        }
        this.lines.add(new TextBlockClient(this.player.getDisplayNameString(), option.title, 280, option.optionColor, new Object[] { this.player, this.npc }));
        this.calculateRowHeight();
        NoppesUtil.clickSound();
    }
    
    private void closed() {
        this.grabMouse(false);
        NoppesUtilPlayer.sendData(EnumPlayerPacket.CheckQuestCompletion, new Object[0]);
    }
    
    public void appendDialog(final Dialog dialog) {
        this.closeOnEsc = !dialog.disableEsc;
        this.dialog = dialog;
        this.options = new ArrayList<Integer>();
        if (dialog.sound != null && !dialog.sound.isEmpty()) {
            MusicController.Instance.stopMusic();
            final BlockPos pos = this.npc.func_180425_c();
            MusicController.Instance.playSound(SoundCategory.VOICE, dialog.sound, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), 1.0f, 1.0f);
        }
        this.lines.add(new TextBlockClient((ICommandSender)this.npc, dialog.text, 280, 14737632, new Object[] { this.player, this.npc }));
        for (final int slot : dialog.options.keySet()) {
            final DialogOption option = dialog.options.get(slot);
            if (option != null) {
                if (!option.isAvailable((EntityPlayer)this.player)) {
                    continue;
                }
                this.options.add(slot);
            }
        }
        this.calculateRowHeight();
        this.grabMouse(dialog.showWheel);
    }
    
    private void calculateRowHeight() {
        if (this.dialog.showWheel) {
            this.dialogHeight = this.ySize - 58;
        }
        else {
            this.dialogHeight = this.ySize - 3 * ClientProxy.Font.height(null) - 4;
            if (this.dialog.options.size() > 3) {
                this.dialogHeight -= (this.dialog.options.size() - 3) * ClientProxy.Font.height(null);
            }
        }
        this.rowTotal = 0;
        for (final TextBlockClient block : this.lines) {
            this.rowTotal += block.lines.size() + 1;
        }
        final int max = this.dialogHeight / ClientProxy.Font.height(null);
        this.rowStart = this.rowTotal - max;
        if (this.rowStart < 0) {
            this.rowStart = 0;
        }
    }
    
    @Override
    public void setClose(final int i, final NBTTagCompound data) {
        this.grabMouse(false);
    }
    
    @Override
    public void save() {
    }
}
