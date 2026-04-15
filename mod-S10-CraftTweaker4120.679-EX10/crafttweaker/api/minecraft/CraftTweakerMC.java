// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.minecraft;

import crafttweaker.mc1120.creativetabs.MCCreativeTab;
import crafttweaker.mc1120.dispenser.MCBlockSource;
import net.minecraft.dispenser.IBlockSource;
import crafttweaker.mc1120.text.MCTextComponent;
import net.minecraft.util.text.ITextComponent;
import crafttweaker.mc1120.text.MCStyle;
import crafttweaker.api.text.IStyle;
import net.minecraft.util.text.Style;
import net.minecraftforge.common.BiomeDictionary;
import crafttweaker.api.world.IBiomeType;
import crafttweaker.api.item.IItemDefinition;
import crafttweaker.mc1120.entity.expand.ExpandEntityEquipmentSlot;
import net.minecraft.util.EnumHand;
import crafttweaker.mc1120.entity.attribute.MCEntityAttributeInstance;
import crafttweaker.api.entity.attribute.IEntityAttributeInstance;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import crafttweaker.mc1120.entity.attribute.MCEntityAttribute;
import crafttweaker.api.entity.attribute.IEntityAttribute;
import net.minecraft.entity.ai.attributes.IAttribute;
import crafttweaker.mc1120.util.MCAxisAlignedBB;
import net.minecraft.util.math.AxisAlignedBB;
import crafttweaker.api.util.IAxisAlignedBB;
import crafttweaker.mc1120.potions.MCPotionType;
import net.minecraft.potion.PotionType;
import crafttweaker.api.potions.IPotionType;
import crafttweaker.api.entity.IEntityThrowable;
import crafttweaker.api.entity.IEntityArrowTipped;
import crafttweaker.mc1120.entity.MCEntityArrow;
import crafttweaker.mc1120.entity.MCEntityArrowTipped;
import net.minecraft.entity.projectile.EntityTippedArrow;
import crafttweaker.api.entity.IEntityArrow;
import crafttweaker.mc1120.entity.attribute.MCEntityAttributeModifier;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import crafttweaker.api.entity.attribute.IEntityAttributeModifier;
import crafttweaker.api.entity.IEntityFishHook;
import crafttweaker.mc1120.world.MCExplosion;
import crafttweaker.api.world.IExplosion;
import net.minecraft.world.Explosion;
import net.minecraft.util.ResourceLocation;
import crafttweaker.mc1120.world.MCBiome;
import net.minecraft.world.biome.Biome;
import crafttweaker.mc1120.liquid.MCLiquidDefinition;
import net.minecraftforge.fluids.Fluid;
import crafttweaker.api.liquid.ILiquidDefinition;
import crafttweaker.api.item.WeightedItemStack;
import java.util.Collection;
import java.util.ArrayList;
import crafttweaker.mc1120.world.MCVector3d;
import net.minecraft.util.math.Vec3d;
import crafttweaker.api.world.IVector3d;
import net.minecraft.server.MinecraftServer;
import crafttweaker.api.server.IServer;
import crafttweaker.mc1120.command.MCCommand;
import net.minecraft.command.ICommand;
import crafttweaker.mc1120.command.MCCommandSender;
import crafttweaker.api.command.ICommandSender;
import net.minecraft.creativetab.CreativeTabs;
import crafttweaker.mc1120.world.MCFacing;
import crafttweaker.api.world.IFacing;
import net.minecraft.util.EnumFacing;
import crafttweaker.mc1120.container.MCContainer;
import crafttweaker.api.container.IContainer;
import net.minecraft.inventory.Container;
import crafttweaker.mc1120.block.MCRayTraceResult;
import crafttweaker.api.world.IRayTraceResult;
import net.minecraft.util.math.RayTraceResult;
import crafttweaker.mc1120.potions.MCPotionEffect;
import crafttweaker.api.potions.IPotionEffect;
import net.minecraft.potion.PotionEffect;
import crafttweaker.mc1120.potions.MCPotion;
import crafttweaker.api.potions.IPotion;
import net.minecraft.potion.Potion;
import crafttweaker.mc1120.entity.MCEntityEquipmentSlot;
import crafttweaker.api.entity.IEntityEquipmentSlot;
import net.minecraft.inventory.EntityEquipmentSlot;
import crafttweaker.mc1120.block.MCMaterial;
import crafttweaker.api.block.IMaterial;
import net.minecraft.block.material.Material;
import crafttweaker.mc1120.damage.MCDamageSource;
import crafttweaker.api.damage.IDamageSource;
import net.minecraft.util.DamageSource;
import crafttweaker.mc1120.game.MCTeam;
import crafttweaker.api.game.ITeam;
import net.minecraft.scoreboard.Team;
import crafttweaker.mc1120.world.MCBlockPos;
import crafttweaker.api.world.IBlockPos;
import net.minecraft.util.math.BlockPos;
import crafttweaker.mc1120.entity.MCEntityMob;
import crafttweaker.api.entity.IEntityMob;
import crafttweaker.mc1120.entity.MCEntityAnimal;
import crafttweaker.api.entity.IEntityAnimal;
import crafttweaker.mc1120.entity.MCEntityAgeable;
import net.minecraft.entity.passive.EntityAnimal;
import crafttweaker.api.entity.IEntityAgeable;
import crafttweaker.mc1120.entity.MCEntityCreature;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.EntityAgeable;
import crafttweaker.api.entity.IEntityCreature;
import crafttweaker.mc1120.entity.MCEntityLiving;
import net.minecraft.entity.EntityCreature;
import crafttweaker.api.entity.IEntityLiving;
import crafttweaker.mc1120.entity.MCEntityLivingBase;
import net.minecraft.entity.EntityLiving;
import crafttweaker.api.entity.IEntityLivingBase;
import crafttweaker.api.entity.IEntityItem;
import crafttweaker.api.entity.IEntityXp;
import crafttweaker.mc1120.entity.MCEntity;
import crafttweaker.mc1120.entity.MCEntityThrowable;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.entity.projectile.EntityArrow;
import crafttweaker.mc1120.entity.MCEntityFishHook;
import net.minecraft.entity.projectile.EntityFishHook;
import crafttweaker.mc1120.entity.MCEntityXp;
import net.minecraft.entity.item.EntityXPOrb;
import crafttweaker.mc1120.entity.MCEntityItem;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.EntityLivingBase;
import crafttweaker.api.entity.IEntity;
import net.minecraft.entity.Entity;
import crafttweaker.mc1120.block.MCBlockState;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.world.World;
import crafttweaker.mc1120.world.MCWorld;
import net.minecraftforge.common.DimensionManager;
import crafttweaker.api.world.IWorld;
import net.minecraftforge.common.crafting.IngredientNBT;
import crafttweaker.mc1120.item.VanillaIngredient;
import crafttweaker.api.item.IngredientOr;
import java.util.Arrays;
import java.util.function.Function;
import net.minecraftforge.common.crafting.CompoundIngredient;
import net.minecraftforge.oredict.OreIngredient;
import net.minecraft.item.crafting.Ingredient;
import crafttweaker.api.item.IngredientUnknown;
import net.minecraftforge.oredict.OreDictionary;
import crafttweaker.mc1120.liquid.MCLiquidStack;
import net.minecraftforge.fluids.FluidStack;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.mc1120.block.MCSpecificBlock;
import crafttweaker.api.block.IBlockDefinition;
import crafttweaker.mc1120.block.MCWorldBlock;
import crafttweaker.api.block.IBlock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.nbt.NBTTagCompound;
import crafttweaker.mc1120.data.NBTConverter;
import crafttweaker.api.data.IData;
import net.minecraft.nbt.NBTBase;
import crafttweaker.mc1120.player.MCPlayer;
import crafttweaker.api.player.IPlayer;
import net.minecraft.entity.player.EntityPlayer;
import crafttweaker.mc1120.oredict.MCOreDictEntry;
import net.minecraft.item.Item;
import crafttweaker.mc1120.item.MCMutableItemStack;
import crafttweaker.mc1120.item.MCItemStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IMutableItemStack;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.oredict.IOreDictEntry;
import java.util.List;
import java.util.HashMap;
import crafttweaker.mc1120.block.MCBlockDefinition;
import net.minecraft.block.Block;
import crafttweaker.api.creativetabs.ICreativeTab;
import java.util.Map;
import crafttweaker.api.world.IBiome;

