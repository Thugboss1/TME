// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.tileentities;

import net.minecraft.block.Block;
import com.zuxelus.energycontrol.blocks.HoloPanelExtender;
import com.zuxelus.energycontrol.blocks.InfoPanelExtender;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import java.util.ArrayList;
import net.minecraft.world.World;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScreenManager
{
    private final Map<Integer, List<Screen>> screens;
    private final Map<Integer, List<TileEntityInfoPanel>> unusedPanels;
    
    public ScreenManager() {
        this.screens = new HashMap<Integer, List<Screen>>();
        this.unusedPanels = new HashMap<Integer, List<TileEntityInfoPanel>>();
    }
    
    private int getWorldKey(final World world) {
        if (world == null) {
            return -10;
        }
        if (world.field_73011_w == null) {
            return -10;
        }
        return world.field_73011_w.getDimension();
    }
    
    private void checkWorldLists(final Integer key) {
        if (!this.screens.containsKey(key)) {
            this.screens.put(key, new ArrayList<Screen>());
        }
        if (!this.unusedPanels.containsKey(key)) {
            this.unusedPanels.put(key, new ArrayList<TileEntityInfoPanel>());
        }
    }
    
    public void clearWorld(final World world) {
        final Integer key = this.getWorldKey(world);
        if (this.screens.containsKey(key)) {
            this.screens.get(key).clear();
        }
        if (this.unusedPanels.containsKey(key)) {
            this.unusedPanels.get(key).clear();
        }
    }
    
    public void registerInfoPanel(final TileEntityInfoPanel panel) {
        final World world = panel.func_145831_w();
        if (world.field_72995_K) {
            return;
        }
        this.checkWorldLists(this.getWorldKey(world));
        for (final Screen screen : this.screens.get(this.getWorldKey(world))) {
            if (screen.isBlockPartOf(panel)) {
                this.destroyScreen(screen, world);
                break;
            }
        }
        final Screen screen2 = this.buildFromPanel(panel);
        this.screens.get(this.getWorldKey(world)).add(screen2);
    }
    
    private void destroyScreen(final Screen screen, final World world) {
        this.screens.get(this.getWorldKey(world)).remove(screen);
        screen.destroy(true, world);
    }
    
    private Screen buildFromPanel(final TileEntityInfoPanel panel) {
        final Screen screen = new Screen(panel);
        final EnumFacing facing = panel.getFacing();
        final int dx = (facing == EnumFacing.WEST || facing == EnumFacing.EAST) ? 0 : -1;
        final int dy = (facing == EnumFacing.DOWN || facing == EnumFacing.UP) ? 0 : -1;
        final int dz = (facing == EnumFacing.NORTH || facing == EnumFacing.SOUTH) ? 0 : -1;
        final boolean advanced = panel instanceof TileEntityAdvancedInfoPanel;
        final boolean holo = panel instanceof TileEntityHoloPanel;
        this.updateScreenBound(screen, dx, 0, 0, panel.func_145831_w(), advanced, holo);
        this.updateScreenBound(screen, -dx, 0, 0, panel.func_145831_w(), advanced, holo);
        this.updateScreenBound(screen, 0, dy, 0, panel.func_145831_w(), advanced, holo);
        this.updateScreenBound(screen, 0, -dy, 0, panel.func_145831_w(), advanced, holo);
        this.updateScreenBound(screen, 0, 0, dz, panel.func_145831_w(), advanced, holo);
        this.updateScreenBound(screen, 0, 0, -dz, panel.func_145831_w(), advanced, holo);
        screen.init(false, panel.func_145831_w());
        panel.updateData();
        return screen;
    }
    
    private void updateScreenBound(final Screen screen, final int dx, final int dy, final int dz, final World world, final boolean advanced, final boolean holo) {
        if (dx == 0 && dy == 0 && dz == 0) {
            return;
        }
        final boolean isMin = dx + dy + dz < 0;
        final int dir = isMin ? 1 : -1;
        for (int steps = 0; steps < 20; ++steps) {
            int x;
            int y;
            int z;
            if (isMin) {
                x = screen.minX + dx;
                y = screen.minY + dy;
                z = screen.minZ + dz;
            }
            else {
                x = screen.maxX + dx;
                y = screen.maxY + dy;
                z = screen.maxZ + dz;
            }
            final int rx = (dx != 0) ? 0 : (screen.maxX - screen.minX);
            final int ry = (dy != 0) ? 0 : (screen.maxY - screen.minY);
            final int rz = (dz != 0) ? 0 : (screen.maxZ - screen.minZ);
            boolean allOk = true;
            for (int interX = 0; interX <= rx && allOk; ++interX) {
                for (int interY = 0; interY <= ry && allOk; ++interY) {
                    TileEntityInfoPanel core;
                    for (int interZ = 0; interZ <= rz && allOk; allOk = (core != null && this.isValidExtender(world, new BlockPos(x + dir * interX, y + dir * interY, z + dir * interZ), core.getFacing(), advanced, holo)), ++interZ) {
                        core = screen.getCore((IBlockAccess)world);
                    }
                }
            }
            if (!allOk) {
                break;
            }
            if (isMin) {
                screen.minX += dx;
                screen.minY += dy;
                screen.minZ += dz;
            }
            else {
                screen.maxX += dx;
                screen.maxY += dy;
                screen.maxZ += dz;
            }
        }
    }
    
    private boolean isValidExtender(final World world, final BlockPos pos, final EnumFacing facing, final boolean advanced, final boolean holo) {
        final Block block = world.func_180495_p(pos).func_177230_c();
        if (!(block instanceof InfoPanelExtender) && !(block instanceof HoloPanelExtender)) {
            return false;
        }
        final TileEntity te = world.func_175625_s(pos);
        return !te.func_145837_r() && te instanceof TileEntityInfoPanelExtender && !(advanced ^ te instanceof TileEntityAdvancedInfoPanelExtender) && !(holo ^ te instanceof TileEntityHoloPanelExtender) && ((TileEntityInfoPanelExtender)te).getFacing() == facing && ((IScreenPart)te).getScreen() == null;
    }
    
    public Screen loadScreen(final TileEntityInfoPanel panel) {
        if (panel.screenData == null) {
            return null;
        }
        final Screen screen = new Screen(panel, panel.screenData);
        if (!panel.func_145831_w().field_72995_K) {
            final Integer key = this.getWorldKey(panel.func_145831_w());
            this.checkWorldLists(key);
            if (!this.screens.get(key).contains(screen)) {
                this.screens.get(key).add(screen);
            }
        }
        return screen;
    }
    
    public void registerInfoPanelExtender(final TileEntityInfoPanelExtender extender) {
        if (extender.func_145831_w().field_72995_K) {
            return;
        }
        if (!this.screens.containsKey(this.getWorldKey(extender.func_145831_w()))) {
            this.screens.put(this.getWorldKey(extender.func_145831_w()), new ArrayList<Screen>());
        }
        if (!this.unusedPanels.containsKey(this.getWorldKey(extender.func_145831_w()))) {
            this.unusedPanels.put(this.getWorldKey(extender.func_145831_w()), new ArrayList<TileEntityInfoPanel>());
        }
        final List<TileEntityInfoPanel> rebuildPanels = new ArrayList<TileEntityInfoPanel>();
        final List<Screen> screensToDestroy = new ArrayList<Screen>();
        for (final Screen screen : this.screens.get(this.getWorldKey(extender.func_145831_w()))) {
            final TileEntityInfoPanel core = screen.getCore((IBlockAccess)extender.func_145831_w());
            if (screen.isBlockNearby(extender) && core != null && extender.getFacing() == core.getFacing()) {
                rebuildPanels.add(core);
                screensToDestroy.add(screen);
            }
            else {
                if (screen.isBlockPartOf(extender)) {
                    return;
                }
                continue;
            }
        }
        for (final Screen screen : screensToDestroy) {
            this.destroyScreen(screen, extender.func_145831_w());
        }
        final BlockPos pos = extender.func_174877_v();
        for (final TileEntityInfoPanel panel : this.unusedPanels.get(this.getWorldKey(extender.func_145831_w()))) {
            final BlockPos posPanel = panel.func_174877_v();
            if (((posPanel.func_177958_n() == pos.func_177958_n() && posPanel.func_177956_o() == pos.func_177956_o() && (posPanel.func_177952_p() == pos.func_177952_p() + 1 || posPanel.func_177952_p() == pos.func_177952_p() - 1)) || (posPanel.func_177958_n() == pos.func_177958_n() && (posPanel.func_177956_o() == pos.func_177956_o() + 1 || posPanel.func_177956_o() == pos.func_177956_o() - 1) && posPanel.func_177952_p() == pos.func_177952_p()) || ((posPanel.func_177958_n() == pos.func_177958_n() + 1 || posPanel.func_177958_n() == pos.func_177958_n() - 1) && posPanel.func_177956_o() == pos.func_177956_o() && posPanel.func_177952_p() == pos.func_177952_p())) && extender.getFacing() == panel.getFacing()) {
                rebuildPanels.add(panel);
            }
        }
        for (final TileEntityInfoPanel panel : rebuildPanels) {
            final Screen screen2 = this.buildFromPanel(panel);
            this.screens.get(this.getWorldKey(extender.func_145831_w())).add(screen2);
            this.unusedPanels.get(this.getWorldKey(extender.func_145831_w())).remove(panel);
        }
    }
    
    public void unregisterScreenPart(final TileEntity part) {
        if (part.func_145831_w().field_72995_K) {
            return;
        }
        if (!this.screens.containsKey(this.getWorldKey(part.func_145831_w()))) {
            return;
        }
        if (!this.unusedPanels.containsKey(this.getWorldKey(part.func_145831_w()))) {
            return;
        }
        if (!(part instanceof IScreenPart)) {
            return;
        }
        final IScreenPart screenPart = (IScreenPart)part;
        final Screen screen = screenPart.getScreen();
        if (screen == null) {
            if (part instanceof TileEntityInfoPanel) {
                this.unusedPanels.get(this.getWorldKey(part.func_145831_w())).remove(part);
            }
            return;
        }
        final TileEntityInfoPanel core = screen.getCore((IBlockAccess)part.func_145831_w());
        this.destroyScreen(screen, part.func_145831_w());
        final boolean isCoreDestroyed = part instanceof TileEntityInfoPanel;
        if (!isCoreDestroyed && core != null && !core.func_145837_r()) {
            final Screen newScreen = this.buildFromPanel(core);
            this.screens.get(this.getWorldKey(core.func_145831_w())).add(newScreen);
        }
    }
}
