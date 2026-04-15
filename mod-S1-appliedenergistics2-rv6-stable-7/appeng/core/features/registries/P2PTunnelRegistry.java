// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries;

import net.minecraft.item.Item;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import appeng.api.definitions.IParts;
import appeng.api.definitions.IBlocks;
import appeng.api.definitions.IDefinitions;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import appeng.capabilities.Capabilities;
import appeng.api.util.AEColor;
import net.minecraft.block.Block;
import net.minecraft.init.Items;
import appeng.api.definitions.IItemDefinition;
import net.minecraft.init.Blocks;
import appeng.api.AEApi;
import java.util.HashMap;
import net.minecraftforge.common.capabilities.Capability;
import appeng.api.config.TunnelType;
import net.minecraft.item.ItemStack;
import java.util.Map;
import appeng.api.features.IP2PTunnelRegistry;

public final class P2PTunnelRegistry implements IP2PTunnelRegistry
{
    private static final int INITIAL_CAPACITY = 40;
    private final Map<ItemStack, TunnelType> tunnels;
    private final Map<String, TunnelType> modIdTunnels;
    private final Map<Capability<?>, TunnelType> capTunnels;
    
    public P2PTunnelRegistry() {
        this.tunnels = new HashMap<ItemStack, TunnelType>(40);
        this.modIdTunnels = new HashMap<String, TunnelType>(40);
        this.capTunnels = new HashMap<Capability<?>, TunnelType>(40);
    }
    
    public void configure() {
        final IDefinitions definitions = AEApi.instance().definitions();
        final IBlocks blocks = definitions.blocks();
        final IParts parts = definitions.parts();
        this.addNewAttunement(new ItemStack(Blocks.field_150478_aa), TunnelType.LIGHT);
        this.addNewAttunement(new ItemStack(Blocks.field_150426_aN), TunnelType.LIGHT);
        this.addNewAttunement(blocks.energyCellDense(), TunnelType.FE_POWER);
        this.addNewAttunement(blocks.energyAcceptor(), TunnelType.FE_POWER);
        this.addNewAttunement(blocks.energyCell(), TunnelType.FE_POWER);
        this.addNewAttunement(blocks.energyCellCreative(), TunnelType.FE_POWER);
        this.addNewAttunement(this.getModItem("thermaldynamics", "duct_0", 0), TunnelType.FE_POWER);
        this.addNewAttunement(this.getModItem("thermaldynamics", "duct_0", 1), TunnelType.FE_POWER);
        this.addNewAttunement(this.getModItem("thermaldynamics", "duct_0", 2), TunnelType.FE_POWER);
        this.addNewAttunement(this.getModItem("thermaldynamics", "duct_0", 3), TunnelType.FE_POWER);
        this.addNewAttunement(this.getModItem("thermaldynamics", "duct_0", 4), TunnelType.FE_POWER);
        this.addNewAttunement(this.getModItem("thermaldynamics", "duct_0", 5), TunnelType.FE_POWER);
        this.addNewAttunement(this.getModItem("ic2", "cable", 0), TunnelType.IC2_POWER);
        this.addNewAttunement(this.getModItem("ic2", "cable", 1), TunnelType.IC2_POWER);
        this.addNewAttunement(this.getModItem("ic2", "cable", 2), TunnelType.IC2_POWER);
        this.addNewAttunement(this.getModItem("ic2", "cable", 3), TunnelType.IC2_POWER);
        this.addNewAttunement(this.getModItem("ic2", "cable", 4), TunnelType.IC2_POWER);
        this.addNewAttunement(new ItemStack(Items.field_151137_ax), TunnelType.REDSTONE);
        this.addNewAttunement(new ItemStack(Items.field_151107_aW), TunnelType.REDSTONE);
        this.addNewAttunement(new ItemStack(Blocks.field_150379_bu), TunnelType.REDSTONE);
        this.addNewAttunement(new ItemStack((Block)Blocks.field_150441_bU), TunnelType.REDSTONE);
        this.addNewAttunement(new ItemStack((Block)Blocks.field_150455_bV), TunnelType.REDSTONE);
        this.addNewAttunement(new ItemStack((Block)Blocks.field_150416_aS), TunnelType.REDSTONE);
        this.addNewAttunement(new ItemStack((Block)Blocks.field_150413_aR), TunnelType.REDSTONE);
        this.addNewAttunement(new ItemStack((Block)Blocks.field_150453_bW), TunnelType.REDSTONE);
        this.addNewAttunement(new ItemStack((Block)Blocks.field_150488_af), TunnelType.REDSTONE);
        this.addNewAttunement(new ItemStack(Blocks.field_150451_bX), TunnelType.REDSTONE);
        this.addNewAttunement(new ItemStack(Blocks.field_150442_at), TunnelType.REDSTONE);
        this.addNewAttunement(this.getModItem("enderio", "itemredstoneconduit", 32767), TunnelType.REDSTONE);
        this.addNewAttunement(blocks.iface(), TunnelType.ITEM);
        this.addNewAttunement(parts.iface(), TunnelType.ITEM);
        this.addNewAttunement(parts.storageBus(), TunnelType.ITEM);
        this.addNewAttunement(parts.importBus(), TunnelType.ITEM);
        this.addNewAttunement(parts.exportBus(), TunnelType.ITEM);
        this.addNewAttunement(new ItemStack((Block)Blocks.field_150438_bZ), TunnelType.ITEM);
        this.addNewAttunement(new ItemStack((Block)Blocks.field_150486_ae), TunnelType.ITEM);
        this.addNewAttunement(new ItemStack(Blocks.field_150447_bR), TunnelType.ITEM);
        this.addNewAttunement(this.getModItem("extrautilities", "extractor_base", 0), TunnelType.ITEM);
        this.addNewAttunement(this.getModItem("mekanism", "parttransmitter", 9), TunnelType.ITEM);
        this.addNewAttunement(this.getModItem("enderio", "itemitemconduit", 32767), TunnelType.ITEM);
        this.addNewAttunement(this.getModItem("thermaldynamics", "duct_32", 0), TunnelType.ITEM);
        this.addNewAttunement(this.getModItem("thermaldynamics", "duct_32", 1), TunnelType.ITEM);
        this.addNewAttunement(this.getModItem("thermaldynamics", "duct_32", 2), TunnelType.ITEM);
        this.addNewAttunement(this.getModItem("thermaldynamics", "duct_32", 3), TunnelType.ITEM);
        this.addNewAttunement(new ItemStack(Items.field_151133_ar), TunnelType.FLUID);
        this.addNewAttunement(new ItemStack(Items.field_151129_at), TunnelType.FLUID);
        this.addNewAttunement(new ItemStack(Items.field_151117_aB), TunnelType.FLUID);
        this.addNewAttunement(new ItemStack(Items.field_151131_as), TunnelType.FLUID);
        this.addNewAttunement(this.getModItem("mekanism", "machineblock2", 11), TunnelType.FLUID);
        this.addNewAttunement(this.getModItem("mekanism", "parttransmitter", 4), TunnelType.FLUID);
        this.addNewAttunement(this.getModItem("extrautilities", "extractor_base", 6), TunnelType.FLUID);
        this.addNewAttunement(this.getModItem("extrautilities", "drum", 32767), TunnelType.FLUID);
        this.addNewAttunement(this.getModItem("enderio", "itemliquidconduit", 32767), TunnelType.FLUID);
        this.addNewAttunement(this.getModItem("thermaldynamics", "duct_16", 0), TunnelType.FLUID);
        this.addNewAttunement(this.getModItem("thermaldynamics", "duct_16", 1), TunnelType.FLUID);
        this.addNewAttunement(this.getModItem("thermaldynamics", "duct_16", 2), TunnelType.FLUID);
        this.addNewAttunement(this.getModItem("thermaldynamics", "duct_16", 3), TunnelType.FLUID);
        for (final AEColor c : AEColor.values()) {
            this.addNewAttunement(parts.cableGlass().stack(c, 1), TunnelType.ME);
            this.addNewAttunement(parts.cableCovered().stack(c, 1), TunnelType.ME);
            this.addNewAttunement(parts.cableSmart().stack(c, 1), TunnelType.ME);
            this.addNewAttunement(parts.cableDenseSmart().stack(c, 1), TunnelType.ME);
        }
        this.addNewAttunement(Capabilities.FORGE_ENERGY, TunnelType.FE_POWER);
        this.addNewAttunement((Capability<?>)CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, TunnelType.FLUID);
        this.addNewAttunement("thermaldynamics", TunnelType.FE_POWER);
        this.addNewAttunement("thermalexpansion", TunnelType.FE_POWER);
        this.addNewAttunement("thermalfoundation", TunnelType.FE_POWER);
        this.addNewAttunement("enderio", TunnelType.FE_POWER);
        this.addNewAttunement("mekanism", TunnelType.FE_POWER);
        this.addNewAttunement("rftools", TunnelType.FE_POWER);
        this.addNewAttunement("ic2", TunnelType.IC2_POWER);
    }
    
