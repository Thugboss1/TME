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
import scala.Option;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.bdew.lib.covers.TileCoverable;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005Eq!B\u0001\u0003\u0011\u0003i\u0011\u0001E#se>\u00148+\u001a8t_J\u001cuN^3s\u0015\t\u0019A!\u0001\u0004d_Z,'o\u001d\u0006\u0003\u000b\u0019\tQ!\u001b;f[NT!a\u0002\u0005\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0001\"AD\b\u000e\u0003\t1Q\u0001\u0005\u0002\t\u0002E\u0011\u0001#\u0012:s_J\u001cVM\\:pe\u000e{g/\u001a:\u0014\u0007=\u0011\u0012\u0004\u0005\u0002\u0014/5\tAC\u0003\u0002\u0006+)\u0011a\u0003C\u0001\u0004Y&\u0014\u0017B\u0001\r\u0015\u0005!\u0011\u0015m]3Ji\u0016l\u0007C\u0001\u000e\u001d\u001b\u0005Y\"BA\u0002\u0016\u0013\ti2DA\u0005Ji\u0016l7i\u001c<fe\")qd\u0004C\u0001A\u00051A(\u001b8jiz\"\u0012!\u0004\u0005\u0006E=!\teI\u0001\u000fSN\u001cuN^3s)&\u001c7.\u001b8h+\u0005!\u0003CA\u0013)\u001b\u00051#\"A\u0014\u0002\u000bM\u001c\u0017\r\\1\n\u0005%2#a\u0002\"p_2,\u0017M\u001c\u0005\u0006W=!\t\u0005L\u0001\fSN4\u0016\r\\5e)&dW\r\u0006\u0003%[Ib\u0004\"\u0002\u0018+\u0001\u0004y\u0013A\u0001;f!\tQ\u0002'\u0003\u000227\tiA+\u001b7f\u0007>4XM]1cY\u0016DQa\r\u0016A\u0002Q\nAa]5eKB\u0011QGO\u0007\u0002m)\u0011q\u0007O\u0001\u0005kRLGN\u0003\u0002:\u0015\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003wY\u0012!\"\u00128v[\u001a\u000b7-\u001b8h\u0011\u0015i$\u00061\u0001?\u0003\u0015\u0019H/Y2l!\ty$)D\u0001A\u0015\t\t\u0005(\u0001\u0003ji\u0016l\u0017BA\"A\u0005%IE/Z7Ti\u0006\u001c7\u000eC\u0003F\u001f\u0011\u0005a)\u0001\bhKR,%O]8s'\u0016t7o\u001c:\u0015\u0005\u001dk\u0005cA\u0013I\u0015&\u0011\u0011J\n\u0002\u0007\u001fB$\u0018n\u001c8\u0011\u00059Y\u0015B\u0001'\u0003\u0005-)%O]8s'\u0016t7o\u001c:\t\u000bu\"\u0005\u0019\u0001 \t\u000b={A\u0011\u0001)\u0002\u001dM,G/\u0012:s_J\u001cVM\\:peR\u0019a(\u0015*\t\u000bur\u0005\u0019\u0001 \t\u000bMs\u0005\u0019\u0001&\u0002\rM,gn]8s\u0011\u0015)v\u0002\"\u0001W\u0003A\u0019G.Z1s\u000bJ\u0014xN]*f]N|'\u000f\u0006\u0002?/\")Q\b\u0016a\u0001}!)\u0011l\u0004C!5\u0006\u0001\u0012n]#nSR$\u0018N\\4TS\u001et\u0017\r\u001c\u000b\u0005ImcV\fC\u0003/1\u0002\u0007q\u0006C\u000341\u0002\u0007A\u0007C\u0003_1\u0002\u0007a(A\u0003d_Z,'\u000fC\u0003a\u001f\u0011\u0005\u0013-A\u0005p]&s7\u000f^1mYR)aHY2eK\")af\u0018a\u0001_!)1g\u0018a\u0001i!)al\u0018a\u0001}!)am\u0018a\u0001O\u00061\u0001\u000f\\1zKJ\u0004\"\u0001\u001b7\u000e\u0003%T!A\u001a6\u000b\u0005-D\u0014AB3oi&$\u00180\u0003\u0002nS\nqQI\u001c;jif\u0004F.Y=fe6\u0003\u0006\"B8\u0010\t\u0003\u0002\u0018\u0001C8o%\u0016lwN^3\u0015\u0005y\n\b\"\u00020o\u0001\u0004q\u0004\"B:\u0010\t\u0003\"\u0018AC2mS\u000e\\7i\u001c<feR)A%\u001e<xq\")aF\u001da\u0001_!)1G\u001da\u0001i!)aL\u001da\u0001}!)aM\u001da\u0001sB\u0011\u0001N_\u0005\u0003w&\u0014A\"\u00128uSRL\b\u000b\\1zKJDQ!`\b\u0005By\fabZ3u\t&\u001c\b\u000f\\1z\u0013R,W\u000e\u0006\u0004?\u007f\u0006\u0005\u00111\u0001\u0005\u0006]q\u0004\ra\f\u0005\u0006gq\u0004\r\u0001\u000e\u0005\u0006=r\u0004\rA\u0010\u0005\b\u0003\u000fyA\u0011IA\u0005\u0003I\u0011XmZ5ti\u0016\u0014\u0018\n^3n\u001b>$W\r\\:\u0015\u0005\u0005-\u0001cA\u0013\u0002\u000e%\u0019\u0011q\u0002\u0014\u0003\tUs\u0017\u000e\u001e")
public final class ErrorSensorCover
{
    public static void tickCover(final TileCoverable te, final EnumFacing side, final ItemStack cover) {
        ErrorSensorCover$.MODULE$.tickCover(te, side, cover);
    }
    