public class CraftTweakerMC
{
    public static final IBiome[] biomes;
    public static final Map<String, ICreativeTab> creativeTabs;
    private static final Map<Block, MCBlockDefinition> blockDefinitions;
    private static final HashMap<List, IOreDictEntry> oreDictArrays;
    
    private CraftTweakerMC() {
    }
    
    public static ItemStack getItemStack(final IItemStack item) {
        if (item == null) {
            return ItemStack.field_190927_a;
        }
        final Object internal = item.getInternal();
        if (!(internal instanceof ItemStack)) {
            CraftTweakerAPI.logError("Not a valid item stack: " + item);
            throw new IllegalArgumentException("Not a valid item stack: " + item);
        }
        return ((ItemStack)internal).func_77946_l();
    }
    
    public static ItemStack getItemStack(final IMutableItemStack item) {
        if (item == null) {
            return ItemStack.field_190927_a;
        }
        final Object internal = item.getInternal();
        if (!(internal instanceof ItemStack)) {
            CraftTweakerAPI.logError("Not a valid item stack: " + item);
            throw new IllegalArgumentException("Not a valid item stack: " + item);
        }
        return (ItemStack)internal;
    }
    
    public static ItemStack getItemStack(final IIngredient ingredient) {
        if (ingredient == null) {
            return ItemStack.field_190927_a;
        }
        final List<IItemStack> items = ingredient.getItems();
        if (items.size() != 1) {
            CraftTweakerAPI.logError("Not an ingredient with a single item: " + ingredient);
        }
        if (items.isEmpty()) {
            return ItemStack.field_190927_a;
        }
        return getItemStack(items.get(0));
    }
    
