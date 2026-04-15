// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.armour;

import net.minecraftforge.fml.relauncher.ReflectionHelper;
import java.util.HashMap;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nullable;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.function.Consumer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.ItemMeshDefinition;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import WayofTime.bloodmagic.network.PlayerFallDistancePacketProcessor;
import WayofTime.bloodmagic.network.BloodMagicPacketHandler;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeElytra;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.MathHelper;
import WayofTime.bloodmagic.util.helper.TextHelper;
import WayofTime.bloodmagic.livingArmour.StatTracker;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import WayofTime.bloodmagic.core.data.SoulNetwork;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerRepairing;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import java.util.Iterator;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.item.types.ComponentTypes;
import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.network.datasync.DataParameter;
import java.lang.reflect.Field;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import java.util.UUID;
import java.util.Map;
import WayofTime.bloodmagic.client.IMeshProvider;
import net.minecraftforge.common.ISpecialArmor;
import net.minecraft.item.ItemArmor;

public class ItemLivingArmour extends ItemArmor implements ISpecialArmor, IMeshProvider
{
    public static final boolean useSpecialArmourCalculation = true;
    public static String[] names;
    public static Map<UUID, LivingArmour> armourMap;
    private static Field _FLAGS;
    private static DataParameter<Byte> FLAGS;
    
    public ItemLivingArmour(final EntityEquipmentSlot armorType) {
        super(ItemArmor.ArmorMaterial.IRON, 0, armorType);
        this.func_77655_b("bloodmagic.livingArmour.");
        this.func_77656_e((int)(this.func_77612_l() * 1.5));
        this.func_77637_a(BloodMagic.TAB_BM);
    }
    
    public void func_77622_d(final ItemStack stack, final World world, final EntityPlayer player) {
        if (stack != null && !world.field_72995_K && stack.func_77973_b() == RegistrarBloodMagicItems.LIVING_ARMOUR_CHEST) {
            Utils.setUUID(stack);
        }
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        if (this == RegistrarBloodMagicItems.LIVING_ARMOUR_CHEST || this == RegistrarBloodMagicItems.LIVING_ARMOUR_HELMET || this == RegistrarBloodMagicItems.LIVING_ARMOUR_BOOTS) {
            return "bloodmagic:models/armor/livingArmour_layer_1.png";
        }
        if (this == RegistrarBloodMagicItems.LIVING_ARMOUR_LEGGINGS) {
            return "bloodmagic:models/armor/livingArmour_layer_2.png";
        }
        return null;
    }
    
    public boolean func_82789_a(final ItemStack toRepair, final ItemStack repair) {
        return ItemStack.func_179545_c(repair, ComponentTypes.REAGENT_BINDING.getStack());
    }
    
    public ISpecialArmor.ArmorProperties getProperties(final EntityLivingBase player, final ItemStack stack, final DamageSource source, final double damage, final int slot) {
        double armourReduction = 0.0;
        double damageAmount = 0.25;
        if (this == RegistrarBloodMagicItems.LIVING_ARMOUR_BOOTS || this == RegistrarBloodMagicItems.LIVING_ARMOUR_HELMET) {
            damageAmount = 0.09;
        }
        else if (this == RegistrarBloodMagicItems.LIVING_ARMOUR_LEGGINGS) {
            damageAmount = 0.18;
        }
        else if (this == RegistrarBloodMagicItems.LIVING_ARMOUR_CHEST) {
            damageAmount = 0.64;
        }
        final double armourPenetrationReduction = 0.0;
        final int maxAbsorption = 100000;
        if (source.equals(DamageSource.field_76369_e)) {
            return new ISpecialArmor.ArmorProperties(-1, 0.0, 0);
        }
        if (source.equals(DamageSource.field_76380_i)) {
            return new ISpecialArmor.ArmorProperties(-1, 0.0, 0);
        }
        if (this == RegistrarBloodMagicItems.LIVING_ARMOUR_CHEST) {
            armourReduction = 0.375;
            final ItemStack helmet = player.func_184582_a(EntityEquipmentSlot.HEAD);
            final ItemStack leggings = player.func_184582_a(EntityEquipmentSlot.LEGS);
            final ItemStack boots = player.func_184582_a(EntityEquipmentSlot.FEET);
            if (helmet.func_190926_b() || leggings.func_190926_b() || boots.func_190926_b()) {
                damageAmount *= armourReduction;
                return new ISpecialArmor.ArmorProperties(-1, damageAmount, maxAbsorption);
            }
            if (helmet.func_77973_b() instanceof ItemLivingArmour && leggings.func_77973_b() instanceof ItemLivingArmour && boots.func_77973_b() instanceof ItemLivingArmour) {
                double remainder = 1.0;
                if (hasLivingArmour(stack)) {
                    final LivingArmour armour = getLivingArmour(stack);
                    if (armour != null && this.isEnabled(stack)) {
                        for (final Map.Entry<String, LivingArmourUpgrade> entry : armour.upgradeMap.entrySet()) {
                            final LivingArmourUpgrade upgrade = entry.getValue();
                            remainder *= 1.0 - upgrade.getArmourProtection(player, source);
                        }
                    }
                }
                armourReduction += (1.0 - remainder) * (1.0 - armourReduction);
                damageAmount *= armourReduction;
                return new ISpecialArmor.ArmorProperties(-1, source.func_76363_c() ? (1.0 - remainder) : damageAmount, maxAbsorption);
            }
            return new ISpecialArmor.ArmorProperties(-1, 0.0, 0);
        }
        else {
            if (source.func_76363_c()) {
                return new ISpecialArmor.ArmorProperties(-1, damageAmount * armourPenetrationReduction, maxAbsorption);
            }
            return new ISpecialArmor.ArmorProperties(-1, damageAmount, maxAbsorption);
        }
    }
    
