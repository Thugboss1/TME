// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.client.gui;

import thaumicenergistics.client.gui.crafting.GuiCraftingStatusBridge;
import thaumicenergistics.client.gui.crafting.GuiCraftConfirmBridge;
import thaumicenergistics.client.gui.crafting.GuiCraftAmountBridge;
import thaumicenergistics.client.gui.part.GuiArcaneTerminal;
import thaumicenergistics.client.gui.part.GuiEssentiaTerminal;
import thaumicenergistics.client.gui.part.GuiEssentiaStorageBus;
import thaumicenergistics.client.gui.part.GuiEssentiaExportBus;
import thaumicenergistics.client.gui.part.GuiEssentiaImportBus;
import javax.annotation.Nullable;
import thaumicenergistics.container.crafting.ContainerCraftingStatusBridge;
import thaumicenergistics.container.crafting.ContainerCraftConfirmBridge;
import thaumicenergistics.container.crafting.ContainerCraftAmountBridge;
import appeng.api.storage.ITerminalHost;
import thaumicenergistics.container.part.ContainerArcaneTerminal;
import thaumicenergistics.part.PartArcaneTerminal;
import thaumicenergistics.container.part.ContainerEssentiaTerminal;
import thaumicenergistics.part.PartEssentiaTerminal;
import thaumicenergistics.container.part.ContainerEssentiaStorageBus;
import thaumicenergistics.part.PartEssentiaStorageBus;
import thaumicenergistics.container.part.ContainerEssentiaExportBus;
import thaumicenergistics.part.PartEssentiaExportBus;
import thaumicenergistics.container.part.ContainerEssentiaImportBus;
import thaumicenergistics.part.PartEssentiaImportBus;
import net.minecraft.tileentity.TileEntity;
import appeng.api.parts.IPartHost;
import appeng.api.parts.IPart;
import net.minecraft.world.World;
import thaumicenergistics.ThaumicEnergistics;
import appeng.api.util.AEPartLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import thaumicenergistics.init.ModGUIs;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public static void openGUI(final ModGUIs gui, final EntityPlayer player) {
        openGUI(gui, player, null);
    }
    
    public static void openGUI(final ModGUIs gui, final EntityPlayer player, final BlockPos pos) {
        openGUI(gui, player, pos, null);
    }
    
    public static void openGUI(final ModGUIs gui, final EntityPlayer player, final BlockPos pos, final AEPartLocation side) {
        if (gui == null) {
            throw new IllegalArgumentException("gui cannot be null!");
        }
        if (player == null) {
            throw new IllegalArgumentException("player cannot be null!");
        }
        if (pos != null) {
            player.openGui((Object)ThaumicEnergistics.INSTANCE, calculateOrdinal(gui, side), player.func_130014_f_(), pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        else {
            player.openGui((Object)ThaumicEnergistics.INSTANCE, calculateOrdinal(gui, side), player.func_130014_f_(), 0, 0, 0);
        }
    }
    
    public static int calculateOrdinal(final ModGUIs gui, AEPartLocation side) {
        if (side == null) {
            side = AEPartLocation.UP;
        }
        return gui.ordinal() << 4 | side.ordinal();
    }
    
    public static ModGUIs getGUIFromOrdinal(final int ordinal) {
        return ModGUIs.values()[ordinal >> 4];
    }
    
    public static AEPartLocation getSideFromOrdinal(final int ordinal) {
        return AEPartLocation.fromOrdinal(ordinal & 0x7);
    }
    
    public static IPart getPartFromWorld(final World world, final BlockPos pos, final AEPartLocation side) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof IPartHost) {
            return ((IPartHost)te).getPart(side);
        }
        return null;
    }
    
    @Nullable
    public Object getServerGuiElement(final int ordinal, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final ModGUIs guiID = getGUIFromOrdinal(ordinal);
        final AEPartLocation side = getSideFromOrdinal(ordinal);
        final IPart part = getPartFromWorld(world, new BlockPos(x, y, z), side);
        switch (guiID) {
            case ESSENTIA_IMPORT_BUS: {
                return new ContainerEssentiaImportBus(player, (PartEssentiaImportBus)part);
            }
            case ESSENTIA_EXPORT_BUS: {
                return new ContainerEssentiaExportBus(player, (PartEssentiaExportBus)part);
            }
            case ESSENTIA_STORAGE_BUS: {
                return new ContainerEssentiaStorageBus(player, (PartEssentiaStorageBus)part);
            }
            case ESSENTIA_TERMINAL: {
                return new ContainerEssentiaTerminal(player, (PartEssentiaTerminal)part);
            }
            case ARCANE_TERMINAL: {
                return new ContainerArcaneTerminal(player, (PartArcaneTerminal)part);
            }
            case AE2_CRAFT_AMOUNT: {
                return new ContainerCraftAmountBridge(player.field_71071_by, (ITerminalHost)part);
            }
            case AE2_CRAFT_CONFIRM: {
                return new ContainerCraftConfirmBridge(player.field_71071_by, (PartArcaneTerminal)part);
            }
            case AE2_CRAFT_STATUS: {
                return new ContainerCraftingStatusBridge(player.field_71071_by, (ITerminalHost)part);
            }
            default: {
                return null;
            }
        }
    }
    
    @Nullable
    public Object getClientGuiElement(final int ordinal, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final ModGUIs guiID = getGUIFromOrdinal(ordinal);
        final AEPartLocation side = getSideFromOrdinal(ordinal);
        final IPart part = getPartFromWorld(world, new BlockPos(x, y, z), side);
        switch (guiID) {
            case ESSENTIA_IMPORT_BUS: {
                return new GuiEssentiaImportBus(new ContainerEssentiaImportBus(player, (PartEssentiaImportBus)part));
            }
            case ESSENTIA_EXPORT_BUS: {
                return new GuiEssentiaExportBus(new ContainerEssentiaExportBus(player, (PartEssentiaExportBus)part));
            }
            case ESSENTIA_STORAGE_BUS: {
                return new GuiEssentiaStorageBus(new ContainerEssentiaStorageBus(player, (PartEssentiaStorageBus)part));
            }
            case ESSENTIA_TERMINAL: {
                return new GuiEssentiaTerminal(new ContainerEssentiaTerminal(player, (PartEssentiaTerminal)part));
            }
            case ARCANE_TERMINAL: {
                return new GuiArcaneTerminal(new ContainerArcaneTerminal(player, (PartArcaneTerminal)part));
            }
            case AE2_CRAFT_AMOUNT: {
                return new GuiCraftAmountBridge(player, (PartArcaneTerminal)part);
            }
            case AE2_CRAFT_CONFIRM: {
                return new GuiCraftConfirmBridge(player.field_71071_by, (PartArcaneTerminal)part);
            }
            case AE2_CRAFT_STATUS: {
                return new GuiCraftingStatusBridge(player.field_71071_by, (PartArcaneTerminal)part);
            }
            default: {
                return null;
            }
        }
    }
}
