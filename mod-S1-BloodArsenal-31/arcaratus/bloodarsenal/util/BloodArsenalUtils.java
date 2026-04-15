// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.util;

import arcaratus.bloodarsenal.item.IProfilable;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.block.material.Material;
import com.google.common.collect.Sets;
import arcaratus.bloodarsenal.registry.Constants;
import java.util.Set;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.util.NonNullList;
import java.util.ArrayList;
import net.minecraft.block.Block;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemSword;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import WayofTime.bloodmagic.item.sigil.ItemSigilToggleable;
import net.minecraft.item.Item;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import arcaratus.bloodarsenal.ConfigHandler;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import arcaratus.bloodarsenal.tile.TileInventory;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.player.EntityPlayer;

public class BloodArsenalUtils
{
    public static void sendPlayerMessage(final EntityPlayer player, final String key, final boolean actionBar) {
        player.func_146105_b((ITextComponent)new TextComponentTranslation(key, new Object[0]), actionBar);
    }
    
    public static boolean insertItemIntoTile(final EntityPlayer player, final TileInventory tile) {
        return insertItemIntoTile(player, 1, tile, 0);
    }
    
    public static boolean insertItemIntoTile(final EntityPlayer player, final int amount, final TileInventory tile) {
        return insertItemIntoTile(player, amount, tile, 0);
    }
    
    public static boolean insertItemIntoTile(final EntityPlayer player, final int amount, final TileInventory tile, final int slot) {
        if (tile.func_70301_a(slot).func_190926_b() && !player.func_184614_ca().func_190926_b()) {
            final ItemStack input = player.func_184614_ca().func_77946_l();
            input.func_190920_e(amount);
            player.func_184614_ca().func_190918_g(amount);
            tile.func_70299_a(slot, input);
            return true;
        }
        if (!tile.func_70301_a(slot).func_190926_b() && player.func_184614_ca().func_190926_b()) {
            if (!tile.func_145831_w().field_72995_K) {
                final EntityItem invItem = new EntityItem(tile.func_145831_w(), player.field_70165_t, player.field_70163_u + 0.25, player.field_70161_v, tile.func_70301_a(slot));
                tile.func_145831_w().func_72838_d((Entity)invItem);
            }
            tile.func_174888_l();
            return false;
        }
        return false;
    }
    
    public static RayTraceResult rayTrace(final World world, final EntityPlayer player, final boolean useLiquids) {
        if (world == null || player == null) {
            return null;
        }
        final float f = player.field_70125_A;
        final float f2 = player.field_70177_z;
        final double d0 = player.field_70165_t;
        final double d2 = player.field_70163_u + player.func_70047_e();
        final double d3 = player.field_70161_v;
        final Vec3d vec3d = new Vec3d(d0, d2, d3);
        final float f3 = MathHelper.func_76134_b(-f2 * 0.017453292f - 3.1415927f);
        final float f4 = MathHelper.func_76126_a(-f2 * 0.017453292f - 3.1415927f);
        final float f5 = -MathHelper.func_76134_b(-f * 0.017453292f);
        final float f6 = MathHelper.func_76126_a(-f * 0.017453292f);
        final float f7 = f4 * f5;
        final float f8 = f3 * f5;
        final double range = ConfigHandler.misc.rayTraceRange;
        final Vec3d vec3d2 = vec3d.func_72441_c(f7 * range, f6 * range, f8 * range);
        return world.func_147447_a(vec3d, vec3d2, useLiquids, !useLiquids, false);
    }
    
    public static void writePosToNBT(final NBTTagCompound tag, final int x, final int y, final int z) {
        writePosToNBT(tag, new BlockPos(x, y, z));
    }
    
    public static void writePosToNBT(final NBTTagCompound tag, final BlockPos pos) {
        tag.func_74772_a("pos", pos.func_177986_g());
    }
    
    public static void writePosToStack(final ItemStack stack, final BlockPos pos) {
        writePosToNBT(NBTHelper.checkNBT(stack).func_77978_p(), pos);
    }
    
    public static BlockPos getPosFromNBT(final NBTTagCompound tag) {
        return tag.func_74764_b("pos") ? BlockPos.func_177969_a(tag.func_74763_f("pos")) : BlockPos.field_177992_a;
    }
    