    public static void registerItemModels() {
        ErrorSensorCover$.MODULE$.registerItemModels();
    }
    
    public static ItemStack getDisplayItem(final TileCoverable te, final EnumFacing side, final ItemStack cover) {
        return ErrorSensorCover$.MODULE$.getDisplayItem(te, side, cover);
    }
    
    public static boolean clickCover(final TileCoverable te, final EnumFacing side, final ItemStack cover, final EntityPlayer player) {
        return ErrorSensorCover$.MODULE$.clickCover(te, side, cover, player);
    }
    
    public static ItemStack onRemove(final ItemStack cover) {
        return ErrorSensorCover$.MODULE$.onRemove(cover);
    }
    
    public static ItemStack onInstall(final TileCoverable te, final EnumFacing side, final ItemStack cover, final EntityPlayerMP player) {
        return ErrorSensorCover$.MODULE$.onInstall(te, side, cover, player);
    }
    
    public static boolean isEmittingSignal(final TileCoverable te, final EnumFacing side, final ItemStack cover) {
        return ErrorSensorCover$.MODULE$.isEmittingSignal(te, side, cover);
    }
    
    public static ItemStack clearErrorSensor(final ItemStack stack) {
        return ErrorSensorCover$.MODULE$.clearErrorSensor(stack);
    }
    
    public static ItemStack setErrorSensor(final ItemStack stack, final ErrorSensor sensor) {
        return ErrorSensorCover$.MODULE$.setErrorSensor(stack, sensor);
    }
    
    public static Option<ErrorSensor> getErrorSensor(final ItemStack stack) {
        return ErrorSensorCover$.MODULE$.getErrorSensor(stack);
    }
    
    public static boolean isValidTile(final TileCoverable te, final EnumFacing side, final ItemStack stack) {
        return ErrorSensorCover$.MODULE$.isValidTile(te, side, stack);
    }
    
    public static boolean isCoverTicking() {
        return ErrorSensorCover$.MODULE$.isCoverTicking();
    }
    
    public static void net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(final String s) {
        ErrorSensorCover$.MODULE$.net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(s);
    }
    
    public static String modId() {
        return ErrorSensorCover$.MODULE$.modId();
    }
    
