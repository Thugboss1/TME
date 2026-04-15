// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.ItemStackHelper;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import com.rwtema.extrautils2.compatibility.StackHelper;
import org.apache.commons.lang3.Validate;
import java.util.List;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.utils.datastructures.ArrayAccess;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryCrafting;

public class XUCrafter extends InventoryCrafting
{
    public static final Container DUMMY_CONTAINER;
    private final ArrayAccess<ItemStack> array10List11;
    
    public XUCrafter() {
        this(3, 3);
    }
    
    public XUCrafter(final int width, final int height) {
        super(XUCrafter.DUMMY_CONTAINER, width, height);
        this.array10List11 = CompatHelper.getArray10List11((List<ItemStack>)this.field_70466_a);
    }
    
    public void loadStacks(final ItemStack[] stacks) {
        Validate.isTrue(stacks.length == this.array10List11.length());
        for (int i = 0; i < this.array10List11.length(); ++i) {
            this.array10List11.set(i, (stacks[i] == null) ? StackHelper.empty() : stacks[i]);
        }
    }
    
    public void loadStacks(final List<ItemStack> stacks) {
        final ArrayAccess<ItemStack> arrayAccess = this.array10List11;
        Validate.isTrue(stacks.size() == arrayAccess.length());
        for (int i = 0; i < arrayAccess.length(); ++i) {
            final ItemStack stack = stacks.get(i);
            arrayAccess.set(i, (stack == null) ? StackHelper.empty() : stack);
        }
    }
    
    public void func_70299_a(final int index, @ItemStackNonNull final ItemStack stack) {
        this.array10List11.set(index, stack);
    }
    
    @ItemStackNonNull
    public ItemStack func_70298_a(final int index, final int count) {
        return ItemStackHelper.func_188382_a((List)this.field_70466_a, index, count);
    }
    
    public void func_174888_l() {
        final ArrayAccess<ItemStack> stacks = this.array10List11;
        for (int i = 0; i < stacks.length(); ++i) {
            stacks.set(i, StackHelper.empty());
        }
    }
    
    public void loadStacks(final IItemHandler recipeSlots) {
        for (int i = 0; i < recipeSlots.getSlots(); ++i) {
            this.array10List11.set(i, recipeSlots.getStackInSlot(i));
        }
    }
    
    public void loadStacks(final XUCrafter crafter) {
        this.loadStacks((List<ItemStack>)crafter.field_70466_a);
    }
    
    static {
        DUMMY_CONTAINER = new Container() {
            public boolean func_75145_c(@Nonnull final EntityPlayer playerIn) {
                return false;
            }
        };
    }
}
