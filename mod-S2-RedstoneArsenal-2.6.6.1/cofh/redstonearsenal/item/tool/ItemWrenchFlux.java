// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.item.tool;

import cofh.redstoneflux.util.EnergyContainerItemWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.RayTraceResult;
import javax.annotation.Nonnull;
import cofh.core.init.CoreEnchantments;
import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.block.state.IBlockState;
import cofh.core.util.helpers.BlockHelper;
import cofh.api.block.IDismantleable;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.EnumRarity;
import cofh.redstonearsenal.init.RAProps;
import net.minecraft.block.Block;
import net.minecraft.stats.StatList;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import java.util.Iterator;
import net.minecraftforge.common.IShearable;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import cofh.core.util.helpers.EnergyHelper;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.Optional;
import crazypants.enderio.api.tool.ITool;
import buildcraft.api.tools.IToolWrench;
import cofh.api.item.IToolHammer;
import cofh.redstoneflux.api.IEnergyContainerItem;
import cofh.core.item.IEnchantableItem;
import cofh.core.item.tool.ItemShearsCore;

@Optional.InterfaceList({ @Optional.Interface(iface = "buildcraft.api.tools.IToolWrench", modid = "buildcraftcore"), @Optional.Interface(iface = "crazypants.enderio.api.tool.ITool", modid = "enderio") })
public class ItemWrenchFlux extends ItemShearsCore implements IEnchantableItem, IEnergyContainerItem, IToolHammer, IToolWrench, ITool
{
    protected int maxEnergy;
    protected int maxTransfer;
    protected int energyPerUse;
    protected boolean showInCreative;
    
    public ItemWrenchFlux(final Item.ToolMaterial toolMaterial) {
        super(toolMaterial);
        this.maxEnergy = 320000;
        this.maxTransfer = 4000;
        this.energyPerUse = 200;
        this.showInCreative = true;
        this.func_77656_e(0);
        this.setNoRepair();
        this.setHarvestLevel("wrench", 1);
        this.func_185043_a(new ResourceLocation("active"), (stack, world, entity) -> (this.getEnergyStored(stack) > 0) ? 1.0f : 0.0f);
    }
    
    public ItemWrenchFlux setEnergyParams(final int maxEnergy, final int maxTransfer, final int energyPerUse) {
        this.maxEnergy = maxEnergy;
        this.maxTransfer = maxTransfer;
        this.energyPerUse = energyPerUse;
        return this;
    }
    
    public ItemWrenchFlux setShowInCreative(final boolean showInCreative) {
        this.showInCreative = showInCreative;
        return this;
    }
    
    protected int getEnergyPerUse(final ItemStack stack) {
        return this.energyPerUse;
    }
    