    public static IItemStack getIItemStack(final ItemStack item) {
        if (item == null || item.func_190926_b()) {
            return null;
        }
        return new MCItemStack(item);
    }
    
    public static IItemStack getIItemStackWildcardSize(final ItemStack item) {
        if (item == null || item.func_190926_b()) {
            return null;
        }
        return new MCItemStack(item, true);
    }
    
    public static IItemStack getIItemStackMutable(final ItemStack item) {
        if (item == null || item.func_190926_b()) {
            return null;
        }
        return new MCMutableItemStack(item);
    }
    
    public static IItemStack getIItemStackMutableWildcardSize(final ItemStack item) {
        if (item == null || item.func_190926_b()) {
            return null;
        }
        return new MCMutableItemStack(item, true);
    }
    
    public static IItemStack getIItemStackForMatching(final ItemStack item) {
        return getIItemStackForMatching(item, false);
    }
    
    public static IItemStack getIItemStackForMatching(final ItemStack item, final boolean wildcardSize) {
        return wildcardSize ? getIItemStackMutableWildcardSize(item) : getIItemStackMutable(item);
    }
    
    public static IItemStack getIItemStackWildcardSize(final Item item, final int meta) {
        if (item == null) {
            return null;
        }
        return new MCItemStack(new ItemStack(item, 1, meta), true);
    }
    
    public static IItemStack getIItemStackWildcard(final Item item, final int amount) {
        if (item == null) {
            return null;
        }
        return new MCItemStack(new ItemStack(item, 1, 32767));
    }
    
    public static ItemStack[] getExamples(final IIngredient ingredient) {
        final List<IItemStack> examples = ingredient.getItems();
        final ItemStack[] result = new ItemStack[examples.size()];
        for (int i = 0; i < examples.size(); ++i) {
            result[i] = getItemStack(examples.get(i));
        }
        return result;
    }
    
    public static IItemStack getItemStack(final Item item, final int amount, final int damage) {
        if (item == null) {
            return null;
        }
        return new MCItemStack(new ItemStack(item, amount, damage));
    }
    
    public static ItemStack[] getItemStacks(final IItemStack... items) {
        if (items == null) {
            return null;
        }
        final ItemStack[] output = new ItemStack[items.length];
        for (int i = 0; i < items.length; ++i) {
            if (items[i] == null) {
                output[i] = ItemStack.field_190927_a;
            }
            else {
                final Object internal = items[i].getInternal();
                if (internal instanceof ItemStack && !((ItemStack)internal).func_190926_b()) {
                    output[i] = (ItemStack)internal;
                }
            }
        }
        return output;
    }
    
    public static ItemStack[] getItemStacks(final List<IItemStack> items) {
        if (items == null) {
            return null;
        }
        final ItemStack[] output = new ItemStack[items.size()];
        for (int i = 0; i < items.size(); ++i) {
            if (items.get(i) == null) {
                output[i] = ItemStack.field_190927_a;
            }
            else {
                final Object internal = items.get(i).getInternal();
                if (internal instanceof ItemStack && !((ItemStack)internal).func_190926_b()) {
                    output[i] = (ItemStack)internal;
                }
                else {
                    CraftTweakerAPI.logError("Invalid item stack: " + items.get(i));
                }
            }
        }
        return output;
    }
    
    public static IItemStack[] getIItemStacks(final ItemStack... items) {
        if (items == null) {
            return null;
        }
        final IItemStack[] result = new IItemStack[items.length];
        for (int i = 0; i < items.length; ++i) {
            final ItemStack itemStack = items[i];
            if (itemStack != null && !itemStack.func_190926_b()) {
                result[i] = new MCItemStack(items[i]);
            }
        }
        return result;
    }
    
    public static IItemStack[] getIItemStacks(final List<ItemStack> items) {
        if (items == null) {
            return null;
        }
        final IItemStack[] result = new IItemStack[items.size()];
        for (int i = 0; i < result.length; ++i) {
            final ItemStack itemStack = items.get(i);
            if (itemStack != null && !itemStack.func_190926_b()) {
                result[i] = new MCItemStack(itemStack);
            }
        }
        return result;
    }
    
    public static IOreDictEntry getOreDict(final String name) {
        return new MCOreDictEntry(name);
    }
    
    public static IPlayer getIPlayer(final EntityPlayer player) {
        if (player == null) {
            return null;
        }
        return new MCPlayer(player);
    }
    
    public static EntityPlayer getPlayer(final IPlayer player) {
        if (player == null) {
            return null;
        }
        if (!(player instanceof MCPlayer)) {
            CraftTweakerAPI.logError("Invalid player: " + player);
            return null;
        }
        return ((MCPlayer)player).getInternal();
    }
    
    public static IData getIData(final NBTBase nbt) {
        if (nbt == null) {
            return null;
        }
        return NBTConverter.from(nbt, true);
    }
    
    public static IData getIDataModifyable(final NBTBase nbt) {
        if (nbt == null) {
            return null;
        }
        return NBTConverter.from(nbt, false);
    }
    
    public static NBTBase getNBT(final IData data) {
        if (data == null) {
            return null;
        }
        return NBTConverter.from(data);
    }
    
