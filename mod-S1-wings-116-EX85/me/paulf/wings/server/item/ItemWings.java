// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.item;

import net.minecraft.util.math.Vec3d;
import me.paulf.wings.server.apparatus.FlightApparatuses;
import me.paulf.wings.server.flight.Flight;
import me.paulf.wings.server.apparatus.FlightApparatus;
import me.paulf.wings.server.apparatus.SimpleFlightApparatus;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import me.paulf.wings.server.sound.WingsSounds;
import me.paulf.wings.util.HandlerSlot;
import net.minecraft.entity.EntityLivingBase;
import me.paulf.wings.WingsMod;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import me.paulf.wings.util.CapabilityProviders;
import java.util.function.Consumer;
import net.minecraft.enchantment.EnumEnchantmentType;
import com.google.common.collect.ImmutableSet;
import net.minecraft.item.Item;

public final class ItemWings extends Item
{
    private final ImmutableSet<EnumEnchantmentType> allowedEnchantmentTypes;
    private final Consumer<CapabilityProviders.CompositeBuilder> capabilities;
    private WingSettings settings;
    public static final int a = 2;
    
    private ItemWings(final ImmutableSet<EnumEnchantmentType> allowedEnchantmentTypes, final Consumer<CapabilityProviders.CompositeBuilder> capabilities, final WingSettings settings) {
        this.allowedEnchantmentTypes = allowedEnchantmentTypes;
        this.capabilities = capabilities;
        this.settings = settings;
    }
    
    public void setSettings(final WingSettings settings) {
        this.settings = settings;
        this.func_77656_e(settings.getItemDurability());
    }
    
    public EntityEquipmentSlot getEquipmentSlot(final ItemStack stack) {
        return EntityEquipmentSlot.CHEST;
    }
    
    public int func_77619_b() {
        return 1;
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return this.allowedEnchantmentTypes.contains((Object)enchantment.field_77351_y);
    }
    
    public boolean func_82789_a(final ItemStack stack, final ItemStack ingredient) {
        return WingsDict.test(ingredient, "dustFairy");
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (world.field_72995_K) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        for (final HandlerSlot slot : WingsMod.instance().getWingsAccessor().enumerate((EntityLivingBase)player)) {
            final ItemStack split = stack.func_77979_a(1);
            final ItemStack remaining = slot.insert(split);
            stack.func_190917_f(remaining.func_190916_E());
            if (remaining.func_190916_E() < split.func_190916_E()) {
                player.func_184185_a(WingsSounds.ITEM_ARMOR_EQUIP_WINGS, 1.0f, 1.0f);
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
    }
    
    public static ItemWings create(final Consumer<CapabilityProviders.CompositeBuilder> capabilities, final WingSettings attributes) {
        final ItemWings wings = new ItemWings((ImmutableSet<EnumEnchantmentType>)ImmutableSet.of((Object)EnumEnchantmentType.ALL, (Object)EnumEnchantmentType.BREAKABLE, (Object)EnumEnchantmentType.WEARABLE), capabilities, attributes);
        wings.func_77625_d(1);
        wings.func_77656_e(attributes.getItemDurability());
        return wings;
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound tag) {
        final CapabilityProviders.CompositeBuilder builder = CapabilityProviders.builder().add(FlightApparatuses.providerBuilder(SimpleFlightApparatus.builder().withFlight((player, wings, direction) -> {
            final int distance = Math.round((float)direction.func_72433_c() * 100.0f);
            if (distance > 0) {
                player.func_71020_j(distance * this.settings.getFlyingExertion());
            }
            return;
        }).withLanding((player, wings, direction) -> player.func_71020_j(this.settings.getLandingExertion())).withUsability((player, wings) -> (!wings.func_77984_f() || wings.func_77952_i() < wings.func_77958_k() - 1) && player.func_71024_bL().func_75116_a() >= this.settings.getRequiredFlightSatiation()).withLandability((player, wings) -> player.func_71024_bL().func_75116_a() >= this.settings.getRequiredLandSatiation()).withVitality(flight -> new FlightApparatus.FlightState() {
            private static final int DAMAGE_RATE = 20;
            private int flightTime;
            final /* synthetic */ Flight val$flight;
            
            @Override
            public void onUpdate(final EntityPlayer player, final ItemStack stack) {
                if (this.val$flight.isFlying()) {
                    if (this.flightTime++ % 20 == 19) {
                        stack.func_77972_a(1, (EntityLivingBase)player);
                    }
                }
                else {
                    this.flightTime = 0;
                }
            }
        }).build()).build());
        this.capabilities.accept(builder);
        return builder.build();
    }
}