    public static BlockPos getPosFromStack(final ItemStack stack) {
        return getPosFromNBT(NBTHelper.checkNBT(stack).func_77978_p());
    }
    
    public static TileEntity getAdjacentTileEntity(final World world, BlockPos pos, final EnumFacing dir) {
        pos = pos.func_177972_a(dir);
        return (world == null || !world.func_175667_e(pos)) ? null : world.func_175625_s(pos);
    }
    
    public static TileEntity getAdjacentTileEntity(final TileEntity refTile, final EnumFacing dir) {
        return (refTile == null) ? null : getAdjacentTileEntity(refTile.func_145831_w(), refTile.func_174877_v(), dir);
    }
    
    public static int insertEnergyIntoAdjacentEnergyReceiver(final TileEntity tile, final EnumFacing side, final int energy, final boolean simulate) {
        final TileEntity handler = getAdjacentTileEntity(tile, side);
        if (handler != null && handler.hasCapability(CapabilityEnergy.ENERGY, side.func_176734_d())) {
            return ((IEnergyStorage)handler.getCapability(CapabilityEnergy.ENERGY, side.func_176734_d())).receiveEnergy(energy, simulate);
        }
        return 0;
    }
    
    public static boolean isSigilInInvAndActive(final EntityPlayer player, final Item item) {
        if (item instanceof ItemSigilToggleable) {
            for (final ItemStack itemStack : player.field_71069_bz.func_75138_a()) {
                if (itemStack.func_77973_b() == item) {
                    return ((ItemSigilToggleable)itemStack.func_77973_b()).getActivated(itemStack);
                }
            }
        }
        return false;
    }
    
    public static boolean canItemBreakBlock(final EntityPlayer player, final ItemStack itemStack, final IBlockState blockState) {
        if (blockState.func_177230_c() == Blocks.field_150350_a || blockState.func_177230_c() == Blocks.field_150357_h || blockState.func_177230_c() == Blocks.field_180401_cv) {
            return false;
        }
        final Item item = itemStack.func_77973_b();
        if (item instanceof ItemSword) {
            return item.func_150893_a(itemStack, blockState) > 1.0f || item.func_150897_b(blockState);
        }
        final String toolClass = getToolType(item);
        return (toolClass.equals(blockState.func_177230_c().getHarvestTool(blockState)) && item.getHarvestLevel(itemStack, toolClass, player, blockState) >= blockState.func_177230_c().getHarvestLevel(blockState)) || (item.func_150893_a(itemStack, blockState) > 1.0f && item.func_150897_b(blockState));
    }
    
    public static String getToolType(final Item tool) {
        String toolClass = "";
        if (tool instanceof ItemPickaxe) {
            toolClass = "pickaxe";
        }
        else if (tool instanceof ItemAxe) {
            toolClass = "axe";
        }
        else if (tool instanceof ItemSpade) {
            toolClass = "shovel";
        }
        return toolClass;
    }
    
    public static List<BlockPos> getBlocksInRegion(final World world, final BlockPos pos, final AxisAlignedBB bb) {
        return getBlocksInRegion(world, pos, bb, Blocks.field_150350_a);
    }
    
    public static List<BlockPos> getBlocksInRegion(final World world, final BlockPos pos, AxisAlignedBB bb, final Block checkBlock) {
        final List<BlockPos> blocks = new ArrayList<BlockPos>();
        if (world.func_180495_p(pos) != Blocks.field_150350_a) {
            bb = bb.func_186670_a(pos);
            for (int i = (int)bb.field_72340_a; i < bb.field_72336_d; ++i) {
                for (int j = (int)bb.field_72338_b; j < bb.field_72337_e; ++j) {
                    for (int k = (int)bb.field_72339_c; k < bb.field_72334_f; ++k) {
                        final BlockPos checkPos = new BlockPos(i, j, k);
                        if (world.func_180495_p(checkPos) != Blocks.field_150350_a && (checkBlock == Blocks.field_150350_a || world.func_180495_p(checkPos).func_177230_c() == checkBlock)) {
                            blocks.add(checkPos);
                        }
                    }
                }
            }
        }
        return blocks;
    }
    
