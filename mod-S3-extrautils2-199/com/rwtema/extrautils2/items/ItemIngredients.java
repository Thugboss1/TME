// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import java.util.Iterator;
import com.rwtema.extrautils2.power.energy.TilePowerBattery;
import com.rwtema.extrautils2.power.energy.EnergyTransfer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagInt;
import com.rwtema.extrautils2.power.Freq;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.Collection;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.api.machine.XUMachineEnchanter;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.blocks.BlockSimpleDecorative;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraft.world.storage.loot.conditions.RandomChanceWithLooting;
import net.minecraft.world.storage.loot.LootEntryItem;
import net.minecraft.world.storage.loot.functions.SetMetadata;
import net.minecraft.world.storage.loot.RandomValueRange;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.blocks.BlockCursedEarth;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import com.rwtema.extrautils2.power.PowerManager;
import com.rwtema.extrautils2.backend.ISidedFunction;
import net.minecraftforge.fml.common.IFuelHandler;
import com.rwtema.extrautils2.tile.TileResonator;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.init.Items;
import com.rwtema.extrautils2.achievements.AchievementHelper;
import com.rwtema.extrautils2.power.ClientPower;
import com.rwtema.extrautils2.eventhandlers.DropsHandler;
import net.minecraft.init.Blocks;
import com.rwtema.extrautils2.crafting.CraftingHelper;
import net.minecraftforge.oredict.OreDictionary;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import com.rwtema.extrautils2.backend.entries.IItemStackMaker;
import com.rwtema.extrautils2.transfernodes.Upgrade;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.entity.item.EntityItem;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.model.Textures;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import gnu.trove.map.hash.TIntObjectHashMap;
import com.rwtema.extrautils2.transfernodes.IUpgradeProvider;
import com.rwtema.extrautils2.backend.XUItemFlatMetadata;

public class ItemIngredients extends XUItemFlatMetadata implements IUpgradeProvider
{
    public static final int RED_COAL_MULTIPLIER = 8;
    public static TIntObjectHashMap<Type> metaMap;
    
    public ItemIngredients() {
        super(getTextureArray());
        this.func_77627_a(true);
    }
    
    public static String[] getTextureArray() {
        int maxMeta = 0;
        for (final Type type : Type.values()) {
            maxMeta = Math.max(maxMeta, type.meta);
        }
        final String[] strings = new String[maxMeta + 1];
        for (final Type type2 : Type.values()) {
            if (type2.meta >= 0) {
                strings[type2.meta] = type2.texture;
            }
        }
        return strings;
    }
    
    public int getItemStackLimit(final ItemStack stack) {
        return this.getType(stack).getMaxStackSize(stack);
    }
    
    public void func_77663_a(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        this.getType(stack).onUpdate(stack, worldIn, entityIn, itemSlot, isSelected);
    }
    