    public static NBTTagCompound getNBTCompound(final IData data) {
        if (data == null) {
            return null;
        }
        return (NBTTagCompound)NBTConverter.from(data);
    }
    
    public static IBlock getBlock(final IBlockAccess blocks, final int x, final int y, final int z) {
        return new MCWorldBlock(blocks, x, y, z);
    }
    
    public static IBlockDefinition getBlockDefinition(final Block block) {
        if (!CraftTweakerMC.blockDefinitions.containsKey(block)) {
            CraftTweakerMC.blockDefinitions.put(block, new MCBlockDefinition(block));
        }
        return CraftTweakerMC.blockDefinitions.get(block);
    }
    
    public static IBlock getBlockAnyMeta(final Block block) {
        if (block == null) {
            return null;
        }
        return new MCSpecificBlock(block, 32767);
    }
    
    public static IBlock getBlock(final Block block, final int meta) {
        if (block == null) {
            return null;
        }
        return new MCSpecificBlock(block, meta);
    }
    
    public static Block getBlock(final IItemStack itemStack) {
        if (itemStack == null) {
            return null;
        }
        return ((MCBlockDefinition)itemStack.asBlock().getDefinition()).getInternalBlock();
    }
    
    public static Block getBlock(final IBlock block) {
        if (block == null) {
            return null;
        }
        return ((MCBlockDefinition)block.getDefinition()).getInternalBlock();
    }
    
    public static Block getBlock(final IBlockDefinition blockDefinition) {
        if (blockDefinition instanceof MCBlockDefinition) {
            return ((MCBlockDefinition)blockDefinition).getInternalBlock();
        }
        final Object block = blockDefinition.getInternal();
        return (block instanceof Block) ? ((Block)block) : null;
    }
    
    public static FluidStack getLiquidStack(final ILiquidStack stack) {
        if (stack == null) {
            return null;
        }
        return (FluidStack)stack.getInternal();
    }
    
    public static FluidStack[] getLiquidStacks(final ILiquidStack[] stacks) {
        if (stacks == null) {
            return null;
        }
        final FluidStack[] res = new FluidStack[stacks.length];
        for (int i = 0; i < stacks.length; ++i) {
            final ILiquidStack liquidStack = stacks[i];
            res[i] = getLiquidStack(liquidStack);
        }
        return res;
    }
    
    public static ILiquidStack getILiquidStack(final FluidStack stack) {
        if (stack == null) {
            return null;
        }
        return new MCLiquidStack(stack);
    }
    
    public static IOreDictEntry getOreDictEntryFromArray(final List array) {
        if (!CraftTweakerMC.oreDictArrays.containsKey(array)) {
            for (final String ore : OreDictionary.getOreNames()) {
                if (OreDictionary.getOres(ore) == array) {
                    CraftTweakerMC.oreDictArrays.put(array, CraftTweakerAPI.oreDict.get(ore));
                }
            }
        }
        return CraftTweakerMC.oreDictArrays.get(array);
    }
    
    public static IIngredient getIIngredient(final Object ingredient) {
        if (ingredient == null) {
            return null;
        }
        if (ingredient instanceof String) {
            return CraftTweakerAPI.oreDict.get((String)ingredient);
        }
        if (ingredient instanceof Item) {
            return getIItemStack(new ItemStack((Item)ingredient, 1, 0));
        }
        if (ingredient instanceof ItemStack) {
            return getIItemStack((ItemStack)ingredient);
        }
        if (ingredient instanceof List) {
            final IOreDictEntry entry = getOreDictEntryFromArray((List)ingredient);
            if (entry == null) {
                return IngredientUnknown.INSTANCE;
            }
            return entry;
        }
        else {
            if (ingredient instanceof FluidStack) {
                return new MCLiquidStack((FluidStack)ingredient);
            }
            if (!(ingredient instanceof Ingredient)) {
                throw new IllegalArgumentException("Not a valid ingredient: " + ingredient);
            }
            if (ingredient instanceof OreIngredient) {
                return getOreDict((OreIngredient)ingredient);
            }
            if (ingredient instanceof CompoundIngredient) {
                return mergeIngredients((IIngredient[])((CompoundIngredient)ingredient).getChildren().stream().map(CraftTweakerMC::getIIngredient).toArray(IIngredient[]::new));
            }
            final ItemStack[] matchingStacks = ((Ingredient)ingredient).field_193371_b;
            if (ingredient == Ingredient.field_193370_a || matchingStacks.length <= 0 || ((Ingredient)ingredient).apply(ItemStack.field_190927_a)) {
                return null;
            }
            return mergeIngredients((IIngredient[])getIItemStacks(matchingStacks));
        }
    }
    
    public static IIngredient mergeIngredients(final IIngredient... ingredients) {
        if (ingredients == null || ingredients.length == 0) {
            return null;
        }
        final IIngredient[] objects = Arrays.stream(ingredients).filter(i -> i != IngredientUnknown.INSTANCE).toArray(IIngredient[]::new);
        if (objects.length == 0) {
            return null;
        }
        if (objects.length == 1) {
            return objects[0];
        }
        return new IngredientOr(objects);
    }
    