    public static void dropStacks(final NonNullList<ItemStack> drops, final World world, final BlockPos posToDrop) {
        for (final ItemStack itemStack : drops) {
            int count = itemStack.func_190916_E();
            for (int maxStackSize = itemStack.func_77973_b().getItemStackLimit(itemStack); count >= maxStackSize; count -= maxStackSize) {
                final ItemStack s = ItemHandlerHelper.copyStackWithSize(itemStack, maxStackSize);
                world.func_72838_d((Entity)new EntityItem(world, (double)posToDrop.func_177958_n(), (double)posToDrop.func_177956_o(), (double)posToDrop.func_177952_p(), s));
            }
            if (count > 0) {
                final ItemStack s = ItemHandlerHelper.copyStackWithSize(itemStack, count);
                world.func_72838_d((Entity)new EntityItem(world, (double)posToDrop.func_177958_n(), (double)posToDrop.func_177956_o(), (double)posToDrop.func_177952_p(), s));
            }
        }
    }
    
    public static void tillBlock(final ItemStack itemStack, final EntityPlayer player, final World world, final BlockPos pos, final IBlockState state) {
        world.func_184133_a(player, pos, SoundEvents.field_187693_cj, SoundCategory.BLOCKS, 1.0f, 1.0f);
        if (!world.field_72995_K) {
            world.func_180501_a(pos, state, 11);
            itemStack.func_77972_a(1, (EntityLivingBase)player);
        }
    }
    
