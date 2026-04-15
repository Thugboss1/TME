// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalinnovation.item;

import cofh.core.util.helpers.MathHelper;
import cofh.thermalfoundation.util.TFCrafting;
import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.init.Items;
import net.minecraft.item.EnumRarity;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import cofh.core.item.ItemMulti;
import java.util.Map;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.util.text.ITextComponent;
import cofh.core.util.helpers.ChatHelper;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import baubles.api.BaubleType;
import cofh.core.util.helpers.ColorHelper;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionUtils;
import cofh.core.util.CoreUtils;
import net.minecraft.entity.EntityLivingBase;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import cofh.thermalfoundation.init.TFProps;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fluids.FluidStack;
import cofh.core.key.KeyBindingItemMultiMode;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.thermalinnovation.ThermalInnovation;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraftforge.fml.common.Optional;
import baubles.api.IBauble;
import cofh.core.util.core.IInitializer;

@Optional.Interface(iface = "baubles.api.IBauble", modid = "baubles")
public class ItemInjector extends ItemMultiPotion implements IInitializer, IBauble
{
    private static Int2ObjectOpenHashMap<TypeEntry> typeMap;
    public static final int CAPACITY_BASE = 2000;
    public static final int MB_PER_CYCLE = 50;
    public static final int MB_PER_USE = 250;
    public static final int[] CAPACITY;
    public static boolean enable;
    public static ItemStack injectorBasic;
    public static ItemStack injectorHardened;
    public static ItemStack injectorReinforced;
    public static ItemStack injectorSignalum;
    public static ItemStack injectorResonant;
    public static ItemStack injectorCreative;
    