    public static Ingredient getIngredient(final IIngredient ingredient) {
        if (ingredient == null) {
            return Ingredient.field_193370_a;
        }
        if (ingredient instanceof IOreDictEntry) {
            return (Ingredient)new OreIngredient(((IOreDictEntry)ingredient).getName());
        }
        if (!(ingredient instanceof IItemStack)) {
            return new VanillaIngredient(ingredient);
        }
        if (((IItemStack)ingredient).hasTag() && ((IItemStack)ingredient).getMatchTagExact()) {
            return (Ingredient)new IngredientNBT(getItemStack(ingredient)) {};
        }
        return Ingredient.func_193369_a(new ItemStack[] { getItemStack((IItemStack)ingredient) });
    }
    
    private static IOreDictEntry getOreDict(final OreIngredient oreIngredient) {
        return MCOreDictEntry.getFromIngredient(oreIngredient);
    }
    
    public static IWorld getWorldByID(final int id) {
        return new MCWorld((World)DimensionManager.getWorld(id));
    }
    
    public static IWorld getIWorld(final World world) {
        return (world == null) ? null : new MCWorld(world);
    }
    
    public static World getWorld(final IWorld world) {
        return (world == null) ? null : ((World)world.getInternal());
    }
    
    public static boolean matches(final IItemStack iitem, final ItemStack stack, final boolean wildcardsize) {
        ItemStack internal = ItemStack.field_190927_a;
        if (iitem != null) {
            internal = (ItemStack)iitem.getInternal();
            if (stack.func_77942_o()) {
                return matchesExact(iitem, stack);
            }
        }
        return !internal.func_190926_b() && !stack.func_190926_b() && internal.func_77973_b() == stack.func_77973_b() && (wildcardsize || internal.func_190916_E() >= stack.func_190916_E()) && (stack.func_77952_i() == 32767 || stack.func_77952_i() == internal.func_77952_i() || (!stack.func_77981_g() && !stack.func_77973_b().func_77645_m()));
    }
    
    public static boolean matches(final IItemStack iitem, final ItemStack stack) {
        return matches(iitem, stack, true);
    }
    
    public static boolean matchesExact(final IItemStack item, final ItemStack stack) {
        final ItemStack internal = getItemStack(item);
        if (internal.func_77978_p() != null && stack.func_77978_p() == null) {
            return false;
        }
        if (internal.func_77978_p() == null && stack.func_77978_p() != null) {
            return false;
        }
        if (internal.func_77978_p() == null) {
            return stack.func_77973_b() == internal.func_77973_b() && (internal.func_77960_j() == 32767 || stack.func_77960_j() == internal.func_77960_j());
        }
        if (internal.func_77978_p().func_150296_c().equals(stack.func_77978_p().func_150296_c())) {
            for (final String s : internal.func_77978_p().func_150296_c()) {
                if (!internal.func_77978_p().func_74781_a(s).equals((Object)stack.func_77978_p().func_74781_a(s))) {
                    return false;
                }
            }
        }
        return stack.func_77973_b() == internal.func_77973_b() && (internal.func_77960_j() == 32767 || stack.func_77960_j() == internal.func_77960_j());
    }
    
    public static crafttweaker.api.block.IBlockState getBlockState(final IBlockState block) {
        return (block == null) ? null : new MCBlockState(block);
    }
    
    public static IBlockState getBlockState(final crafttweaker.api.block.IBlockState block) {
        return (block == null) ? null : ((IBlockState)block.getInternal());
    }
    
    public static IEntity getIEntity(final Entity entity) {
        if (entity == null) {
            return null;
        }
        if (entity instanceof EntityLivingBase) {
            return getIEntityLivingBase((EntityLivingBase)entity);
        }
        if (entity instanceof EntityItem) {
            return new MCEntityItem((EntityItem)entity);
        }
        if (entity instanceof EntityXPOrb) {
            return new MCEntityXp((EntityXPOrb)entity);
        }
        if (entity instanceof EntityFishHook) {
            return new MCEntityFishHook((EntityFishHook)entity);
        }
        if (entity instanceof EntityArrow) {
            return getIEntityArrow((EntityArrow)entity);
        }
        if (entity instanceof EntityThrowable) {
            return new MCEntityThrowable((EntityThrowable)entity);
        }
        return new MCEntity(entity);
    }
    
    public static IEntityXp getIEntityXp(final EntityXPOrb entityXPOrb) {
        return (entityXPOrb == null) ? null : new MCEntityXp(entityXPOrb);
    }
    
    public static IEntityItem getIEntityItem(final EntityItem entityItem) {
        return (entityItem == null) ? null : new MCEntityItem(entityItem);
    }
    
    public static Entity getEntity(final IEntity entity) {
        return (entity == null) ? null : ((Entity)entity.getInternal());
    }
    
