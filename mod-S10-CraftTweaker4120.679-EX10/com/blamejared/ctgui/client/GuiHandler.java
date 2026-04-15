// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.client;

import com.blamejared.ctgui.client.gui.furnace.GuiFurnace;
import com.blamejared.ctgui.api.ContainerBase;
import com.blamejared.ctgui.client.gui.craftingtable.GuiCraftingTable;
import com.blamejared.ctgui.client.gui.furnace.ContainerFurnace;
import com.blamejared.ctgui.client.gui.craftingtable.ContainerCraftingTable;
import com.blamejared.ctgui.api.GuiRegistry;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.blamejared.ctgui.MTRecipe;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public GuiHandler() {
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)MTRecipe.INSTANCE, (IGuiHandler)this);
    }
    
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final String name = GuiRegistry.getName(ID);
        switch (name) {
            case "craftingtable": {
                return new ContainerCraftingTable(player.field_71071_by);
            }
            case "furnace": {
                return new ContainerFurnace(player.field_71071_by);
            }
            default: {
                return null;
            }
        }
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final String name = GuiRegistry.getName(ID);
        switch (name) {
            case "craftingtable": {
                return new GuiCraftingTable(new ContainerCraftingTable(player.field_71071_by));
            }
            case "furnace": {
                return new GuiFurnace(new ContainerFurnace(player.field_71071_by));
            }
            default: {
                return null;
            }
        }
    }
}
