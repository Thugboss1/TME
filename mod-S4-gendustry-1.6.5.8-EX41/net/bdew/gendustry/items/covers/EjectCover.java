// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.items.covers;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ActionResult;
import net.minecraft.item.EnumAction;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.item.EnumRarity;
import net.minecraft.util.NonNullList;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.item.Item;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.Entity;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.math.BlockPos;
import java.util.Set;
import net.minecraft.block.state.IBlockState;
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
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.bdew.lib.covers.TileCoverable;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u00019;Q!\u0001\u0002\t\u00025\t!\"\u00126fGR\u001cuN^3s\u0015\t\u0019A!\u0001\u0004d_Z,'o\u001d\u0006\u0003\u000b\u0019\tQ!\u001b;f[NT!a\u0002\u0005\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0001\"AD\b\u000e\u0003\t1Q\u0001\u0005\u0002\t\u0002E\u0011!\"\u00126fGR\u001cuN^3s'\ry!#\u0007\t\u0003']i\u0011\u0001\u0006\u0006\u0003\u000bUQ!A\u0006\u0005\u0002\u00071L'-\u0003\u0002\u0019)\tA!)Y:f\u0013R,W\u000e\u0005\u0002\u001b95\t1D\u0003\u0002\u0004+%\u0011Qd\u0007\u0002\n\u0013R,WnQ8wKJDQaH\b\u0005\u0002\u0001\na\u0001P5oSRtD#A\u0007\t\u000b\tzA\u0011I\u0012\u0002\u001d%\u001c8i\u001c<feRK7m[5oOV\tA\u0005\u0005\u0002&Q5\taEC\u0001(\u0003\u0015\u00198-\u00197b\u0013\tIcEA\u0004C_>dW-\u00198\t\u000b-zA\u0011\t\u0017\u0002\u0017%\u001ch+\u00197jIRKG.\u001a\u000b\u0005I5\u0012D\bC\u0003/U\u0001\u0007q&\u0001\u0002uKB\u0011!\u0004M\u0005\u0003cm\u0011Q\u0002V5mK\u000e{g/\u001a:bE2,\u0007\"B\u001a+\u0001\u0004!\u0014\u0001B:jI\u0016\u0004\"!\u000e\u001e\u000e\u0003YR!a\u000e\u001d\u0002\tU$\u0018\u000e\u001c\u0006\u0003s)\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005m2$AC#ok64\u0015mY5oO\")QH\u000ba\u0001}\u0005)1\u000f^1dWB\u0011qHQ\u0007\u0002\u0001*\u0011\u0011\tO\u0001\u0005SR,W.\u0003\u0002D\u0001\nI\u0011\n^3n'R\f7m\u001b\u0005\u0006\u000b>!\tER\u0001\ni&\u001c7nQ8wKJ$Ba\u0012&L\u0019B\u0011Q\u0005S\u0005\u0003\u0013\u001a\u0012A!\u00168ji\")a\u0006\u0012a\u0001_!)1\u0007\u0012a\u0001i!)Q\n\u0012a\u0001}\u0005Q1m\u001c<feN#\u0018mY6")
public final class EjectCover
{
    public static ItemStack getDisplayItem(final TileCoverable te, final EnumFacing side, final ItemStack cover) {
        return EjectCover$.MODULE$.getDisplayItem(te, side, cover);
    }
    
    public static ItemStack onRemove(final ItemStack cover) {
        return EjectCover$.MODULE$.onRemove(cover);
    }
    
    public static ItemStack onInstall(final TileCoverable te, final EnumFacing side, final ItemStack cover, final EntityPlayerMP player) {
        return EjectCover$.MODULE$.onInstall(te, side, cover, player);
    }
    
    public static boolean isEmittingSignal(final TileCoverable te, final EnumFacing side, final ItemStack cover) {
        return EjectCover$.MODULE$.isEmittingSignal(te, side, cover);
    }
    
    public static boolean clickCover(final TileCoverable te, final EnumFacing side, final ItemStack cover, final EntityPlayer player) {
        return EjectCover$.MODULE$.clickCover(te, side, cover, player);
    }
    