    public static IEntityLivingBase getIEntityLivingBase(final EntityLivingBase entityLivingBase) {
        if (entityLivingBase == null) {
            return null;
        }
        if (entityLivingBase instanceof EntityPlayer) {
            return getIPlayer((EntityPlayer)entityLivingBase);
        }
        if (entityLivingBase instanceof EntityLiving) {
            return getIEntityLiving((EntityLiving)entityLivingBase);
        }
        return new MCEntityLivingBase(entityLivingBase);
    }
    
    public static IEntityLiving getIEntityLiving(final EntityLiving entityLiving) {
        if (entityLiving == null) {
            return null;
        }
        if (entityLiving instanceof EntityCreature) {
            return getIEntityCreature((EntityCreature)entityLiving);
        }
        return new MCEntityLiving(entityLiving);
    }
    
    public static IEntityCreature getIEntityCreature(final EntityCreature entityCreature) {
        if (entityCreature == null) {
            return null;
        }
        if (entityCreature instanceof EntityAgeable) {
            return getIEntityAgeable((EntityAgeable)entityCreature);
        }
        if (entityCreature instanceof EntityMob) {
            return getIEntityMob((EntityMob)entityCreature);
        }
        return new MCEntityCreature(entityCreature);
    }
    
    public static IEntityAgeable getIEntityAgeable(final EntityAgeable entityAgeable) {
        if (entityAgeable == null) {
            return null;
        }
        if (entityAgeable instanceof EntityAnimal) {
            return getIEntityAnimal((EntityAnimal)entityAgeable);
        }
        return new MCEntityAgeable(entityAgeable);
    }
    
    public static IEntityAnimal getIEntityAnimal(final EntityAnimal entityAnimal) {
        return (entityAnimal == null) ? null : new MCEntityAnimal(entityAnimal);
    }
    
    public static IEntityMob getIEntityMob(final EntityMob entityMob) {
        return (entityMob == null) ? null : new MCEntityMob(entityMob);
    }
    
    public static IBlockPos getIBlockPos(final BlockPos pos) {
        return (pos == null) ? null : new MCBlockPos(pos);
    }
    
    public static BlockPos getBlockPos(final IBlockPos pos) {
        return (pos == null) ? null : ((BlockPos)pos.getInternal());
    }
    
    public static ITeam getITeam(final Team team) {
        return (team == null) ? null : new MCTeam(team);
    }
    
    public static Team getTeam(final ITeam team) {
        return (team == null) ? null : ((Team)team.getInternal());
    }
    
    public static IDamageSource getIDamageSource(final DamageSource source) {
        return (source == null) ? null : new MCDamageSource(source);
    }
    
    public static DamageSource getDamageSource(final IDamageSource source) {
        return (source == null) ? null : ((DamageSource)source.getInternal());
    }
    
    public static IMaterial getIMaterial(final Material material) {
        return (material == null) ? null : new MCMaterial(material);
    }
    
    public static Material getMaterial(final IMaterial material) {
        return (material == null) ? null : ((Material)material.getInternal());
    }
    
    public static EntityAnimal getEntityAnimal(final IEntityAnimal entityAnimal) {
        return (entityAnimal == null) ? null : ((EntityAnimal)entityAnimal.getInternal());
    }
    
    public static IEntityEquipmentSlot getIEntityEquipmentSlot(final EntityEquipmentSlot slot) {
        return (slot == null) ? null : new MCEntityEquipmentSlot(slot);
    }
    
    public static EntityEquipmentSlot getEntityEquipmentSlot(final IEntityEquipmentSlot slot) {
        return (slot == null) ? null : ((EntityEquipmentSlot)slot.getInternal());
    }
    
    public static EntityLivingBase getEntityLivingBase(final IEntityLivingBase entityLivingBase) {
        return (entityLivingBase == null) ? null : ((EntityLivingBase)entityLivingBase.getInternal());
    }
    
    public static IPotion getIPotion(final Potion potion) {
        return (potion == null) ? null : new MCPotion(potion);
    }
    
    public static Potion getPotion(final IPotion potion) {
        return (potion == null) ? null : ((Potion)potion.getInternal());
    }
    
    public static IPotionEffect getIPotionEffect(final PotionEffect potionEffect) {
        return (potionEffect == null) ? null : new MCPotionEffect(potionEffect);
    }
    
    public static PotionEffect getPotionEffect(final IPotionEffect potionEffect) {
        return (potionEffect == null) ? null : ((PotionEffect)potionEffect.getInternal());
    }
    
    public static IIngredient[] getIIngredients(final List<Ingredient> ingredientList) {
        if (ingredientList == null) {
            return new IIngredient[0];
        }
        final IIngredient[] out = new IIngredient[ingredientList.size()];
        for (int index = 0; index < out.length; ++index) {
            out[index] = getIIngredient(ingredientList.get(index));
        }
        return out;
    }
    
    public static EntityItem getEntityItem(final IEntityItem entityItem) {
        return (entityItem == null) ? null : ((EntityItem)entityItem.getInternal());
    }
    
    public static IRayTraceResult getIRayTraceResult(final RayTraceResult rayTraceResult) {
        return (rayTraceResult == null) ? null : new MCRayTraceResult(rayTraceResult);
    }
    
