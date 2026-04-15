// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.core;

import cpw.mods.ironchest.common.util.CreativeTabItems;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nonnull;
import cpw.mods.ironchest.common.blocks.chest.IronChestType;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public final class IronChestCreativeTabs
{
    public static final CreativeTabs tabIronChests;
    
    private IronChestCreativeTabs() {
    }
    
    static {
        tabIronChests = new CreativeTabs("ironchest") {
            @Nonnull
            @SideOnly(Side.CLIENT)
            public ItemStack func_78016_d() {
                return new ItemStack(Item.func_150898_a((Block)IronChestBlocks.ironChestBlock), 1, IronChestType.IRON.ordinal());
            }
            
            @SideOnly(Side.CLIENT)
            public void func_78018_a(final NonNullList<ItemStack> listIn) {
                CreativeTabItems.getSubItems(listIn);
            }
        };
    }
}
