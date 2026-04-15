// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import thaumcraft.common.items.resources.ItemCrystalEssence;
import thaumcraft.api.items.ItemsTC;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraft.util.EnumActionResult;
import com.zeitheron.hammercore.internal.GuiManager;
import com.zeitheron.hammercore.utils.WorldLocation;
import com.zeitheron.thaumicadditions.init.GuisTAR;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import com.zeitheron.thaumicadditions.api.items.IAspectChargableItem;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.item.Item;

@Mod.EventBusSubscriber
public class ItemCrystalBag extends Item
{
    public ItemCrystalBag() {
        this.func_77655_b("crystal_bag");
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final AspectList list = IAspectChargableItem.AspectChargableItemHelper.getAspects(stack);
        int i = 0;
        for (final Aspect a : list.getAspectsSortedByAmount()) {
            if (i >= 6) {
                tooltip.add("..." + (list.aspects.size() - 6) + " More!");
                break;
            }
            tooltip.add(" - " + a.getName() + " x" + String.format("%,d", list.getAmount(a)));
            ++i;
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        GuiManager.openGuiCallback(GuisTAR.CRYSTAL_BAG, playerIn, new WorldLocation(worldIn, playerIn.func_180425_c()));
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)playerIn.func_184586_b(handIn));
    }
    
    @SubscribeEvent
    public static void tryPickupItem(final EntityItemPickupEvent e) {
        final EntityPlayer picker = e.getEntityPlayer();
        final EntityItem picked = e.getItem();
        ItemStack stack;
        if (picker != null && picked != null && !(stack = picked.func_92059_d()).func_190926_b() && stack.func_77973_b() == ItemsTC.crystalEssence) {
            stack = stack.func_77946_l();
            final ItemCrystalEssence ce = (ItemCrystalEssence)ItemsTC.crystalEssence;
            final AspectList aspects = ce.getAspects(stack);
            if (aspects != null && aspects.visSize() > 0) {
                for (int i = 0; i < 9; ++i) {
                    final ItemStack bagStack = (ItemStack)picker.field_71071_by.field_70462_a.get(i);
                    if (!bagStack.func_190926_b() && bagStack.func_77973_b() instanceof ItemCrystalBag) {
                        final AspectList list = IAspectChargableItem.AspectChargableItemHelper.getAspects(bagStack);
                        int amt = 0;
                        while (!stack.func_190926_b()) {
                            final Aspect[] aspectsSortedByAmount = aspects.getAspectsSortedByAmount();
                            final int length = aspectsSortedByAmount.length;
                            final int n = 0;
                            if (n < length) {
                                final Aspect a = aspectsSortedByAmount[n];
                                if (32768 - list.getAmount(a) <= 0) {
                                    break;
                                }
                                list.add(a, 1);
                                stack.func_190918_g(1);
                                ++amt;
                                IAspectChargableItem.AspectChargableItemHelper.setAspects(bagStack, list);
                            }
                        }
                        e.setCanceled(true);
                        picker.func_71001_a((Entity)picked, amt);
                        picked.func_92058_a(stack);
                        return;
                    }
                }
            }
        }
    }
}
