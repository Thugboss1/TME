// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.kits;

import java.util.HashMap;
import com.zuxelus.energycontrol.init.ModItems;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.function.Supplier;
import net.minecraft.creativetab.CreativeTabs;
import com.zuxelus.energycontrol.EnergyControl;
import java.util.Map;
import net.minecraftforge.fml.common.Mod;
import com.zuxelus.energycontrol.api.IItemKit;
import net.minecraft.item.Item;

@Mod.EventBusSubscriber
public class ItemKitMain extends Item implements IItemKit
{
    private static final Map<Integer, ItemKitBase> KITS;
    
    public ItemKitMain() {
        this.func_77625_d(16);
        this.func_77627_a(true);
        this.func_77656_e(0);
        this.canRepair = false;
        this.func_77637_a((CreativeTabs)EnergyControl.creativeTab);
    }
    
    public final void registerKits() {
        register((Supplier<ItemKitBase>)ItemKitEnergy::new);
        register((Supplier<ItemKitBase>)ItemKitCounter::new);
        register((Supplier<ItemKitBase>)ItemKitLiquid::new);
        register((Supplier<ItemKitBase>)ItemKitLiquidAdvanced::new);
        register((Supplier<ItemKitBase>)ItemKitToggle::new);
        register((Supplier<ItemKitBase>)ItemKitVanilla::new);
        register((Supplier<ItemKitBase>)ItemKitInventory::new);
        register((Supplier<ItemKitBase>)ItemKitRedstone::new);
    }
    
    public static void register(final Supplier<ItemKitBase> factory) {
        final ItemKitBase item = factory.get();
        if (checkKit(item)) {
            ItemKitMain.KITS.put(item.getDamage(), item);
        }
    }
    
    private static boolean checkKit(final ItemKitBase item) {
        if (!ItemKitMain.KITS.containsKey(item.getDamage())) {
            return true;
        }
        if (item.getDamage() <= 49) {
            EnergyControl.logger.warn(String.format("Kit %s was not registered. ID %d is already used for standard kit.", item.getUnlocalizedName(), item.getDamage()));
        }
        else {
            EnergyControl.logger.warn(String.format("Kit %s was not registered. ID %d is already used for extended kit.", item.getUnlocalizedName(), item.getDamage()));
        }
        return false;
    }
    
    public String func_77667_c(final ItemStack stack) {
        final int damage = stack.func_77952_i();
        if (ItemKitMain.KITS.containsKey(damage)) {
            return ItemKitMain.KITS.get(damage).getUnlocalizedName();
        }
        return "";
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (!this.func_194125_a(tab)) {
            return;
        }
        for (final Map.Entry<Integer, ItemKitBase> entry : ItemKitMain.KITS.entrySet()) {
            final Integer key = entry.getKey();
            items.add((Object)new ItemStack((Item)this, 1, (int)key));
        }
    }
    
    public ItemStack getSensorCard(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side) {
        final int damage = stack.func_77952_i();
        if (ItemKitMain.KITS.containsKey(damage)) {
            return ItemKitMain.KITS.get(damage).getSensorCard(stack, player, world, pos, side);
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_77645_m() {
        return true;
    }
    
    @SubscribeEvent
    public static void onRightClickBlock(final PlayerInteractEvent.RightClickBlock event) {
        final EntityPlayer player = event.getEntityPlayer();
        final ItemStack stack = event.getItemStack();
        if (!player.field_70170_p.field_72995_K && !stack.func_190926_b()) {
            final Item item = stack.func_77973_b();
            if (item instanceof IItemKit) {
                final ItemStack card = ((IItemKit)item).getSensorCard(stack, player, player.field_70170_p, event.getPos(), event.getFace());
                if (!card.func_190926_b()) {
                    stack.func_190918_g(1);
                    final EntityItem dropItem = new EntityItem(player.field_70170_p, player.field_70165_t, player.field_70163_u, player.field_70161_v, card);
                    dropItem.func_174867_a(0);
                    player.field_70170_p.func_72838_d((Entity)dropItem);
                    event.setCanceled(true);
                    event.setCancellationResult(EnumActionResult.SUCCESS);
                }
            }
        }
    }
    
    public static void registerModels() {
        for (final Map.Entry<Integer, ItemKitBase> entry : ItemKitMain.KITS.entrySet()) {
            final Integer key = entry.getKey();
            if (key <= 49) {
                ModItems.registerItemModel(ModItems.itemKit, key, ItemKitMain.KITS.get(key).getName());
            }
        }
    }
    
    public static void registerExtendedModels() {
        for (final Map.Entry<Integer, ItemKitBase> entry : ItemKitMain.KITS.entrySet()) {
            final Integer key = entry.getKey();
            if (key > 49) {
                ModItems.registerExternalItemModel(ModItems.itemKit, key, ItemKitMain.KITS.get(key).getName());
            }
        }
    }
    
    static {
        KITS = new HashMap<Integer, ItemKitBase>();
    }
}
