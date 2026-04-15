// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.filter;

import java.io.IOException;
import mekanism.client.gui.GuiMekanism;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.content.filter.IFilter;

@SideOnly(Side.CLIENT)
public abstract class GuiTextFilterBase<FILTER extends IFilter, TILE extends TileEntityContainerBlock> extends GuiFilterBase<FILTER, TILE>
{
    protected ItemStack renderStack;
    protected GuiTextField text;
    
    protected GuiTextFilterBase(final TILE tile, final Container container) {
        super(tile, container);
        this.renderStack = ItemStack.field_190927_a;
    }
    
    protected GuiTextFilterBase(final EntityPlayer player, final TILE tile) {
        super(player, tile);
        this.renderStack = ItemStack.field_190927_a;
    }
    
    protected abstract void setText();
    
    protected abstract GuiTextField createTextField();
    
    protected boolean wasTextboxKey(final char c, final int i) {
        return Character.isLetter(c) || Character.isDigit(c) || GuiMekanism.isTextboxKey(c, i);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        (this.text = this.createTextField()).func_146203_f(24);
        this.text.func_146195_b(true);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.text.func_146178_a();
    }
    
    public void func_73869_a(final char c, final int i) throws IOException {
        if (!this.text.func_146206_l() || i == 1) {
            super.func_73869_a(c, i);
        }
        if (this.text.func_146206_l() && i == 28) {
            this.setText();
            return;
        }
        if (this.wasTextboxKey(c, i)) {
            this.text.func_146201_a(c, i);
        }
    }
}
