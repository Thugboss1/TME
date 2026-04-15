// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.core.AELog;
import appeng.core.sync.packets.PacketValueConfig;
import java.io.IOException;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketConfigButton;
import appeng.core.sync.network.NetworkHandler;
import org.lwjgl.input.Mouse;
import appeng.core.localization.GuiText;
import appeng.api.config.Upgrades;
import appeng.core.AEConfig;
import appeng.api.config.YesNo;
import appeng.api.config.FuzzyMode;
import appeng.api.config.RedstoneMode;
import appeng.api.config.LevelType;
import appeng.api.config.Settings;
import net.minecraft.client.gui.GuiTextField;
import appeng.container.implementations.ContainerUpgradeable;
import appeng.container.implementations.ContainerLevelEmitter;
import appeng.parts.automation.PartLevelEmitter;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiImgButton;
import net.minecraft.client.gui.GuiButton;
import appeng.client.gui.widgets.GuiNumberBox;

public class GuiLevelEmitter extends GuiUpgradeable
{
    private GuiNumberBox level;
    private GuiButton plus1;
    private GuiButton plus10;
    private GuiButton plus100;
    private GuiButton plus1000;
    private GuiButton minus1;
    private GuiButton minus10;
    private GuiButton minus100;
    private GuiButton minus1000;
    private GuiImgButton levelMode;
    private GuiImgButton craftingMode;
    
    public GuiLevelEmitter(final InventoryPlayer inventoryPlayer, final PartLevelEmitter te) {
        super(new ContainerLevelEmitter(inventoryPlayer, te));
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        (this.level = new GuiNumberBox(this.field_146289_q, this.field_147003_i + 24, this.field_147009_r + 43, 79, this.field_146289_q.field_78288_b, Long.class)).func_146185_a(false);
        this.level.func_146203_f(16);
        this.level.func_146193_g(16777215);
        this.level.func_146189_e(true);
        this.level.func_146195_b(true);
        ((ContainerLevelEmitter)this.field_147002_h).setTextField(this.level);
    }
    
    @Override
    protected void addButtons() {
        this.levelMode = new GuiImgButton(this.field_147003_i - 18, this.field_147009_r + 8, Settings.LEVEL_TYPE, LevelType.ITEM_LEVEL);
        this.redstoneMode = new GuiImgButton(this.field_147003_i - 18, this.field_147009_r + 28, Settings.REDSTONE_EMITTER, RedstoneMode.LOW_SIGNAL);
        this.fuzzyMode = new GuiImgButton(this.field_147003_i - 18, this.field_147009_r + 48, Settings.FUZZY_MODE, FuzzyMode.IGNORE_ALL);
        this.craftingMode = new GuiImgButton(this.field_147003_i - 18, this.field_147009_r + 48, Settings.CRAFT_VIA_REDSTONE, YesNo.NO);
        final int a = AEConfig.instance().levelByStackAmounts(0);
        final int b = AEConfig.instance().levelByStackAmounts(1);
        final int c = AEConfig.instance().levelByStackAmounts(2);
        final int d = AEConfig.instance().levelByStackAmounts(3);
        this.field_146292_n.add(this.plus1 = new GuiButton(0, this.field_147003_i + 20, this.field_147009_r + 17, 22, 20, "+" + a));
        this.field_146292_n.add(this.plus10 = new GuiButton(0, this.field_147003_i + 48, this.field_147009_r + 17, 28, 20, "+" + b));
        this.field_146292_n.add(this.plus100 = new GuiButton(0, this.field_147003_i + 82, this.field_147009_r + 17, 32, 20, "+" + c));
        this.field_146292_n.add(this.plus1000 = new GuiButton(0, this.field_147003_i + 120, this.field_147009_r + 17, 38, 20, "+" + d));
        this.field_146292_n.add(this.minus1 = new GuiButton(0, this.field_147003_i + 20, this.field_147009_r + 59, 22, 20, "-" + a));
        this.field_146292_n.add(this.minus10 = new GuiButton(0, this.field_147003_i + 48, this.field_147009_r + 59, 28, 20, "-" + b));
        this.field_146292_n.add(this.minus100 = new GuiButton(0, this.field_147003_i + 82, this.field_147009_r + 59, 32, 20, "-" + c));
        this.field_146292_n.add(this.minus1000 = new GuiButton(0, this.field_147003_i + 120, this.field_147009_r + 59, 38, 20, "-" + d));
        this.field_146292_n.add(this.levelMode);
        this.field_146292_n.add(this.redstoneMode);
        this.field_146292_n.add(this.fuzzyMode);
        this.field_146292_n.add(this.craftingMode);
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        final boolean notCraftingMode = this.bc.getInstalledUpgrades(Upgrades.CRAFTING) == 0;
        this.level.func_146184_c(notCraftingMode);
        this.plus1.field_146124_l = notCraftingMode;
        this.plus10.field_146124_l = notCraftingMode;
        this.plus100.field_146124_l = notCraftingMode;
        this.plus1000.field_146124_l = notCraftingMode;
        this.minus1.field_146124_l = notCraftingMode;
        this.minus10.field_146124_l = notCraftingMode;
        this.minus100.field_146124_l = notCraftingMode;
        this.minus1000.field_146124_l = notCraftingMode;
        this.levelMode.field_146124_l = notCraftingMode;
        this.redstoneMode.field_146124_l = notCraftingMode;
        super.drawFG(offsetX, offsetY, mouseX, mouseY);
        if (this.craftingMode != null) {
            this.craftingMode.set(((ContainerLevelEmitter)this.cvb).getCraftingMode());
        }
        if (this.levelMode != null) {
            this.levelMode.set(((ContainerLevelEmitter)this.cvb).getLevelMode());
        }
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        super.drawBG(offsetX, offsetY, mouseX, mouseY);
        this.level.func_146194_f();
    }
    
    @Override
    protected void handleButtonVisibility() {
        this.craftingMode.setVisibility(this.bc.getInstalledUpgrades(Upgrades.CRAFTING) > 0);
        this.fuzzyMode.setVisibility(this.bc.getInstalledUpgrades(Upgrades.FUZZY) > 0);
    }
    
    @Override
    protected String getBackground() {
        return "guis/lvlemitter.png";
    }
    
    @Override
    protected GuiText getName() {
        return GuiText.LevelEmitter;
    }
    
    @Override
    protected void func_146284_a(final GuiButton btn) throws IOException {
        super.func_146284_a(btn);
        final boolean backwards = Mouse.isButtonDown(1);
        if (btn == this.craftingMode) {
            NetworkHandler.instance().sendToServer(new PacketConfigButton(this.craftingMode.getSetting(), backwards));
        }
        if (btn == this.levelMode) {
            NetworkHandler.instance().sendToServer(new PacketConfigButton(this.levelMode.getSetting(), backwards));
        }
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
            NetworkHandler.instance().sendToServer(new PacketValueConfig("LevelEmitter.Value", Out));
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
                    NetworkHandler.instance().sendToServer(new PacketValueConfig("LevelEmitter.Value", Out));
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