    public static void tickCover(final TileCoverable te, final EnumFacing side, final ItemStack coverStack) {
        EjectCover$.MODULE$.tickCover(te, side, coverStack);
    }
    
    public static boolean isValidTile(final TileCoverable te, final EnumFacing side, final ItemStack stack) {
        return EjectCover$.MODULE$.isValidTile(te, side, stack);
    }
    
    public static boolean isCoverTicking() {
        return EjectCover$.MODULE$.isCoverTicking();
    }
    
    @SideOnly(Side.CLIENT)
    public static void registerItemModels() {
        EjectCover$.MODULE$.registerItemModels();
    }
    
    public static void net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(final String s) {
        EjectCover$.MODULE$.net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(s);
    }
    
    public static String modId() {
        return EjectCover$.MODULE$.modId();
    }
    
    public static String name() {
        return EjectCover$.MODULE$.name();
    }
    
    @SideOnly(Side.CLIENT)
    public static ItemStack getDefaultInstance() {
        return EjectCover$.MODULE$.func_190903_i();
    }
    
    public static IRarity getForgeRarity(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getForgeRarity(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void setTileEntityItemStackRenderer(final TileEntityItemStackRenderer tileEntityItemStackRenderer) {
        EjectCover$.MODULE$.setTileEntityItemStackRenderer(tileEntityItemStackRenderer);
    }
    
    @SideOnly(Side.CLIENT)
    public static TileEntityItemStackRenderer getTileEntityItemStackRenderer() {
        return EjectCover$.MODULE$.getTileEntityItemStackRenderer();
    }
    
    public static void onHorseArmorTick(final World world, final EntityLiving entityLiving, final ItemStack itemStack) {
        EjectCover$.MODULE$.onHorseArmorTick(world, entityLiving, itemStack);
    }
    
    public static String getHorseArmorTexture(final EntityLiving entityLiving, final ItemStack itemStack) {
        return EjectCover$.MODULE$.getHorseArmorTexture(entityLiving, itemStack);
    }
    
    public static HorseArmorType getHorseArmorType(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getHorseArmorType(itemStack);
    }
    
    public static int getItemBurnTime(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getItemBurnTime(itemStack);
    }
    
    public static boolean isShield(final ItemStack itemStack, final EntityLivingBase entityLivingBase) {
        return EjectCover$.MODULE$.isShield(itemStack, entityLivingBase);
    }
    
    public static boolean canDisableShield(final ItemStack itemStack, final ItemStack itemStack2, final EntityLivingBase entityLivingBase, final EntityLivingBase entityLivingBase2) {
        return EjectCover$.MODULE$.canDisableShield(itemStack, itemStack2, entityLivingBase, entityLivingBase2);
    }
    
    public static ImmutableMap<String, ITimeValue> getAnimationParameters(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase) {
        return (ImmutableMap<String, ITimeValue>)EjectCover$.MODULE$.getAnimationParameters(itemStack, world, entityLivingBase);
    }
    
    @Nullable
    public static ICapabilityProvider initCapabilities(final ItemStack itemStack, final NBTTagCompound nbtTagCompound) {
        return EjectCover$.MODULE$.initCapabilities(itemStack, nbtTagCompound);
    }
    
    @Nullable
    public static String getCreatorModId(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getCreatorModId(itemStack);
    }
    
    public static boolean canContinueUsing(final ItemStack itemStack, final ItemStack itemStack2) {
        return EjectCover$.MODULE$.canContinueUsing(itemStack, itemStack2);
    }
    
    public static boolean shouldCauseBlockBreakReset(final ItemStack itemStack, final ItemStack itemStack2) {
        return EjectCover$.MODULE$.shouldCauseBlockBreakReset(itemStack, itemStack2);
    }
    
    public static boolean shouldCauseReequipAnimation(final ItemStack itemStack, final ItemStack itemStack2, final boolean b) {
        return EjectCover$.MODULE$.shouldCauseReequipAnimation(itemStack, itemStack2, b);
    }
    
    public static boolean isBeaconPayment(final ItemStack itemStack) {
        return EjectCover$.MODULE$.isBeaconPayment(itemStack);
    }
    
    public static boolean canApplyAtEnchantingTable(final ItemStack itemStack, final Enchantment enchantment) {
        return EjectCover$.MODULE$.canApplyAtEnchantingTable(itemStack, enchantment);
    }
    
    public static int getItemEnchantability(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getItemEnchantability(itemStack);
    }
    
    public static int getHarvestLevel(final ItemStack itemStack, final String s, final EntityPlayer entityPlayer, final IBlockState blockState) {
        return EjectCover$.MODULE$.getHarvestLevel(itemStack, s, entityPlayer, blockState);
    }
    
    public static Set<String> getToolClasses(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getToolClasses(itemStack);
    }
    
    public static void setHarvestLevel(final String s, final int n) {
        EjectCover$.MODULE$.setHarvestLevel(s, n);
    }
    
    public static int getItemStackLimit(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getItemStackLimit(itemStack);
    }
    
    public static boolean canHarvestBlock(final IBlockState blockState, final ItemStack itemStack) {
        return EjectCover$.MODULE$.canHarvestBlock(blockState, itemStack);
    }
    
    public static boolean canDestroyBlockInCreative(final World world, final BlockPos blockPos, final ItemStack itemStack, final EntityPlayer entityPlayer) {
        return EjectCover$.MODULE$.canDestroyBlockInCreative(world, blockPos, itemStack, entityPlayer);
    }
    
    public static void setDamage(final ItemStack itemStack, final int n) {
        EjectCover$.MODULE$.setDamage(itemStack, n);
    }
    
    public static boolean isDamaged(final ItemStack itemStack) {
        return EjectCover$.MODULE$.isDamaged(itemStack);
    }
    
    public static int getMaxDamage(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getMaxDamage(itemStack);
    }
    
    public static int getRGBDurabilityForDisplay(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getRGBDurabilityForDisplay(itemStack);
    }
    
    public static double getDurabilityForDisplay(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getDurabilityForDisplay(itemStack);
    }
    
    public static boolean showDurabilityBar(final ItemStack itemStack) {
        return EjectCover$.MODULE$.showDurabilityBar(itemStack);
    }
    
    public static int getMetadata(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getMetadata(itemStack);
    }
    
    public static int getDamage(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getDamage(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderHelmetOverlay(final ItemStack itemStack, final EntityPlayer entityPlayer, final ScaledResolution scaledResolution, final float n) {
        EjectCover$.MODULE$.renderHelmetOverlay(itemStack, entityPlayer, scaledResolution, n);
    }
    
    public static boolean onEntitySwing(final EntityLivingBase entityLivingBase, final ItemStack itemStack) {
        return EjectCover$.MODULE$.onEntitySwing(entityLivingBase, itemStack);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static ModelBiped getArmorModel(final EntityLivingBase entityLivingBase, final ItemStack itemStack, final EntityEquipmentSlot entityEquipmentSlot, final ModelBiped modelBiped) {
        return EjectCover$.MODULE$.getArmorModel(entityLivingBase, itemStack, entityEquipmentSlot, modelBiped);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static FontRenderer getFontRenderer(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getFontRenderer(itemStack);
    }
    
    @Nullable
    public static String getArmorTexture(final ItemStack itemStack, final Entity entity, final EntityEquipmentSlot entityEquipmentSlot, final String s) {
        return EjectCover$.MODULE$.getArmorTexture(itemStack, entity, entityEquipmentSlot, s);
    }
    
    public static boolean isBookEnchantable(final ItemStack itemStack, final ItemStack itemStack2) {
        return EjectCover$.MODULE$.isBookEnchantable(itemStack, itemStack2);
    }
    
    @Nullable
    public static EntityEquipmentSlot getEquipmentSlot(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getEquipmentSlot(itemStack);
    }
    
    public static boolean isValidArmor(final ItemStack itemStack, final EntityEquipmentSlot entityEquipmentSlot, final Entity entity) {
        return EjectCover$.MODULE$.isValidArmor(itemStack, entityEquipmentSlot, entity);
    }
    
    public static void onArmorTick(final World world, final EntityPlayer entityPlayer, final ItemStack itemStack) {
        EjectCover$.MODULE$.onArmorTick(world, entityPlayer, itemStack);
    }
    
    public static boolean doesSneakBypassUse(final ItemStack itemStack, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return EjectCover$.MODULE$.doesSneakBypassUse(itemStack, blockAccess, blockPos, entityPlayer);
    }
    
    public static float getSmeltingExperience(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getSmeltingExperience(itemStack);
    }
    
    public static CreativeTabs[] getCreativeTabs() {
        return EjectCover$.MODULE$.getCreativeTabs();
    }
    
    public static boolean onEntityItemUpdate(final EntityItem entityItem) {
        return EjectCover$.MODULE$.onEntityItemUpdate(entityItem);
    }
    
    @Nullable
    public static Entity createEntity(final World world, final Entity entity, final ItemStack itemStack) {
        return EjectCover$.MODULE$.createEntity(world, entity, itemStack);
    }
    
    public static boolean hasCustomEntity(final ItemStack itemStack) {
        return EjectCover$.MODULE$.hasCustomEntity(itemStack);
    }
    
    public static int getEntityLifespan(final ItemStack itemStack, final World world) {
        return EjectCover$.MODULE$.getEntityLifespan(itemStack, world);
    }
    
    public static boolean hasContainerItem(final ItemStack itemStack) {
        return EjectCover$.MODULE$.hasContainerItem(itemStack);
    }
    
    public static ItemStack getContainerItem(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getContainerItem(itemStack);
    }
    
    public static boolean onLeftClickEntity(final ItemStack itemStack, final EntityPlayer entityPlayer, final Entity entity) {
        return EjectCover$.MODULE$.onLeftClickEntity(itemStack, entityPlayer, entity);
    }
    
    public static void onUsingTick(final ItemStack itemStack, final EntityLivingBase entityLivingBase, final int n) {
        EjectCover$.MODULE$.onUsingTick(itemStack, entityLivingBase, n);
    }
    
    public static boolean onBlockStartBreak(final ItemStack itemStack, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return EjectCover$.MODULE$.onBlockStartBreak(itemStack, blockPos, entityPlayer);
    }
    
    public static void readNBTShareTag(final ItemStack itemStack, final NBTTagCompound nbtTagCompound) {
        EjectCover$.MODULE$.readNBTShareTag(itemStack, nbtTagCompound);
    }
    
    @Nullable
    public static NBTTagCompound getNBTShareTag(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getNBTShareTag(itemStack);
    }
    
    public static float getXpRepairRatio(final ItemStack itemStack) {
        return EjectCover$.MODULE$.getXpRepairRatio(itemStack);
    }
    
    public static Item setNoRepair() {
        return EjectCover$.MODULE$.setNoRepair();
    }
    
    public static boolean isRepairable() {
        return EjectCover$.MODULE$.isRepairable();
    }
    
    public static EnumActionResult onItemUseFirst(final EntityPlayer entityPlayer, final World world, final BlockPos blockPos, final EnumFacing enumFacing, final float n, final float n2, final float n3, final EnumHand enumHand) {
        return EjectCover$.MODULE$.onItemUseFirst(entityPlayer, world, blockPos, enumFacing, n, n2, n3, enumHand);
    }
    
    public static String getHighlightTip(final ItemStack itemStack, final String s) {
        return EjectCover$.MODULE$.getHighlightTip(itemStack, s);
    }
    
    public static boolean onDroppedByPlayer(final ItemStack itemStack, final EntityPlayer entityPlayer) {
        return EjectCover$.MODULE$.onDroppedByPlayer(itemStack, entityPlayer);
    }
    
    public static Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot entityEquipmentSlot, final ItemStack itemStack) {
        return (Multimap<String, AttributeModifier>)EjectCover$.MODULE$.getAttributeModifiers(entityEquipmentSlot, itemStack);
    }
    
    @Deprecated
    public static Multimap<String, AttributeModifier> getItemAttributeModifiers(final EntityEquipmentSlot entityEquipmentSlot) {
        return (Multimap<String, AttributeModifier>)EjectCover$.MODULE$.func_111205_h(entityEquipmentSlot);
    }
    
    public static boolean getIsRepairable(final ItemStack itemStack, final ItemStack itemStack2) {
        return EjectCover$.MODULE$.func_82789_a(itemStack, itemStack2);
    }
    
    public static boolean canItemEditBlocks() {
        return EjectCover$.MODULE$.func_82788_x();
    }
    
    public static Item setCreativeTab(final CreativeTabs creativeTabs) {
        return EjectCover$.MODULE$.func_77637_a(creativeTabs);
    }
    
    @Nullable
    public static CreativeTabs getCreativeTab() {
        return EjectCover$.MODULE$.func_77640_w();
    }
    
    public static void getSubItems(final CreativeTabs creativeTabs, final NonNullList<ItemStack> list) {
        EjectCover$.MODULE$.func_150895_a(creativeTabs, (NonNullList)list);
    }
    
    public static int getItemEnchantability() {
        return EjectCover$.MODULE$.func_77619_b();
    }
    
    public static boolean isEnchantable(final ItemStack itemStack) {
        return EjectCover$.MODULE$.func_77616_k(itemStack);
    }
    
    @Deprecated
    public static EnumRarity getRarity(final ItemStack itemStack) {
        return EjectCover$.MODULE$.func_77613_e(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasEffect(final ItemStack itemStack) {
        return EjectCover$.MODULE$.func_77636_d(itemStack);
    }
    
    public static String getItemStackDisplayName(final ItemStack itemStack) {
        return EjectCover$.MODULE$.func_77653_i(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void addInformation(final ItemStack itemStack, final World world, final List<String> list, final ITooltipFlag tooltipFlag) {
        EjectCover$.MODULE$.func_77624_a(itemStack, world, (List)list, tooltipFlag);
    }
    
    public static void onPlayerStoppedUsing(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase, final int n) {
        EjectCover$.MODULE$.func_77615_a(itemStack, world, entityLivingBase, n);
    }
    
    public static int getMaxItemUseDuration(final ItemStack itemStack) {
        return EjectCover$.MODULE$.func_77626_a(itemStack);
    }
    
    public static EnumAction getItemUseAction(final ItemStack itemStack) {
        return EjectCover$.MODULE$.func_77661_b(itemStack);
    }
    
    public static boolean isMap() {
        return EjectCover$.MODULE$.func_77643_m_();
    }
    
    public static void onCreated(final ItemStack itemStack, final World world, final EntityPlayer entityPlayer) {
        EjectCover$.MODULE$.func_77622_d(itemStack, world, entityPlayer);
    }
    
    public static void onUpdate(final ItemStack itemStack, final World world, final Entity entity, final int n, final boolean b) {
        EjectCover$.MODULE$.func_77663_a(itemStack, world, entity, n, b);
    }
    
    @Deprecated
    public static boolean hasContainerItem() {
        return EjectCover$.MODULE$.func_77634_r();
    }
    
    @Nullable
    public static Item getContainerItem() {
        return EjectCover$.MODULE$.func_77668_q();
    }
    
    public static boolean getShareTag() {
        return EjectCover$.MODULE$.func_77651_p();
    }
    
    public static Item setContainerItem(final Item item) {
        return EjectCover$.MODULE$.func_77642_a(item);
    }
    
    public static String getUnlocalizedName(final ItemStack itemStack) {
        return EjectCover$.MODULE$.func_77667_c(itemStack);
    }
    
    public static String getUnlocalizedName() {
        return EjectCover$.MODULE$.func_77658_a();
    }
    
    public static String getUnlocalizedNameInefficiently(final ItemStack itemStack) {
        return EjectCover$.MODULE$.func_77657_g(itemStack);
    }
    
    public static Item setUnlocalizedName(final String s) {
        return EjectCover$.MODULE$.func_77655_b(s);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean shouldRotateAroundWhenRendering() {
        return EjectCover$.MODULE$.func_77629_n_();
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean isFull3D() {
        return EjectCover$.MODULE$.func_77662_d();
    }
    
    public static Item setFull3D() {
        return EjectCover$.MODULE$.func_77664_n();
    }
    
    public static boolean itemInteractionForEntity(final ItemStack itemStack, final EntityPlayer entityPlayer, final EntityLivingBase entityLivingBase, final EnumHand enumHand) {
        return EjectCover$.MODULE$.func_111207_a(itemStack, entityPlayer, entityLivingBase, enumHand);
    }
    
    public static boolean canHarvestBlock(final IBlockState blockState) {
        return EjectCover$.MODULE$.func_150897_b(blockState);
    }
    
    public static boolean onBlockDestroyed(final ItemStack itemStack, final World world, final IBlockState blockState, final BlockPos blockPos, final EntityLivingBase entityLivingBase) {
        return EjectCover$.MODULE$.func_179218_a(itemStack, world, blockState, blockPos, entityLivingBase);
    }
    
    public static boolean hitEntity(final ItemStack itemStack, final EntityLivingBase entityLivingBase, final EntityLivingBase entityLivingBase2) {
        return EjectCover$.MODULE$.func_77644_a(itemStack, entityLivingBase, entityLivingBase2);
    }
    
    public static boolean isDamageable() {
        return EjectCover$.MODULE$.func_77645_m();
    }
    
    public static Item setMaxDamage(final int n) {
        return EjectCover$.MODULE$.func_77656_e(n);
    }
    
    @Deprecated
    public static int getMaxDamage() {
        return EjectCover$.MODULE$.func_77612_l();
    }
    
    public static Item setHasSubtypes(final boolean b) {
        return EjectCover$.MODULE$.func_77627_a(b);
    }
    
    public static boolean getHasSubtypes() {
        return EjectCover$.MODULE$.func_77614_k();
    }
    
    public static int getMetadata(final int n) {
        return EjectCover$.MODULE$.func_77647_b(n);
    }
    
    @Deprecated
    public static int getItemStackLimit() {
        return EjectCover$.MODULE$.func_77639_j();
    }
    
    public static ItemStack onItemUseFinish(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase) {
        return EjectCover$.MODULE$.func_77654_b(itemStack, world, entityLivingBase);
    }
    
    public static ActionResult<ItemStack> onItemRightClick(final World world, final EntityPlayer entityPlayer, final EnumHand enumHand) {
        return (ActionResult<ItemStack>)EjectCover$.MODULE$.func_77659_a(world, entityPlayer, enumHand);
    }
    
    public static float getDestroySpeed(final ItemStack itemStack, final IBlockState blockState) {
        return EjectCover$.MODULE$.func_150893_a(itemStack, blockState);
    }
    
    public static EnumActionResult onItemUse(final EntityPlayer entityPlayer, final World world, final BlockPos blockPos, final EnumHand enumHand, final EnumFacing enumFacing, final float n, final float n2, final float n3) {
        return EjectCover$.MODULE$.func_180614_a(entityPlayer, world, blockPos, enumHand, enumFacing, n, n2, n3);
    }
    
    public static Item setMaxStackSize(final int n) {
        return EjectCover$.MODULE$.func_77625_d(n);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasCustomProperties() {
        return EjectCover$.MODULE$.func_185040_i();
    }
    
    public static boolean updateItemStackNBT(final NBTTagCompound nbtTagCompound) {
        return EjectCover$.MODULE$.func_179215_a(nbtTagCompound);
    }
    
    @SideOnly(Side.CLIENT)
    @Nullable
    public static IItemPropertyGetter getPropertyGetter(final ResourceLocation resourceLocation) {
        return EjectCover$.MODULE$.func_185045_a(resourceLocation);
    }
    
    public static void addPropertyOverride(final ResourceLocation resourceLocation, final IItemPropertyGetter itemPropertyGetter) {
        EjectCover$.MODULE$.func_185043_a(resourceLocation, itemPropertyGetter);
    }
    
    public static Class<Item> getRegistryType() {
        return EjectCover$.MODULE$.getRegistryType();
    }
    
    @Nullable
    public static ResourceLocation getRegistryName() {
        return EjectCover$.MODULE$.getRegistryName();
    }
    
    public static IForgeRegistryEntry setRegistryName(final String s, final String s2) {
        return EjectCover$.MODULE$.setRegistryName(s, s2);
    }
    
    public static IForgeRegistryEntry setRegistryName(final ResourceLocation registryName) {
        return EjectCover$.MODULE$.setRegistryName(registryName);
    }
    
    public static IForgeRegistryEntry setRegistryName(final String registryName) {
        return EjectCover$.MODULE$.setRegistryName(registryName);
    }
}
