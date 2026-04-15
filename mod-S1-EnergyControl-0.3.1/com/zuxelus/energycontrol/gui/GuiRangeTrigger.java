// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui;

import net.minecraft.client.resources.I18n;
import com.zuxelus.energycontrol.network.NetworkHelper;
import net.minecraft.nbt.NBTTagCompound;
import com.zuxelus.energycontrol.gui.controls.GuiRangeTriggerInvertRedstone;
import com.zuxelus.energycontrol.tileentities.TileEntityRangeTrigger;
import net.minecraft.client.gui.GuiButton;
import com.zuxelus.energycontrol.gui.controls.CompactButton;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.containers.ContainerRangeTrigger;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zuxelus.zlib.gui.GuiContainerBase;

@SideOnly(Side.CLIENT)
public class GuiRangeTrigger extends GuiContainerBase
{
    private static final ResourceLocation TEXTURE;
    private ContainerRangeTrigger container;
    private ItemStack prevCard;
    
    public GuiRangeTrigger(final ContainerRangeTrigger container) {
        super(container, "tile.range_trigger.name", GuiRangeTrigger.TEXTURE);
        this.container = container;
        this.field_147000_g = 190;
    }
    
    private void initControls() {
        final ItemStack card = this.container.func_75139_a(0).func_75211_c();
        if (!card.func_190926_b() && card.equals(this.prevCard)) {
            return;
        }
        this.field_146292_n.clear();
        this.prevCard = card;
        for (int i = 0; i < 10; ++i) {
            this.func_189646_b((GuiButton)new CompactButton(i * 10, this.field_147003_i + 30 + i * 12 + (i + 2) / 3 * 6, this.field_147009_r + 20, 12, 12, "-"));
            this.func_189646_b((GuiButton)new CompactButton(i * 10 + 1, this.field_147003_i + 30 + i * 12 + (i + 2) / 3 * 6, this.field_147009_r + 42, 12, 12, "+"));
        }
        for (int i = 0; i < 10; ++i) {
            this.func_189646_b((GuiButton)new CompactButton(100 + i * 10, this.field_147003_i + 30 + i * 12 + (i + 2) / 3 * 6, this.field_147009_r + 57, 12, 12, "-"));
            this.func_189646_b((GuiButton)new CompactButton(100 + i * 10 + 1, this.field_147003_i + 30 + i * 12 + (i + 2) / 3 * 6, this.field_147009_r + 79, 12, 12, "+"));
        }
        this.func_189646_b((GuiButton)new GuiRangeTriggerInvertRedstone(0, this.field_147003_i + 8, this.field_147009_r + 62, (TileEntityRangeTrigger)this.container.te));
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.initControls();
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    private void renderValue(double value, int x, final int y) {
        x += 114;
        for (int i = 0; i < 10; ++i) {
            final byte digit = (byte)(value % 10.0);
            final String str = Byte.toString(digit);
            this.field_146289_q.func_78276_b(str, x - 12 * i - this.field_146289_q.func_78263_a(str.charAt(0)) / 2 + (9 - i + 2) / 3 * 6, y, 4210752);
            value /= 10.0;
        }
    }
    
    protected void func_146284_a(final GuiButton button) {
        if (button instanceof GuiRangeTriggerInvertRedstone) {
            return;
        }
        int id = button.field_146127_k;
        final boolean isPlus = id % 2 == 1;
        id /= 10;
        final int power = 9 - id % 10;
        id /= 10;
        final boolean isEnd = id % 2 == 1;
        long newValue;
        final long initValue = newValue = (isEnd ? ((TileEntityRangeTrigger)this.container.te).levelEnd : ((TileEntityRangeTrigger)this.container.te).levelStart);
        final long delta = (long)Math.pow(10.0, power);
        final long digit = initValue / delta % 10L;
        if ((digit == 0L && !isPlus) || (digit == 9L && isPlus)) {
            return;
        }
        if (isPlus && digit < 9L) {
            newValue += delta;
        }
        else if (!isPlus && digit > 0L) {
            newValue -= delta;
        }
        if (newValue != initValue && ((isEnd && newValue >= ((TileEntityRangeTrigger)this.container.te).levelStart) || (!isEnd && ((TileEntityRangeTrigger)this.container.te).levelEnd >= newValue))) {
            final TileEntityRangeTrigger trigger = (TileEntityRangeTrigger)this.container.te;
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74772_a("value", newValue);
            if (isEnd) {
                tag.func_74768_a("type", 3);
                NetworkHelper.updateSeverTileEntity(trigger.func_174877_v(), tag);
                trigger.setLevelEnd(newValue);
            }
            else {
                tag.func_74768_a("type", 1);
                NetworkHelper.updateSeverTileEntity(trigger.func_174877_v(), tag);
                trigger.setLevelStart(newValue);
            }
        }
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.drawCenteredText(this.name, this.field_146999_f, 6);
        this.drawLeftAlignedText(I18n.func_135052_a("container.inventory", new Object[0]), 8, this.field_147000_g - 96 + 2);
        this.renderValue((double)((TileEntityRangeTrigger)this.container.te).levelStart, 30, 33);
        this.renderValue((double)((TileEntityRangeTrigger)this.container.te).levelEnd, 30, 70);
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol:textures/gui/gui_range_trigger.png");
    }
}
