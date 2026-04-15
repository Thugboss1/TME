// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.tools;

import net.minecraft.nbt.NBTBase;
import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraft.block.material.Material;
import com.google.common.collect.Sets;
import net.minecraft.init.Blocks;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import net.minecraft.util.math.RayTraceResult;
import codechicken.lib.raytracer.RayTracer;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.inventory.BlockToStackHelper;
import net.minecraft.world.IBlockAccess;
import com.brandon3055.brandonscore.lib.PairKV;
import com.brandon3055.draconicevolution.entity.EntityLootCore;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.inventory.IInventory;
import codechicken.lib.inventory.InventoryUtils;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.block.Block;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketBlockChange;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import com.google.common.collect.Lists;
import net.minecraftforge.common.ForgeHooks;
import com.brandon3055.brandonscore.inventory.InventoryDynamic;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.draconicevolution.api.itemconfig.ExternalConfigField;
import com.brandon3055.draconicevolution.DraconicEvolution;
import com.brandon3055.draconicevolution.api.itemconfig.AOEConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.BooleanConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.IntegerConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import java.util.List;
import java.util.Iterator;
import javax.annotation.Nonnull;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public abstract class MiningToolBase extends ToolBase
{
    protected static final Set SHOVEL_OVERRIDES;
    protected static final Set PICKAXE_OVERRIDES;
    protected static final Set AXE_OVERRIDES;
    protected Set<Object> effectiveBlocks;
    protected float baseMiningSpeed;
    protected int baseAOE;
    
    public MiningToolBase(final Set effectiveBlocks) {
        this.effectiveBlocks = new HashSet<Object>();
        this.baseMiningSpeed = 1.0f;
        this.baseAOE = 0;
        this.effectiveBlocks.addAll(effectiveBlocks);
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        final ICapabilityProvider parent = super.initCapabilities(stack, nbt);
        final ItemStackHandler itemHandler = new ItemStackHandler(9 * (this.getToolTier(stack) + 1)) {
            public int getSlotLimit(final int slot) {
                return 1;
            }
            
            @Nonnull
            public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
                for (final ItemStack check : this.stacks) {
                    if (stack.func_77969_a(check) && ItemStack.func_77970_a(stack, check)) {
                        return stack;
                    }
                }
                return super.insertItem(slot, stack, simulate);
            }
        };
        return (ICapabilityProvider)new ItemCapProvider(parent, itemHandler);
    }
    
    public abstract double getBaseMinSpeedConfig();
    
    public abstract int getBaseMinAOEConfig();
    
    @Override
    public void loadStatConfig() {
        super.loadStatConfig();
        this.baseMiningSpeed = (float)this.getBaseMinSpeedConfig();
        this.baseAOE = this.getBaseMinAOEConfig();
    }
    
    @Override
    public List<String> getValidUpgrades(final ItemStack stack) {
        final List<String> list = super.getValidUpgrades(stack);
        list.add("digSpeed");
        list.add("digAOE");
        return list;
    }
    
    public ItemConfigFieldRegistry getFields(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        registry.register(stack, new IntegerConfigField("digSpeed", 100, 1, 100, "config.field.digSpeed.description", IItemConfigField.EnumControlType.SLIDER).setExtension("%"));
        registry.register(stack, new BooleanConfigField("aoeSafeMode", false, "config.field.aoeSafeMode.description"));
        registry.register(stack, new BooleanConfigField("showDigAOE", false, "config.field.showDigAOE.description"));
        final int maxAOE = this.getMaxDigAOE(stack);
        registry.register(stack, new AOEConfigField("digAOE", 0, 0, maxAOE, "config.field.digAOE.description"));
        if (this.getToolTier(stack) > 0) {
            final int depth = this.getMaxDigDepth(stack);
            registry.register(stack, new IntegerConfigField("digDepth", 0, 0, depth, "config.field.digDepth.description", IItemConfigField.EnumControlType.SLIDER));
        }
        if (!(this instanceof WyvernAxe)) {
            registry.register(stack, new ExternalConfigField("junkFilter", "config.field.junkFilter.description", DraconicEvolution.instance, 19, "config.field.junkFilter.button"));
            registry.register(stack, new BooleanConfigField("enableJunkFilter", true, "config.field.enableJunkFilter.description"));
            registry.register(stack, new BooleanConfigField("junkNbtSens", true, "config.field.junkNbtSens.description"));
        }
        this.addEnchantConfig(stack, registry);
        return registry;
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final int rad = this.getDigAOE(stack);
        final int depth = this.getDigDepth(stack);
        final int totalBlocks = rad * depth;
        if (this.getEnergyStored(stack) < this.energyPerOperation * totalBlocks) {
            return super.onBlockStartBreak(stack, pos, player);
        }
        if (rad > 0 || depth > 0) {
            return this.breakAOEBlocks(stack, pos, rad, depth, player);
        }
        return super.onBlockStartBreak(stack, pos, player);
    }
    
    public boolean func_179218_a(final ItemStack stack, final World worldIn, final IBlockState state, final BlockPos pos, final EntityLivingBase entityLiving) {
        this.modifyEnergy(stack, -this.energyPerOperation);
        return super.func_179218_a(stack, worldIn, state, pos, entityLiving);
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        if (this.getEnergyStored(stack) < this.energyPerOperation) {
            return 1.0f;
        }
        if (this.isToolEffective(stack, state)) {
            return this.getEfficiency(stack);
        }
        return 1.0f;
    }
    
    public boolean canHarvestBlock(final IBlockState state, final ItemStack stack) {
        return this.isToolEffective(stack, state);
    }
    
    @Override
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return super.canApplyAtEnchantingTable(stack, enchantment) && (enchantment.field_77351_y == EnumEnchantmentType.DIGGER || enchantment.field_77351_y == EnumEnchantmentType.ALL);
    }
    
    public boolean breakAOEBlocks(final ItemStack stack, final BlockPos pos, final int breakRadius, final int breakDepth, final EntityPlayer player) {
        final IBlockState blockState = player.field_70170_p.func_180495_p(pos);
        if (!this.isToolEffective(stack, blockState)) {
            return false;
        }
        final InventoryDynamic inventoryDynamic = new InventoryDynamic();
        final float refStrength = ForgeHooks.blockStrength(blockState, player, player.field_70170_p, pos);
        final PairKV<BlockPos, BlockPos> aoe = this.getMiningArea(pos, player, breakRadius, breakDepth);
        final List<BlockPos> aoeBlocks = Lists.newArrayList(BlockPos.func_177980_a((BlockPos)aoe.getKey(), (BlockPos)aoe.getValue()));
        if (ToolConfigHelper.getBooleanField("aoeSafeMode", stack)) {
            for (final BlockPos block : aoeBlocks) {
                if (!player.field_70170_p.func_175623_d(block) && player.field_70170_p.func_175625_s(block) != null) {
                    if (player.field_70170_p.field_72995_K) {
                        player.func_145747_a((ITextComponent)new TextComponentTranslation("msg.de.baseSafeAOW.txt", new Object[0]));
                    }
                    else {
                        ((EntityPlayerMP)player).field_71135_a.func_147359_a((Packet)new SPacketBlockChange(((EntityPlayerMP)player).field_70170_p, block));
                    }
                    return true;
                }
            }
        }
        player.field_70170_p.func_175718_b(2001, pos, Block.func_176210_f(blockState));
        for (final BlockPos block : aoeBlocks) {
            this.breakAOEBlock(stack, player.field_70170_p, block, player, refStrength, inventoryDynamic, MiningToolBase.field_77697_d.nextInt(Math.max(5, breakRadius * breakDepth / 5)) == 0);
        }
        final List<EntityItem> items = player.field_70170_p.func_72872_a((Class)EntityItem.class, new AxisAlignedBB((BlockPos)aoe.getKey(), ((BlockPos)aoe.getValue()).func_177982_a(1, 1, 1)));
        for (final EntityItem item : items) {
            if (!player.field_70170_p.field_72995_K && !item.field_70128_L) {
                InventoryUtils.insertItem((IInventory)inventoryDynamic, item.func_92059_d(), false);
                item.func_70106_y();
            }
        }
        final Set<ItemStack> junkFilter = this.getJunkFilter(stack);
        if (junkFilter != null) {
            final boolean nbtSens = ToolConfigHelper.getBooleanField("junkNbtSens", stack);
            inventoryDynamic.removeIf(check -> {
                junkFilter.iterator();
                final Iterator iterator4;
                while (iterator4.hasNext()) {
                    final ItemStack junk = iterator4.next();
                    if (junk.func_77969_a(check) && (!nbtSens || ItemStack.func_77970_a(junk, check))) {
                        return true;
                    }
                }
                return false;
            });
        }
        if (!player.field_70170_p.field_72995_K) {
            if (DEConfig.disableLootCores) {
                for (int i = 0; i < inventoryDynamic.func_70302_i_(); ++i) {
                    final ItemStack sis = inventoryDynamic.func_70301_a(i);
                    if (sis != null) {
                        final EntityItem item2 = new EntityItem(player.field_70170_p, player.field_70165_t, player.field_70163_u, player.field_70161_v, sis);
                        item2.func_174867_a(0);
                        player.field_70170_p.func_72838_d((Entity)item2);
                    }
                }
                player.func_71023_q(inventoryDynamic.xp);
                inventoryDynamic.func_174888_l();
            }
            else {
                final EntityLootCore lootCore = new EntityLootCore(player.field_70170_p, inventoryDynamic);
                lootCore.func_70107_b(player.field_70165_t, player.field_70163_u, player.field_70161_v);
                player.field_70170_p.func_72838_d((Entity)lootCore);
            }
        }
        return true;
    }
    
    protected void breakAOEBlock(final ItemStack stack, final World world, final BlockPos pos, final EntityPlayer player, final float refStrength, final InventoryDynamic inventory, final boolean breakFX) {
        if (world.func_175623_d(pos)) {
            return;
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (!this.isToolEffective(stack, state)) {
            return;
        }
        final float strength = ForgeHooks.blockStrength(state, player, world, pos);
        if (!ForgeHooks.canHarvestBlock(block, player, (IBlockAccess)world, pos) || refStrength / strength > 10.0f) {
            return;
        }
        if (player.field_71075_bZ.field_75098_d) {
            if (world.field_72995_K && MiningToolBase.field_77697_d.nextInt(10) == 0) {
                world.func_175718_b(2001, pos, Block.func_176210_f(state));
            }
            block.func_176208_a(world, pos, state, player);
            if (block.removedByPlayer(state, world, pos, player, false)) {
                block.func_176206_d(world, pos, state);
            }
            if (!world.field_72995_K) {
                ((EntityPlayerMP)player).field_71135_a.func_147359_a((Packet)new SPacketBlockChange(world, pos));
            }
            return;
        }
        if (!world.field_72995_K) {
            final int xp = ForgeHooks.onBlockBreakEvent(world, ((EntityPlayerMP)player).field_71134_c.func_73081_b(), (EntityPlayerMP)player, pos);
            if (xp == -1) {
                final EntityPlayerMP mpPlayer = (EntityPlayerMP)player;
                mpPlayer.field_71135_a.func_147359_a((Packet)new SPacketBlockChange(world, pos));
                return;
            }
            stack.func_179548_a(world, state, pos, player);
            BlockToStackHelper.breakAndCollectWithPlayer(world, pos, inventory, player, xp);
        }
        else {
            if (breakFX) {
                world.func_175718_b(2001, pos, Block.func_176210_f(state));
            }
            if (block.removedByPlayer(state, world, pos, player, true)) {
                block.func_176206_d(world, pos, state);
            }
            stack.func_179548_a(world, state, pos, player);
            Minecraft.func_71410_x().func_147114_u().func_147297_a((Packet)new CPacketPlayerDigging(CPacketPlayerDigging.Action.STOP_DESTROY_BLOCK, pos, Minecraft.func_71410_x().field_71476_x.field_178784_b));
        }
    }
    
    public PairKV<BlockPos, BlockPos> getMiningArea(final BlockPos pos, final EntityPlayer player, final int breakRadius, final int breakDepth) {
        final RayTraceResult traceResult = RayTracer.retrace(player);
        if (traceResult == null || traceResult.field_72313_a != RayTraceResult.Type.BLOCK) {
            return (PairKV<BlockPos, BlockPos>)new PairKV((Object)pos, (Object)pos);
        }
        final int sideHit = traceResult.field_178784_b.func_176745_a();
        int xMax = breakRadius;
        int xMin = breakRadius;
        int yMax = breakRadius;
        int yMin = breakRadius;
        int zMax = breakRadius;
        int zMin = breakRadius;
        int yOffset = 0;
        switch (sideHit) {
            case 0: {
                yMax = breakDepth;
                yMin = 0;
                zMax = breakRadius;
                break;
            }
            case 1: {
                yMin = breakDepth;
                yMax = 0;
                zMax = breakRadius;
                break;
            }
            case 2: {
                xMax = breakRadius;
                zMin = 0;
                zMax = breakDepth;
                yOffset = breakRadius - 1;
                break;
            }
            case 3: {
                xMax = breakRadius;
                zMax = 0;
                zMin = breakDepth;
                yOffset = breakRadius - 1;
                break;
            }
            case 4: {
                xMax = breakDepth;
                xMin = 0;
                zMax = breakRadius;
                yOffset = breakRadius - 1;
                break;
            }
            case 5: {
                xMin = breakDepth;
                xMax = 0;
                zMax = breakRadius;
                yOffset = breakRadius - 1;
                break;
            }
        }
        if (breakRadius == 0) {
            yOffset = 0;
        }
        return (PairKV<BlockPos, BlockPos>)new PairKV((Object)pos.func_177982_a(-xMin, yOffset - yMin, -zMin), (Object)pos.func_177982_a(xMax, yOffset + yMax, zMax));
    }
    
    public void setHarvestLevel(final String toolClass, final int level) {
        if (toolClass.equals("pickaxe") && level >= 0) {
            this.effectiveBlocks.addAll(MiningToolBase.PICKAXE_OVERRIDES);
        }
        if (toolClass.equals("shovel") && level >= 0) {
            this.effectiveBlocks.addAll(MiningToolBase.SHOVEL_OVERRIDES);
        }
        if (toolClass.equals("axe") && level >= 0) {
            this.effectiveBlocks.addAll(MiningToolBase.AXE_OVERRIDES);
        }
        super.setHarvestLevel(toolClass, level);
    }
    
    public float getEfficiency(final ItemStack stack) {
        final float speedSetting = ToolConfigHelper.getIntegerField("digSpeed", stack) / 100.0f;
        return this.baseMiningSpeed * (UpgradeHelper.getUpgradeLevel(stack, "digSpeed") + 1) * speedSetting;
    }
    
    public int getDigAOE(final ItemStack stack) {
        return ToolConfigHelper.getIntegerField("digAOE", stack);
    }
    
    public int getMaxDigAOE(final ItemStack stack) {
        return this.baseAOE + UpgradeHelper.getUpgradeLevel(stack, "digAOE");
    }
    
    public void setMiningAOE(final ItemStack stack, final int value) {
        ToolConfigHelper.setIntegerField("digAOE", stack, value);
    }
    
    public int getDigDepth(final ItemStack stack) {
        return Math.min(ToolConfigHelper.getIntegerField("digDepth", stack), 4);
    }
    
    public int getMaxDigDepth(final ItemStack stack) {
        return Math.min(this.getMaxDigAOE(stack) * 2 + 1, 4);
    }
    
    public void setMiningDepth(final ItemStack stack, final int value) {
        ToolConfigHelper.setIntegerField("digDepth", stack, value);
    }
    
    public boolean isToolEffective(final ItemStack stack, final IBlockState state) {
        if (this.getEnergyStored(stack) < this.energyPerOperation) {
            return false;
        }
        for (final String type : stack.func_77973_b().getToolClasses(stack)) {
            if (state.func_177230_c().isToolEffective(type, state) || this.effectiveBlocks.contains(state.func_177230_c()) || this.effectiveBlocks.contains(state.func_185904_a())) {
                return true;
            }
        }
        return false;
    }
    
    public Set<ItemStack> getJunkFilter(final ItemStack stack) {
        if (ToolConfigHelper.getBooleanField("enableJunkFilter", stack) && stack.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)) {
            final IItemHandler itemHandler = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
            final Set<ItemStack> junkFilter = new HashSet<ItemStack>();
            if (itemHandler != null) {
                for (int i = 0; i < itemHandler.getSlots(); ++i) {
                    final ItemStack junk = itemHandler.getStackInSlot(i);
                    if (!junk.func_190926_b()) {
                        junkFilter.add(junk);
                    }
                }
            }
            return junkFilter.isEmpty() ? null : junkFilter;
        }
        return null;
    }
    
    static {
        SHOVEL_OVERRIDES = Sets.newHashSet((Object[])new Block[] { Blocks.field_150435_aG, Blocks.field_150346_d, Blocks.field_150458_ak, (Block)Blocks.field_150349_c, Blocks.field_150351_n, (Block)Blocks.field_150391_bh, (Block)Blocks.field_150354_m, Blocks.field_150433_aE, Blocks.field_150431_aC, Blocks.field_150425_aM, Blocks.field_185774_da });
        PICKAXE_OVERRIDES = Sets.newHashSet(new Object[] { Blocks.field_150408_cc, Blocks.field_150365_q, Blocks.field_150347_e, Blocks.field_150319_E, Blocks.field_150484_ah, Blocks.field_150482_ag, Blocks.field_150334_T, Blocks.field_150318_D, Blocks.field_150340_R, Blocks.field_150352_o, Blocks.field_150432_aD, Blocks.field_150339_S, Blocks.field_150366_p, Blocks.field_150368_y, Blocks.field_150369_x, Blocks.field_150439_ay, Blocks.field_150341_Y, Blocks.field_150424_aL, Blocks.field_150403_cj, Blocks.field_150448_aq, Blocks.field_150450_ax, Blocks.field_150322_A, Blocks.field_180395_cM, Blocks.field_150348_b, Blocks.field_150333_U, Blocks.field_150430_aB, Blocks.field_150456_au, Blocks.field_150343_Z, Material.field_151576_e, Material.field_151573_f, Material.field_151574_g, Material.field_151592_s, Material.field_151594_q });
        AXE_OVERRIDES = Sets.newHashSet(new Object[] { Blocks.field_150344_f, Blocks.field_150342_X, Blocks.field_150364_r, Blocks.field_150363_s, Blocks.field_150486_ae, Blocks.field_150423_aK, Blocks.field_150428_aP, Blocks.field_150440_ba, Blocks.field_150468_ap, Blocks.field_150471_bO, Blocks.field_150452_aw, Material.field_151585_k, Material.field_151584_j, Material.field_151569_G, Material.field_151575_d, Material.field_151568_F, Material.field_151580_n, Material.field_76233_E });
    }
    
    private static class ItemCapProvider implements ICapabilitySerializable<NBTTagCompound>
    {
        private ICapabilityProvider parentProvider;
        private ItemStackHandler itemHandler;
        
        public ItemCapProvider(final ICapabilityProvider parentProvider, final ItemStackHandler iItemHandler) {
            this.parentProvider = parentProvider;
            this.itemHandler = iItemHandler;
        }
        
        public NBTTagCompound serializeNBT() {
            return this.itemHandler.serializeNBT();
        }
        
        public void deserializeNBT(final NBTTagCompound nbt) {
            this.itemHandler.deserializeNBT(nbt);
        }
        
        public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || (this.parentProvider != null && this.parentProvider.hasCapability((Capability)capability, facing));
        }
        
        @Nullable
        public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
            if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
                return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)this.itemHandler);
            }
            return (T)((this.parentProvider == null) ? null : this.parentProvider.getCapability((Capability)capability, facing));
        }
    }
}
