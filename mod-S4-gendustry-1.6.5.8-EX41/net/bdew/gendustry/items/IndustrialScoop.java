// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.items;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ActionResult;
import net.minecraft.item.EnumAction;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.Entity;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.enchantment.Enchantment;
import javax.annotation.Nullable;
import net.minecraftforge.common.animation.ITimeValue;
import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.passive.HorseArmorType;
import net.minecraft.entity.EntityLiving;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import net.minecraftforge.common.IRarity;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.Set;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.bdew.lib.recipes.gencfg.ConfigSection;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import scala.PartialFunction;
import scala.Function1;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.Optional;
import ic2.api.item.IElectricItemManager;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005mw!B\u0001\u0003\u0011\u0003Y\u0011aD%oIV\u001cHO]5bYN\u001bwn\u001c9\u000b\u0005\r!\u0011!B5uK6\u001c(BA\u0003\u0007\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001\u0001C\u0001\u0007\u000e\u001b\u0005\u0011a!\u0002\b\u0003\u0011\u0003y!aD%oIV\u001cHO]5bYN\u001bwn\u001c9\u0014\u000b5\u0001rC\u0007\u0011\u0011\u0005E)R\"\u0001\n\u000b\u0005\r\u0019\"B\u0001\u000b\u0007\u0003\ra\u0017NY\u0005\u0003-I\u0011\u0001BQ1tKR{w\u000e\u001c\t\u0003#aI!!\u0007\n\u0003\u001b\t\u000b7/Z%uK6l\u0015\u000e_5o!\tYb$D\u0001\u001d\u0015\tiB!A\u0003q_^,'/\u0003\u0002 9\tY\u0011\n^3n!><XM]3e!\t\t\u0003&D\u0001#\u0015\t\u0019C%\u0001\u0003d_J,'BA\u0013'\u0003\r\t\u0007/\u001b\u0006\u0002O\u0005Aam\u001c:fgR\u0014\u00180\u0003\u0002*E\tQ\u0011\nV8pYN\u001bwn\u001c9\t\u000b-jA\u0011\u0001\u0017\u0002\rqJg.\u001b;?)\u0005Y\u0001\u0002\u0003\u0018\u000e\u0011\u000b\u0007I\u0011A\u0018\u0002\u0007\r4w-F\u00011!\t\td'D\u00013\u0015\t\u0019D'\u0001\u0004hK:\u001cgm\u001a\u0006\u0003kM\tqA]3dSB,7/\u0003\u00028e\ti1i\u001c8gS\u001e\u001cVm\u0019;j_:D\u0001\"O\u0007\t\u0002\u0003\u0006K\u0001M\u0001\u0005G\u001a<\u0007\u0005\u0003\u0005<\u001b!\u0015\r\u0011\"\u0001=\u0003-i'\u000eU3s\u0007\"\f'oZ3\u0016\u0003u\u0002\"AP!\u000e\u0003}R\u0011\u0001Q\u0001\u0006g\u000e\fG.Y\u0005\u0003\u0005~\u00121!\u00138u\u0011!!U\u0002#A!B\u0013i\u0014\u0001D7k!\u0016\u00148\t[1sO\u0016\u0004\u0003\u0002\u0003$\u000e\u0011\u000b\u0007I\u0011\u0001\u001f\u0002\u00135\f\u0007p\u00115be\u001e,\u0007\u0002\u0003%\u000e\u0011\u0003\u0005\u000b\u0015B\u001f\u0002\u00155\f\u0007p\u00115be\u001e,\u0007\u0005\u0003\u0005K\u001b!\u0015\r\u0011\"\u0001=\u0003A\u0019\u0018\u000e\\6u_V\u001c\u0007n\u00115be\u001e,7\u000f\u0003\u0005M\u001b!\u0005\t\u0015)\u0003>\u0003E\u0019\u0018\u000e\\6u_V\u001c\u0007n\u00115be\u001e,7\u000f\t\u0005\u0006\u001d6!\teT\u0001\u0010O\u0016$H)Z:ue>L8\u000b]3fIR\u0019\u0001kU/\u0011\u0005y\n\u0016B\u0001*@\u0005\u00151En\\1u\u0011\u0015!V\n1\u0001V\u0003\u0015\u0019H/Y2l!\t16,D\u0001X\u0015\tA\u0016,\u0001\u0003ji\u0016l'B\u0001.\t\u0003%i\u0017N\\3de\u00064G/\u0003\u0002]/\nI\u0011\n^3n'R\f7m\u001b\u0005\u0006=6\u0003\raX\u0001\u0006gR\fG/\u001a\t\u0003A\u0012l\u0011!\u0019\u0006\u0003=\nT!aY-\u0002\u000b\tdwnY6\n\u0005\u0015\f'aC%CY>\u001c7n\u0015;bi\u0016DQaZ\u0007\u0005B!\f\u0011b\u001c8Ji\u0016lWk]3\u0015\u001d%|\u0007p`A\b\u00033\t\u0019#a\n\u0002,A\u0011!.\\\u0007\u0002W*\u0011A.W\u0001\u0005kRLG.\u0003\u0002oW\n\u0001RI\\;n\u0003\u000e$\u0018n\u001c8SKN,H\u000e\u001e\u0005\u0006a\u001a\u0004\r!]\u0001\u0007a2\f\u00170\u001a:\u0011\u0005I4X\"A:\u000b\u0005A$(BA;Z\u0003\u0019)g\u000e^5us&\u0011qo\u001d\u0002\r\u000b:$\u0018\u000e^=QY\u0006LXM\u001d\u0005\u0006s\u001a\u0004\rA_\u0001\u0006o>\u0014H\u000e\u001a\t\u0003wvl\u0011\u0001 \u0006\u0003sfK!A ?\u0003\u000b]{'\u000f\u001c3\t\u000f\u0005\u0005a\r1\u0001\u0002\u0004\u0005\u0019\u0001o\\:\u0011\t\u0005\u0015\u00111B\u0007\u0003\u0003\u000fQ1!!\u0003l\u0003\u0011i\u0017\r\u001e5\n\t\u00055\u0011q\u0001\u0002\t\u00052|7m\u001b)pg\"9\u0011\u0011\u00034A\u0002\u0005M\u0011\u0001\u00025b]\u0012\u00042A[A\u000b\u0013\r\t9b\u001b\u0002\t\u000b:,X\u000eS1oI\"9\u00111\u00044A\u0002\u0005u\u0011A\u00024bG&tw\rE\u0002k\u0003?I1!!\tl\u0005))e.^7GC\u000eLgn\u001a\u0005\u0007\u0003K1\u0007\u0019\u0001)\u0002\t!LG\u000f\u0017\u0005\u0007\u0003S1\u0007\u0019\u0001)\u0002\t!LG/\u0017\u0005\u0007\u0003[1\u0007\u0019\u0001)\u0002\t!LGO\u0017\u0005\b\u0003ciA\u0011IA\u001a\u0003AygN\u00117pG.$Um\u001d;s_f,G\r\u0006\u0007\u00026\u0005m\u0012QHA \u0003\u0003\n\u0019\u0005E\u0002?\u0003oI1!!\u000f@\u0005\u001d\u0011un\u001c7fC:Da\u0001VA\u0018\u0001\u0004)\u0006BB=\u00020\u0001\u0007!\u0010\u0003\u0004_\u0003_\u0001\ra\u0018\u0005\t\u0003\u0003\ty\u00031\u0001\u0002\u0004!9\u0001/a\fA\u0002\u0005\u0015\u0003\u0003BA$\u0003\u0013j\u0011\u0001^\u0005\u0004\u0003\u0017\"(\u0001E#oi&$\u0018\u0010T5wS:<')Y:f\u0011\u001d\ty%\u0004C!\u0003#\n\u0011\u0002[5u\u000b:$\u0018\u000e^=\u0015\u0011\u0005U\u00121KA+\u00033Ba\u0001VA'\u0001\u0004)\u0006\u0002CA,\u0003\u001b\u0002\r!!\u0012\u0002\rQ\f'oZ3u\u0011\u001d\u0001\u0018Q\na\u0001\u0003\u000bBq!!\u0018\u000e\t\u0003\ny&\u0001\bbI\u0012LeNZ8s[\u0006$\u0018n\u001c8\u0015\u0015\u0005\u0005\u0014qMA5\u0003W\nY\tE\u0002?\u0003GJ1!!\u001a@\u0005\u0011)f.\u001b;\t\rQ\u000bY\u00061\u0001V\u0011\u0019I\u00181\fa\u0001u\"A\u0011QNA.\u0001\u0004\ty'A\u0004u_>dG/\u001b9\u0011\r\u0005E\u0014\u0011PA?\u001b\t\t\u0019HC\u0002m\u0003kR!!a\u001e\u0002\t)\fg/Y\u0005\u0005\u0003w\n\u0019H\u0001\u0003MSN$\b\u0003BA@\u0003\u000bs1APAA\u0013\r\t\u0019iP\u0001\u0007!J,G-\u001a4\n\t\u0005\u001d\u0015\u0011\u0012\u0002\u0007'R\u0014\u0018N\\4\u000b\u0007\u0005\ru\b\u0003\u0005\u0002\u000e\u0006m\u0003\u0019AAH\u0003\u00151G.Y4t!\u0011\t\t*!'\u000e\u0005\u0005M%b\u00017\u0002\u0016*\u0019\u0011qS-\u0002\r\rd\u0017.\u001a8u\u0013\u0011\tY*a%\u0003\u0019%#vn\u001c7uSB4E.Y4\t\u000f\u0005}U\u0002\"\u0011\u0002\"\u0006Yq-\u001a;Tk\nLE/Z7t)\u0019\t\t'a)\u00024\"A\u0011QUAO\u0001\u0004\t9+A\u0002uC\n\u0004B!!+\u000206\u0011\u00111\u0016\u0006\u0004\u0003[K\u0016aC2sK\u0006$\u0018N^3uC\nLA!!-\u0002,\na1I]3bi&4X\rV1cg\"A\u0011QWAO\u0001\u0004\t9,\u0001\u0005tk\nLE/Z7t!\u0011Q\u0017\u0011X+\n\u0007\u0005m6NA\u0006O_:tU\u000f\u001c7MSN$\bbBA`\u001b\u0011\u0005\u0013\u0011Y\u0001\u0016O\u0016$\u0018\n^3n\u000b:\u001c\u0007.\u00198uC\nLG.\u001b;z)\u0005i\u0004bBAc\u001b\u0011\u0005\u0013qY\u0001\u0010O\u0016$\u0018j\u001d*fa\u0006L'/\u00192mKR1\u0011QGAe\u0003\u001bDq!a3\u0002D\u0002\u0007Q+\u0001\u0004ti\u0006\u001c7.\r\u0005\b\u0003\u001f\f\u0019\r1\u0001V\u0003\u0019\u0019H/Y2le!9\u00111[\u0007\u0005B\u0005U\u0017!E5t\u0005>|7.\u00128dQ\u0006tG/\u00192mKR1\u0011QGAl\u00033Dq!a3\u0002R\u0002\u0007Q\u000bC\u0004\u0002P\u0006E\u0007\u0019A+")
public final class IndustrialScoop
{
    public static int useCharge$default$2() {
        return IndustrialScoop$.MODULE$.useCharge$default$2();
    }
    
