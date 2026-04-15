// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.items;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ActionResult;
import net.minecraft.item.EnumAction;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.item.EnumRarity;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.Item;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.Entity;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.math.BlockPos;
import java.util.Set;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.enchantment.Enchantment;
import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.animation.ITimeValue;
import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.HorseArmorType;
import net.minecraft.entity.EntityLiving;
import net.minecraft.world.World;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import net.minecraftforge.common.IRarity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.bdew.gendustry.forestry.GeneSampleInfo;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001q;Q!\u0001\u0002\t\u0002-\t!bR3oKN\u000bW\u000e\u001d7f\u0015\t\u0019A!A\u0003ji\u0016l7O\u0003\u0002\u0006\r\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001\u0001\u0005\u0002\r\u001b5\t!AB\u0003\u000f\u0005!\u0005qB\u0001\u0006HK:,7+Y7qY\u0016\u001c\"!\u0004\t\u0011\u0005E)R\"\u0001\n\u000b\u0005\r\u0019\"B\u0001\u000b\u0007\u0003\ra\u0017NY\u0005\u0003-I\u0011\u0001BQ1tK&#X-\u001c\u0005\u000615!\t!G\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0003-AQaG\u0007\u0005Bq\tqbZ3u\u0007J,\u0017\r^5wKR\u000b'm\u001d\u000b\u0002;A\u0019a$I\u0012\u000e\u0003}Q\u0011\u0001I\u0001\u0006g\u000e\fG.Y\u0005\u0003E}\u0011Q!\u0011:sCf\u0004\"\u0001J\u0015\u000e\u0003\u0015R!AJ\u0014\u0002\u0017\r\u0014X-\u0019;jm\u0016$\u0018M\u0019\u0006\u0003Q!\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005)*#\u0001D\"sK\u0006$\u0018N^3UC\n\u001c\b\"\u0002\u0017\u000e\t\u0003j\u0013aC4fiN+(-\u0013;f[N$2AL\u00194!\tqr&\u0003\u00021?\t!QK\\5u\u0011\u0015\u00114\u00061\u0001$\u0003\r!\u0018M\u0019\u0005\u0006i-\u0002\r!N\u0001\tgV\u0014\u0017\n^3ngB\u0019a'O\u001e\u000e\u0003]R!\u0001O\u0014\u0002\tU$\u0018\u000e\\\u0005\u0003u]\u00121BT8o\u001dVdG\u000eT5tiB\u0011AhP\u0007\u0002{)\u0011ahJ\u0001\u0005SR,W.\u0003\u0002A{\tI\u0011\n^3n'R\f7m\u001b\u0005\u0006\u00056!\taQ\u0001\t]\u0016<8\u000b^1dWR\u00111\b\u0012\u0005\u0006\u000b\u0006\u0003\rAR\u0001\u0005S:4w\u000e\u0005\u0002H\u00156\t\u0001J\u0003\u0002J\t\u0005Aam\u001c:fgR\u0014\u00180\u0003\u0002L\u0011\nqq)\u001a8f'\u0006l\u0007\u000f\\3J]\u001a|\u0007\"B'\u000e\t\u0003q\u0015aB4fi&sgm\u001c\u000b\u0003\r>CQ\u0001\u0015'A\u0002m\nQa\u001d;bG.DQAU\u0007\u0005BM\u000bqcZ3u\u0013R,Wn\u0015;bG.$\u0015n\u001d9mCft\u0015-\\3\u0015\u0005Q[\u0006CA+Y\u001d\tqb+\u0003\u0002X?\u00051\u0001K]3eK\u001aL!!\u0017.\u0003\rM#(/\u001b8h\u0015\t9v\u0004C\u0003Q#\u0002\u00071\b")
public final class GeneSample
{
    public static String getItemStackDisplayName(final ItemStack stack) {
        return GeneSample$.MODULE$.func_77653_i(stack);
    }
    
    public static GeneSampleInfo getInfo(final ItemStack stack) {
        return GeneSample$.MODULE$.getInfo(stack);
    }
    
