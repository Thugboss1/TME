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
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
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
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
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

@ScalaSignature(bytes = "\u0006\u0001\u0005mv!B\u0001\u0003\u0011\u0003Y\u0011!E%oIV\u001cHO]5bY\u001e\u0013\u0018M\u001a;fe*\u00111\u0001B\u0001\u0006SR,Wn\u001d\u0006\u0003\u000b\u0019\t\u0011bZ3oIV\u001cHO]=\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001\u0001\t\u0003\u00195i\u0011A\u0001\u0004\u0006\u001d\tA\ta\u0004\u0002\u0012\u0013:$Wo\u001d;sS\u0006dwI]1gi\u0016\u00148\u0003B\u0007\u0011/u\u0001\"!E\u000b\u000e\u0003IQ!aA\n\u000b\u0005Q1\u0011a\u00017jE&\u0011aC\u0005\u0002\t\u0005\u0006\u001cX\rV8pYB\u0011\u0001dG\u0007\u00023)\u0011!\u0004B\u0001\u0006a><XM]\u0005\u00039e\u00111\"\u0013;f[B{w/\u001a:fIB\u0011a$J\u0007\u0002?)\u0011\u0001%I\u0001\u000eCJ\u0014wN]5dk2$XO]3\u000b\u0005\t\u001a\u0013aA1qS*\tA%\u0001\u0005g_J,7\u000f\u001e:z\u0013\t1sD\u0001\u0007J)>|Gn\u0012:bMR,'\u000fC\u0003)\u001b\u0011\u0005\u0011&\u0001\u0004=S:LGO\u0010\u000b\u0002\u0017!A1&\u0004EC\u0002\u0013\u0005A&A\u0002dM\u001e,\u0012!\f\t\u0003]Mj\u0011a\f\u0006\u0003aE\naaZ3oG\u001a<'B\u0001\u001a\u0014\u0003\u001d\u0011XmY5qKNL!\u0001N\u0018\u0003\u001b\r{gNZ5h'\u0016\u001cG/[8o\u0011!1T\u0002#A!B\u0013i\u0013\u0001B2gO\u0002B\u0001\u0002O\u0007\t\u0006\u0004%\t!O\u0001\f[*\u0004VM]\"iCJ<W-F\u0001;!\tYd(D\u0001=\u0015\u0005i\u0014!B:dC2\f\u0017BA =\u0005\rIe\u000e\u001e\u0005\t\u00036A\t\u0011)Q\u0005u\u0005aQN\u001b)fe\u000eC\u0017M]4fA!A1)\u0004EC\u0002\u0013\u0005\u0011(A\u0005nCb\u001c\u0005.\u0019:hK\"AQ)\u0004E\u0001B\u0003&!(\u0001\u0006nCb\u001c\u0005.\u0019:hK\u0002B\u0001bR\u0007\t\u0006\u0004%\t!O\u0001\u0004C>,\u0007\u0002C%\u000e\u0011\u0003\u0005\u000b\u0015\u0002\u001e\u0002\t\u0005|W\r\t\u0005\t\u00176A)\u0019!C\u0001\u0019\u0006y1/\u00199mS:<Wj\u001c3jM&,'/F\u0001N!\tYd*\u0003\u0002Py\t)a\t\\8bi\"A\u0011+\u0004E\u0001B\u0003&Q*\u0001\ttCBd\u0017N\\4N_\u0012Lg-[3sA!)1+\u0004C!)\u0006yq-\u001a;EKN$(o\\=Ta\u0016,G\rF\u0002N+~CQA\u0016*A\u0002]\u000bQa\u001d;bG.\u0004\"\u0001W/\u000e\u0003eS!AW.\u0002\t%$X-\u001c\u0006\u00039\"\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005yK&!C%uK6\u001cF/Y2l\u0011\u0015\u0001'\u000b1\u0001b\u0003\u0015\u0019H/\u0019;f!\t\u0011g-D\u0001d\u0015\t\u0001GM\u0003\u0002f7\u0006)!\r\\8dW&\u0011qm\u0019\u0002\f\u0013\ncwnY6Ti\u0006$X\rC\u0003j\u001b\u0011\u0005#.\u0001\tp]\ncwnY6EKN$(o\\=fIR91N\\8wo\u0006\r\u0001CA\u001em\u0013\tiGHA\u0004C_>dW-\u00198\t\u000bYC\u0007\u0019A,\t\u000bAD\u0007\u0019A9\u0002\u000b]|'\u000f\u001c3\u0011\u0005I$X\"A:\u000b\u0005A\\\u0016BA;t\u0005\u00159vN\u001d7e\u0011\u0015\u0001\u0007\u000e1\u0001b\u0011\u0015A\b\u000e1\u0001z\u0003\r\u0001xn\u001d\t\u0003u~l\u0011a\u001f\u0006\u0003yv\fA!\\1uQ*\u0011apW\u0001\u0005kRLG.C\u0002\u0002\u0002m\u0014\u0001B\u00117pG.\u0004vn\u001d\u0005\b\u0003\u000bA\u0007\u0019AA\u0004\u0003\u0019\u0001H.Y=feB!\u0011\u0011BA\b\u001b\t\tYAC\u0002\u0002\u000em\u000ba!\u001a8uSRL\u0018\u0002BA\t\u0003\u0017\u0011\u0001#\u00128uSRLH*\u001b<j]\u001e\u0014\u0015m]3\t\u000f\u0005UQ\u0002\"\u0011\u0002\u0018\u0005I\u0001.\u001b;F]RLG/\u001f\u000b\bW\u0006e\u00111DA\u0010\u0011\u00191\u00161\u0003a\u0001/\"A\u0011QDA\n\u0001\u0004\t9!\u0001\u0004uCJ<W\r\u001e\u0005\t\u0003\u000b\t\u0019\u00021\u0001\u0002\b!9\u00111E\u0007\u0005B\u0005\u0015\u0012AD1eI&sgm\u001c:nCRLwN\u001c\u000b\u000b\u0003O\ti#a\f\u00022\u0005E\u0003cA\u001e\u0002*%\u0019\u00111\u0006\u001f\u0003\tUs\u0017\u000e\u001e\u0005\u0007-\u0006\u0005\u0002\u0019A,\t\rA\f\t\u00031\u0001r\u0011!\t\u0019$!\tA\u0002\u0005U\u0012a\u0002;p_2$\u0018\u000e\u001d\t\u0007\u0003o\ty$a\u0011\u000e\u0005\u0005e\"b\u0001@\u0002<)\u0011\u0011QH\u0001\u0005U\u00064\u0018-\u0003\u0003\u0002B\u0005e\"\u0001\u0002'jgR\u0004B!!\u0012\u0002L9\u00191(a\u0012\n\u0007\u0005%C(\u0001\u0004Qe\u0016$WMZ\u0005\u0005\u0003\u001b\nyE\u0001\u0004TiJLgn\u001a\u0006\u0004\u0003\u0013b\u0004\u0002CA*\u0003C\u0001\r!!\u0016\u0002\u000b\u0019d\u0017mZ:\u0011\t\u0005]\u0013qL\u0007\u0003\u00033R1A`A.\u0015\r\tifW\u0001\u0007G2LWM\u001c;\n\t\u0005\u0005\u0014\u0011\f\u0002\r\u0013R{w\u000e\u001c;ja\u001ac\u0017m\u001a\u0005\b\u0003KjA\u0011IA4\u0003-9W\r^*vE&#X-\\:\u0015\r\u0005\u001d\u0012\u0011NA=\u0011!\tY'a\u0019A\u0002\u00055\u0014a\u0001;bEB!\u0011qNA;\u001b\t\t\tHC\u0002\u0002tm\u000b1b\u0019:fCRLg/\u001a;bE&!\u0011qOA9\u00051\u0019%/Z1uSZ,G+\u00192t\u0011!\tY(a\u0019A\u0002\u0005u\u0014\u0001C:vE&#X-\\:\u0011\u000b\u0005}\u0014\u0011Q,\u000e\u0003uL1!a!~\u0005-quN\u001c(vY2d\u0015n\u001d;\t\u000f\u0005\u001dU\u0002\"\u0011\u0002\n\u0006)r-\u001a;Ji\u0016lWI\\2iC:$\u0018MY5mSRLH#\u0001\u001e\t\u000f\u00055U\u0002\"\u0011\u0002\u0010\u0006yq-\u001a;JgJ+\u0007/Y5sC\ndW\rF\u0003l\u0003#\u000b)\nC\u0004\u0002\u0014\u0006-\u0005\u0019A,\u0002\rM$\u0018mY62\u0011\u001d\t9*a#A\u0002]\u000baa\u001d;bG.\u0014\u0004bBAN\u001b\u0011\u0005\u0013QT\u0001\u0012SN\u0014un\\6F]\u000eD\u0017M\u001c;bE2,G#B6\u0002 \u0006\u0005\u0006bBAJ\u00033\u0003\ra\u0016\u0005\b\u0003/\u000bI\n1\u0001X\u0011\u001d\t)+\u0004C\u0001\u0003O\u000b!cZ3u'\u0006\u0004H.\u001b8h\u001b>$\u0017NZ5feRIQ*!+\u0002,\u00065\u0016\u0011\u0018\u0005\u0007-\u0006\r\u0006\u0019A,\t\rA\f\u0019\u000b1\u0001r\u0011!\t)!a)A\u0002\u0005=\u0006\u0003BAY\u0003kk!!a-\u000b\t\u0005\u0015\u00111B\u0005\u0005\u0003o\u000b\u0019L\u0001\u0007F]RLG/\u001f)mCf,'\u000f\u0003\u0004y\u0003G\u0003\r!\u001f")
public final class IndustrialGrafter
{
    public static int useCharge$default$2() {
        return IndustrialGrafter$.MODULE$.useCharge$default$2();
    }
    
