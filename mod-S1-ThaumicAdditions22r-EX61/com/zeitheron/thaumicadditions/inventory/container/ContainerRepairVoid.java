// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.container;

import org.apache.logging.log4j.LogManager;
import com.zeitheron.thaumicadditions.init.BlocksTAR;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.inventory.IContainerListener;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.init.Items;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.block.state.IBlockState;
import thaumcraft.api.aura.AuraHelper;
import com.zeitheron.thaumicadditions.blocks.BlockVoidAnvil;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.inventory.InventoryCraftResult;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.inventory.IInventory;
import org.apache.logging.log4j.Logger;
import net.minecraft.inventory.Container;

public class ContainerRepairVoid extends Container
{
    private static final Logger LOGGER;
    public final IInventory outputSlot;
    public final IInventory inputSlots;
    public final World world;
    public final BlockPos pos;
    public int maximumCost;
    public int materialCost;
    public String repairedItemName;
    public final EntityPlayer player;
    
    public ContainerRepairVoid(final InventoryPlayer playerInventory, final World worldIn, final BlockPos blockPosIn, final EntityPlayer player) {
        this.outputSlot = (IInventory)new InventoryCraftResult();
        this.inputSlots = (IInventory)new InventoryBasic("Repair", true, 2) {
            public void func_70296_d() {
                super.func_70296_d();
                ContainerRepairVoid.this.func_75130_a((IInventory)this);
            }
        };
        this.pos = blockPosIn;
        this.world = worldIn;
        this.player = player;
        this.func_75146_a(new Slot(this.inputSlots, 0, 27, 47));
        this.func_75146_a(new Slot(this.inputSlots, 1, 76, 47));
        this.func_75146_a((Slot)new Slot(this.outputSlot, 2, 134, 47) {
            public boolean func_75214_a(final ItemStack stack) {
                return false;
            }
            
            public boolean func_82869_a(final EntityPlayer playerIn) {
                return (playerIn.field_71075_bZ.field_75098_d || playerIn.field_71068_ca >= ContainerRepairVoid.this.maximumCost) && ContainerRepairVoid.this.maximumCost > 0 && this.func_75216_d();
            }
            
            public ItemStack func_190901_a(final EntityPlayer thePlayer, final ItemStack stack) {
                if (!thePlayer.field_71075_bZ.field_75098_d) {
                    thePlayer.func_82242_a(-ContainerRepairVoid.this.maximumCost);
                }
                final float breakChance = ForgeHooks.onAnvilRepair(thePlayer, stack, ContainerRepairVoid.this.inputSlots.func_70301_a(0), ContainerRepairVoid.this.inputSlots.func_70301_a(1));
                ContainerRepairVoid.this.inputSlots.func_70299_a(0, ItemStack.field_190927_a);
                if (ContainerRepairVoid.this.materialCost > 0) {
                    final ItemStack itemstack = ContainerRepairVoid.this.inputSlots.func_70301_a(1);
                    if (!itemstack.func_190926_b() && itemstack.func_190916_E() > ContainerRepairVoid.this.materialCost) {
                        itemstack.func_190918_g(ContainerRepairVoid.this.materialCost);
                        ContainerRepairVoid.this.inputSlots.func_70299_a(1, itemstack);
                    }
                    else {
                        ContainerRepairVoid.this.inputSlots.func_70299_a(1, ItemStack.field_190927_a);
                    }
                }
                else {
                    ContainerRepairVoid.this.inputSlots.func_70299_a(1, ItemStack.field_190927_a);
                }
                ContainerRepairVoid.this.maximumCost = 0;
                final IBlockState iblockstate = worldIn.func_180495_p(blockPosIn);
                if (!thePlayer.field_71075_bZ.field_75098_d && !worldIn.field_72995_K && iblockstate.func_177230_c() instanceof BlockVoidAnvil && thePlayer.func_70681_au().nextFloat() < breakChance * 1.5f) {
                    AuraHelper.polluteAura(ContainerRepairVoid.this.world, ContainerRepairVoid.this.pos, 1.0f, true);
                }
                if (!worldIn.field_72995_K) {
                    worldIn.func_175718_b(1030, blockPosIn, 0);
                }
                return stack;
            }
        });
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)playerInventory, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
        for (int k = 0; k < 9; ++k) {
            this.func_75146_a(new Slot((IInventory)playerInventory, k, 8 + k * 18, 142));
        }
    }
    
    public void func_75130_a(final IInventory inventoryIn) {
        super.func_75130_a(inventoryIn);
        if (inventoryIn == this.inputSlots) {
            this.updateRepairOutput();
        }
    }
    
    public void updateRepairOutput() {
        final ItemStack itemstack = this.inputSlots.func_70301_a(0);
        this.maximumCost = 1;
        int i = 0;
        int j = 0;
        int k = 0;
        if (itemstack.func_190926_b()) {
            this.outputSlot.func_70299_a(0, ItemStack.field_190927_a);
            this.maximumCost = 0;
        }
        else {
            ItemStack itemstack2 = itemstack.func_77946_l();
            final ItemStack itemstack3 = this.inputSlots.func_70301_a(1);
            final Map<Enchantment, Integer> map = EnchantmentHelper.func_82781_a(itemstack2);
            j = j + itemstack.func_82838_A() + (itemstack3.func_190926_b() ? 0 : itemstack3.func_82838_A());
            this.materialCost = 0;
            boolean flag = false;
            if (!itemstack3.func_190926_b()) {
                boolean flag2 = false;
                final AnvilUpdateEvent e = new AnvilUpdateEvent(itemstack, itemstack3, this.repairedItemName, j);
                if (MinecraftForge.EVENT_BUS.post((Event)e)) {
                    flag2 = false;
                }
                if (e.getOutput().func_190926_b()) {
                    flag2 = true;
                }
                if (!flag2) {
                    return;
                }
                flag = (itemstack3.func_77973_b() == Items.field_151134_bR && !ItemEnchantedBook.func_92110_g(itemstack3).func_82582_d());
                if (itemstack2.func_77984_f() && itemstack2.func_77973_b().func_82789_a(itemstack, itemstack3)) {
                    int l2 = Math.min(itemstack2.func_77952_i(), itemstack2.func_77958_k() / 4);
                    if (l2 <= 0) {
                        this.outputSlot.func_70299_a(0, ItemStack.field_190927_a);
                        this.maximumCost = 0;
                        return;
                    }
                    int i2;
                    for (i2 = 0; l2 > 0 && i2 < itemstack3.func_190916_E(); l2 = Math.min(itemstack2.func_77952_i(), itemstack2.func_77958_k() / 4), ++i2) {
                        final int j2 = itemstack2.func_77952_i() - l2;
                        itemstack2.func_77964_b(j2);
                        ++i;
                    }
                    this.materialCost = i2;
                }
                else {
                    if (!flag && (itemstack2.func_77973_b() != itemstack3.func_77973_b() || !itemstack2.func_77984_f())) {
                        this.outputSlot.func_70299_a(0, ItemStack.field_190927_a);
                        this.maximumCost = 0;
                        return;
                    }
                    if (itemstack2.func_77984_f() && !flag) {
                        final int m = itemstack.func_77958_k() - itemstack.func_77952_i();
                        final int i3 = itemstack3.func_77958_k() - itemstack3.func_77952_i();
                        final int j3 = i3 + itemstack2.func_77958_k() * 12 / 100;
                        final int k2 = m + j3;
                        int l3 = itemstack2.func_77958_k() - k2;
                        if (l3 < 0) {
                            l3 = 0;
                        }
                        if (l3 < itemstack2.func_77952_i()) {
                            itemstack2.func_77964_b(l3);
                            i += 2;
                        }
                    }
                    final Map<Enchantment, Integer> map2 = EnchantmentHelper.func_82781_a(itemstack3);
                    boolean flag3 = false;
                    boolean flag4 = false;
                    for (final Enchantment enchantment1 : map2.keySet()) {
                        if (enchantment1 != null) {
                            final int i4 = map.containsKey(enchantment1) ? map.get(enchantment1) : 0;
                            int j4 = map2.get(enchantment1);
                            j4 = ((i4 == j4) ? (j4 + 1) : Math.max(j4, i4));
                            boolean flag5 = enchantment1.func_92089_a(itemstack);
                            if (this.player.field_71075_bZ.field_75098_d || itemstack.func_77973_b() == Items.field_151134_bR) {
                                flag5 = true;
                            }
                            for (final Enchantment enchantment2 : map.keySet()) {
                                if (enchantment2 != enchantment1 && !enchantment1.func_191560_c(enchantment2)) {
                                    flag5 = false;
                                    ++i;
                                }
                            }
                            if (!flag5) {
                                flag4 = true;
                            }
                            else {
                                flag3 = true;
                                if (j4 > enchantment1.func_77325_b()) {
                                    j4 = enchantment1.func_77325_b();
                                }
                                map.put(enchantment1, j4);
                                int k3 = 0;
                                switch (enchantment1.func_77324_c()) {
                                    case COMMON: {
                                        k3 = 1;
                                        break;
                                    }
                                    case UNCOMMON: {
                                        k3 = 2;
                                        break;
                                    }
                                    case RARE: {
                                        k3 = 4;
                                        break;
                                    }
                                    case VERY_RARE: {
                                        k3 = 8;
                                        break;
                                    }
                                }
                                if (flag) {
                                    k3 = Math.max(1, k3 / 2);
                                }
                                i += k3 * j4;
                                if (itemstack.func_190916_E() <= 1) {
                                    continue;
                                }
                                i = 40;
                            }
                        }
                    }
                    if (flag4 && !flag3) {
                        this.outputSlot.func_70299_a(0, ItemStack.field_190927_a);
                        this.maximumCost = 0;
                        return;
                    }
                }
            }
            if (StringUtils.isBlank((CharSequence)this.repairedItemName)) {
                if (itemstack.func_82837_s()) {
                    k = 1;
                    i += k;
                    itemstack2.func_135074_t();
                }
            }
            else if (!this.repairedItemName.equals(itemstack.func_82833_r())) {
                k = 1;
                i += k;
                itemstack2.func_151001_c(this.repairedItemName);
            }
            if (flag && !itemstack2.func_77973_b().isBookEnchantable(itemstack2, itemstack3)) {
                itemstack2 = ItemStack.field_190927_a;
            }
            this.maximumCost = j + i;
            if (i <= 0) {
                itemstack2 = ItemStack.field_190927_a;
            }
            if (k == i && k > 0 && this.maximumCost >= 40) {
                this.maximumCost = 39;
            }
            if (this.maximumCost >= 40 && !this.player.field_71075_bZ.field_75098_d) {
                itemstack2 = ItemStack.field_190927_a;
            }
            if (!itemstack2.func_190926_b()) {
                int k4 = itemstack2.func_82838_A();
                if (!itemstack3.func_190926_b() && k4 < itemstack3.func_82838_A()) {
                    k4 = itemstack3.func_82838_A();
                }
                if (k != i || k == 0) {
                    k4 = k4 * 2 + 1;
                }
                itemstack2.func_82841_c(k4);
                EnchantmentHelper.func_82782_a((Map)map, itemstack2);
            }
            this.outputSlot.func_70299_a(0, itemstack2);
            this.func_75142_b();
        }
    }
    
    public void func_75132_a(final IContainerListener listener) {
        super.func_75132_a(listener);
        listener.func_71112_a((Container)this, 0, this.maximumCost);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_75137_b(final int id, final int data) {
        if (id == 0) {
            this.maximumCost = data;
        }
    }
    
    public void func_75134_a(final EntityPlayer playerIn) {
        super.func_75134_a(playerIn);
        if (!this.world.field_72995_K) {
            this.func_193327_a(playerIn, this.world, this.inputSlots);
        }
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return this.world.func_180495_p(this.pos).func_177230_c() == BlocksTAR.VOID_ANVIL && playerIn.func_70092_e(this.pos.func_177958_n() + 0.5, this.pos.func_177956_o() + 0.5, this.pos.func_177952_p() + 0.5) <= 64.0;
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (index == 2) {
                if (!this.func_75135_a(itemstack2, 3, 39, true)) {
                    return ItemStack.field_190927_a;
                }
                slot.func_75220_a(itemstack2, itemstack);
            }
            else if (index != 0 && index != 1) {
                if (index >= 3 && index < 39 && !this.func_75135_a(itemstack2, 0, 2, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack2, 3, 39, false)) {
                return ItemStack.field_190927_a;
            }
            if (itemstack2.func_190926_b()) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            if (itemstack2.func_190916_E() == itemstack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slot.func_190901_a(playerIn, itemstack2);
        }
        return itemstack;
    }
    
    public void updateItemName(final String newName) {
        this.repairedItemName = newName;
        if (this.func_75139_a(2).func_75216_d()) {
            final ItemStack itemstack = this.func_75139_a(2).func_75211_c();
            if (StringUtils.isBlank((CharSequence)newName)) {
                itemstack.func_135074_t();
            }
            else {
                itemstack.func_151001_c(this.repairedItemName);
            }
        }
        this.updateRepairOutput();
    }
    
    static {
        LOGGER = LogManager.getLogger();
    }
}
