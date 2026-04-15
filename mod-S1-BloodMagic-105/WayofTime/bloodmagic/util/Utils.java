// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util;

import java.lang.reflect.Field;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import com.google.common.collect.Maps;
import net.minecraft.util.math.MathHelper;
import java.util.UUID;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.block.BlockPortal;
import net.minecraft.util.math.Vec3i;
import net.minecraftforge.fluids.IFluidBlock;
import net.minecraft.potion.Potion;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemArmor;
import net.minecraftforge.common.ISpecialArmor;
import java.util.ArrayList;
import com.google.common.collect.Iterables;
import net.minecraft.util.DamageSource;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import net.minecraft.init.Blocks;
import WayofTime.bloodmagic.altar.ComponentType;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraft.inventory.ISidedInventory;
import net.minecraftforge.items.CapabilityItemHandler;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.items.ItemHandlerHelper;
import WayofTime.bloodmagic.tile.TileInventory;
import java.util.Locale;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import WayofTime.bloodmagic.network.BloodMagicPacketHandler;
import WayofTime.bloodmagic.network.PlayerVelocityPacketProcessor;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraftforge.common.IPlantable;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import WayofTime.bloodmagic.iface.IDemonWillViewer;
import net.minecraftforge.items.wrapper.PlayerMainInvWrapper;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.EnumDyeColor;
import java.util.EnumMap;

public class Utils
{
    public static final EnumMap<EnumDyeColor, Integer> DYE_COLOR_VALUES;
    
    public static float addAbsorptionToMaximum(final EntityLivingBase entity, float added, final int maximum, final int duration) {
        final float currentAmount = entity.func_110139_bj();
        added = Math.min(maximum - currentAmount, added);
        if (added <= 0.0f) {
            return 0.0f;
        }
        if (duration > 0) {
            final int potionLevel = (int)((currentAmount + added) / 4.0f);
            entity.func_70690_d(new PotionEffect(MobEffects.field_76444_x, duration, potionLevel, true, false));
        }
        entity.func_110149_m(currentAmount + added);
        return added;
    }
    
    public static boolean isImmuneToFireDamage(final EntityLivingBase entity) {
        return entity.func_70045_F() || entity.func_70644_a(MobEffects.field_76426_n);
    }
    
