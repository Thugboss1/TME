// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemFood;
import net.minecraft.item.Item;
import crafttweaker.api.item.IMutableItemStack;
import net.minecraft.tileentity.TileEntityFurnace;
import crafttweaker.api.entity.IEntity;
import crafttweaker.mc1120.enchantments.MCEnchantment;
import crafttweaker.api.data.DataString;
import crafttweaker.api.enchantments.IEnchantmentDefinition;
import net.minecraft.enchantment.Enchantment;
import crafttweaker.api.enchantments.IEnchantment;
import crafttweaker.api.block.IBlockState;
import crafttweaker.api.block.IBlockDefinition;
import crafttweaker.api.world.IBlockPos;
import net.minecraft.entity.item.EntityItem;
import crafttweaker.api.entity.IEntityItem;
import crafttweaker.api.world.IWorld;
import java.util.Collection;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import java.util.ArrayList;
import crafttweaker.api.oredict.IOreDictEntry;
import crafttweaker.mc1120.block.MCItemBlock;
import net.minecraft.util.ResourceLocation;
import crafttweaker.api.block.IBlock;
import crafttweaker.api.item.IItemTransformer;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.item.IngredientOr;
import crafttweaker.api.item.IItemCondition;
import crafttweaker.api.item.IngredientItem;
import crafttweaker.util.ArrayUtil;
import crafttweaker.api.item.IItemTransformerNew;
import crafttweaker.api.item.WeightedItemStack;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.api.minecraft.CraftTweakerMC;
import java.util.function.Predicate;
import java.util.Objects;
import net.minecraft.nbt.NBTTagCompound;
import crafttweaker.api.item.IIngredient;
import net.minecraftforge.fluids.FluidStack;
import crafttweaker.mc1120.liquid.MCLiquidStack;
import net.minecraftforge.fluids.FluidUtil;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.mc1120.actions.ActionSetStackMaxDamage;
import net.minecraft.nbt.NBTBase;
import crafttweaker.mc1120.data.NBTConverter;
import crafttweaker.api.data.DataMap;
import crafttweaker.mc1120.actions.ActionSetBlockHardness;
import net.minecraft.block.Block;
import crafttweaker.mc1120.actions.ActionSetStackSize;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.mc1120.game.MCGame;
import crafttweaker.mc1120.actions.ActionSetStackTranslation;
import net.minecraft.item.ItemBlock;
import crafttweaker.api.item.IItemDefinition;
import java.util.Collections;
import crafttweaker.api.data.IData;
import java.util.List;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IItemStack;

public class MCItemStack implements IItemStack
{
    public static final IItemStack EMPTY;
    private final ItemStack stack;
    protected final ItemStack origin;
    private final List<IItemStack> items;
    protected boolean matchTagExact;
    protected IData tag;
    private boolean wildcardSize;
    
    private MCItemStack() {
        this.matchTagExact = true;
        this.tag = null;
        this.stack = ItemStack.field_190927_a;
        this.origin = ItemStack.field_190927_a;
        this.items = (List<IItemStack>)Collections.singletonList(this);
    }
    
    public MCItemStack(final ItemStack itemStack) {
        this.matchTagExact = true;
        this.tag = null;
        if (itemStack.func_190926_b()) {
            throw new IllegalArgumentException("stack cannot be null");
        }
        this.stack = itemStack.func_77946_l();
        this.origin = itemStack;
        this.items = (List<IItemStack>)Collections.singletonList(this);
    }
    
    public MCItemStack(final ItemStack itemStack, final boolean wildcardSize) {
        this(itemStack);
        this.wildcardSize = wildcardSize;
    }
    
    protected MCItemStack(final ItemStack itemStack, final IData tag) {
        this.matchTagExact = true;
        this.tag = null;
        if (itemStack.func_190926_b()) {
            throw new IllegalArgumentException("stack cannot be null");
        }
        this.stack = itemStack;
        this.origin = itemStack;
        this.items = (List<IItemStack>)Collections.singletonList(this);
        this.tag = tag;
    }
    
