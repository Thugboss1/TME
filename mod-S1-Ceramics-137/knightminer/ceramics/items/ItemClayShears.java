// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.items;

import net.minecraft.item.Item;
import knightminer.ceramics.library.Config;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import knightminer.ceramics.Ceramics;
import net.minecraft.item.ItemShears;

public class ItemClayShears extends ItemShears
{
    public ItemClayShears() {
        this.func_77625_d(1);
        this.func_77656_e(100);
        this.func_77637_a((CreativeTabs)Ceramics.tab);
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        final Block block = state.func_177230_c();
        if (block == Blocks.field_150321_G || state.func_185904_a() == Material.field_151584_j) {
            return 18.0f;
        }
        if (block == Blocks.field_150325_L) {
            return 6.0f;
        }
        return super.func_150893_a(stack, state);
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onBlockDrops(final BlockEvent.HarvestDropsEvent event) {
        final EntityPlayer harvester = event.getHarvester();
        final ItemStack shears = (harvester != null) ? harvester.func_184614_ca() : null;
        if (shears != null && shears.func_77973_b() == this && event.getState().func_177230_c() == Blocks.field_150321_G) {
            event.getDrops().clear();
            event.getDrops().add(new ItemStack(Blocks.field_150321_G));
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (Config.shearsEnabled && this.func_194125_a(tab)) {
            subItems.add((Object)new ItemStack((Item)this));
        }
    }
}