    public static void setDamage(final ItemStack stack, final int damage) {
        IndustrialGrafter$.MODULE$.setDamage(stack, damage);
    }
    
    public static ItemStack stackWithCharge(final int charge) {
        return IndustrialGrafter$.MODULE$.stackWithCharge(charge);
    }
    
    public static void updateDamage(final ItemStack stack) {
        IndustrialGrafter$.MODULE$.updateDamage(stack);
    }
    
    public static void setCharge(final ItemStack stack, final int charge) {
        IndustrialGrafter$.MODULE$.setCharge(stack, charge);
    }
    
    public static boolean hasCharges(final ItemStack stack) {
        return IndustrialGrafter$.MODULE$.hasCharges(stack);
    }
    
    public static int getCharge(final ItemStack stack) {
        return IndustrialGrafter$.MODULE$.getCharge(stack);
    }
    
    public static int getMaxEnergyStored(final ItemStack container) {
        return IndustrialGrafter$.MODULE$.getMaxEnergyStored(container);
    }
    
    public static int getEnergyStored(final ItemStack container) {
        return IndustrialGrafter$.MODULE$.getEnergyStored(container);
    }
    
    public static int extractEnergy(final ItemStack container, final int maxExtract, final boolean simulate) {
        return IndustrialGrafter$.MODULE$.extractEnergy(container, maxExtract, simulate);
    }
    
