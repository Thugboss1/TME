// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync;

import appeng.container.implementations.ContainerCraftingStatus;
import appeng.parts.reporting.PartInterfaceTerminal;
import appeng.container.implementations.ContainerInterfaceTerminal;
import appeng.container.implementations.ContainerCraftConfirm;
import appeng.container.implementations.ContainerCraftAmount;
import appeng.tile.crafting.TileMolecularAssembler;
import appeng.container.implementations.ContainerMAC;
import appeng.tile.misc.TileCellWorkbench;
import appeng.container.implementations.ContainerCellWorkbench;
import appeng.tile.misc.TileInscriber;
import appeng.container.implementations.ContainerInscriber;
import appeng.tile.spatial.TileSpatialIOPort;
import appeng.container.implementations.ContainerSpatialIOPort;
import appeng.fluids.parts.PartFluidLevelEmitter;
import appeng.fluids.container.ContainerFluidLevelEmitter;
import appeng.parts.automation.PartLevelEmitter;
import appeng.container.implementations.ContainerLevelEmitter;
import appeng.fluids.container.ContainerFluidTerminal;
import appeng.parts.reporting.PartPatternTerminal;
import appeng.container.implementations.ContainerPatternTerm;
import appeng.parts.reporting.PartCraftingTerminal;
import appeng.container.implementations.ContainerCraftingTerm;
import appeng.tile.misc.TileSecurityStation;
import appeng.container.implementations.ContainerSecurityStation;
import appeng.helpers.IPriorityHost;
import appeng.container.implementations.ContainerPriority;
import appeng.fluids.parts.PartFluidFormationPlane;
import appeng.fluids.container.ContainerFluidFormationPlane;
import appeng.parts.automation.PartFormationPlane;
import appeng.container.implementations.ContainerFormationPlane;
import appeng.fluids.parts.PartFluidStorageBus;
import appeng.fluids.container.ContainerFluidStorageBus;
import appeng.parts.misc.PartStorageBus;
import appeng.container.implementations.ContainerStorageBus;
import appeng.tile.storage.TileIOPort;
import appeng.container.implementations.ContainerIOPort;
import appeng.fluids.parts.PartSharedFluidBus;
import appeng.fluids.container.ContainerFluidIO;
import appeng.api.implementations.IUpgradeableHost;
import appeng.container.implementations.ContainerUpgradeable;
import appeng.fluids.helper.IFluidInterfaceHost;
import appeng.fluids.container.ContainerFluidInterface;
import appeng.helpers.IInterfaceHost;
import appeng.container.implementations.ContainerInterface;
import appeng.tile.misc.TileCondenser;
import appeng.container.implementations.ContainerCondenser;
import appeng.tile.misc.TileVibrationChamber;
import appeng.container.implementations.ContainerVibrationChamber;
import appeng.tile.storage.TileDrive;
import appeng.container.implementations.ContainerDrive;
import appeng.items.contents.QuartzKnifeObj;
import appeng.container.implementations.ContainerQuartzKnife;
import appeng.container.implementations.ContainerNetworkTool;
import appeng.tile.crafting.TileCraftingTile;
import appeng.container.implementations.ContainerCraftingCPU;
import appeng.api.implementations.guiobjects.INetworkTool;
import appeng.container.implementations.ContainerNetworkStatus;
import appeng.container.implementations.ContainerWirelessTerm;
import appeng.api.implementations.guiobjects.IPortableCell;
import appeng.container.implementations.ContainerMEPortableCell;
import appeng.api.storage.ITerminalHost;
import appeng.container.implementations.ContainerMEMonitorable;
import appeng.tile.networking.TileWireless;
import appeng.container.implementations.ContainerWireless;
import appeng.tile.storage.TileChest;
import appeng.container.implementations.ContainerChest;
import appeng.tile.storage.TileSkyChest;
import appeng.container.implementations.ContainerSkyChest;
import appeng.tile.qnb.TileQuantumBridge;
import appeng.container.implementations.ContainerQNB;
import appeng.tile.grindstone.TileGrinder;
import appeng.container.implementations.ContainerGrinder;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridCache;
import appeng.api.networking.security.ISecurityGrid;
import appeng.api.networking.security.IActionHost;
import appeng.api.util.DimensionalCoord;
import net.minecraft.inventory.Container;
import appeng.client.gui.GuiNull;
import java.lang.reflect.Constructor;
import appeng.api.exceptions.AppEngException;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.container.ContainerOpenContext;
import appeng.container.AEBaseContainer;
import appeng.api.features.IWirelessTermHandler;
import appeng.helpers.WirelessTerminalGuiObject;
import appeng.api.AEApi;
import appeng.api.implementations.guiobjects.IGuiItem;
import appeng.api.parts.IPart;
import net.minecraft.tileentity.TileEntity;
import appeng.container.ContainerNull;
import appeng.api.parts.IPartHost;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import appeng.api.util.AEPartLocation;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import appeng.client.gui.AEBaseGui;
import appeng.util.Platform;
import appeng.api.config.SecurityPermissions;
import net.minecraftforge.fml.common.network.IGuiHandler;