    public static void setDamage(final ItemStack stack, final int damage) {
        IndustrialScoop$.MODULE$.setDamage(stack, damage);
    }
    
    public static ItemStack stackWithCharge(final int charge) {
        return IndustrialScoop$.MODULE$.stackWithCharge(charge);
    }
    
    public static void updateDamage(final ItemStack stack) {
        IndustrialScoop$.MODULE$.updateDamage(stack);
    }
    
    public static void setCharge(final ItemStack stack, final int charge) {
        IndustrialScoop$.MODULE$.setCharge(stack, charge);
    }
    
    public static boolean hasCharges(final ItemStack stack) {
        return IndustrialScoop$.MODULE$.hasCharges(stack);
    }
    
    public static int getCharge(final ItemStack stack) {
        return IndustrialScoop$.MODULE$.getCharge(stack);
    }
    
    public static int getMaxEnergyStored(final ItemStack container) {
        return IndustrialScoop$.MODULE$.getMaxEnergyStored(container);
    }
    
    public static int getEnergyStored(final ItemStack container) {
        return IndustrialScoop$.MODULE$.getEnergyStored(container);
    }
    
    public static int extractEnergy(final ItemStack container, final int maxExtract, final boolean simulate) {
        return IndustrialScoop$.MODULE$.extractEnergy(container, maxExtract, simulate);
    }
    