    protected int useEnergy(final ItemStack stack, final boolean simulate) {
        final int unbreakingLevel = MathHelper.clamp(EnchantmentHelper.func_77506_a(Enchantments.field_185307_s, stack), 0, 10);
        if (MathHelper.RANDOM.nextInt(2 + unbreakingLevel) >= 2) {
            return 0;
        }
        return this.extractEnergy(stack, this.energyPerUse, simulate);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        if (stack.func_77978_p() == null) {
            EnergyHelper.setDefaultEnergyTag(stack, 0);
        }
        tooltip.add(StringHelper.localize("info.cofh.charge") + ": " + StringHelper.getScaledNumber((long)this.getEnergyStored(stack)) + " / " + StringHelper.getScaledNumber((long)this.getMaxEnergyStored(stack)) + " RF");
        tooltip.add("§6" + this.getEnergyPerUse(stack) + " " + StringHelper.localize("info.redstonearsenal.tool.energyPerUse") + "§r");
        tooltip.add(StringHelper.getNoticeText("info.redstonearsenal.tool.wrench"));
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab) && this.showInCreative) {
            items.add((Object)EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this, 1, 0), 0));
            items.add((Object)EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this, 1, 0), this.maxEnergy));
        }
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        if (EnumEnchantmentType.BREAKABLE.equals((Object)enchantment.field_77351_y)) {
            return enchantment.equals(Enchantments.field_185307_s);
        }
        return enchantment.field_77351_y.func_77557_a((Item)this);
    }
    
    public boolean doesSneakBypassUse(final ItemStack stack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public boolean func_82789_a(final ItemStack itemToRepair, final ItemStack stack) {
        return false;
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase entity, final EntityLivingBase player) {
        entity.field_70177_z += 90.0f;
        entity.field_70177_z %= 360.0f;
        return true;
    }
    
    public boolean func_77645_m() {
        return true;
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return true;
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public boolean func_111207_a(final ItemStack stack, final EntityPlayer player, final EntityLivingBase entity, final EnumHand hand) {
        if (ServerHelper.isClientWorld(entity.field_70170_p)) {
            entity.field_70177_z += 90.0f;
            entity.field_70177_z %= 360.0f;
            return false;
        }
        if (entity instanceof IShearable) {
            final IShearable target = (IShearable)entity;
            final BlockPos pos = new BlockPos(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v);
            if (target.isShearable(stack, (IBlockAccess)entity.field_70170_p, pos)) {
                final List<ItemStack> drops = target.onSheared(stack, (IBlockAccess)entity.field_70170_p, pos, EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, stack));
                for (final ItemStack drop : drops) {
                    final EntityItem func_70099_a;
                    final EntityItem ent = func_70099_a = entity.func_70099_a(drop, 1.0f);
                    func_70099_a.field_70181_x += MathHelper.RANDOM.nextFloat() * 0.05f;
                    final EntityItem entityItem = ent;
                    entityItem.field_70159_w += (MathHelper.RANDOM.nextFloat() - MathHelper.RANDOM.nextFloat()) * 0.1f;
                    final EntityItem entityItem2 = ent;
                    entityItem2.field_70179_y += (MathHelper.RANDOM.nextFloat() - MathHelper.RANDOM.nextFloat()) * 0.1f;
                }
                if (!player.field_71075_bZ.field_75098_d) {
                    this.useEnergy(stack, false);
                }
                entity.field_70177_z += 90.0f;
                entity.field_70177_z %= 360.0f;
            }
            return true;
        }
        entity.field_70177_z += 90.0f;
        entity.field_70177_z %= 360.0f;
        return false;
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        if (ServerHelper.isClientWorld(player.field_70170_p)) {
            return false;
        }
        final Block block = player.field_70170_p.func_180495_p(pos).func_177230_c();
        if (block instanceof IShearable) {
            final IShearable target = (IShearable)block;
            if (target.isShearable(stack, (IBlockAccess)player.field_70170_p, pos)) {
                final List<ItemStack> drops = target.onSheared(stack, (IBlockAccess)player.field_70170_p, pos, EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, stack));
                for (final ItemStack drop : drops) {
                    final float f = 0.7f;
                    final double d = MathHelper.RANDOM.nextFloat() * f + (1.0f - f) * 0.5;
                    final double d2 = MathHelper.RANDOM.nextFloat() * f + (1.0f - f) * 0.5;
                    final double d3 = MathHelper.RANDOM.nextFloat() * f + (1.0f - f) * 0.5;
                    final EntityItem entityitem = new EntityItem(player.field_70170_p, pos.func_177958_n() + d, pos.func_177956_o() + d2, pos.func_177952_p() + d3, drop);
                    entityitem.func_174867_a(10);
                    player.field_70170_p.func_72838_d((Entity)entityitem);
                }
                if (!player.field_71075_bZ.field_75098_d) {
                    this.useEnergy(stack, false);
                }
                player.func_71064_a(StatList.func_188055_a(block), 1);
            }
        }
        return false;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged) && (slotChanged || this.getEnergyStored(oldStack) > 0 != this.getEnergyStored(newStack) > 0);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return RAProps.showToolCharge && this.getEnergyStored(stack) > 0;
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return this.toolMaterial.func_77995_e();
    }
    
    public int getMaxDamage(final ItemStack stack) {
        return 0;
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        return 13635600;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            EnergyHelper.setDefaultEnergyTag(stack, 0);
        }
        return MathHelper.clamp(1.0 - stack.func_77978_p().func_74762_e("Energy") / (double)this.getMaxEnergyStored(stack), 0.0, 1.0);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return ServerHelper.isClientWorld(world) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (stack.func_77952_i() > 0) {
            stack.func_77964_b(0);
        }
        if (!player.field_71075_bZ.field_75098_d && this.getEnergyStored(stack) < this.getEnergyPerUse(stack)) {
            return EnumActionResult.PASS;
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (world.func_175623_d(pos)) {
            return EnumActionResult.PASS;
        }
        final PlayerInteractEvent.RightClickBlock event = new PlayerInteractEvent.RightClickBlock(player, hand, pos, side, new Vec3d((double)hitX, (double)hitY, (double)hitZ));
        if (MinecraftForge.EVENT_BUS.post((Event)event) || event.getResult() == Event.Result.DENY || event.getUseItem() == Event.Result.DENY || event.getUseBlock() == Event.Result.DENY) {
            return EnumActionResult.PASS;
        }
        if (ServerHelper.isServerWorld(world) && player.func_70093_af() && block instanceof IDismantleable && ((IDismantleable)block).canDismantle(world, pos, state, player)) {
            ((IDismantleable)block).dismantleBlock(world, pos, state, player, false);
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(stack, false);
            }
            return EnumActionResult.SUCCESS;
        }
        if (BlockHelper.canRotate(block)) {
            world.func_180501_a(pos, BlockHelper.rotateVanillaBlock(world, state, pos), 3);
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(stack, false);
            }
            player.func_184609_a(hand);
            return ServerHelper.isServerWorld(world) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
        }
        if (!player.func_70093_af() && block.rotateBlock(world, pos, side)) {
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(stack, false);
            }
            player.func_184609_a(hand);
            return ServerHelper.isServerWorld(world) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
        }
        return EnumActionResult.PASS;
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)HashMultimap.create();
        if (slot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(Item.field_111210_e, "Tool modifier", 1.0, 0));
        }
        return multimap;
    }
    
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return enchantment == CoreEnchantments.holding;
    }
    
    public int receiveEnergy(final ItemStack container, final int maxReceive, final boolean simulate) {
        if (container.func_77978_p() == null) {
            EnergyHelper.setDefaultEnergyTag(container, 0);
        }
        int stored = Math.min(container.func_77978_p().func_74762_e("Energy"), this.getMaxEnergyStored(container));
        final int receive = Math.min(maxReceive, Math.min(this.getMaxEnergyStored(container) - stored, this.maxTransfer));
        if (!simulate) {
            stored += receive;
            container.func_77978_p().func_74768_a("Energy", stored);
        }
        return receive;
    }
    
    public int extractEnergy(final ItemStack container, final int maxExtract, final boolean simulate) {
        if (container.func_77978_p() == null) {
            EnergyHelper.setDefaultEnergyTag(container, 0);
        }
        int stored = Math.min(container.func_77978_p().func_74762_e("Energy"), this.getMaxEnergyStored(container));
        final int extract = Math.min(maxExtract, stored);
        if (!simulate) {
            stored -= extract;
            container.func_77978_p().func_74768_a("Energy", stored);
        }
        return extract;
    }
    
    public int getEnergyStored(final ItemStack container) {
        if (container.func_77978_p() == null) {
            EnergyHelper.setDefaultEnergyTag(container, 0);
        }
        return Math.min(container.func_77978_p().func_74762_e("Energy"), this.getMaxEnergyStored(container));
    }
    
    public int getMaxEnergyStored(final ItemStack container) {
        final int enchant = EnchantmentHelper.func_77506_a(CoreEnchantments.holding, container);
        return this.maxEnergy + this.maxEnergy * enchant / 2;
    }
    
    public boolean isUsable(final ItemStack item, final EntityLivingBase user, final BlockPos pos) {
        return (user instanceof EntityPlayer && ((EntityPlayer)user).field_71075_bZ.field_75098_d) || this.getEnergyStored(item) >= this.getEnergyPerUse(item);
    }
    
    public boolean isUsable(final ItemStack item, final EntityLivingBase user, final Entity entity) {
        return (user instanceof EntityPlayer && ((EntityPlayer)user).field_71075_bZ.field_75098_d) || this.getEnergyStored(item) >= this.getEnergyPerUse(item);
    }
    
    public void toolUsed(final ItemStack item, final EntityLivingBase user, final BlockPos pos) {
        if (user instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)user;
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(player.func_184614_ca(), false);
            }
        }
    }
    
    public void toolUsed(final ItemStack item, final EntityLivingBase user, final Entity entity) {
        if (user instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)user;
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(player.func_184614_ca(), false);
            }
        }
    }
    
    public boolean shouldHideFacades(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer player) {
        return false;
    }
    
    public boolean canUse(@Nonnull final EnumHand stack, @Nonnull final EntityPlayer player, @Nonnull final BlockPos pos) {
        return true;
    }
    
    public void used(@Nonnull final EnumHand stack, @Nonnull final EntityPlayer player, @Nonnull final BlockPos pos) {
    }
    
    public boolean canWrench(final EntityPlayer player, final EnumHand hand, final ItemStack wrench, final RayTraceResult rayTrace) {
        return true;
    }
    
    public void wrenchUsed(final EntityPlayer player, final EnumHand hand, final ItemStack wrench, final RayTraceResult rayTrace) {
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new EnergyContainerItemWrapper(stack, (IEnergyContainerItem)this);
    }
}
