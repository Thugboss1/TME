// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import mekanism.common.util.ItemDataUtils;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import mekanism.common.util.InventoryUtils;
import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.NonNullList;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;

public class ItemCraftingFormula extends ItemMekanism
{
    public static ModelResourceLocation MODEL;
    public static ModelResourceLocation INVALID_MODEL;
    public static ModelResourceLocation ENCODED_MODEL;
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack itemstack, final World world, final List<String> list, final ITooltipFlag flag) {
        final NonNullList<ItemStack> inv = this.getInventory(itemstack);
        if (inv != null) {
            this.addIngredientDetails(inv, list);
        }
    }
    
    private void addIngredientDetails(final NonNullList<ItemStack> inv, final List<String> list) {
        final List<ItemStack> stacks = new ArrayList<ItemStack>();
        for (final ItemStack stack : inv) {
            if (!stack.func_190926_b()) {
                boolean found = false;
                for (final ItemStack iterStack : stacks) {
                    if (InventoryUtils.canStack(stack, iterStack)) {
                        iterStack.func_190917_f(stack.func_190916_E());
                        found = true;
                    }
                }
                if (found) {
                    continue;
                }
                stacks.add(stack);
            }
        }
        list.add(EnumColor.GREY + LangUtils.localize("tooltip.ingredients") + ":");
        for (final ItemStack stack : stacks) {
            list.add(EnumColor.GREY + " - " + stack.func_82833_r() + " (" + stack.func_190916_E() + ")");
        }
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            if (!world.field_72995_K) {
                this.setInventory(stack, null);
                this.setInvalid(stack, false);
                ((EntityPlayerMP)player).func_71120_a(player.field_71070_bA);
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public int getItemStackLimit(final ItemStack stack) {
        return (this.getInventory(stack) != null) ? 1 : 64;
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack stack) {
        if (this.getInventory(stack) == null) {
            return super.func_77653_i(stack);
        }
        return super.func_77653_i(stack) + " " + (this.isInvalid(stack) ? (EnumColor.DARK_RED + "(" + LangUtils.localize("tooltip.invalid")) : (EnumColor.DARK_GREEN + "(" + LangUtils.localize("tooltip.encoded"))) + ")";
    }
    
    public boolean isInvalid(final ItemStack stack) {
        return ItemDataUtils.getBoolean(stack, "invalid");
    }
    
    public void setInvalid(final ItemStack stack, final boolean invalid) {
        ItemDataUtils.setBoolean(stack, "invalid", invalid);
    }
    
    public NonNullList<ItemStack> getInventory(final ItemStack stack) {
        if (!ItemDataUtils.hasData(stack, "Items")) {
            return null;
        }
        final NBTTagList tagList = ItemDataUtils.getList(stack, "Items");
        final NonNullList<ItemStack> inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(9, (Object)ItemStack.field_190927_a);
        for (int tagCount = 0; tagCount < tagList.func_74745_c(); ++tagCount) {
            final NBTTagCompound tagCompound = tagList.func_150305_b(tagCount);
            final byte slotID = tagCompound.func_74771_c("Slot");
            if (slotID >= 0 && slotID < 9) {
                inventory.set((int)slotID, (Object)new ItemStack(tagCompound));
            }
        }
        return inventory;
    }
    
    public void setInventory(final ItemStack stack, final NonNullList<ItemStack> inv) {
        if (inv == null) {
            ItemDataUtils.removeData(stack, "Items");
            return;
        }
        final NBTTagList tagList = new NBTTagList();
        for (int slotCount = 0; slotCount < 9; ++slotCount) {
            if (!((ItemStack)inv.get(slotCount)).func_190926_b()) {
                final NBTTagCompound tagCompound = new NBTTagCompound();
                tagCompound.func_74774_a("Slot", (byte)slotCount);
                ((ItemStack)inv.get(slotCount)).func_77955_b(tagCompound);
                tagList.func_74742_a((NBTBase)tagCompound);
            }
        }
        ItemDataUtils.setList(stack, "Items", tagList);
    }
    
    static {
        ItemCraftingFormula.MODEL = new ModelResourceLocation(new ResourceLocation("mekanism", "CraftingFormula"), "inventory");
        ItemCraftingFormula.INVALID_MODEL = new ModelResourceLocation(new ResourceLocation("mekanism", "CraftingFormulaInvalid"), "inventory");
        ItemCraftingFormula.ENCODED_MODEL = new ModelResourceLocation(new ResourceLocation("mekanism", "CraftingFormulaEncoded"), "inventory");
    }
}