    public static ItemStack newStack(final GeneSampleInfo info) {
        return GeneSample$.MODULE$.newStack(info);
    }
    
    public static void getSubItems(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        GeneSample$.MODULE$.func_150895_a(tab, subItems);
    }
    
    public static CreativeTabs[] getCreativeTabs() {
        return GeneSample$.MODULE$.getCreativeTabs();
    }
    
    @SideOnly(Side.CLIENT)
    public static void registerItemModels() {
        GeneSample$.MODULE$.registerItemModels();
    }
    
    public static void net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(final String s) {
        GeneSample$.MODULE$.net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(s);
    }
    
    public static String modId() {
        return GeneSample$.MODULE$.modId();
    }
    
    public static String name() {
        return GeneSample$.MODULE$.name();
    }
    
    @SideOnly(Side.CLIENT)
    public static ItemStack getDefaultInstance() {
        return GeneSample$.MODULE$.func_190903_i();
    }
    
    public static IRarity getForgeRarity(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getForgeRarity(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void setTileEntityItemStackRenderer(final TileEntityItemStackRenderer tileEntityItemStackRenderer) {
        GeneSample$.MODULE$.setTileEntityItemStackRenderer(tileEntityItemStackRenderer);
    }
    
    @SideOnly(Side.CLIENT)
    public static TileEntityItemStackRenderer getTileEntityItemStackRenderer() {
        return GeneSample$.MODULE$.getTileEntityItemStackRenderer();
    }
    
    public static void onHorseArmorTick(final World world, final EntityLiving entityLiving, final ItemStack itemStack) {
        GeneSample$.MODULE$.onHorseArmorTick(world, entityLiving, itemStack);
    }
    
    public static String getHorseArmorTexture(final EntityLiving entityLiving, final ItemStack itemStack) {
        return GeneSample$.MODULE$.getHorseArmorTexture(entityLiving, itemStack);
    }
    
    public static HorseArmorType getHorseArmorType(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getHorseArmorType(itemStack);
    }
    
    public static int getItemBurnTime(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getItemBurnTime(itemStack);
    }
    
    public static boolean isShield(final ItemStack itemStack, final EntityLivingBase entityLivingBase) {
        return GeneSample$.MODULE$.isShield(itemStack, entityLivingBase);
    }
    
    public static boolean canDisableShield(final ItemStack itemStack, final ItemStack itemStack2, final EntityLivingBase entityLivingBase, final EntityLivingBase entityLivingBase2) {
        return GeneSample$.MODULE$.canDisableShield(itemStack, itemStack2, entityLivingBase, entityLivingBase2);
    }
    
    public static ImmutableMap<String, ITimeValue> getAnimationParameters(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase) {
        return (ImmutableMap<String, ITimeValue>)GeneSample$.MODULE$.getAnimationParameters(itemStack, world, entityLivingBase);
    }
    
    @Nullable
    public static ICapabilityProvider initCapabilities(final ItemStack itemStack, final NBTTagCompound nbtTagCompound) {
        return GeneSample$.MODULE$.initCapabilities(itemStack, nbtTagCompound);
    }
    
    @Nullable
    public static String getCreatorModId(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getCreatorModId(itemStack);
    }
    
    public static boolean canContinueUsing(final ItemStack itemStack, final ItemStack itemStack2) {
        return GeneSample$.MODULE$.canContinueUsing(itemStack, itemStack2);
    }
    
    public static boolean shouldCauseBlockBreakReset(final ItemStack itemStack, final ItemStack itemStack2) {
        return GeneSample$.MODULE$.shouldCauseBlockBreakReset(itemStack, itemStack2);
    }
    
    public static boolean shouldCauseReequipAnimation(final ItemStack itemStack, final ItemStack itemStack2, final boolean b) {
        return GeneSample$.MODULE$.shouldCauseReequipAnimation(itemStack, itemStack2, b);
    }
    
    public static boolean isBeaconPayment(final ItemStack itemStack) {
        return GeneSample$.MODULE$.isBeaconPayment(itemStack);
    }
    
    public static boolean canApplyAtEnchantingTable(final ItemStack itemStack, final Enchantment enchantment) {
        return GeneSample$.MODULE$.canApplyAtEnchantingTable(itemStack, enchantment);
    }
    
    public static int getItemEnchantability(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getItemEnchantability(itemStack);
    }
    
    public static int getHarvestLevel(final ItemStack itemStack, final String s, final EntityPlayer entityPlayer, final IBlockState blockState) {
        return GeneSample$.MODULE$.getHarvestLevel(itemStack, s, entityPlayer, blockState);
    }
    
    public static Set<String> getToolClasses(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getToolClasses(itemStack);
    }
    
    public static void setHarvestLevel(final String s, final int n) {
        GeneSample$.MODULE$.setHarvestLevel(s, n);
    }
    
    public static int getItemStackLimit(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getItemStackLimit(itemStack);
    }
    
    public static boolean canHarvestBlock(final IBlockState blockState, final ItemStack itemStack) {
        return GeneSample$.MODULE$.canHarvestBlock(blockState, itemStack);
    }
    
    public static boolean canDestroyBlockInCreative(final World world, final BlockPos blockPos, final ItemStack itemStack, final EntityPlayer entityPlayer) {
        return GeneSample$.MODULE$.canDestroyBlockInCreative(world, blockPos, itemStack, entityPlayer);
    }
    
    public static void setDamage(final ItemStack itemStack, final int n) {
        GeneSample$.MODULE$.setDamage(itemStack, n);
    }
    
    public static boolean isDamaged(final ItemStack itemStack) {
        return GeneSample$.MODULE$.isDamaged(itemStack);
    }
    
    public static int getMaxDamage(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getMaxDamage(itemStack);
    }
    
    public static int getRGBDurabilityForDisplay(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getRGBDurabilityForDisplay(itemStack);
    }
    
    public static double getDurabilityForDisplay(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getDurabilityForDisplay(itemStack);
    }
    
    public static boolean showDurabilityBar(final ItemStack itemStack) {
        return GeneSample$.MODULE$.showDurabilityBar(itemStack);
    }
    
    public static int getMetadata(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getMetadata(itemStack);
    }
    
    public static int getDamage(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getDamage(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderHelmetOverlay(final ItemStack itemStack, final EntityPlayer entityPlayer, final ScaledResolution scaledResolution, final float n) {
        GeneSample$.MODULE$.renderHelmetOverlay(itemStack, entityPlayer, scaledResolution, n);
    }
    
    public static boolean onEntitySwing(final EntityLivingBase entityLivingBase, final ItemStack itemStack) {
        return GeneSample$.MODULE$.onEntitySwing(entityLivingBase, itemStack);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static ModelBiped getArmorModel(final EntityLivingBase entityLivingBase, final ItemStack itemStack, final EntityEquipmentSlot entityEquipmentSlot, final ModelBiped modelBiped) {
        return GeneSample$.MODULE$.getArmorModel(entityLivingBase, itemStack, entityEquipmentSlot, modelBiped);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static FontRenderer getFontRenderer(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getFontRenderer(itemStack);
    }
    
    @Nullable
    public static String getArmorTexture(final ItemStack itemStack, final Entity entity, final EntityEquipmentSlot entityEquipmentSlot, final String s) {
        return GeneSample$.MODULE$.getArmorTexture(itemStack, entity, entityEquipmentSlot, s);
    }
    
    public static boolean isBookEnchantable(final ItemStack itemStack, final ItemStack itemStack2) {
        return GeneSample$.MODULE$.isBookEnchantable(itemStack, itemStack2);
    }
    
    @Nullable
    public static EntityEquipmentSlot getEquipmentSlot(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getEquipmentSlot(itemStack);
    }
    
    public static boolean isValidArmor(final ItemStack itemStack, final EntityEquipmentSlot entityEquipmentSlot, final Entity entity) {
        return GeneSample$.MODULE$.isValidArmor(itemStack, entityEquipmentSlot, entity);
    }
    
    public static void onArmorTick(final World world, final EntityPlayer entityPlayer, final ItemStack itemStack) {
        GeneSample$.MODULE$.onArmorTick(world, entityPlayer, itemStack);
    }
    
    public static boolean doesSneakBypassUse(final ItemStack itemStack, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return GeneSample$.MODULE$.doesSneakBypassUse(itemStack, blockAccess, blockPos, entityPlayer);
    }
    
    public static float getSmeltingExperience(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getSmeltingExperience(itemStack);
    }
    
    public static boolean onEntityItemUpdate(final EntityItem entityItem) {
        return GeneSample$.MODULE$.onEntityItemUpdate(entityItem);
    }
    
    @Nullable
    public static Entity createEntity(final World world, final Entity entity, final ItemStack itemStack) {
        return GeneSample$.MODULE$.createEntity(world, entity, itemStack);
    }
    
    public static boolean hasCustomEntity(final ItemStack itemStack) {
        return GeneSample$.MODULE$.hasCustomEntity(itemStack);
    }
    
    public static int getEntityLifespan(final ItemStack itemStack, final World world) {
        return GeneSample$.MODULE$.getEntityLifespan(itemStack, world);
    }
    
    public static boolean hasContainerItem(final ItemStack itemStack) {
        return GeneSample$.MODULE$.hasContainerItem(itemStack);
    }
    
    public static ItemStack getContainerItem(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getContainerItem(itemStack);
    }
    
    public static boolean onLeftClickEntity(final ItemStack itemStack, final EntityPlayer entityPlayer, final Entity entity) {
        return GeneSample$.MODULE$.onLeftClickEntity(itemStack, entityPlayer, entity);
    }
    
    public static void onUsingTick(final ItemStack itemStack, final EntityLivingBase entityLivingBase, final int n) {
        GeneSample$.MODULE$.onUsingTick(itemStack, entityLivingBase, n);
    }
    
    public static boolean onBlockStartBreak(final ItemStack itemStack, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return GeneSample$.MODULE$.onBlockStartBreak(itemStack, blockPos, entityPlayer);
    }
    
    public static void readNBTShareTag(final ItemStack itemStack, final NBTTagCompound nbtTagCompound) {
        GeneSample$.MODULE$.readNBTShareTag(itemStack, nbtTagCompound);
    }
    
    @Nullable
    public static NBTTagCompound getNBTShareTag(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getNBTShareTag(itemStack);
    }
    
    public static float getXpRepairRatio(final ItemStack itemStack) {
        return GeneSample$.MODULE$.getXpRepairRatio(itemStack);
    }
    
    public static Item setNoRepair() {
        return GeneSample$.MODULE$.setNoRepair();
    }
    
    public static boolean isRepairable() {
        return GeneSample$.MODULE$.isRepairable();
    }
    
    public static EnumActionResult onItemUseFirst(final EntityPlayer entityPlayer, final World world, final BlockPos blockPos, final EnumFacing enumFacing, final float n, final float n2, final float n3, final EnumHand enumHand) {
        return GeneSample$.MODULE$.onItemUseFirst(entityPlayer, world, blockPos, enumFacing, n, n2, n3, enumHand);
    }
    
    public static String getHighlightTip(final ItemStack itemStack, final String s) {
        return GeneSample$.MODULE$.getHighlightTip(itemStack, s);
    }
    
    public static boolean onDroppedByPlayer(final ItemStack itemStack, final EntityPlayer entityPlayer) {
        return GeneSample$.MODULE$.onDroppedByPlayer(itemStack, entityPlayer);
    }
    
    public static Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot entityEquipmentSlot, final ItemStack itemStack) {
        return (Multimap<String, AttributeModifier>)GeneSample$.MODULE$.getAttributeModifiers(entityEquipmentSlot, itemStack);
    }
    
    @Deprecated
    public static Multimap<String, AttributeModifier> getItemAttributeModifiers(final EntityEquipmentSlot entityEquipmentSlot) {
        return (Multimap<String, AttributeModifier>)GeneSample$.MODULE$.func_111205_h(entityEquipmentSlot);
    }
    
    public static boolean getIsRepairable(final ItemStack itemStack, final ItemStack itemStack2) {
        return GeneSample$.MODULE$.func_82789_a(itemStack, itemStack2);
    }
    
    public static boolean canItemEditBlocks() {
        return GeneSample$.MODULE$.func_82788_x();
    }
    
    public static Item setCreativeTab(final CreativeTabs creativeTabs) {
        return GeneSample$.MODULE$.func_77637_a(creativeTabs);
    }
    
    @Nullable
    public static CreativeTabs getCreativeTab() {
        return GeneSample$.MODULE$.func_77640_w();
    }
    
    public static int getItemEnchantability() {
        return GeneSample$.MODULE$.func_77619_b();
    }
    
    public static boolean isEnchantable(final ItemStack itemStack) {
        return GeneSample$.MODULE$.func_77616_k(itemStack);
    }
    
    @Deprecated
    public static EnumRarity getRarity(final ItemStack itemStack) {
        return GeneSample$.MODULE$.func_77613_e(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasEffect(final ItemStack itemStack) {
        return GeneSample$.MODULE$.func_77636_d(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void addInformation(final ItemStack itemStack, final World world, final List<String> list, final ITooltipFlag tooltipFlag) {
        GeneSample$.MODULE$.func_77624_a(itemStack, world, (List)list, tooltipFlag);
    }
    
    public static void onPlayerStoppedUsing(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase, final int n) {
        GeneSample$.MODULE$.func_77615_a(itemStack, world, entityLivingBase, n);
    }
    
    public static int getMaxItemUseDuration(final ItemStack itemStack) {
        return GeneSample$.MODULE$.func_77626_a(itemStack);
    }
    
    public static EnumAction getItemUseAction(final ItemStack itemStack) {
        return GeneSample$.MODULE$.func_77661_b(itemStack);
    }
    
    public static boolean isMap() {
        return GeneSample$.MODULE$.func_77643_m_();
    }
    
    public static void onCreated(final ItemStack itemStack, final World world, final EntityPlayer entityPlayer) {
        GeneSample$.MODULE$.func_77622_d(itemStack, world, entityPlayer);
    }
    
    public static void onUpdate(final ItemStack itemStack, final World world, final Entity entity, final int n, final boolean b) {
        GeneSample$.MODULE$.func_77663_a(itemStack, world, entity, n, b);
    }
    
    @Deprecated
    public static boolean hasContainerItem() {
        return GeneSample$.MODULE$.func_77634_r();
    }
    
    @Nullable
    public static Item getContainerItem() {
        return GeneSample$.MODULE$.func_77668_q();
    }
    
    public static boolean getShareTag() {
        return GeneSample$.MODULE$.func_77651_p();
    }
    
    public static Item setContainerItem(final Item item) {
        return GeneSample$.MODULE$.func_77642_a(item);
    }
    
    public static String getUnlocalizedName(final ItemStack itemStack) {
        return GeneSample$.MODULE$.func_77667_c(itemStack);
    }
    
    public static String getUnlocalizedName() {
        return GeneSample$.MODULE$.func_77658_a();
    }
    
    public static String getUnlocalizedNameInefficiently(final ItemStack itemStack) {
        return GeneSample$.MODULE$.func_77657_g(itemStack);
    }
    
    public static Item setUnlocalizedName(final String s) {
        return GeneSample$.MODULE$.func_77655_b(s);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean shouldRotateAroundWhenRendering() {
        return GeneSample$.MODULE$.func_77629_n_();
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean isFull3D() {
        return GeneSample$.MODULE$.func_77662_d();
    }
    
    public static Item setFull3D() {
        return GeneSample$.MODULE$.func_77664_n();
    }
    
    public static boolean itemInteractionForEntity(final ItemStack itemStack, final EntityPlayer entityPlayer, final EntityLivingBase entityLivingBase, final EnumHand enumHand) {
        return GeneSample$.MODULE$.func_111207_a(itemStack, entityPlayer, entityLivingBase, enumHand);
    }
    
    public static boolean canHarvestBlock(final IBlockState blockState) {
        return GeneSample$.MODULE$.func_150897_b(blockState);
    }
    
    public static boolean onBlockDestroyed(final ItemStack itemStack, final World world, final IBlockState blockState, final BlockPos blockPos, final EntityLivingBase entityLivingBase) {
        return GeneSample$.MODULE$.func_179218_a(itemStack, world, blockState, blockPos, entityLivingBase);
    }
    
    public static boolean hitEntity(final ItemStack itemStack, final EntityLivingBase entityLivingBase, final EntityLivingBase entityLivingBase2) {
        return GeneSample$.MODULE$.func_77644_a(itemStack, entityLivingBase, entityLivingBase2);
    }
    
    public static boolean isDamageable() {
        return GeneSample$.MODULE$.func_77645_m();
    }
    
    public static Item setMaxDamage(final int n) {
        return GeneSample$.MODULE$.func_77656_e(n);
    }
    
    @Deprecated
    public static int getMaxDamage() {
        return GeneSample$.MODULE$.func_77612_l();
    }
    
    public static Item setHasSubtypes(final boolean b) {
        return GeneSample$.MODULE$.func_77627_a(b);
    }
    
    public static boolean getHasSubtypes() {
        return GeneSample$.MODULE$.func_77614_k();
    }
    
    public static int getMetadata(final int n) {
        return GeneSample$.MODULE$.func_77647_b(n);
    }
    
    @Deprecated
    public static int getItemStackLimit() {
        return GeneSample$.MODULE$.func_77639_j();
    }
    
    public static ItemStack onItemUseFinish(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase) {
        return GeneSample$.MODULE$.func_77654_b(itemStack, world, entityLivingBase);
    }
    
    public static ActionResult<ItemStack> onItemRightClick(final World world, final EntityPlayer entityPlayer, final EnumHand enumHand) {
        return (ActionResult<ItemStack>)GeneSample$.MODULE$.func_77659_a(world, entityPlayer, enumHand);
    }
    
    public static float getDestroySpeed(final ItemStack itemStack, final IBlockState blockState) {
        return GeneSample$.MODULE$.func_150893_a(itemStack, blockState);
    }
    
    public static EnumActionResult onItemUse(final EntityPlayer entityPlayer, final World world, final BlockPos blockPos, final EnumHand enumHand, final EnumFacing enumFacing, final float n, final float n2, final float n3) {
        return GeneSample$.MODULE$.func_180614_a(entityPlayer, world, blockPos, enumHand, enumFacing, n, n2, n3);
    }
    
    public static Item setMaxStackSize(final int n) {
        return GeneSample$.MODULE$.func_77625_d(n);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasCustomProperties() {
        return GeneSample$.MODULE$.func_185040_i();
    }
    
    public static boolean updateItemStackNBT(final NBTTagCompound nbtTagCompound) {
        return GeneSample$.MODULE$.func_179215_a(nbtTagCompound);
    }
    
    @SideOnly(Side.CLIENT)
    @Nullable
    public static IItemPropertyGetter getPropertyGetter(final ResourceLocation resourceLocation) {
        return GeneSample$.MODULE$.func_185045_a(resourceLocation);
    }
    
    public static void addPropertyOverride(final ResourceLocation resourceLocation, final IItemPropertyGetter itemPropertyGetter) {
        GeneSample$.MODULE$.func_185043_a(resourceLocation, itemPropertyGetter);
    }
    
    public static Class<Item> getRegistryType() {
        return GeneSample$.MODULE$.getRegistryType();
    }
    
    @Nullable
    public static ResourceLocation getRegistryName() {
        return GeneSample$.MODULE$.getRegistryName();
    }
    
    public static IForgeRegistryEntry setRegistryName(final String s, final String s2) {
        return GeneSample$.MODULE$.setRegistryName(s, s2);
    }
    
    public static IForgeRegistryEntry setRegistryName(final ResourceLocation registryName) {
        return GeneSample$.MODULE$.setRegistryName(registryName);
    }
    
    public static IForgeRegistryEntry setRegistryName(final String registryName) {
        return GeneSample$.MODULE$.setRegistryName(registryName);
    }
}
