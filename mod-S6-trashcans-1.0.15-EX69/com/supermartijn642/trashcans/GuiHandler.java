// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans;

import com.supermartijn642.trashcans.screen.UltimateTrashCanScreen;
import com.supermartijn642.trashcans.screen.EnergyTrashCanScreen;
import com.supermartijn642.trashcans.screen.LiquidTrashCanScreen;
import com.supermartijn642.trashcans.screen.ItemTrashCanScreen;
import javax.annotation.Nullable;
import com.supermartijn642.trashcans.screen.UltimateTrashCanContainer;
import com.supermartijn642.trashcans.screen.EnergyTrashCanContainer;
import com.supermartijn642.trashcans.screen.LiquidTrashCanContainer;
import com.supermartijn642.trashcans.screen.ItemTrashCanContainer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    @Nullable
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final BlockPos pos = new BlockPos(x, y, z);
        if (ID == 0) {
            return new ItemTrashCanContainer(player, pos);
        }
        if (ID == 1) {
            return new LiquidTrashCanContainer(player, pos);
        }
        if (ID == 2) {
            return new EnergyTrashCanContainer(player, pos);
        }
        if (ID == 3) {
            return new UltimateTrashCanContainer(player, pos);
        }
        return null;
    }
    
    @Nullable
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final BlockPos pos = new BlockPos(x, y, z);
        if (ID == 0) {
            return new ItemTrashCanScreen(new ItemTrashCanContainer(player, pos));
        }
        if (ID == 1) {
            return new LiquidTrashCanScreen(new LiquidTrashCanContainer(player, pos));
        }
        if (ID == 2) {
            return new EnergyTrashCanScreen(new EnergyTrashCanContainer(player, pos));
        }
        if (ID == 3) {
            return new UltimateTrashCanScreen(new UltimateTrashCanContainer(player, pos));
        }
        return null;
    }
}
