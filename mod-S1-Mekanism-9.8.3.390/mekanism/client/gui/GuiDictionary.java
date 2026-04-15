// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import java.io.IOException;
import java.util.List;
import mekanism.client.sound.SoundHandler;
import net.minecraft.init.SoundEvents;
import mekanism.common.OreDictCache;
import net.minecraft.inventory.Slot;
import org.lwjgl.input.Keyboard;
import mekanism.client.render.MekanismRenderer;
import mekanism.common.util.LangUtils;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerDictionary;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.client.gui.element.GuiScrollList;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiDictionary extends GuiMekanism
{
    public ItemStack itemType;
    private final GuiScrollList scrollList;
    
    public GuiDictionary(final InventoryPlayer inventory) {
        super(new ContainerDictionary(inventory));
        this.itemType = ItemStack.field_190927_a;
        this.addGuiElement(this.scrollList = new GuiScrollList(this, this.getGuiLocation(), 8, 30, 160, 4));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(LangUtils.localize("item.Dictionary.name"), 64, 5, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
        this.renderItem(this.itemType, 6, 6);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        if (xAxis >= 6 && xAxis <= 22 && yAxis >= 6 && yAxis <= 22) {
            final int x = this.field_147003_i + 6;
            final int y = this.field_147009_r + 6;
            func_73734_a(x, y, x + 16, y + 16, -2130706433);
            MekanismRenderer.resetColor();
        }
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    @Override
    protected void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        if (button == 0) {
            if (Keyboard.isKeyDown(42)) {
                Slot hovering = null;
                for (int i = 0; i < this.field_147002_h.field_75151_b.size(); ++i) {
                    final Slot slot = this.field_147002_h.field_75151_b.get(i);
                    if (this.func_146981_a(slot, mouseX, mouseY)) {
                        hovering = slot;
                        break;
                    }
                }
                if (hovering != null) {
                    final ItemStack stack = hovering.func_75211_c();
                    if (!stack.func_190926_b()) {
                        (this.itemType = stack.func_77946_l()).func_190920_e(1);
                        this.scrollList.setText(OreDictCache.getOreDictName(this.itemType));
                        SoundHandler.playSound(SoundEvents.field_187909_gi);
                        return;
                    }
                }
            }
            if (xAxis >= 6 && xAxis <= 22 && yAxis >= 6 && yAxis <= 22) {
                final ItemStack stack2 = this.field_146297_k.field_71439_g.field_71071_by.func_70445_o();
                if (!stack2.func_190926_b() && !Keyboard.isKeyDown(42)) {
                    (this.itemType = stack2.func_77946_l()).func_190920_e(1);
                    this.scrollList.setText(OreDictCache.getOreDictName(this.itemType));
                }
                else if (stack2.func_190926_b() && Keyboard.isKeyDown(42)) {
                    this.itemType = ItemStack.field_190927_a;
                    this.scrollList.setText(null);
                }
                SoundHandler.playSound(SoundEvents.field_187909_gi);
            }
        }
        super.func_73864_a(mouseX, mouseY, button);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiDictionary.png");
    }
}
