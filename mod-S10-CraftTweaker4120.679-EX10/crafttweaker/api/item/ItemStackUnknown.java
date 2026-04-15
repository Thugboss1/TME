// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.entity.IEntityItem;
import crafttweaker.api.world.IWorld;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.enchantments.IEnchantmentDefinition;
import crafttweaker.api.enchantments.IEnchantment;
import crafttweaker.api.block.IBlockState;
import crafttweaker.api.block.IBlockDefinition;
import crafttweaker.api.oredict.IOreDictEntry;
import crafttweaker.api.block.IBlock;
import crafttweaker.api.player.IPlayer;
import java.util.List;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.data.IData;

public final class ItemStackUnknown implements IItemStack
{
    public static final ItemStackUnknown INSTANCE;
    
    private ItemStackUnknown() {
    }
    
    @Override
    public IItemDefinition getDefinition() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean isItemBlock() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public String getName() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public String getDisplayName() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public void setDisplayName(final String name) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public int getMaxStackSize() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public void setMaxStackSize(final int size) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public float getBlockHardness() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public void setBlockHardness(final float hardness) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public int getDamage() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public int getMaxDamage() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public void setMaxDamage(final int damage) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IData getTag() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public ILiquidStack getLiquid() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public String getMark() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public int getAmount() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public List<IItemStack> getItems() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IItemStack[] getItemArray() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public List<ILiquidStack> getLiquids() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IItemStack amount(final int amount) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IIngredient or(final IIngredient ingredient) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IIngredient transformNew(final IItemTransformerNew transformer) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IIngredient only(final IItemCondition condition) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IIngredient marked(final String mark) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean matches(final IItemStack item) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean matchesExact(final IItemStack item) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean matches(final ILiquidStack liquid) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean contains(final IIngredient ingredient) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IItemStack applyTransform(final IItemStack item, final IPlayer byPlayer) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IItemStack applyNewTransform(final IItemStack item) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean hasNewTransformers() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean hasTransformers() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IIngredient transform(final IItemTransformer transformer) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public Object getInternal() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public String toCommandString() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public WeightedItemStack percent(final float p) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public WeightedItemStack weight(final float p) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IIngredient anyDamage() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IItemStack withDamage(final int damage) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IItemStack withAmount(final int amount) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IItemStack anyAmount() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IItemStack withTag(final IData tag) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IItemStack withEmptyTag() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IItemStack removeTag(final String tag) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IItemStack updateTag(final IData tagUpdate) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IBlock asBlock() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public List<IOreDictEntry> getOres() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IItemStack withDisplayName(final String name) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IItemStack withLore(final String[] lore) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public List<String> getToolClasses() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public int getItemEnchantability() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IItemStack getContainerItem() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean isBeaconPayment() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean canPlaceOn(final IBlockDefinition block) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean canDestroy(final IBlockDefinition block) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean canHarvestBlock(final IBlockState block) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public int getRepairCost() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public void setRepairCost(final int repairCost) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean canEditBlocks() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean isOnItemFrame() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean isItemEnchanted() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean isItemDamaged() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean isDamageable() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean isStackable() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public void addEnchantment(final IEnchantment enchantment) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean canApplyAtEnchantingTable(final IEnchantmentDefinition enchantment) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public List<IEnchantment> getEnchantments() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean isItemEnchantable() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean hasEffect() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean hasDisplayName() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public void clearCustomName() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean hasTag() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public void damageItem(final int amount, final IEntity entity) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public int getMetadata() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean getHasSubtypes() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public float getStrengthAgainstBlock(final IBlockState blockState) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IItemStack splitStack(final int amount) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean isEmpty() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public int getItemBurnTime() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean showsDurabilityBar() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean hasCustomEntity() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public boolean hasContainerItem() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IEntityItem createEntityItem(final IWorld world, final int x, final int y, final int z) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IEntityItem createEntityItem(final IWorld world, final IBlockPos pos) {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    @Override
    public IMutableItemStack mutable() {
        throw new IllegalStateException("ItemStackUnknown is only supposed to be used internally!");
    }
    
    static {
        INSTANCE = new ItemStackUnknown();
    }
}
