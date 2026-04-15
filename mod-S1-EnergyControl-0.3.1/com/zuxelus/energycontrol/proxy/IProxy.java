// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.proxy;

import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.containers.ContainerTimer;
import com.zuxelus.energycontrol.tileentities.TileEntityTimer;
import com.zuxelus.energycontrol.containers.ContainerSeedLibrary;
import com.zuxelus.energycontrol.tileentities.TileEntitySeedLibrary;
import com.zuxelus.energycontrol.containers.ContainerSeedAnalyzer;
import com.zuxelus.energycontrol.tileentities.TileEntitySeedAnalyzer;
import com.zuxelus.energycontrol.containers.ContainerAFSU;
import com.zuxelus.energycontrol.tileentities.TileEntityAFSU;
import com.zuxelus.energycontrol.containers.ContainerKitAssembler;
import com.zuxelus.energycontrol.tileentities.TileEntityKitAssembler;
import com.zuxelus.energycontrol.containers.ContainerEnergyCounter;
import com.zuxelus.energycontrol.tileentities.TileEntityEnergyCounter;
import com.zuxelus.energycontrol.containers.ContainerAverageCounter;
import com.zuxelus.energycontrol.tileentities.TileEntityAverageCounter;
import com.zuxelus.energycontrol.containers.ContainerRemoteThermalMonitor;
import com.zuxelus.energycontrol.tileentities.TileEntityRemoteThermalMonitor;
import com.zuxelus.energycontrol.containers.ContainerRangeTrigger;
import com.zuxelus.energycontrol.tileentities.TileEntityRangeTrigger;
import com.zuxelus.energycontrol.containers.ContainerHoloPanel;
import com.zuxelus.energycontrol.tileentities.TileEntityHoloPanel;
import com.zuxelus.energycontrol.containers.ContainerAdvancedInfoPanel;
import com.zuxelus.energycontrol.tileentities.TileEntityAdvancedInfoPanel;
import com.zuxelus.energycontrol.containers.ContainerInfoPanel;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.containers.ContainerCardHolder;
import com.zuxelus.energycontrol.items.cards.ItemCardHolder;
import com.zuxelus.energycontrol.containers.ContainerPortablePanel;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import java.io.File;
import net.minecraftforge.fml.common.network.IGuiHandler;

public interface IProxy extends IGuiHandler
{
    void registerSpecialRenderers();
    
    void registerEventHandlers();
    
    void importSound(final File p0);
    
    String getItemName(final ItemStack p0);
    
    default Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (ID) {
            case 11: {
                return new ContainerPortablePanel(player);
            }
            case 12: {
                if (player.func_184614_ca().func_77973_b() instanceof ItemCardHolder) {
                    return new ContainerCardHolder(player);
                }
                break;
            }
        }
        final TileEntity te = world.func_175625_s(new BlockPos(x, y, z));
        switch (ID) {
            case 4: {
                return new ContainerInfoPanel(player, (TileEntityInfoPanel)te);
            }
            case 9: {
                return new ContainerAdvancedInfoPanel(player, (TileEntityAdvancedInfoPanel)te);
            }
            case 18: {
                return new ContainerHoloPanel(player, (TileEntityInfoPanel)te);
            }
            case 8: {
                return new ContainerRangeTrigger(player, (TileEntityRangeTrigger)te);
            }
            case 3: {
                return new ContainerRemoteThermalMonitor(player, (TileEntityRemoteThermalMonitor)te);
            }
            case 7: {
                return new ContainerAverageCounter(player, (TileEntityAverageCounter)te);
            }
            case 6: {
                return new ContainerEnergyCounter(player, (TileEntityEnergyCounter)te);
            }
            case 13: {
                return new ContainerKitAssembler(player, (TileEntityKitAssembler)te);
            }
            case 14: {
                return new ContainerAFSU(player, (TileEntityAFSU)te);
            }
            case 15: {
                if (te instanceof TileEntitySeedAnalyzer) {
                    return new ContainerSeedAnalyzer(player, (TileEntitySeedAnalyzer)te);
                }
                break;
            }
            case 16: {
                if (te instanceof TileEntitySeedLibrary) {
                    return new ContainerSeedLibrary(player, (TileEntitySeedLibrary)te);
                }
                break;
            }
            case 17: {
                if (te instanceof TileEntityTimer) {
                    return new ContainerTimer(player, (TileEntityTimer)te);
                }
                break;
            }
        }
        return null;
    }
}
