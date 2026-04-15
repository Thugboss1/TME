// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.slots;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import forestry.core.render.TextureManagerForestry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.inventory.IInventory;
import javax.annotation.Nullable;
import forestry.core.gui.tooltips.ToolTip;
import forestry.core.gui.tooltips.IToolTipProvider;
import net.minecraft.inventory.Slot;

public class SlotForestry extends Slot implements IToolTipProvider
{
    private boolean isPhantom;
    private boolean canAdjustPhantom;
    private boolean canShift;
    private int stackLimit;
    @Nullable
    private ToolTip toolTips;
    
    public SlotForestry(final IInventory inventory, final int slotIndex, final int xPos, final int yPos) {
        super(inventory, slotIndex, xPos, yPos);
        this.canAdjustPhantom = true;
        this.canShift = true;
        if (FMLCommonHandler.instance().getSide() == Side.CLIENT) {
            this.setBackgroundLocation(TextureManagerForestry.getInstance().getGuiTextureMap());
        }
        this.stackLimit = -1;
    }
    
    public SlotForestry setPhantom() {
        this.isPhantom = true;
        return this;
    }
    
    public SlotForestry blockShift() {
        this.canShift = false;
        return this;
    }
    
    public void func_75215_d(final ItemStack itemStack) {
        if (!this.isPhantom() || this.canAdjustPhantom()) {
            super.func_75215_d(itemStack);
        }
    }
    
    public SlotForestry setCanAdjustPhantom(final boolean canAdjust) {
        this.canAdjustPhantom = canAdjust;
        return this;
    }
    
    public SlotForestry setStackLimit(final int limit) {
        this.stackLimit = limit;
        return this;
    }
    
    public boolean isPhantom() {
        return this.isPhantom;
    }
    
    public boolean canAdjustPhantom() {
        return this.canAdjustPhantom;
    }
    
    public boolean func_82869_a(final EntityPlayer stack) {
        return !this.isPhantom();
    }
    
    public boolean canShift() {
        return this.canShift;
    }
    
    public int func_75219_a() {
        if (this.stackLimit < 0) {
            return super.func_75219_a();
        }
        return this.stackLimit;
    }
    
    public void setToolTips(final ToolTip toolTips) {
        this.toolTips = toolTips;
    }
    
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        return this.toolTips;
    }
    
    public boolean isToolTipVisible() {
        return this.func_75211_c().func_190926_b();
    }
    
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        return mouseX >= this.field_75223_e && mouseX <= this.field_75223_e + 16 && mouseY >= this.field_75221_f && mouseY <= this.field_75221_f + 16;
    }
}