    public static int receiveEnergy(final ItemStack container, final int maxReceive, final boolean simulate) {
        return IndustrialScoop$.MODULE$.receiveEnergy(container, maxReceive, simulate);
    }
    
    @Optional.Method(modid = "ic2")
    public static IElectricItemManager getManager(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getManager(itemStack);
    }
    
    public static void useCharge(final ItemStack stack, final int uses, final EntityLivingBase player) {
        IndustrialScoop$.MODULE$.useCharge(stack, uses, player);
    }
    
    public static ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return IndustrialScoop$.MODULE$.initCapabilities(stack, nbt);
    }
    
    public static <T> void addCapability(final Capability<T> cap, final Function1<ItemStack, T> f) {
        IndustrialScoop$.MODULE$.addCapability((net.minecraftforge.common.capabilities.Capability<Object>)cap, (scala.Function1<ItemStack, Object>)f);
    }
    
    public static <T> void addCapability(final Capability<T> cap, final PartialFunction<ItemStack, T> f) {
        IndustrialScoop$.MODULE$.addCapability((net.minecraftforge.common.capabilities.Capability<Object>)cap, (scala.PartialFunction<ItemStack, Object>)f);
    }
    
    public static boolean isBookEnchantable(final ItemStack stack1, final ItemStack stack2) {
        return IndustrialScoop$.MODULE$.isBookEnchantable(stack1, stack2);
    }
    
    public static boolean getIsRepairable(final ItemStack stack1, final ItemStack stack2) {
        return IndustrialScoop$.MODULE$.func_82789_a(stack1, stack2);
    }
    
    public static int getItemEnchantability() {
        return IndustrialScoop$.MODULE$.func_77619_b();
    }
    
    public static void getSubItems(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        IndustrialScoop$.MODULE$.func_150895_a(tab, subItems);
    }
    
    public static void addInformation(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flags) {
        IndustrialScoop$.MODULE$.func_77624_a(stack, world, tooltip, flags);
    }
    
    public static boolean hitEntity(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase player) {
        return IndustrialScoop$.MODULE$.func_77644_a(stack, target, player);
    }
    
    public static boolean onBlockDestroyed(final ItemStack stack, final World world, final IBlockState state, final BlockPos pos, final EntityLivingBase player) {
        return IndustrialScoop$.MODULE$.func_179218_a(stack, world, state, pos, player);
    }
    
    public static EnumActionResult onItemUse(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return IndustrialScoop$.MODULE$.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
    }
    
    public static float getDestroySpeed(final ItemStack stack, final IBlockState state) {
        return IndustrialScoop$.MODULE$.func_150893_a(stack, state);
    }
    
    public static int silktouchCharges() {
        return IndustrialScoop$.MODULE$.silktouchCharges();
    }
    
    public static int maxCharge() {
        return IndustrialScoop$.MODULE$.maxCharge();
    }
    
    public static int mjPerCharge() {
        return IndustrialScoop$.MODULE$.mjPerCharge();
    }
    
    public static ConfigSection cfg() {
        return IndustrialScoop$.MODULE$.cfg();
    }
    
    @SideOnly(Side.CLIENT)
    public static void registerItemModels() {
        IndustrialScoop$.MODULE$.registerItemModels();
    }
    
    public static void net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(final String s) {
        IndustrialScoop$.MODULE$.net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(s);
    }
    
    public static String modId() {
        return IndustrialScoop$.MODULE$.modId();
    }
    
    public static String name() {
        return IndustrialScoop$.MODULE$.name();
    }
    
    public static Set<String> getToolClasses(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getToolClasses(itemStack);
    }
    
    public static int getHarvestLevel(final ItemStack itemStack, final String s, final EntityPlayer entityPlayer, final IBlockState blockState) {
        return IndustrialScoop$.MODULE$.getHarvestLevel(itemStack, s, entityPlayer, blockState);
    }
    
    public static Multimap<String, AttributeModifier> getItemAttributeModifiers(final EntityEquipmentSlot entityEquipmentSlot) {
        return (Multimap<String, AttributeModifier>)IndustrialScoop$.MODULE$.func_111205_h(entityEquipmentSlot);
    }
    
    public static String getToolMaterialName() {
        return IndustrialScoop$.MODULE$.func_77861_e();
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean isFull3D() {
        return IndustrialScoop$.MODULE$.func_77662_d();
    }
    
    @SideOnly(Side.CLIENT)
    public static ItemStack getDefaultInstance() {
        return IndustrialScoop$.MODULE$.func_190903_i();
    }
    
    public static IRarity getForgeRarity(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getForgeRarity(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void setTileEntityItemStackRenderer(final TileEntityItemStackRenderer tileEntityItemStackRenderer) {
        IndustrialScoop$.MODULE$.setTileEntityItemStackRenderer(tileEntityItemStackRenderer);
    }
    
    @SideOnly(Side.CLIENT)
    public static TileEntityItemStackRenderer getTileEntityItemStackRenderer() {
        return IndustrialScoop$.MODULE$.getTileEntityItemStackRenderer();
    }
    
    public static void onHorseArmorTick(final World world, final EntityLiving entityLiving, final ItemStack itemStack) {
        IndustrialScoop$.MODULE$.onHorseArmorTick(world, entityLiving, itemStack);
    }
    
    public static String getHorseArmorTexture(final EntityLiving entityLiving, final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getHorseArmorTexture(entityLiving, itemStack);
    }
    
    public static HorseArmorType getHorseArmorType(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getHorseArmorType(itemStack);
    }
    
    public static int getItemBurnTime(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getItemBurnTime(itemStack);
    }
    
    public static boolean isShield(final ItemStack itemStack, final EntityLivingBase entityLivingBase) {
        return IndustrialScoop$.MODULE$.isShield(itemStack, entityLivingBase);
    }
    
    public static boolean canDisableShield(final ItemStack itemStack, final ItemStack itemStack2, final EntityLivingBase entityLivingBase, final EntityLivingBase entityLivingBase2) {
        return IndustrialScoop$.MODULE$.canDisableShield(itemStack, itemStack2, entityLivingBase, entityLivingBase2);
    }
    
    public static ImmutableMap<String, ITimeValue> getAnimationParameters(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase) {
        return (ImmutableMap<String, ITimeValue>)IndustrialScoop$.MODULE$.getAnimationParameters(itemStack, world, entityLivingBase);
    }
    
    @Nullable
    public static String getCreatorModId(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getCreatorModId(itemStack);
    }
    
    public static boolean canContinueUsing(final ItemStack itemStack, final ItemStack itemStack2) {
        return IndustrialScoop$.MODULE$.canContinueUsing(itemStack, itemStack2);
    }
    
    public static boolean shouldCauseBlockBreakReset(final ItemStack itemStack, final ItemStack itemStack2) {
        return IndustrialScoop$.MODULE$.shouldCauseBlockBreakReset(itemStack, itemStack2);
    }
    
    public static boolean shouldCauseReequipAnimation(final ItemStack itemStack, final ItemStack itemStack2, final boolean b) {
        return IndustrialScoop$.MODULE$.shouldCauseReequipAnimation(itemStack, itemStack2, b);
    }
    
    public static boolean isBeaconPayment(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.isBeaconPayment(itemStack);
    }
    
    public static boolean canApplyAtEnchantingTable(final ItemStack itemStack, final Enchantment enchantment) {
        return IndustrialScoop$.MODULE$.canApplyAtEnchantingTable(itemStack, enchantment);
    }
    
    public static int getItemEnchantability(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getItemEnchantability(itemStack);
    }
    
    public static void setHarvestLevel(final String s, final int n) {
        IndustrialScoop$.MODULE$.setHarvestLevel(s, n);
    }
    
    public static int getItemStackLimit(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getItemStackLimit(itemStack);
    }
    
    public static boolean canHarvestBlock(final IBlockState blockState, final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.canHarvestBlock(blockState, itemStack);
    }
    
    public static boolean canDestroyBlockInCreative(final World world, final BlockPos blockPos, final ItemStack itemStack, final EntityPlayer entityPlayer) {
        return IndustrialScoop$.MODULE$.canDestroyBlockInCreative(world, blockPos, itemStack, entityPlayer);
    }
    
    public static boolean isDamaged(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.isDamaged(itemStack);
    }
    
    public static int getMaxDamage(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getMaxDamage(itemStack);
    }
    
    public static int getRGBDurabilityForDisplay(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getRGBDurabilityForDisplay(itemStack);
    }
    
    public static double getDurabilityForDisplay(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getDurabilityForDisplay(itemStack);
    }
    
    public static boolean showDurabilityBar(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.showDurabilityBar(itemStack);
    }
    
    public static int getMetadata(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getMetadata(itemStack);
    }
    
    public static int getDamage(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getDamage(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderHelmetOverlay(final ItemStack itemStack, final EntityPlayer entityPlayer, final ScaledResolution scaledResolution, final float n) {
        IndustrialScoop$.MODULE$.renderHelmetOverlay(itemStack, entityPlayer, scaledResolution, n);
    }
    
    public static boolean onEntitySwing(final EntityLivingBase entityLivingBase, final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.onEntitySwing(entityLivingBase, itemStack);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static ModelBiped getArmorModel(final EntityLivingBase entityLivingBase, final ItemStack itemStack, final EntityEquipmentSlot entityEquipmentSlot, final ModelBiped modelBiped) {
        return IndustrialScoop$.MODULE$.getArmorModel(entityLivingBase, itemStack, entityEquipmentSlot, modelBiped);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static FontRenderer getFontRenderer(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getFontRenderer(itemStack);
    }
    
    @Nullable
    public static String getArmorTexture(final ItemStack itemStack, final Entity entity, final EntityEquipmentSlot entityEquipmentSlot, final String s) {
        return IndustrialScoop$.MODULE$.getArmorTexture(itemStack, entity, entityEquipmentSlot, s);
    }
    
    @Nullable
    public static EntityEquipmentSlot getEquipmentSlot(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getEquipmentSlot(itemStack);
    }
    
    public static boolean isValidArmor(final ItemStack itemStack, final EntityEquipmentSlot entityEquipmentSlot, final Entity entity) {
        return IndustrialScoop$.MODULE$.isValidArmor(itemStack, entityEquipmentSlot, entity);
    }
    
    public static void onArmorTick(final World world, final EntityPlayer entityPlayer, final ItemStack itemStack) {
        IndustrialScoop$.MODULE$.onArmorTick(world, entityPlayer, itemStack);
    }
    
    public static boolean doesSneakBypassUse(final ItemStack itemStack, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return IndustrialScoop$.MODULE$.doesSneakBypassUse(itemStack, blockAccess, blockPos, entityPlayer);
    }
    
    public static float getSmeltingExperience(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getSmeltingExperience(itemStack);
    }
    
    public static CreativeTabs[] getCreativeTabs() {
        return IndustrialScoop$.MODULE$.getCreativeTabs();
    }
    
    public static boolean onEntityItemUpdate(final EntityItem entityItem) {
        return IndustrialScoop$.MODULE$.onEntityItemUpdate(entityItem);
    }
    
    @Nullable
    public static Entity createEntity(final World world, final Entity entity, final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.createEntity(world, entity, itemStack);
    }
    
    public static boolean hasCustomEntity(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.hasCustomEntity(itemStack);
    }
    
    public static int getEntityLifespan(final ItemStack itemStack, final World world) {
        return IndustrialScoop$.MODULE$.getEntityLifespan(itemStack, world);
    }
    
    public static boolean hasContainerItem(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.hasContainerItem(itemStack);
    }
    
    public static ItemStack getContainerItem(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getContainerItem(itemStack);
    }
    
    public static boolean onLeftClickEntity(final ItemStack itemStack, final EntityPlayer entityPlayer, final Entity entity) {
        return IndustrialScoop$.MODULE$.onLeftClickEntity(itemStack, entityPlayer, entity);
    }
    
    public static void onUsingTick(final ItemStack itemStack, final EntityLivingBase entityLivingBase, final int n) {
        IndustrialScoop$.MODULE$.onUsingTick(itemStack, entityLivingBase, n);
    }
    
    public static boolean onBlockStartBreak(final ItemStack itemStack, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return IndustrialScoop$.MODULE$.onBlockStartBreak(itemStack, blockPos, entityPlayer);
    }
    
    public static void readNBTShareTag(final ItemStack itemStack, final NBTTagCompound nbtTagCompound) {
        IndustrialScoop$.MODULE$.readNBTShareTag(itemStack, nbtTagCompound);
    }
    
    @Nullable
    public static NBTTagCompound getNBTShareTag(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getNBTShareTag(itemStack);
    }
    
    public static float getXpRepairRatio(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.getXpRepairRatio(itemStack);
    }
    
    public static Item setNoRepair() {
        return IndustrialScoop$.MODULE$.setNoRepair();
    }
    
    public static boolean isRepairable() {
        return IndustrialScoop$.MODULE$.isRepairable();
    }
    
    public static EnumActionResult onItemUseFirst(final EntityPlayer entityPlayer, final World world, final BlockPos blockPos, final EnumFacing enumFacing, final float n, final float n2, final float n3, final EnumHand enumHand) {
        return IndustrialScoop$.MODULE$.onItemUseFirst(entityPlayer, world, blockPos, enumFacing, n, n2, n3, enumHand);
    }
    
    public static String getHighlightTip(final ItemStack itemStack, final String s) {
        return IndustrialScoop$.MODULE$.getHighlightTip(itemStack, s);
    }
    
    public static boolean onDroppedByPlayer(final ItemStack itemStack, final EntityPlayer entityPlayer) {
        return IndustrialScoop$.MODULE$.onDroppedByPlayer(itemStack, entityPlayer);
    }
    
    public static Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot entityEquipmentSlot, final ItemStack itemStack) {
        return (Multimap<String, AttributeModifier>)IndustrialScoop$.MODULE$.getAttributeModifiers(entityEquipmentSlot, itemStack);
    }
    
    public static boolean canItemEditBlocks() {
        return IndustrialScoop$.MODULE$.func_82788_x();
    }
    
    public static Item setCreativeTab(final CreativeTabs creativeTabs) {
        return IndustrialScoop$.MODULE$.func_77637_a(creativeTabs);
    }
    
    @Nullable
    public static CreativeTabs getCreativeTab() {
        return IndustrialScoop$.MODULE$.func_77640_w();
    }
    
    public static boolean isEnchantable(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.func_77616_k(itemStack);
    }
    
    @Deprecated
    public static EnumRarity getRarity(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.func_77613_e(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasEffect(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.func_77636_d(itemStack);
    }
    
    public static String getItemStackDisplayName(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.func_77653_i(itemStack);
    }
    
    public static void onPlayerStoppedUsing(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase, final int n) {
        IndustrialScoop$.MODULE$.func_77615_a(itemStack, world, entityLivingBase, n);
    }
    
    public static int getMaxItemUseDuration(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.func_77626_a(itemStack);
    }
    
    public static EnumAction getItemUseAction(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.func_77661_b(itemStack);
    }
    
    public static boolean isMap() {
        return IndustrialScoop$.MODULE$.func_77643_m_();
    }
    
    public static void onCreated(final ItemStack itemStack, final World world, final EntityPlayer entityPlayer) {
        IndustrialScoop$.MODULE$.func_77622_d(itemStack, world, entityPlayer);
    }
    
    public static void onUpdate(final ItemStack itemStack, final World world, final Entity entity, final int n, final boolean b) {
        IndustrialScoop$.MODULE$.func_77663_a(itemStack, world, entity, n, b);
    }
    
    @Deprecated
    public static boolean hasContainerItem() {
        return IndustrialScoop$.MODULE$.func_77634_r();
    }
    
    @Nullable
    public static Item getContainerItem() {
        return IndustrialScoop$.MODULE$.func_77668_q();
    }
    
    public static boolean getShareTag() {
        return IndustrialScoop$.MODULE$.func_77651_p();
    }
    
    public static Item setContainerItem(final Item item) {
        return IndustrialScoop$.MODULE$.func_77642_a(item);
    }
    
    public static String getUnlocalizedName(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.func_77667_c(itemStack);
    }
    
    public static String getUnlocalizedName() {
        return IndustrialScoop$.MODULE$.func_77658_a();
    }
    
    public static String getUnlocalizedNameInefficiently(final ItemStack itemStack) {
        return IndustrialScoop$.MODULE$.func_77657_g(itemStack);
    }
    
    public static Item setUnlocalizedName(final String s) {
        return IndustrialScoop$.MODULE$.func_77655_b(s);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean shouldRotateAroundWhenRendering() {
        return IndustrialScoop$.MODULE$.func_77629_n_();
    }
    
    public static Item setFull3D() {
        return IndustrialScoop$.MODULE$.func_77664_n();
    }
    
    public static boolean itemInteractionForEntity(final ItemStack itemStack, final EntityPlayer entityPlayer, final EntityLivingBase entityLivingBase, final EnumHand enumHand) {
        return IndustrialScoop$.MODULE$.func_111207_a(itemStack, entityPlayer, entityLivingBase, enumHand);
    }
    
    public static boolean canHarvestBlock(final IBlockState blockState) {
        return IndustrialScoop$.MODULE$.func_150897_b(blockState);
    }
    
    public static boolean isDamageable() {
        return IndustrialScoop$.MODULE$.func_77645_m();
    }
    
    public static Item setMaxDamage(final int n) {
        return IndustrialScoop$.MODULE$.func_77656_e(n);
    }
    
    @Deprecated
    public static int getMaxDamage() {
        return IndustrialScoop$.MODULE$.func_77612_l();
    }
    
    public static Item setHasSubtypes(final boolean b) {
        return IndustrialScoop$.MODULE$.func_77627_a(b);
    }
    
    public static boolean getHasSubtypes() {
        return IndustrialScoop$.MODULE$.func_77614_k();
    }
    
    public static int getMetadata(final int n) {
        return IndustrialScoop$.MODULE$.func_77647_b(n);
    }
    
    @Deprecated
    public static int getItemStackLimit() {
        return IndustrialScoop$.MODULE$.func_77639_j();
    }
    
    public static ItemStack onItemUseFinish(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase) {
        return IndustrialScoop$.MODULE$.func_77654_b(itemStack, world, entityLivingBase);
    }
    
    public static ActionResult<ItemStack> onItemRightClick(final World world, final EntityPlayer entityPlayer, final EnumHand enumHand) {
        return (ActionResult<ItemStack>)IndustrialScoop$.MODULE$.func_77659_a(world, entityPlayer, enumHand);
    }
    
    public static Item setMaxStackSize(final int n) {
        return IndustrialScoop$.MODULE$.func_77625_d(n);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasCustomProperties() {
        return IndustrialScoop$.MODULE$.func_185040_i();
    }
    
    public static boolean updateItemStackNBT(final NBTTagCompound nbtTagCompound) {
        return IndustrialScoop$.MODULE$.func_179215_a(nbtTagCompound);
    }
    
    @SideOnly(Side.CLIENT)
    @Nullable
    public static IItemPropertyGetter getPropertyGetter(final ResourceLocation resourceLocation) {
        return IndustrialScoop$.MODULE$.func_185045_a(resourceLocation);
    }
    
    public static void addPropertyOverride(final ResourceLocation resourceLocation, final IItemPropertyGetter itemPropertyGetter) {
        IndustrialScoop$.MODULE$.func_185043_a(resourceLocation, itemPropertyGetter);
    }
    
    public static Class<Item> getRegistryType() {
        return IndustrialScoop$.MODULE$.getRegistryType();
    }
    
    @Nullable
    public static ResourceLocation getRegistryName() {
        return IndustrialScoop$.MODULE$.getRegistryName();
    }
    
    public static IForgeRegistryEntry setRegistryName(final String s, final String s2) {
        return IndustrialScoop$.MODULE$.setRegistryName(s, s2);
    }
    
    public static IForgeRegistryEntry setRegistryName(final ResourceLocation registryName) {
        return IndustrialScoop$.MODULE$.setRegistryName(registryName);
    }
    
    public static IForgeRegistryEntry setRegistryName(final String registryName) {
        return IndustrialScoop$.MODULE$.setRegistryName(registryName);
    }
}
