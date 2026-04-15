// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.proxy;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemStack;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IReloadableResourceManager;
import com.zuxelus.energycontrol.utils.SoundHelper;
import java.io.File;
import com.zuxelus.energycontrol.ServerTickHandler;
import com.zuxelus.energycontrol.ClientTickHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.gui.GuiTimer;
import com.zuxelus.energycontrol.containers.ContainerTimer;
import com.zuxelus.energycontrol.gui.GuiSeedLibrary;
import com.zuxelus.energycontrol.containers.ContainerSeedLibrary;
import com.zuxelus.energycontrol.tileentities.TileEntitySeedLibrary;
import com.zuxelus.energycontrol.gui.GuiSeedAnalyzer;
import com.zuxelus.energycontrol.containers.ContainerSeedAnalyzer;
import com.zuxelus.energycontrol.tileentities.TileEntitySeedAnalyzer;
import com.zuxelus.energycontrol.gui.GuiAFSU;
import com.zuxelus.energycontrol.containers.ContainerAFSU;
import com.zuxelus.energycontrol.tileentities.TileEntityAFSU;
import com.zuxelus.energycontrol.gui.GuiKitAssembler;
import com.zuxelus.energycontrol.containers.ContainerKitAssembler;
import com.zuxelus.energycontrol.tileentities.TileEntityKitAssembler;
import com.zuxelus.energycontrol.gui.GuiEnergyCounter;
import com.zuxelus.energycontrol.containers.ContainerEnergyCounter;
import com.zuxelus.energycontrol.tileentities.TileEntityEnergyCounter;
import com.zuxelus.energycontrol.gui.GuiAverageCounter;
import com.zuxelus.energycontrol.containers.ContainerAverageCounter;
import com.zuxelus.energycontrol.tileentities.TileEntityAverageCounter;
import com.zuxelus.energycontrol.gui.GuiRemoteThermalMonitor;
import com.zuxelus.energycontrol.containers.ContainerRemoteThermalMonitor;
import com.zuxelus.energycontrol.gui.GuiRangeTrigger;
import com.zuxelus.energycontrol.containers.ContainerRangeTrigger;
import com.zuxelus.energycontrol.tileentities.TileEntityRangeTrigger;
import com.zuxelus.energycontrol.gui.GuiHoloPanel;
import com.zuxelus.energycontrol.containers.ContainerHoloPanel;
import com.zuxelus.energycontrol.gui.GuiAdvancedInfoPanel;
import com.zuxelus.energycontrol.containers.ContainerAdvancedInfoPanel;
import com.zuxelus.zlib.containers.ContainerBase;
import com.zuxelus.energycontrol.gui.GuiInfoPanel;
import com.zuxelus.energycontrol.containers.ContainerInfoPanel;
import com.zuxelus.energycontrol.gui.GuiIndustrialAlarm;
import com.zuxelus.energycontrol.tileentities.TileEntityIndustrialAlarm;
import com.zuxelus.energycontrol.gui.GuiHowlerAlarm;
import com.zuxelus.energycontrol.tileentities.TileEntityHowlerAlarm;
import com.zuxelus.energycontrol.gui.GuiThermalMonitor;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.gui.GuiCardHolder;
import com.zuxelus.energycontrol.items.cards.ItemCardHolder;
import com.zuxelus.energycontrol.gui.GuiPortablePanel;
import com.zuxelus.energycontrol.containers.ContainerPortablePanel;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.zuxelus.energycontrol.renderers.TileEntityTimerRenderer;
import com.zuxelus.energycontrol.tileentities.TileEntityTimer;
import com.zuxelus.energycontrol.renderers.TileEntityHoloPanelRenderer;
import com.zuxelus.energycontrol.tileentities.TileEntityHoloPanel;
import com.zuxelus.energycontrol.renderers.TEAdvancedInfoPanelExtenderRenderer;
import com.zuxelus.energycontrol.tileentities.TileEntityAdvancedInfoPanelExtender;
import com.zuxelus.energycontrol.renderers.TEAdvancedInfoPanelRenderer;
import com.zuxelus.energycontrol.tileentities.TileEntityAdvancedInfoPanel;
import com.zuxelus.energycontrol.renderers.TEInfoPanelExtenderRenderer;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanelExtender;
import com.zuxelus.energycontrol.renderers.TileEntityInfoPanelRenderer;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import com.zuxelus.energycontrol.renderers.TERemoteThermalMonitorRenderer;
import com.zuxelus.energycontrol.tileentities.TileEntityRemoteThermalMonitor;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.zuxelus.energycontrol.renderers.TEThermalMonitorRenderer;
import com.zuxelus.energycontrol.tileentities.TileEntityThermalMonitor;

