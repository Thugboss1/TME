// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import net.minecraft.init.Items;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.google.common.base.Optional;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.entity.item.EntityItem;
import com.rwtema.extrautils2.utils.datastructures.WeakLinkedSet;
import net.minecraft.block.Block;
import com.google.common.collect.ImmutableSet;
import net.minecraft.network.datasync.DataParameter;

public class DemonicIngotHandler
{
    static DataParameter<Object> ITEM;
    ImmutableSet<Block> netherBlocks;
    WeakLinkedSet<EntityItem> goldIngotsServer;
    WeakLinkedSet<EntityItem> goldIngotsClient;
    
    public DemonicIngotHandler() {
        this.netherBlocks = (ImmutableSet<Block>)ImmutableSet.of((Object)Blocks.field_150385_bj, (Object)Blocks.field_150387_bl, (Object)Blocks.field_150386_bk);
        this.goldIngotsServer = new WeakLinkedSet<EntityItem>();
        this.goldIngotsClient = new WeakLinkedSet<EntityItem>();
    }
    
    public static ItemStack getRawStack(final EntityItem entityItem) {
        final Object itemStackOptional = entityItem.func_184212_Q().func_187225_a((DataParameter)DemonicIngotHandler.ITEM);
        if (itemStackOptional instanceof ItemStack) {
            return (ItemStack)itemStackOptional;
        }
        if (itemStackOptional instanceof Optional) {
            return (ItemStack)((Optional)itemStackOptional).or(Optional.fromNullable((Object)StackHelper.empty())).orNull();
        }
        return StackHelper.empty();
    }
    
    @SubscribeEvent
    public void onJoin(final EntityJoinWorldEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof EntityItem) {
            final ItemStack entityItem = getRawStack((EntityItem)entity);
            if (StackHelper.isNull(entityItem) || entityItem.func_77973_b() == Items.field_151043_k) {
                WeakLinkedSet<EntityItem> entityItems;
                if (event.getWorld().field_72995_K) {
                    entityItems = this.goldIngotsClient;
                }
                else {
                    entityItems = this.goldIngotsServer;
                }
                entityItems.add((EntityItem)entity);
            }
        }
    }
    
    @SubscribeEvent
    public void run(final TickEvent.ClientTickEvent event) {
        this.handleIngots(this.goldIngotsClient);
    }
    
    @SubscribeEvent
    public void run(final TickEvent.ServerTickEvent event) {
        this.handleIngots(this.goldIngotsServer);
    }
    
    private void handleIngots(final WeakLinkedSet<EntityItem> goldIngots) {
        final Iterator<EntityItem> iterator = goldIngots.iterator();
        while (iterator.hasNext()) {
            final EntityItem goldIngotItem = iterator.next();
            if (goldIngotItem.field_70128_L) {
                iterator.remove();
            }
            else {
                final ItemStack rawStack = getRawStack(goldIngotItem);
                if (StackHelper.isNull(rawStack)) {
                    continue;
                }
                if (rawStack.func_77973_b() != Items.field_151043_k) {
                    iterator.remove();
                }
                else {
                    final World world = goldIngotItem.field_70170_p;
                    final AxisAlignedBB bb = goldIngotItem.func_174813_aQ().func_72314_b(0.1, 0.1, 0.1);
                    final int x1 = MathHelper.func_76128_c(bb.field_72340_a);
                    final int x2 = MathHelper.func_76143_f(bb.field_72336_d);
                    final int y1 = MathHelper.func_76128_c(bb.field_72338_b);
                    final int y2 = MathHelper.func_76143_f(bb.field_72337_e);
                    final int z1 = MathHelper.func_76128_c(bb.field_72339_c);
                    final int z2 = MathHelper.func_76143_f(bb.field_72334_f);
                    final BlockPos.PooledMutableBlockPos mutPos = BlockPos.PooledMutableBlockPos.func_185346_s();
                    boolean found = false;
                Label_0324:
                    for (int x3 = x1; x3 < x2; ++x3) {
                        for (int y3 = y1; y3 < y2; ++y3) {
                            for (int z3 = z1; z3 < z2; ++z3) {
                                if (world.func_180495_p((BlockPos)mutPos.func_181079_c(x3, y3, z3)).func_185904_a() == Material.field_151587_i) {
                                    found = true;
                                    for (final EnumFacing dir : EnumFacing.field_176754_o) {
                                        if (!this.netherBlocks.contains((Object)world.func_180495_p(mutPos.func_177972_a(dir)).func_177230_c())) {
                                            found = false;
                                            break;
                                        }
                                    }
                                    if (found) {
                                        break Label_0324;
                                    }
                                }
                            }
                        }
                    }
                    if (!found) {
                        continue;
                    }
                    if (world.field_72995_K || !(world instanceof WorldServer)) {
                        continue;
                    }
                    final WorldServer worldServer = (WorldServer)world;
                    worldServer.func_180505_a(EnumParticleTypes.LAVA, false, goldIngotItem.field_70165_t, goldIngotItem.field_70163_u, goldIngotItem.field_70161_v, 100, 0.0, 0.0, 0.0, 0.0, new int[0]);
                    goldIngotItem.func_70106_y();
                    final EntityItem demonicIngotItem = new EntityItem(world, goldIngotItem.field_70165_t, goldIngotItem.field_70163_u, goldIngotItem.field_70161_v, ItemIngredients.Type.DEMON_INGOT.newStack(StackHelper.getStacksize(rawStack)));
                    world.func_72838_d((Entity)demonicIngotItem);
                    iterator.remove();
                }
            }
        }
    }
    
    static {
        DemonicIngotHandler.ITEM = (DataParameter<Object>)ObfuscationReflectionHelper.getPrivateValue((Class)EntityItem.class, (Object)null, new String[] { "field_184525_c", "ITEM", "field_184533_c", "field_184545_d", "field_176599_b" });
    }
}
