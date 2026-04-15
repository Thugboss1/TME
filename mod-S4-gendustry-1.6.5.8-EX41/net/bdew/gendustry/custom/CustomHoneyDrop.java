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

@ScalaSignature(bytes = "\u0006\u0001\u0005ex!B\u0001\u0003\u0011\u0003Y\u0011aD\"vgR|W\u000eS8oKf$%o\u001c9\u000b\u0005\r!\u0011AB2vgR|WN\u0003\u0002\u0006\r\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001\u0001\u0005\u0002\r\u001b5\t!AB\u0003\u000f\u0005!\u0005qBA\bDkN$x.\u001c%p]\u0016LHI]8q'\ti\u0001\u0003\u0005\u0002\u0012-5\t!C\u0003\u0002\u0014)\u0005)\u0011\u000e^3ng*\u0011QCB\u0001\u0004Y&\u0014\u0017BA\f\u0013\u0005!\u0011\u0015m]3Ji\u0016l\u0007\"B\r\u000e\t\u0003Q\u0012A\u0002\u001fj]&$h\bF\u0001\f\r\u0011aR\u0002Q\u000f\u0003\u001b!{g.Z=Ee>\u0004\u0018J\u001c4p'\u0011Yb\u0004J\u0014\u0011\u0005}\u0011S\"\u0001\u0011\u000b\u0003\u0005\nQa]2bY\u0006L!a\t\u0011\u0003\r\u0005s\u0017PU3g!\tyR%\u0003\u0002'A\t9\u0001K]8ek\u000e$\bCA\u0010)\u0013\tI\u0003E\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005,7\tU\r\u0011\"\u0001-\u0003\u0011q\u0017-\\3\u0016\u00035\u0002\"AL\u0019\u000f\u0005}y\u0013B\u0001\u0019!\u0003\u0019\u0001&/\u001a3fM&\u0011!g\r\u0002\u0007'R\u0014\u0018N\\4\u000b\u0005A\u0002\u0003\u0002C\u001b\u001c\u0005#\u0005\u000b\u0011B\u0017\u0002\u000b9\fW.\u001a\u0011\t\u0011]Z\"Q3A\u0005\u0002a\naaY8m_J\fT#A\u001d\u0011\u0005}Q\u0014BA\u001e!\u0005\rIe\u000e\u001e\u0005\t{m\u0011\t\u0012)A\u0005s\u000591m\u001c7peF\u0002\u0003\u0002C \u001c\u0005+\u0007I\u0011\u0001\u001d\u0002\r\r|Gn\u001c:3\u0011!\t5D!E!\u0002\u0013I\u0014aB2pY>\u0014(\u0007\t\u0005\u00063m!\ta\u0011\u000b\u0005\t\u001a;\u0005\n\u0005\u0002F75\tQ\u0002C\u0003,\u0005\u0002\u0007Q\u0006C\u00038\u0005\u0002\u0007\u0011\bC\u0003@\u0005\u0002\u0007\u0011\bC\u0004K7\u0005\u0005I\u0011A&\u0002\t\r|\u0007/\u001f\u000b\u0005\t2ke\nC\u0004,\u0013B\u0005\t\u0019A\u0017\t\u000f]J\u0005\u0013!a\u0001s!9q(\u0013I\u0001\u0002\u0004I\u0004b\u0002)\u001c#\u0003%\t!U\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u0005\u0011&FA\u0017TW\u0005!\u0006CA+[\u001b\u00051&BA,Y\u0003%)hn\u00195fG.,GM\u0003\u0002ZA\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005m3&!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"9QlGI\u0001\n\u0003q\u0016AD2paf$C-\u001a4bk2$HEM\u000b\u0002?*\u0012\u0011h\u0015\u0005\bCn\t\n\u0011\"\u0001_\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIMBqaY\u000e\u0002\u0002\u0013\u0005C-A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002KB\u0011am[\u0007\u0002O*\u0011\u0001.[\u0001\u0005Y\u0006twMC\u0001k\u0003\u0011Q\u0017M^1\n\u0005I:\u0007bB7\u001c\u0003\u0003%\t\u0001O\u0001\raJ|G-^2u\u0003JLG/\u001f\u0005\b_n\t\t\u0011\"\u0001q\u00039\u0001(o\u001c3vGR,E.Z7f]R$\"!\u001d;\u0011\u0005}\u0011\u0018BA:!\u0005\r\te.\u001f\u0005\bk:\f\t\u00111\u0001:\u0003\rAH%\r\u0005\bon\t\t\u0011\"\u0011y\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014X#A=\u0011\u0007il\u0018/D\u0001|\u0015\ta\b%\u0001\u0006d_2dWm\u0019;j_:L!A`>\u0003\u0011%#XM]1u_JD\u0011\"!\u0001\u001c\u0003\u0003%\t!a\u0001\u0002\u0011\r\fg.R9vC2$B!!\u0002\u0002\fA\u0019q$a\u0002\n\u0007\u0005%\u0001EA\u0004C_>dW-\u00198\t\u000fU|\u0018\u0011!a\u0001c\"I\u0011qB\u000e\u0002\u0002\u0013\u0005\u0013\u0011C\u0001\tQ\u0006\u001c\bnQ8eKR\t\u0011\bC\u0005\u0002\u0016m\t\t\u0011\"\u0011\u0002\u0018\u0005AAo\\*ue&tw\rF\u0001f\u0011%\tYbGA\u0001\n\u0003\ni\"\u0001\u0004fcV\fGn\u001d\u000b\u0005\u0003\u000b\ty\u0002\u0003\u0005v\u00033\t\t\u00111\u0001r\u000f%\t\u0019#DA\u0001\u0012\u0003\t)#A\u0007I_:,\u0017\u0010\u0012:pa&sgm\u001c\t\u0004\u000b\u0006\u001db\u0001\u0003\u000f\u000e\u0003\u0003E\t!!\u000b\u0014\u000b\u0005\u001d\u00121F\u0014\u0011\u0011\u00055\u00121G\u0017:s\u0011k!!a\f\u000b\u0007\u0005E\u0002%A\u0004sk:$\u0018.\\3\n\t\u0005U\u0012q\u0006\u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:\u001c\u0004bB\r\u0002(\u0011\u0005\u0011\u0011\b\u000b\u0003\u0003KA!\"!\u0006\u0002(\u0005\u0005IQIA\f\u0011)\ty$a\n\u0002\u0002\u0013\u0005\u0015\u0011I\u0001\u0006CB\u0004H.\u001f\u000b\b\t\u0006\r\u0013QIA$\u0011\u0019Y\u0013Q\ba\u0001[!1q'!\u0010A\u0002eBaaPA\u001f\u0001\u0004I\u0004BCA&\u0003O\t\t\u0011\"!\u0002N\u00059QO\\1qa2LH\u0003BA(\u00037\u0002RaHA)\u0003+J1!a\u0015!\u0005\u0019y\u0005\u000f^5p]B1q$a\u0016.seJ1!!\u0017!\u0005\u0019!V\u000f\u001d7fg!I\u0011QLA%\u0003\u0003\u0005\r\u0001R\u0001\u0004q\u0012\u0002\u0004BCA1\u0003O\t\t\u0011\"\u0003\u0002d\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\t)\u0007E\u0002g\u0003OJ1!!\u001bh\u0005\u0019y%M[3di\"I\u0011QN\u0007C\u0002\u0013\u0005\u0011qN\u0001\u0005I\u0006$\u0018-\u0006\u0002\u0002rA1\u00111OA=s\u0011k!!!\u001e\u000b\u0007\u0005]40A\u0005j[6,H/\u00192mK&!\u00111PA;\u0005\ri\u0015\r\u001d\u0005\t\u0003\u007fj\u0001\u0015!\u0003\u0002r\u0005)A-\u0019;bA!9\u00111Q\u0007\u0005\u0002\u0005\u0015\u0015aB4fi\u0012\u000bG/\u0019\u000b\u0005\u0003\u000f\u000bI\t\u0005\u0003 \u0003#\"\u0005\u0002CAF\u0003\u0003\u0003\r!!$\u0002\u000bM$\u0018mY6\u0011\t\u0005=\u0015\u0011T\u0007\u0003\u0003#SA!a%\u0002\u0016\u0006!\u0011\u000e^3n\u0015\r\t9\nC\u0001\n[&tWm\u0019:bMRLA!a'\u0002\u0012\nI\u0011\n^3n'R\f7m\u001b\u0005\b\u0003?kA\u0011IAQ\u0003-9W\r^*vE&#X-\\:\u0015\r\u0005\r\u0016\u0011VA]!\ry\u0012QU\u0005\u0004\u0003O\u0003#\u0001B+oSRD\u0001\"a+\u0002\u001e\u0002\u0007\u0011QV\u0001\u0004i\u0006\u0014\u0007\u0003BAX\u0003kk!!!-\u000b\t\u0005M\u0016QS\u0001\fGJ,\u0017\r^5wKR\f'-\u0003\u0003\u00028\u0006E&\u0001D\"sK\u0006$\u0018N^3UC\n\u001c\b\u0002CA^\u0003;\u0003\r!!0\u0002\u0011M,(-\u0013;f[N\u0004b!a0\u0002F\u00065UBAAa\u0015\u0011\t\u0019-!&\u0002\tU$\u0018\u000e\\\u0005\u0005\u0003\u000f\f\tMA\u0006O_:tU\u000f\u001c7MSN$\bbBAf\u001b\u0011\u0005\u0013QZ\u0001\u0013O\u0016$XK\u001c7pG\u0006d\u0017N_3e\u001d\u0006lW\rF\u0002.\u0003\u001fD\u0001\"a#\u0002J\u0002\u0007\u0011Q\u0012\u0005\b\u0003'lA\u0011IAk\u0003I\u0011XmZ5ti\u0016\u0014\u0018\n^3n\u001b>$W\r\\:\u0015\u0005\u0005\r\u0006\u0006CAi\u00033\fi/a<\u0011\t\u0005m\u0017\u0011^\u0007\u0003\u0003;TA!a8\u0002b\u0006Q!/\u001a7bk:\u001c\u0007.\u001a:\u000b\t\u0005\r\u0018Q]\u0001\u0004M6d'bAAt\u0011\u0005qQ.\u001b8fGJ\fg\r\u001e4pe\u001e,\u0017\u0002BAv\u0003;\u0014\u0001bU5eK>sG._\u0001\u0006m\u0006dW/\u001a\u0013\u0003\u0003cLA!a=\u0002v\u000611\tT%F\u001dRSA!a>\u0002^\u0006!1+\u001b3f\u0001")
public final class CustomHoneyDrop
{
    @SideOnly(Side.CLIENT)
    public static void registerItemModels() {
        CustomHoneyDrop$.MODULE$.registerItemModels();
    }
    
