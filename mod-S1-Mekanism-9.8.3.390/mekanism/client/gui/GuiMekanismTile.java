// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import java.util.Iterator;
import java.util.List;
import mekanism.api.transmitters.TransmissionType;
import mekanism.common.SideData;
import net.minecraft.item.ItemStack;
import mekanism.common.item.ItemConfigurator;
import net.minecraft.inventory.Slot;
import mekanism.common.base.ISideConfiguration;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

@SideOnly(Side.CLIENT)
public abstract class GuiMekanismTile<TILE extends TileEntityContainerBlock> extends GuiMekanism
{
    protected final TILE tileEntity;
    
    public GuiMekanismTile(final TILE tile, final Container container) {
        super(container);
        this.tileEntity = tile;
    }
    
    public TILE getTileEntity() {
        return this.tileEntity;
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        if (this.tileEntity instanceof ISideConfiguration) {
            Slot hovering = null;
            for (int i = 0; i < this.field_147002_h.field_75151_b.size(); ++i) {
                final Slot slot = this.field_147002_h.field_75151_b.get(i);
                if (this.func_146981_a(slot, mouseX, mouseY)) {
                    hovering = slot;
                    break;
                }
            }
            final ItemStack stack = this.field_146297_k.field_71439_g.field_71071_by.func_70445_o();
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemConfigurator && hovering != null) {
                final SideData data = this.getFromSlot(hovering);
                if (data != null) {
                    this.displayTooltip(data.color + data.localize() + " (" + data.color.getColoredName() + ")", xAxis, yAxis);
                }
            }
        }
    }
    
    private SideData getFromSlot(final Slot slot) {
        if (slot.field_75222_d < this.tileEntity.func_70302_i_()) {
            final ISideConfiguration config = (ISideConfiguration)this.tileEntity;
            final List<SideData> datas = config.getConfig().getOutputs(TransmissionType.ITEM);
            if (datas != null) {
                for (final SideData data : datas) {
                    for (final int id : data.availableSlots) {
                        if (id == slot.getSlotIndex()) {
                            return data;
                        }
                    }
                }
            }
        }
        return null;
    }
}
