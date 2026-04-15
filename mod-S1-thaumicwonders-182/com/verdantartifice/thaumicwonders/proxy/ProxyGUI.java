// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.proxy;

import com.verdantartifice.thaumicwonders.common.containers.ContainerPrimordialAccelerator;
import com.verdantartifice.thaumicwonders.common.containers.ContainerCatalyzationChamber;
import com.verdantartifice.thaumicwonders.client.gui.GuiPrimordialAccelerator;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TilePrimordialAccelerator;
import com.verdantartifice.thaumicwonders.client.gui.GuiStructureDiviner;
import com.verdantartifice.thaumicwonders.client.gui.GuiMeatyOrb;
import com.verdantartifice.thaumicwonders.client.gui.GuiMeteorb;
import com.verdantartifice.thaumicwonders.client.gui.GuiCatalyzationChamber;
import net.minecraft.util.math.BlockPos;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileCatalyzationChamber;
import com.verdantartifice.thaumicwonders.client.gui.GuiTimewinder;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public class ProxyGUI
{
    public Object getClientGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (id) {
            case 1: {
                return new GuiTimewinder();
            }
            case 2: {
                return new GuiCatalyzationChamber(player.field_71071_by, (TileCatalyzationChamber)world.func_175625_s(new BlockPos(x, y, z)));
            }
            case 3: {
                return new GuiMeteorb(new BlockPos(x, y, z));
            }
            case 4: {
                return new GuiMeatyOrb(new BlockPos(x, y, z));
            }
            case 5: {
                return new GuiStructureDiviner();
            }
            case 6: {
                return new GuiPrimordialAccelerator(player.field_71071_by, (TilePrimordialAccelerator)world.func_175625_s(new BlockPos(x, y, z)));
            }
            default: {
                return null;
            }
        }
    }
    
    public Object getServerGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (id) {
            case 2: {
                return new ContainerCatalyzationChamber(player.field_71071_by, (TileCatalyzationChamber)world.func_175625_s(new BlockPos(x, y, z)));
            }
            case 6: {
                return new ContainerPrimordialAccelerator(player.field_71071_by, (TilePrimordialAccelerator)world.func_175625_s(new BlockPos(x, y, z)));
            }
            default: {
                return null;
            }
        }
    }
}
