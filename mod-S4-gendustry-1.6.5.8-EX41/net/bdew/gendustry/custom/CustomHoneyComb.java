// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Serializable;
import scala.Product;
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
import scala.collection.immutable.Map;
import scala.Option;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005ex!B\u0001\u0003\u0011\u0003Y\u0011aD\"vgR|W\u000eS8oKf\u001cu.\u001c2\u000b\u0005\r!\u0011AB2vgR|WN\u0003\u0002\u0006\r\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001\u0001\u0005\u0002\r\u001b5\t!AB\u0003\u000f\u0005!\u0005qBA\bDkN$x.\u001c%p]\u0016L8i\\7c'\ti\u0001\u0003\u0005\u0002\u0012-5\t!C\u0003\u0002\u0014)\u0005)\u0011\u000e^3ng*\u0011QCB\u0001\u0004Y&\u0014\u0017BA\f\u0013\u0005!\u0011\u0015m]3Ji\u0016l\u0007\"B\r\u000e\t\u0003Q\u0012A\u0002\u001fj]&$h\bF\u0001\f\r\u0011aR\u0002Q\u000f\u0003\u0011\r{WNY%oM>\u001cBa\u0007\u0010%OA\u0011qDI\u0007\u0002A)\t\u0011%A\u0003tG\u0006d\u0017-\u0003\u0002$A\t1\u0011I\\=SK\u001a\u0004\"aH\u0013\n\u0005\u0019\u0002#a\u0002)s_\u0012,8\r\u001e\t\u0003?!J!!\u000b\u0011\u0003\u0019M+'/[1mSj\f'\r\\3\t\u0011-Z\"Q3A\u0005\u00021\nAA\\1nKV\tQ\u0006\u0005\u0002/c9\u0011qdL\u0005\u0003a\u0001\na\u0001\u0015:fI\u00164\u0017B\u0001\u001a4\u0005\u0019\u0019FO]5oO*\u0011\u0001\u0007\t\u0005\tkm\u0011\t\u0012)A\u0005[\u0005)a.Y7fA!Aqg\u0007BK\u0002\u0013\u0005\u0001(\u0001\u0004d_2|'/M\u000b\u0002sA\u0011qDO\u0005\u0003w\u0001\u00121!\u00138u\u0011!i4D!E!\u0002\u0013I\u0014aB2pY>\u0014\u0018\u0007\t\u0005\t\u007fm\u0011)\u001a!C\u0001q\u000511m\u001c7peJB\u0001\"Q\u000e\u0003\u0012\u0003\u0006I!O\u0001\bG>dwN\u001d\u001a!\u0011\u0015I2\u0004\"\u0001D)\u0011!ei\u0012%\u0011\u0005\u0015[R\"A\u0007\t\u000b-\u0012\u0005\u0019A\u0017\t\u000b]\u0012\u0005\u0019A\u001d\t\u000b}\u0012\u0005\u0019A\u001d\t\u000f)[\u0012\u0011!C\u0001\u0017\u0006!1m\u001c9z)\u0011!E*\u0014(\t\u000f-J\u0005\u0013!a\u0001[!9q'\u0013I\u0001\u0002\u0004I\u0004bB J!\u0003\u0005\r!\u000f\u0005\b!n\t\n\u0011\"\u0001R\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE*\u0012A\u0015\u0016\u0003[M[\u0013\u0001\u0016\t\u0003+jk\u0011A\u0016\u0006\u0003/b\u000b\u0011\"\u001e8dQ\u0016\u001c7.\u001a3\u000b\u0005e\u0003\u0013AC1o]>$\u0018\r^5p]&\u00111L\u0016\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,\u0007bB/\u001c#\u0003%\tAX\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00133+\u0005y&FA\u001dT\u0011\u001d\t7$%A\u0005\u0002y\u000babY8qs\u0012\"WMZ1vYR$3\u0007C\u0004d7\u0005\u0005I\u0011\t3\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\u0005)\u0007C\u00014l\u001b\u00059'B\u00015j\u0003\u0011a\u0017M\\4\u000b\u0003)\fAA[1wC&\u0011!g\u001a\u0005\b[n\t\t\u0011\"\u00019\u00031\u0001(o\u001c3vGR\f%/\u001b;z\u0011\u001dy7$!A\u0005\u0002A\fa\u0002\u001d:pIV\u001cG/\u00127f[\u0016tG\u000f\u0006\u0002riB\u0011qD]\u0005\u0003g\u0002\u00121!\u00118z\u0011\u001d)h.!AA\u0002e\n1\u0001\u001f\u00132\u0011\u001d98$!A\u0005Ba\fq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u0002sB\u0019!0`9\u000e\u0003mT!\u0001 \u0011\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0002\u007fw\nA\u0011\n^3sCR|'\u000fC\u0005\u0002\u0002m\t\t\u0011\"\u0001\u0002\u0004\u0005A1-\u00198FcV\fG\u000e\u0006\u0003\u0002\u0006\u0005-\u0001cA\u0010\u0002\b%\u0019\u0011\u0011\u0002\u0011\u0003\u000f\t{w\u000e\\3b]\"9Qo`A\u0001\u0002\u0004\t\b\"CA\b7\u0005\u0005I\u0011IA\t\u0003!A\u0017m\u001d5D_\u0012,G#A\u001d\t\u0013\u0005U1$!A\u0005B\u0005]\u0011\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0003\u0015D\u0011\"a\u0007\u001c\u0003\u0003%\t%!\b\u0002\r\u0015\fX/\u00197t)\u0011\t)!a\b\t\u0011U\fI\"!AA\u0002E<\u0011\"a\t\u000e\u0003\u0003E\t!!\n\u0002\u0011\r{WNY%oM>\u00042!RA\u0014\r!aR\"!A\t\u0002\u0005%2#BA\u0014\u0003W9\u0003\u0003CA\u0017\u0003gi\u0013(\u000f#\u000e\u0005\u0005=\"bAA\u0019A\u00059!/\u001e8uS6,\u0017\u0002BA\u001b\u0003_\u0011\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c84\u0011\u001dI\u0012q\u0005C\u0001\u0003s!\"!!\n\t\u0015\u0005U\u0011qEA\u0001\n\u000b\n9\u0002\u0003\u0006\u0002@\u0005\u001d\u0012\u0011!CA\u0003\u0003\nQ!\u00199qYf$r\u0001RA\"\u0003\u000b\n9\u0005\u0003\u0004,\u0003{\u0001\r!\f\u0005\u0007o\u0005u\u0002\u0019A\u001d\t\r}\ni\u00041\u0001:\u0011)\tY%a\n\u0002\u0002\u0013\u0005\u0015QJ\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\ty%a\u0017\u0011\u000b}\t\t&!\u0016\n\u0007\u0005M\u0003E\u0001\u0004PaRLwN\u001c\t\u0007?\u0005]S&O\u001d\n\u0007\u0005e\u0003E\u0001\u0004UkBdWm\r\u0005\n\u0003;\nI%!AA\u0002\u0011\u000b1\u0001\u001f\u00131\u0011)\t\t'a\n\u0002\u0002\u0013%\u00111M\u0001\fe\u0016\fGMU3t_24X\r\u0006\u0002\u0002fA\u0019a-a\u001a\n\u0007\u0005%tM\u0001\u0004PE*,7\r\u001e\u0005\n\u0003[j!\u0019!C\u0001\u0003_\nA\u0001Z1uCV\u0011\u0011\u0011\u000f\t\u0007\u0003g\nI(\u000f#\u000e\u0005\u0005U$bAA<w\u0006I\u0011.\\7vi\u0006\u0014G.Z\u0005\u0005\u0003w\n)HA\u0002NCBD\u0001\"a \u000eA\u0003%\u0011\u0011O\u0001\u0006I\u0006$\u0018\r\t\u0005\b\u0003\u0007kA\u0011AAC\u0003\u001d9W\r\u001e#bi\u0006$B!a\"\u0002\nB!q$!\u0015E\u0011!\tY)!!A\u0002\u00055\u0015!B:uC\u000e\\\u0007\u0003BAH\u00033k!!!%\u000b\t\u0005M\u0015QS\u0001\u0005SR,WNC\u0002\u0002\u0018\"\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\t\u0005m\u0015\u0011\u0013\u0002\n\u0013R,Wn\u0015;bG.Dq!a(\u000e\t\u0003\n\t+A\u0006hKR\u001cVOY%uK6\u001cHCBAR\u0003S\u000bI\fE\u0002 \u0003KK1!a*!\u0005\u0011)f.\u001b;\t\u0011\u0005-\u0016Q\u0014a\u0001\u0003[\u000b1\u0001^1c!\u0011\ty+!.\u000e\u0005\u0005E&\u0002BAZ\u0003+\u000b1b\u0019:fCRLg/\u001a;bE&!\u0011qWAY\u00051\u0019%/Z1uSZ,G+\u00192t\u0011!\tY,!(A\u0002\u0005u\u0016\u0001C:vE&#X-\\:\u0011\r\u0005}\u0016QYAG\u001b\t\t\tM\u0003\u0003\u0002D\u0006U\u0015\u0001B;uS2LA!a2\u0002B\nYaj\u001c8Ok2dG*[:u\u0011\u001d\tY-\u0004C!\u0003\u001b\f!cZ3u+:dwnY1mSj,GMT1nKR\u0019Q&a4\t\u0011\u0005-\u0015\u0011\u001aa\u0001\u0003\u001bCq!a5\u000e\t\u0003\n).\u0001\nsK\u001eL7\u000f^3s\u0013R,W.T8eK2\u001cHCAARQ!\t\t.!7\u0002n\u0006=\b\u0003BAn\u0003Sl!!!8\u000b\t\u0005}\u0017\u0011]\u0001\u000be\u0016d\u0017-\u001e8dQ\u0016\u0014(\u0002BAr\u0003K\f1AZ7m\u0015\r\t9\u000fC\u0001\u000f[&tWm\u0019:bMR4wN]4f\u0013\u0011\tY/!8\u0003\u0011MKG-Z(oYf\fQA^1mk\u0016$#!!=\n\t\u0005M\u0018Q_\u0001\u0007\u00072KUI\u0014+\u000b\t\u0005]\u0018Q\\\u0001\u0005'&$W\r")
public final class CustomHoneyComb
{
    @SideOnly(Side.CLIENT)
    public static void registerItemModels() {
        CustomHoneyComb$.MODULE$.registerItemModels();
    }
    
