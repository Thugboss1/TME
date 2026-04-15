// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.advsolar.items;

import com.chocohead.advsolar.tiles.TileEntityUltimateHybridSolar;
import com.chocohead.advsolar.tiles.TileEntityHybridSolar;
import com.chocohead.advsolar.tiles.TileEntityAdvancedSolar;
import java.util.Locale;
import net.minecraft.util.DamageSource;
import net.minecraft.item.EnumRarity;
import java.util.List;
import ic2.core.item.ElectricItemManager;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import ic2.api.item.HudMode;
import java.util.Iterator;
import ic2.core.util.StackUtil;
import net.minecraft.entity.EntityLivingBase;
import ic2.api.item.ElectricItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.google.common.base.CaseFormat;
import ic2.core.ref.ItemName;
import ic2.core.init.Localization;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import ic2.core.IC2;
import net.minecraft.item.Item;
import ic2.core.init.BlocksItems;
import net.minecraft.util.ResourceLocation;
import net.minecraft.inventory.EntityEquipmentSlot;
import com.chocohead.advsolar.tiles.TileEntitySolarPanel;
import ic2.api.item.IItemHudProvider;
import net.minecraftforge.common.ISpecialArmor;
import ic2.api.item.IMetalArmor;
import ic2.api.item.IElectricItem;
import ic2.core.ref.IItemModelProvider;
import net.minecraft.item.ItemArmor;

public class ItemArmourSolarHelmet extends ItemArmor implements IItemModelProvider, IElectricItem, IMetalArmor, ISpecialArmor, IItemHudProvider
{
    protected static final int DEFAULT_COLOUR = -1;
    protected final SolarHelmetTypes type;
    public static boolean chargeWholeInventory;
    protected TileEntitySolarPanel.GenerationState state;
    protected int ticker;
    
    public ItemArmourSolarHelmet(final SolarHelmetTypes type) {
        super(ItemArmor.ArmorMaterial.DIAMOND, -1, EntityEquipmentSlot.HEAD);
        ((ItemArmourSolarHelmet)BlocksItems.registerItem((Item)this, new ResourceLocation("advanced_solar_panels", type.getName()))).func_77655_b(type.getLocalisedName());
        this.func_77637_a((CreativeTabs)IC2.tabIC2);
        this.func_77656_e(27);
        this.type = type;
    }
    
    public String func_77658_a() {
        return "advanced_solar_panels." + super.func_77658_a().substring(5);
    }
    
    public String func_77667_c(final ItemStack stack) {
        return this.func_77658_a();
    }
    
    public String func_77653_i(final ItemStack stack) {
        return Localization.translate(this.func_77667_c(stack));
    }
    