    public static String name() {
        return ErrorSensorCover$.MODULE$.name();
    }
    
    @SideOnly(Side.CLIENT)
    public static ItemStack getDefaultInstance() {
        return ErrorSensorCover$.MODULE$.func_190903_i();
    }
    
    public static IRarity getForgeRarity(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getForgeRarity(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void setTileEntityItemStackRenderer(final TileEntityItemStackRenderer tileEntityItemStackRenderer) {
        ErrorSensorCover$.MODULE$.setTileEntityItemStackRenderer(tileEntityItemStackRenderer);
    }
    
    @SideOnly(Side.CLIENT)
    public static TileEntityItemStackRenderer getTileEntityItemStackRenderer() {
        return ErrorSensorCover$.MODULE$.getTileEntityItemStackRenderer();
    }
    
    public static void onHorseArmorTick(final World world, final EntityLiving entityLiving, final ItemStack itemStack) {
        ErrorSensorCover$.MODULE$.onHorseArmorTick(world, entityLiving, itemStack);
    }
    
    public static String getHorseArmorTexture(final EntityLiving entityLiving, final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getHorseArmorTexture(entityLiving, itemStack);
    }
    
    public static HorseArmorType getHorseArmorType(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getHorseArmorType(itemStack);
    }
    
    public static int getItemBurnTime(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getItemBurnTime(itemStack);
    }
    
    public static boolean isShield(final ItemStack itemStack, final EntityLivingBase entityLivingBase) {
        return ErrorSensorCover$.MODULE$.isShield(itemStack, entityLivingBase);
    }
    
    public static boolean canDisableShield(final ItemStack itemStack, final ItemStack itemStack2, final EntityLivingBase entityLivingBase, final EntityLivingBase entityLivingBase2) {
        return ErrorSensorCover$.MODULE$.canDisableShield(itemStack, itemStack2, entityLivingBase, entityLivingBase2);
    }
    
    public static ImmutableMap<String, ITimeValue> getAnimationParameters(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase) {
        return (ImmutableMap<String, ITimeValue>)ErrorSensorCover$.MODULE$.getAnimationParameters(itemStack, world, entityLivingBase);
    }
    
    @Nullable
    public static ICapabilityProvider initCapabilities(final ItemStack itemStack, final NBTTagCompound nbtTagCompound) {
        return ErrorSensorCover$.MODULE$.initCapabilities(itemStack, nbtTagCompound);
    }
    
    @Nullable
    public static String getCreatorModId(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getCreatorModId(itemStack);
    }
    
    public static boolean canContinueUsing(final ItemStack itemStack, final ItemStack itemStack2) {
        return ErrorSensorCover$.MODULE$.canContinueUsing(itemStack, itemStack2);
    }
    
    public static boolean shouldCauseBlockBreakReset(final ItemStack itemStack, final ItemStack itemStack2) {
        return ErrorSensorCover$.MODULE$.shouldCauseBlockBreakReset(itemStack, itemStack2);
    }
    
    public static boolean shouldCauseReequipAnimation(final ItemStack itemStack, final ItemStack itemStack2, final boolean b) {
        return ErrorSensorCover$.MODULE$.shouldCauseReequipAnimation(itemStack, itemStack2, b);
    }
    
    public static boolean isBeaconPayment(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.isBeaconPayment(itemStack);
    }
    
    public static boolean canApplyAtEnchantingTable(final ItemStack itemStack, final Enchantment enchantment) {
        return ErrorSensorCover$.MODULE$.canApplyAtEnchantingTable(itemStack, enchantment);
    }
    
    public static int getItemEnchantability(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getItemEnchantability(itemStack);
    }
    
    public static int getHarvestLevel(final ItemStack itemStack, final String s, final EntityPlayer entityPlayer, final IBlockState blockState) {
        return ErrorSensorCover$.MODULE$.getHarvestLevel(itemStack, s, entityPlayer, blockState);
    }
    
    public static Set<String> getToolClasses(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getToolClasses(itemStack);
    }
    
    public static void setHarvestLevel(final String s, final int n) {
        ErrorSensorCover$.MODULE$.setHarvestLevel(s, n);
    }
    
    public static int getItemStackLimit(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getItemStackLimit(itemStack);
    }
    
    public static boolean canHarvestBlock(final IBlockState blockState, final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.canHarvestBlock(blockState, itemStack);
    }
    
    public static boolean canDestroyBlockInCreative(final World world, final BlockPos blockPos, final ItemStack itemStack, final EntityPlayer entityPlayer) {
        return ErrorSensorCover$.MODULE$.canDestroyBlockInCreative(world, blockPos, itemStack, entityPlayer);
    }
    
    public static void setDamage(final ItemStack itemStack, final int n) {
        ErrorSensorCover$.MODULE$.setDamage(itemStack, n);
    }
    
    public static boolean isDamaged(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.isDamaged(itemStack);
    }
    
    public static int getMaxDamage(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getMaxDamage(itemStack);
    }
    
    public static int getRGBDurabilityForDisplay(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getRGBDurabilityForDisplay(itemStack);
    }
    
    public static double getDurabilityForDisplay(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getDurabilityForDisplay(itemStack);
    }
    
    public static boolean showDurabilityBar(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.showDurabilityBar(itemStack);
    }
    
    public static int getMetadata(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getMetadata(itemStack);
    }
    
    public static int getDamage(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getDamage(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderHelmetOverlay(final ItemStack itemStack, final EntityPlayer entityPlayer, final ScaledResolution scaledResolution, final float n) {
        ErrorSensorCover$.MODULE$.renderHelmetOverlay(itemStack, entityPlayer, scaledResolution, n);
    }
    
    public static boolean onEntitySwing(final EntityLivingBase entityLivingBase, final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.onEntitySwing(entityLivingBase, itemStack);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static ModelBiped getArmorModel(final EntityLivingBase entityLivingBase, final ItemStack itemStack, final EntityEquipmentSlot entityEquipmentSlot, final ModelBiped modelBiped) {
        return ErrorSensorCover$.MODULE$.getArmorModel(entityLivingBase, itemStack, entityEquipmentSlot, modelBiped);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static FontRenderer getFontRenderer(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getFontRenderer(itemStack);
    }
    
    @Nullable
    public static String getArmorTexture(final ItemStack itemStack, final Entity entity, final EntityEquipmentSlot entityEquipmentSlot, final String s) {
        return ErrorSensorCover$.MODULE$.getArmorTexture(itemStack, entity, entityEquipmentSlot, s);
    }
    
    public static boolean isBookEnchantable(final ItemStack itemStack, final ItemStack itemStack2) {
        return ErrorSensorCover$.MODULE$.isBookEnchantable(itemStack, itemStack2);
    }
    
    @Nullable
    public static EntityEquipmentSlot getEquipmentSlot(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getEquipmentSlot(itemStack);
    }
    
    public static boolean isValidArmor(final ItemStack itemStack, final EntityEquipmentSlot entityEquipmentSlot, final Entity entity) {
        return ErrorSensorCover$.MODULE$.isValidArmor(itemStack, entityEquipmentSlot, entity);
    }
    
    public static void onArmorTick(final World world, final EntityPlayer entityPlayer, final ItemStack itemStack) {
        ErrorSensorCover$.MODULE$.onArmorTick(world, entityPlayer, itemStack);
    }
    
    public static boolean doesSneakBypassUse(final ItemStack itemStack, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return ErrorSensorCover$.MODULE$.doesSneakBypassUse(itemStack, blockAccess, blockPos, entityPlayer);
    }
    
    public static float getSmeltingExperience(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getSmeltingExperience(itemStack);
    }
    
    public static CreativeTabs[] getCreativeTabs() {
        return ErrorSensorCover$.MODULE$.getCreativeTabs();
    }
    
    public static boolean onEntityItemUpdate(final EntityItem entityItem) {
        return ErrorSensorCover$.MODULE$.onEntityItemUpdate(entityItem);
    }
    
    @Nullable
    public static Entity createEntity(final World world, final Entity entity, final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.createEntity(world, entity, itemStack);
    }
    
    public static boolean hasCustomEntity(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.hasCustomEntity(itemStack);
    }
    
    public static int getEntityLifespan(final ItemStack itemStack, final World world) {
        return ErrorSensorCover$.MODULE$.getEntityLifespan(itemStack, world);
    }
    
    public static boolean hasContainerItem(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.hasContainerItem(itemStack);
    }
    
    public static ItemStack getContainerItem(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getContainerItem(itemStack);
    }
    
    public static boolean onLeftClickEntity(final ItemStack itemStack, final EntityPlayer entityPlayer, final Entity entity) {
        return ErrorSensorCover$.MODULE$.onLeftClickEntity(itemStack, entityPlayer, entity);
    }
    
    public static void onUsingTick(final ItemStack itemStack, final EntityLivingBase entityLivingBase, final int n) {
        ErrorSensorCover$.MODULE$.onUsingTick(itemStack, entityLivingBase, n);
    }
    
    public static boolean onBlockStartBreak(final ItemStack itemStack, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return ErrorSensorCover$.MODULE$.onBlockStartBreak(itemStack, blockPos, entityPlayer);
    }
    
    public static void readNBTShareTag(final ItemStack itemStack, final NBTTagCompound nbtTagCompound) {
        ErrorSensorCover$.MODULE$.readNBTShareTag(itemStack, nbtTagCompound);
    }
    
    @Nullable
    public static NBTTagCompound getNBTShareTag(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getNBTShareTag(itemStack);
    }
    
    public static float getXpRepairRatio(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.getXpRepairRatio(itemStack);
    }
    
    public static Item setNoRepair() {
        return ErrorSensorCover$.MODULE$.setNoRepair();
    }
    
    public static boolean isRepairable() {
        return ErrorSensorCover$.MODULE$.isRepairable();
    }
    
    public static EnumActionResult onItemUseFirst(final EntityPlayer entityPlayer, final World world, final BlockPos blockPos, final EnumFacing enumFacing, final float n, final float n2, final float n3, final EnumHand enumHand) {
        return ErrorSensorCover$.MODULE$.onItemUseFirst(entityPlayer, world, blockPos, enumFacing, n, n2, n3, enumHand);
    }
    
    public static String getHighlightTip(final ItemStack itemStack, final String s) {
        return ErrorSensorCover$.MODULE$.getHighlightTip(itemStack, s);
    }
    
    public static boolean onDroppedByPlayer(final ItemStack itemStack, final EntityPlayer entityPlayer) {
        return ErrorSensorCover$.MODULE$.onDroppedByPlayer(itemStack, entityPlayer);
    }
    
    public static Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot entityEquipmentSlot, final ItemStack itemStack) {
        return (Multimap<String, AttributeModifier>)ErrorSensorCover$.MODULE$.getAttributeModifiers(entityEquipmentSlot, itemStack);
    }
    
    @Deprecated
    public static Multimap<String, AttributeModifier> getItemAttributeModifiers(final EntityEquipmentSlot entityEquipmentSlot) {
        return (Multimap<String, AttributeModifier>)ErrorSensorCover$.MODULE$.func_111205_h(entityEquipmentSlot);
    }
    
    public static boolean getIsRepairable(final ItemStack itemStack, final ItemStack itemStack2) {
        return ErrorSensorCover$.MODULE$.func_82789_a(itemStack, itemStack2);
    }
    
    public static boolean canItemEditBlocks() {
        return ErrorSensorCover$.MODULE$.func_82788_x();
    }
    
    public static Item setCreativeTab(final CreativeTabs creativeTabs) {
        return ErrorSensorCover$.MODULE$.func_77637_a(creativeTabs);
    }
    
    @Nullable
    public static CreativeTabs getCreativeTab() {
        return ErrorSensorCover$.MODULE$.func_77640_w();
    }
    
    public static void getSubItems(final CreativeTabs creativeTabs, final NonNullList<ItemStack> list) {
        ErrorSensorCover$.MODULE$.func_150895_a(creativeTabs, (NonNullList)list);
    }
    
    public static int getItemEnchantability() {
        return ErrorSensorCover$.MODULE$.func_77619_b();
    }
    
    public static boolean isEnchantable(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.func_77616_k(itemStack);
    }
    
    @Deprecated
    public static EnumRarity getRarity(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.func_77613_e(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasEffect(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.func_77636_d(itemStack);
    }
    
    public static String getItemStackDisplayName(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.func_77653_i(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void addInformation(final ItemStack itemStack, final World world, final List<String> list, final ITooltipFlag tooltipFlag) {
        ErrorSensorCover$.MODULE$.func_77624_a(itemStack, world, (List)list, tooltipFlag);
    }
    
    public static void onPlayerStoppedUsing(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase, final int n) {
        ErrorSensorCover$.MODULE$.func_77615_a(itemStack, world, entityLivingBase, n);
    }
    
    public static int getMaxItemUseDuration(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.func_77626_a(itemStack);
    }
    
    public static EnumAction getItemUseAction(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.func_77661_b(itemStack);
    }
    
    public static boolean isMap() {
        return ErrorSensorCover$.MODULE$.func_77643_m_();
    }
    
    public static void onCreated(final ItemStack itemStack, final World world, final EntityPlayer entityPlayer) {
        ErrorSensorCover$.MODULE$.func_77622_d(itemStack, world, entityPlayer);
    }
    
    public static void onUpdate(final ItemStack itemStack, final World world, final Entity entity, final int n, final boolean b) {
        ErrorSensorCover$.MODULE$.func_77663_a(itemStack, world, entity, n, b);
    }
    
    @Deprecated
    public static boolean hasContainerItem() {
        return ErrorSensorCover$.MODULE$.func_77634_r();
    }
    
    @Nullable
    public static Item getContainerItem() {
        return ErrorSensorCover$.MODULE$.func_77668_q();
    }
    
    public static boolean getShareTag() {
        return ErrorSensorCover$.MODULE$.func_77651_p();
    }
    
    public static Item setContainerItem(final Item item) {
        return ErrorSensorCover$.MODULE$.func_77642_a(item);
    }
    
    public static String getUnlocalizedName(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.func_77667_c(itemStack);
    }
    
    public static String getUnlocalizedName() {
        return ErrorSensorCover$.MODULE$.func_77658_a();
    }
    
    public static String getUnlocalizedNameInefficiently(final ItemStack itemStack) {
        return ErrorSensorCover$.MODULE$.func_77657_g(itemStack);
    }
    
    public static Item setUnlocalizedName(final String s) {
        return ErrorSensorCover$.MODULE$.func_77655_b(s);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean shouldRotateAroundWhenRendering() {
        return ErrorSensorCover$.MODULE$.func_77629_n_();
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean isFull3D() {
        return ErrorSensorCover$.MODULE$.func_77662_d();
    }
    
    public static Item setFull3D() {
        return ErrorSensorCover$.MODULE$.func_77664_n();
    }
    
    public static boolean itemInteractionForEntity(final ItemStack itemStack, final EntityPlayer entityPlayer, final EntityLivingBase entityLivingBase, final EnumHand enumHand) {
        return ErrorSensorCover$.MODULE$.func_111207_a(itemStack, entityPlayer, entityLivingBase, enumHand);
    }
    
    public static boolean canHarvestBlock(final IBlockState blockState) {
        return ErrorSensorCover$.MODULE$.func_150897_b(blockState);
    }
    
    public static boolean onBlockDestroyed(final ItemStack itemStack, final World world, final IBlockState blockState, final BlockPos blockPos, final EntityLivingBase entityLivingBase) {
        return ErrorSensorCover$.MODULE$.func_179218_a(itemStack, world, blockState, blockPos, entityLivingBase);
    }
    
    public static boolean hitEntity(final ItemStack itemStack, final EntityLivingBase entityLivingBase, final EntityLivingBase entityLivingBase2) {
        return ErrorSensorCover$.MODULE$.func_77644_a(itemStack, entityLivingBase, entityLivingBase2);
    }
    
    public static boolean isDamageable() {
        return ErrorSensorCover$.MODULE$.func_77645_m();
    }
    
    public static Item setMaxDamage(final int n) {
        return ErrorSensorCover$.MODULE$.func_77656_e(n);
    }
    
    @Deprecated
    public static int getMaxDamage() {
        return ErrorSensorCover$.MODULE$.func_77612_l();
    }
    
    public static Item setHasSubtypes(final boolean b) {
        return ErrorSensorCover$.MODULE$.func_77627_a(b);
    }
    
    public static boolean getHasSubtypes() {
        return ErrorSensorCover$.MODULE$.func_77614_k();
    }
    
    public static int getMetadata(final int n) {
        return ErrorSensorCover$.MODULE$.func_77647_b(n);
    }
    
    @Deprecated
    public static int getItemStackLimit() {
        return ErrorSensorCover$.MODULE$.func_77639_j();
    }
    
    public static ItemStack onItemUseFinish(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase) {
        return ErrorSensorCover$.MODULE$.func_77654_b(itemStack, world, entityLivingBase);
    }
    
    public static ActionResult<ItemStack> onItemRightClick(final World world, final EntityPlayer entityPlayer, final EnumHand enumHand) {
        return (ActionResult<ItemStack>)ErrorSensorCover$.MODULE$.func_77659_a(world, entityPlayer, enumHand);
    }
    
    public static float getDestroySpeed(final ItemStack itemStack, final IBlockState blockState) {
        return ErrorSensorCover$.MODULE$.func_150893_a(itemStack, blockState);
    }
    
    public static EnumActionResult onItemUse(final EntityPlayer entityPlayer, final World world, final BlockPos blockPos, final EnumHand enumHand, final EnumFacing enumFacing, final float n, final float n2, final float n3) {
        return ErrorSensorCover$.MODULE$.func_180614_a(entityPlayer, world, blockPos, enumHand, enumFacing, n, n2, n3);
    }
    
    public static Item setMaxStackSize(final int n) {
        return ErrorSensorCover$.MODULE$.func_77625_d(n);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasCustomProperties() {
        return ErrorSensorCover$.MODULE$.func_185040_i();
    }
    
    public static boolean updateItemStackNBT(final NBTTagCompound nbtTagCompound) {
        return ErrorSensorCover$.MODULE$.func_179215_a(nbtTagCompound);
    }
    
    @SideOnly(Side.CLIENT)
    @Nullable
    public static IItemPropertyGetter getPropertyGetter(final ResourceLocation resourceLocation) {
        return ErrorSensorCover$.MODULE$.func_185045_a(resourceLocation);
    }
    
    public static void addPropertyOverride(final ResourceLocation resourceLocation, final IItemPropertyGetter itemPropertyGetter) {
        ErrorSensorCover$.MODULE$.func_185043_a(resourceLocation, itemPropertyGetter);
    }
    
    public static Class<Item> getRegistryType() {
        return ErrorSensorCover$.MODULE$.getRegistryType();
    }
    
    @Nullable
    public static ResourceLocation getRegistryName() {
        return ErrorSensorCover$.MODULE$.getRegistryName();
    }
    
    public static IForgeRegistryEntry setRegistryName(final String s, final String s2) {
        return ErrorSensorCover$.MODULE$.setRegistryName(s, s2);
    }
    
    public static IForgeRegistryEntry setRegistryName(final ResourceLocation registryName) {
        return ErrorSensorCover$.MODULE$.setRegistryName(registryName);
    }
    
    public static IForgeRegistryEntry setRegistryName(final String registryName) {
        return ErrorSensorCover$.MODULE$.setRegistryName(registryName);
    }
}
