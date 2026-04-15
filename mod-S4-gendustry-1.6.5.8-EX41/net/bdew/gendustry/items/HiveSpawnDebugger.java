// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.items;

import scala.Product$class;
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
import net.minecraft.util.NonNullList;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.item.Item;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.Entity;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.gui.ScaledResolution;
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
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.bdew.gendustry.custom.hives.HiveDescription;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\t\u001dr!B\u0001\u0003\u0011\u0003Y\u0011!\u0005%jm\u0016\u001c\u0006/Y<o\t\u0016\u0014WoZ4fe*\u00111\u0001B\u0001\u0006SR,Wn\u001d\u0006\u0003\u000b\u0019\t\u0011bZ3oIV\u001cHO]=\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001\u0001\t\u0003\u00195i\u0011A\u0001\u0004\u0006\u001d\tA\ta\u0004\u0002\u0012\u0011&4Xm\u00159bo:$UMY;hO\u0016\u00148CA\u0007\u0011!\t\tR#D\u0001\u0013\u0015\t\u00191C\u0003\u0002\u0015\r\u0005\u0019A.\u001b2\n\u0005Y\u0011\"\u0001\u0003\"bg\u0016LE/Z7\t\u000baiA\u0011A\r\u0002\rqJg.\u001b;?)\u0005Ya\u0001B\u000e\u000e\u0001q\u00111b\u00115fG.\u0014Vm];miN\u0011!$\b\t\u0003=\u0005j\u0011a\b\u0006\u0002A\u0005)1oY1mC&\u0011!e\b\u0002\u0007\u0003:L(+\u001a4\t\u0011\u0011R\"Q1A\u0005\u0002\u0015\n\u0011\"[:Tk\u000e\u001cWm]:\u0016\u0003\u0019\u0002\"AH\u0014\n\u0005!z\"a\u0002\"p_2,\u0017M\u001c\u0005\tUi\u0011\t\u0011)A\u0005M\u0005Q\u0011n]*vG\u000e,7o\u001d\u0011\t\u000baQB\u0011\u0001\u0017\u0015\u00055z\u0003C\u0001\u0018\u001b\u001b\u0005i\u0001\"\u0002\u0013,\u0001\u00041c\u0001B\u0019\u000e\u0001J\u0012!c\u00115fG.\u0014Vm];miN+8mY3tgN!\u0001'L\u001a7!\tqB'\u0003\u00026?\t9\u0001K]8ek\u000e$\bC\u0001\u00108\u0013\tAtD\u0001\u0007TKJL\u0017\r\\5{C\ndW\rC\u0003\u0019a\u0011\u0005!\bF\u0001<!\tq\u0003\u0007C\u0004>a\u0005\u0005I\u0011\u0001\u001e\u0002\t\r|\u0007/\u001f\u0005\b\u007fA\n\t\u0011\"\u0011A\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\t\u0011\t\u0005\u0002C\u000f6\t1I\u0003\u0002E\u000b\u0006!A.\u00198h\u0015\u00051\u0015\u0001\u00026bm\u0006L!\u0001S\"\u0003\rM#(/\u001b8h\u0011\u001dQ\u0005'!A\u0005\u0002-\u000bA\u0002\u001d:pIV\u001cG/\u0011:jif,\u0012\u0001\u0014\t\u0003=5K!AT\u0010\u0003\u0007%sG\u000fC\u0004Qa\u0005\u0005I\u0011A)\u0002\u001dA\u0014x\u000eZ;di\u0016cW-\\3oiR\u0011!+\u0016\t\u0003=MK!\u0001V\u0010\u0003\u0007\u0005s\u0017\u0010C\u0004W\u001f\u0006\u0005\t\u0019\u0001'\u0002\u0007a$\u0013\u0007C\u0004Ya\u0005\u0005I\u0011I-\u0002\u001fA\u0014x\u000eZ;di&#XM]1u_J,\u0012A\u0017\t\u00047z\u0013V\"\u0001/\u000b\u0005u{\u0012AC2pY2,7\r^5p]&\u0011q\f\u0018\u0002\t\u0013R,'/\u0019;pe\"9\u0011\rMA\u0001\n\u0003\u0011\u0017\u0001C2b]\u0016\u000bX/\u00197\u0015\u0005\u0019\u001a\u0007b\u0002,a\u0003\u0003\u0005\rA\u0015\u0005\bKB\n\t\u0011\"\u0011g\u0003!A\u0017m\u001d5D_\u0012,G#\u0001'\t\u000f!\u0004\u0014\u0011!C!S\u0006AAo\\*ue&tw\rF\u0001B\u0011\u001dY\u0007'!A\u0005B1\fa!Z9vC2\u001cHC\u0001\u0014n\u0011\u001d1&.!AA\u0002I;qa\\\u0007\u0002\u0002#\u0005\u0001/\u0001\nDQ\u0016\u001c7NU3tk2$8+^2dKN\u001c\bC\u0001\u0018r\r\u001d\tT\"!A\t\u0002I\u001c2!]:7!\r!xoO\u0007\u0002k*\u0011aoH\u0001\beVtG/[7f\u0013\tAXOA\tBEN$(/Y2u\rVt7\r^5p]BBQ\u0001G9\u0005\u0002i$\u0012\u0001\u001d\u0005\bQF\f\t\u0011\"\u0012j\u0011\u001di\u0018/!A\u0005\u0002j\nQ!\u00199qYfD\u0001b`9\u0002\u0002\u0013\u0005\u0015\u0011A\u0001\bk:\f\u0007\u000f\u001d7z)\r1\u00131\u0001\u0005\t\u0003\u000bq\u0018\u0011!a\u0001w\u0005\u0019\u0001\u0010\n\u0019\t\u0013\u0005%\u0011/!A\u0005\n\u0005-\u0011a\u0003:fC\u0012\u0014Vm]8mm\u0016$\"!!\u0004\u0011\u0007\t\u000by!C\u0002\u0002\u0012\r\u0013aa\u00142kK\u000e$hABA\u000b\u001b\u0001\u000b9BA\tDQ\u0016\u001c7NU3tk2$h)Y5mK\u0012\u001cR!a\u0005.gYB1\"a\u0007\u0002\u0014\tU\r\u0011\"\u0001\u0002\u001e\u0005\u0019Qn]4\u0016\u0005\u0005}\u0001\u0003BA\u0011\u0003Oq1AHA\u0012\u0013\r\t)cH\u0001\u0007!J,G-\u001a4\n\u0007!\u000bICC\u0002\u0002&}A1\"!\f\u0002\u0014\tE\t\u0015!\u0003\u0002 \u0005!Qn]4!\u0011\u001dA\u00121\u0003C\u0001\u0003c!B!a\r\u00026A\u0019a&a\u0005\t\u0011\u0005m\u0011q\u0006a\u0001\u0003?A\u0011\"PA\n\u0003\u0003%\t!!\u000f\u0015\t\u0005M\u00121\b\u0005\u000b\u00037\t9\u0004%AA\u0002\u0005}\u0001BCA \u0003'\t\n\u0011\"\u0001\u0002B\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012\nTCAA\"U\u0011\ty\"!\u0012,\u0005\u0005\u001d\u0003\u0003BA%\u0003'j!!a\u0013\u000b\t\u00055\u0013qJ\u0001\nk:\u001c\u0007.Z2lK\u0012T1!!\u0015 \u0003)\tgN\\8uCRLwN\\\u0005\u0005\u0003+\nYEA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016D\u0001bPA\n\u0003\u0003%\t\u0005\u0011\u0005\t\u0015\u0006M\u0011\u0011!C\u0001\u0017\"I\u0001+a\u0005\u0002\u0002\u0013\u0005\u0011Q\f\u000b\u0004%\u0006}\u0003\u0002\u0003,\u0002\\\u0005\u0005\t\u0019\u0001'\t\u0011a\u000b\u0019\"!A\u0005BeC\u0011\"YA\n\u0003\u0003%\t!!\u001a\u0015\u0007\u0019\n9\u0007\u0003\u0005W\u0003G\n\t\u00111\u0001S\u0011!)\u00171CA\u0001\n\u00032\u0007\u0002\u00035\u0002\u0014\u0005\u0005I\u0011I5\t\u0013-\f\u0019\"!A\u0005B\u0005=Dc\u0001\u0014\u0002r!Aa+!\u001c\u0002\u0002\u0003\u0007!kB\u0005\u0002v5\t\t\u0011#\u0001\u0002x\u0005\t2\t[3dWJ+7/\u001e7u\r\u0006LG.\u001a3\u0011\u00079\nIHB\u0005\u0002\u00165\t\t\u0011#\u0001\u0002|M)\u0011\u0011PA?mA9A/a \u0002 \u0005M\u0012bAAAk\n\t\u0012IY:ue\u0006\u001cGOR;oGRLwN\\\u0019\t\u000fa\tI\b\"\u0001\u0002\u0006R\u0011\u0011q\u000f\u0005\tQ\u0006e\u0014\u0011!C#S\"IQ0!\u001f\u0002\u0002\u0013\u0005\u00151\u0012\u000b\u0005\u0003g\ti\t\u0003\u0005\u0002\u001c\u0005%\u0005\u0019AA\u0010\u0011%y\u0018\u0011PA\u0001\n\u0003\u000b\t\n\u0006\u0003\u0002\u0014\u0006e\u0005#\u0002\u0010\u0002\u0016\u0006}\u0011bAAL?\t1q\n\u001d;j_:D!\"!\u0002\u0002\u0010\u0006\u0005\t\u0019AA\u001a\u0011)\tI!!\u001f\u0002\u0002\u0013%\u00111\u0002\u0005\b\u0003?kA\u0011AAQ\u0003I\u0019\u0007.Z2l'B\fwO\u001c'pG\u0006$\u0018n\u001c8\u0015\u000f5\n\u0019+a.\u0002J\"A\u0011QUAO\u0001\u0004\t9+\u0001\u0003iSZ,\u0007\u0003BAU\u0003gk!!a+\u000b\t\u00055\u0016qV\u0001\u0006Q&4Xm\u001d\u0006\u0004\u0003c#\u0011AB2vgR|W.\u0003\u0003\u00026\u0006-&a\u0004%jm\u0016$Um]2sSB$\u0018n\u001c8\t\u0011\u0005e\u0016Q\u0014a\u0001\u0003w\u000bQa^8sY\u0012\u0004B!!0\u0002F6\u0011\u0011q\u0018\u0006\u0005\u0003s\u000b\tMC\u0002\u0002D\"\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\t\u0005\u001d\u0017q\u0018\u0002\u0006/>\u0014H\u000e\u001a\u0005\t\u0003\u0017\fi\n1\u0001\u0002N\u0006\u0019\u0001o\\:\u0011\t\u0005=\u0017\u0011\\\u0007\u0003\u0003#TA!a5\u0002V\u0006!Q.\u0019;i\u0015\u0011\t9.!1\u0002\tU$\u0018\u000e\\\u0005\u0005\u00037\f\tN\u0001\u0005CY>\u001c7\u000eU8t\u0011\u001d\ty.\u0004C!\u0003C\f\u0011b\u001c8Ji\u0016lWk]3\u0015%\u0005\r\u00181^A\u007f\u0003\u007f\u0014\tAa\u0003\u0003\u0016\t}!1\u0005\t\u0005\u0003K\f9/\u0004\u0002\u0002V&!\u0011\u0011^Ak\u0005A)e.^7BGRLwN\u001c*fgVdG\u000f\u0003\u0005\u0002n\u0006u\u0007\u0019AAx\u0003\u0019\u0001H.Y=feB!\u0011\u0011_A}\u001b\t\t\u0019P\u0003\u0003\u0002n\u0006U(\u0002BA|\u0003\u0003\fa!\u001a8uSRL\u0018\u0002BA~\u0003g\u0014A\"\u00128uSRL\b\u000b\\1zKJD\u0001\"!/\u0002^\u0002\u0007\u00111\u0018\u0005\t\u0003\u0017\fi\u000e1\u0001\u0002N\"A!1AAo\u0001\u0004\u0011)!\u0001\u0003iC:$\u0007\u0003BAs\u0005\u000fIAA!\u0003\u0002V\nAQI\\;n\u0011\u0006tG\r\u0003\u0005\u0003\u000e\u0005u\u0007\u0019\u0001B\b\u0003\u00191\u0017mY5oOB!\u0011Q\u001dB\t\u0013\u0011\u0011\u0019\"!6\u0003\u0015\u0015sW/\u001c$bG&tw\r\u0003\u0005\u0003\u0018\u0005u\u0007\u0019\u0001B\r\u0003\u0011A\u0017\u000e\u001e-\u0011\u0007y\u0011Y\"C\u0002\u0003\u001e}\u0011QA\u00127pCRD\u0001B!\t\u0002^\u0002\u0007!\u0011D\u0001\u0005Q&$\u0018\f\u0003\u0005\u0003&\u0005u\u0007\u0019\u0001B\r\u0003\u0011A\u0017\u000e\u001e.")
public final class HiveSpawnDebugger
{
    public static EnumActionResult onItemUse(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return HiveSpawnDebugger$.MODULE$.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
    }
    
