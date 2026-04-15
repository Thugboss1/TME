// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui;

import codechicken.lib.data.MCDataOutput;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.utils.InfoHelper;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.brandonscore.client.ResourceHelperBC;
import java.io.IOException;
import codechicken.lib.math.MathHelper;
import java.util.List;
import net.minecraft.util.text.TextFormatting;
import java.util.ArrayList;
import java.text.DecimalFormat;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.client.gui.Gui;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.client.gui.GuiButtonAHeight;
import net.minecraft.inventory.Container;
import com.brandon3055.brandonscore.blocks.TileBCBase;
import com.brandon3055.brandonscore.inventory.ContainerBCBase;
import net.minecraft.client.gui.GuiButton;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyStorageCore;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiEnergyCore extends GuiContainer
{
    public EntityPlayer player;
    public TileEnergyStorageCore tile;
    private GuiButton activate;
    private GuiButton tierUp;
    private GuiButton tierDown;
    private GuiButton toggleGuide;
    private GuiButton assembleCore;
    private GuiButton layerPlus;
    private GuiButton layerMinus;
    public static int layer;
    private long ticks;
    private long seconds;
    private long minutes;
    private long hours;
    private long days;
    private long years;
    private long pressedAt;
    
    public GuiEnergyCore(final EntityPlayer player, final TileEnergyStorageCore tile) {
        super((Container)new ContainerBCBase(player, (TileBCBase)tile).addPlayerSlots(10, 126));
        this.tile = tile;
        this.field_146999_f = 180;
        this.field_147000_g = 210;
        this.player = player;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        this.field_146292_n.add(this.activate = (GuiButton)new GuiButtonAHeight(0, this.field_147003_i + 9, this.field_147009_r + 99 + 10, 162, 12, "Activate-L"));
        this.field_146292_n.add(this.tierUp = (GuiButton)new GuiButtonAHeight(1, this.field_147003_i + 91, this.field_147009_r + 86 + 10, 80, 12, I18n.func_135052_a("button.de.tierUp.txt", new Object[0])));
        this.field_146292_n.add(this.tierDown = (GuiButton)new GuiButtonAHeight(2, this.field_147003_i + 9, this.field_147009_r + 86 + 10, 80, 12, I18n.func_135052_a("button.de.tierDown.txt", new Object[0])));
        this.field_146292_n.add(this.toggleGuide = (GuiButton)new GuiButtonAHeight(3, this.field_147003_i + 9, this.field_147009_r + 73 + 10, 162, 12, I18n.func_135052_a("button.de.buildGuide.txt", new Object[0])));
        this.field_146292_n.add(this.assembleCore = (GuiButton)new GuiButtonAHeight(4, this.field_147003_i + 9, this.field_147009_r + 99 + 10, 162, 12, I18n.func_135052_a("button.de.assembleCore.txt", new Object[0])));
        this.field_146292_n.add(this.layerMinus = (GuiButton)new GuiButtonAHeight(5, this.field_147003_i + 5, this.field_147009_r - 13, 70, 12, "Layer-"));
        this.field_146292_n.add(this.layerPlus = (GuiButton)new GuiButtonAHeight(6, this.field_147003_i + 105, this.field_147009_r - 13, 70, 12, "Layer+"));
        this.layerPlus.field_146125_m = this.tile.buildGuide.value;
        this.layerMinus.field_146125_m = this.tile.buildGuide.value;
        this.updateButtonStates();
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GuiHelper.drawGuiBaseBackground((Gui)this, this.field_147003_i, this.field_147009_r, this.field_146999_f, this.field_147000_g);
        GuiHelper.drawPlayerSlots((Gui)this, this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 115 + 10, true);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.de.energyStorageCore.name", new Object[] { this.tile.tier.toString() }), this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 5, 65535);
        if (this.tile.active.value) {
            GuiHelper.drawCenteredString(this.field_146289_q, I18n.func_135052_a("gui.de.capacity.txt", new Object[0]), this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 16, 16755200, true);
            final String capText = (this.tile.tier.value == 8) ? I18n.func_135052_a("gui.de.almostInfinite.txt", new Object[0]) : Utils.formatNumber(this.tile.getExtendedCapacity());
            GuiHelper.drawCenteredString(this.field_146289_q, capText, this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 27, 5592405, false);
            final DecimalFormat energyValue = new DecimalFormat("###.###");
            final double percent = this.tile.getExtendedStorage() / (double)this.tile.getExtendedCapacity() * 100.0;
            GuiHelper.drawCenteredString(this.field_146289_q, I18n.func_135052_a("info.bc.charge.txt", new Object[0]), this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 38, 16755200, true);
            GuiHelper.drawCenteredString(this.field_146289_q, Utils.formatNumber(this.tile.getExtendedStorage()) + "RF [" + energyValue.format(percent) + "%]", this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 49, 5592405, false);
            final int coreColour = (this.tile.transferRate.value > 0L) ? 65280 : ((this.tile.transferRate.value < 0L) ? 16711680 : 2236962);
            final String transfer = ((this.tile.transferRate.value > 0L) ? "+" : ((this.tile.transferRate.value < 0L) ? "-" : "")) + Utils.formatNumber(Math.abs(this.tile.transferRate.value)) + " RF/t";
            GuiHelper.drawCenteredString(this.field_146289_q, I18n.func_135052_a("gui.de.transfer" + ((this.tile.transferRate.value > 0L) ? ".charge" : ((this.tile.transferRate.value < 0L) ? ".discharge" : "")) + ".txt", new Object[0]), this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 59, 16755200, true);
            GuiHelper.drawCenteredString(this.field_146289_q, transfer, this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 70, coreColour, this.tile.transferRate.value > 0L);
            if (this.tile.transferRate.value != 0L) {
                String time = "";
                if (this.years > 0L) {
                    time = time + formatYear(this.years) + ", ";
                    time = time + this.days % 365L + " Days";
                }
                else if (this.days > 0L) {
                    time = time + this.days % 365L + " Days, ";
                    time = time + ((this.hours % 24L < 10L) ? "0" : "") + this.hours % 24L + ":";
                    time = time + ((this.minutes % 60L < 10L) ? "0" : "") + this.minutes % 60L + ":";
                    time = time + ((this.seconds % 60L < 10L) ? "0" : "") + this.seconds % 60L + "." + ((this.ticks % 20L < 10L) ? "0" : "") + this.ticks % 20L;
                }
                else {
                    time = time + ((this.hours % 24L < 10L) ? "0" : "") + this.hours % 24L + ":";
                    time = time + ((this.minutes % 60L < 10L) ? "0" : "") + this.minutes % 60L + ":";
                    time = time + ((this.seconds % 60L < 10L) ? "0" : "") + this.seconds % 60L + "." + ((this.ticks % 20L < 10L) ? "0" : "") + this.ticks % 20L;
                }
                GuiHelper.drawCenteredString(this.field_146289_q, time, this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 70 + 10, 5592405, false);
            }
        }
        else {
            final int stabColour = this.tile.stabilizersOK.value ? 65280 : 16711680;
            final String stabText = I18n.func_135052_a("gui.de.stabilizers.txt", new Object[0]) + ": " + (this.tile.stabilizersOK.value ? I18n.func_135052_a("gui.de.valid.txt", new Object[0]) : I18n.func_135052_a("gui.de.invalid.txt", new Object[0]));
            GuiHelper.drawCenteredString(this.field_146289_q, stabText, this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 18, stabColour, this.tile.stabilizersOK.value);
            if (this.tile.tier.value >= 5) {
                GuiHelper.drawCenteredString(this.field_146289_q, I18n.func_135052_a("gui.de.advancedStabilizersRequired.txt", new Object[0]), this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 28, 7829367, false);
            }
            final int coreColour2 = this.tile.coreValid.value ? 65280 : 16711680;
            final String coreText = I18n.func_135052_a("gui.de.core.txt", new Object[0]) + ": " + (this.tile.coreValid.value ? I18n.func_135052_a("gui.de.valid.txt", new Object[0]) : I18n.func_135052_a("gui.de.invalid.txt", new Object[0]));
            GuiHelper.drawCenteredString(this.field_146289_q, coreText, this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 36, coreColour2, this.tile.coreValid.value);
            if (!this.tile.coreValid.value) {
                GuiHelper.drawCenteredSplitString(this.field_146289_q, this.tile.invalidMessage.value, this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 46, 180, coreColour2, this.tile.coreValid.value);
            }
        }
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        if (this.tile.active.value) {
            drawEnergyBar((Gui)this, this.field_147003_i + 5, this.field_147009_r + 82 + 10, 170, true, this.tile.getExtendedStorage(), this.tile.getExtendedCapacity(), true, mouseX, mouseY);
            if (GuiHelper.isInRect(this.field_147003_i + 40, this.field_147009_r + 27, this.field_146999_f - 80, 8, mouseX, mouseY)) {
                final List<String> list = new ArrayList<String>();
                list.add(TextFormatting.GRAY + "[" + Utils.addCommas(this.tile.getExtendedCapacity()) + " RF]");
                this.func_146283_a((List)list, mouseX, mouseY);
            }
            if (GuiHelper.isInRect(this.field_147003_i + 40, this.field_147009_r + 48, this.field_146999_f - 80, 8, mouseX, mouseY)) {
                final List<String> list = new ArrayList<String>();
                list.add(TextFormatting.GRAY + "[" + Utils.addCommas(this.tile.getExtendedStorage()) + " RF]");
                this.func_146283_a((List)list, mouseX, mouseY);
            }
            if (this.tile.transferRate.value != 0L && GuiHelper.isInRect(this.field_147003_i + 40, this.field_147009_r + 70 + 10, this.field_146999_f - 80, 8, mouseX, mouseY)) {
                final List<String> list = new ArrayList<String>();
                list.add(TextFormatting.AQUA + "ETA");
                if (this.years > 0L) {
                    list.add(TextFormatting.GOLD + formatYear(this.years));
                }
                if (this.days > 0L) {
                    list.add(TextFormatting.GOLD + "" + this.days % 365L + " Days");
                }
                String time = ((this.hours % 24L < 10L) ? "0" : "") + this.hours % 24L + ":";
                time = time + ((this.minutes % 60L < 10L) ? "0" : "") + this.minutes % 60L + ":";
                time = time + ((this.seconds % 60L < 10L) ? "0" : "") + this.seconds % 60L + "." + ((this.ticks % 20L < 10L) ? "0" : "") + this.ticks % 20L;
                list.add(TextFormatting.GOLD + "" + time);
                this.func_146283_a((List)list, mouseX, mouseY);
            }
        }
        if (this.tile.buildGuide.value) {
            this.func_73732_a(this.field_146289_q, (GuiEnergyCore.layer == -1) ? "All" : (GuiEnergyCore.layer + ""), this.field_147003_i + this.field_146999_f / 2, this.field_147009_r - 10, 16777215);
        }
        this.func_191948_b(mouseX, mouseY);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.updateButtonStates();
        if (this.tile.transferRate.value != 0L) {
            final long space = (this.tile.transferRate.value > 0L) ? (this.tile.getExtendedCapacity() - this.tile.getExtendedStorage()) : this.tile.getExtendedStorage();
            this.ticks = Math.abs(space / this.tile.transferRate.value);
        }
        else {
            this.ticks = 0L;
        }
        this.seconds = this.ticks / 20L;
        this.minutes = this.seconds / 60L;
        this.hours = this.minutes / 60L;
        this.days = this.hours / 24L;
        this.years = this.days / 365L;
    }
    
    private void updateButtonStates() {
        if (this.tile.active.value) {
            this.activate.field_146126_j = I18n.func_135052_a("button.de.deactivate.txt", new Object[0]);
        }
        else {
            this.activate.field_146126_j = I18n.func_135052_a("button.de.activate.txt", new Object[0]);
            this.toggleGuide.field_146126_j = I18n.func_135052_a("button.de.buildGuide.txt", new Object[0]) + " " + (this.tile.buildGuide.value ? I18n.func_135052_a("gui.de.active.txt", new Object[0]) : I18n.func_135052_a("gui.de.inactive.txt", new Object[0]));
            this.tierUp.field_146124_l = (this.tile.tier.value < 8);
            this.tierDown.field_146124_l = (this.tile.tier.value > 1);
        }
        final GuiButton tierUp = this.tierUp;
        final GuiButton tierDown = this.tierDown;
        final GuiButton toggleGuide = this.toggleGuide;
        final boolean field_146125_m;
        final boolean b = field_146125_m = ((this.tile.active.value ? 0 : 1) != 0);
        toggleGuide.field_146125_m = b;
        tierDown.field_146125_m = b;
        tierUp.field_146125_m = field_146125_m;
        this.assembleCore.field_146125_m = !this.tile.coreValid.value;
        this.activate.field_146125_m = this.tile.coreValid.value;
        this.layerPlus.field_146125_m = this.tile.buildGuide.value;
        this.layerMinus.field_146125_m = this.tile.buildGuide.value;
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button.field_146127_k < 5) {
            if (System.currentTimeMillis() - this.pressedAt > 1000L) {
                this.tile.sendPacketToServer(output -> {}, button.field_146127_k);
                this.pressedAt = System.currentTimeMillis();
            }
        }
        else {
            if (button == this.layerPlus) {
                ++GuiEnergyCore.layer;
            }
            else {
                --GuiEnergyCore.layer;
            }
            GuiEnergyCore.layer = MathHelper.clip(GuiEnergyCore.layer, -1, 6);
        }
    }
    
    public static void drawEnergyBar(final Gui gui, int posX, int posY, final int size, final boolean horizontal, final long energy, final long maxEnergy, final boolean toolTip, final int mouseX, final int mouseY) {
        ResourceHelperBC.bindTexture("textures/gui/energy_gui.png");
        final int draw = (int)(energy / (double)maxEnergy * (size - 2));
        final boolean inRect = GuiHelper.isInRect(posX, posY, size, 14, mouseX, mouseY);
        if (horizontal) {
            final int x = posY;
            posY = posX;
            posX = x;
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(size + posY * 2), 0.0f, 0.0f);
            GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
        }
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        gui.func_73729_b(posX, posY, 0, 0, 14, size);
        gui.func_73729_b(posX, posY + size - 1, 0, 255, 14, 1);
        gui.func_73729_b(posX + 1, posY + size - draw - 1, 14, size - draw, 12, draw);
        if (horizontal) {
            GlStateManager.func_179121_F();
        }
        if (toolTip && inRect) {
            final List<String> list = new ArrayList<String>();
            list.add(InfoHelper.ITC() + net.minecraft.util.text.translation.I18n.func_74838_a("gui.de.energyStorage.txt"));
            list.add(InfoHelper.HITC() + Utils.formatNumber(energy) + " / " + Utils.formatNumber(maxEnergy));
            list.add(TextFormatting.GRAY + "[" + Utils.addCommas(energy) + " RF]");
            GuiHelper.drawHoveringText((List)list, mouseX, mouseY, Minecraft.func_71410_x().field_71466_p, Minecraft.func_71410_x().field_71443_c, Minecraft.func_71410_x().field_71440_d);
        }
    }
    
    public static String formatYear(final long value) {
        if (value < 1000L) {
            return value + " Years";
        }
        if (value < 1000000L) {
            return Math.round(value / 10.0) / 100.0 + " Thousand Years";
        }
        if (value < 1000000000L) {
            return Math.round(value / 10000.0) / 100.0 + " Million Years";
        }
        if (value < 1000000000000L) {
            return Math.round(value / 1.0E7) / 100.0 + " Billion Years";
        }
        if (value < 1000000000000000L) {
            return Math.round(value / 1.0E10) / 100.0 + " Trillion Years";
        }
        if (value < 1000000000000000000L) {
            return Math.round(value / 1.0E13) / 100.0 + " Quadrillion Years";
        }
        if (value <= Long.MAX_VALUE) {
            return Math.round(value / 1.0E16) / 100.0 + " Quintillion Years";
        }
        return "Something is very broken!!!!";
    }
    
    static {
        GuiEnergyCore.layer = -1;
    }
}
