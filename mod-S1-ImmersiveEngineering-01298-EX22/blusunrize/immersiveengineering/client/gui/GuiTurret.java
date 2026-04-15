// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui;

import java.io.IOException;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import java.util.List;
import net.minecraftforge.fluids.IFluidTank;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.util.EnumFacing;
import java.util.ArrayList;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import blusunrize.immersiveengineering.common.util.network.MessageTileSync;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.gui.GuiButton;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTurretGun;
import blusunrize.immersiveengineering.client.gui.elements.GuiButtonState;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTurretChem;
import blusunrize.immersiveengineering.client.gui.elements.GuiButtonCheckbox;
import blusunrize.immersiveengineering.client.gui.elements.GuiButtonIE;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import blusunrize.immersiveengineering.client.gui.elements.GuiReactiveList;
import org.lwjgl.input.Keyboard;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.gui.ContainerTurret;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.gui.GuiTextField;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTurret;

public class GuiTurret extends GuiIEContainerBase
{
    public TileEntityTurret tile;
    private GuiTextField nameField;
    
    public GuiTurret(final InventoryPlayer inventoryPlayer, final TileEntityTurret tile) {
        super(new ContainerTurret(inventoryPlayer, tile));
        this.tile = tile;
        this.field_147000_g = 190;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        Keyboard.enableRepeatEvents(true);
        (this.nameField = new GuiTextField(0, this.field_146289_q, this.field_147003_i + 11, this.field_147009_r + 88, 58, 12)).func_146193_g(-1);
        this.nameField.func_146204_h(-1);
        this.nameField.func_146185_a(false);
        this.nameField.func_146203_f(30);
        this.field_146292_n.clear();
        this.field_146292_n.add(new GuiReactiveList((GuiScreen)this, 0, this.field_147003_i + 10, this.field_147009_r + 10, 60, 72, (String[])this.tile.targetList.toArray(new String[this.tile.targetList.size()])).setPadding(0, 0, 2, 2).setFormatting(1.0f, false));
        this.field_146292_n.add(new GuiButtonIE(1, this.field_147003_i + 74, this.field_147009_r + 84, 24, 16, I18n.func_135052_a("gui.immersiveengineering.config.turret.add", new Object[0]), "immersiveengineering:textures/gui/turret.png", 176, 65));
        this.field_146292_n.add(new GuiButtonCheckbox(2, this.field_147003_i + 74, this.field_147009_r + 10, I18n.func_135052_a("gui.immersiveengineering.config.turret.blacklist", new Object[0]), !this.tile.whitelist));
        this.field_146292_n.add(new GuiButtonCheckbox(3, this.field_147003_i + 74, this.field_147009_r + 26, I18n.func_135052_a("gui.immersiveengineering.config.turret.animals", new Object[0]), this.tile.attackAnimals));
        this.field_146292_n.add(new GuiButtonCheckbox(4, this.field_147003_i + 74, this.field_147009_r + 42, I18n.func_135052_a("gui.immersiveengineering.config.turret.players", new Object[0]), this.tile.attackPlayers));
        this.field_146292_n.add(new GuiButtonCheckbox(5, this.field_147003_i + 74, this.field_147009_r + 58, I18n.func_135052_a("gui.immersiveengineering.config.turret.neutrals", new Object[0]), this.tile.attackNeutrals));
        if (this.tile instanceof TileEntityTurretChem) {
            this.field_146292_n.add(new GuiButtonState(6, this.field_147003_i + 135, this.field_147009_r + 68, 14, 14, null, ((TileEntityTurretChem)this.tile).ignite, "immersiveengineering:textures/gui/turret.png", 176, 51, 0));
        }
        else if (this.tile instanceof TileEntityTurretGun) {
            this.field_146292_n.add(new GuiButtonState(6, this.field_147003_i + 134, this.field_147009_r + 31, 16, 16, null, ((TileEntityTurretGun)this.tile).expelCasings, "immersiveengineering:textures/gui/turret.png", 176, 81, 0));
        }
    }
    