    public static RayTraceResult getRayTraceResult(final IRayTraceResult rayTraceResult) {
        return (rayTraceResult == null) ? null : ((RayTraceResult)rayTraceResult.getInternal());
    }
    
    public static IContainer getIContainer(final Container container) {
        return (container == null) ? null : new MCContainer(container);
    }
    
    public static Container getContainer(final IContainer container) {
        return (container == null) ? null : ((Container)container.getInternal());
    }
    
    public static IFacing getIFacing(final EnumFacing sideHit) {
        return (sideHit == null) ? null : new MCFacing(sideHit);
    }
    
    public static CreativeTabs getCreativeTabs(final ICreativeTab tab) {
        return (tab == null) ? null : ((CreativeTabs)tab.getInternal());
    }
    
    public static net.minecraft.command.ICommandSender getICommandSender(final ICommandSender sender) {
        return (sender == null) ? null : ((net.minecraft.command.ICommandSender)sender.getInternal());
    }
    
    public static ICommandSender getICommandSender(final net.minecraft.command.ICommandSender sender) {
        if (sender instanceof Entity) {
            return getIEntity((Entity)sender);
        }
        return (sender == null) ? null : new MCCommandSender(sender);
    }
    
    public static crafttweaker.api.command.ICommand getICommand(final ICommand iCommand) {
        return (iCommand == null) ? null : new MCCommand(iCommand);
    }
    
    public static ICommand getICommand(final crafttweaker.api.command.ICommand command) {
        return (command == null) ? null : ((ICommand)command.getInternal());
    }
    
    public static MinecraftServer getMCServer(final IServer server) {
        return (server == null) ? null : ((MinecraftServer)server.getInternal());
    }
    
    public static Vec3d getVec3d(final IVector3d vector3d) {
        return (vector3d == null) ? null : ((Vec3d)vector3d.getInternal());
    }
    
    public static IVector3d getIVector3d(final Vec3d vec3d) {
        return (vec3d == null) ? null : new MCVector3d(vec3d);
    }
    
    public static List<IItemStack> getIItemStackList(final List<ItemStack> items) {
        final List<IItemStack> out = new ArrayList<IItemStack>();
        if (items == null || items.isEmpty()) {
            return out;
        }
        for (final ItemStack itemStack : items) {
            final IItemStack stack = getIItemStack(itemStack);
            if (stack != null) {
                out.add(stack);
            }
        }
        return out;
    }
    
    public static List<IItemStack> getIItemStacks(final Collection<ItemStack> items) {
        final List<IItemStack> convertedOutputs = new ArrayList<IItemStack>();
        if (items != null && !items.isEmpty()) {
            for (final ItemStack itemStack : items) {
                final IItemStack stack = getIItemStack(itemStack);
                if (stack != null && !stack.isEmpty()) {
                    convertedOutputs.add(stack);
                }
            }
        }
        return convertedOutputs;
    }
    
    public static List<WeightedItemStack> getWeightedItemStackList(final List<ItemStack> items) {
        final List<WeightedItemStack> out = new ArrayList<WeightedItemStack>();
        if (items == null || items.isEmpty()) {
            return out;
        }
        for (final ItemStack itemStack : items) {
            final IItemStack stack = getIItemStack(itemStack);
            if (stack != null) {
                out.add(new WeightedItemStack(stack, 100.0f));
            }
        }
        return out;
    }
    
    public static Fluid getFluid(final ILiquidDefinition liquidDefinition) {
        return (liquidDefinition == null) ? null : ((Fluid)liquidDefinition.getInternal());
    }
    
    public static ILiquidDefinition getILiquidDefinition(final Fluid fluid) {
        return (fluid == null) ? null : new MCLiquidDefinition(fluid);
    }
    
    public static Biome getBiome(final IBiome biome) {
        return (biome == null) ? null : ((biome instanceof MCBiome) ? ((MCBiome)biome).getInternal() : Biome.field_185377_q.func_82594_a((Object)new ResourceLocation(biome.getId())));
    }
    
    public static IExplosion getIExplosion(final Explosion explosion) {
        return (explosion == null) ? null : new MCExplosion(explosion);
    }
    
    public static Explosion getExplosion(final IExplosion explosion) {
        return (explosion instanceof MCExplosion) ? ((Explosion)explosion.getInternal()) : null;
    }
    
    public static IEntityFishHook getIEntityFishHook(final EntityFishHook entity) {
        return (entity == null) ? null : new MCEntityFishHook(entity);
    }
    
    public static AttributeModifier getAttributeModifier(final IEntityAttributeModifier modifier) {
        return (modifier == null) ? null : ((AttributeModifier)modifier.getInternal());
    }
    
    public static IEntityAttributeModifier getIEntityAttributeModifier(final AttributeModifier modifier) {
        return (modifier == null) ? null : new MCEntityAttributeModifier(modifier);
    }
    
    public static IEntityArrow getIEntityArrow(final EntityArrow entity) {
        if (entity == null) {
            return null;
        }
        if (entity instanceof EntityTippedArrow) {
            return new MCEntityArrowTipped((EntityTippedArrow)entity);
        }
        return new MCEntityArrow(entity);
    }
    