    public static String getUnlocalizedName(final ItemStack stack) {
        return CustomHoneyComb$.MODULE$.func_77667_c(stack);
    }
    
    public static void getSubItems(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        CustomHoneyComb$.MODULE$.func_150895_a(tab, subItems);
    }
    
    public static Option<CombInfo> getData(final ItemStack stack) {
        return CustomHoneyComb$.MODULE$.getData(stack);
    }
    
    public static Map<Object, CombInfo> data() {
        return CustomHoneyComb$.MODULE$.data();
    }
    
    public static void net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(final String s) {
        CustomHoneyComb$.MODULE$.net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(s);
    }
    
    public static String modId() {
        return CustomHoneyComb$.MODULE$.modId();
    }
    
    public static String name() {
        return CustomHoneyComb$.MODULE$.name();
    }
    
    @SideOnly(Side.CLIENT)
    public static ItemStack getDefaultInstance() {
        return CustomHoneyComb$.MODULE$.func_190903_i();
    }
    
    public static IRarity getForgeRarity(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getForgeRarity(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void setTileEntityItemStackRenderer(final TileEntityItemStackRenderer tileEntityItemStackRenderer) {
        CustomHoneyComb$.MODULE$.setTileEntityItemStackRenderer(tileEntityItemStackRenderer);
    }
    
    @SideOnly(Side.CLIENT)
    public static TileEntityItemStackRenderer getTileEntityItemStackRenderer() {
        return CustomHoneyComb$.MODULE$.getTileEntityItemStackRenderer();
    }
    
    public static void onHorseArmorTick(final World world, final EntityLiving entityLiving, final ItemStack itemStack) {
        CustomHoneyComb$.MODULE$.onHorseArmorTick(world, entityLiving, itemStack);
    }
    
    public static String getHorseArmorTexture(final EntityLiving entityLiving, final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getHorseArmorTexture(entityLiving, itemStack);
    }
    
    public static HorseArmorType getHorseArmorType(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getHorseArmorType(itemStack);
    }
    
    public static int getItemBurnTime(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getItemBurnTime(itemStack);
    }
    
    public static boolean isShield(final ItemStack itemStack, final EntityLivingBase entityLivingBase) {
        return CustomHoneyComb$.MODULE$.isShield(itemStack, entityLivingBase);
    }
    
    public static boolean canDisableShield(final ItemStack itemStack, final ItemStack itemStack2, final EntityLivingBase entityLivingBase, final EntityLivingBase entityLivingBase2) {
        return CustomHoneyComb$.MODULE$.canDisableShield(itemStack, itemStack2, entityLivingBase, entityLivingBase2);
    }
    
    public static ImmutableMap<String, ITimeValue> getAnimationParameters(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase) {
        return (ImmutableMap<String, ITimeValue>)CustomHoneyComb$.MODULE$.getAnimationParameters(itemStack, world, entityLivingBase);
    }
    
    @Nullable
    public static ICapabilityProvider initCapabilities(final ItemStack itemStack, final NBTTagCompound nbtTagCompound) {
        return CustomHoneyComb$.MODULE$.initCapabilities(itemStack, nbtTagCompound);
    }
    
    @Nullable
    public static String getCreatorModId(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getCreatorModId(itemStack);
    }
    
    public static boolean canContinueUsing(final ItemStack itemStack, final ItemStack itemStack2) {
        return CustomHoneyComb$.MODULE$.canContinueUsing(itemStack, itemStack2);
    }
    
    public static boolean shouldCauseBlockBreakReset(final ItemStack itemStack, final ItemStack itemStack2) {
        return CustomHoneyComb$.MODULE$.shouldCauseBlockBreakReset(itemStack, itemStack2);
    }
    
    public static boolean shouldCauseReequipAnimation(final ItemStack itemStack, final ItemStack itemStack2, final boolean b) {
        return CustomHoneyComb$.MODULE$.shouldCauseReequipAnimation(itemStack, itemStack2, b);
    }
    
    public static boolean isBeaconPayment(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.isBeaconPayment(itemStack);
    }
    
    public static boolean canApplyAtEnchantingTable(final ItemStack itemStack, final Enchantment enchantment) {
        return CustomHoneyComb$.MODULE$.canApplyAtEnchantingTable(itemStack, enchantment);
    }
    
    public static int getItemEnchantability(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getItemEnchantability(itemStack);
    }
    
    public static int getHarvestLevel(final ItemStack itemStack, final String s, final EntityPlayer entityPlayer, final IBlockState blockState) {
        return CustomHoneyComb$.MODULE$.getHarvestLevel(itemStack, s, entityPlayer, blockState);
    }
    
    public static Set<String> getToolClasses(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getToolClasses(itemStack);
    }
    
    public static void setHarvestLevel(final String s, final int n) {
        CustomHoneyComb$.MODULE$.setHarvestLevel(s, n);
    }
    
    public static int getItemStackLimit(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getItemStackLimit(itemStack);
    }
    
    public static boolean canHarvestBlock(final IBlockState blockState, final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.canHarvestBlock(blockState, itemStack);
    }
    
    public static boolean canDestroyBlockInCreative(final World world, final BlockPos blockPos, final ItemStack itemStack, final EntityPlayer entityPlayer) {
        return CustomHoneyComb$.MODULE$.canDestroyBlockInCreative(world, blockPos, itemStack, entityPlayer);
    }
    
    public static void setDamage(final ItemStack itemStack, final int n) {
        CustomHoneyComb$.MODULE$.setDamage(itemStack, n);
    }
    
    public static boolean isDamaged(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.isDamaged(itemStack);
    }
    
    public static int getMaxDamage(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getMaxDamage(itemStack);
    }
    
    public static int getRGBDurabilityForDisplay(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getRGBDurabilityForDisplay(itemStack);
    }
    
    public static double getDurabilityForDisplay(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getDurabilityForDisplay(itemStack);
    }
    
    public static boolean showDurabilityBar(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.showDurabilityBar(itemStack);
    }
    
    public static int getMetadata(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getMetadata(itemStack);
    }
    
    public static int getDamage(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getDamage(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderHelmetOverlay(final ItemStack itemStack, final EntityPlayer entityPlayer, final ScaledResolution scaledResolution, final float n) {
        CustomHoneyComb$.MODULE$.renderHelmetOverlay(itemStack, entityPlayer, scaledResolution, n);
    }
    
    public static boolean onEntitySwing(final EntityLivingBase entityLivingBase, final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.onEntitySwing(entityLivingBase, itemStack);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static ModelBiped getArmorModel(final EntityLivingBase entityLivingBase, final ItemStack itemStack, final EntityEquipmentSlot entityEquipmentSlot, final ModelBiped modelBiped) {
        return CustomHoneyComb$.MODULE$.getArmorModel(entityLivingBase, itemStack, entityEquipmentSlot, modelBiped);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static FontRenderer getFontRenderer(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getFontRenderer(itemStack);
    }
    
    @Nullable
    public static String getArmorTexture(final ItemStack itemStack, final Entity entity, final EntityEquipmentSlot entityEquipmentSlot, final String s) {
        return CustomHoneyComb$.MODULE$.getArmorTexture(itemStack, entity, entityEquipmentSlot, s);
    }
    
    public static boolean isBookEnchantable(final ItemStack itemStack, final ItemStack itemStack2) {
        return CustomHoneyComb$.MODULE$.isBookEnchantable(itemStack, itemStack2);
    }
    
    @Nullable
    public static EntityEquipmentSlot getEquipmentSlot(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getEquipmentSlot(itemStack);
    }
    
    public static boolean isValidArmor(final ItemStack itemStack, final EntityEquipmentSlot entityEquipmentSlot, final Entity entity) {
        return CustomHoneyComb$.MODULE$.isValidArmor(itemStack, entityEquipmentSlot, entity);
    }
    
    public static void onArmorTick(final World world, final EntityPlayer entityPlayer, final ItemStack itemStack) {
        CustomHoneyComb$.MODULE$.onArmorTick(world, entityPlayer, itemStack);
    }
    
    public static boolean doesSneakBypassUse(final ItemStack itemStack, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return CustomHoneyComb$.MODULE$.doesSneakBypassUse(itemStack, blockAccess, blockPos, entityPlayer);
    }
    
    public static float getSmeltingExperience(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getSmeltingExperience(itemStack);
    }
    
    public static CreativeTabs[] getCreativeTabs() {
        return CustomHoneyComb$.MODULE$.getCreativeTabs();
    }
    
    public static boolean onEntityItemUpdate(final EntityItem entityItem) {
        return CustomHoneyComb$.MODULE$.onEntityItemUpdate(entityItem);
    }
    
    @Nullable
    public static Entity createEntity(final World world, final Entity entity, final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.createEntity(world, entity, itemStack);
    }
    
    public static boolean hasCustomEntity(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.hasCustomEntity(itemStack);
    }
    
    public static int getEntityLifespan(final ItemStack itemStack, final World world) {
        return CustomHoneyComb$.MODULE$.getEntityLifespan(itemStack, world);
    }
    
    public static boolean hasContainerItem(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.hasContainerItem(itemStack);
    }
    
    public static ItemStack getContainerItem(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getContainerItem(itemStack);
    }
    
    public static boolean onLeftClickEntity(final ItemStack itemStack, final EntityPlayer entityPlayer, final Entity entity) {
        return CustomHoneyComb$.MODULE$.onLeftClickEntity(itemStack, entityPlayer, entity);
    }
    
    public static void onUsingTick(final ItemStack itemStack, final EntityLivingBase entityLivingBase, final int n) {
        CustomHoneyComb$.MODULE$.onUsingTick(itemStack, entityLivingBase, n);
    }
    
    public static boolean onBlockStartBreak(final ItemStack itemStack, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return CustomHoneyComb$.MODULE$.onBlockStartBreak(itemStack, blockPos, entityPlayer);
    }
    
    public static void readNBTShareTag(final ItemStack itemStack, final NBTTagCompound nbtTagCompound) {
        CustomHoneyComb$.MODULE$.readNBTShareTag(itemStack, nbtTagCompound);
    }
    
    @Nullable
    public static NBTTagCompound getNBTShareTag(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getNBTShareTag(itemStack);
    }
    
    public static float getXpRepairRatio(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.getXpRepairRatio(itemStack);
    }
    
    public static Item setNoRepair() {
        return CustomHoneyComb$.MODULE$.setNoRepair();
    }
    
    public static boolean isRepairable() {
        return CustomHoneyComb$.MODULE$.isRepairable();
    }
    
    public static EnumActionResult onItemUseFirst(final EntityPlayer entityPlayer, final World world, final BlockPos blockPos, final EnumFacing enumFacing, final float n, final float n2, final float n3, final EnumHand enumHand) {
        return CustomHoneyComb$.MODULE$.onItemUseFirst(entityPlayer, world, blockPos, enumFacing, n, n2, n3, enumHand);
    }
    
    public static String getHighlightTip(final ItemStack itemStack, final String s) {
        return CustomHoneyComb$.MODULE$.getHighlightTip(itemStack, s);
    }
    
    public static boolean onDroppedByPlayer(final ItemStack itemStack, final EntityPlayer entityPlayer) {
        return CustomHoneyComb$.MODULE$.onDroppedByPlayer(itemStack, entityPlayer);
    }
    
    public static Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot entityEquipmentSlot, final ItemStack itemStack) {
        return (Multimap<String, AttributeModifier>)CustomHoneyComb$.MODULE$.getAttributeModifiers(entityEquipmentSlot, itemStack);
    }
    
    @Deprecated
    public static Multimap<String, AttributeModifier> getItemAttributeModifiers(final EntityEquipmentSlot entityEquipmentSlot) {
        return (Multimap<String, AttributeModifier>)CustomHoneyComb$.MODULE$.func_111205_h(entityEquipmentSlot);
    }
    
    public static boolean getIsRepairable(final ItemStack itemStack, final ItemStack itemStack2) {
        return CustomHoneyComb$.MODULE$.func_82789_a(itemStack, itemStack2);
    }
    
    public static boolean canItemEditBlocks() {
        return CustomHoneyComb$.MODULE$.func_82788_x();
    }
    
    public static Item setCreativeTab(final CreativeTabs creativeTabs) {
        return CustomHoneyComb$.MODULE$.func_77637_a(creativeTabs);
    }
    
    @Nullable
    public static CreativeTabs getCreativeTab() {
        return CustomHoneyComb$.MODULE$.func_77640_w();
    }
    
    public static int getItemEnchantability() {
        return CustomHoneyComb$.MODULE$.func_77619_b();
    }
    
    public static boolean isEnchantable(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.func_77616_k(itemStack);
    }
    
    @Deprecated
    public static EnumRarity getRarity(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.func_77613_e(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasEffect(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.func_77636_d(itemStack);
    }
    
    public static String getItemStackDisplayName(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.func_77653_i(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void addInformation(final ItemStack itemStack, final World world, final List<String> list, final ITooltipFlag tooltipFlag) {
        CustomHoneyComb$.MODULE$.func_77624_a(itemStack, world, (List)list, tooltipFlag);
    }
    
    public static void onPlayerStoppedUsing(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase, final int n) {
        CustomHoneyComb$.MODULE$.func_77615_a(itemStack, world, entityLivingBase, n);
    }
    
    public static int getMaxItemUseDuration(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.func_77626_a(itemStack);
    }
    
    public static EnumAction getItemUseAction(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.func_77661_b(itemStack);
    }
    
    public static boolean isMap() {
        return CustomHoneyComb$.MODULE$.func_77643_m_();
    }
    
    public static void onCreated(final ItemStack itemStack, final World world, final EntityPlayer entityPlayer) {
        CustomHoneyComb$.MODULE$.func_77622_d(itemStack, world, entityPlayer);
    }
    
    public static void onUpdate(final ItemStack itemStack, final World world, final Entity entity, final int n, final boolean b) {
        CustomHoneyComb$.MODULE$.func_77663_a(itemStack, world, entity, n, b);
    }
    
    @Deprecated
    public static boolean hasContainerItem() {
        return CustomHoneyComb$.MODULE$.func_77634_r();
    }
    
    @Nullable
    public static Item getContainerItem() {
        return CustomHoneyComb$.MODULE$.func_77668_q();
    }
    
    public static boolean getShareTag() {
        return CustomHoneyComb$.MODULE$.func_77651_p();
    }
    
    public static Item setContainerItem(final Item item) {
        return CustomHoneyComb$.MODULE$.func_77642_a(item);
    }
    
    public static String getUnlocalizedName() {
        return CustomHoneyComb$.MODULE$.func_77658_a();
    }
    
    public static String getUnlocalizedNameInefficiently(final ItemStack itemStack) {
        return CustomHoneyComb$.MODULE$.func_77657_g(itemStack);
    }
    
    public static Item setUnlocalizedName(final String s) {
        return CustomHoneyComb$.MODULE$.func_77655_b(s);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean shouldRotateAroundWhenRendering() {
        return CustomHoneyComb$.MODULE$.func_77629_n_();
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean isFull3D() {
        return CustomHoneyComb$.MODULE$.func_77662_d();
    }
    
    public static Item setFull3D() {
        return CustomHoneyComb$.MODULE$.func_77664_n();
    }
    
    public static boolean itemInteractionForEntity(final ItemStack itemStack, final EntityPlayer entityPlayer, final EntityLivingBase entityLivingBase, final EnumHand enumHand) {
        return CustomHoneyComb$.MODULE$.func_111207_a(itemStack, entityPlayer, entityLivingBase, enumHand);
    }
    
    public static boolean canHarvestBlock(final IBlockState blockState) {
        return CustomHoneyComb$.MODULE$.func_150897_b(blockState);
    }
    
    public static boolean onBlockDestroyed(final ItemStack itemStack, final World world, final IBlockState blockState, final BlockPos blockPos, final EntityLivingBase entityLivingBase) {
        return CustomHoneyComb$.MODULE$.func_179218_a(itemStack, world, blockState, blockPos, entityLivingBase);
    }
    
    public static boolean hitEntity(final ItemStack itemStack, final EntityLivingBase entityLivingBase, final EntityLivingBase entityLivingBase2) {
        return CustomHoneyComb$.MODULE$.func_77644_a(itemStack, entityLivingBase, entityLivingBase2);
    }
    
    public static boolean isDamageable() {
        return CustomHoneyComb$.MODULE$.func_77645_m();
    }
    
    public static Item setMaxDamage(final int n) {
        return CustomHoneyComb$.MODULE$.func_77656_e(n);
    }
    
    @Deprecated
    public static int getMaxDamage() {
        return CustomHoneyComb$.MODULE$.func_77612_l();
    }
    
    public static Item setHasSubtypes(final boolean b) {
        return CustomHoneyComb$.MODULE$.func_77627_a(b);
    }
    
    public static boolean getHasSubtypes() {
        return CustomHoneyComb$.MODULE$.func_77614_k();
    }
    
    public static int getMetadata(final int n) {
        return CustomHoneyComb$.MODULE$.func_77647_b(n);
    }
    
    @Deprecated
    public static int getItemStackLimit() {
        return CustomHoneyComb$.MODULE$.func_77639_j();
    }
    
    public static ItemStack onItemUseFinish(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase) {
        return CustomHoneyComb$.MODULE$.func_77654_b(itemStack, world, entityLivingBase);
    }
    
    public static ActionResult<ItemStack> onItemRightClick(final World world, final EntityPlayer entityPlayer, final EnumHand enumHand) {
        return (ActionResult<ItemStack>)CustomHoneyComb$.MODULE$.func_77659_a(world, entityPlayer, enumHand);
    }
    
    public static float getDestroySpeed(final ItemStack itemStack, final IBlockState blockState) {
        return CustomHoneyComb$.MODULE$.func_150893_a(itemStack, blockState);
    }
    
    public static EnumActionResult onItemUse(final EntityPlayer entityPlayer, final World world, final BlockPos blockPos, final EnumHand enumHand, final EnumFacing enumFacing, final float n, final float n2, final float n3) {
        return CustomHoneyComb$.MODULE$.func_180614_a(entityPlayer, world, blockPos, enumHand, enumFacing, n, n2, n3);
    }
    
    public static Item setMaxStackSize(final int n) {
        return CustomHoneyComb$.MODULE$.func_77625_d(n);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasCustomProperties() {
        return CustomHoneyComb$.MODULE$.func_185040_i();
    }
    
    public static boolean updateItemStackNBT(final NBTTagCompound nbtTagCompound) {
        return CustomHoneyComb$.MODULE$.func_179215_a(nbtTagCompound);
    }
    
    @SideOnly(Side.CLIENT)
    @Nullable
    public static IItemPropertyGetter getPropertyGetter(final ResourceLocation resourceLocation) {
        return CustomHoneyComb$.MODULE$.func_185045_a(resourceLocation);
    }
    
    public static void addPropertyOverride(final ResourceLocation resourceLocation, final IItemPropertyGetter itemPropertyGetter) {
        CustomHoneyComb$.MODULE$.func_185043_a(resourceLocation, itemPropertyGetter);
    }
    
    public static Class<Item> getRegistryType() {
        return CustomHoneyComb$.MODULE$.getRegistryType();
    }
    
    @Nullable
    public static ResourceLocation getRegistryName() {
        return CustomHoneyComb$.MODULE$.getRegistryName();
    }
    
    public static IForgeRegistryEntry setRegistryName(final String s, final String s2) {
        return CustomHoneyComb$.MODULE$.setRegistryName(s, s2);
    }
    
    public static IForgeRegistryEntry setRegistryName(final ResourceLocation registryName) {
        return CustomHoneyComb$.MODULE$.setRegistryName(registryName);
    }
    
    public static IForgeRegistryEntry setRegistryName(final String registryName) {
        return CustomHoneyComb$.MODULE$.setRegistryName(registryName);
    }
    
    public static class CombInfo implements Product, Serializable
    {
        private final String name;
        private final int color1;
        private final int color2;
        
        public String name() {
            return this.name;
        }
        
        public int color1() {
            return this.color1;
        }
        
        public int color2() {
            return this.color2;
        }
        
        public CombInfo copy(final String name, final int color1, final int color2) {
            return new CombInfo(name, color1, color2);
        }
        
        public String copy$default$1() {
            return this.name();
        }
        
        public int copy$default$2() {
            return this.color1();
        }
        
        public int copy$default$3() {
            return this.color2();
        }
        
        public String productPrefix() {
            return "CombInfo";
        }
        
        public int productArity() {
            return 3;
        }
        
        public Object productElement(final int x$1) {
            return switch (x$1) {
                default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
                case 2 -> BoxesRunTime.boxToInteger(this.color2());
                case 1 -> BoxesRunTime.boxToInteger(this.color1());
                case 0 -> this.name();
            };
        }
        
        public Iterator<Object> productIterator() {
            return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
        }
        
        public boolean canEqual(final Object x$1) {
            return x$1 instanceof CombInfo;
        }
        
        @Override
        public int hashCode() {
            return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.name())), this.color1()), this.color2()), 3);
        }
        
        @Override
        public String toString() {
            return ScalaRunTime$.MODULE$._toString((Product)this);
        }
        
        @Override
        public boolean equals(final Object x$1) {
            if (this != x$1) {
                if (x$1 instanceof CombInfo) {
                    final CombInfo combInfo = (CombInfo)x$1;
                    final String name = this.name();
                    final String name2 = combInfo.name();
                    boolean b = false;
                    Label_0101: {
                        Label_0100: {
                            if (name == null) {
                                if (name2 != null) {
                                    break Label_0100;
                                }
                            }
                            else if (!name.equals(name2)) {
                                break Label_0100;
                            }
                            if (this.color1() == combInfo.color1() && this.color2() == combInfo.color2() && combInfo.canEqual(this)) {
                                b = true;
                                break Label_0101;
                            }
                        }
                        b = false;
                    }
                    if (b) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
        
        public CombInfo(final String name, final int color1, final int color2) {
            this.name = name;
            this.color1 = color1;
            this.color2 = color2;
            Product$class.$init$((Product)this);
        }
    }
}