public enum GuiBridge implements IGuiHandler
{
    GUI_Handler, 
    GUI_GRINDER((Class)ContainerGrinder.class, (Class)TileGrinder.class, GuiHostType.WORLD, (SecurityPermissions)null), 
    GUI_QNB((Class)ContainerQNB.class, (Class)TileQuantumBridge.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_SKYCHEST((Class)ContainerSkyChest.class, (Class)TileSkyChest.class, GuiHostType.WORLD, (SecurityPermissions)null), 
    GUI_CHEST((Class)ContainerChest.class, (Class)TileChest.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_WIRELESS((Class)ContainerWireless.class, (Class)TileWireless.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_ME((Class)ContainerMEMonitorable.class, (Class)ITerminalHost.class, GuiHostType.WORLD, (SecurityPermissions)null), 
    GUI_PORTABLE_CELL((Class)ContainerMEPortableCell.class, (Class)IPortableCell.class, GuiHostType.ITEM, (SecurityPermissions)null), 
    GUI_WIRELESS_TERM((Class)ContainerWirelessTerm.class, (Class)WirelessTerminalGuiObject.class, GuiHostType.ITEM, (SecurityPermissions)null), 
    GUI_NETWORK_STATUS((Class)ContainerNetworkStatus.class, (Class)INetworkTool.class, GuiHostType.ITEM, (SecurityPermissions)null), 
    GUI_CRAFTING_CPU((Class)ContainerCraftingCPU.class, (Class)TileCraftingTile.class, GuiHostType.WORLD, SecurityPermissions.CRAFT), 
    GUI_NETWORK_TOOL((Class)ContainerNetworkTool.class, (Class)INetworkTool.class, GuiHostType.ITEM, (SecurityPermissions)null), 
    GUI_QUARTZ_KNIFE((Class)ContainerQuartzKnife.class, (Class)QuartzKnifeObj.class, GuiHostType.ITEM, (SecurityPermissions)null), 
    GUI_DRIVE((Class)ContainerDrive.class, (Class)TileDrive.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_VIBRATION_CHAMBER((Class)ContainerVibrationChamber.class, (Class)TileVibrationChamber.class, GuiHostType.WORLD, (SecurityPermissions)null), 
    GUI_CONDENSER((Class)ContainerCondenser.class, (Class)TileCondenser.class, GuiHostType.WORLD, (SecurityPermissions)null), 
    GUI_INTERFACE((Class)ContainerInterface.class, (Class)IInterfaceHost.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_FLUID_INTERFACE((Class)ContainerFluidInterface.class, (Class)IFluidInterfaceHost.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_BUS((Class)ContainerUpgradeable.class, (Class)IUpgradeableHost.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_BUS_FLUID((Class)ContainerFluidIO.class, (Class)PartSharedFluidBus.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_IOPORT((Class)ContainerIOPort.class, (Class)TileIOPort.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_STORAGEBUS((Class)ContainerStorageBus.class, (Class)PartStorageBus.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_STORAGEBUS_FLUID((Class)ContainerFluidStorageBus.class, (Class)PartFluidStorageBus.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_FORMATION_PLANE((Class)ContainerFormationPlane.class, (Class)PartFormationPlane.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_FLUID_FORMATION_PLANE((Class)ContainerFluidFormationPlane.class, (Class)PartFluidFormationPlane.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_PRIORITY((Class)ContainerPriority.class, (Class)IPriorityHost.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_SECURITY((Class)ContainerSecurityStation.class, (Class)TileSecurityStation.class, GuiHostType.WORLD, SecurityPermissions.SECURITY), 
    GUI_CRAFTING_TERMINAL((Class)ContainerCraftingTerm.class, (Class)PartCraftingTerminal.class, GuiHostType.WORLD, SecurityPermissions.CRAFT), 
    GUI_PATTERN_TERMINAL((Class)ContainerPatternTerm.class, (Class)PartPatternTerminal.class, GuiHostType.WORLD, SecurityPermissions.CRAFT), 
    GUI_FLUID_TERMINAL((Class)ContainerFluidTerminal.class, (Class)ITerminalHost.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_LEVEL_EMITTER((Class)ContainerLevelEmitter.class, (Class)PartLevelEmitter.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_FLUID_LEVEL_EMITTER((Class)ContainerFluidLevelEmitter.class, (Class)PartFluidLevelEmitter.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_SPATIAL_IO_PORT((Class)ContainerSpatialIOPort.class, (Class)TileSpatialIOPort.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_INSCRIBER((Class)ContainerInscriber.class, (Class)TileInscriber.class, GuiHostType.WORLD, (SecurityPermissions)null), 
    GUI_CELL_WORKBENCH((Class)ContainerCellWorkbench.class, (Class)TileCellWorkbench.class, GuiHostType.WORLD, (SecurityPermissions)null), 
    GUI_MAC((Class)ContainerMAC.class, (Class)TileMolecularAssembler.class, GuiHostType.WORLD, (SecurityPermissions)null), 
    GUI_CRAFTING_AMOUNT((Class)ContainerCraftAmount.class, (Class)ITerminalHost.class, GuiHostType.ITEM_OR_WORLD, SecurityPermissions.CRAFT), 
    GUI_CRAFTING_CONFIRM((Class)ContainerCraftConfirm.class, (Class)ITerminalHost.class, GuiHostType.ITEM_OR_WORLD, SecurityPermissions.CRAFT), 
    GUI_INTERFACE_TERMINAL((Class)ContainerInterfaceTerminal.class, (Class)PartInterfaceTerminal.class, GuiHostType.WORLD, SecurityPermissions.BUILD), 
    GUI_CRAFTING_STATUS((Class)ContainerCraftingStatus.class, (Class)ITerminalHost.class, GuiHostType.ITEM_OR_WORLD, SecurityPermissions.CRAFT);
    
    private final Class tileClass;
    private final Class containerClass;
    private Class guiClass;
    private GuiHostType type;
    private SecurityPermissions requiredPermission;
    
    private GuiBridge() {
        this.tileClass = null;
        this.guiClass = null;
        this.containerClass = null;
    }
    
    private GuiBridge(final Class containerClass, final SecurityPermissions requiredPermission) {
        this.requiredPermission = requiredPermission;
        this.containerClass = containerClass;
        this.tileClass = null;
        this.getGui();
    }
    
    private void getGui() {
        if (Platform.isClient()) {
            AEBaseGui.class.getName();
            final String start = this.containerClass.getName();
            final String guiClass = start.replaceFirst("container.", "client.gui.").replace(".Container", ".Gui");
            if (start.equals(guiClass)) {
                throw new IllegalStateException("Unable to find gui class");
            }
            this.guiClass = ReflectionHelper.getClass(this.getClass().getClassLoader(), new String[] { guiClass });
            if (this.guiClass == null) {
                throw new IllegalStateException("Cannot Load class: " + guiClass);
            }
        }
    }
    
    private GuiBridge(final Class containerClass, final Class tileClass, final GuiHostType type, final SecurityPermissions requiredPermission) {
        this.requiredPermission = requiredPermission;
        this.containerClass = containerClass;
        this.type = type;
        this.tileClass = tileClass;
        this.getGui();
    }
    
    public Object getServerGuiElement(final int ordinal, final EntityPlayer player, final World w, final int x, final int y, final int z) {
        final AEPartLocation side = AEPartLocation.fromOrdinal(ordinal & 0x7);
        final GuiBridge ID = values()[ordinal >> 4];
        final boolean stem = (ordinal >> 3 & 0x1) == 0x1;
        if (ID.type.isItem()) {
            ItemStack it = ItemStack.field_190927_a;
            if (stem) {
                it = player.field_71071_by.func_70448_g();
            }
            else if (x >= 0 && x < player.field_71071_by.field_70462_a.size()) {
                it = player.field_71071_by.func_70301_a(x);
            }
            final Object myItem = this.getGuiObject(it, player, w, x, y, z);
            if (myItem != null && ID.CorrectTileOrPart(myItem)) {
                return this.updateGui(ID.ConstructContainer(player.field_71071_by, side, myItem), w, x, y, z, side, myItem);
            }
        }
        if (ID.type.isTile()) {
            final TileEntity TE = w.func_175625_s(new BlockPos(x, y, z));
            if (TE instanceof IPartHost) {
                ((IPartHost)TE).getPart(side);
                final IPart part = ((IPartHost)TE).getPart(side);
                if (ID.CorrectTileOrPart(part)) {
                    return this.updateGui(ID.ConstructContainer(player.field_71071_by, side, part), w, x, y, z, side, part);
                }
            }
            else if (ID.CorrectTileOrPart(TE)) {
                return this.updateGui(ID.ConstructContainer(player.field_71071_by, side, TE), w, x, y, z, side, TE);
            }
        }
        return new ContainerNull();
    }
    
    private Object getGuiObject(final ItemStack it, final EntityPlayer player, final World w, final int x, final int y, final int z) {
        if (!it.func_190926_b()) {
            if (it.func_77973_b() instanceof IGuiItem) {
                return ((IGuiItem)it.func_77973_b()).getGuiObject(it, w, new BlockPos(x, y, z));
            }
            final IWirelessTermHandler wh = AEApi.instance().registries().wireless().getWirelessTerminalHandler(it);
            if (wh != null) {
                return new WirelessTerminalGuiObject(wh, it, player, w, x, y, z);
            }
        }
        return null;
    }
    
    public boolean CorrectTileOrPart(final Object tE) {
        if (this.tileClass == null) {
            throw new IllegalArgumentException("This Gui Cannot use the standard Handler.");
        }
        return this.tileClass.isInstance(tE);
    }
    
    private Object updateGui(final Object newContainer, final World w, final int x, final int y, final int z, final AEPartLocation side, final Object myItem) {
        if (newContainer instanceof AEBaseContainer) {
            final AEBaseContainer bc = (AEBaseContainer)newContainer;
            bc.setOpenContext(new ContainerOpenContext(myItem));
            bc.getOpenContext().setWorld(w);
            bc.getOpenContext().setX(x);
            bc.getOpenContext().setY(y);
            bc.getOpenContext().setZ(z);
            bc.getOpenContext().setSide(side);
        }
        return newContainer;
    }
    
    public Object ConstructContainer(final InventoryPlayer inventory, final AEPartLocation side, final Object tE) {
        try {
            final Constructor[] c = this.containerClass.getConstructors();
            if (c.length == 0) {
                throw new AppEngException("Invalid Gui Class");
            }
            final Constructor target = this.findConstructor(c, inventory, tE);
            if (target == null) {
                throw new IllegalStateException("Cannot find " + this.containerClass.getName() + "( " + this.typeName(inventory) + ", " + this.typeName(tE) + " )");
            }
            return target.newInstance(inventory, tE);
        }
        catch (final Throwable t) {
            throw new IllegalStateException(t);
        }
    }
    
    private Constructor findConstructor(final Constructor[] c, final InventoryPlayer inventory, final Object tE) {
        for (final Constructor con : c) {
            final Class[] types = con.getParameterTypes();
            if (types.length == 2 && types[0].isAssignableFrom(inventory.getClass()) && types[1].isAssignableFrom(tE.getClass())) {
                return con;
            }
        }
        return null;
    }
    
    private String typeName(final Object inventory) {
        if (inventory == null) {
            return "NULL";
        }
        return inventory.getClass().getName();
    }
    
    public Object getClientGuiElement(final int ordinal, final EntityPlayer player, final World w, final int x, final int y, final int z) {
        final AEPartLocation side = AEPartLocation.fromOrdinal(ordinal & 0x7);
        final GuiBridge ID = values()[ordinal >> 4];
        final boolean stem = (ordinal >> 3 & 0x1) == 0x1;
        if (ID.type.isItem()) {
            ItemStack it = ItemStack.field_190927_a;
            if (stem) {
                it = player.field_71071_by.func_70448_g();
            }
            else if (x >= 0 && x < player.field_71071_by.field_70462_a.size()) {
                it = player.field_71071_by.func_70301_a(x);
            }
            final Object myItem = this.getGuiObject(it, player, w, x, y, z);
            if (myItem != null && ID.CorrectTileOrPart(myItem)) {
                return ID.ConstructGui(player.field_71071_by, side, myItem);
            }
        }
        if (ID.type.isTile()) {
            final TileEntity TE = w.func_175625_s(new BlockPos(x, y, z));
            if (TE instanceof IPartHost) {
                ((IPartHost)TE).getPart(side);
                final IPart part = ((IPartHost)TE).getPart(side);
                if (ID.CorrectTileOrPart(part)) {
                    return ID.ConstructGui(player.field_71071_by, side, part);
                }
            }
            else if (ID.CorrectTileOrPart(TE)) {
                return ID.ConstructGui(player.field_71071_by, side, TE);
            }
        }
        return new GuiNull(new ContainerNull());
    }
    
    public Object ConstructGui(final InventoryPlayer inventory, final AEPartLocation side, final Object tE) {
        try {
            final Constructor[] c = this.guiClass.getConstructors();
            if (c.length == 0) {
                throw new AppEngException("Invalid Gui Class");
            }
            final Constructor target = this.findConstructor(c, inventory, tE);
            if (target == null) {
                throw new IllegalStateException("Cannot find " + this.containerClass.getName() + "( " + this.typeName(inventory) + ", " + this.typeName(tE) + " )");
            }
            return target.newInstance(inventory, tE);
        }
        catch (final Throwable t) {
            throw new IllegalStateException(t);
        }
    }
    
    public boolean hasPermissions(final TileEntity te, final int x, final int y, final int z, final AEPartLocation side, final EntityPlayer player) {
        final World w = player.func_130014_f_();
        final BlockPos pos = new BlockPos(x, y, z);
        if (Platform.hasPermissions((te != null) ? new DimensionalCoord(te) : new DimensionalCoord(player.field_70170_p, pos), player)) {
            if (this.type.isItem()) {
                final ItemStack it = player.field_71071_by.func_70448_g();
                if (!it.func_190926_b() && it.func_77973_b() instanceof IGuiItem) {
                    final Object myItem = ((IGuiItem)it.func_77973_b()).getGuiObject(it, w, pos);
                    if (this.CorrectTileOrPart(myItem)) {
                        return true;
                    }
                }
            }
            if (this.type.isTile()) {
                final TileEntity TE = w.func_175625_s(pos);
                if (TE instanceof IPartHost) {
                    ((IPartHost)TE).getPart(side);
                    final IPart part = ((IPartHost)TE).getPart(side);
                    if (this.CorrectTileOrPart(part)) {
                        return this.securityCheck(part, player);
                    }
                }
                else if (this.CorrectTileOrPart(TE)) {
                    return this.securityCheck(TE, player);
                }
            }
        }
        return false;
    }
    
    private boolean securityCheck(final Object te, final EntityPlayer player) {
        if (te instanceof IActionHost && this.requiredPermission != null) {
            final IGridNode gn = ((IActionHost)te).getActionableNode();
            if (gn != null) {
                final IGrid g = gn.getGrid();
                if (g != null) {
                    final boolean requirePower = false;
                    final ISecurityGrid sg = g.getCache(ISecurityGrid.class);
                    if (sg.hasPermission(player, this.requiredPermission)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }
    
    public GuiHostType getType() {
        return this.type;
    }
}