    public static CheckResult checkSpawnLocation(final HiveDescription hive, final World world, final BlockPos pos) {
        return HiveSpawnDebugger$.MODULE$.checkSpawnLocation(hive, world, pos);
    }
    
    @SideOnly(Side.CLIENT)
    public static void registerItemModels() {
        HiveSpawnDebugger$.MODULE$.registerItemModels();
    }
    
    public static void net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(final String s) {
        HiveSpawnDebugger$.MODULE$.net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(s);
    }
    
    public static String modId() {
        return HiveSpawnDebugger$.MODULE$.modId();
    }
    
    public static String name() {
        return HiveSpawnDebugger$.MODULE$.name();
    }
    
    @SideOnly(Side.CLIENT)
    public static ItemStack getDefaultInstance() {
        return HiveSpawnDebugger$.MODULE$.func_190903_i();
    }
    
    public static IRarity getForgeRarity(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getForgeRarity(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void setTileEntityItemStackRenderer(final TileEntityItemStackRenderer tileEntityItemStackRenderer) {
        HiveSpawnDebugger$.MODULE$.setTileEntityItemStackRenderer(tileEntityItemStackRenderer);
    }
    
    @SideOnly(Side.CLIENT)
    public static TileEntityItemStackRenderer getTileEntityItemStackRenderer() {
        return HiveSpawnDebugger$.MODULE$.getTileEntityItemStackRenderer();
    }
    
    public static void onHorseArmorTick(final World world, final EntityLiving entityLiving, final ItemStack itemStack) {
        HiveSpawnDebugger$.MODULE$.onHorseArmorTick(world, entityLiving, itemStack);
    }
    
    public static String getHorseArmorTexture(final EntityLiving entityLiving, final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getHorseArmorTexture(entityLiving, itemStack);
    }
    
    public static HorseArmorType getHorseArmorType(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getHorseArmorType(itemStack);
    }
    
    public static int getItemBurnTime(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getItemBurnTime(itemStack);
    }
    
    public static boolean isShield(final ItemStack itemStack, final EntityLivingBase entityLivingBase) {
        return HiveSpawnDebugger$.MODULE$.isShield(itemStack, entityLivingBase);
    }
    
    public static boolean canDisableShield(final ItemStack itemStack, final ItemStack itemStack2, final EntityLivingBase entityLivingBase, final EntityLivingBase entityLivingBase2) {
        return HiveSpawnDebugger$.MODULE$.canDisableShield(itemStack, itemStack2, entityLivingBase, entityLivingBase2);
    }
    
    public static ImmutableMap<String, ITimeValue> getAnimationParameters(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase) {
        return (ImmutableMap<String, ITimeValue>)HiveSpawnDebugger$.MODULE$.getAnimationParameters(itemStack, world, entityLivingBase);
    }
    
    @Nullable
    public static ICapabilityProvider initCapabilities(final ItemStack itemStack, final NBTTagCompound nbtTagCompound) {
        return HiveSpawnDebugger$.MODULE$.initCapabilities(itemStack, nbtTagCompound);
    }
    
    @Nullable
    public static String getCreatorModId(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getCreatorModId(itemStack);
    }
    
    public static boolean canContinueUsing(final ItemStack itemStack, final ItemStack itemStack2) {
        return HiveSpawnDebugger$.MODULE$.canContinueUsing(itemStack, itemStack2);
    }
    
    public static boolean shouldCauseBlockBreakReset(final ItemStack itemStack, final ItemStack itemStack2) {
        return HiveSpawnDebugger$.MODULE$.shouldCauseBlockBreakReset(itemStack, itemStack2);
    }
    
    public static boolean shouldCauseReequipAnimation(final ItemStack itemStack, final ItemStack itemStack2, final boolean b) {
        return HiveSpawnDebugger$.MODULE$.shouldCauseReequipAnimation(itemStack, itemStack2, b);
    }
    
    public static boolean isBeaconPayment(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.isBeaconPayment(itemStack);
    }
    
    public static boolean canApplyAtEnchantingTable(final ItemStack itemStack, final Enchantment enchantment) {
        return HiveSpawnDebugger$.MODULE$.canApplyAtEnchantingTable(itemStack, enchantment);
    }
    
    public static int getItemEnchantability(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getItemEnchantability(itemStack);
    }
    
    public static int getHarvestLevel(final ItemStack itemStack, final String s, final EntityPlayer entityPlayer, final IBlockState blockState) {
        return HiveSpawnDebugger$.MODULE$.getHarvestLevel(itemStack, s, entityPlayer, blockState);
    }
    
    public static Set<String> getToolClasses(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getToolClasses(itemStack);
    }
    
    public static void setHarvestLevel(final String s, final int n) {
        HiveSpawnDebugger$.MODULE$.setHarvestLevel(s, n);
    }
    
    public static int getItemStackLimit(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getItemStackLimit(itemStack);
    }
    
    public static boolean canHarvestBlock(final IBlockState blockState, final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.canHarvestBlock(blockState, itemStack);
    }
    
    public static boolean canDestroyBlockInCreative(final World world, final BlockPos blockPos, final ItemStack itemStack, final EntityPlayer entityPlayer) {
        return HiveSpawnDebugger$.MODULE$.canDestroyBlockInCreative(world, blockPos, itemStack, entityPlayer);
    }
    
    public static void setDamage(final ItemStack itemStack, final int n) {
        HiveSpawnDebugger$.MODULE$.setDamage(itemStack, n);
    }
    
    public static boolean isDamaged(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.isDamaged(itemStack);
    }
    
    public static int getMaxDamage(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getMaxDamage(itemStack);
    }
    
    public static int getRGBDurabilityForDisplay(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getRGBDurabilityForDisplay(itemStack);
    }
    
    public static double getDurabilityForDisplay(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getDurabilityForDisplay(itemStack);
    }
    
    public static boolean showDurabilityBar(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.showDurabilityBar(itemStack);
    }
    
    public static int getMetadata(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getMetadata(itemStack);
    }
    
    public static int getDamage(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getDamage(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderHelmetOverlay(final ItemStack itemStack, final EntityPlayer entityPlayer, final ScaledResolution scaledResolution, final float n) {
        HiveSpawnDebugger$.MODULE$.renderHelmetOverlay(itemStack, entityPlayer, scaledResolution, n);
    }
    
    public static boolean onEntitySwing(final EntityLivingBase entityLivingBase, final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.onEntitySwing(entityLivingBase, itemStack);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static ModelBiped getArmorModel(final EntityLivingBase entityLivingBase, final ItemStack itemStack, final EntityEquipmentSlot entityEquipmentSlot, final ModelBiped modelBiped) {
        return HiveSpawnDebugger$.MODULE$.getArmorModel(entityLivingBase, itemStack, entityEquipmentSlot, modelBiped);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static FontRenderer getFontRenderer(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getFontRenderer(itemStack);
    }
    
    @Nullable
    public static String getArmorTexture(final ItemStack itemStack, final Entity entity, final EntityEquipmentSlot entityEquipmentSlot, final String s) {
        return HiveSpawnDebugger$.MODULE$.getArmorTexture(itemStack, entity, entityEquipmentSlot, s);
    }
    
    public static boolean isBookEnchantable(final ItemStack itemStack, final ItemStack itemStack2) {
        return HiveSpawnDebugger$.MODULE$.isBookEnchantable(itemStack, itemStack2);
    }
    
    @Nullable
    public static EntityEquipmentSlot getEquipmentSlot(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getEquipmentSlot(itemStack);
    }
    
    public static boolean isValidArmor(final ItemStack itemStack, final EntityEquipmentSlot entityEquipmentSlot, final Entity entity) {
        return HiveSpawnDebugger$.MODULE$.isValidArmor(itemStack, entityEquipmentSlot, entity);
    }
    
    public static void onArmorTick(final World world, final EntityPlayer entityPlayer, final ItemStack itemStack) {
        HiveSpawnDebugger$.MODULE$.onArmorTick(world, entityPlayer, itemStack);
    }
    
    public static boolean doesSneakBypassUse(final ItemStack itemStack, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return HiveSpawnDebugger$.MODULE$.doesSneakBypassUse(itemStack, blockAccess, blockPos, entityPlayer);
    }
    
    public static float getSmeltingExperience(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getSmeltingExperience(itemStack);
    }
    
    public static CreativeTabs[] getCreativeTabs() {
        return HiveSpawnDebugger$.MODULE$.getCreativeTabs();
    }
    
    public static boolean onEntityItemUpdate(final EntityItem entityItem) {
        return HiveSpawnDebugger$.MODULE$.onEntityItemUpdate(entityItem);
    }
    
    @Nullable
    public static Entity createEntity(final World world, final Entity entity, final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.createEntity(world, entity, itemStack);
    }
    
    public static boolean hasCustomEntity(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.hasCustomEntity(itemStack);
    }
    
    public static int getEntityLifespan(final ItemStack itemStack, final World world) {
        return HiveSpawnDebugger$.MODULE$.getEntityLifespan(itemStack, world);
    }
    
    public static boolean hasContainerItem(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.hasContainerItem(itemStack);
    }
    
    public static ItemStack getContainerItem(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getContainerItem(itemStack);
    }
    
    public static boolean onLeftClickEntity(final ItemStack itemStack, final EntityPlayer entityPlayer, final Entity entity) {
        return HiveSpawnDebugger$.MODULE$.onLeftClickEntity(itemStack, entityPlayer, entity);
    }
    
    public static void onUsingTick(final ItemStack itemStack, final EntityLivingBase entityLivingBase, final int n) {
        HiveSpawnDebugger$.MODULE$.onUsingTick(itemStack, entityLivingBase, n);
    }
    
    public static boolean onBlockStartBreak(final ItemStack itemStack, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return HiveSpawnDebugger$.MODULE$.onBlockStartBreak(itemStack, blockPos, entityPlayer);
    }
    
    public static void readNBTShareTag(final ItemStack itemStack, final NBTTagCompound nbtTagCompound) {
        HiveSpawnDebugger$.MODULE$.readNBTShareTag(itemStack, nbtTagCompound);
    }
    
    @Nullable
    public static NBTTagCompound getNBTShareTag(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getNBTShareTag(itemStack);
    }
    
    public static float getXpRepairRatio(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.getXpRepairRatio(itemStack);
    }
    
    public static Item setNoRepair() {
        return HiveSpawnDebugger$.MODULE$.setNoRepair();
    }
    
    public static boolean isRepairable() {
        return HiveSpawnDebugger$.MODULE$.isRepairable();
    }
    
    public static EnumActionResult onItemUseFirst(final EntityPlayer entityPlayer, final World world, final BlockPos blockPos, final EnumFacing enumFacing, final float n, final float n2, final float n3, final EnumHand enumHand) {
        return HiveSpawnDebugger$.MODULE$.onItemUseFirst(entityPlayer, world, blockPos, enumFacing, n, n2, n3, enumHand);
    }
    
    public static String getHighlightTip(final ItemStack itemStack, final String s) {
        return HiveSpawnDebugger$.MODULE$.getHighlightTip(itemStack, s);
    }
    
    public static boolean onDroppedByPlayer(final ItemStack itemStack, final EntityPlayer entityPlayer) {
        return HiveSpawnDebugger$.MODULE$.onDroppedByPlayer(itemStack, entityPlayer);
    }
    
    public static Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot entityEquipmentSlot, final ItemStack itemStack) {
        return (Multimap<String, AttributeModifier>)HiveSpawnDebugger$.MODULE$.getAttributeModifiers(entityEquipmentSlot, itemStack);
    }
    
    @Deprecated
    public static Multimap<String, AttributeModifier> getItemAttributeModifiers(final EntityEquipmentSlot entityEquipmentSlot) {
        return (Multimap<String, AttributeModifier>)HiveSpawnDebugger$.MODULE$.func_111205_h(entityEquipmentSlot);
    }
    
    public static boolean getIsRepairable(final ItemStack itemStack, final ItemStack itemStack2) {
        return HiveSpawnDebugger$.MODULE$.func_82789_a(itemStack, itemStack2);
    }
    
    public static boolean canItemEditBlocks() {
        return HiveSpawnDebugger$.MODULE$.func_82788_x();
    }
    
    public static Item setCreativeTab(final CreativeTabs creativeTabs) {
        return HiveSpawnDebugger$.MODULE$.func_77637_a(creativeTabs);
    }
    
    @Nullable
    public static CreativeTabs getCreativeTab() {
        return HiveSpawnDebugger$.MODULE$.func_77640_w();
    }
    
    public static void getSubItems(final CreativeTabs creativeTabs, final NonNullList<ItemStack> list) {
        HiveSpawnDebugger$.MODULE$.func_150895_a(creativeTabs, (NonNullList)list);
    }
    
    public static int getItemEnchantability() {
        return HiveSpawnDebugger$.MODULE$.func_77619_b();
    }
    
    public static boolean isEnchantable(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.func_77616_k(itemStack);
    }
    
    @Deprecated
    public static EnumRarity getRarity(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.func_77613_e(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasEffect(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.func_77636_d(itemStack);
    }
    
    public static String getItemStackDisplayName(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.func_77653_i(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void addInformation(final ItemStack itemStack, final World world, final List<String> list, final ITooltipFlag tooltipFlag) {
        HiveSpawnDebugger$.MODULE$.func_77624_a(itemStack, world, (List)list, tooltipFlag);
    }
    
    public static void onPlayerStoppedUsing(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase, final int n) {
        HiveSpawnDebugger$.MODULE$.func_77615_a(itemStack, world, entityLivingBase, n);
    }
    
    public static int getMaxItemUseDuration(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.func_77626_a(itemStack);
    }
    
    public static EnumAction getItemUseAction(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.func_77661_b(itemStack);
    }
    
    public static boolean isMap() {
        return HiveSpawnDebugger$.MODULE$.func_77643_m_();
    }
    
    public static void onCreated(final ItemStack itemStack, final World world, final EntityPlayer entityPlayer) {
        HiveSpawnDebugger$.MODULE$.func_77622_d(itemStack, world, entityPlayer);
    }
    
    public static void onUpdate(final ItemStack itemStack, final World world, final Entity entity, final int n, final boolean b) {
        HiveSpawnDebugger$.MODULE$.func_77663_a(itemStack, world, entity, n, b);
    }
    
    @Deprecated
    public static boolean hasContainerItem() {
        return HiveSpawnDebugger$.MODULE$.func_77634_r();
    }
    
    @Nullable
    public static Item getContainerItem() {
        return HiveSpawnDebugger$.MODULE$.func_77668_q();
    }
    
    public static boolean getShareTag() {
        return HiveSpawnDebugger$.MODULE$.func_77651_p();
    }
    
    public static Item setContainerItem(final Item item) {
        return HiveSpawnDebugger$.MODULE$.func_77642_a(item);
    }
    
    public static String getUnlocalizedName(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.func_77667_c(itemStack);
    }
    
    public static String getUnlocalizedName() {
        return HiveSpawnDebugger$.MODULE$.func_77658_a();
    }
    
    public static String getUnlocalizedNameInefficiently(final ItemStack itemStack) {
        return HiveSpawnDebugger$.MODULE$.func_77657_g(itemStack);
    }
    
    public static Item setUnlocalizedName(final String s) {
        return HiveSpawnDebugger$.MODULE$.func_77655_b(s);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean shouldRotateAroundWhenRendering() {
        return HiveSpawnDebugger$.MODULE$.func_77629_n_();
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean isFull3D() {
        return HiveSpawnDebugger$.MODULE$.func_77662_d();
    }
    
    public static Item setFull3D() {
        return HiveSpawnDebugger$.MODULE$.func_77664_n();
    }
    
    public static boolean itemInteractionForEntity(final ItemStack itemStack, final EntityPlayer entityPlayer, final EntityLivingBase entityLivingBase, final EnumHand enumHand) {
        return HiveSpawnDebugger$.MODULE$.func_111207_a(itemStack, entityPlayer, entityLivingBase, enumHand);
    }
    
    public static boolean canHarvestBlock(final IBlockState blockState) {
        return HiveSpawnDebugger$.MODULE$.func_150897_b(blockState);
    }
    
    public static boolean onBlockDestroyed(final ItemStack itemStack, final World world, final IBlockState blockState, final BlockPos blockPos, final EntityLivingBase entityLivingBase) {
        return HiveSpawnDebugger$.MODULE$.func_179218_a(itemStack, world, blockState, blockPos, entityLivingBase);
    }
    
    public static boolean hitEntity(final ItemStack itemStack, final EntityLivingBase entityLivingBase, final EntityLivingBase entityLivingBase2) {
        return HiveSpawnDebugger$.MODULE$.func_77644_a(itemStack, entityLivingBase, entityLivingBase2);
    }
    
    public static boolean isDamageable() {
        return HiveSpawnDebugger$.MODULE$.func_77645_m();
    }
    
    public static Item setMaxDamage(final int n) {
        return HiveSpawnDebugger$.MODULE$.func_77656_e(n);
    }
    
    @Deprecated
    public static int getMaxDamage() {
        return HiveSpawnDebugger$.MODULE$.func_77612_l();
    }
    
    public static Item setHasSubtypes(final boolean b) {
        return HiveSpawnDebugger$.MODULE$.func_77627_a(b);
    }
    
    public static boolean getHasSubtypes() {
        return HiveSpawnDebugger$.MODULE$.func_77614_k();
    }
    
    public static int getMetadata(final int n) {
        return HiveSpawnDebugger$.MODULE$.func_77647_b(n);
    }
    
    @Deprecated
    public static int getItemStackLimit() {
        return HiveSpawnDebugger$.MODULE$.func_77639_j();
    }
    
    public static ItemStack onItemUseFinish(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase) {
        return HiveSpawnDebugger$.MODULE$.func_77654_b(itemStack, world, entityLivingBase);
    }
    
    public static ActionResult<ItemStack> onItemRightClick(final World world, final EntityPlayer entityPlayer, final EnumHand enumHand) {
        return (ActionResult<ItemStack>)HiveSpawnDebugger$.MODULE$.func_77659_a(world, entityPlayer, enumHand);
    }
    
    public static float getDestroySpeed(final ItemStack itemStack, final IBlockState blockState) {
        return HiveSpawnDebugger$.MODULE$.func_150893_a(itemStack, blockState);
    }
    
    public static Item setMaxStackSize(final int n) {
        return HiveSpawnDebugger$.MODULE$.func_77625_d(n);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasCustomProperties() {
        return HiveSpawnDebugger$.MODULE$.func_185040_i();
    }
    
    public static boolean updateItemStackNBT(final NBTTagCompound nbtTagCompound) {
        return HiveSpawnDebugger$.MODULE$.func_179215_a(nbtTagCompound);
    }
    
    @SideOnly(Side.CLIENT)
    @Nullable
    public static IItemPropertyGetter getPropertyGetter(final ResourceLocation resourceLocation) {
        return HiveSpawnDebugger$.MODULE$.func_185045_a(resourceLocation);
    }
    
    public static void addPropertyOverride(final ResourceLocation resourceLocation, final IItemPropertyGetter itemPropertyGetter) {
        HiveSpawnDebugger$.MODULE$.func_185043_a(resourceLocation, itemPropertyGetter);
    }
    
    public static Class<Item> getRegistryType() {
        return HiveSpawnDebugger$.MODULE$.getRegistryType();
    }
    
    @Nullable
    public static ResourceLocation getRegistryName() {
        return HiveSpawnDebugger$.MODULE$.getRegistryName();
    }
    
    public static IForgeRegistryEntry setRegistryName(final String s, final String s2) {
        return HiveSpawnDebugger$.MODULE$.setRegistryName(s, s2);
    }
    
    public static IForgeRegistryEntry setRegistryName(final ResourceLocation registryName) {
        return HiveSpawnDebugger$.MODULE$.setRegistryName(registryName);
    }
    
    public static IForgeRegistryEntry setRegistryName(final String registryName) {
        return HiveSpawnDebugger$.MODULE$.setRegistryName(registryName);
    }
    
    public static class CheckResult
    {
        private final boolean isSuccess;
        
        public boolean isSuccess() {
            return this.isSuccess;
        }
        
        public CheckResult(final boolean isSuccess) {
            this.isSuccess = isSuccess;
        }
    }
    
    public static class CheckResultSuccess extends CheckResult implements Product, Serializable
    {
        public CheckResultSuccess copy() {
            return new CheckResultSuccess();
        }
        
        public String productPrefix() {
            return "CheckResultSuccess";
        }
        
        public int productArity() {
            return 0;
        }
        
        public Object productElement(final int x$1) {
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
        }
        
        public Iterator<Object> productIterator() {
            return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
        }
        
        public boolean canEqual(final Object x$1) {
            return x$1 instanceof CheckResultSuccess;
        }
        
        public int hashCode() {
            return ScalaRunTime$.MODULE$._hashCode((Product)this);
        }
        
        public String toString() {
            return ScalaRunTime$.MODULE$._toString((Product)this);
        }
        
        public boolean equals(final Object x$1) {
            return x$1 instanceof CheckResultSuccess && ((CheckResultSuccess)x$1).canEqual(this);
        }
        
        public CheckResultSuccess() {
            super(true);
            Product$class.$init$((Product)this);
        }
    }
    
    public static class CheckResultFailed extends CheckResult implements Product, Serializable
    {
        private final String msg;
        
        public String msg() {
            return this.msg;
        }
        
        public CheckResultFailed copy(final String msg) {
            return new CheckResultFailed(msg);
        }
        
        public String copy$default$1() {
            return this.msg();
        }
        
        public String productPrefix() {
            return "CheckResultFailed";
        }
        
        public int productArity() {
            return 1;
        }
        
        public Object productElement(final int x$1) {
            switch (x$1) {
                default: {
                    throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
                }
                case 0: {
                    return this.msg();
                }
            }
        }
        
        public Iterator<Object> productIterator() {
            return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
        }
        
        public boolean canEqual(final Object x$1) {
            return x$1 instanceof CheckResultFailed;
        }
        
        public int hashCode() {
            return ScalaRunTime$.MODULE$._hashCode((Product)this);
        }
        
        public String toString() {
            return ScalaRunTime$.MODULE$._toString((Product)this);
        }
        
        public boolean equals(final Object x$1) {
            if (this != x$1) {
                if (x$1 instanceof CheckResultFailed) {
                    final CheckResultFailed checkResultFailed = (CheckResultFailed)x$1;
                    final String msg = this.msg();
                    final String msg2 = checkResultFailed.msg();
                    boolean b = false;
                    Label_0077: {
                        Label_0076: {
                            if (msg == null) {
                                if (msg2 != null) {
                                    break Label_0076;
                                }
                            }
                            else if (!msg.equals(msg2)) {
                                break Label_0076;
                            }
                            if (checkResultFailed.canEqual(this)) {
                                b = true;
                                break Label_0077;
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
        
        public CheckResultFailed(final String msg) {
            this.msg = msg;
            super(false);
            Product$class.$init$((Product)this);
        }
    }
}