    public int getArmorDisplay(final EntityPlayer player, final ItemStack armor, final int slot) {
        if (armor.func_77973_b() == RegistrarBloodMagicItems.LIVING_ARMOUR_HELMET) {
            return 3;
        }
        if (armor.func_77973_b() == RegistrarBloodMagicItems.LIVING_ARMOUR_CHEST) {
            return 8;
        }
        if (armor.func_77973_b() == RegistrarBloodMagicItems.LIVING_ARMOUR_LEGGINGS) {
            return 6;
        }
        if (armor.func_77973_b() == RegistrarBloodMagicItems.LIVING_ARMOUR_BOOTS) {
            return 3;
        }
        return 5;
    }
    
    public void damageArmor(final EntityLivingBase entity, final ItemStack stack, final DamageSource source, final int damage, final int slot) {
        if (this == RegistrarBloodMagicItems.LIVING_ARMOUR_CHEST) {
            final int preDamage = stack.func_77952_i();
            if (source.func_76363_c()) {
                return;
            }
            if (damage > this.getMaxDamage(stack) - this.getDamage(stack)) {
                if (entity.func_130014_f_().field_72995_K && entity instanceof EntityPlayer) {
                    final EntityPlayer player = (EntityPlayer)entity;
                    final SoulNetwork network = NetworkHelper.getSoulNetwork(player);
                    network.syphonAndDamage(player, SoulTicket.item(stack, entity.func_130014_f_(), (Entity)entity, damage * 100));
                }
                return;
            }
            stack.func_77972_a(damage, entity);
            final int receivedDamage = stack.func_77952_i() - preDamage;
            if (entity instanceof EntityPlayer) {
                final EntityPlayer player2 = (EntityPlayer)entity;
                if (LivingArmour.hasFullSet(player2)) {
                    final LivingArmour armour = getLivingArmour(stack);
                    if (armour != null) {
                        StatTrackerRepairing.incrementCounter(armour, receivedDamage);
                    }
                }
            }
        }
        else {
            stack.func_77972_a(damage, entity);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (!stack.func_77942_o()) {
            return;
        }
        if (this == RegistrarBloodMagicItems.LIVING_ARMOUR_CHEST) {
            final LivingArmour armour = getLivingArmourFromStack(stack);
            for (final Map.Entry<String, LivingArmourUpgrade> entry : armour.upgradeMap.entrySet()) {
                final LivingArmourUpgrade upgrade = entry.getValue();
                if (upgrade != null) {
                    if (Keyboard.isKeyDown(42) && Keyboard.isKeyDown(50)) {
                        StatTracker tracker = null;
                        for (final StatTracker searchTracker : armour.trackerMap.values()) {
                            if (searchTracker != null && searchTracker.providesUpgrade(upgrade.getUniqueIdentifier())) {
                                tracker = searchTracker;
                                break;
                            }
                        }
                        if (tracker == null) {
                            continue;
                        }
                        final double progress = tracker.getProgress(armour, upgrade.getUpgradeLevel());
                        tooltip.add(TextHelper.localize("tooltip.bloodmagic.livingArmour.upgrade.progress", TextHelper.localize(upgrade.getTranslationKey(), new Object[0]), MathHelper.func_76125_a((int)(progress * 100.0), 0, 100)));
                    }
                    else {
                        tooltip.add(TextHelper.localize("tooltip.bloodmagic.livingArmour.upgrade.level", TextHelper.localize(upgrade.getTranslationKey(), new Object[0]), upgrade.getUpgradeLevel() + 1));
                    }
                }
            }
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.livingArmour.upgrade.points", armour.totalUpgradePoints, armour.maxUpgradePoints));
            if (!Keyboard.isKeyDown(42) || !Keyboard.isKeyDown(50)) {
                tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.livingArmour.extraExtraInfo", new Object[0]));
            }
        }
        super.func_77624_a(stack, world, (List)tooltip, flag);
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        super.onArmorTick(world, player, stack);
        if (world.field_72995_K && this == RegistrarBloodMagicItems.LIVING_ARMOUR_CHEST && player instanceof EntityPlayerSP) {
            final EntityPlayerSP spPlayer = (EntityPlayerSP)player;
            if (ItemLivingArmour.FLAGS == null) {
                try {
                    ItemLivingArmour.FLAGS = (DataParameter<Byte>)ItemLivingArmour._FLAGS.get(null);
                }
                catch (final IllegalArgumentException | IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
            if (ItemLivingArmour.FLAGS != null && LivingArmour.hasFullSet(player)) {
                final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
                final LivingArmourUpgrade upgrade = getUpgradeFromNBT("bloodmagic.upgrade.elytra", chestStack);
                if (upgrade instanceof LivingArmourUpgradeElytra) {
                    if (spPlayer.field_71158_b.field_78901_c && !spPlayer.field_70122_E && spPlayer.field_70181_x < 0.0 && !spPlayer.field_71075_bZ.field_75100_b) {
                        if (spPlayer.field_70181_x > -0.5) {
                            BloodMagicPacketHandler.INSTANCE.sendToServer((IMessage)new PlayerFallDistancePacketProcessor(1.0f));
                        }
                        if (!spPlayer.func_184613_cA()) {
                            final byte b0 = (byte)player.func_184212_Q().func_187225_a((DataParameter)ItemLivingArmour.FLAGS);
                            player.func_184212_Q().func_187227_b((DataParameter)ItemLivingArmour.FLAGS, (Object)(byte)(b0 | 0x80));
                        }
                    }
                    else if (spPlayer.func_184613_cA() && !spPlayer.field_71158_b.field_78901_c && !spPlayer.field_70122_E) {
                        final byte b0 = (byte)player.func_184212_Q().func_187225_a((DataParameter)ItemLivingArmour.FLAGS);
                        player.func_184212_Q().func_187227_b((DataParameter)ItemLivingArmour.FLAGS, (Object)(byte)(b0 & 0xFFFFFF7F));
                    }
                }
            }
        }
        if (this == RegistrarBloodMagicItems.LIVING_ARMOUR_CHEST) {
            if (!hasLivingArmour(stack)) {
                setLivingArmour(stack, getLivingArmourFromStack(stack));
            }
            final LivingArmour armour = getLivingArmour(stack);
            if (LivingArmour.hasFullSet(player)) {
                this.setIsEnabled(stack, true);
                armour.onTick(world, player);
            }
            this.setLivingArmour(stack, armour, false);
        }
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        if (this == RegistrarBloodMagicItems.LIVING_ARMOUR_CHEST && this.isEnabled(stack) && slot == EntityEquipmentSlot.CHEST) {
            final LivingArmour armour = getLivingArmourFromStack(stack);
            return armour.getAttributeModifiers();
        }
        return (Multimap<String, AttributeModifier>)HashMultimap.create();
    }
    
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + ItemLivingArmour.names[3 - this.field_77881_a.func_188454_b()];
    }
    
    @SideOnly(Side.CLIENT)
    public ItemMeshDefinition getMeshDefinition() {
        return stack -> {
            if (stack.func_77973_b() == RegistrarBloodMagicItems.LIVING_ARMOUR_HELMET) {
                return new ModelResourceLocation(this.getCustomLocation(), "armour=head");
            }
            if (stack.func_77973_b() == RegistrarBloodMagicItems.LIVING_ARMOUR_CHEST) {
                return new ModelResourceLocation(this.getCustomLocation(), "armour=body");
            }
            if (stack.func_77973_b() == RegistrarBloodMagicItems.LIVING_ARMOUR_LEGGINGS) {
                return new ModelResourceLocation(this.getCustomLocation(), "armour=leg");
            }
            return new ModelResourceLocation(this.getCustomLocation(), "armour=feet");
        };
    }
    
    public ResourceLocation getCustomLocation() {
        return new ResourceLocation("bloodmagic", "living_armour");
    }
    
    public void gatherVariants(final Consumer<String> variants) {
        variants.accept("armour=head");
        variants.accept("armour=body");
        variants.accept("armour=leg");
        variants.accept("armour=feet");
    }
    
    public void setLivingArmour(final ItemStack stack, final LivingArmour armour, final boolean forceWrite) {
        NBTTagCompound livingTag = new NBTTagCompound();
        if (!forceWrite) {
            livingTag = getArmourTag(stack);
            armour.writeDirtyToNBT(livingTag);
        }
        else {
            armour.writeToNBT(livingTag);
        }
        this.setArmourTag(stack, livingTag);
    }
    
    public void setArmourTag(final ItemStack stack, final NBTTagCompound livingTag) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74782_a("livingArmour", (NBTBase)livingTag);
    }
    
    public void setIsEnabled(final ItemStack stack, final boolean bool) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74757_a("enabled", bool);
    }
    