    @Nonnull
    @Override
    public EnumActionResult onItemUseBase(final ItemStack stack, final EntityPlayer playerIn, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return this.getType(stack).onItemUse(stack, playerIn, worldIn, pos, hand);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerTextures() {
        super.registerTextures();
        for (final Type type : Type.values()) {
            Textures.register(type.texture);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getTexture(@Nullable final ItemStack itemStack, final int renderPass) {
        return this.getType(itemStack).texture;
    }
    
    @Override
    public void getSubItemsBase(@Nonnull final Item itemIn, final CreativeTabs tab, final List<ItemStack> subItems) {
        for (final Type type : Type.values()) {
            if (type.meta >= 0) {
                type.addsubitems(subItems);
            }
        }
    }
    
    public Type getType(final ItemStack stack) {
        final Type type = (Type)ItemIngredients.metaMap.get(stack.func_77952_i());
        return (type == null) ? Type.SYMBOL_ERROR : type;
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + "." + this.getType(stack).name().toLowerCase();
    }
    
    public boolean onEntityItemUpdate(final EntityItem entityItem) {
        return this.getType(entityItem.func_92059_d()).onEntityItemUpdate(entityItem);
    }
    
    @Nonnull
    @Override
    public String func_77653_i(@Nonnull final ItemStack stack) {
        return Lang.translate(this.func_77657_g(stack) + ".name", this.getType(stack).defaultName());
    }
    
    @Nonnull
    public ItemStack getContainerItem(@Nonnull final ItemStack itemStack) {
        return this.getType(itemStack).getContainerItem(itemStack);
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return this.getType(stack).hasContainerItem(stack);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        this.getType(stack).addInformation(stack, tooltip, advanced);
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return this.getType(stack).hasCustomEntity(stack);
    }
    
    @Nonnull
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return this.getType(itemstack).createEntity(world, location, itemstack);
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return this.getType(stack).hasEffect(stack);
    }
    
    @Override
    public Upgrade getUpgrade(final ItemStack stack) {
        return this.getType(stack).getUpgrade(stack);
    }
    
    static {
        ItemIngredients.metaMap = (TIntObjectHashMap<Type>)new TIntObjectHashMap();
    }
    
    public enum Type implements IItemStackMaker, IUpgradeProvider
    {
        BUTTON_UP(-10), 
        BUTTON_DOWN(-9), 
        BIOME_MARKER_BLANK(-8), 
        ENCHANTED_BOOK_SKELETON(-7), 
        FILTER_SKELETON(-6), 
        SYMBOL_TICK(-5), 
        SYMBOL_CROSS(-4), 
        UPGRADE_SPEED_SKELETON(-3), 
        SYMBOL_NOCRAFT(-2), 
        SYMBOL_ERROR(-1), 
        REDSTONE_CRYSTAL(0, "gemRedstone") {
            @Override
            public void addRecipes() {
                CraftingHelper.addShapeless("redstone_crystal", this.newStack(1), XU2Entries.itemEnderShard.newWildcardStack(), "dustRedstone", "dustRedstone", "dustRedstone", "dustRedstone");
                DropsHandler.registerDrops(Blocks.field_150450_ax.func_176223_P(), this.newStack(1), 0.025);
                DropsHandler.registerDrops(Blocks.field_150439_ay.func_176223_P(), this.newStack(1), 0.1);
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void addInformation(final ItemStack stack, final List<String> tooltip, final boolean advanced) {
                tooltip.add(ClientPower.powerStatusString());
                if (ClientPower.hasNoPower()) {
                    tooltip.add(Lang.translate("See the Extra Utilities 2 Manual for more info"));
                }
            }
            
            @Override
            public void addAchievement() {
                AchievementHelper.addAchievement("Tech-Tree Start", "See achievements list for Extra Utilities 2 power tech tree", this, null);
            }
        }, 
        REDSTONE_GEAR(1, "gearRedstone") {
            @Override
            public void addRecipes() {
                CraftingHelper.addShaped("redstone_gear", this.newStack(1), " T ", "TsT", " T ", 'T', Blocks.field_150429_aA, 's', "plankWood");
            }
        }, 
        EYE_REDSTONE(2, "eyeofredstone") {
            @Override
            public void addRecipes() {
                CraftingHelper.addShapeless("redstone_eye", this.newStack(1), Items.field_151079_bi, "dustRedstone", ItemIngredients$Type$3.REDSTONE_CRYSTAL.newStack(1));
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void addInformation(final ItemStack stack, final List<String> tooltip, final boolean advanced) {
                tooltip.add(ClientPower.powerStatusString());
            }
        }, 
        DYE_POWDER_LUNAR(3, "dustLunar") {
            @Override
            public void addRecipes() {
                OreDictionary.registerOre("dyeMagenta", this.newStack(1));
                TileResonator.register(new ItemStack(Items.field_151100_aR, 1, EnumDyeColor.BLUE.func_176767_b()), this.newStack(1), 1600);
            }
            
            @Override
            public void addAchievement() {
                AchievementHelper.addAchievement("Dye of the Moon", "The moons power beckons!", Type.DYE_POWDER_LUNAR, XU2Entries.stoneburnt);
            }
        }, 
        RED_COAL(4, "coalPowered") {
            @Override
            public void addRecipes() {
                TileResonator.register(new ItemStack(Items.field_151044_h, 1, 32767), this.newStack(1), 1600, true);
                GameRegistry.registerFuelHandler((IFuelHandler)new IFuelHandler() {
                    ISidedFunction<Integer, PowerManager.IPowerReport> getPowerReport = new ISidedFunction<Integer, PowerManager.IPowerReport>() {
                        @SideOnly(Side.SERVER)
                        @Override
                        public PowerManager.IPowerReport applyServer(final Integer input) {
                            return this.isPowered(input);
                        }
                        
                        @Nonnull
                        public PowerManager.IPowerReport isPowered(final Integer input) {
                            return PowerManager.instance.getPowerFreq(input);
                        }
                        
                        @SideOnly(Side.CLIENT)
                        @Override
                        public PowerManager.IPowerReport applyClient(final Integer input) {
                            final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
                            if (server == null) {
                                return ClientPower.POWER_REPORT;
                            }
                            return this.isPowered(input);
                        }
                    };
                    
                    public int getBurnTime(final ItemStack fuel) {
                        if (StackHelper.isNull(fuel) || fuel.func_77952_i() != Type.RED_COAL.meta || fuel.func_77973_b() != XU2Entries.itemIngredients.value) {
                            return 0;
                        }
                        final NBTTagCompound nbt = fuel.func_77978_p();
                        if (nbt != null && nbt.func_150297_b("Freq", 3)) {
                            final PowerManager.IPowerReport freq = ExtraUtils2.proxy.apply(this.getPowerReport, nbt.func_74762_e("Freq"));
                            final float n = Type.this.getPowerBonus(freq);
                            return (int)Math.floor(1600.0f * n);
                        }
                        return 1600;
                    }
                });
            }
            
            public float getPowerBonus(final PowerManager.IPowerReport freq) {
                if (!freq.isPowered()) {
                    return 1.0f;
                }
                float n = 1.0f + freq.getPowerCreated() / 80.0f;
                if (n > 8.0f) {
                    n = 8.0f;
                }
                else if (n < 1.0f) {
                    n = 1.0f;
                }
                return n;
            }
            
            @Override
            public void addInformation(final ItemStack stack, final List<String> tooltip, final boolean advanced) {
                tooltip.add(Lang.translateArgs("Boosts fuel efficiency with additional GP up to %s.", StringHelper.formatPercent(7.0)));
                tooltip.add(Lang.translateArgs("Current efficiency boost: %s", StringHelper.formatPercent(this.getPowerBonus(ClientPower.POWER_REPORT) - 1.0f)));
            }
            
            @Override
            public boolean hasContainerItem(final ItemStack stack) {
                return false;
            }
            
            @Override
            public ItemStack getContainerItem(final ItemStack itemStack) {
                return StackHelper.empty();
            }
            
            @Override
            public void addAchievement() {
                AchievementHelper.addAchievement("Powered Coal", "Boosts coals power by 8x", Type.RED_COAL, XU2Entries.resonator);
            }
        }, 
        MOON_STONE(5, "gemMoon") {
            @Override
            public void addRecipes() {
                CraftingHelper.addShaped("moon_stone", this.newStack(1), "sss", "sds", "sss", 'd', "gemDiamond", 's', ItemIngredients$Type$6.DYE_POWDER_LUNAR);
                if (XU2Entries.unstableIngots.isActive()) {
                    CraftingHelper.addShaped("moon_stone_adv", this.newStack(9), "sss", "sds", "sss", 'd', "ingotUnstable", 's', ItemIngredients$Type$6.DYE_POWDER_LUNAR);
                }
            }
        }, 
        UPGRADE_SPEED(6, "xuUpgradeSpeed") {
            @Override
            public Upgrade getUpgrade(final ItemStack stack) {
                return Upgrade.SPEED;
            }
            
            @Override
            public void addRecipes() {
                CraftingHelper.addShapeless("upgrade_speed", this.newStack(1), ItemIngredients$Type$7.UPGRADE_BASE, "ingotGold", "blockRedstone");
            }
            
            @Override
            public void addAchievement() {
                AchievementHelper.addAchievement("Speed Upgrade", "Boosts speed of transfer nodes.", this, ItemIngredients$Type$7.UPGRADE_BASE);
            }
            
            @Override
            public int getMaxStackSize(final ItemStack stack) {
                return 4;
            }
            
            @Override
            public void addInformation(final ItemStack stack, final List<String> tooltip, final boolean advanced) {
                tooltip.add(Lang.translate("Increases speed of operations."));
                Upgrade.addTooltip(tooltip, stack, this, 4);
            }
        }, 
        UPGRADE_STACK(7, "xuUpgradeStack") {
            @Override
            public Upgrade getUpgrade(final ItemStack stack) {
                return Upgrade.STACK_SIZE;
            }
            
            @Override
            public void addRecipes() {
                CraftingHelper.addShapeless("upgrade_stack", this.newStack(1), ItemIngredients$Type$8.UPGRADE_BASE, "ingotGold", Items.field_151045_i);
            }
            
            @Override
            public void addAchievement() {
                AchievementHelper.addAchievement("Stack Upgrade", "Boosts amount pulled from transfer nodes.", this, ItemIngredients$Type$8.UPGRADE_BASE);
            }
            
            @Override
            public void addInformation(final ItemStack stack, final List<String> tooltip, final boolean advanced) {
                tooltip.add(Lang.translate("Increase the number of items pulled to a stack"));
                Upgrade.addTooltip(tooltip, stack, this, -1);
            }
        }, 
        UPGRADE_MINING(8, "xuUpgradeMining") {
            @Override
            public Upgrade getUpgrade(final ItemStack stack) {
                return Upgrade.MINING;
            }
            
            @Override
            public void addRecipes() {
                CraftingHelper.addShapeless("upgrade_mining", this.newStack(1), ItemIngredients$Type$9.UPGRADE_BASE, new ItemStack(Items.field_151005_D));
            }
            
            @Override
            public void addAchievement() {
                AchievementHelper.addAchievement("Mining Upgrade", "Mines objects and fluids from the world.", this, ItemIngredients$Type$9.UPGRADE_BASE);
            }
            
            @Override
            public void addInformation(final ItemStack stack, final List<String> tooltip, final boolean advanced) {
                tooltip.add(Lang.translate("Allows mining of cobblestone and pumping of water"));
                Upgrade.addTooltip(tooltip, stack, this, -1);
            }
        }, 
        UPGRADE_BASE(9, "xuUpgradeBlank") {
            @Override
            public void addRecipes() {
                TileResonator.register(new ItemStack(Blocks.field_150445_bS), this.newStack(1), 800);
            }
            
            @Override
            public void addAchievement() {
                AchievementHelper.addAchievement("Transfer Node Upgrades", "Augment the power of nodes", this, XU2Entries.grocket.getMetaMaker(0));
            }
        }, 
        EVIL_DROP(10, "dropofevil") {
            @Override
            public EnumActionResult onItemUse(final ItemStack stack, final EntityPlayer playerIn, final World worldIn, final BlockPos pos, final EnumHand hand) {
                final IBlockState state = worldIn.func_180495_p(pos);
                if (XU2Entries.mobSpawner.isActive() && state.func_177230_c() == Blocks.field_150474_ac) {
                    if (!worldIn.field_72995_K) {
                        final TileEntity tile = worldIn.func_175625_s(pos);
                        if (tile instanceof TileEntityMobSpawner) {
                            final TileEntityMobSpawner spawner = (TileEntityMobSpawner)tile;
                            final NBTTagCompound nbt = spawner.func_145881_a().func_189530_b(new NBTTagCompound());
                            if (worldIn.func_175698_g(pos)) {
                                final ItemStack dropStack = new ItemStack((Block)XU2Entries.mobSpawner.value);
                                dropStack.func_77982_d(nbt);
                                Block.func_180635_a(worldIn, pos, dropStack);
                                StackHelper.decrease(stack);
                            }
                        }
                    }
                    return EnumActionResult.SUCCESS;
                }
                if (XU2Entries.cursedEarth.isActive() && (state == Blocks.field_150346_d.func_176223_P().func_177226_a((IProperty)BlockDirt.field_176386_a, (Comparable)BlockDirt.DirtType.DIRT) || state == Blocks.field_150349_c.func_176223_P())) {
                    if (!worldIn.field_72995_K) {
                        BlockCursedEarth.startFastSpread(worldIn, pos);
                        StackHelper.decrease(stack);
                    }
                    return EnumActionResult.SUCCESS;
                }
                return EnumActionResult.PASS;
            }
            
            @Override
            public void addInformation(final ItemStack stack, final List<String> tooltip, final boolean advanced) {
            }
            
            @Override
            public void addRecipes() {
                DropsHandler.lootDrops.put((Object)LootTableList.field_186386_ak, (Object)new LootPool(new LootEntry[] { (LootEntry)new LootEntryItem((Item)XU2Entries.itemIngredients.value, 1, 0, new LootFunction[] { (LootFunction)new SetMetadata(new LootCondition[0], new RandomValueRange((float)this.meta, (float)this.meta)) }, new LootCondition[0], "xuLootDropOfEvil") }, new LootCondition[] { (LootCondition)new RandomChanceWithLooting(0.1f, 0.1f) }, new RandomValueRange(1.0f, 1.0f), new RandomValueRange(0.0f, 0.0f), "xuLootDropOfEvil"));
            }
        }, 
        DEMON_INGOT(11, "ingotDemonicMetal") {
            {
                MinecraftForge.EVENT_BUS.register((Object)new DemonicIngotHandler());
            }
            
            @Override
            public void addRecipes() {
                if (XU2Entries.simpleDecorative.isActive()) {
                    CraftingHelper.addIngotBlockPackingRecipes("demon", this.newStack(), BlockSimpleDecorative.Type.BLOCK_DEMONIC.newStack());
                }
            }
            
            @Override
            public boolean hasCustomEntity(final ItemStack stack) {
                return true;
            }
            
            @Override
            public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
                location.func_184224_h(true);
                return null;
            }
            
            @Override
            public boolean onEntityItemUpdate(final EntityItem entityItem) {
                final World worldObj = entityItem.field_70170_p;
                if (worldObj.field_72995_K && worldObj.func_180495_p(new BlockPos((Entity)entityItem)).func_185904_a() == Material.field_151587_i) {
                    worldObj.func_175688_a(EnumParticleTypes.LAVA, entityItem.field_70165_t, entityItem.field_70163_u, entityItem.field_70161_v, 0.0, 0.0, 0.0, new int[0]);
                }
                return super.onEntityItemUpdate(entityItem);
            }
        }, 
        ENCHANTED_INGOT(12, "ingotEnchantedMetal") {
            @Override
            public void addRecipes() {
                if (XU2Entries.simpleDecorative.isActive()) {
                    CraftingHelper.addIngotBlockPackingRecipes("enchanted", this.newStack(), BlockSimpleDecorative.Type.BLOCK_ENCHANTED.newStack());
                    if (XU2Entries.machineEntry.isActive()) {
                        XUMachineEnchanter.addRecipe(new ItemStack(Blocks.field_150340_R), BlockSimpleDecorative.Type.BLOCK_ENCHANTED.newStack(), 9, 24000, "gemLapis");
                    }
                }
                if (XU2Entries.machineEntry.isActive()) {
                    XUMachineEnchanter.addRecipe(new ItemStack(Items.field_151043_k), this.newStack(), 1, 8000, "gemLapis");
                }
            }
        }, 
        REDSTONE_COIL(13, "xuRedstoneCoil") {
            final int NEEDED_FOR_BURN = 2000;
            final int BURN_TIME = 20;
            
            {
                this.NEEDED_FOR_BURN = 2000;
                this.BURN_TIME = 20;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void addInformation(final ItemStack stack, final List<String> tooltip, final boolean advanced) {
                tooltip.addAll(Minecraft.func_71410_x().field_71466_p.func_78271_c(Lang.translate("Use the RF energy stored in wireless batteries to create heat") + "\n" + Lang.translateArgs("Uses %s RF to create %s ticks of burn time.", 2000, 20), 200));
            }
            
            @Override
            public void onUpdate(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
                final NBTTagCompound nbt = stack.func_77978_p();
                if ((nbt == null || !nbt.func_150297_b("Freq", 3)) && !worldIn.field_72995_K && entityIn instanceof EntityPlayerMP) {
                    stack.func_77983_a("Freq", (NBTBase)new NBTTagInt(Freq.getBasePlayerFreq((EntityPlayerMP)entityIn)));
                }
            }
            
            @Override
            public void addRecipes() {
                TileResonator.register(new ItemStack(Blocks.field_150411_aY, 1, 32767), this.newStack(1), 1600, true);
                GameRegistry.registerFuelHandler(fuel -> {
                    if (StackHelper.isNull(fuel) || fuel.func_77952_i() != this.meta || fuel.func_77973_b() != XU2Entries.itemIngredients.value) {
                        return 0;
                    }
                    if (FMLCommonHandler.instance().getEffectiveSide() != Side.SERVER) {
                        return 20;
                    }
                    final NBTTagCompound nbt = fuel.func_77978_p();
                    if (nbt != null && nbt.func_150297_b("Freq", 3)) {
                        final int freqNo = nbt.func_74762_e("Freq");
                        final PowerManager.PowerFreq freq = PowerManager.instance.getPowerFreq(freqNo);
                        final Collection<TilePowerBattery> batteries = freq.getSubTypes(EnergyTransfer.ENERGY_SYSTEM_STORAGE_KEY);
                        int totalEnergy = 0;
                        if (batteries != null) {
                            for (final TilePowerBattery battery : batteries) {
                                totalEnergy += battery.energy.getEnergyStored();
                                if (totalEnergy >= 2000) {
                                    return 20;
                                }
                            }
                        }
                    }
                    return 0;
                });
            }
            
            @Override
            public boolean hasContainerItem(final ItemStack stack) {
                return true;
            }
            
            @Override
            public ItemStack getContainerItem(final ItemStack itemStack) {
                if (itemStack == null) {
                    return null;
                }
                final Side effectiveSide = FMLCommonHandler.instance().getEffectiveSide();
                final NBTTagCompound nbt = itemStack.func_77978_p();
                if (effectiveSide == Side.SERVER && nbt != null && nbt.func_150297_b("Freq", 3)) {
                    final int freqNo = nbt.func_74762_e("Freq");
                    final PowerManager.PowerFreq freq = PowerManager.instance.getPowerFreq(freqNo);
                    final Collection<TilePowerBattery> batteries = freq.getSubTypes(EnergyTransfer.ENERGY_SYSTEM_STORAGE_KEY);
                    int extractedEnergy = 0;
                    if (batteries != null) {
                        for (final TilePowerBattery battery : batteries) {
                            extractedEnergy += battery.energy.extractEnergy(2000 - extractedEnergy, false);
                            if (extractedEnergy >= 2000) {
                                break;
                            }
                        }
                    }
                }
                final ItemStack copy = this.newStack();
                if (nbt != null) {
                    copy.func_77982_d(nbt);
                }
                return copy;
            }
            
            @Override
            public int getMaxStackSize(final ItemStack stack) {
                return 1;
            }
        }, 
        DYE_POWDER_BLUE(14, "dyeBlue") {
            @Override
            public void registerOres() {
                OreDictionary.registerOre("dye", this.newStack());
                OreDictionary.registerOre("dyeBlue", this.newStack());
            }
        }, 
        UPGRADE_SPEED_ENCHANTED(15, "xuUpgradeSpeedEnchanted") {
            @Override
            public Upgrade getUpgrade(final ItemStack stack) {
                return Upgrade.SPEED;
            }
            
            @Override
            public boolean hasEffect(final ItemStack stack) {
                return true;
            }
            
            @Override
            public void addRecipes() {
                CraftingHelper.addShaped("upgrade_speed_enchanted", this.newStack(), "aia", "isi", "aia", 'a', XU2Entries.magicApple.isActive() ? XU2Entries.magicApple : "ingotGold", 'i', ItemIngredients$Type$16.ENCHANTED_INGOT, 's', ItemIngredients$Type$16.UPGRADE_SPEED);
            }
            
            @Override
            public int getMaxStackSize(final ItemStack stack) {
                return 16;
            }
            
            @Override
            public void addInformation(final ItemStack stack, final List<String> tooltip, final boolean advanced) {
                tooltip.add(Lang.translate("Increases speed of operations."));
                Upgrade.addTooltip(tooltip, stack, this, 16);
            }
        }, 
        UPGRADE_SPEED_SUPER(16, "xuUpgradeSpeedEnchanted") {
            @Override
            public Upgrade getUpgrade(final ItemStack stack) {
                return Upgrade.SPEED;
            }
            
            @Override
            public boolean hasEffect(final ItemStack stack) {
                return true;
            }
            
            @Override
            public void addRecipes() {
                CraftingHelper.addShaped("upgrade_speed_super", this.newStack(), "aia", "isi", "aia", 'a', ItemIngredients$Type$17.EVIL_DROP, 'i', ItemIngredients$Type$17.EVIL_INFUSED_INGOT, 's', ItemIngredients$Type$17.UPGRADE_SPEED_ENCHANTED);
            }
            
            @Override
            public int getMaxStackSize(final ItemStack stack) {
                return 64;
            }
            
            @Override
            public void addInformation(final ItemStack stack, final List<String> tooltip, final boolean advanced) {
                tooltip.add(Lang.translate("Increases speed of operations."));
                Upgrade.addTooltip(tooltip, stack, this, 64);
            }
        }, 
        EVIL_INFUSED_INGOT(17, "ingotEvilMetal") {
            @Override
            public void addRecipes() {
                final IItemStackMaker block_evil = BlockSimpleDecorative.Type.BLOCK_EVIL;
                if (XU2Entries.simpleDecorative.isActive()) {
                    CraftingHelper.addIngotBlockPackingRecipes("evil", this.newStack(), block_evil.newStack());
                    if (XU2Entries.machineEntry.isActive()) {
                        XUMachineEnchanter.addRecipe(new ItemStack(Blocks.field_150339_S, 8), block_evil.newStack(8), 9, 192000, "netherStar");
                    }
                }
                if (XU2Entries.machineEntry.isActive()) {
                    XUMachineEnchanter.addRecipe(new ItemStack(Items.field_151042_j, 8), this.newStack(8), 1, 64000, "netherStar");
                }
            }
        };
        
        public final int meta;
        public final String texture;
        public final String oreName;
        
        private Type(final int meta) {
            this(meta, null);
        }
        
        private Type(final int meta, final String oreName) {
            this.meta = meta;
            this.oreName = oreName;
            this.texture = this.name().toLowerCase();
            ItemIngredients.metaMap.put(meta, (Object)this);
            if (meta < 0) {
                ItemIngredients.metaMap.put(meta + 32767, (Object)this);
            }
        }
        
        protected void addsubitems(final List<ItemStack> subItems) {
            subItems.add(this.newStack());
        }
        
        public String defaultName() {
            final StringBuilder builder = new StringBuilder();
            final String[] split = this.name().split("_");
            for (int i = 0; i < split.length; ++i) {
                if (i > 0) {
                    builder.append(" ");
                }
                builder.append(StringHelper.capFirst(split[i], true));
            }
            return builder.toString();
        }
        
        public void addRecipes() {
        }
        
        @Override
        public ItemStack newStack(final int amount) {
            int m = this.meta;
            if (m < 0) {
                m += 32767;
            }
            return XU2Entries.itemIngredients.newStack(amount, m);
        }
        
        @SideOnly(Side.CLIENT)
        public void addInformation(final ItemStack stack, final List<String> tooltip, final boolean advanced) {
        }
        
        @Override
        public ItemStack newStack() {
            return this.newStack(1);
        }
        
        public int getMaxStackSize(final ItemStack stack) {
            return 64;
        }
        
        @Override
        public Upgrade getUpgrade(final ItemStack stack) {
            return null;
        }
        
        public void addAchievement() {
        }
        
        public EnumActionResult onItemUse(final ItemStack stack, final EntityPlayer playerIn, final World worldIn, final BlockPos pos, final EnumHand hand) {
            return EnumActionResult.PASS;
        }
        
        public ItemStack getContainerItem(final ItemStack itemStack) {
            return StackHelper.empty();
        }
        
        public boolean hasContainerItem(final ItemStack stack) {
            return false;
        }
        
        public void onUpdate(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        }
        
        public void registerOres() {
            if (this.oreName != null) {
                OreDictionary.registerOre(this.oreName, this.newStack());
            }
        }
        
        public boolean hasCustomEntity(final ItemStack stack) {
            return false;
        }
        
        public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
            return null;
        }
        
        public boolean onEntityItemUpdate(final EntityItem entityItem) {
            return false;
        }
        
        public boolean hasEffect(final ItemStack stack) {
            return false;
        }
        
        public void preInitRegister() {
        }
    }
}
