// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.event;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.items.ItemHandlerHelper;
import java.util.List;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockCocoa;
import net.minecraft.util.EnumHand;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "industrialforegoing")
public class CocoaBeanRightClickHarvesting
{
    @SubscribeEvent
    public static void onPlayerRightClick(final PlayerInteractEvent.RightClickBlock event) {
        if (!BlockRegistry.plantInteractorBlock.isRightClickCocoBeansEnabled()) {
            return;
        }
        if (event.getWorld().field_72995_K) {
            return;
        }
        if (event.getHand() != EnumHand.MAIN_HAND) {
            return;
        }
        if (event.getEntityPlayer() == null) {
            return;
        }
        final IBlockState state = event.getWorld().func_180495_p(event.getPos());
        if (state.func_177230_c() instanceof BlockCocoa && (int)state.func_177229_b((IProperty)BlockCocoa.field_176501_a) == 2) {
            final ItemStack main = event.getEntityPlayer().func_184614_ca();
            final int fortune = EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, main);
            final NonNullList<ItemStack> drops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            state.func_177230_c().getDrops((NonNullList)drops, (IBlockAccess)event.getWorld(), event.getPos(), state, fortune);
            if (drops.size() > 0) {
                ((ItemStack)drops.get(0)).func_190918_g(1);
            }
            ForgeEventFactory.fireBlockHarvesting((List)drops, event.getWorld(), event.getPos(), state, fortune, 1.0f, false, event.getEntityPlayer());
            event.getWorld().func_175656_a(event.getPos(), state.func_177226_a((IProperty)BlockCocoa.field_176501_a, (Comparable)0));
            for (final ItemStack stack : drops) {
                ItemHandlerHelper.giveItemToPlayer(event.getEntityPlayer(), stack);
            }
        }
    }
}