    protected MCItemStack(final ItemStack itemStack, final IData tag, final boolean wildcardSize) {
        this.matchTagExact = true;
        this.tag = null;
        if (itemStack.func_190926_b()) {
            throw new IllegalArgumentException("stack cannot be null");
        }
        this.stack = itemStack;
        this.origin = itemStack;
        this.items = (List<IItemStack>)Collections.singletonList(this);
        this.tag = tag;
        this.wildcardSize = wildcardSize;
    }
    
    private MCItemStack(final ItemStack itemStack, final int unused) {
        this.matchTagExact = true;
        this.tag = null;
        if (itemStack.func_190926_b()) {
            throw new IllegalArgumentException("stack cannot be null");
        }
        this.stack = itemStack;
        this.origin = itemStack;
        this.items = (List<IItemStack>)Collections.singletonList(this);
    }
    
    public static MCItemStack createNonCopy(final ItemStack itemStack) {
        if (itemStack == null || itemStack.func_190926_b()) {
            return null;
        }
        return new MCItemStack(itemStack, -1);
    }
    
    @Override
    public IItemDefinition getDefinition() {
        return new MCItemDefinition(this.stack.func_77973_b().getRegistryName().toString(), this.stack.func_77973_b());
    }
    
    @Override
    public boolean isItemBlock() {
        return this.stack.func_77973_b() instanceof ItemBlock;
    }
    
    @Override
    public String getName() {
        return this.stack.func_77977_a();
    }
    
    @Override
    public String getDisplayName() {
        return this.stack.func_82833_r();
    }
    
    @Override
    public void setDisplayName(final String name) {
        final ActionSetStackTranslation action = new ActionSetStackTranslation(this, this.getName() + ".name", name);
        MCGame.TRANSLATION_ACTIONS.add(action);
        CraftTweakerAPI.apply(action);
    }
    
    @Override
    public int getMaxStackSize() {
        return this.stack.func_77976_d();
    }
    
    @Override
    public void setMaxStackSize(final int size) {
        CraftTweakerAPI.apply(new ActionSetStackSize((ItemStack)this.getInternal(), size));
    }
    
    @Override
    public float getBlockHardness() {
        return Block.func_149634_a(this.stack.func_77973_b()).field_149782_v;
    }
    
    @Override
    public void setBlockHardness(final float hardness) {
        CraftTweakerAPI.apply(new ActionSetBlockHardness(this.stack, hardness));
    }
    
    @Override
    public int getDamage() {
        return this.stack.func_77952_i();
    }
    
    @Override
    public IData getTag() {
        if (this.tag == null) {
            if (this.stack.func_77978_p() == null) {
                return DataMap.EMPTY;
            }
            this.tag = NBTConverter.from((NBTBase)this.stack.func_77978_p(), true);
        }
        return this.tag;
    }
    
    @Override
    public int getMaxDamage() {
        return this.stack.func_77958_k();
    }
    
    @Override
    public void setMaxDamage(final int damage) {
        CraftTweakerAPI.apply(new ActionSetStackMaxDamage(this.stack, damage));
    }
    
    @Override
    public ILiquidStack getLiquid() {
        final FluidStack liquid = FluidUtil.getFluidContained(this.stack);
        return (liquid == null) ? null : new MCLiquidStack(liquid);
    }
    
    @Override
    public IIngredient anyDamage() {
        final ItemStack result = new ItemStack(this.stack.func_77973_b(), this.stack.func_190916_E(), 32767);
        result.func_77982_d(this.stack.func_77978_p());
        return new MCItemStack(result, this.tag);
    }
    
    @Override
    public IItemStack withDamage(final int damage) {
        final ItemStack result = new ItemStack(this.stack.func_77973_b(), this.stack.func_190916_E(), damage);
        result.func_77982_d(this.stack.func_77978_p());
        return new MCItemStack(result, this.tag);
    }
    