    public static int receiveEnergy(final ItemStack container, final int maxReceive, final boolean simulate) {
        return IndustrialGrafter$.MODULE$.receiveEnergy(container, maxReceive, simulate);
    }
    
    @Optional.Method(modid = "ic2")
    public static IElectricItemManager getManager(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getManager(itemStack);
    }
    
    public static void useCharge(final ItemStack stack, final int uses, final EntityLivingBase player) {
        IndustrialGrafter$.MODULE$.useCharge(stack, uses, player);
    }
    
    public static ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return IndustrialGrafter$.MODULE$.initCapabilities(stack, nbt);
    }
    
    public static <T> void addCapability(final Capability<T> cap, final Function1<ItemStack, T> f) {
        IndustrialGrafter$.MODULE$.addCapability((net.minecraftforge.common.capabilities.Capability<Object>)cap, (scala.Function1<ItemStack, Object>)f);
    }
    
    public static <T> void addCapability(final Capability<T> cap, final PartialFunction<ItemStack, T> f) {
        IndustrialGrafter$.MODULE$.addCapability((net.minecraftforge.common.capabilities.Capability<Object>)cap, (scala.PartialFunction<ItemStack, Object>)f);
    }
    
    public static float getSaplingModifier(final ItemStack stack, final World world, final EntityPlayer player, final BlockPos pos) {
        return IndustrialGrafter$.MODULE$.getSaplingModifier(stack, world, player, pos);
    }
    
    public static boolean isBookEnchantable(final ItemStack stack1, final ItemStack stack2) {
        return IndustrialGrafter$.MODULE$.isBookEnchantable(stack1, stack2);
    }
    
    public static boolean getIsRepairable(final ItemStack stack1, final ItemStack stack2) {
        return IndustrialGrafter$.MODULE$.func_82789_a(stack1, stack2);
    }
    
    public static int getItemEnchantability() {
        return IndustrialGrafter$.MODULE$.func_77619_b();
    }
    
    public static void getSubItems(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        IndustrialGrafter$.MODULE$.func_150895_a(tab, subItems);
    }
    
    public static void addInformation(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flags) {
        IndustrialGrafter$.MODULE$.func_77624_a(stack, world, tooltip, flags);
    }
    
    public static boolean hitEntity(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase player) {
        return IndustrialGrafter$.MODULE$.func_77644_a(stack, target, player);
    }
    
    public static boolean onBlockDestroyed(final ItemStack stack, final World world, final IBlockState state, final BlockPos pos, final EntityLivingBase player) {
        return IndustrialGrafter$.MODULE$.func_179218_a(stack, world, state, pos, player);
    }
    
    public static float getDestroySpeed(final ItemStack stack, final IBlockState state) {
        return IndustrialGrafter$.MODULE$.func_150893_a(stack, state);
    }
    
    public static float saplingModifier() {
        return IndustrialGrafter$.MODULE$.saplingModifier();
    }
    
    public static int aoe() {
        return IndustrialGrafter$.MODULE$.aoe();
    }
    
    public static int maxCharge() {
        return IndustrialGrafter$.MODULE$.maxCharge();
    }
    
    public static int mjPerCharge() {
        return IndustrialGrafter$.MODULE$.mjPerCharge();
    }
    
    public static ConfigSection cfg() {
        return IndustrialGrafter$.MODULE$.cfg();
    }
    
    @SideOnly(Side.CLIENT)
    public static void registerItemModels() {
        IndustrialGrafter$.MODULE$.registerItemModels();
    }
    
    public static void net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(final String s) {
        IndustrialGrafter$.MODULE$.net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(s);
    }
    
    public static String modId() {
        return IndustrialGrafter$.MODULE$.modId();
    }
    
    public static String name() {
        return IndustrialGrafter$.MODULE$.name();
    }
    
    public static Set<String> getToolClasses(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getToolClasses(itemStack);
    }
    
    public static int getHarvestLevel(final ItemStack itemStack, final String s, final EntityPlayer entityPlayer, final IBlockState blockState) {
        return IndustrialGrafter$.MODULE$.getHarvestLevel(itemStack, s, entityPlayer, blockState);
    }
    
    public static Multimap<String, AttributeModifier> getItemAttributeModifiers(final EntityEquipmentSlot entityEquipmentSlot) {
        return (Multimap<String, AttributeModifier>)IndustrialGrafter$.MODULE$.func_111205_h(entityEquipmentSlot);
    }
    
    public static String getToolMaterialName() {
        return IndustrialGrafter$.MODULE$.func_77861_e();
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean isFull3D() {
        return IndustrialGrafter$.MODULE$.func_77662_d();
    }
    
    @SideOnly(Side.CLIENT)
    public static ItemStack getDefaultInstance() {
        return IndustrialGrafter$.MODULE$.func_190903_i();
    }
    
    public static IRarity getForgeRarity(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getForgeRarity(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void setTileEntityItemStackRenderer(final TileEntityItemStackRenderer tileEntityItemStackRenderer) {
        IndustrialGrafter$.MODULE$.setTileEntityItemStackRenderer(tileEntityItemStackRenderer);
    }
    
    @SideOnly(Side.CLIENT)
    public static TileEntityItemStackRenderer getTileEntityItemStackRenderer() {
        return IndustrialGrafter$.MODULE$.getTileEntityItemStackRenderer();
    }
    
    public static void onHorseArmorTick(final World world, final EntityLiving entityLiving, final ItemStack itemStack) {
        IndustrialGrafter$.MODULE$.onHorseArmorTick(world, entityLiving, itemStack);
    }
    
    public static String getHorseArmorTexture(final EntityLiving entityLiving, final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getHorseArmorTexture(entityLiving, itemStack);
    }
    
    public static HorseArmorType getHorseArmorType(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getHorseArmorType(itemStack);
    }
    
    public static int getItemBurnTime(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getItemBurnTime(itemStack);
    }
    
    public static boolean isShield(final ItemStack itemStack, final EntityLivingBase entityLivingBase) {
        return IndustrialGrafter$.MODULE$.isShield(itemStack, entityLivingBase);
    }
    
    public static boolean canDisableShield(final ItemStack itemStack, final ItemStack itemStack2, final EntityLivingBase entityLivingBase, final EntityLivingBase entityLivingBase2) {
        return IndustrialGrafter$.MODULE$.canDisableShield(itemStack, itemStack2, entityLivingBase, entityLivingBase2);
    }
    
    public static ImmutableMap<String, ITimeValue> getAnimationParameters(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase) {
        return (ImmutableMap<String, ITimeValue>)IndustrialGrafter$.MODULE$.getAnimationParameters(itemStack, world, entityLivingBase);
    }
    
    @Nullable
    public static String getCreatorModId(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getCreatorModId(itemStack);
    }
    
    public static boolean canContinueUsing(final ItemStack itemStack, final ItemStack itemStack2) {
        return IndustrialGrafter$.MODULE$.canContinueUsing(itemStack, itemStack2);
    }
    
    public static boolean shouldCauseBlockBreakReset(final ItemStack itemStack, final ItemStack itemStack2) {
        return IndustrialGrafter$.MODULE$.shouldCauseBlockBreakReset(itemStack, itemStack2);
    }
    
    public static boolean shouldCauseReequipAnimation(final ItemStack itemStack, final ItemStack itemStack2, final boolean b) {
        return IndustrialGrafter$.MODULE$.shouldCauseReequipAnimation(itemStack, itemStack2, b);
    }
    
    public static boolean isBeaconPayment(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.isBeaconPayment(itemStack);
    }
    
    public static boolean canApplyAtEnchantingTable(final ItemStack itemStack, final Enchantment enchantment) {
        return IndustrialGrafter$.MODULE$.canApplyAtEnchantingTable(itemStack, enchantment);
    }
    
    public static int getItemEnchantability(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getItemEnchantability(itemStack);
    }
    
    public static void setHarvestLevel(final String s, final int n) {
        IndustrialGrafter$.MODULE$.setHarvestLevel(s, n);
    }
    
    public static int getItemStackLimit(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getItemStackLimit(itemStack);
    }
    
    public static boolean canHarvestBlock(final IBlockState blockState, final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.canHarvestBlock(blockState, itemStack);
    }
    
    public static boolean canDestroyBlockInCreative(final World world, final BlockPos blockPos, final ItemStack itemStack, final EntityPlayer entityPlayer) {
        return IndustrialGrafter$.MODULE$.canDestroyBlockInCreative(world, blockPos, itemStack, entityPlayer);
    }
    
    public static boolean isDamaged(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.isDamaged(itemStack);
    }
    
    public static int getMaxDamage(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getMaxDamage(itemStack);
    }
    
    public static int getRGBDurabilityForDisplay(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getRGBDurabilityForDisplay(itemStack);
    }
    
    public static double getDurabilityForDisplay(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getDurabilityForDisplay(itemStack);
    }
    
    public static boolean showDurabilityBar(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.showDurabilityBar(itemStack);
    }
    
    public static int getMetadata(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getMetadata(itemStack);
    }
    
    public static int getDamage(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getDamage(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderHelmetOverlay(final ItemStack itemStack, final EntityPlayer entityPlayer, final ScaledResolution scaledResolution, final float n) {
        IndustrialGrafter$.MODULE$.renderHelmetOverlay(itemStack, entityPlayer, scaledResolution, n);
    }
    
    public static boolean onEntitySwing(final EntityLivingBase entityLivingBase, final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.onEntitySwing(entityLivingBase, itemStack);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static ModelBiped getArmorModel(final EntityLivingBase entityLivingBase, final ItemStack itemStack, final EntityEquipmentSlot entityEquipmentSlot, final ModelBiped modelBiped) {
        return IndustrialGrafter$.MODULE$.getArmorModel(entityLivingBase, itemStack, entityEquipmentSlot, modelBiped);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static FontRenderer getFontRenderer(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getFontRenderer(itemStack);
    }
    
    @Nullable
    public static String getArmorTexture(final ItemStack itemStack, final Entity entity, final EntityEquipmentSlot entityEquipmentSlot, final String s) {
        return IndustrialGrafter$.MODULE$.getArmorTexture(itemStack, entity, entityEquipmentSlot, s);
    }
    
    @Nullable
    public static EntityEquipmentSlot getEquipmentSlot(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getEquipmentSlot(itemStack);
    }
    
    public static boolean isValidArmor(final ItemStack itemStack, final EntityEquipmentSlot entityEquipmentSlot, final Entity entity) {
        return IndustrialGrafter$.MODULE$.isValidArmor(itemStack, entityEquipmentSlot, entity);
    }
    
    public static void onArmorTick(final World world, final EntityPlayer entityPlayer, final ItemStack itemStack) {
        IndustrialGrafter$.MODULE$.onArmorTick(world, entityPlayer, itemStack);
    }
    
    public static boolean doesSneakBypassUse(final ItemStack itemStack, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return IndustrialGrafter$.MODULE$.doesSneakBypassUse(itemStack, blockAccess, blockPos, entityPlayer);
    }
    
    public static float getSmeltingExperience(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getSmeltingExperience(itemStack);
    }
    
    public static CreativeTabs[] getCreativeTabs() {
        return IndustrialGrafter$.MODULE$.getCreativeTabs();
    }
    
    public static boolean onEntityItemUpdate(final EntityItem entityItem) {
        return IndustrialGrafter$.MODULE$.onEntityItemUpdate(entityItem);
    }
    
    @Nullable
    public static Entity createEntity(final World world, final Entity entity, final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.createEntity(world, entity, itemStack);
    }
    
    public static boolean hasCustomEntity(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.hasCustomEntity(itemStack);
    }
    
    public static int getEntityLifespan(final ItemStack itemStack, final World world) {
        return IndustrialGrafter$.MODULE$.getEntityLifespan(itemStack, world);
    }
    
    public static boolean hasContainerItem(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.hasContainerItem(itemStack);
    }
    
    public static ItemStack getContainerItem(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getContainerItem(itemStack);
    }
    
    public static boolean onLeftClickEntity(final ItemStack itemStack, final EntityPlayer entityPlayer, final Entity entity) {
        return IndustrialGrafter$.MODULE$.onLeftClickEntity(itemStack, entityPlayer, entity);
    }
    
    public static void onUsingTick(final ItemStack itemStack, final EntityLivingBase entityLivingBase, final int n) {
        IndustrialGrafter$.MODULE$.onUsingTick(itemStack, entityLivingBase, n);
    }
    
    public static boolean onBlockStartBreak(final ItemStack itemStack, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return IndustrialGrafter$.MODULE$.onBlockStartBreak(itemStack, blockPos, entityPlayer);
    }
    
    public static void readNBTShareTag(final ItemStack itemStack, final NBTTagCompound nbtTagCompound) {
        IndustrialGrafter$.MODULE$.readNBTShareTag(itemStack, nbtTagCompound);
    }
    
    @Nullable
    public static NBTTagCompound getNBTShareTag(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getNBTShareTag(itemStack);
    }
    
    public static float getXpRepairRatio(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.getXpRepairRatio(itemStack);
    }
    
    public static Item setNoRepair() {
        return IndustrialGrafter$.MODULE$.setNoRepair();
    }
    
    public static boolean isRepairable() {
        return IndustrialGrafter$.MODULE$.isRepairable();
    }
    
    public static EnumActionResult onItemUseFirst(final EntityPlayer entityPlayer, final World world, final BlockPos blockPos, final EnumFacing enumFacing, final float n, final float n2, final float n3, final EnumHand enumHand) {
        return IndustrialGrafter$.MODULE$.onItemUseFirst(entityPlayer, world, blockPos, enumFacing, n, n2, n3, enumHand);
    }
    
    public static String getHighlightTip(final ItemStack itemStack, final String s) {
        return IndustrialGrafter$.MODULE$.getHighlightTip(itemStack, s);
    }
    
    public static boolean onDroppedByPlayer(final ItemStack itemStack, final EntityPlayer entityPlayer) {
        return IndustrialGrafter$.MODULE$.onDroppedByPlayer(itemStack, entityPlayer);
    }
    
    public static Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot entityEquipmentSlot, final ItemStack itemStack) {
        return (Multimap<String, AttributeModifier>)IndustrialGrafter$.MODULE$.getAttributeModifiers(entityEquipmentSlot, itemStack);
    }
    
    public static boolean canItemEditBlocks() {
        return IndustrialGrafter$.MODULE$.func_82788_x();
    }
    
    public static Item setCreativeTab(final CreativeTabs creativeTabs) {
        return IndustrialGrafter$.MODULE$.func_77637_a(creativeTabs);
    }
    
    @Nullable
    public static CreativeTabs getCreativeTab() {
        return IndustrialGrafter$.MODULE$.func_77640_w();
    }
    
    public static boolean isEnchantable(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.func_77616_k(itemStack);
    }
    
    @Deprecated
    public static EnumRarity getRarity(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.func_77613_e(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasEffect(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.func_77636_d(itemStack);
    }
    
    public static String getItemStackDisplayName(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.func_77653_i(itemStack);
    }
    
    public static void onPlayerStoppedUsing(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase, final int n) {
        IndustrialGrafter$.MODULE$.func_77615_a(itemStack, world, entityLivingBase, n);
    }
    
    public static int getMaxItemUseDuration(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.func_77626_a(itemStack);
    }
    
    public static EnumAction getItemUseAction(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.func_77661_b(itemStack);
    }
    
    public static boolean isMap() {
        return IndustrialGrafter$.MODULE$.func_77643_m_();
    }
    
    public static void onCreated(final ItemStack itemStack, final World world, final EntityPlayer entityPlayer) {
        IndustrialGrafter$.MODULE$.func_77622_d(itemStack, world, entityPlayer);
    }
    
    public static void onUpdate(final ItemStack itemStack, final World world, final Entity entity, final int n, final boolean b) {
        IndustrialGrafter$.MODULE$.func_77663_a(itemStack, world, entity, n, b);
    }
    
    @Deprecated
    public static boolean hasContainerItem() {
        return IndustrialGrafter$.MODULE$.func_77634_r();
    }
    
    @Nullable
    public static Item getContainerItem() {
        return IndustrialGrafter$.MODULE$.func_77668_q();
    }
    
    public static boolean getShareTag() {
        return IndustrialGrafter$.MODULE$.func_77651_p();
    }
    
    public static Item setContainerItem(final Item item) {
        return IndustrialGrafter$.MODULE$.func_77642_a(item);
    }
    
    public static String getUnlocalizedName(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.func_77667_c(itemStack);
    }
    
    public static String getUnlocalizedName() {
        return IndustrialGrafter$.MODULE$.func_77658_a();
    }
    
    public static String getUnlocalizedNameInefficiently(final ItemStack itemStack) {
        return IndustrialGrafter$.MODULE$.func_77657_g(itemStack);
    }
    
    public static Item setUnlocalizedName(final String s) {
        return IndustrialGrafter$.MODULE$.func_77655_b(s);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean shouldRotateAroundWhenRendering() {
        return IndustrialGrafter$.MODULE$.func_77629_n_();
    }
    
    public static Item setFull3D() {
        return IndustrialGrafter$.MODULE$.func_77664_n();
    }
    
    public static boolean itemInteractionForEntity(final ItemStack itemStack, final EntityPlayer entityPlayer, final EntityLivingBase entityLivingBase, final EnumHand enumHand) {
        return IndustrialGrafter$.MODULE$.func_111207_a(itemStack, entityPlayer, entityLivingBase, enumHand);
    }
    
    public static boolean canHarvestBlock(final IBlockState blockState) {
        return IndustrialGrafter$.MODULE$.func_150897_b(blockState);
    }
    
    public static boolean isDamageable() {
        return IndustrialGrafter$.MODULE$.func_77645_m();
    }
    
    public static Item setMaxDamage(final int n) {
        return IndustrialGrafter$.MODULE$.func_77656_e(n);
    }
    
    @Deprecated
    public static int getMaxDamage() {
        return IndustrialGrafter$.MODULE$.func_77612_l();
    }
    
    public static Item setHasSubtypes(final boolean b) {
        return IndustrialGrafter$.MODULE$.func_77627_a(b);
    }
    
    public static boolean getHasSubtypes() {
        return IndustrialGrafter$.MODULE$.func_77614_k();
    }
    
    public static int getMetadata(final int n) {
        return IndustrialGrafter$.MODULE$.func_77647_b(n);
    }
    
    @Deprecated
    public static int getItemStackLimit() {
        return IndustrialGrafter$.MODULE$.func_77639_j();
    }
    
    public static ItemStack onItemUseFinish(final ItemStack itemStack, final World world, final EntityLivingBase entityLivingBase) {
        return IndustrialGrafter$.MODULE$.func_77654_b(itemStack, world, entityLivingBase);
    }
    
    public static ActionResult<ItemStack> onItemRightClick(final World world, final EntityPlayer entityPlayer, final EnumHand enumHand) {
        return (ActionResult<ItemStack>)IndustrialGrafter$.MODULE$.func_77659_a(world, entityPlayer, enumHand);
    }
    
    public static EnumActionResult onItemUse(final EntityPlayer entityPlayer, final World world, final BlockPos blockPos, final EnumHand enumHand, final EnumFacing enumFacing, final float n, final float n2, final float n3) {
        return IndustrialGrafter$.MODULE$.func_180614_a(entityPlayer, world, blockPos, enumHand, enumFacing, n, n2, n3);
    }
    
    public static Item setMaxStackSize(final int n) {
        return IndustrialGrafter$.MODULE$.func_77625_d(n);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasCustomProperties() {
        return IndustrialGrafter$.MODULE$.func_185040_i();
    }
    
    public static boolean updateItemStackNBT(final NBTTagCompound nbtTagCompound) {
        return IndustrialGrafter$.MODULE$.func_179215_a(nbtTagCompound);
    }
    
    @SideOnly(Side.CLIENT)
    @Nullable
    public static IItemPropertyGetter getPropertyGetter(final ResourceLocation resourceLocation) {
        return IndustrialGrafter$.MODULE$.func_185045_a(resourceLocation);
    }
    
    public static void addPropertyOverride(final ResourceLocation resourceLocation, final IItemPropertyGetter itemPropertyGetter) {
        IndustrialGrafter$.MODULE$.func_185043_a(resourceLocation, itemPropertyGetter);
    }
    
    public static Class<Item> getRegistryType() {
        return IndustrialGrafter$.MODULE$.getRegistryType();
    }
    
    @Nullable
    public static ResourceLocation getRegistryName() {
        return IndustrialGrafter$.MODULE$.getRegistryName();
    }
    
    public static IForgeRegistryEntry setRegistryName(final String s, final String s2) {
        return IndustrialGrafter$.MODULE$.setRegistryName(s, s2);
    }
    
    public static IForgeRegistryEntry setRegistryName(final ResourceLocation registryName) {
        return IndustrialGrafter$.MODULE$.setRegistryName(registryName);
    }
    
    public static IForgeRegistryEntry setRegistryName(final String registryName) {
        return IndustrialGrafter$.MODULE$.setRegistryName(registryName);
    }
}