    public static boolean hasFullSet(final EntityPlayer player, final Class<? extends ItemArmor> armor) {
        for (final EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
            if (slot.func_188453_a() == EntityEquipmentSlot.Type.ARMOR) {
                final ItemStack itemStack = player.func_184582_a(slot);
                if (itemStack.func_190926_b() || !itemStack.func_77973_b().getClass().isInstance(armor)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public static Set<Block> getEffectiveBlocksForTool(final String name) {
        switch (name) {
            case "axe": {
                return Constants.Item.AXE_EFFECTIVE_ON;
            }
            case "pickaxe": {
                return Constants.Item.PICKAXE_EFFECTIVE_ON;
            }
            case "shovel": {
                return Constants.Item.SHOVEL_EFFECTIVE_ON;
            }
            case "sickle": {
                return Constants.Item.SICKLE_EFFECTIVE_ON;
            }
            default: {
                return Sets.newHashSet();
            }
        }
    }
    
    public static Set<Material> getEffectiveMaterialsForTool(final String name) {
        switch (name) {
            case "axe": {
                return Constants.Item.AXE_MATERIALS_EFFECTIVE_ON;
            }
            case "pickaxe": {
                return Constants.Item.PICKAXE_MATERIALS_EFFECTIVE_ON;
            }
            case "shovel": {
                return Constants.Item.SHOVEL_MATERIALS_EFFECTIVE_ON;
            }
            case "sickle": {
                return Constants.Item.SICKLE_MAERIALS_EFFECTIVE_ON;
            }
            default: {
                return Sets.newHashSet();
            }
        }
    }
    
    public static void writeNBTEnchantment(final ItemStack itemStack, final Enchantment enchantment, final int level) {
        final NBTTagCompound tag = itemStack.func_77978_p();
        NBTTagList enchantments = tag.func_150295_c("ench", 10);
        if (enchantments == null) {
            enchantments = new NBTTagList();
        }
        final NBTTagCompound enchTag = new NBTTagCompound();
        enchTag.func_74777_a("id", (short)Enchantment.func_185258_b(enchantment));
        enchTag.func_74777_a("lvl", (short)level);
        enchantments.func_74742_a((NBTBase)enchTag);
        tag.func_74782_a("ench", (NBTBase)enchantments);
    }
    
    public static void removeNBTEnchantment(final ItemStack itemStack, final Enchantment enchantment) {
        final NBTTagCompound tag = itemStack.func_77978_p();
        final NBTTagList enchantments = itemStack.func_77986_q();
        if (enchantments == null) {
            return;
        }
        for (int i = 0; i < enchantments.func_74745_c(); ++i) {
            final NBTTagCompound compound = enchantments.func_150305_b(i);
            final int id = compound.func_74765_d("id");
            if (id == Enchantment.func_185258_b(enchantment)) {
                enchantments.func_74744_a(i);
            }
        }
        if (enchantments.func_74745_c() == 0) {
            tag.func_82580_o("ench");
        }
    }
    
    public static boolean areStacksEqual(final Object oreStack, final ItemStack compare) {
        if (oreStack instanceof String) {
            if (!OreDictionary.doesOreNameExist((String)oreStack)) {
                return false;
            }
            final int[] oreIDs;
            final int[] ids = oreIDs = OreDictionary.getOreIDs(compare);
            for (final int id : oreIDs) {
                if (OreDictionary.getOreName(id).equals(oreStack)) {
                    return true;
                }
            }
        }
        else {
            if (oreStack instanceof ItemStack) {
                return OreDictionary.itemMatches(compare, (ItemStack)oreStack, false);
            }
            if (oreStack instanceof Item) {
                return areStacksEqual(new ItemStack((Item)oreStack), compare);
            }
            if (oreStack instanceof Block) {
                return areStacksEqual(new ItemStack((Block)oreStack), compare);
            }
        }
        return false;
    }
    
    public static ItemStack findFirstOreMatch(final String oreName) {
        if (!OreDictionary.doesOreNameExist(oreName)) {
            return ItemStack.field_190927_a;
        }
        final List<ItemStack> stacks = (List<ItemStack>)OreDictionary.getOres(oreName);
        if (stacks.size() == 0) {
            return ItemStack.field_190927_a;
        }
        return stacks.get(0);
    }
    
    public static ItemStack resolveObject(final Object obj) {
        if (obj instanceof String) {
            return findFirstOreMatch((String)obj);
        }
        if (obj instanceof ItemStack) {
            return (ItemStack)obj;
        }
        if (obj instanceof Item) {
            return new ItemStack((Item)obj);
        }
        if (obj instanceof Block) {
            return new ItemStack((Block)obj);
        }
        return ItemStack.field_190927_a;
    }
    
    public static int next(final int mode, final int max) {
        int index = mode + 1;
        if (index >= max) {
            index = 0;
        }
        return index;
    }
    
    public static int prev(final int mode, final int max) {
        int index = mode - 1;
        if (index < 0) {
            index = max;
        }
        return index;
    }
    
    public static class Profilable
    {
        public static IProfilable getProfilable(final ItemStack itemStack) {
            if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof IProfilable) {
                return (IProfilable)itemStack.func_77973_b();
            }
            return null;
        }
        
        public static int getProfileIndex(final ItemStack itemStack) {
            int index = 0;
            final IProfilable profilable = getProfilable(itemStack);
            if (profilable != null) {
                index = profilable.getProfileIndex(itemStack);
            }
            return index;
        }
        
        public static int getMaxProfiles(final ItemStack itemStack) {
            int max = 0;
            final IProfilable profilable = getProfilable(itemStack);
            if (profilable != null) {
                max = profilable.getMaxProfiles(itemStack);
            }
            return max;
        }
        
        public static void setProfileIndex(final ItemStack itemStack, final int index) {
            final IProfilable profilable = getProfilable(itemStack);
            if (profilable != null) {
                profilable.setProfileIndex(itemStack, index);
            }
        }
        
        public static NBTTagCompound getProfileNBT(final ItemStack itemStack) {
            NBTTagCompound tag = new NBTTagCompound();
            final IProfilable profilable = getProfilable(itemStack);
            if (profilable != null) {
                NBTHelper.checkNBT(itemStack);
                tag = profilable.getProfiles(itemStack).func_150305_b(profilable.getProfileIndex(itemStack));
            }
            return tag;
        }
        
        public static void setProfileNBT(final ItemStack itemStack, final NBTTagCompound tag) {
            final IProfilable profilable = getProfilable(itemStack);
            if (profilable != null) {
                NBTHelper.checkNBT(itemStack);
                profilable.getProfiles(itemStack).func_150305_b(profilable.getProfileIndex(itemStack)).func_179237_a(tag);
            }
        }
    }
}
