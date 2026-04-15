// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import net.minecraft.world.World;
import net.minecraft.world.storage.MapData;
import net.minecraft.world.storage.MapDecoration;
import net.minecraft.item.ItemMap;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.api.tool.ExcavatorHandler;
import blusunrize.immersiveengineering.api.DimensionChunkCoords;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.init.Items;
import java.util.Random;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.entity.IMerchant;
import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.api.tool.BulletHandler;
import net.minecraft.item.EnumRarity;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.world.gen.structure.MapGenStructureIO;
import blusunrize.immersiveengineering.common.world.VillageEngineersHouse;
import blusunrize.immersiveengineering.common.Config;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.registry.VillagerRegistry;

public class IEVillagerHandler
{
    private static final VillagerRegistry VILLAGER_REGISTRY;
    public static VillagerRegistry.VillagerProfession PROF_ENGINEER;
    @GameRegistry.ObjectHolder("minecraft:librarian")
    public static final VillagerRegistry.VillagerProfession LIBRARIAN;
    
    public static void initIEVillagerHouse() {
        if (!Config.IEConfig.villagerHouse) {
            return;
        }
        IEVillagerHandler.VILLAGER_REGISTRY.registerVillageCreationHandler((VillagerRegistry.IVillageCreationHandler)new VillageEngineersHouse.VillageManager());
        MapGenStructureIO.func_143031_a((Class)VillageEngineersHouse.class, "immersiveengineering:EngineersHouse");
    }
    