    public static String getUnlocalizedName(final ItemStack stack) {
        return CustomHoneyDrop$.MODULE$.func_77667_c(stack);
    }
    
    public static void getSubItems(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        CustomHoneyDrop$.MODULE$.func_150895_a(tab, subItems);
    }
    
    public static Option<HoneyDropInfo> getData(final ItemStack stack) {
        return CustomHoneyDrop$.MODULE$.getData(stack);
    }
    
    public static Map<Object, HoneyDropInfo> data() {
        return CustomHoneyDrop$.MODULE$.data();
    }
    
    public static void net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(final String s) {
        CustomHoneyDrop$.MODULE$.net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(s);
    }
    
    public static String modId() {
        return CustomHoneyDrop$.MODULE$.modId();
    }
    
    public static String name() {
        return CustomHoneyDrop$.MODULE$.name();
    }
    
    @SideOnly(Side.CLIENT)
    public static ItemStack getDefaultInstance() {
        return CustomHoneyDrop$.MODULE$.func_190903_i();
    }
    
    public static IRarity getForgeRarity(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getForgeRarity(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void setTileEntityItemStackRenderer(final TileEntityItemStackRenderer tileEntityItemStackRenderer) {
        CustomHoneyDrop$.MODULE$.setTileEntityItemStackRenderer(tileEntityItemStackRenderer);
    }
    
    @SideOnly(Side.CLIENT)
    public static TileEntityItemStackRenderer getTileEntityItemStackRenderer() {
        return CustomHoneyDrop$.MODULE$.getTileEntityItemStackRenderer();
    }
    
    public static void onHorseArmorTick(final World world, final EntityLiving entityLiving, final ItemStack itemStack) {
        CustomHoneyDrop$.MODULE$.onHorseArmorTick(world, entityLiving, itemStack);
    }
    
    public static String getHorseArmorTexture(final EntityLiving entityLiving, final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getHorseArmorTexture(entityLiving, itemStack);
    }
    
    public static HorseArmorType getHorseArmorType(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getHorseArmorType(itemStack);
    }
    
    public static int getItemBurnTime(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getItemBurnTime(itemStack);
    }
    
    public static boolean isShield(final ItemStack itemStack, final EntityLivingBase entityLivingBase) {
        return CustomHoneyDrop$.MODULE$.isShield(itemStack, entityLivingBase);
    }
    
    public static boolean canDisableShield(final ItemStack itemStack, final ItemStack itemStack2, final EntityLivingBase entityLivingBase, final EntityLivingBase entityLivingBase2) {
        return CustomHoneyDrop$.MODULE$.canDisableShield(itemStack, itemStack2, entityLivingBase, entityLivingBase2);
    }
    
    public static ImmutableMap<String, ITimeValue> getAnimationParameters(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase) {
        return (ImmutableMap<String, ITimeValue>)CustomHoneyDrop$.MODULE$.getAnimationParameters(itemStack, world, entityLivingBase);
    }
    
    @Nullable
    public static ICapabilityProvider initCapabilities(final ItemStack itemStack, final NBTTagCompound nbtTagCompound) {
        return CustomHoneyDrop$.MODULE$.initCapabilities(itemStack, nbtTagCompound);
    }
    
    @Nullable
    public static String getCreatorModId(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getCreatorModId(itemStack);
    }
    
    public static boolean canContinueUsing(final ItemStack itemStack, final ItemStack itemStack2) {
        return CustomHoneyDrop$.MODULE$.canContinueUsing(itemStack, itemStack2);
    }
    
    public static boolean shouldCauseBlockBreakReset(final ItemStack itemStack, final ItemStack itemStack2) {
        return CustomHoneyDrop$.MODULE$.shouldCauseBlockBreakReset(itemStack, itemStack2);
    }
    
    public static boolean shouldCauseReequipAnimation(final ItemStack itemStack, final ItemStack itemStack2, final boolean b) {
        return CustomHoneyDrop$.MODULE$.shouldCauseReequipAnimation(itemStack, itemStack2, b);
    }
    
    public static boolean isBeaconPayment(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.isBeaconPayment(itemStack);
    }
    
    public static boolean canApplyAtEnchantingTable(final ItemStack itemStack, final Enchantment enchantment) {
        return CustomHoneyDrop$.MODULE$.canApplyAtEnchantingTable(itemStack, enchantment);
    }
    
    public static int getItemEnchantability(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getItemEnchantability(itemStack);
    }
    
    public static int getHarvestLevel(final ItemStack itemStack, final String s, final EntityPlayer entityPlayer, final IBlockState blockState) {
        return CustomHoneyDrop$.MODULE$.getHarvestLevel(itemStack, s, entityPlayer, blockState);
    }
    
    public static Set<String> getToolClasses(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getToolClasses(itemStack);
    }
    
    public static void setHarvestLevel(final String s, final int n) {
        CustomHoneyDrop$.MODULE$.setHarvestLevel(s, n);
    }
    
    public static int getItemStackLimit(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getItemStackLimit(itemStack);
    }
    
    public static boolean canHarvestBlock(final IBlockState blockState, final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.canHarvestBlock(blockState, itemStack);
    }
    
    public static boolean canDestroyBlockInCreative(final World world, final BlockPos blockPos, final ItemStack itemStack, final EntityPlayer entityPlayer) {
        return CustomHoneyDrop$.MODULE$.canDestroyBlockInCreative(world, blockPos, itemStack, entityPlayer);
    }
    
    public static void setDamage(final ItemStack itemStack, final int n) {
        CustomHoneyDrop$.MODULE$.setDamage(itemStack, n);
    }
    
    public static boolean isDamaged(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.isDamaged(itemStack);
    }
    
    public static int getMaxDamage(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getMaxDamage(itemStack);
    }
    
    public static int getRGBDurabilityForDisplay(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getRGBDurabilityForDisplay(itemStack);
    }
    
    public static double getDurabilityForDisplay(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getDurabilityForDisplay(itemStack);
    }
    
    public static boolean showDurabilityBar(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.showDurabilityBar(itemStack);
    }
    
    public static int getMetadata(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getMetadata(itemStack);
    }
    
    public static int getDamage(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getDamage(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderHelmetOverlay(final ItemStack itemStack, final EntityPlayer entityPlayer, final ScaledResolution scaledResolution, final float n) {
        CustomHoneyDrop$.MODULE$.renderHelmetOverlay(itemStack, entityPlayer, scaledResolution, n);
    }
    
    public static boolean onEntitySwing(final EntityLivingBase entityLivingBase, final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.onEntitySwing(entityLivingBase, itemStack);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static ModelBiped getArmorModel(final EntityLivingBase entityLivingBase, final ItemStack itemStack, final EntityEquipmentSlot entityEquipmentSlot, final ModelBiped modelBiped) {
        return CustomHoneyDrop$.MODULE$.getArmorModel(entityLivingBase, itemStack, entityEquipmentSlot, modelBiped);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static FontRenderer getFontRenderer(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getFontRenderer(itemStack);
    }
    
    @Nullable
    public static String getArmorTexture(final ItemStack itemStack, final Entity entity, final EntityEquipmentSlot entityEquipmentSlot, final String s) {
        return CustomHoneyDrop$.MODULE$.getArmorTexture(itemStack, entity, entityEquipmentSlot, s);
    }
    
    public static boolean isBookEnchantable(final ItemStack itemStack, final ItemStack itemStack2) {
        return CustomHoneyDrop$.MODULE$.isBookEnchantable(itemStack, itemStack2);
    }
    
    @Nullable
    public static EntityEquipmentSlot getEquipmentSlot(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getEquipmentSlot(itemStack);
    }
    
    public static boolean isValidArmor(final ItemStack itemStack, final EntityEquipmentSlot entityEquipmentSlot, final Entity entity) {
        return CustomHoneyDrop$.MODULE$.isValidArmor(itemStack, entityEquipmentSlot, entity);
    }
    
    public static void onArmorTick(final World world, final EntityPlayer entityPlayer, final ItemStack itemStack) {
        CustomHoneyDrop$.MODULE$.onArmorTick(world, entityPlayer, itemStack);
    }
    
    public static boolean doesSneakBypassUse(final ItemStack itemStack, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return CustomHoneyDrop$.MODULE$.doesSneakBypassUse(itemStack, blockAccess, blockPos, entityPlayer);
    }
    
    public static float getSmeltingExperience(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getSmeltingExperience(itemStack);
    }
    
    public static CreativeTabs[] getCreativeTabs() {
        return CustomHoneyDrop$.MODULE$.getCreativeTabs();
    }
    
    public static boolean onEntityItemUpdate(final EntityItem entityItem) {
        return CustomHoneyDrop$.MODULE$.onEntityItemUpdate(entityItem);
    }
    
    @Nullable
    public static Entity createEntity(final World world, final Entity entity, final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.createEntity(world, entity, itemStack);
    }
    
    public static boolean hasCustomEntity(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.hasCustomEntity(itemStack);
    }
    
    public static int getEntityLifespan(final ItemStack itemStack, final World world) {
        return CustomHoneyDrop$.MODULE$.getEntityLifespan(itemStack, world);
    }
    
    public static boolean hasContainerItem(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.hasContainerItem(itemStack);
    }
    
    public static ItemStack getContainerItem(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getContainerItem(itemStack);
    }
    
    public static boolean onLeftClickEntity(final ItemStack itemStack, final EntityPlayer entityPlayer, final Entity entity) {
        return CustomHoneyDrop$.MODULE$.onLeftClickEntity(itemStack, entityPlayer, entity);
    }
    
    public static void onUsingTick(final ItemStack itemStack, final EntityLivingBase entityLivingBase, final int n) {
        CustomHoneyDrop$.MODULE$.onUsingTick(itemStack, entityLivingBase, n);
    }
    
    public static boolean onBlockStartBreak(final ItemStack itemStack, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return CustomHoneyDrop$.MODULE$.onBlockStartBreak(itemStack, blockPos, entityPlayer);
    }
    
    public static void readNBTShareTag(final ItemStack itemStack, final NBTTagCompound nbtTagCompound) {
        CustomHoneyDrop$.MODULE$.readNBTShareTag(itemStack, nbtTagCompound);
    }
    
    @Nullable
    public static NBTTagCompound getNBTShareTag(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getNBTShareTag(itemStack);
    }
    
    public static float getXpRepairRatio(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.getXpRepairRatio(itemStack);
    }
    
    public static Item setNoRepair() {
        return CustomHoneyDrop$.MODULE$.setNoRepair();
    }
    
    public static boolean isRepairable() {
        return CustomHoneyDrop$.MODULE$.isRepairable();
    }
    
    public static EnumActionResult onItemUseFirst(final EntityPlayer entityPlayer, final World world, final BlockPos blockPos, final EnumFacing enumFacing, final float n, final float n2, final float n3, final EnumHand enumHand) {
        return CustomHoneyDrop$.MODULE$.onItemUseFirst(entityPlayer, world, blockPos, enumFacing, n, n2, n3, enumHand);
    }
    
    public static String getHighlightTip(final ItemStack itemStack, final String s) {
        return CustomHoneyDrop$.MODULE$.getHighlightTip(itemStack, s);
    }
    
    public static boolean onDroppedByPlayer(final ItemStack itemStack, final EntityPlayer entityPlayer) {
        return CustomHoneyDrop$.MODULE$.onDroppedByPlayer(itemStack, entityPlayer);
    }
    
    public static Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot entityEquipmentSlot, final ItemStack itemStack) {
        return (Multimap<String, AttributeModifier>)CustomHoneyDrop$.MODULE$.getAttributeModifiers(entityEquipmentSlot, itemStack);
    }
    
    @Deprecated
    public static Multimap<String, AttributeModifier> getItemAttributeModifiers(final EntityEquipmentSlot entityEquipmentSlot) {
        return (Multimap<String, AttributeModifier>)CustomHoneyDrop$.MODULE$.func_111205_h(entityEquipmentSlot);
    }
    
    public static boolean getIsRepairable(final ItemStack itemStack, final ItemStack itemStack2) {
        return CustomHoneyDrop$.MODULE$.func_82789_a(itemStack, itemStack2);
    }
    
    public static boolean canItemEditBlocks() {
        return CustomHoneyDrop$.MODULE$.func_82788_x();
    }
    
    public static Item setCreativeTab(final CreativeTabs creativeTabs) {
        return CustomHoneyDrop$.MODULE$.func_77637_a(creativeTabs);
    }
    
    @Nullable
    public static CreativeTabs getCreativeTab() {
        return CustomHoneyDrop$.MODULE$.func_77640_w();
    }
    
    public static int getItemEnchantability() {
        return CustomHoneyDrop$.MODULE$.func_77619_b();
    }
    
    public static boolean isEnchantable(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.func_77616_k(itemStack);
    }
    
    @Deprecated
    public static EnumRarity getRarity(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.func_77613_e(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasEffect(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.func_77636_d(itemStack);
    }
    
    public static String getItemStackDisplayName(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.func_77653_i(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void addInformation(final ItemStack itemStack, final World world, final List<String> list, final ITooltipFlag tooltipFlag) {
        CustomHoneyDrop$.MODULE$.func_77624_a(itemStack, world, (List)list, tooltipFlag);
    }
    
    public static void onPlayerStoppedUsing(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase, final int n) {
        CustomHoneyDrop$.MODULE$.func_77615_a(itemStack, world, entityLivingBase, n);
    }
    
    public static int getMaxItemUseDuration(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.func_77626_a(itemStack);
    }
    
    public static EnumAction getItemUseAction(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.func_77661_b(itemStack);
    }
    
    public static boolean isMap() {
        return CustomHoneyDrop$.MODULE$.func_77643_m_();
    }
    
    public static void onCreated(final ItemStack itemStack, final World world, final EntityPlayer entityPlayer) {
        CustomHoneyDrop$.MODULE$.func_77622_d(itemStack, world, entityPlayer);
    }
    
    public static void onUpdate(final ItemStack itemStack, final World world, final Entity entity, final int n, final boolean b) {
        CustomHoneyDrop$.MODULE$.func_77663_a(itemStack, world, entity, n, b);
    }
    
    @Deprecated
    public static boolean hasContainerItem() {
        return CustomHoneyDrop$.MODULE$.func_77634_r();
    }
    
    @Nullable
    public static Item getContainerItem() {
        return CustomHoneyDrop$.MODULE$.func_77668_q();
    }
    
    public static boolean getShareTag() {
        return CustomHoneyDrop$.MODULE$.func_77651_p();
    }
    
    public static Item setContainerItem(final Item item) {
        return CustomHoneyDrop$.MODULE$.func_77642_a(item);
    }
    
    public static String getUnlocalizedName() {
        return CustomHoneyDrop$.MODULE$.func_77658_a();
    }
    
    public static String getUnlocalizedNameInefficiently(final ItemStack itemStack) {
        return CustomHoneyDrop$.MODULE$.func_77657_g(itemStack);
    }
    
    public static Item setUnlocalizedName(final String s) {
        return CustomHoneyDrop$.MODULE$.func_77655_b(s);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean shouldRotateAroundWhenRendering() {
        return CustomHoneyDrop$.MODULE$.func_77629_n_();
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean isFull3D() {
        return CustomHoneyDrop$.MODULE$.func_77662_d();
    }
    
    public static Item setFull3D() {
        return CustomHoneyDrop$.MODULE$.func_77664_n();
    }
    
    public static boolean itemInteractionForEntity(final ItemStack itemStack, final EntityPlayer entityPlayer, final EntityLivingBase entityLivingBase, final EnumHand enumHand) {
        return CustomHoneyDrop$.MODULE$.func_111207_a(itemStack, entityPlayer, entityLivingBase, enumHand);
    }
    
    public static boolean canHarvestBlock(final IBlockState blockState) {
        return CustomHoneyDrop$.MODULE$.func_150897_b(blockState);
    }
    
    public static boolean onBlockDestroyed(final ItemStack itemStack, final World world, final IBlockState blockState, final BlockPos blockPos, final EntityLivingBase entityLivingBase) {
        return CustomHoneyDrop$.MODULE$.func_179218_a(itemStack, world, blockState, blockPos, entityLivingBase);
    }
    
    public static boolean hitEntity(final ItemStack itemStack, final EntityLivingBase entityLivingBase, final EntityLivingBase entityLivingBase2) {
        return CustomHoneyDrop$.MODULE$.func_77644_a(itemStack, entityLivingBase, entityLivingBase2);
    }
    
    public static boolean isDamageable() {
        return CustomHoneyDrop$.MODULE$.func_77645_m();
    }
    
    public static Item setMaxDamage(final int n) {
        return CustomHoneyDrop$.MODULE$.func_77656_e(n);
    }
    
    @Deprecated
    public static int getMaxDamage() {
        return CustomHoneyDrop$.MODULE$.func_77612_l();
    }
    
    public static Item setHasSubtypes(final boolean b) {
        return CustomHoneyDrop$.MODULE$.func_77627_a(b);
    }
    
    public static boolean getHasSubtypes() {
        return CustomHoneyDrop$.MODULE$.func_77614_k();
    }
    
    public static int getMetadata(final int n) {
        return CustomHoneyDrop$.MODULE$.func_77647_b(n);
    }
    
    @Deprecated
    public static int getItemStackLimit() {
        return CustomHoneyDrop$.MODULE$.func_77639_j();
    }
    
    public static ItemStack onItemUseFinish(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase) {
        return CustomHoneyDrop$.MODULE$.func_77654_b(itemStack, world, entityLivingBase);
    }
    
    public static ActionResult<ItemStack> onItemRightClick(final World world, final EntityPlayer entityPlayer, final EnumHand enumHand) {
        return (ActionResult<ItemStack>)CustomHoneyDrop$.MODULE$.func_77659_a(world, entityPlayer, enumHand);
    }
    
    public static float getDestroySpeed(final ItemStack itemStack, final IBlockState blockState) {
        return CustomHoneyDrop$.MODULE$.func_150893_a(itemStack, blockState);
    }
    
    public static EnumActionResult onItemUse(final EntityPlayer entityPlayer, final World world, final BlockPos blockPos, final EnumHand enumHand, final EnumFacing enumFacing, final float n, final float n2, final float n3) {
        return CustomHoneyDrop$.MODULE$.func_180614_a(entityPlayer, world, blockPos, enumHand, enumFacing, n, n2, n3);
    }
    
    public static Item setMaxStackSize(final int n) {
        return CustomHoneyDrop$.MODULE$.func_77625_d(n);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasCustomProperties() {
        return CustomHoneyDrop$.MODULE$.func_185040_i();
    }
    
    public static boolean updateItemStackNBT(final NBTTagCompound nbtTagCompound) {
        return CustomHoneyDrop$.MODULE$.func_179215_a(nbtTagCompound);
    }
    
    @SideOnly(Side.CLIENT)
    @Nullable
    public static IItemPropertyGetter getPropertyGetter(final ResourceLocation resourceLocation) {
        return CustomHoneyDrop$.MODULE$.func_185045_a(resourceLocation);
    }
    
    public static void addPropertyOverride(final ResourceLocation resourceLocation, final IItemPropertyGetter itemPropertyGetter) {
        CustomHoneyDrop$.MODULE$.func_185043_a(resourceLocation, itemPropertyGetter);
    }
    
    public static Class<Item> getRegistryType() {
        return CustomHoneyDrop$.MODULE$.getRegistryType();
    }
    
    @Nullable
    public static ResourceLocation getRegistryName() {
        return CustomHoneyDrop$.MODULE$.getRegistryName();
    }
    
    public static IForgeRegistryEntry setRegistryName(final String s, final String s2) {
        return CustomHoneyDrop$.MODULE$.setRegistryName(s, s2);
    }
    
    public static IForgeRegistryEntry setRegistryName(final ResourceLocation registryName) {
        return CustomHoneyDrop$.MODULE$.setRegistryName(registryName);
    }
    
    public static IForgeRegistryEntry setRegistryName(final String registryName) {
        return CustomHoneyDrop$.MODULE$.setRegistryName(registryName);
    }
    
    public static class HoneyDropInfo implements Product, Serializable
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
        
        public HoneyDropInfo copy(final String name, final int color1, final int color2) {
            return new HoneyDropInfo(name, color1, color2);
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
            return "HoneyDropInfo";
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
            return x$1 instanceof HoneyDropInfo;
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
                if (x$1 instanceof HoneyDropInfo) {
                    final HoneyDropInfo honeyDropInfo = (HoneyDropInfo)x$1;
                    final String name = this.name();
                    final String name2 = honeyDropInfo.name();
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
                            if (this.color1() == honeyDropInfo.color1() && this.color2() == honeyDropInfo.color2() && honeyDropInfo.canEqual(this)) {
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
        
        public HoneyDropInfo(final String name, final int color1, final int color2) {
            this.name = name;
            this.color1 = color1;
            this.color2 = color2;
            Product$class.$init$((Product)this);
        }
    }
}
