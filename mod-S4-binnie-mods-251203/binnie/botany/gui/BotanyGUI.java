// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.gui;

import net.minecraft.tileentity.TileEntity;
import binnie.design.gui.WindowDesigner;
import binnie.botany.gui.database.WindowBotanistDatabase;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.math.BlockPos;
import binnie.core.gui.minecraft.Window;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.IBinnieGUID;

public enum BotanyGUI implements IBinnieGUID
{
    DATABASE, 
    DATABASE_MASTER, 
    TILEWORKER;
    
    @Override
    public Window getWindow(final EntityPlayer player, final World world, final int x, final int y, final int z, final Side side) {
        Window window = null;
        final TileEntity tileEntity = world.func_175625_s(new BlockPos(x, y, z));
        IInventory inventory = null;
        if (tileEntity instanceof IInventory) {
            inventory = (IInventory)tileEntity;
        }
        switch (this) {
            case DATABASE:
            case DATABASE_MASTER: {
                window = WindowBotanistDatabase.create(player, side, this != BotanyGUI.DATABASE);
                break;
            }
            case TILEWORKER: {
                window = WindowDesigner.create(player, inventory, side);
                break;
            }
        }
        return window;
    }
}
