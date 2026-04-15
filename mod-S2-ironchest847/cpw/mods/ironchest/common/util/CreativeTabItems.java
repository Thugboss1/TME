// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.util;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import cpw.mods.ironchest.common.blocks.shulker.IronShulkerBoxType;
import cpw.mods.ironchest.common.lib.BlockLists;
import net.minecraft.block.Block;
import cpw.mods.ironchest.common.core.IronChestBlocks;
import cpw.mods.ironchest.common.blocks.chest.IronChestType;
import cpw.mods.ironchest.common.items.ShulkerBoxChangerType;
import cpw.mods.ironchest.common.config.Config;
import net.minecraft.item.Item;
import cpw.mods.ironchest.common.items.ChestChangerType;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class CreativeTabItems
{
    @SideOnly(Side.CLIENT)
    public static void getSubItems(final NonNullList<ItemStack> subItems) {
        for (final ChestChangerType type : ChestChangerType.VALUES) {
            subItems.add((Object)new ItemStack((Item)type.item));
        }
        if (Config.addShulkerBoxesToCreative) {
            for (final ShulkerBoxChangerType type2 : ShulkerBoxChangerType.VALUES) {
                subItems.add((Object)new ItemStack((Item)type2.item));
            }
        }
        for (final IronChestType type3 : IronChestType.VALUES) {
            if (type3.isValidForCreativeMode()) {
                subItems.add((Object)new ItemStack((Block)IronChestBlocks.ironChestBlock, 1, type3.ordinal()));
            }
        }
        if (Config.addShulkerBoxesToCreative) {
            for (final Block shulker : BlockLists.SHULKER_BLOCKS) {
                for (final IronShulkerBoxType type4 : IronShulkerBoxType.VALUES) {
                    if (type4.isValidForCreativeMode()) {
                        subItems.add((Object)new ItemStack(shulker, 1, type4.ordinal()));
                    }
                }
            }
        }
    }
}
