// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalinnovation.item;

import cofh.thermalfoundation.util.TFCrafting;
import cofh.core.util.helpers.RecipeHelper;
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
import net.minecraft.item.ItemArrow;
import net.minecraft.item.ItemTippedArrow;
import net.minecraft.potion.PotionUtils;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.text.ITextComponent;
import cofh.core.util.helpers.ChatHelper;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import cofh.core.util.helpers.ColorHelper;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumActionResult;
import net.minecraft.init.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.helpers.ItemHelper;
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
import cofh.api.item.IToolQuiver;
import cofh.core.util.core.IInitializer;

public class ItemQuiver extends ItemMultiPotion implements IInitializer, IToolQuiver
{
    private static Int2ObjectOpenHashMap<TypeEntry> typeMap;
    public static final int CAPACITY_ARROW_BASE = 40;
    public static final int CAPACITY_FLUID_BASE = 2000;
    public static final int MB_PER_ARROW = 50;
    public static final int[] CAPACITY_ARROW;
    public static final int[] CAPACITY_FLUID;
    public static boolean enable;
    public static ItemStack quiverBasic;
    public static ItemStack quiverHardened;
    public static ItemStack quiverReinforced;
    public static ItemStack quiverSignalum;
    public static ItemStack quiverResonant;
    public static ItemStack quiverCreative;
    