    public static void initIEVillagerTrades() {
        if (!Config.IEConfig.enableVillagers) {
            return;
        }
        IEVillagerHandler.PROF_ENGINEER = new VillagerRegistry.VillagerProfession("immersiveengineering:engineer", "immersiveengineering:textures/models/villager_engineer.png", "immersiveengineering:textures/models/villager_engineer_zombie.png");
        ForgeRegistries.VILLAGER_PROFESSIONS.register((IForgeRegistryEntry)IEVillagerHandler.PROF_ENGINEER);
        if (IEVillagerHandler.LIBRARIAN != null) {
            IEVillagerHandler.LIBRARIAN.getCareer(1).addTrade(4, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new OreveinMapForEmeralds() });
        }
        final VillagerRegistry.VillagerCareer career_engineer = new VillagerRegistry.VillagerCareer(IEVillagerHandler.PROF_ENGINEER, "immersiveengineering.engineer");
        career_engineer.addTrade(1, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EmeraldForItemstack(new ItemStack((Item)IEContent.itemMaterial, 1, 0), new EntityVillager.PriceInfo(8, 16)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Block)IEContent.blockWoodenDecoration, 1, 1), new EntityVillager.PriceInfo(-10, -6)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Block)IEContent.blockClothDevice, 1, 1), new EntityVillager.PriceInfo(-3, -1)) });
        career_engineer.addTrade(2, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EmeraldForItemstack(new ItemStack((Item)IEContent.itemMaterial, 1, 1), new EntityVillager.PriceInfo(2, 6)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Block)IEContent.blockMetalDecoration1, 1, 1), new EntityVillager.PriceInfo(-8, -4)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Block)IEContent.blockMetalDecoration1, 1, 5), new EntityVillager.PriceInfo(-8, -4)) });
        career_engineer.addTrade(3, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EmeraldForItemstack(new ItemStack((Item)IEContent.itemMaterial, 1, 2), new EntityVillager.PriceInfo(2, 6)), (EntityVillager.ITradeList)new EmeraldForItemstack(new ItemStack((Item)IEContent.itemMaterial, 1, 7), new EntityVillager.PriceInfo(4, 8)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Block)IEContent.blockStoneDecoration, 1, 5), new EntityVillager.PriceInfo(-6, -2)) });
        career_engineer.addTrade(4, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new OreveinMapForEmeralds() });
        final VillagerRegistry.VillagerCareer career_machinist = new VillagerRegistry.VillagerCareer(IEVillagerHandler.PROF_ENGINEER, "immersiveengineering.machinist");
        career_machinist.addTrade(1, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EmeraldForItemstack(new ItemStack((Item)IEContent.itemMaterial, 1, 6), new EntityVillager.PriceInfo(8, 16)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemTool, 1, 0), new EntityVillager.PriceInfo(4, 7)) });
        career_machinist.addTrade(2, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EmeraldForItemstack(new ItemStack((Item)IEContent.itemMetal, 1, 0), new EntityVillager.PriceInfo(4, 6)), (EntityVillager.ITradeList)new EmeraldForItemstack(new ItemStack((Item)IEContent.itemMetal, 1, 1), new EntityVillager.PriceInfo(4, 6)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemMaterial, 1, 9), new EntityVillager.PriceInfo(1, 3)) });
        career_machinist.addTrade(3, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemToolbox, 1, 0), new EntityVillager.PriceInfo(6, 8)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemMaterial, 1, 10), new EntityVillager.PriceInfo(1, 3)) });
        career_machinist.addTrade(4, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemDrillhead, 1, 1), new EntityVillager.PriceInfo(28, 40)), (EntityVillager.ITradeList)new ItemstackForEmerald(IEContent.itemEarmuffs, new EntityVillager.PriceInfo(4, 9)) });
        career_machinist.addTrade(5, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemDrillhead, 1, 0), new EntityVillager.PriceInfo(32, 48)), (EntityVillager.ITradeList)new ItemstackForEmerald(BlueprintCraftingRecipe.getTypedBlueprint("electrode"), new EntityVillager.PriceInfo(12, 24)) });
        final VillagerRegistry.VillagerCareer career_electrician = new VillagerRegistry.VillagerCareer(IEVillagerHandler.PROF_ENGINEER, "immersiveengineering.electrician");
        career_electrician.addTrade(1, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EmeraldForItemstack(new ItemStack((Item)IEContent.itemMaterial, 1, 20), new EntityVillager.PriceInfo(8, 16)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemTool, 1, 1), new EntityVillager.PriceInfo(4, 7)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemWireCoil, 1, 0), new EntityVillager.PriceInfo(-4, -2)) });
        career_electrician.addTrade(2, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EmeraldForItemstack(new ItemStack((Item)IEContent.itemMaterial, 1, 21), new EntityVillager.PriceInfo(6, 12)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemTool, 1, 2), new EntityVillager.PriceInfo(4, 7)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemWireCoil, 1, 1), new EntityVillager.PriceInfo(-4, -1)) });
        career_electrician.addTrade(3, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EmeraldForItemstack(new ItemStack((Item)IEContent.itemMaterial, 1, 22), new EntityVillager.PriceInfo(4, 8)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemWireCoil, 1, 2), new EntityVillager.PriceInfo(-2, -1)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemToolUpgrades, 1, 6), new EntityVillager.PriceInfo(8, 12)) });
        career_electrician.addTrade(4, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemToolUpgrades, 1, 9), new EntityVillager.PriceInfo(8, 12)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemFluorescentTube), new EntityVillager.PriceInfo(8, 12)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemsFaradaySuit[0]), new EntityVillager.PriceInfo(5, 7)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemsFaradaySuit[1]), new EntityVillager.PriceInfo(9, 11)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemsFaradaySuit[2]), new EntityVillager.PriceInfo(5, 7)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemsFaradaySuit[3]), new EntityVillager.PriceInfo(11, 15)) });
        final VillagerRegistry.VillagerCareer career_outfitter = new VillagerRegistry.VillagerCareer(IEVillagerHandler.PROF_ENGINEER, "immersiveengineering.outfitter");
        final ItemStack bag_common = new ItemStack((Item)IEContent.itemShaderBag);
        ItemNBTHelper.setString(bag_common, "rarity", EnumRarity.COMMON.toString());
        final ItemStack bag_uncommon = new ItemStack((Item)IEContent.itemShaderBag);
        ItemNBTHelper.setString(bag_uncommon, "rarity", EnumRarity.UNCOMMON.toString());
        final ItemStack bag_rare = new ItemStack((Item)IEContent.itemShaderBag);
        ItemNBTHelper.setString(bag_rare, "rarity", EnumRarity.RARE.toString());
        career_outfitter.addTrade(1, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new ItemstackForEmerald(bag_common, new EntityVillager.PriceInfo(8, 16)) });
        career_outfitter.addTrade(2, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new ItemstackForEmerald(bag_uncommon, new EntityVillager.PriceInfo(12, 20)) });
        career_outfitter.addTrade(3, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new ItemstackForEmerald(bag_rare, new EntityVillager.PriceInfo(16, 24)) });
        final VillagerRegistry.VillagerCareer career_gunsmith = new VillagerRegistry.VillagerCareer(IEVillagerHandler.PROF_ENGINEER, "immersiveengineering.gunsmith");
        career_gunsmith.addTrade(1, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EmeraldForItemstack(BulletHandler.emptyCasing, new EntityVillager.PriceInfo(6, 12)), (EntityVillager.ITradeList)new EmeraldForItemstack(BulletHandler.emptyShell, new EntityVillager.PriceInfo(6, 12)), (EntityVillager.ITradeList)new ItemstackForEmerald(new ItemStack((Item)IEContent.itemMaterial, 1, 13), new EntityVillager.PriceInfo(2, 4)) });
        career_gunsmith.addTrade(2, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new ItemstackForEmerald(BlueprintCraftingRecipe.getTypedBlueprint("bullet"), new EntityVillager.PriceInfo(3, 6)), (EntityVillager.ITradeList)new ItemstackForEmerald(BulletHandler.getBulletStack("casull"), new EntityVillager.PriceInfo(-4, -2)), (EntityVillager.ITradeList)new RevolverPieceForEmeralds() });
        career_gunsmith.addTrade(3, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new RevolverPieceForEmeralds(), (EntityVillager.ITradeList)new ItemstackForEmerald(BulletHandler.getBulletStack("buckshot"), new EntityVillager.PriceInfo(-6, -2)), (EntityVillager.ITradeList)new ItemstackForEmerald(BulletHandler.getBulletStack("flare"), new EntityVillager.PriceInfo(-2, -1)), (EntityVillager.ITradeList)new ItemstackForEmerald(BlueprintCraftingRecipe.getTypedBlueprint("specialBullet"), new EntityVillager.PriceInfo(5, 9)) });
        career_gunsmith.addTrade(4, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new RevolverPieceForEmeralds(), (EntityVillager.ITradeList)new ItemstackForEmerald(BulletHandler.getBulletStack("silver"), new EntityVillager.PriceInfo(-4, -1)), (EntityVillager.ITradeList)new ItemstackForEmerald(BulletHandler.getBulletStack("he"), new EntityVillager.PriceInfo(2, 4)) });
        career_gunsmith.addTrade(5, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new RevolverPieceForEmeralds(), (EntityVillager.ITradeList)new RevolverPieceForEmeralds(), (EntityVillager.ITradeList)new RevolverPieceForEmeralds() });
    }
    
    static {
        VILLAGER_REGISTRY = VillagerRegistry.instance();
        LIBRARIAN = null;
    }
    
    private static class EmeraldForItemstack implements EntityVillager.ITradeList
    {
        public ItemStack buyingItem;
        public EntityVillager.PriceInfo buyAmounts;
        
        public EmeraldForItemstack(@Nonnull final ItemStack item, @Nonnull final EntityVillager.PriceInfo buyAmounts) {
            this.buyingItem = item;
            this.buyAmounts = buyAmounts;
        }
        
        public void func_190888_a(final IMerchant merchant, final MerchantRecipeList recipeList, final Random random) {
            recipeList.add((Object)new MerchantRecipe(Utils.copyStackWithAmount(this.buyingItem, this.buyAmounts.func_179412_a(random)), Items.field_151166_bC));
        }
    }
    
    private static class ItemstackForEmerald implements EntityVillager.ITradeList
    {
        public ItemStack sellingItem;
        public EntityVillager.PriceInfo priceInfo;
        
        public ItemstackForEmerald(final Item par1Item, final EntityVillager.PriceInfo priceInfo) {
            this.sellingItem = new ItemStack(par1Item);
            this.priceInfo = priceInfo;
        }
        
        public ItemstackForEmerald(final ItemStack stack, final EntityVillager.PriceInfo priceInfo) {
            this.sellingItem = stack;
            this.priceInfo = priceInfo;
        }
        
        public void func_190888_a(final IMerchant merchant, final MerchantRecipeList recipeList, final Random random) {
            int i = 1;
            if (this.priceInfo != null) {
                i = this.priceInfo.func_179412_a(random);
            }
            ItemStack itemstack;
            ItemStack itemstack2;
            if (i < 0) {
                itemstack = new ItemStack(Items.field_151166_bC);
                itemstack2 = Utils.copyStackWithAmount(this.sellingItem, -i);
            }
            else {
                itemstack = new ItemStack(Items.field_151166_bC, i, 0);
                itemstack2 = Utils.copyStackWithAmount(this.sellingItem, 1);
            }
            recipeList.add((Object)new MerchantRecipe(itemstack, itemstack2));
        }
    }
    
    private static class OreveinMapForEmeralds implements EntityVillager.ITradeList
    {
        public EntityVillager.PriceInfo value;
        
        public OreveinMapForEmeralds() {
        }
        
        public void func_190888_a(final IMerchant merchant, final MerchantRecipeList recipeList, final Random random) {
            final World world = merchant.func_190670_t_();
            final BlockPos merchantPos = merchant.func_190671_u_();
            final int cX = merchantPos.func_177958_n() >> 4;
            final int cZ = merchantPos.func_177952_p() >> 4;
            DimensionChunkCoords chunkCoords = null;
            for (int i = 0; i < 8; ++i) {
                chunkCoords = new DimensionChunkCoords(merchant.func_190670_t_().field_73011_w.getDimension(), cX + (random.nextInt(32) - 16) * 2, cZ + (random.nextInt(32) - 16) * 2);
                if (!ExcavatorHandler.mineralCache.containsKey(chunkCoords)) {
                    break;
                }
                chunkCoords = null;
            }
            if (chunkCoords != null) {
                final ExcavatorHandler.MineralWorldInfo mineralWorldInfo = ExcavatorHandler.getMineralWorldInfo(merchant.func_190670_t_(), chunkCoords, true);
                if (mineralWorldInfo == null || mineralWorldInfo.mineral == null) {
                    if (!world.field_72995_K) {
                        IELogger.error((Object)("Null " + ((mineralWorldInfo == null) ? "WorldInfo" : "Mineral") + " on building Cartographer trade."));
                    }
                    return;
                }
                final BlockPos blockPos = new BlockPos(chunkCoords.func_180334_c() + 8, 64, chunkCoords.func_180333_d() + 8);
                final ItemStack itemstack = ItemMap.func_190906_a(world, (double)blockPos.func_177958_n(), (double)blockPos.func_177952_p(), (byte)1, true, true);
                ItemMap.func_190905_a(world, itemstack);
                MapData.func_191094_a(itemstack, blockPos, "ie:coresample_treasure", MapDecoration.Type.TARGET_POINT);
                itemstack.func_190924_f("item.immersiveengineering.map_orevein.name");
                ItemNBTHelper.setLore(itemstack, mineralWorldInfo.mineral.name);
                recipeList.add((Object)new MerchantRecipe(new ItemStack(Items.field_151166_bC, 8 + random.nextInt(8)), new ItemStack((Item)IEContent.itemMetal), itemstack));
            }
        }
    }
    
    private static class RevolverPieceForEmeralds implements EntityVillager.ITradeList
    {
        public RevolverPieceForEmeralds() {
        }
        
        public void func_190888_a(final IMerchant merchant, final MerchantRecipeList recipeList, final Random random) {
            final ItemStack stack = new ItemStack((Item)IEContent.itemMaterial, 1, 14 + random.nextInt(3));
            ItemNBTHelper.setBoolean(stack, "generatePerks", true);
            recipeList.add((Object)new MerchantRecipe(new ItemStack(Items.field_151166_bC, 1), ItemStack.field_190927_a, stack, 0, 1));
        }
    }
}
