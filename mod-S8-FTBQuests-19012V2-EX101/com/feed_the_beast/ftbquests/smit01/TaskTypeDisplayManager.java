// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.smit01;

import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.gui.ContextMenu;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.gui.ContextMenuItem;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftbquests.gui.tree.GuiQuestTree;
import java.util.List;
import java.util.Iterator;
import java.util.function.Predicate;
import com.feed_the_beast.ftbquests.quest.task.TaskType;
import java.io.File;
import net.minecraftforge.fml.common.Loader;
import java.util.ArrayList;

public class TaskTypeDisplayManager
{
    private static ArrayList<String> displayTypes;
    private static ArrayList<String> disableDisplayTypes;
    
    public static void init() {
        ConfigHandler.load(new File(Loader.instance().getConfigDir(), "ftbquests/ftbQuestTaskDisplay.cfg"));
        for (final TaskType taskType : TaskType.getRegistry()) {
            TaskTypeDisplayManager.displayTypes.add(taskType.getRegistryName().toString());
        }
        final List<String> disableType = ConfigHandler.getDisableType();
        TaskTypeDisplayManager.displayTypes.removeIf(disableType::contains);
    }
    
    public static void onClicked(final TaskType type) {
        if (!disableDisplayType(type)) {
            enableDisplayType(type);
        }
        ConfigHandler.reloadDisplayTypes();
    }
    
    public static boolean disableDisplayType(final TaskType type) {
        final String registryName = type.getRegistryName().toString();
        if (TaskTypeDisplayManager.displayTypes.remove(registryName)) {
            TaskTypeDisplayManager.disableDisplayTypes.add(registryName);
            return true;
        }
        return false;
    }
    
    public static void enableDisplayType(final TaskType type) {
        final String registryName = type.getRegistryName().toString();
        TaskTypeDisplayManager.displayTypes.add(registryName);
        TaskTypeDisplayManager.disableDisplayTypes.remove(registryName);
    }
    
    public static boolean isActive(final TaskType type) {
        return TaskTypeDisplayManager.displayTypes.contains(type.getRegistryName().toString());
    }
    
    public static void openContextMenu(final GuiQuestTree treeGui) {
        GuiHelper.playClickSound();
        if (treeGui.contextMenu != null) {
            treeGui.closeContextMenu();
        }
        final List<ContextMenuItem> contextMenu = new ArrayList<ContextMenuItem>();
        for (final TaskType type : TaskType.getRegistry()) {
            contextMenu.add(new ContextMenuItem(type.getDisplayName(), type.getIcon(), () -> {
                GuiHelper.playClickSound();
                onClicked(type);
                return;
            }) {
                public void onClicked(final Panel panel, final MouseButton button) {
                    this.callback.run();
                }
                
                public Widget createWidget(final ContextMenu panel) {
                    return (Widget)new ContextMenu.CButton(panel, this) {
                        public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
                            super.draw(theme, x, y, w, h);
                            if (!TaskTypeDisplayManager.isActive(type)) {
                                ThemeProperties.DELETE_ICON.get().draw(x, y + 2, 4, 4);
                            }
                        }
                    };
                }
            });
        }
        treeGui.customOpenContextMenu(contextMenu);
    }
    
    public static List<String> getDisplayTypes() {
        return TaskTypeDisplayManager.displayTypes;
    }
    
    public static ArrayList<String> getDisableDisplayTypes() {
        return TaskTypeDisplayManager.disableDisplayTypes;
    }
    
    static {
        TaskTypeDisplayManager.displayTypes = new ArrayList<String>();
        TaskTypeDisplayManager.disableDisplayTypes = new ArrayList<String>();
    }
}