    protected void func_146284_a(final GuiButton button) {
        final NBTTagCompound tag = new NBTTagCompound();
        int listOffset = -1;
        if (button.field_146127_k == 0) {
            final int rem = ((GuiReactiveList)button).selectedOption;
            this.tile.targetList.remove(rem);
            tag.func_74768_a("remove", rem);
            listOffset = ((GuiReactiveList)button).getOffset() - 1;
        }
        else if (button.field_146127_k == 1 && !this.nameField.func_146179_b().isEmpty()) {
            final String name = this.nameField.func_146179_b();
            if (!this.tile.targetList.contains(name)) {
                listOffset = this.field_146292_n.get(0).getMaxOffset();
                tag.func_74778_a("add", name);
                this.tile.targetList.add(name);
            }
            this.nameField.func_146180_a("");
        }
        else if (button.field_146127_k == 2) {
            tag.func_74757_a("whitelist", this.tile.whitelist = !((GuiButtonState)button).state);
        }
        else if (button.field_146127_k == 3) {
            tag.func_74757_a("attackAnimals", this.tile.attackAnimals = ((GuiButtonState)button).state);
        }
        else if (button.field_146127_k == 4) {
            tag.func_74757_a("attackPlayers", this.tile.attackPlayers = ((GuiButtonState)button).state);
        }
        else if (button.field_146127_k == 5) {
            tag.func_74757_a("attackNeutrals", this.tile.attackNeutrals = ((GuiButtonState)button).state);
        }
        else if (button.field_146127_k == 6 && this.tile instanceof TileEntityTurretChem) {
            tag.func_74757_a("ignite", ((TileEntityTurretChem)this.tile).ignite = ((GuiButtonState)button).state);
        }
        else if (button.field_146127_k == 6 && this.tile instanceof TileEntityTurretGun) {
            tag.func_74757_a("expelCasings", ((TileEntityTurretGun)this.tile).expelCasings = ((GuiButtonState)button).state);
        }
        if (!tag.func_82582_d()) {
            ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageTileSync(this.tile, tag));
            this.func_73866_w_();
            if (listOffset >= 0) {
                this.field_146292_n.get(0).setOffset(listOffset);
            }
        }
    }
    
    @Override
    public void func_73863_a(final int mx, final int my, final float partial) {
        super.func_73863_a(mx, my, partial);
        this.nameField.func_146194_f();
        final ArrayList<String> tooltip = new ArrayList<String>();
        if (mx >= this.field_147003_i + 158 && mx < this.field_147003_i + 165 && my >= this.field_147009_r + 16 && my < this.field_147009_r + 62) {
            tooltip.add(this.tile.getEnergyStored(null) + "/" + this.tile.getMaxEnergyStored(null) + " IF");
        }
        if (this.tile instanceof TileEntityTurretChem) {
            ClientUtils.handleGuiTank((IFluidTank)((TileEntityTurretChem)this.tile).tank, this.field_147003_i + 134, this.field_147009_r + 16, 16, 47, 196, 0, 20, 51, mx, my, "immersiveengineering:textures/gui/turret.png", tooltip);
            if (mx >= this.field_147003_i + 135 && mx < this.field_147003_i + 149 && my >= this.field_147009_r + 68 && my < this.field_147009_r + 82) {
                tooltip.add(I18n.func_135052_a("gui.immersiveengineering.config.turret.ignite_fluid", new Object[0]));
            }
        }
        else if (this.tile instanceof TileEntityTurretGun && mx >= this.field_147003_i + 134 && mx < this.field_147003_i + 150 && my >= this.field_147009_r + 31 && my < this.field_147009_r + 47) {
            tooltip.add(I18n.func_135052_a("gui.immersiveengineering.config.turret.expel_casings_" + (((TileEntityTurretGun)this.tile).expelCasings ? "on" : "off"), new Object[0]));
        }
        if (!tooltip.isEmpty()) {
            ClientUtils.drawHoveringText(tooltip, mx, my, this.field_146289_q, -1, -1);
            RenderHelper.func_74520_c();
        }
    }
    
    protected void func_146976_a(final float f, final int mx, final int my) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ClientUtils.bindTexture("immersiveengineering:textures/gui/turret.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        final int stored = (int)(46.0f * (this.tile.getEnergyStored(null) / (float)this.tile.getMaxEnergyStored(null)));
        ClientUtils.drawGradientRect(this.field_147003_i + 158, this.field_147009_r + 16 + (46 - stored), this.field_147003_i + 165, this.field_147009_r + 62, -4909824, -10482944);
        if (this.tile instanceof TileEntityTurretChem) {
            this.func_73729_b(this.field_147003_i + 132, this.field_147009_r + 14, 176, 0, 20, 51);
            ClientUtils.handleGuiTank((IFluidTank)((TileEntityTurretChem)this.tile).tank, this.field_147003_i + 134, this.field_147009_r + 16, 16, 47, 196, 0, 20, 51, mx, my, "immersiveengineering:textures/gui/turret.png", null);
        }
        else if (this.tile instanceof TileEntityTurretGun) {
            ClientUtils.drawDarkSlot(this.field_147003_i + 134, this.field_147009_r + 13, 16, 16);
            ClientUtils.drawDarkSlot(this.field_147003_i + 134, this.field_147009_r + 49, 16, 16);
        }
    }
    
    public void func_146281_b() {
        super.func_146281_b();
        Keyboard.enableRepeatEvents(false);
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (this.nameField.func_146206_l() && keyCode == 28) {
            final String name = this.nameField.func_146179_b();
            if (!this.tile.targetList.contains(name)) {
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74778_a("add", name);
                this.tile.targetList.add(name);
                ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageTileSync(this.tile, tag));
                this.func_73866_w_();
                this.field_146292_n.get(0).setOffset(this.field_146292_n.get(0).getMaxOffset());
            }
        }
        else if (!this.nameField.func_146201_a(typedChar, keyCode)) {
            super.func_73869_a(typedChar, keyCode);
        }
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        this.nameField.func_146192_a(mouseX, mouseY, mouseButton);
    }
}