    @Override
    public IItemStack anyAmount() {
        final ItemStack result = new ItemStack(this.stack.func_77973_b(), 1, this.stack.func_77952_i());
        result.func_77982_d(this.stack.func_77978_p());
        return new MCItemStack(result, this.tag, true);
    }
    
    @Override
    public IItemStack withAmount(final int amount) {
        final ItemStack result = new ItemStack(this.stack.func_77973_b(), amount, this.stack.func_77952_i());
        result.func_77982_d(this.stack.func_77978_p());
        return new MCItemStack(result, this.tag);
    }
    
    @Override
    public IItemStack withTag(final IData tag, final boolean matchTagExact) {
        final ItemStack result = new ItemStack(this.stack.func_77973_b(), this.stack.func_190916_E(), this.stack.func_77952_i());
        if (tag == null) {
            result.func_77982_d((NBTTagCompound)null);
        }
        else {
            result.func_77982_d((NBTTagCompound)NBTConverter.from(tag));
        }
        final MCItemStack out = new MCItemStack(result, tag);
        out.matchTagExact = matchTagExact;
        return out;
    }
    
    @Override
    public boolean getMatchTagExact() {
        return this.matchTagExact;
    }
    
    @Override
    public IItemStack withTag(final IData tag) {
        return this.withTag(tag, true);
    }
    
    @Override
    public IItemStack updateTag(final IData tagUpdate) {
        return this.updateTag(tagUpdate, true);
    }
    
    @Override
    public IItemStack withEmptyTag() {
        final ItemStack result = new ItemStack(this.stack.func_77973_b(), this.stack.func_190916_E(), this.stack.func_77952_i());
        result.func_77982_d(new NBTTagCompound());
        return new MCItemStack(result, NBTConverter.from((NBTBase)new NBTTagCompound(), true));
    }
    
    @Override
    public IItemStack updateTag(final IData tagUpdate, final boolean matchTagExact) {
        if (this.tag == null) {
            if (this.stack.func_77978_p() == null) {
                return this.withTag(tagUpdate, matchTagExact);
            }
            this.tag = NBTConverter.from((NBTBase)this.stack.func_77978_p(), true);
        }
        final IData updated = this.tag.update(tagUpdate);
        return this.withTag(updated, matchTagExact);
    }
    
    @Override
    public IItemStack removeTag(final String tag) {
        final ItemStack result = this.stack.func_77946_l();
        if (tag == null) {
            result.func_77982_d((NBTTagCompound)null);
        }
        else {
            result.func_77978_p().func_82580_o(tag);
        }
        final IData dataTag = NBTConverter.from((NBTBase)result.func_77978_p(), false);
        return new MCItemStack(result, dataTag);
    }
    
    @Override
    public String getMark() {
        return null;
    }
    
    @Override
    public int getAmount() {
        return this.stack.func_190916_E();
    }
    
    @Override
    public List<IItemStack> getItems() {
        return this.items;
    }
    
    @Override
    public IItemStack[] getItemArray() {
        return this.getItems().toArray(new IItemStack[0]);
    }
    
    @Override
    public List<ILiquidStack> getLiquids() {
        return this.items.stream().filter(Objects::nonNull).map((Function<? super Object, ?>)CraftTweakerMC::getItemStack).map((Function<? super Object, ?>)FluidUtil::getFluidContained).filter(Objects::nonNull).map((Function<? super Object, ?>)CraftTweakerMC::getILiquidStack).collect((Collector<? super Object, ?, List<ILiquidStack>>)Collectors.toList());
    }
    
    @Override
    public IItemStack amount(final int amount) {
        return this.withAmount(amount);
    }
    
    @Override
    public WeightedItemStack percent(final float chance) {
        return new WeightedItemStack(this, chance * 0.01f);
    }
    
    @Override
    public WeightedItemStack weight(final float chance) {
        return new WeightedItemStack(this, chance);
    }
    