    @Override
    public void addNewAttunement(@Nonnull final String modId, @Nullable final TunnelType type) {
        if (type == null || modId == null) {
            return;
        }
        this.modIdTunnels.put(modId, type);
    }
    
    @Override
    public void addNewAttunement(@Nonnull final Capability<?> cap, @Nullable final TunnelType type) {
        if (type == null || cap == null) {
            return;
        }
        this.capTunnels.put(cap, type);
    }
    
    @Override
    public void addNewAttunement(@Nonnull final ItemStack trigger, @Nullable final TunnelType type) {
        if (type == null || trigger.func_190926_b()) {
            return;
        }
        this.tunnels.put(trigger, type);
    }
    
    @Nullable
    @Override
    public TunnelType getTunnelTypeByItem(final ItemStack trigger) {
        if (!trigger.func_190926_b()) {
            for (final Map.Entry<ItemStack, TunnelType> entry : this.tunnels.entrySet()) {
                final ItemStack is = entry.getKey();
                if (is.func_77973_b() == trigger.func_77973_b() && is.func_77952_i() == 32767) {
                    return entry.getValue();
                }
                if (ItemStack.func_179545_c(is, trigger)) {
                    return entry.getValue();
                }
            }
            for (final EnumFacing face : EnumFacing.field_82609_l) {
                for (final Map.Entry<Capability<?>, TunnelType> entry2 : this.capTunnels.entrySet()) {
                    if (trigger.hasCapability((Capability)entry2.getKey(), face)) {
                        return entry2.getValue();
                    }
                }
            }
            for (final Map.Entry<String, TunnelType> entry3 : this.modIdTunnels.entrySet()) {
                if (trigger.func_77973_b().getRegistryName() != null && trigger.func_77973_b().getRegistryName().func_110624_b().equals(entry3.getKey())) {
                    return entry3.getValue();
                }
            }
        }
        return null;
    }
    
    @Nonnull
    private ItemStack getModItem(final String modID, final String name, final int meta) {
        final Item item = Item.func_111206_d(modID + ":" + name);
        if (item == null) {
            return ItemStack.field_190927_a;
        }
        final ItemStack myItemStack = new ItemStack(item, 1, meta);
        return myItemStack;
    }
    
    private void addNewAttunement(final IItemDefinition definition, final TunnelType type) {
        definition.maybeStack(1).ifPresent(definitionStack -> this.addNewAttunement(definitionStack, type));
    }
}
