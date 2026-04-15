// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.client.gui;

import appeng.core.AELog;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketValueConfig;
import appeng.core.sync.network.NetworkHandler;
import java.io.IOException;
import appeng.core.localization.GuiText;
import appeng.core.AEConfig;
import appeng.client.gui.widgets.GuiImgButton;
import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import appeng.fluids.client.gui.widgets.GuiFluidSlot;
import net.minecraft.client.gui.GuiTextField;
import appeng.container.implementations.ContainerUpgradeable;
import appeng.fluids.container.ContainerFluidLevelEmitter;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.gui.GuiButton;
import appeng.client.gui.widgets.GuiNumberBox;
import appeng.fluids.parts.PartFluidLevelEmitter;
import appeng.client.gui.implementations.GuiUpgradeable;

public class GuiFluidLevelEmitter extends GuiUpgradeable
{
    private final PartFluidLevelEmitter levelEmitter;
    private GuiNumberBox level;
    private GuiButton plus1;
    private GuiButton plus10;
    private GuiButton plus100;
    private GuiButton plus1000;
    private GuiButton minus1;
    private GuiButton minus10;
    private GuiButton minus100;
    private GuiButton minus1000;
    
    public GuiFluidLevelEmitter(final InventoryPlayer inventoryPlayer, final PartFluidLevelEmitter te) {
        super(new ContainerFluidLevelEmitter(inventoryPlayer, te));
        this.levelEmitter = te;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        (this.level = new GuiNumberBox(this.field_146289_q, this.field_147003_i + 24, this.field_147009_r + 43, 79, this.field_146289_q.field_78288_b, Long.class)).func_146185_a(false);
        this.level.func_146203_f(16);
        this.level.func_146193_g(16777215);
        this.level.func_146189_e(true);
        this.level.func_146195_b(true);
        ((ContainerFluidLevelEmitter)this.field_147002_h).setTextField(this.level);
        final int y = 40;
        final int x = 124;
        this.guiSlots.add(new GuiFluidSlot(this.levelEmitter.getConfig(), 0, 0, 124, 40));
    }
    
    @Override
    protected void addButtons() {
        this.redstoneMode = new GuiImgButton(this.field_147003_i - 18, this.field_147009_r + 28, Settings.REDSTONE_EMITTER, RedstoneMode.LOW_SIGNAL);
        final int a = AEConfig.instance().levelByMillyBuckets(0);
        final int b = AEConfig.instance().levelByMillyBuckets(1);
        final int c = AEConfig.instance().levelByMillyBuckets(2);
        final int d = AEConfig.instance().levelByMillyBuckets(3);
        this.field_146292_n.add(this.plus1 = new GuiButton(0, this.field_147003_i + 20, this.field_147009_r + 17, 22, 20, "+" + a));
        this.field_146292_n.add(this.plus10 = new GuiButton(0, this.field_147003_i + 48, this.field_147009_r + 17, 28, 20, "+" + b));
        this.field_146292_n.add(this.plus100 = new GuiButton(0, this.field_147003_i + 82, this.field_147009_r + 17, 32, 20, "+" + c));
        this.field_146292_n.add(this.plus1000 = new GuiButton(0, this.field_147003_i + 120, this.field_147009_r + 17, 38, 20, "+" + d));
        this.field_146292_n.add(this.minus1 = new GuiButton(0, this.field_147003_i + 20, this.field_147009_r + 59, 22, 20, "-" + a));
        this.field_146292_n.add(this.minus10 = new GuiButton(0, this.field_147003_i + 48, this.field_147009_r + 59, 28, 20, "-" + b));
        this.field_146292_n.add(this.minus100 = new GuiButton(0, this.field_147003_i + 82, this.field_147009_r + 59, 32, 20, "-" + c));
        this.field_146292_n.add(this.minus1000 = new GuiButton(0, this.field_147003_i + 120, this.field_147009_r + 59, 38, 20, "-" + d));
        this.field_146292_n.add(this.redstoneMode);
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        super.drawBG(offsetX, offsetY, mouseX, mouseY);
        this.level.func_146194_f();
    }
    
    @Override
    protected boolean drawUpgrades() {
        return false;
    }
    
    @Override
    protected String getBackground() {
        return "guis/lvlemitter.png";
    }
    
    @Override
    protected GuiText getName() {
        return GuiText.FluidLevelEmitter;
    }
    
    @Override
    protected void handleButtonVisibility() {
    }
    
    @Override
    protected void func_146284_a(final GuiButton btn) throws IOException {
        super.func_146284_a(btn);
        final boolean isPlus = btn == this.plus1 || btn == this.plus10 || btn == this.plus100 || btn == this.plus1000;
        final boolean isMinus = btn == this.minus1 || btn == this.minus10 || btn == this.minus100 || btn == this.minus1000;
        if (isPlus || isMinus) {
            this.addQty(this.getQty(btn));
        }
    }
    
    private void addQty(final long i) {
        try {
            String Out = this.level.func_146179_b();
            boolean Fixed = false;
            while (Out.startsWith("0") && Out.length() > 1) {
                Out = Out.substring(1);
                Fixed = true;
            }
            if (Fixed) {
                this.level.func_146180_a(Out);
            }
            if (Out.isEmpty()) {
                Out = "0";
            }
            long result = Long.parseLong(Out);
            result += i;
            if (result < 0L) {
                result = 0L;
            }
            this.level.func_146180_a(Out = Long.toString(result));
            NetworkHandler.instance().sendToServer(new PacketValueConfig("FluidLevelEmitter.Value", Out));
        }
        catch (final NumberFormatException e) {
            this.level.func_146180_a("0");
        }
        catch (final IOException e2) {
            AELog.debug(e2);
        }
    }
    
    protected void func_73869_a(final char character, final int key) throws IOException {
        if (!this.func_146983_a(key)) {
            if ((key == 211 || key == 205 || key == 203 || key == 14 || Character.isDigit(character)) && this.level.func_146201_a(character, key)) {
                try {
                    String Out = this.level.func_146179_b();
                    boolean Fixed = false;
                    while (Out.startsWith("0") && Out.length() > 1) {
                        Out = Out.substring(1);
                        Fixed = true;
                    }
                    if (Fixed) {
                        this.level.func_146180_a(Out);
                    }
                    if (Out.isEmpty()) {
                        Out = "0";
                    }
                    NetworkHandler.instance().sendToServer(new PacketValueConfig("FluidLevelEmitter.Value", Out));
                }
                catch (final IOException e) {
                    AELog.debug(e);
                }
            }
            else {
                super.func_73869_a(character, key);
            }
        }
    }
}
