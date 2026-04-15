// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import javax.annotation.Nonnull;
import com.rwtema.extrautils2.compatibility.CraftingHelper112;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.inventory.Slot;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.SlotCrafting;
import com.google.common.collect.ImmutableList;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraft.inventory.InventoryCraftResult;
import net.minecraft.inventory.InventoryCrafting;

public class WidgetCraftingMatrix
{
    public InventoryCrafting crafter;
    public InventoryCraftResult craftResult;
    public WidgetSlot[][] slots;
    public WidgetSlotCrafting slotCrafting;
    public List<IWidget> widgets;
    
    public WidgetCraftingMatrix(final EntityPlayer player, final int grid_x, final int grid_y, final int grid_w, final int grid_h) {
        this(player, grid_x, grid_y, grid_w, grid_h, grid_x + grid_w * 18 + 22 + 8, grid_y + (grid_h - 1) * 18 / 2, grid_x + grid_w * 18 + 4, grid_y + (grid_h - 1) * 18 / 2);
    }
    
    public WidgetCraftingMatrix(final EntityPlayer player, final int grid_x, final int grid_y, final int grid_w, final int grid_h, final int result_x, final int result_y, final int arrow_x, final int arrow_y) {
        this.slots = new WidgetSlot[grid_w][grid_h];
        final ImmutableList.Builder<IWidget> builder = (ImmutableList.Builder<IWidget>)ImmutableList.builder();
        this.craftResult = new InventoryCraftResult();
        this.crafter = new XUInventoryCrafting(this, player, 3, 3);
        for (int j = 0; j < grid_h; ++j) {
            for (int i = 0; i < grid_w; ++i) {
                builder.add((Object)(this.slots[i][j] = new WidgetSlotIngredients(i, j, grid_x, grid_y, this.crafter)));
            }
        }
        builder.add((Object)(this.slotCrafting = new WidgetSlotCrafting(player, this.crafter, this.craftResult, result_x, result_y)));
        builder.add((Object)new WidgetProgressArrowBase(arrow_x, arrow_y));
        this.widgets = (List<IWidget>)builder.build();
    }
    
    public static class WidgetSlotCrafting extends SlotCrafting implements IWidget
    {
        private final int x;
        private final int y;
        
        public WidgetSlotCrafting(final EntityPlayer player, final InventoryCrafting craftingInventory, final InventoryCraftResult inventoryIn, final int x, final int y) {
            super(player, craftingInventory, (IInventory)inventoryIn, 0, x + 1, y + 1);
            this.x = x;
            this.y = y;
        }
        
        public int getX() {
            return this.x;
        }
        
        public int getY() {
            return this.y;
        }
        
        public int getW() {
            return 18;
        }
        
        public int getH() {
            return 18;
        }
        
        @SideOnly(Side.CLIENT)
        public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
            gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY(), 0, 0, 18, 18);
        }
        
        public List<String> getToolTip() {
            return null;
        }
        
        public void addToContainer(final DynamicContainer container) {
            container.addSlot((Slot)this);
        }
    }
    
    public static class WidgetSlotIngredients extends WidgetSlot
    {
        public final int index;
        public InventoryCrafting crafter;
        
        public WidgetSlotIngredients(final int i, final int j, final int grid_x, final int grid_y, final InventoryCrafting crafter) {
            super((IInventory)crafter, i + j * 3, grid_x + i * 18, grid_y + j * 18);
            this.crafter = crafter;
            this.index = i + j * 3;
        }
        
        public void onContainerClosed(final DynamicContainer container, final EntityPlayer playerIn) {
            if (!playerIn.field_70170_p.field_72995_K) {
                final ItemStack itemStack = this.crafter.func_70304_b(this.getSlotIndex());
                if (StackHelper.isNonNull(itemStack)) {
                    playerIn.func_71019_a(itemStack, false);
                }
            }
        }
        
        @Override
        public void addToContainer(final DynamicContainer container) {
            super.addToContainer(container);
        }
    }
    
    public static class XUInventoryCrafting extends InventoryCrafting
    {
        public EntityPlayer player;
        
        public XUInventoryCrafting(final WidgetCraftingMatrix widgetCraftingMatrix, final EntityPlayer player, final int width, final int height) {
            super((Container)new Container() {
                public void func_75130_a(final IInventory inventoryIn) {
                    widgetCraftingMatrix.craftResult.func_70299_a(0, CraftingHelper112.getMatchingResult(widgetCraftingMatrix, player));
                }
                
                public boolean func_75145_c(@Nonnull final EntityPlayer playerIn) {
                    return false;
                }
            }, width, height);
            this.player = player;
        }
    }
}