    @Override
    public IIngredient transformNew(final IItemTransformerNew transformer) {
        return new IngredientItem(this, null, ArrayUtil.EMPTY_CONDITIONS, new IItemTransformerNew[] { transformer }, ArrayUtil.EMPTY_TRANSFORMERS_NEW);
    }
    
    @Override
    public IIngredient only(final IItemCondition condition) {
        return new IngredientItem(this, null, new IItemCondition[] { condition }, ArrayUtil.EMPTY_TRANSFORMERS, ArrayUtil.EMPTY_TRANSFORMERS_NEW);
    }
    
    @Override
    public IIngredient marked(final String mark) {
        return new IngredientItem(this, mark, ArrayUtil.EMPTY_CONDITIONS, ArrayUtil.EMPTY_TRANSFORMERS, ArrayUtil.EMPTY_TRANSFORMERS_NEW);
    }
    
    @Override
    public IIngredient or(final IIngredient ingredient) {
        return new IngredientOr(this, ingredient);
    }
    
    @Override
    public boolean matches(final IItemStack item) {
        if (item == null) {
            return false;
        }
        final ItemStack internal = (ItemStack)item.getInternal();
        if (this.stack.func_77942_o() && this.matchTagExact) {
            return this.matchesExact(item);
        }
        return !internal.func_190926_b() && !this.stack.func_190926_b() && internal.func_77973_b() == this.stack.func_77973_b() && (this.wildcardSize || internal.func_190916_E() >= this.stack.func_190916_E()) && (this.stack.func_77952_i() == 32767 || internal.func_77952_i() == 32767 || this.stack.func_77952_i() == internal.func_77952_i() || (!this.stack.func_77981_g() && !this.stack.func_77973_b().func_77645_m()));
    }
    
    @Override
    public boolean matchesExact(final IItemStack item) {
        if (item == null) {
            return false;
        }
        final ItemStack internal = (ItemStack)item.getInternal();
        final NBTTagCompound internalTag = internal.func_77978_p();
        final NBTTagCompound stackTag = this.stack.func_77978_p();
        if (internal.func_77942_o() != this.stack.func_77942_o()) {
            return false;
        }
        final boolean itemMatches = this.stack.func_77973_b() == internal.func_77973_b() && (this.stack.func_77952_i() == 32767 || internal.func_77952_i() == 32767 || this.stack.func_77960_j() == internal.func_77960_j());
        if (itemMatches) {
            if (internalTag == null && stackTag == null) {
                return true;
            }
            if (!NBTConverter.from((NBTBase)internalTag, true).contains(NBTConverter.from((NBTBase)stackTag, true))) {
                return false;
            }
        }
        return itemMatches;
    }
    
    @Override
    public boolean matches(final ILiquidStack liquid) {
        return false;
    }
    
    @Override
    public boolean contains(final IIngredient ingredient) {
        if (ingredient == null) {
            return false;
        }
        final List<IItemStack> iitems = ingredient.getItems();
        return iitems != null && iitems.size() == 1 && this.matches(iitems.get(0));
    }
    
    @Override
    public IItemStack applyTransform(final IItemStack item, final IPlayer byPlayer) {
        return item;
    }
    
    @Override
    public IItemStack applyNewTransform(final IItemStack item) {
        return item;
    }
    
    @Override
    public boolean hasNewTransformers() {
        return false;
    }
    
    @Override
    public boolean hasTransformers() {
        return false;
    }
    
    @Override
    public IIngredient transform(final IItemTransformer transformer) {
        return new IngredientItem(this, null, ArrayUtil.EMPTY_CONDITIONS, ArrayUtil.EMPTY_TRANSFORMERS, new IItemTransformer[] { transformer });
    }
    
    @Override
    public Object getInternal() {
        return this.stack;
    }
    
