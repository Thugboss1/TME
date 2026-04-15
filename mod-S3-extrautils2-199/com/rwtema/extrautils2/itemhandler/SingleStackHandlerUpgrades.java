// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.utils.Lang;
import java.util.List;
import com.rwtema.extrautils2.items.ItemIngredients;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.gui.backend.ITransferPriority;
import javax.annotation.Nonnull;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.transfernodes.IUpgradeProvider;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import com.rwtema.extrautils2.transfernodes.Upgrade;
import java.util.EnumSet;

public class SingleStackHandlerUpgrades extends SingleStackHandler
{
    EnumSet<Upgrade> allowedTypes;
    
    public SingleStackHandlerUpgrades(final EnumSet<Upgrade> allowedTypes) {
        this.allowedTypes = allowedTypes;
    }
    
    public WidgetSlotItemHandler getSpeedUpgradeSlot(final int x, final int y) {
        return new SlotItemHandlerSpeed(x, y);
    }
    
    public int getLevel(final Upgrade upgrade) {
        final ItemStack stack = this.getStack();
        if (StackHelper.isNull(stack)) {
            return 0;
        }
        final Item item = stack.func_77973_b();
        if (!(item instanceof IUpgradeProvider)) {
            return 0;
        }
        final Upgrade stackUpgrade = ((IUpgradeProvider)item).getUpgrade(stack);
        if (stackUpgrade != upgrade) {
            return 0;
        }
        return Math.min(StackHelper.getStacksize(stack), upgrade.maxLevel);
    }
    
    @Override
    protected int getStackLimit(@Nonnull final ItemStack stack) {
        if (!(stack.func_77973_b() instanceof IUpgradeProvider)) {
            return 0;
        }
        final Upgrade upgrade = ((IUpgradeProvider)stack.func_77973_b()).getUpgrade(stack);
        if (upgrade == null || !this.allowedTypes.contains(upgrade)) {
            return 0;
        }
        return upgrade.maxLevel;
    }
    
    private class SlotItemHandlerSpeed extends WidgetSlotItemHandler implements ITransferPriority
    {
        public SlotItemHandlerSpeed(final int x, final int y) {
            super((IItemHandler)SingleStackHandlerUpgrades.this, 0, x, y);
        }
        
        @Override
        public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
            super.renderBackground(manager, gui, guiLeft, guiTop);
            if (!this.func_75216_d()) {
                final ItemStack stack = ItemIngredients.Type.UPGRADE_SPEED_SKELETON.newStack();
                gui.renderStack(stack, guiLeft + this.getX() + 1, guiTop + this.getY() + 1, "");
            }
        }
        
        @Override
        public List<String> getToolTip() {
            if (SingleStackHandlerUpgrades.this.isEmpty()) {
                return (List<String>)ImmutableList.of((Object)Lang.translate("Speed Upgrades"));
            }
            return null;
        }
        
        @Override
        public int getTransferPriority() {
            return 1;
        }
    }
}