    public static boolean isPlayerBesideSolidBlockFace(final EntityPlayer player) {
        final World world = player.func_130014_f_();
        final double minimumDistanceFromAxis = 0.7;
        final BlockPos centralPos = player.func_180425_c();
        for (final EnumFacing facing : EnumFacing.field_176754_o) {
            final BlockPos offsetPos = centralPos.func_177972_a(facing);
            final double distance = Math.min(offsetPos.func_177958_n() + 0.5 - player.field_70165_t, offsetPos.func_177952_p() + 0.5 - player.field_70161_v);
            if (distance <= minimumDistanceFromAxis) {
                final IBlockState state = world.func_180495_p(offsetPos);
                if (state.isSideSolid((IBlockAccess)world, offsetPos, facing.func_176734_d())) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean canPlayerSeeDemonWill(final EntityPlayer player) {
        final IItemHandler inventory = (IItemHandler)new PlayerMainInvWrapper(player.field_71071_by);
        for (int i = 0; i < inventory.getSlots(); ++i) {
            final ItemStack stack = inventory.getStackInSlot(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof IDemonWillViewer && ((IDemonWillViewer)stack.func_77973_b()).canSeeDemonWillAura(player.func_130014_f_(), stack, player)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean canEntitySeeBlock(final World world, final Entity entity, final BlockPos pos) {
        final Vec3d relativePosition = new Vec3d(entity.field_70165_t - pos.func_177958_n() - 0.5, entity.field_70163_u + entity.func_70047_e() - pos.func_177956_o() - 0.5, entity.field_70161_v - pos.func_177952_p() - 0.5);
        final EnumFacing dir = EnumFacing.func_176737_a((float)relativePosition.field_72450_a, (float)relativePosition.field_72448_b, (float)relativePosition.field_72449_c);
        final RayTraceResult result = world.func_147447_a(new Vec3d(entity.field_70165_t, entity.field_70163_u + entity.func_70047_e(), entity.field_70161_v), new Vec3d(pos.func_177958_n() + 0.5 + dir.func_82601_c() * 0.4, pos.func_177956_o() + 0.5 + dir.func_96559_d() * 0.4, pos.func_177952_p() + 0.5 + dir.func_82599_e() * 0.4), false, true, true);
        return result == null || pos.equals((Object)result.func_178782_a());
    }
    
    public static int plantSeedsInArea(final World world, final AxisAlignedBB aabb, final int horizontalRadius, final int verticalRadius) {
        int placedBlocks = 0;
        final List<EntityItem> itemEntities = world.func_72872_a((Class)EntityItem.class, aabb);
        for (final EntityItem itemEntity : itemEntities) {
            placedBlocks += plantEntityItem(itemEntity, horizontalRadius, verticalRadius);
        }
        return placedBlocks;
    }
    
    public static int plantItemStack(final World world, final BlockPos centralPos, final ItemStack stack, final int horizontalRadius, final int verticalRadius) {
        if (stack.func_190926_b()) {
            return 0;
        }
        final Item item = stack.func_77973_b();
        if (!(item instanceof IPlantable)) {
            return 0;
        }
        int planted = 0;
        for (int hR = 0; hR <= horizontalRadius; ++hR) {
            for (int vR = 0; vR <= verticalRadius; ++vR) {
                for (int i = -hR; i <= hR; ++i) {
                    for (int k = -hR; k <= hR; ++k) {
                        for (int j = -vR; j <= vR; j += 2 * vR + ((vR <= 0) ? 1 : 0)) {
                            if (Math.abs(i) == hR || Math.abs(k) == hR) {
                                final BlockPos newPos = centralPos.func_177982_a(i, j, k);
                                if (world.func_175623_d(newPos)) {
                                    final BlockPos offsetPos = newPos.func_177972_a(EnumFacing.DOWN);
                                    final IBlockState state = world.func_180495_p(offsetPos);
                                    if (state.func_177230_c().canSustainPlant(state, (IBlockAccess)world, offsetPos, EnumFacing.UP, (IPlantable)item)) {
                                        final IBlockState plantState = ((IPlantable)item).getPlant((IBlockAccess)world, newPos);
                                        world.func_180501_a(newPos, plantState, 3);
                                        world.func_175718_b(2001, newPos, Block.func_149682_b(plantState.func_177230_c()) + (plantState.func_177230_c().func_176201_c(plantState) << 12));
                                        stack.func_190918_g(1);
                                        ++planted;
                                        if (stack.func_190926_b() || stack.func_190916_E() <= 0) {
                                            return planted;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return planted;
    }
    
    public static int plantEntityItem(final EntityItem itemEntity, final int horizontalRadius, final int verticalRadius) {
        if (itemEntity == null || itemEntity.field_70128_L) {
            return 0;
        }
        final World world = itemEntity.func_130014_f_();
        final BlockPos pos = itemEntity.func_180425_c();
        final ItemStack stack = itemEntity.func_92059_d();
        final int planted = plantItemStack(world, pos, stack, horizontalRadius, verticalRadius);
        if (stack.func_190926_b()) {
            itemEntity.func_70106_y();
        }
        return planted;
    }
    
    public static int getDemonWillResolution(final EntityPlayer player) {
        final IItemHandler inventory = (IItemHandler)new PlayerMainInvWrapper(player.field_71071_by);
        for (int i = 0; i < inventory.getSlots(); ++i) {
            final ItemStack stack = inventory.getStackInSlot(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof IDemonWillViewer && ((IDemonWillViewer)stack.func_77973_b()).canSeeDemonWillAura(player.func_130014_f_(), stack, player)) {
                    return ((IDemonWillViewer)stack.func_77973_b()).getDemonWillAuraResolution(player.func_130014_f_(), stack, player);
                }
            }
        }
        return 1;
    }
    
    public static NBTTagCompound getPersistentDataTag(final EntityPlayer player) {
        final NBTTagCompound forgeData = player.getEntityData().func_74775_l("PlayerPersisted");
        final NBTTagCompound beaconData = forgeData.func_74775_l("BloodMagic");
        if (!forgeData.func_74764_b("BloodMagic")) {
            forgeData.func_74782_a("BloodMagic", (NBTBase)beaconData);
        }
        if (!player.getEntityData().func_74764_b("PlayerPersisted")) {
            player.getEntityData().func_74782_a("PlayerPersisted", (NBTBase)forgeData);
        }
        return beaconData;
    }
    
    public static void setPlayerSpeedFromServer(final EntityPlayer player, final double motionX, final double motionY, final double motionZ) {
        if (!player.func_130014_f_().field_72995_K && player instanceof EntityPlayerMP) {
            BloodMagicPacketHandler.sendTo((IMessage)new PlayerVelocityPacketProcessor(motionX, motionY, motionZ), (EntityPlayerMP)player);
        }
    }
    
    public static boolean isInteger(final String integer) {
        try {
            Integer.parseInt(integer);
        }
        catch (final NumberFormatException | NullPointerException e) {
            return false;
        }
        return true;
    }
    
    public static String toFancyCasing(final String input) {
        return String.valueOf(input.charAt(0)).toUpperCase(Locale.ENGLISH) + input.substring(1);
    }
    
    public static String prettifyBlockPosString(final BlockPos pos) {
        return "[" + pos.func_177958_n() + ", " + pos.func_177956_o() + ", " + pos.func_177952_p() + "]";
    }
    
    public static boolean insertItemToTile(final TileInventory tile, final EntityPlayer player) {
        return insertItemToTile(tile, player, 0);
    }
    
    public static boolean insertItemToTile(final TileInventory tile, final EntityPlayer player, final int slot) {
        final ItemStack slotStack = tile.func_70301_a(slot);
        if (slotStack.func_190926_b() && !player.func_184614_ca().func_190926_b()) {
            final ItemStack input = player.func_184614_ca().func_77946_l();
            input.func_190920_e(1);
            player.func_184614_ca().func_190918_g(1);
            tile.func_70299_a(slot, input);
            return true;
        }
        if (!slotStack.func_190926_b() && player.func_184614_ca().func_190926_b()) {
            ItemHandlerHelper.giveItemToPlayer(player, slotStack);
            tile.func_174888_l();
            return false;
        }
        return false;
    }
    
    public static double calculateStandardProgress(final Number currentValue, final int[] requiredValues, final int currentLevel) {
        final int nextLevel = currentLevel + 1;
        if (nextLevel >= requiredValues.length) {
            return 1.0;
        }
        final int required = requiredValues[nextLevel];
        return Double.parseDouble("" + currentValue) / required;
    }
    
    @Nullable
    public static IItemHandler getInventory(final TileEntity tile, @Nullable EnumFacing facing) {
        if (facing == null) {
            facing = EnumFacing.DOWN;
        }
        IItemHandler itemHandler = null;
        if (tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing)) {
            itemHandler = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing);
        }
        else if (tile instanceof ISidedInventory) {
            itemHandler = (IItemHandler)((((ISidedInventory)tile).func_180463_a(facing).length != 0) ? new SidedInvWrapper((ISidedInventory)tile, facing) : null);
        }
        else if (tile instanceof IInventory) {
            itemHandler = (IItemHandler)new InvWrapper((IInventory)tile);
        }
        return itemHandler;
    }
    
    public static ItemStack setUnbreakable(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        stack.func_77978_p().func_74757_a("Unbreakable", true);
        return stack;
    }
    
    public static Block getBlockForComponent(final ComponentType component) {
        switch (component) {
            case GLOWSTONE: {
                return Blocks.field_150426_aN;
            }
            case BLOODSTONE: {
                return RegistrarBloodMagicBlocks.DECORATIVE_BRICK;
            }
            case BEACON: {
                return (Block)Blocks.field_150461_bJ;
            }
            case BLOODRUNE: {
                return RegistrarBloodMagicBlocks.BLOOD_RUNE;
            }
            case CRYSTAL: {
                return RegistrarBloodMagicBlocks.BLOOD_RUNE;
            }
            case NOTAIR: {
                return Blocks.field_150417_aV;
            }
            default: {
                return Blocks.field_150350_a;
            }
        }
    }
    
    public static float getModifiedDamage(final EntityLivingBase attackedEntity, final DamageSource source, float amount) {
        if (attackedEntity.func_180431_b(source)) {
            return 0.0f;
        }
        if (amount <= 0.0f) {
            return 0.0f;
        }
        amount = applyArmor(attackedEntity, (ItemStack[])Iterables.toArray(attackedEntity.func_184209_aF(), (Class)ItemStack.class), source, amount);
        if (amount <= 0.0f) {
            return 0.0f;
        }
        amount = applyPotionDamageCalculations(attackedEntity, source, amount);
        return amount;
    }
    
    public static float applyArmor(final EntityLivingBase entity, final ItemStack[] inventory, final DamageSource source, double damage) {
        damage *= 25.0;
        final ArrayList<ISpecialArmor.ArmorProperties> dmgVals = new ArrayList<ISpecialArmor.ArmorProperties>();
        for (int x = 0; x < inventory.length; ++x) {
            final ItemStack stack = inventory[x];
            if (!stack.func_190926_b()) {
                ISpecialArmor.ArmorProperties prop = null;
                if (stack.func_77973_b() instanceof ISpecialArmor) {
                    final ISpecialArmor armor = (ISpecialArmor)stack.func_77973_b();
                    prop = armor.getProperties(entity, stack, source, damage / 25.0, x).copy();
                }
                else if (stack.func_77973_b() instanceof ItemArmor && !source.func_76363_c()) {
                    final ItemArmor armor2 = (ItemArmor)stack.func_77973_b();
                    prop = new ISpecialArmor.ArmorProperties(0, armor2.field_77879_b / 25.0, Integer.MAX_VALUE);
                }
                if (prop != null) {
                    prop.Slot = x;
                    dmgVals.add(prop);
                }
            }
        }
        if (dmgVals.size() > 0) {
            final ISpecialArmor.ArmorProperties[] props = dmgVals.toArray(new ISpecialArmor.ArmorProperties[dmgVals.size()]);
            int level = props[0].Priority;
            double ratio = 0.0;
            for (final ISpecialArmor.ArmorProperties prop2 : props) {
                if (level != prop2.Priority) {
                    damage -= damage * ratio;
                    ratio = 0.0;
                    level = prop2.Priority;
                }
                ratio += prop2.AbsorbRatio;
            }
            damage -= damage * ratio;
        }
        return (float)(damage / 25.0);
    }
    
    public static float applyPotionDamageCalculations(final EntityLivingBase attackedEntity, final DamageSource source, float damage) {
        final Potion resistance = MobEffects.field_76429_m;
        if (source.func_151517_h()) {
            return damage;
        }
        if (attackedEntity.func_70644_a(resistance) && source != DamageSource.field_76380_i) {
            final int i = (attackedEntity.func_70660_b(resistance).func_76458_c() + 1) * 5;
            final int j = 25 - i;
            final float f = damage * j;
            damage = f / 25.0f;
        }
        if (damage <= 0.0f) {
            return 0.0f;
        }
        int k = EnchantmentHelper.func_77508_a(attackedEntity.func_184193_aE(), source);
        if (k > 20) {
            k = 20;
        }
        if (k > 0 && k <= 20) {
            final int l = 25 - k;
            final float f2 = damage * l;
            damage = f2 / 25.0f;
        }
        return damage;
    }
    
    @Deprecated
    public static boolean canCombine(final ItemStack stack1, final ItemStack stack2) {
        return (stack1.func_190926_b() && !stack2.func_190926_b()) || ItemHandlerHelper.canItemStacksStack(stack1, stack2);
    }
    
    public static ItemStack[] combineStacks(final ItemStack stack1, ItemStack stack2, final int transferMax) {
        final ItemStack[] returned = new ItemStack[2];
        if (ItemHandlerHelper.canItemStacksStack(stack1, stack2)) {
            final int transferedAmount = Math.min(transferMax, stack2.func_190926_b() ? stack1.func_190916_E() : Math.min(stack2.func_77976_d() - stack2.func_190916_E(), stack1.func_190916_E()));
            if (transferedAmount > 0) {
                final ItemStack copyStack = stack1.func_77979_a(transferedAmount);
                if (stack2.func_190926_b()) {
                    stack2 = copyStack;
                }
                else {
                    stack2.func_190917_f(transferedAmount);
                }
            }
        }
        returned[0] = stack1;
        returned[1] = stack2;
        return returned;
    }
    
    public static ItemStack[] combineStacks(final ItemStack stack1, ItemStack stack2) {
        final ItemStack[] returned = new ItemStack[2];
        if (ItemHandlerHelper.canItemStacksStack(stack1, stack2)) {
            final int transferedAmount = stack2.func_190926_b() ? stack1.func_190916_E() : Math.min(stack2.func_77976_d() - stack2.func_190916_E(), stack1.func_190916_E());
            if (transferedAmount > 0) {
                final ItemStack copyStack = stack1.func_77979_a(transferedAmount);
                if (stack2.func_190926_b()) {
                    stack2 = copyStack;
                }
                else {
                    stack2.func_190917_f(transferedAmount);
                }
            }
        }
        returned[0] = stack1;
        returned[1] = stack2;
        return returned;
    }
    
    public static ItemStack insertStackIntoTile(final ItemStack stack, final TileEntity tile, final EnumFacing dir) {
        if (tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, dir)) {
            final IItemHandler handler = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, dir);
            return insertStackIntoTile(stack, handler);
        }
        if (tile instanceof IInventory) {
            return insertStackIntoInventory(stack, (IInventory)tile, dir);
        }
        return stack;
    }
    
    public static int getNumberOfFreeSlots(final TileEntity tile, final EnumFacing dir) {
        int slots = 0;
        if (tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, dir)) {
            final IItemHandler handler = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, dir);
            for (int i = 0; i < handler.getSlots(); ++i) {
                if (handler.getStackInSlot(i).func_190926_b()) {
                    ++slots;
                }
            }
        }
        else if (tile instanceof IInventory) {
            for (int j = 0; j < ((IInventory)tile).func_70302_i_(); ++j) {
                if (((IInventory)tile).func_70301_a(j).func_190926_b()) {
                    ++slots;
                }
            }
        }
        return slots;
    }
    
    public static ItemStack insertStackIntoTile(final ItemStack stack, final IItemHandler handler) {
        final int numberOfSlots = handler.getSlots();
        ItemStack copyStack = stack.func_77946_l();
        for (int slot = 0; slot < numberOfSlots; ++slot) {
            copyStack = handler.insertItem(slot, copyStack, false);
            if (copyStack.func_190926_b()) {
                return ItemStack.field_190927_a;
            }
        }
        return copyStack;
    }
    
    public static ItemStack insertStackIntoTile(final ItemStack stack, final TileEntity tile, final EnumFacing dir, final int limit) {
        if (tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, dir)) {
            final IItemHandler handler = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, dir);
            final int numberOfSlots = handler.getSlots();
            final ItemStack copyStack = stack.func_77946_l();
            int numberMatching = 0;
            for (int slot = 0; slot < numberOfSlots; ++slot) {
                final ItemStack invStack = handler.getStackInSlot(slot);
                if (!invStack.func_190926_b() && ItemHandlerHelper.canItemStacksStack(stack, invStack)) {
                    numberMatching += invStack.func_190916_E();
                }
            }
            if (numberMatching >= limit) {
                return stack;
            }
            int newLimit = limit - numberMatching;
            for (int slot2 = 0; slot2 < numberOfSlots; ++slot2) {
                ItemStack newCopyStack = copyStack.func_77946_l();
                newCopyStack.func_190920_e(Math.min(copyStack.func_190916_E(), newLimit));
                newCopyStack = handler.insertItem(slot2, newCopyStack, false);
                if (newCopyStack.func_190926_b()) {
                    return ItemStack.field_190927_a;
                }
                newLimit -= copyStack.func_190916_E() - newCopyStack.func_190916_E();
                if (newLimit <= 0) {
                    return ItemStack.field_190927_a;
                }
                copyStack.func_190918_g(copyStack.func_190916_E() - newCopyStack.func_190916_E());
            }
            return copyStack;
        }
        else {
            if (tile instanceof IInventory) {
                return insertStackIntoInventory(stack, (IInventory)tile, dir, limit);
            }
            return stack;
        }
    }
    
    public static ItemStack insertStackIntoInventory(ItemStack stack, final IInventory inventory, final EnumFacing dir) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final boolean[] canBeInserted = new boolean[inventory.func_70302_i_()];
        if (inventory instanceof ISidedInventory) {
            final int[] func_180463_a;
            final int[] array = func_180463_a = ((ISidedInventory)inventory).func_180463_a(dir);
            for (final int in : func_180463_a) {
                canBeInserted[in] = (inventory.func_94041_b(in, stack) && ((ISidedInventory)inventory).func_180462_a(in, stack, dir));
            }
        }
        else {
            for (int i = 0; i < canBeInserted.length; ++i) {
                canBeInserted[i] = inventory.func_94041_b(i, stack);
            }
        }
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            if (canBeInserted[i]) {
                final ItemStack[] combinedStacks = combineStacks(stack, inventory.func_70301_a(i));
                stack = combinedStacks[0];
                inventory.func_70299_a(i, combinedStacks[1]);
                if (stack.func_190926_b()) {
                    return ItemStack.field_190927_a;
                }
            }
        }
        return stack;
    }
    
    public static boolean canInsertStackFullyIntoInventory(final ItemStack stack, final IInventory inventory, final EnumFacing dir) {
        return canInsertStackFullyIntoInventory(stack, inventory, dir, false, 0);
    }
    
    public static boolean canInsertStackFullyIntoInventory(final ItemStack stack, final IInventory inventory, final EnumFacing dir, final boolean fillToLimit, final int limit) {
        if (stack.func_190926_b()) {
            return true;
        }
        int itemsLeft = stack.func_190916_E();
        final boolean[] canBeInserted = new boolean[inventory.func_70302_i_()];
        if (inventory instanceof ISidedInventory) {
            final int[] func_180463_a;
            final int[] array = func_180463_a = ((ISidedInventory)inventory).func_180463_a(dir);
            for (final int in : func_180463_a) {
                canBeInserted[in] = (inventory.func_94041_b(in, stack) && ((ISidedInventory)inventory).func_180462_a(in, stack, dir));
            }
        }
        else {
            for (int i = 0; i < canBeInserted.length; ++i) {
                canBeInserted[i] = inventory.func_94041_b(i, stack);
            }
        }
        int numberMatching = 0;
        if (fillToLimit) {
            for (int j = 0; j < inventory.func_70302_i_(); ++j) {
                if (canBeInserted[j]) {
                    final ItemStack invStack = inventory.func_70301_a(j);
                    if (!invStack.func_190926_b() && ItemHandlerHelper.canItemStacksStack(stack, invStack)) {
                        numberMatching += invStack.func_190916_E();
                    }
                }
            }
        }
        if (fillToLimit && limit < stack.func_190916_E() + numberMatching) {
            return false;
        }
        for (int j = 0; j < inventory.func_70302_i_(); ++j) {
            if (canBeInserted[j]) {
                final ItemStack invStack = inventory.func_70301_a(j);
                final boolean canCombine = canCombine(stack, invStack);
                if (canCombine) {
                    if (invStack.func_190926_b()) {
                        itemsLeft = 0;
                    }
                    else {
                        itemsLeft -= invStack.func_77976_d() - invStack.func_190916_E();
                    }
                }
                if (itemsLeft <= 0) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static ItemStack insertStackIntoInventory(ItemStack stack, final IInventory inventory, final EnumFacing dir, final int limit) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final boolean[] canBeInserted = new boolean[inventory.func_70302_i_()];
        if (inventory instanceof ISidedInventory) {
            final int[] func_180463_a;
            final int[] array = func_180463_a = ((ISidedInventory)inventory).func_180463_a(dir);
            for (final int in : func_180463_a) {
                canBeInserted[in] = ((ISidedInventory)inventory).func_180462_a(in, stack, dir);
            }
        }
        else {
            for (int i = 0; i < canBeInserted.length; ++i) {
                canBeInserted[i] = true;
            }
        }
        int numberMatching = 0;
        for (int j = 0; j < inventory.func_70302_i_(); ++j) {
            if (canBeInserted[j]) {
                final ItemStack invStack = inventory.func_70301_a(j);
                if (!invStack.func_190926_b() && canCombine(stack, invStack)) {
                    numberMatching += invStack.func_190916_E();
                }
            }
        }
        if (numberMatching >= limit) {
            return stack;
        }
        int newLimit = limit - numberMatching;
        for (int k = 0; k < inventory.func_70302_i_(); ++k) {
            if (canBeInserted[k]) {
                final int prevStackSize = stack.func_190916_E();
                final ItemStack[] combinedStacks = combineStacks(stack, inventory.func_70301_a(k), newLimit);
                stack = combinedStacks[0];
                inventory.func_70299_a(k, combinedStacks[1]);
                newLimit -= prevStackSize - stack.func_190916_E();
                if (newLimit <= 0 || stack.func_190926_b()) {
                    return stack;
                }
            }
        }
        return stack;
    }
    
    public static boolean isBlockLiquid(final IBlockState state) {
        return state instanceof IFluidBlock || state.func_185904_a().func_76224_d();
    }
    
    public static boolean isFlowingLiquid(final IBlockState state) {
        final Block block = state.func_177230_c();
        return isBlockLiquid(state) && state != block.func_176223_P();
    }
    
    public static boolean spawnStackAtBlock(final World world, final BlockPos pos, @Nullable final EnumFacing pushDirection, final ItemStack stack) {
        final EntityItem entityItem = new EntityItem(world);
        final BlockPos spawnPos = new BlockPos((Vec3i)pos);
        final double velocity = 0.15;
        if (pushDirection != null) {
            spawnPos.func_177972_a(pushDirection);
            switch (pushDirection) {
                case DOWN: {
                    entityItem.field_70181_x = -velocity;
                    entityItem.func_70107_b(spawnPos.func_177958_n() + 0.5, spawnPos.func_177956_o() - 1.0, spawnPos.func_177952_p() + 0.5);
                    break;
                }
                case UP: {
                    entityItem.field_70181_x = velocity;
                    entityItem.func_70107_b(spawnPos.func_177958_n() + 0.5, spawnPos.func_177956_o() + 1.0, spawnPos.func_177952_p() + 0.5);
                    break;
                }
                case NORTH: {
                    entityItem.field_70179_y = -velocity;
                    entityItem.func_70107_b(spawnPos.func_177958_n() + 0.5, spawnPos.func_177956_o() + 0.5, spawnPos.func_177952_p() - 1.0);
                    break;
                }
                case SOUTH: {
                    entityItem.field_70179_y = velocity;
                    entityItem.func_70107_b(spawnPos.func_177958_n() + 0.5, spawnPos.func_177956_o() + 0.5, spawnPos.func_177952_p() + 1.0);
                    break;
                }
                case WEST: {
                    entityItem.field_70159_w = -velocity;
                    entityItem.func_70107_b(spawnPos.func_177958_n() - 1.0, spawnPos.func_177956_o() + 0.5, spawnPos.func_177952_p() + 0.5);
                    break;
                }
                case EAST: {
                    entityItem.field_70159_w = velocity;
                    entityItem.func_70107_b(spawnPos.func_177958_n() + 1.0, spawnPos.func_177956_o() + 0.5, spawnPos.func_177952_p() + 0.5);
                    break;
                }
            }
        }
        entityItem.func_92058_a(stack);
        return world.func_72838_d((Entity)entityItem);
    }
    
    public static boolean swapLocations(final World initialWorld, final BlockPos initialPos, final World finalWorld, final BlockPos finalPos) {
        return swapLocations(initialWorld, initialPos, finalWorld, finalPos, true);
    }
    
    public static boolean swapLocations(final World initialWorld, final BlockPos initialPos, final World finalWorld, final BlockPos finalPos, final boolean playSound) {
        final TileEntity initialTile = initialWorld.func_175625_s(initialPos);
        final TileEntity finalTile = finalWorld.func_175625_s(finalPos);
        final NBTTagCompound initialTag = new NBTTagCompound();
        final NBTTagCompound finalTag = new NBTTagCompound();
        if (initialTile != null) {
            initialTile.func_189515_b(initialTag);
        }
        if (finalTile != null) {
            finalTile.func_189515_b(finalTag);
        }
        final IBlockState initialState = initialWorld.func_180495_p(initialPos);
        final IBlockState finalState = finalWorld.func_180495_p(finalPos);
        if ((initialState.func_177230_c().equals(Blocks.field_150350_a) && finalState.func_177230_c().equals(Blocks.field_150350_a)) || initialState.func_177230_c() instanceof BlockPortal || finalState.func_177230_c() instanceof BlockPortal) {
            return false;
        }
        if (playSound) {
            initialWorld.func_184134_a((double)initialPos.func_177958_n(), (double)initialPos.func_177956_o(), (double)initialPos.func_177952_p(), SoundEvents.field_187534_aX, SoundCategory.AMBIENT, 1.0f, 1.0f, false);
            finalWorld.func_184134_a((double)finalPos.func_177958_n(), (double)finalPos.func_177956_o(), (double)finalPos.func_177952_p(), SoundEvents.field_187534_aX, SoundCategory.AMBIENT, 1.0f, 1.0f, false);
        }
        if (finalState.func_177230_c().hasTileEntity(finalState)) {
            finalWorld.func_175713_t(finalPos);
        }
        if (initialState.func_177230_c().hasTileEntity(initialState)) {
            initialWorld.func_175713_t(initialPos);
        }
        final IBlockState initialBlockState = initialWorld.func_180495_p(initialPos);
        final IBlockState finalBlockState = finalWorld.func_180495_p(finalPos);
        finalWorld.func_180501_a(finalPos, initialBlockState, 3);
        if (initialTile != null) {
            final TileEntity newTileInitial = TileEntity.func_190200_a(finalWorld, initialTag);
            finalWorld.func_175690_a(finalPos, newTileInitial);
            newTileInitial.func_174878_a(finalPos);
            newTileInitial.func_145834_a(finalWorld);
        }
        initialWorld.func_180501_a(initialPos, finalBlockState, 3);
        if (finalTile != null) {
            final TileEntity newTileFinal = TileEntity.func_190200_a(initialWorld, finalTag);
            initialWorld.func_175690_a(initialPos, newTileFinal);
            newTileFinal.func_174878_a(initialPos);
            newTileFinal.func_145834_a(initialWorld);
        }
        initialWorld.func_175685_c(initialPos, finalState.func_177230_c(), true);
        finalWorld.func_175685_c(finalPos, initialState.func_177230_c(), true);
        return true;
    }
    
    public static ItemStack consumeItem(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        final boolean largerStack = stack.func_190916_E() > 1;
        if (largerStack) {
            stack.func_190918_g(1);
        }
        if (!item.hasContainerItem(stack)) {
            return largerStack ? stack : ItemStack.field_190927_a;
        }
        ItemStack ret = item.getContainerItem(stack);
        if (ret.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (ret.func_77984_f() && ret.func_77952_i() > ret.func_77958_k()) {
            ret = ItemStack.field_190927_a;
        }
        return ret;
    }
    
    public static boolean hasUUID(final ItemStack stack) {
        return stack.func_77942_o() && stack.func_77978_p().func_74764_b("mostSig") && stack.func_77978_p().func_74764_b("leastSig");
    }
    
    public static UUID getUUID(final ItemStack stack) {
        if (!hasUUID(stack)) {
            return null;
        }
        return new UUID(stack.func_77978_p().func_74763_f("mostSig"), stack.func_77978_p().func_74763_f("leastSig"));
    }
    
    public static void setUUID(ItemStack stack) {
        stack = NBTHelper.checkNBT(stack);
        if (!stack.func_77978_p().func_74764_b("mostSig") && !stack.func_77978_p().func_74764_b("leastSig")) {
            final UUID itemUUID = UUID.randomUUID();
            stack.func_77978_p().func_74772_a("mostSig", itemUUID.getMostSignificantBits());
            stack.func_77978_p().func_74772_a("leastSig", itemUUID.getLeastSignificantBits());
        }
    }
    
    public static RayTraceResult rayTrace(final EntityPlayer player, final boolean useLiquids) {
        final float pitch = player.field_70125_A;
        final float yaw = player.field_70177_z;
        final Vec3d eyePosition = new Vec3d(player.field_70165_t, player.field_70163_u + player.func_70047_e(), player.field_70161_v);
        final float f2 = MathHelper.func_76134_b(-yaw * 0.017453292f - 3.1415927f);
        final float f3 = MathHelper.func_76126_a(-yaw * 0.017453292f - 3.1415927f);
        final float f4 = -MathHelper.func_76134_b(-pitch * 0.017453292f);
        final float f5 = MathHelper.func_76126_a(-pitch * 0.017453292f);
        final float f6 = f3 * f4;
        final float f7 = f2 * f4;
        double reachDistance = 5.0;
        if (player instanceof EntityPlayerMP) {
            reachDistance = ((EntityPlayerMP)player).field_71134_c.getBlockReachDistance();
        }
        final Vec3d reachPosition = eyePosition.func_72441_c(f6 * reachDistance, f5 * reachDistance, f7 * reachDistance);
        return player.func_130014_f_().func_147447_a(eyePosition, reachPosition, useLiquids, !useLiquids, false);
    }
    
    static {
        DYE_COLOR_VALUES = Maps.newEnumMap((Class)EnumDyeColor.class);
        try {
            final Field colorValue = ObfuscationReflectionHelper.findField((Class)EnumDyeColor.class, "field_193351_w");
            colorValue.setAccessible(true);
            for (final EnumDyeColor color : EnumDyeColor.values()) {
                Utils.DYE_COLOR_VALUES.put(color, (int)colorValue.get(color));
            }
        }
        catch (final IllegalAccessException e) {
            BMLog.DEFAULT.error("Error grabbing color values: {}", e.getMessage());
        }
    }
}