public class ClientProxy implements IProxy
{
    @Override
    public void registerSpecialRenderers() {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityThermalMonitor.class, (TileEntitySpecialRenderer)new TEThermalMonitorRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityRemoteThermalMonitor.class, (TileEntitySpecialRenderer)new TERemoteThermalMonitorRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityInfoPanel.class, (TileEntitySpecialRenderer)new TileEntityInfoPanelRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityInfoPanelExtender.class, (TileEntitySpecialRenderer)new TEInfoPanelExtenderRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityAdvancedInfoPanel.class, (TileEntitySpecialRenderer)new TEAdvancedInfoPanelRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityAdvancedInfoPanelExtender.class, (TileEntitySpecialRenderer)new TEAdvancedInfoPanelExtenderRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityHoloPanel.class, (TileEntitySpecialRenderer)new TileEntityHoloPanelRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityTimer.class, (TileEntitySpecialRenderer)new TileEntityTimerRenderer());
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (ID) {
            case 11: {
                return new GuiPortablePanel(new ContainerPortablePanel(player));
            }
            case 12: {
                if (player.func_184614_ca().func_77973_b() instanceof ItemCardHolder) {
                    return new GuiCardHolder(player);
                }
                break;
            }
        }
        final TileEntity te = world.func_175625_s(new BlockPos(x, y, z));
        switch (ID) {
            case 0: {
                if (te instanceof TileEntityThermalMonitor) {
                    return new GuiThermalMonitor((TileEntityThermalMonitor)te);
                }
                break;
            }
            case 2: {
                if (te instanceof TileEntityHowlerAlarm) {
                    return new GuiHowlerAlarm((TileEntityHowlerAlarm)te);
                }
            }
            case 1: {
                if (te instanceof TileEntityIndustrialAlarm) {
                    return new GuiIndustrialAlarm((TileEntityHowlerAlarm)te);
                }
                break;
            }
            case 4: {
                if (te instanceof TileEntityInfoPanel) {
                    return new GuiInfoPanel(new ContainerInfoPanel(player, (TileEntityInfoPanel)te));
                }
                break;
            }
            case 9: {
                if (te instanceof TileEntityAdvancedInfoPanel) {
                    return new GuiAdvancedInfoPanel(new ContainerAdvancedInfoPanel(player, (TileEntityAdvancedInfoPanel)te));
                }
                break;
            }
            case 18: {
                if (te instanceof TileEntityHoloPanel) {
                    return new GuiHoloPanel(new ContainerHoloPanel(player, (TileEntityInfoPanel)te));
                }
                break;
            }
            case 8: {
                if (te instanceof TileEntityRangeTrigger) {
                    return new GuiRangeTrigger(new ContainerRangeTrigger(player, (TileEntityRangeTrigger)te));
                }
                break;
            }
            case 3: {
                if (te instanceof TileEntityRemoteThermalMonitor) {
                    return new GuiRemoteThermalMonitor(new ContainerRemoteThermalMonitor(player, (TileEntityRemoteThermalMonitor)te));
                }
                break;
            }
            case 7: {
                if (te instanceof TileEntityAverageCounter) {
                    return new GuiAverageCounter(new ContainerAverageCounter(player, (TileEntityAverageCounter)te));
                }
                break;
            }
            case 6: {
                if (te instanceof TileEntityEnergyCounter) {
                    return new GuiEnergyCounter(new ContainerEnergyCounter(player, (TileEntityEnergyCounter)te));
                }
                break;
            }
            case 13: {
                if (te instanceof TileEntityKitAssembler) {
                    return new GuiKitAssembler(new ContainerKitAssembler(player, (TileEntityKitAssembler)te));
                }
                break;
            }
            case 14: {
                if (te instanceof TileEntityAFSU) {
                    return new GuiAFSU(new ContainerAFSU(player, (TileEntityAFSU)te));
                }
                break;
            }
            case 15: {
                if (te instanceof TileEntitySeedAnalyzer) {
                    return new GuiSeedAnalyzer(new ContainerSeedAnalyzer(player, (TileEntitySeedAnalyzer)te));
                }
                break;
            }
            case 16: {
                if (te instanceof TileEntitySeedLibrary) {
                    return new GuiSeedLibrary(new ContainerSeedLibrary(player, (TileEntitySeedLibrary)te));
                }
                break;
            }
            case 17: {
                if (te instanceof TileEntityTimer) {
                    return new GuiTimer(new ContainerTimer(player, (TileEntityTimer)te));
                }
                break;
            }
        }
        return null;
    }
    
    @Override
    public void registerEventHandlers() {
        MinecraftForge.EVENT_BUS.register((Object)ClientTickHandler.instance);
        MinecraftForge.EVENT_BUS.register((Object)ServerTickHandler.instance);
    }
    
    @Override
    public void importSound(final File configFolder) {
        SoundHelper.initSound(configFolder);
        ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a((IResourceManagerReloadListener)new SoundHelper.SoundLoader());
        SoundHelper.importSound();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getItemName(final ItemStack stack) {
        final List<String> list = stack.func_82840_a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (ITooltipFlag)ITooltipFlag.TooltipFlags.NORMAL);
        if (list.size() == 0) {
            return stack.func_77973_b().func_77658_a();
        }
        return list.get(0);
    }
}
