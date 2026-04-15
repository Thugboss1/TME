// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.storage;

import binnie.core.gui.controls.ControlCheckbox;
import binnie.core.api.gui.IBorder;
import binnie.core.gui.geometry.Border;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.gui.CraftGUI;
import binnie.core.gui.renderer.RenderUtil;
import java.util.Iterator;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import binnie.core.gui.minecraft.control.ControlSlot;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import java.util.LinkedHashMap;
import java.util.Collection;
import java.util.Map;
import java.util.LinkedList;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import java.util.HashMap;
import binnie.core.gui.controls.scroll.ControlScrollableContent;
import binnie.core.gui.events.EventTextEdit;
import binnie.core.gui.controls.ControlTextEdit;
import binnie.core.gui.minecraft.control.ControlPlayerInventory;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.core.Control;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.minecraft.Dialog;

@SideOnly(Side.CLIENT)
public class SearchDialog extends Dialog
{
    private final Control slotGrid;
    private final WindowCompartment windowCompartment;
    private String textSearch;
    private boolean sortByName;
    private boolean includeItems;
    private boolean includeBlocks;
    
    public SearchDialog(final WindowCompartment windowCompartment) {
        super(windowCompartment, 252, 192);
        this.textSearch = "";
        this.windowCompartment = windowCompartment;
        final ControlScrollableContent<IWidget> scroll = new SearchScrollContent(this);
        scroll.setScrollableContent(this.slotGrid = new Control(scroll, 1, 1, 108, 18));
        new ControlPlayerInventory(this, true);
        new ControlTextEdit(this, 16, 16, 100, 14).addEventHandler(EventTextEdit.class, event -> {
            this.textSearch = event.getValue();
            this.updateSearch();
            return;
        });
        this.includeItems = true;
        this.includeBlocks = true;
        new SortAlphabeticalCheckbox(this);
        new IncludeItemsCheckbox(this);
        new IncludeBlocksCheckbox(this);
        this.updateSearch();
    }
    
    private void updateSearch() {
        Map<Integer, String> slotIds = new HashMap<Integer, String>();
        final IInventory inv = this.windowCompartment.getInventory();
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                final String name = stack.func_82833_r().toLowerCase();
                if ((this.textSearch == null || name.contains(this.textSearch)) && (this.includeBlocks || Block.func_149634_a(stack.func_77973_b()) == Blocks.field_150350_a) && (this.includeItems || Block.func_149634_a(stack.func_77973_b()) != Blocks.field_150350_a)) {
                    slotIds.put(i, name);
                }
            }
        }
        if (this.sortByName) {
            final List<Map.Entry<Integer, String>> list = new LinkedList<Map.Entry<Integer, String>>(slotIds.entrySet());
            list.sort((o1, o2) -> -o2.getValue().compareTo((String)o1.getValue()));
            final Map<Integer, String> result = new LinkedHashMap<Integer, String>();
            for (final Map.Entry<Integer, String> entry : list) {
                result.put(entry.getKey(), entry.getValue());
            }
            slotIds = result;
        }
        int y = 0;
        int x = 0;
        final int width = 108;
        final int height = 2 + 18 * (1 + (slotIds.size() - 1) / 6);
        this.slotGrid.deleteAllChildren();
        this.slotGrid.setSize(new Point(108, height));
        for (final int k : slotIds.keySet()) {
            new ControlSlot.Builder(this.slotGrid, x, y).assign(k);
            x += 18;
            if (x >= 108) {
                x = 0;
                y += 18;
            }
        }
        while (y < 108 || x != 0) {
            new ControlSlot.Builder(this.slotGrid, x, y);
            x += 18;
            if (x >= 108) {
                x = 0;
                y += 18;
            }
        }
    }
    
    private static class SearchScrollContent extends ControlScrollableContent<IWidget>
    {
        private final SearchDialog searchDialog;
        
        public SearchScrollContent(final SearchDialog searchDialog) {
            super(searchDialog, 124, 16, 116, 92, 6);
            this.searchDialog = searchDialog;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void onRenderBackground(final int guiWidth, final int guiHeight) {
            RenderUtil.setColour(11184810);
            CraftGUI.RENDER.texture(CraftGUITexture.OUTLINE, this.getArea().inset(new Border(0, 6, 0, 0)));
        }
    }
    
    private static class SortAlphabeticalCheckbox extends ControlCheckbox
    {
        private final SearchDialog searchDialog;
        
        public SortAlphabeticalCheckbox(final SearchDialog searchDialog) {
            super(searchDialog, 16, 40, 100, "Sort A-Z", searchDialog.sortByName);
            this.searchDialog = searchDialog;
        }
        
        @Override
        protected void onValueChanged(final boolean value) {
            this.searchDialog.sortByName = value;
            this.searchDialog.updateSearch();
        }
    }
    
    private static class IncludeItemsCheckbox extends ControlCheckbox
    {
        private final SearchDialog searchDialog;
        
        public IncludeItemsCheckbox(final SearchDialog searchDialog) {
            super(searchDialog, 16, 64, 100, "Include Items", searchDialog.includeItems);
            this.searchDialog = searchDialog;
        }
        
        @Override
        protected void onValueChanged(final boolean value) {
            this.searchDialog.includeItems = value;
            this.searchDialog.updateSearch();
        }
    }
    
    private static class IncludeBlocksCheckbox extends ControlCheckbox
    {
        private final SearchDialog searchDialog;
        
        public IncludeBlocksCheckbox(final SearchDialog searchDialog) {
            super(searchDialog, 16, 88, 100, "Include Blocks", searchDialog.includeBlocks);
            this.searchDialog = searchDialog;
        }
        
        @Override
        protected void onValueChanged(final boolean value) {
            this.searchDialog.includeBlocks = value;
            this.searchDialog.updateSearch();
        }
    }
}