    public static IEntityArrowTipped getIEntityArrowTipped(final EntityTippedArrow entity) {
        return (entity == null) ? null : new MCEntityArrowTipped(entity);
    }
    
    public static IEntityThrowable getIEntityThrowable(final EntityThrowable entity) {
        return (entity == null) ? null : new MCEntityThrowable(entity);
    }
    
    public static IPotionEffect[] getIPotionEffects(final List<PotionEffect> potionEffects) {
        if (potionEffects == null) {
            return null;
        }
        final IPotionEffect[] result = new IPotionEffect[potionEffects.size()];
        for (int i = 0; i < result.length; ++i) {
            final PotionEffect potionEffect = potionEffects.get(i);
            if (potionEffect != null) {
                result[i] = new MCPotionEffect(potionEffect);
            }
        }
        return result;
    }
    
    public static PotionType getPotionType(final IPotionType potionType) {
        return (potionType == null) ? null : ((PotionType)potionType.getInternal());
    }
    
    public static IPotionType getIPotionType(final PotionType potionType) {
        return (potionType == null) ? null : new MCPotionType(potionType);
    }
    
    public static AxisAlignedBB getAxisAlignedBB(final IAxisAlignedBB aabb) {
        return (aabb == null) ? null : ((AxisAlignedBB)aabb.getInternal());
    }
    
    public static IAxisAlignedBB getIAxisAlignedBB(final AxisAlignedBB aabb) {
        return (aabb == null) ? null : new MCAxisAlignedBB(aabb);
    }
    
    public static IEntityAttribute getIEntityAttribute(final IAttribute attribute) {
        return (attribute == null) ? null : new MCEntityAttribute(attribute);
    }
    
    public static IEntityAttributeInstance getIEntityAttributeInstance(final IAttributeInstance attribute) {
        return (attribute == null) ? null : new MCEntityAttributeInstance(attribute);
    }
    
    public static EnumHand getHand(final IEntityEquipmentSlot hand) {
        if (hand == null) {
            return null;
        }
        switch (getEntityEquipmentSlot(hand)) {
            case MAINHAND: {
                return EnumHand.MAIN_HAND;
            }
            case OFFHAND: {
                return EnumHand.OFF_HAND;
            }
            default: {
                return null;
            }
        }
    }
    
    public static IEntityEquipmentSlot getIEntityEquipmentSlot(final EnumHand hand) {
        if (hand == null) {
            return null;
        }
        switch (hand) {
            case MAIN_HAND: {
                return ExpandEntityEquipmentSlot.mainHand();
            }
            case OFF_HAND: {
                return ExpandEntityEquipmentSlot.offhand();
            }
            default: {
                return null;
            }
        }
    }
    
    public static EnumFacing getFacing(final IFacing facing) {
        return (facing == null) ? null : ((EnumFacing)facing.getInternal());
    }
    
    public static Item getItem(final IItemDefinition itemDefinition) {
        return (itemDefinition == null) ? null : ((Item)itemDefinition.getInternal());
    }
    
    public static BiomeDictionary.Type getBiomeType(final IBiomeType biomeType) {
        return (biomeType == null) ? null : ((BiomeDictionary.Type)biomeType.getInternal());
    }
    
    public static IStyle getIStyle(final Style style) {
        return (style == null) ? null : new MCStyle(style);
    }
    
    public static Style getStyle(final IStyle style) {
        return (style == null) ? null : ((Style)style.getInternal());
    }
    
    public static crafttweaker.api.text.ITextComponent getITextComponent(final ITextComponent textComponent) {
        return (textComponent == null) ? null : new MCTextComponent(textComponent);
    }
    
    public static ITextComponent getITextComponent(final crafttweaker.api.text.ITextComponent textComponent) {
        return (textComponent == null) ? null : ((ITextComponent)textComponent.getInternal());
    }
    
    public static crafttweaker.api.dispenser.IBlockSource getBlockSource(final IBlockSource blockSource) {
        return (blockSource == null) ? null : new MCBlockSource(blockSource);
    }
    
    public static IBlockSource getBlockSource(final crafttweaker.api.dispenser.IBlockSource blockSource) {
        return (blockSource == null) ? null : ((IBlockSource)blockSource.getInternal());
    }
    
    static {
        creativeTabs = new HashMap<String, ICreativeTab>();
        blockDefinitions = new HashMap<Block, MCBlockDefinition>();
        oreDictArrays = new HashMap<List, IOreDictEntry>();
        biomes = new IBiome[Biome.field_185377_q.func_148742_b().size()];
        for (int i = 0; i < Biome.field_185377_q.func_148742_b().size(); ++i) {
            if (Biome.field_185377_q.func_148754_a(i) != null) {
                CraftTweakerMC.biomes[i] = new MCBiome((Biome)Biome.field_185377_q.func_148754_a(i));
            }
        }
        for (final CreativeTabs tab : CreativeTabs.field_78032_a) {
            if (tab != null) {
                final String label = tab.field_78034_o;
                CraftTweakerMC.creativeTabs.put(label, new MCCreativeTab(tab, label));
            }
        }
    }
}
