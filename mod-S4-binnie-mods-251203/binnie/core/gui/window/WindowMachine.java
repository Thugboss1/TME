// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.window;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;
import javax.annotation.Nullable;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.minecraft.Window;

public abstract class WindowMachine extends Window
{
    public WindowMachine(final int width, final int height, final EntityPlayer player, @Nullable final IInventory inventory, final Side side) {
        super(width, height, player, inventory, side);
    }
    
    public abstract String getTitle();
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initialiseClient() {
        this.setTitle(this.getTitle());
    }
}