    @Override
    public IBlock asBlock() {
        final ResourceLocation name = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)Block.func_149634_a(this.stack.func_77973_b()));
        if (Block.field_149771_c.func_148741_d((Object)name)) {
            return new MCItemBlock(this.stack);
        }
        throw new ClassCastException("This item is not a block");
    }
    
    @Override
    public List<IOreDictEntry> getOres() {
        final List<IOreDictEntry> result = new ArrayList<IOreDictEntry>();
        for (final String key : OreDictionary.getOreNames()) {
            for (final ItemStack is : OreDictionary.getOres(key)) {
                if (is.func_77973_b() == this.stack.func_77973_b() && (is.func_77952_i() == 32767 || is.func_77952_i() == this.stack.func_77952_i())) {
                    result.add(CraftTweakerAPI.oreDict.get(key));
                    break;
                }
            }
        }
        return result;
    }
    
    @Override
    public IItemStack withDisplayName(final String name) {
        NBTTagCompound tagComp;
        if (!this.stack.func_77942_o() || this.stack.func_77978_p() == null) {
            tagComp = new NBTTagCompound();
        }
        else {
            tagComp = this.stack.func_77978_p();
        }
        NBTTagCompound display;
        if (!tagComp.func_74764_b("display") || !(tagComp.func_74781_a("display") instanceof NBTTagCompound)) {
            display = new NBTTagCompound();
        }
        else {
            display = (NBTTagCompound)tagComp.func_74781_a("display");
        }
        display.func_74778_a("Name", name);
        tagComp.func_74782_a("display", (NBTBase)display);
        final ItemStack newStack = this.stack.func_77946_l();
        newStack.func_77982_d(tagComp);
        return new MCItemStack(newStack);
    }
    
    @Override
    public IItemStack withLore(final String[] lore) {
        NBTTagCompound tagComp;
        if (!this.stack.func_77942_o() || this.stack.func_77978_p() == null) {
            tagComp = new NBTTagCompound();
        }
        else {
            tagComp = this.stack.func_77978_p();
        }
        NBTTagCompound display;
        if (!tagComp.func_74764_b("display") || !(tagComp.func_74781_a("display") instanceof NBTTagCompound)) {
            display = new NBTTagCompound();
        }
        else {
            display = (NBTTagCompound)tagComp.func_74781_a("display");
        }
        NBTTagList loreList;
        if (!display.func_74764_b("Lore") || !(display.func_74781_a("Lore") instanceof NBTTagList)) {
            loreList = new NBTTagList();
        }
        else {
            loreList = (NBTTagList)display.func_74781_a("Lore");
        }
        for (final String s : lore) {
            loreList.func_74742_a((NBTBase)new NBTTagString(s));
        }
        display.func_74782_a("Lore", (NBTBase)loreList);
        tagComp.func_74782_a("display", (NBTBase)display);
        final ItemStack newStack = this.stack.func_77946_l();
        newStack.func_77982_d(tagComp);
        return new MCItemStack(newStack);
    }
    
    @Override
    public List<String> getToolClasses() {
        return new ArrayList<String>(this.stack.func_77973_b().getToolClasses(this.stack));
    }
    
    @Override
    public int getItemEnchantability() {
        return this.stack.func_77973_b().getItemEnchantability(this.stack);
    }
    
    @Override
    public IItemStack getContainerItem() {
        return new MCItemStack(this.stack.func_77973_b().getContainerItem(this.stack));
    }
    
    @Override
    public boolean hasContainerItem() {
        return this.stack.func_77973_b().hasContainerItem(this.stack);
    }
    
    @Override
    public IEntityItem createEntityItem(final IWorld world, final int x, final int y, final int z) {
        return CraftTweakerMC.getIEntityItem(new EntityItem(CraftTweakerMC.getWorld(world), (double)x, (double)y, (double)z, this.stack));
    }
    
    @Override
    public IEntityItem createEntityItem(final IWorld world, final float x, final float y, final float z) {
        return CraftTweakerMC.getIEntityItem(new EntityItem(CraftTweakerMC.getWorld(world), (double)x, (double)y, (double)z, this.stack));
    }
    
    @Override
    public IEntityItem createEntityItem(final IWorld world, final IBlockPos pos) {
        return this.createEntityItem(world, pos.getX(), pos.getY(), pos.getZ());
    }
    
    @Override
    public boolean isBeaconPayment() {
        return this.stack.func_77973_b().isBeaconPayment(this.stack);
    }
    
    @Override
    public boolean canPlaceOn(final IBlockDefinition block) {
        return this.stack.func_179547_d((Block)block.getInternal());
    }
    
    @Override
    public boolean canDestroy(final IBlockDefinition block) {
        return this.stack.func_179544_c((Block)block.getInternal());
    }
    
    @Override
    public boolean canHarvestBlock(final IBlockState block) {
        return this.stack.func_150998_b((net.minecraft.block.state.IBlockState)block.getInternal());
    }
    
    @Override
    public int getRepairCost() {
        return this.stack.func_82838_A();
    }
    
    @Override
    public void setRepairCost(final int repairCost) {
        this.stack.func_82841_c(repairCost);
    }
    
    @Override
    public boolean canEditBlocks() {
        return false;
    }
    
    @Override
    public boolean isOnItemFrame() {
        return this.stack.func_82839_y();
    }
    
    @Override
    public boolean isItemEnchanted() {
        return this.stack.func_77948_v();
    }
    
    @Override
    public boolean isItemDamaged() {
        return this.stack.func_77951_h();
    }
    
    @Override
    public boolean isDamageable() {
        return this.stack.func_77984_f();
    }
    
    @Override
    public boolean isStackable() {
        return this.stack.func_77985_e();
    }
    
    @Override
    public void addEnchantment(final IEnchantment enchantment) {
        this.stack.func_77966_a((Enchantment)enchantment.getDefinition().getInternal(), enchantment.getLevel());
    }
    
    @Override
    public boolean canApplyAtEnchantingTable(final IEnchantmentDefinition enchantment) {
        return this.stack.func_77973_b().canApplyAtEnchantingTable(this.stack, (Enchantment)enchantment.getInternal());
    }
    
    @Override
    public List<IEnchantment> getEnchantments() {
        final ArrayList<IEnchantment> output = new ArrayList<IEnchantment>();
        if (this.stack.func_190926_b() || !this.stack.func_77942_o()) {
            return output;
        }
        final IData tag = NBTConverter.from((NBTBase)this.stack.func_77978_p(), false);
        if (tag.contains(new DataString("ench"))) {
            final List<IData> enchantmentList = tag.memberGet("ench").asList();
            enchantmentList.stream().filter(ench -> {
                final boolean b;
                if (ench.contains(new DataString("id"))) {
                    if (ench.contains(new DataString("lvl"))) {
                        return b;
                    }
                }
                return b;
            }).forEach(ench -> output.add(new MCEnchantment(ench.memberGet("id").asInt(), ench.memberGet("lvl").asInt())));
        }
        return output;
    }
    
    @Override
    public boolean isItemEnchantable() {
        return this.stack.func_77956_u();
    }
    
    @Override
    public boolean hasEffect() {
        return this.stack.func_77962_s();
    }
    
    @Override
    public boolean hasDisplayName() {
        return this.stack.func_82837_s();
    }
    
    @Override
    public void clearCustomName() {
        this.stack.func_135074_t();
    }
    
    @Override
    public boolean hasTag() {
        return this.stack.func_77942_o();
    }
    
    @Override
    public void damageItem(final int amount, final IEntity entity) {
        CraftTweakerAPI.logWarning("Cannot damage IItemStack, make it mutable with `mutable` first!");
    }
    
    @Override
    public int getMetadata() {
        return this.stack.func_77960_j();
    }
    
    @Override
    public boolean getHasSubtypes() {
        return this.stack.func_77981_g();
    }
    
    @Override
    public float getStrengthAgainstBlock(final IBlockState blockState) {
        return this.stack.func_150997_a((net.minecraft.block.state.IBlockState)blockState.getInternal());
    }
    
    @Override
    public IItemStack splitStack(final int amount) {
        return new MCItemStack(this.stack.func_77979_a(amount));
    }
    
    @Override
    public boolean isEmpty() {
        return this.stack.func_190926_b();
    }
    
    @Override
    public int getItemBurnTime() {
        return TileEntityFurnace.func_145952_a(this.stack);
    }
    
    @Override
    public boolean showsDurabilityBar() {
        return this.stack.func_77973_b().showDurabilityBar(this.stack);
    }
    
    @Override
    public boolean hasCustomEntity() {
        return this.stack.func_77973_b().hasCustomEntity(this.stack);
    }
    
    @Override
    public IMutableItemStack mutable() {
        return this.origin.func_190926_b() ? null : new MCMutableItemStack(this.origin);
    }
    
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 41 * hash + this.stack.func_77973_b().hashCode();
        hash = 41 * hash + this.stack.func_77952_i();
        hash = 41 * hash + this.stack.func_190916_E();
        hash = 41 * hash + ((this.stack.func_77978_p() == null) ? 0 : this.stack.func_77978_p().hashCode());
        hash = 41 * hash + (this.wildcardSize ? 1 : 0);
        return hash;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final MCItemStack other = (MCItemStack)obj;
        return this.stack.func_77973_b() == other.stack.func_77973_b() && this.stack.func_77952_i() == other.stack.func_77952_i() && this.stack.func_190916_E() == other.stack.func_190916_E() && (this.stack.func_77978_p() == other.stack.func_77978_p() || !this.stack.equals(other.stack)) && this.wildcardSize == other.wildcardSize;
    }
    
    @Override
    public String toString() {
        final StringBuilder result = new StringBuilder();
        result.append('<');
        result.append(Item.field_150901_e.func_177774_c((Object)this.stack.func_77973_b()));
        if (this.stack.func_77952_i() == 32767) {
            result.append(":*");
        }
        else if (this.stack.func_77952_i() > 0) {
            result.append(':').append(this.stack.func_77952_i());
        }
        result.append('>');
        if (this.stack.func_77978_p() != null) {
            result.append(".withTag(");
            result.append(NBTConverter.from((NBTBase)this.stack.func_77978_p(), this.wildcardSize).toString());
            result.append(")");
        }
        if (!this.wildcardSize && this.stack.func_190916_E() > 1) {
            result.append(" * ").append(this.stack.func_190916_E());
        }
        return result.toString();
    }
    
    @Override
    public String toCommandString() {
        return this.toString();
    }
    
    @Override
    public boolean isFood() {
        return this.stack.func_77973_b() instanceof ItemFood;
    }
    
    @Override
    public float getSaturation() {
        if (this.isFood()) {
            final ItemFood item = (ItemFood)this.stack.func_77973_b();
            return item.func_150906_h(this.stack);
        }
        return 0.0f;
    }
    
    @Override
    public int getHealAmount() {
        if (this.isFood()) {
            final ItemFood item = (ItemFood)this.stack.func_77973_b();
            return item.func_150905_g(this.stack);
        }
        return 0;
    }
    
    @Override
    public int getHarvestLevel(final String toolClass) {
        return this.stack.func_77973_b().getHarvestLevel(this.stack, toolClass, (EntityPlayer)null, (net.minecraft.block.state.IBlockState)null);
    }
    
    @Override
    public int getHarvestLevel(final String toolClass, final IPlayer player, final IBlockState blockState) {
        return this.stack.func_77973_b().getHarvestLevel(this.stack, toolClass, CraftTweakerMC.getPlayer(player), CraftTweakerMC.getBlockState(blockState));
    }
    
    static {
        EMPTY = new MCItemStack();
    }
}
