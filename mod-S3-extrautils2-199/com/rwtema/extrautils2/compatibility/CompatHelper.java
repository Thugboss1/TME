// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import net.minecraft.item.Item;
import java.util.Collection;
import net.minecraft.util.NonNullList;
import com.rwtema.extrautils2.itemhandler.IItemHandlerCompat;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraft.enchantment.Enchantment;
import com.rwtema.extrautils2.machine.MechEnchantmentRecipe;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.CraftingManager;
import com.rwtema.extrautils2.itemhandler.XUCrafter;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraft.entity.EntityLiving;
import javax.annotation.Nonnull;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.chunk.NibbleArray;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.ChunkGeneratorEnd;
import net.minecraft.world.WorldServer;
import net.minecraft.tileentity.BannerPattern;
import net.minecraft.potion.PotionUtils;
import net.minecraft.potion.PotionType;
import net.minecraft.util.EnumActionResult;
import net.minecraftforge.common.BiomeDictionary;
import java.util.Set;
import net.minecraft.world.biome.Biome;
import com.rwtema.extrautils2.utils.datastructures.ArrayAccess;
import java.util.List;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.EnumHand;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;

public class CompatHelper
{
    public static void setSlot(final Slot slot, final EntityPlayer par1EntityPlayer, final ItemStack itemstack1) {
        slot.func_190901_a(par1EntityPlayer, itemstack1);
    }
    
    public static boolean canPlaceBlockHere(final World world, final Block block, final BlockPos loc, final boolean p_175716_3_, final EnumFacing side, final Entity entity, final ItemStack pickBlock1) {
        return world.func_190527_a(block, loc, p_175716_3_, side, entity);
    }
    
    public static boolean activateBlock(final Block block, final World world, final BlockPos newPos, final IBlockState blockState, final EntityPlayer player, final EnumHand hand, final ItemStack stack, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return block.func_180639_a(world, newPos, blockState, player, hand, facing, hitX, hitY, hitZ);
    }
    
    public static BlockPos getCenterBlock(final ChunkPos p, final int y) {
        return p.func_180331_a(8, y, 8);
    }
    
    public static EnumEnchantmentType addEnchantmentType(final String name) {
        return EnumHelper.addEnchantmentType(name, item -> false);
    }
    
    public static void notifyNeighborsOfStateChange(final World worldIn, final BlockPos pos, final Block blockType) {
        worldIn.func_175685_c(pos, blockType, true);
    }
    
    public static void registerEntity(final Class<? extends Entity> clazz, final int trackingRange, final int updateFrequency, final boolean sendsVelocityUpdates, final String name, final int id) {
        EntityRegistry.registerModEntity(new ResourceLocation("extrautils2", name), (Class)clazz, name, id, (Object)ExtraUtils2.instance, trackingRange, updateFrequency, sendsVelocityUpdates);
    }
    
    public static <E> ArrayAccess<E> getArray10List11(final List<E> list) {
        return new ArrayAccess.WrapList<E>(list);
    }
    
    public static Set<BiomeDictionary.Type> getTypesForBiome(final Biome biome) {
        return BiomeDictionary.getTypes(biome);
    }
    
    public static EnumActionResult interactOn(final EntityPlayer player, final Entity p_190775_1_, final EnumHand p_190775_2_, final ItemStack stack) {
        return player.func_190775_a(p_190775_1_, p_190775_2_);
    }
    
    public static void addPotionEffect(final World world, final BlockPos blockPos, final PotionType invisibility) {
        world.func_175718_b(2002, blockPos, PotionUtils.func_185183_a(invisibility));
    }
    
    public static Class<? extends Enum<?>> getBannerEnumClass() {
        return (Class<? extends Enum<?>>)BannerPattern.class;
    }
    
    @Nonnull
    public static ChunkGeneratorEnd getChunkProviderEnd(final WorldServer world) {
        return new ChunkGeneratorEnd(world, true, world.func_72905_C(), BlockPos.field_177992_a) {
            public Chunk func_185932_a(final int x, final int z) {
                final Chunk chunk = super.func_185932_a(x, z);
                for (final ExtendedBlockStorage extendedBlockStorage : chunk.func_76587_i()) {
                    if (extendedBlockStorage != null && extendedBlockStorage.func_76661_k() == null) {
                        extendedBlockStorage.func_76659_c(new NibbleArray());
                    }
                }
                return chunk;
            }
        };
    }
    
    public static boolean BiomeHasType(final Biome biome, final BiomeDictionary.Type type) {
        return BiomeDictionary.hasType(biome, type);
    }
    
    public static Event.Result canSpawnEvent(final WorldServer worldServerIn, final EntityLiving entityliving, final float x, final float y, final float z) {
        return ForgeEventFactory.canEntitySpawn(entityliving, (World)worldServerIn, x, y, z, false);
    }
    
    public static boolean isBiomeOfType(final Biome biome, final BiomeDictionary.Type type) {
        return BiomeDictionary.hasType(biome, type);
    }
    
    public static float getBrightness(final Entity entity) {
        return entity.func_70013_c();
    }
    
    public static List<ItemStack> getRemainingItems(final XUCrafter crafter, final World world) {
        return (List<ItemStack>)CraftingManager.func_180303_b((InventoryCrafting)crafter, world);
    }
    
    public static void removeIncompatibleEnchantments(final List<MechEnchantmentRecipe.EnchantmentEntry> list1, final Enchantment finalEnchantment) {
        list1.removeIf(enchantmentEntry -> !finalEnchantment.func_191560_c(enchantmentEntry.enchantment));
    }
    
    public static boolean hasSky(final World world) {
        return world.field_73011_w.func_191066_m();
    }
    
    public static String getName(final String id) {
        final EntityEntry value = (EntityEntry)ForgeRegistries.ENTITIES.getValue(new ResourceLocation(id));
        return I18n.func_74838_a((value != null) ? value.getName() : "entity.generic.name");
    }
    
    public static IItemHandlerCompat wrapItemHandlerCompat(final IItemHandler handler) {
        if (handler instanceof IItemHandlerCompat) {
            return (IItemHandlerCompat)handler;
        }
        return new IItemHandlerCompat() {
            @Override
            public int getSlotLimit(final int slot) {
                return handler.getSlotLimit(slot);
            }
            
            @Override
            public int getSlots() {
                return handler.getSlots();
            }
            
            @Override
            public ItemStack getStackInSlot(final int slot) {
                return handler.getStackInSlot(slot);
            }
            
            @Override
            public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
                return handler.insertItem(slot, stack, simulate);
            }
            
            @Override
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                return handler.extractItem(slot, amount, simulate);
            }
        };
    }
    
    public static void notifyNeighbours(final World world, final BlockPos pos, final Block block) {
        world.func_175685_c(pos, block, true);
    }
    
    public <E> NonNullList<E> toNonNullList(final List<E> list) {
        if (list instanceof NonNullList) {
            return (NonNullList<E>)list;
        }
        final NonNullList<E> list2 = (NonNullList<E>)NonNullList.func_191196_a();
        list2.addAll((Collection)list);
        return list2;
    }
}