    public ItemQuiver() {
        super("thermalinnovation");
        this.func_77655_b("quiver");
        this.func_77637_a(ThermalInnovation.tabTools);
        this.func_77627_a(true);
        this.func_77625_d(1);
        this.setNoRepair();
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        tooltip.add(StringHelper.getInfoText("info.thermalinnovation.quiver.a.0"));
        tooltip.add(StringHelper.localize("info.thermalinnovation.quiver.a.1"));
        tooltip.add(StringHelper.getNoticeText("info.thermalinnovation.quiver.a.2"));
        tooltip.add(StringHelper.localizeFormat("info.thermalinnovation.quiver.b." + this.getMode(stack), new Object[] { StringHelper.getKeyName(KeyBindingItemMultiMode.INSTANCE.getKey()) }));
        if (isCreative(stack)) {
            tooltip.add(StringHelper.localize("info.cofh.arrows") + ": " + StringHelper.localize("info.cofh.infinite"));
        }
        else {
            tooltip.add(StringHelper.localize("info.cofh.arrows") + ": " + this.getNumArrows(stack) + " / " + StringHelper.formatNumber((long)this.getMaxArrowCount(stack)));
        }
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
            tooltip.add(StringHelper.localize("info.thermalinnovation.quiver.d"));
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
        if (ItemQuiver.enable && this.func_194125_a(tab)) {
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
    
    @Override
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged) && (slotChanged || !ItemHelper.areItemStacksEqualIgnoreTags(oldStack, newStack, new String[] { "Arrows", "Fluid" }));
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return 10;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            ItemStack arrows = findArrows(player);
            if (!arrows.func_190926_b() && arrows.func_190916_E() < arrows.func_77976_d()) {
                arrows.func_190917_f(this.removeArrows(stack, arrows.func_77976_d() - arrows.func_190916_E(), false));
            }
            else {
                arrows = new ItemStack(Items.field_151032_g, Math.min(this.getNumArrows(stack), 64));
                if (addToPlayerInventory(player, arrows)) {
                    this.removeArrows(stack, arrows.func_190916_E(), false);
                }
            }
        }
        else {
            final ItemStack arrows = findArrows(player);
            arrows.func_190918_g(this.addArrows(stack, arrows.func_190916_E(), false));
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public int getNumArrows(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        return isCreative(stack) ? this.getMaxArrowCount(stack) : stack.func_77978_p().func_74762_e("Arrows");
    }
    
    public int getMaxArrowCount(final ItemStack stack) {
        if (!ItemQuiver.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        final int arrows = ((TypeEntry)ItemQuiver.typeMap.get(ItemHelper.getItemDamage(stack))).arrows;
        final int enchant = EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack);
        return arrows + arrows * enchant / 2;
    }
    
    public int getScaledArrowsStored(final ItemStack stack, final int scale) {
        return MathHelper.round((double)(this.getNumArrows(stack) * (long)scale / this.getMaxArrowCount(stack)));
    }
    
    public int addArrows(final ItemStack stack, final int maxArrows, final boolean simulate) {
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        int stored = this.getNumArrows(stack);
        final int toAdd = Math.min(maxArrows, this.getMaxArrowCount(stack) - stored);
        if (!simulate && !isCreative(stack)) {
            stored += toAdd;
            stack.func_77978_p().func_74768_a("Arrows", stored);
        }
        return toAdd;
    }
    
    public int removeArrows(final ItemStack stack, final int maxArrows, final boolean simulate) {
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        if (isCreative(stack)) {
            return maxArrows;
        }
        int stored = Math.min(stack.func_77978_p().func_74762_e("Arrows"), this.getMaxArrowCount(stack));
        final int toRemove = Math.min(maxArrows, stored);
        if (!simulate) {
            stored -= toRemove;
            stack.func_77978_p().func_74768_a("Arrows", stored);
        }
        return toRemove;
    }
    
    public static ItemStack findArrows(final EntityPlayer player) {
        final ItemStack offHand = player.func_184592_cb();
        final ItemStack mainHand = player.func_184614_ca();
        if (isArrow(offHand)) {
            return offHand;
        }
        if (isArrow(mainHand)) {
            return mainHand;
        }
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stack = player.field_71071_by.func_70301_a(i);
            if (isArrow(stack)) {
                return stack;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static boolean isArrow(final ItemStack stack) {
        return stack.func_77973_b().equals(Items.field_151032_g);
    }
    
    public static boolean addToPlayerInventory(final EntityPlayer player, final ItemStack stack) {
        if (stack.func_190926_b() || player == null) {
            return false;
        }
        final InventoryPlayer inv = player.field_71071_by;
        for (int i = 0; i < inv.field_70462_a.size(); ++i) {
            if (((ItemStack)inv.field_70462_a.get(i)).func_190926_b()) {
                inv.field_70462_a.set(i, (Object)stack.func_77946_l());
                return true;
            }
        }
        return false;
    }
    
    public int getMaxFluidAmount(final ItemStack stack) {
        if (!ItemQuiver.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        final int capacity = ((TypeEntry)ItemQuiver.typeMap.get(ItemHelper.getItemDamage(stack))).capacity;
        final int enchant = EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack);
        return capacity + capacity * enchant / 2;
    }
    
    @Override
    public int colorMultiplier(final ItemStack stack, final int tintIndex) {
        if (tintIndex == 2 && ColorHelper.hasColor0(stack)) {
            return ColorHelper.getColor0(stack);
        }
        if (tintIndex == 3 && ColorHelper.hasColor1(stack)) {
            return ColorHelper.getColor1(stack);
        }
        return super.colorMultiplier(stack, tintIndex);
    }
    
    public int getMaxColorIndex(final ItemStack stack) {
        return 1;
    }
    
    public void onModeChange(final EntityPlayer player, final ItemStack stack) {
        final int mode = this.getMode(stack);
        if (mode == 1) {
            player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187806_ee, SoundCategory.PLAYERS, 0.4f, 1.0f);
        }
        else {
            player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187604_bf, SoundCategory.PLAYERS, 0.2f, 0.6f);
        }
        ChatHelper.sendIndexedChatMessageToPlayer(player, (ITextComponent)new TextComponentTranslation("info.thermalinnovation.quiver.c." + mode, new Object[0]));
    }
    
    public EntityArrow createEntityArrow(final World world, final ItemStack item, final EntityLivingBase shooter) {
        final FluidStack fluid = this.getFluid(item);
        if (this.getMode(item) == 1 && fluid != null && fluid.amount >= 50) {
            final ItemStack arrowStack = PotionUtils.func_185188_a(new ItemStack(Items.field_185167_i), PotionUtils.func_185187_c(fluid.tag));
            return ((ItemTippedArrow)arrowStack.func_77973_b()).func_185052_a(world, arrowStack, shooter);
        }
        final ItemStack arrowStack = new ItemStack(Items.field_151032_g);
        return ((ItemArrow)arrowStack.func_77973_b()).func_185052_a(world, arrowStack, shooter);
    }
    
    public boolean isEmpty(final ItemStack item, final EntityLivingBase shooter) {
        return !isCreative(item) && (!(shooter instanceof EntityPlayer) || !((EntityPlayer)shooter).field_71075_bZ.field_75098_d) && this.getNumArrows(item) <= 0;
    }
    
    public void onArrowFired(final ItemStack item, final EntityLivingBase shooter) {
        if (shooter instanceof EntityPlayer) {
            final boolean creativeMode = ((EntityPlayer)shooter).field_71075_bZ.field_75098_d;
            this.removeArrows(item, 1, creativeMode);
            this.drain(item, 50, this.getMode(item) == 1 && !creativeMode);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomMeshDefinition((Item)this, stack -> new ModelResourceLocation(this.getRegistryName(), String.format("arrows=%s,color0=%s,color1=%s,fill=%s,type=%s", MathHelper.clamp((this.getNumArrows(stack) > 0) ? (1 + this.getScaledArrowsStored(stack, 4)) : 0, 0, 4), ColorHelper.hasColor0(stack) ? 1 : 0, ColorHelper.hasColor1(stack) ? 1 : 0, MathHelper.clamp((this.getFluidAmount(stack) > 0) ? (1 + this.getScaledFluidStored(stack, 12)) : 0, 0, 12), ((TypeEntry)ItemQuiver.typeMap.get(ItemHelper.getItemDamage(stack))).name)));
        for (final Map.Entry<Integer, ItemMulti.ItemEntry> entry : this.itemMap.entrySet()) {
            for (int arrows = 0; arrows < 5; ++arrows) {
                for (int color0 = 0; color0 < 2; ++color0) {
                    for (int color2 = 0; color2 < 2; ++color2) {
                        for (int fill = 0; fill < 13; ++fill) {
                            ModelBakery.registerItemVariants((Item)this, new ResourceLocation[] { (ResourceLocation)new ModelResourceLocation(this.getRegistryName(), String.format("arrows=%s,color0=%s,color1=%s,fill=%s,type=%s", arrows, color0, color2, fill, entry.getValue().name)) });
                        }
                    }
                }
            }
        }
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("quiver"));
        ThermalInnovation.proxy.addIModelRegister((IModelRegister)this);
        config();
        ItemQuiver.quiverBasic = this.addEntryItem(0, "standard0", ItemQuiver.CAPACITY_ARROW[0], ItemQuiver.CAPACITY_FLUID[0], EnumRarity.COMMON);
        ItemQuiver.quiverHardened = this.addEntryItem(1, "standard1", ItemQuiver.CAPACITY_ARROW[1], ItemQuiver.CAPACITY_FLUID[1], EnumRarity.COMMON);
        ItemQuiver.quiverReinforced = this.addEntryItem(2, "standard2", ItemQuiver.CAPACITY_ARROW[2], ItemQuiver.CAPACITY_FLUID[2], EnumRarity.UNCOMMON);
        ItemQuiver.quiverSignalum = this.addEntryItem(3, "standard3", ItemQuiver.CAPACITY_ARROW[3], ItemQuiver.CAPACITY_FLUID[3], EnumRarity.UNCOMMON);
        ItemQuiver.quiverResonant = this.addEntryItem(4, "standard4", ItemQuiver.CAPACITY_ARROW[4], ItemQuiver.CAPACITY_FLUID[4], EnumRarity.RARE);
        ItemQuiver.quiverCreative = this.addEntryItem(32000, "creative", ItemQuiver.CAPACITY_ARROW[4], ItemQuiver.CAPACITY_FLUID[4], EnumRarity.EPIC);
        return true;
    }
    
    public boolean initialize() {
        if (!ItemQuiver.enable) {
            return false;
        }
        RecipeHelper.addShapedRecipe(ItemQuiver.quiverBasic, new Object[] { "BB ", "XLS", "LXS", 'B', Items.field_151069_bo, 'L', "leather", 'S', "string", 'X', "ingotCopper" });
        RecipeHelper.addShapedUpgradeRecipe(ItemQuiver.quiverHardened, new Object[] { " R ", "IXI", "R R", 'I', "ingotInvar", 'R', "nuggetCopper", 'X', ItemQuiver.quiverBasic });
        RecipeHelper.addShapedUpgradeRecipe(ItemQuiver.quiverReinforced, new Object[] { " R ", "IXI", "R R", 'I', "ingotElectrum", 'R', "nuggetInvar", 'X', ItemQuiver.quiverHardened });
        RecipeHelper.addShapedUpgradeRecipe(ItemQuiver.quiverSignalum, new Object[] { " R ", "IXI", "R R", 'I', "ingotSignalum", 'R', "nuggetElectrum", 'X', ItemQuiver.quiverReinforced });
        RecipeHelper.addShapedUpgradeRecipe(ItemQuiver.quiverResonant, new Object[] { " R ", "IXI", "R R", 'I', "ingotEnderium", 'R', "nuggetSignalum", 'X', ItemQuiver.quiverSignalum });
        TFCrafting.addPotionFillRecipe(ItemQuiver.quiverBasic, new Object[] { ItemQuiver.quiverBasic, "cofh:potion" });
        TFCrafting.addPotionFillRecipe(ItemQuiver.quiverHardened, new Object[] { ItemQuiver.quiverHardened, "cofh:potion" });
        TFCrafting.addPotionFillRecipe(ItemQuiver.quiverReinforced, new Object[] { ItemQuiver.quiverReinforced, "cofh:potion" });
        TFCrafting.addPotionFillRecipe(ItemQuiver.quiverSignalum, new Object[] { ItemQuiver.quiverSignalum, "cofh:potion" });
        TFCrafting.addPotionFillRecipe(ItemQuiver.quiverResonant, new Object[] { ItemQuiver.quiverResonant, "cofh:potion" });
        TFCrafting.addPotionFillRecipe(ItemQuiver.quiverCreative, new Object[] { ItemQuiver.quiverCreative, "cofh:potion" });
        RecipeHelper.addColorRecipe(ItemQuiver.quiverBasic, new Object[] { ItemQuiver.quiverBasic, "dye" });
        RecipeHelper.addColorRecipe(ItemQuiver.quiverHardened, new Object[] { ItemQuiver.quiverHardened, "dye" });
        RecipeHelper.addColorRecipe(ItemQuiver.quiverReinforced, new Object[] { ItemQuiver.quiverReinforced, "dye" });
        RecipeHelper.addColorRecipe(ItemQuiver.quiverSignalum, new Object[] { ItemQuiver.quiverSignalum, "dye" });
        RecipeHelper.addColorRecipe(ItemQuiver.quiverResonant, new Object[] { ItemQuiver.quiverResonant, "dye" });
        RecipeHelper.addColorRecipe(ItemQuiver.quiverBasic, new Object[] { ItemQuiver.quiverBasic, "dye", "dye" });
        RecipeHelper.addColorRecipe(ItemQuiver.quiverHardened, new Object[] { ItemQuiver.quiverHardened, "dye", "dye" });
        RecipeHelper.addColorRecipe(ItemQuiver.quiverReinforced, new Object[] { ItemQuiver.quiverReinforced, "dye", "dye" });
        RecipeHelper.addColorRecipe(ItemQuiver.quiverSignalum, new Object[] { ItemQuiver.quiverSignalum, "dye", "dye" });
        RecipeHelper.addColorRecipe(ItemQuiver.quiverResonant, new Object[] { ItemQuiver.quiverResonant, "dye", "dye" });
        RecipeHelper.addColorRemoveRecipe(ItemQuiver.quiverBasic, new Object[] { ItemQuiver.quiverBasic });
        RecipeHelper.addColorRemoveRecipe(ItemQuiver.quiverHardened, new Object[] { ItemQuiver.quiverHardened });
        RecipeHelper.addColorRemoveRecipe(ItemQuiver.quiverReinforced, new Object[] { ItemQuiver.quiverReinforced });
        RecipeHelper.addColorRemoveRecipe(ItemQuiver.quiverSignalum, new Object[] { ItemQuiver.quiverSignalum });
        RecipeHelper.addColorRemoveRecipe(ItemQuiver.quiverResonant, new Object[] { ItemQuiver.quiverResonant });
        return true;
    }
    
    private static void config() {
        final String category = "Item.Quiver";
        ItemQuiver.enable = ThermalInnovation.CONFIG.get(category, "Enable", true);
        int capacity = 40;
        String comment = "Adjust this value to change the quantity of arrows stored by a Basic Alchemical Quiver. This base value will scale with item level.";
        capacity = ThermalInnovation.CONFIG.getConfiguration().getInt("BaseArrowCapacity", category, capacity, capacity / 5, capacity * 5, comment);
        for (int i = 0; i < ItemQuiver.CAPACITY_FLUID.length; ++i) {
            final int[] capacity_ARROW = ItemQuiver.CAPACITY_ARROW;
            final int n = i;
            capacity_ARROW[n] *= capacity;
        }
        capacity = 2000;
        comment = "Adjust this value to change the amount of Fluid (in mB) stored by a Basic Alchemical Quiver. This base value will scale with item level.";
        capacity = ThermalInnovation.CONFIG.getConfiguration().getInt("BaseFluidCapacity", category, capacity, capacity / 5, capacity * 5, comment);
        for (int i = 0; i < ItemQuiver.CAPACITY_FLUID.length; ++i) {
            final int[] capacity_FLUID = ItemQuiver.CAPACITY_FLUID;
            final int n2 = i;
            capacity_FLUID[n2] *= capacity;
        }
    }
    
    private void addEntry(final int metadata, final String name, final int arrows, final int capacity) {
        ItemQuiver.typeMap.put(metadata, (Object)new TypeEntry(name, arrows, capacity));
    }
    
    private ItemStack addEntryItem(final int metadata, final String name, final int arrows, final int capacity, final EnumRarity rarity) {
        this.addEntry(metadata, name, arrows, capacity);
        return this.addItem(metadata, name, rarity);
    }
    
    static {
        ItemQuiver.typeMap = (Int2ObjectOpenHashMap<TypeEntry>)new Int2ObjectOpenHashMap();
        CAPACITY_ARROW = new int[] { 1, 3, 6, 10, 15 };
        CAPACITY_FLUID = new int[] { 1, 3, 6, 10, 15 };
        ItemQuiver.enable = true;
    }
    
    public class TypeEntry
    {
        public final String name;
        public final int arrows;
        public final int capacity;
        
        TypeEntry(final String name, final int arrows, final int capacity) {
            this.name = name;
            this.arrows = arrows;
            this.capacity = capacity;
        }
    }
}