    public ItemInjector() {
        super("thermalinnovation");
        this.func_77655_b("injector");
        this.func_77637_a(ThermalInnovation.tabTools);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        tooltip.add(StringHelper.getInfoText("info.thermalinnovation.injector.a.0"));
        tooltip.add(StringHelper.localize("info.thermalinnovation.injector.a.1"));
        tooltip.add(StringHelper.getNoticeText("info.thermalinnovation.injector.a.2"));
        tooltip.add(StringHelper.localizeFormat("info.thermalinnovation.injector.b." + this.getMode(stack), new Object[] { StringHelper.getKeyName(KeyBindingItemMultiMode.INSTANCE.getKey()) }));
        final FluidStack fluid = this.getFluid(stack);
        if (fluid != null) {
            final String color = fluid.getFluid().getRarity().field_77937_e.toString();
            tooltip.add(StringHelper.localize("info.cofh.fluid") + ": " + color + fluid.getFluid().getLocalizedName(fluid) + "§7");
            if (isCreative(stack)) {
                tooltip.add(StringHelper.localize("info.cofh.infiniteSource"));
            }
            else {
                tooltip.add(StringHelper.localize("info.cofh.level") + ": " + StringHelper.formatNumber((long)fluid.amount) + " / " + StringHelper.formatNumber((long)this.getCapacity(stack)) + " mB");
            }
            tooltip.add("");
            tooltip.add(StringHelper.localize("info.thermalinnovation.injector.d"));
            ItemMultiPotion.addPotionTooltip(fluid.tag, tooltip);
        }
        else {
            tooltip.add(StringHelper.localize("info.cofh.fluid") + ": " + StringHelper.localize("info.cofh.empty"));
            if (isCreative(stack)) {
                tooltip.add(StringHelper.localize("info.cofh.infiniteSource"));
            }
            else {
                tooltip.add(StringHelper.localize("info.cofh.level") + ": 0 / " + StringHelper.formatNumber((long)this.getCapacity(stack)) + " mB");
            }
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (ItemInjector.enable && this.func_194125_a(tab)) {
            for (final int metadata : this.itemList) {
                if (metadata != 32000) {
                    items.add((Object)new ItemStack((Item)this, 1, metadata));
                }
                else {
                    if (!TFProps.showCreativeItems) {
                        continue;
                    }
                    items.add((Object)new ItemStack((Item)this, 1, metadata));
                }
            }
        }
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (ServerHelper.isClientWorld(world) || world.func_82737_E() % 32L != 0L) {
            return;
        }
        if (!(entity instanceof EntityLivingBase) || CoreUtils.isFakePlayer(entity) || this.getMode(stack) == 0) {
            return;
        }
        final EntityLivingBase living = (EntityLivingBase)entity;
        final FluidStack fluid = this.getFluid(stack);
        if (fluid != null && fluid.amount >= 50) {
            boolean used = false;
            for (final PotionEffect effect : PotionUtils.func_185185_a(fluid.tag)) {
                final PotionEffect active = living.func_193076_bZ().get(effect.func_188419_a());
                if (active != null && active.func_76459_b() >= 40) {
                    continue;
                }
                if (effect.func_188419_a().func_76403_b()) {
                    effect.func_188419_a().func_180793_a((Entity)null, (Entity)null, (EntityLivingBase)entity, effect.func_76458_c(), 0.5);
                }
                else {
                    final PotionEffect potion = new PotionEffect(effect.func_188419_a(), effect.func_76459_b() / 4, effect.func_76458_c(), effect.func_82720_e(), false);
                    living.func_70690_d(potion);
                }
                used = true;
            }
            if (used) {
                this.drain(stack, 50, true);
            }
        }
    }
    
    public boolean func_111207_a(final ItemStack stack, final EntityPlayer player, final EntityLivingBase entity, final EnumHand hand) {
        final FluidStack fluid = this.getFluid(stack);
        if (fluid != null && fluid.amount >= 250) {
            if (ServerHelper.isServerWorld(entity.field_70170_p)) {
                for (final PotionEffect effect : PotionUtils.func_185185_a(fluid.tag)) {
                    if (effect.func_188419_a().func_76403_b()) {
                        effect.func_188419_a().func_180793_a((Entity)player, (Entity)player, entity, effect.func_76458_c(), 0.5);
                    }
                    else {
                        final PotionEffect potion = new PotionEffect(effect.func_188419_a(), effect.func_76459_b() / 2, effect.func_76458_c(), effect.func_82720_e(), true);
                        entity.func_70690_d(potion);
                    }
                }
                this.drain(stack, 250, true);
            }
            player.func_184609_a(hand);
            return true;
        }
        return false;
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return 10;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            if (ServerHelper.isServerWorld(world)) {
                final FluidStack fluid = this.getFluid(stack);
                if (fluid != null && fluid.amount >= 250) {
                    for (final PotionEffect effect : PotionUtils.func_185185_a(fluid.tag)) {
                        if (effect.func_188419_a().func_76403_b()) {
                            effect.func_188419_a().func_180793_a((Entity)null, (Entity)null, (EntityLivingBase)player, effect.func_76458_c(), 1.0);
                        }
                        else {
                            final PotionEffect potion = new PotionEffect(effect.func_188419_a(), effect.func_76459_b(), effect.func_76458_c(), effect.func_82720_e(), false);
                            player.func_70690_d(potion);
                        }
                    }
                    this.drain(stack, 250, true);
                }
            }
            player.func_184609_a(hand);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    @Override
    protected int getMaxFluidAmount(final ItemStack stack) {
        if (!ItemInjector.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        final int capacity = ((TypeEntry)ItemInjector.typeMap.get(ItemHelper.getItemDamage(stack))).capacity;
        final int enchant = EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack);
        return capacity + capacity * enchant / 2;
    }
    
    @Override
    public int colorMultiplier(final ItemStack stack, final int tintIndex) {
        if (tintIndex == 2 && ColorHelper.hasColor0(stack)) {
            return ColorHelper.getColor0(stack);
        }
        return super.colorMultiplier(stack, tintIndex);
    }
    
    public int getMaxColorIndex(final ItemStack stack) {
        return 1;
    }
    
    public BaubleType getBaubleType(final ItemStack stack) {
        return BaubleType.TRINKET;
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        final World world = player.field_70170_p;
        if (ServerHelper.isClientWorld(world) || world.func_82737_E() % 32L != 0L) {
            return;
        }
        if (CoreUtils.isFakePlayer((Entity)player) || this.getMode(stack) == 0) {
            return;
        }
        final FluidStack fluid = this.getFluid(stack);
        if (fluid != null && fluid.amount >= 50) {
            boolean used = false;
            for (final PotionEffect effect : PotionUtils.func_185185_a(fluid.tag)) {
                final PotionEffect active = player.func_193076_bZ().get(effect.func_188419_a());
                if (active != null && active.func_76459_b() >= 40) {
                    continue;
                }
                if (effect.func_188419_a().func_76403_b()) {
                    effect.func_188419_a().func_180793_a((Entity)null, (Entity)null, player, effect.func_76458_c(), 0.5);
                }
                else {
                    final PotionEffect potion = new PotionEffect(effect.func_188419_a(), effect.func_76459_b() / 4, effect.func_76458_c(), effect.func_82720_e(), false);
                    player.func_70690_d(potion);
                }
                used = true;
            }
            if (used) {
                this.drain(stack, 50, true);
            }
        }
    }
    
    public boolean willAutoSync(final ItemStack stack, final EntityLivingBase player) {
        return true;
    }
    
    public void onModeChange(final EntityPlayer player, final ItemStack stack) {
        final int mode = this.getMode(stack);
        if (mode == 1) {
            player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187806_ee, SoundCategory.PLAYERS, 0.4f, 1.0f);
        }
        else {
            player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187604_bf, SoundCategory.PLAYERS, 0.2f, 0.6f);
        }
        ChatHelper.sendIndexedChatMessageToPlayer(player, (ITextComponent)new TextComponentTranslation("info.thermalinnovation.injector.c." + mode, new Object[0]));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomMeshDefinition((Item)this, stack -> new ModelResourceLocation(this.getRegistryName(), String.format("color0=%s,fill=%s,type=%s", ColorHelper.hasColor0(stack) ? 1 : 0, MathHelper.clamp((this.getFluidAmount(stack) > 0) ? (1 + this.getScaledFluidStored(stack, 7)) : 0, 0, 7), ((TypeEntry)ItemInjector.typeMap.get(ItemHelper.getItemDamage(stack))).name)));
        for (final Map.Entry<Integer, ItemMulti.ItemEntry> entry : this.itemMap.entrySet()) {
            for (int color0 = 0; color0 < 2; ++color0) {
                for (int fill = 0; fill < 8; ++fill) {
                    ModelBakery.registerItemVariants((Item)this, new ResourceLocation[] { (ResourceLocation)new ModelResourceLocation(this.getRegistryName(), String.format("color0=%s,fill=%s,type=%s", color0, fill, entry.getValue().name)) });
                }
            }
        }
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("injector"));
        ThermalInnovation.proxy.addIModelRegister((IModelRegister)this);
        config();
        ItemInjector.injectorBasic = this.addEntryItem(0, "standard0", ItemInjector.CAPACITY[0], EnumRarity.COMMON);
        ItemInjector.injectorHardened = this.addEntryItem(1, "standard1", ItemInjector.CAPACITY[1], EnumRarity.COMMON);
        ItemInjector.injectorReinforced = this.addEntryItem(2, "standard2", ItemInjector.CAPACITY[2], EnumRarity.UNCOMMON);
        ItemInjector.injectorSignalum = this.addEntryItem(3, "standard3", ItemInjector.CAPACITY[3], EnumRarity.UNCOMMON);
        ItemInjector.injectorResonant = this.addEntryItem(4, "standard4", ItemInjector.CAPACITY[4], EnumRarity.RARE);
        ItemInjector.injectorCreative = this.addEntryItem(32000, "creative", ItemInjector.CAPACITY[4], EnumRarity.EPIC);
        return true;
    }
    
    public boolean initialize() {
        if (!ItemInjector.enable) {
            return false;
        }
        RecipeHelper.addShapedRecipe(ItemInjector.injectorBasic, new Object[] { "BRB", "XBX", " I ", 'B', Items.field_151069_bo, 'I', "ingotSilver", 'R', "dustGlowstone", 'X', "ingotCopper" });
        RecipeHelper.addShapedUpgradeRecipe(ItemInjector.injectorHardened, new Object[] { " R ", "IXI", "R R", 'I', "ingotInvar", 'R', "nuggetCopper", 'X', ItemInjector.injectorBasic });
        RecipeHelper.addShapedUpgradeRecipe(ItemInjector.injectorReinforced, new Object[] { " R ", "IXI", "R R", 'I', "ingotElectrum", 'R', "nuggetInvar", 'X', ItemInjector.injectorHardened });
        RecipeHelper.addShapedUpgradeRecipe(ItemInjector.injectorSignalum, new Object[] { " R ", "IXI", "R R", 'I', "ingotSignalum", 'R', "nuggetElectrum", 'X', ItemInjector.injectorReinforced });
        RecipeHelper.addShapedUpgradeRecipe(ItemInjector.injectorResonant, new Object[] { " R ", "IXI", "R R", 'I', "ingotEnderium", 'R', "nuggetSignalum", 'X', ItemInjector.injectorSignalum });
        TFCrafting.addPotionFillRecipe(ItemInjector.injectorBasic, new Object[] { ItemInjector.injectorBasic, "cofh:potion" });
        TFCrafting.addPotionFillRecipe(ItemInjector.injectorHardened, new Object[] { ItemInjector.injectorHardened, "cofh:potion" });
        TFCrafting.addPotionFillRecipe(ItemInjector.injectorReinforced, new Object[] { ItemInjector.injectorReinforced, "cofh:potion" });
        TFCrafting.addPotionFillRecipe(ItemInjector.injectorSignalum, new Object[] { ItemInjector.injectorSignalum, "cofh:potion" });
        TFCrafting.addPotionFillRecipe(ItemInjector.injectorResonant, new Object[] { ItemInjector.injectorResonant, "cofh:potion" });
        TFCrafting.addPotionFillRecipe(ItemInjector.injectorCreative, new Object[] { ItemInjector.injectorCreative, "cofh:potion" });
        RecipeHelper.addColorRecipe(ItemInjector.injectorBasic, new Object[] { ItemInjector.injectorBasic, "dye" });
        RecipeHelper.addColorRecipe(ItemInjector.injectorHardened, new Object[] { ItemInjector.injectorHardened, "dye" });
        RecipeHelper.addColorRecipe(ItemInjector.injectorReinforced, new Object[] { ItemInjector.injectorReinforced, "dye" });
        RecipeHelper.addColorRecipe(ItemInjector.injectorSignalum, new Object[] { ItemInjector.injectorSignalum, "dye" });
        RecipeHelper.addColorRecipe(ItemInjector.injectorResonant, new Object[] { ItemInjector.injectorResonant, "dye" });
        RecipeHelper.addColorRemoveRecipe(ItemInjector.injectorBasic, new Object[] { ItemInjector.injectorBasic });
        RecipeHelper.addColorRemoveRecipe(ItemInjector.injectorHardened, new Object[] { ItemInjector.injectorHardened });
        RecipeHelper.addColorRemoveRecipe(ItemInjector.injectorReinforced, new Object[] { ItemInjector.injectorReinforced });
        RecipeHelper.addColorRemoveRecipe(ItemInjector.injectorSignalum, new Object[] { ItemInjector.injectorSignalum });
        RecipeHelper.addColorRemoveRecipe(ItemInjector.injectorResonant, new Object[] { ItemInjector.injectorResonant });
        return true;
    }
    
    private static void config() {
        final String category = "Item.Injector";
        ItemInjector.enable = ThermalInnovation.CONFIG.get(category, "Enable", true);
        int capacity = 2000;
        final String comment = "Adjust this value to change the amount of Fluid (in mB) stored by a Basic Hypoinfuser. This base value will scale with item level.";
        capacity = ThermalInnovation.CONFIG.getConfiguration().getInt("BaseCapacity", category, capacity, capacity / 5, capacity * 5, comment);
        for (int i = 0; i < ItemInjector.CAPACITY.length; ++i) {
            final int[] capacity2 = ItemInjector.CAPACITY;
            final int n = i;
            capacity2[n] *= capacity;
        }
    }
    
    private void addEntry(final int metadata, final String name, final int capacity) {
        ItemInjector.typeMap.put(metadata, (Object)new TypeEntry(name, capacity));
    }
    
    private ItemStack addEntryItem(final int metadata, final String name, final int capacity, final EnumRarity rarity) {
        this.addEntry(metadata, name, capacity);
        return this.addItem(metadata, name, rarity);
    }
    
    static {
        ItemInjector.typeMap = (Int2ObjectOpenHashMap<TypeEntry>)new Int2ObjectOpenHashMap();
        CAPACITY = new int[] { 1, 3, 6, 10, 15 };
        ItemInjector.enable = true;
    }
    
    public class TypeEntry
    {
        public final String name;
        public final int capacity;
        
        TypeEntry(final String name, final int capacity) {
            this.name = name;
            this.capacity = capacity;
        }
    }
}