    public boolean isEnabled(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74767_n("enabled");
    }
    
    public void setIsElytra(final ItemStack stack, final boolean bool) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74757_a("elytra", bool);
    }
    
    public boolean isElytra(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74767_n("elytra");
    }
    
    @Nullable
    public static LivingArmour getLivingArmourFromStack(final ItemStack stack) {
        final NBTTagCompound livingTag = getArmourTag(stack);
        final LivingArmour livingArmour = new LivingArmour();
        livingArmour.readFromNBT(livingTag);
        return livingArmour;
    }
    
    public static NBTTagCompound getArmourTag(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74775_l("livingArmour");
    }
    
    public static LivingArmourUpgrade getUpgrade(final String uniqueIdentifier, final ItemStack stack) {
        if (!hasLivingArmour(stack)) {
            setLivingArmour(stack, getLivingArmourFromStack(stack));
        }
        final LivingArmour armour = getLivingArmour(stack);
        for (final Map.Entry<String, LivingArmourUpgrade> entry : armour.upgradeMap.entrySet()) {
            if (entry.getKey().equals(uniqueIdentifier)) {
                return entry.getValue();
            }
        }
        return null;
    }
    
    public static LivingArmourUpgrade getUpgradeFromNBT(final String uniqueIdentifier, final ItemStack stack) {
        final LivingArmour armour = getLivingArmourFromStack(stack);
        for (final Map.Entry<String, LivingArmourUpgrade> entry : armour.upgradeMap.entrySet()) {
            if (entry.getKey().equals(uniqueIdentifier)) {
                return entry.getValue();
            }
        }
        return null;
    }
    
    public static boolean hasLivingArmour(final ItemStack stack) {
        final UUID uuid = Utils.getUUID(stack);
        return uuid != null && ItemLivingArmour.armourMap.containsKey(uuid);
    }
    
    @Nullable
    public static LivingArmour getLivingArmour(final ItemStack stack) {
        final UUID uuid = Utils.getUUID(stack);
        return ItemLivingArmour.armourMap.get(uuid);
    }
    
    public static void setLivingArmour(final ItemStack stack, final LivingArmour armour) {
        if (!Utils.hasUUID(stack)) {
            Utils.setUUID(stack);
        }
        final UUID uuid = Utils.getUUID(stack);
        ItemLivingArmour.armourMap.put(uuid, armour);
    }
    
    public static boolean hasUpgrade(final String id, final ItemStack stack) {
        if (!hasLivingArmour(stack)) {
            setLivingArmour(stack, getLivingArmourFromStack(stack));
        }
        final LivingArmour armour = getLivingArmour(stack);
        return armour.upgradeMap.containsKey(id);
    }
    
    static {
        ItemLivingArmour.names = new String[] { "helmet", "chest", "legs", "boots" };
        ItemLivingArmour.armourMap = new HashMap<UUID, LivingArmour>();
        ItemLivingArmour._FLAGS = ReflectionHelper.findField((Class)Entity.class, "FLAGS", "field_184240_ax");
        ItemLivingArmour.FLAGS = null;
    }
}
