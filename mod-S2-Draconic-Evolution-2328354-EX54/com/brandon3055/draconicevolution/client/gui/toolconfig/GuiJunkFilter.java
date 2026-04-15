// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.toolconfig;

import java.io.IOException;
import net.minecraft.inventory.ClickType;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiBorderedRect;
import net.minecraft.client.Minecraft;
import net.minecraft.inventory.Container;
import net.minecraftforge.items.IItemHandler;
import com.brandon3055.brandonscore.inventory.PlayerSlot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.GuiScreen;
import com.brandon3055.draconicevolution.inventory.ContainerJunkFilter;
import com.brandon3055.brandonscore.client.gui.modulargui_old.ModularGuiContainer;

public class GuiJunkFilter extends ModularGuiContainer<ContainerJunkFilter>
{
    private GuiScreen parent;
    private final EntityPlayer player;
    private final PlayerSlot slot;
    private IItemHandler itemHandler;
    
    public GuiJunkFilter(final EntityPlayer player, final PlayerSlot slot, final IItemHandler itemHandler) {
        super((Container)new ContainerJunkFilter(player, slot, itemHandler));
        this.itemHandler = itemHandler;
        this.parent = Minecraft.func_71410_x().field_71462_r;
        this.player = player;
        this.slot = slot;
        this.field_146999_f = 176;
        this.field_147000_g = 112 + 18 * (itemHandler.getSlots() / 9);
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.manager.clear();
        this.manager.add((MGuiElementBase)new MGuiBorderedRect((IModularGui)this, this.getGuiLeft(), this.getGuiTop(), this.xSize(), this.ySize()).setBorderColour(-16755371).setFillColour(-1358954496).setBorderWidth(2));
        this.manager.add((MGuiElementBase)new MGuiLabel((IModularGui)this, this.getGuiLeft(), this.getGuiTop() + 3, this.xSize(), 12, I18n.func_135052_a("gui.de.junkFilter.name", new Object[0])).setTextColour(65535));
        for (int i = 0; i < this.itemHandler.getSlots(); ++i) {
            final int x = i % 9 * 18;
            int y = i / 9 * 18;
            if (i / 9 == 3) {
                y += 4;
            }
            this.manager.add((MGuiElementBase)new MGuiBorderedRect((IModularGui)this, this.guiLeft() + x + 7, this.guiTop() + y + 20, 18, 18).setFillColour(-7631989).setBorderColour(-65536));
        }
        for (int i = 0; i < 36; ++i) {
            final int x = i % 9 * 18;
            int y = i / 9 * 18;
            if (i / 9 == 3) {
                y += 4;
            }
            this.manager.add((MGuiElementBase)new MGuiBorderedRect((IModularGui)this, this.guiLeft() + x + 7, this.guiTop() + this.ySize() - 84 + y, 18, 18).setFillColour(-7631989));
        }
        this.manager.initElements();
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (this.manager.keyTyped(typedChar, keyCode)) {
            return;
        }
        if (keyCode == 1 || this.field_146297_k.field_71474_y.field_151445_Q.isActiveAndMatches(keyCode)) {
            this.field_146297_k.field_71439_g.func_71053_j();
            if (this.parent != null) {
                Minecraft.func_71410_x().func_147108_a(this.parent);
            }
        }
        this.func_146983_a(keyCode);
        if (this.field_147006_u != null && this.field_147006_u.func_75216_d()) {
            if (this.field_146297_k.field_71474_y.field_74322_I.isActiveAndMatches(keyCode)) {
                this.func_184098_a(this.field_147006_u, this.field_147006_u.field_75222_d, 0, ClickType.CLONE);
            }
            else if (this.field_146297_k.field_71474_y.field_74316_C.isActiveAndMatches(keyCode)) {
                this.func_184098_a(this.field_147006_u, this.field_147006_u.field_75222_d, (int)(func_146271_m() ? 1 : 0), ClickType.THROW);
            }
        }
    }
}