    public int getMetadata(final ItemStack stack) {
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final ItemName name) {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("advanced_solar_panels:" + CaseFormat.LOWER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, this.type.getName()), (String)null));
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return "advanced_solar_panels:textures/armour/" + this.type.getName() + ((type != null) ? "Overlay" : "") + ".png";
    }
    
    public boolean canBeDyed() {
        return this.type != SolarHelmetTypes.ADVANCED;
    }
    
    public void func_82813_b(final ItemStack stack, final int colour) {
        this.getDisplayNbt(stack, true).func_74768_a("colour", colour);
    }
    
    public boolean func_82816_b_(final ItemStack stack) {
        return this.func_82814_b(stack) != -1;
    }
    
    public int func_82814_b(final ItemStack stack) {
        final NBTTagCompound nbt = this.getDisplayNbt(stack, false);
        if (nbt == null || !nbt.func_150297_b("colour", 3)) {
            return -1;
        }
        return nbt.func_74762_e("colour");
    }
    
    public void func_82815_c(final ItemStack stack) {
        final NBTTagCompound nbt = this.getDisplayNbt(stack, false);
        if (nbt == null || !nbt.func_150297_b("colour", 3)) {
            return;
        }
        nbt.func_82580_o("colour");
        if (nbt.func_82582_d()) {
            stack.func_77978_p().func_82580_o("display");
        }
    }
    
    protected NBTTagCompound getDisplayNbt(final ItemStack stack, final boolean create) {
        NBTTagCompound nbt = stack.func_77978_p();
        if (nbt == null) {
            if (!create) {
                return null;
            }
            nbt = new NBTTagCompound();
            stack.func_77982_d(nbt);
        }
        NBTTagCompound out;
        if (!nbt.func_150297_b("display", 10)) {
            if (!create) {
                return null;
            }
            out = new NBTTagCompound();
            nbt.func_74782_a("display", (NBTBase)out);
        }
        else {
            out = nbt.func_74775_l("display");
        }
        return out;
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        if (this.HUDstuff(world.field_72995_K, player, stack)) {
            return;
        }
        if (this.ticker++ % this.tickRate() == 0) {
            this.checkTheSky(world, player.func_180425_c());
        }
        if (this.type != SolarHelmetTypes.ADVANCED) {
            final int airLevel = player.func_70086_ai();
            if (ElectricItem.manager.canUse(stack, 1000.0) && airLevel < 100) {
                player.func_70050_g(airLevel + 200);
                ElectricItem.manager.use(stack, 1000.0, (EntityLivingBase)player);
            }
        }
        int output = 0;
        switch (this.state) {
            case DAY: {
                output = this.type.dayEU;
                break;
            }
            case NIGHT: {
                output = this.type.nightEU;
                break;
            }
            default: {
                return;
            }
        }
        for (final ItemStack playerStack : player.field_71071_by.field_70460_b.subList(0, player.field_71071_by.field_70460_b.size() - 1)) {
            if (!StackUtil.isEmpty(playerStack) && playerStack.func_77973_b() instanceof IElectricItem) {
                output -= (int)ElectricItem.manager.charge(playerStack, (double)output, this.type.tier, false, false);
                if (output <= 0) {
                    return;
                }
                continue;
            }
        }
        if (ItemArmourSolarHelmet.chargeWholeInventory) {
            for (final ItemStack playerStack : player.field_71071_by.field_184439_c) {
                if (!StackUtil.isEmpty(playerStack) && playerStack.func_77973_b() instanceof IElectricItem) {
                    output -= (int)ElectricItem.manager.charge(playerStack, (double)output, this.type.tier, false, false);
                    if (output <= 0) {
                        return;
                    }
                    continue;
                }
            }
            for (final ItemStack playerStack : player.field_71071_by.field_70462_a) {
                if (!StackUtil.isEmpty(playerStack) && playerStack.func_77973_b() instanceof IElectricItem) {
                    output -= (int)ElectricItem.manager.charge(playerStack, (double)output, this.type.tier, false, false);
                    if (output <= 0) {
                        return;
                    }
                    continue;
                }
            }
        }
        ElectricItem.manager.charge(stack, (double)output, Integer.MAX_VALUE, true, false);
    }
    
    protected boolean HUDstuff(final boolean isRemote, final EntityPlayer player, final ItemStack stack) {
        final NBTTagCompound nbt = StackUtil.getOrCreateNbtData(stack);
        byte toggleTimer = nbt.func_74771_c("toggleTimer");
        if (IC2.keyboard.isAltKeyDown(player) && IC2.keyboard.isHudModeKeyDown(player) && toggleTimer == 0) {
            byte hubmode = nbt.func_74771_c("hudMode");
            toggleTimer = 10;
            if (hubmode == HudMode.getMaxMode()) {
                hubmode = 0;
            }
            else {
                ++hubmode;
            }
            if (!isRemote) {
                nbt.func_74774_a("hudMode", hubmode);
                IC2.platform.messagePlayer(player, Localization.translate(HudMode.getFromID((int)hubmode).getTranslationKey()), new Object[0]);
            }
        }
        if (!isRemote && toggleTimer > 0) {
            final NBTTagCompound nbtTagCompound = nbt;
            final String s = "toggleTimer";
            --toggleTimer;
            nbtTagCompound.func_74774_a(s, toggleTimer);
        }
        return isRemote;
    }
    
    protected int tickRate() {
        return 128;
    }
    
    public void checkTheSky(final World world, final BlockPos pos) {
        if (!world.field_73011_w.func_177495_o() && world.func_175710_j(pos)) {
            if (world.func_72935_r() && ((!world.func_180494_b(pos).func_76738_d() && world.func_180494_b(pos).func_76727_i() <= 0.0f) || (!world.func_72896_J() && !world.func_72911_I()))) {
                this.state = TileEntitySolarPanel.GenerationState.DAY;
            }
            else {
                this.state = TileEntitySolarPanel.GenerationState.NIGHT;
            }
        }
        else {
            this.state = TileEntitySolarPanel.GenerationState.NONE;
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            ElectricItemManager.addChargeVariants((Item)this, (List)items);
        }
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return this.type.rarity;
    }
    
    public boolean isMetalArmor(final ItemStack stack, final EntityPlayer player) {
        return true;
    }
    
    public int func_77619_b() {
        return 0;
    }
    
    public boolean func_82789_a(final ItemStack toRepair, final ItemStack repair) {
        return false;
    }
    
    public ISpecialArmor.ArmorProperties getProperties(final EntityLivingBase player, final ItemStack armour, final DamageSource source, final double damage, final int slot) {
        if (source.func_76363_c()) {
            return new ISpecialArmor.ArmorProperties(0, 0.0, 0);
        }
        return new ISpecialArmor.ArmorProperties(0, 0.15 * this.type.damageAbsorptionRatio, (int)(25.0 * ElectricItem.manager.getCharge(armour) / this.type.energyPerDamage));
    }
    
    public int getArmorDisplay(final EntityPlayer player, final ItemStack armour, final int slot) {
        if (ElectricItem.manager.getCharge(armour) >= this.type.energyPerDamage) {
            return (int)Math.round(3.0 * this.type.damageAbsorptionRatio);
        }
        return 0;
    }
    
    public void damageArmor(final EntityLivingBase entity, final ItemStack stack, final DamageSource source, final int damage, final int slot) {
        ElectricItem.manager.discharge(stack, (double)(damage * this.type.energyPerDamage), Integer.MAX_VALUE, true, false, false);
    }
    
    public boolean canProvideEnergy(final ItemStack stack) {
        return false;
    }
    
    public int getTier(final ItemStack stack) {
        return this.type.tier;
    }
    
    public double getMaxCharge(final ItemStack stack) {
        return this.type.maxCharge;
    }
    
    public double getTransferLimit(final ItemStack stack) {
        return this.type.transferLimit;
    }
    
    public boolean doesProvideHUD(final ItemStack stack) {
        return ElectricItem.manager.getCharge(stack) > 0.0;
    }
    
    public HudMode getHudMode(final ItemStack stack) {
        return HudMode.getFromID((int)StackUtil.getOrCreateNbtData(stack).func_74771_c("hudMode"));
    }
    
    static {
        ItemArmourSolarHelmet.chargeWholeInventory = false;
    }
    
    public enum SolarHelmetTypes
    {
        ADVANCED(EnumRarity.UNCOMMON, TileEntityAdvancedSolar.settings.dayPower, TileEntityAdvancedSolar.settings.nightPower, 3, 1000000.0, 3000.0, 800, 0.9), 
        HYBRID(EnumRarity.RARE, TileEntityHybridSolar.settings.dayPower, TileEntityHybridSolar.settings.nightPower, 4, 1.0E7, 10000.0, 2000, 1.0), 
        ULTIMATE(EnumRarity.EPIC, TileEntityUltimateHybridSolar.settings.dayPower, TileEntityUltimateHybridSolar.settings.nightPower, 4, 1.0E7, 10000.0, 2000, 1.0);
        
        public final double maxCharge;
        public final double transferLimit;
        public final double damageAbsorptionRatio;
        public final int dayEU;
        public final int nightEU;
        public final int tier;
        public final int energyPerDamage;
        public final EnumRarity rarity;
        private final String name;
        
        private SolarHelmetTypes(final EnumRarity rarity, final int dayEU, final int nightEU, final int tier, final double maxCharge, final double transferLimit, final int energyPerDamage, final double damageAbsorptionRatio) {
            this.name = this.name().toLowerCase(Locale.ENGLISH);
            this.rarity = rarity;
            this.dayEU = dayEU;
            this.nightEU = nightEU;
            this.tier = tier;
            this.maxCharge = maxCharge;
            this.transferLimit = transferLimit;
            this.energyPerDamage = energyPerDamage;
            this.damageAbsorptionRatio = damageAbsorptionRatio;
            assert damageAbsorptionRatio > 0.0;
        }
        
        public String getName() {
            return this.name + "SolarHelmet";
        }
        
        protected String getLocalisedName() {
            return "solar_helmets." + this.name;
        }
    }
}
