// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.client.ClientProxy;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.client.models.ModelPowerpack;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.inventory.EntityEquipmentSlot;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import net.minecraftforge.common.ISpecialArmor;
import net.minecraft.item.ItemArmor;

public class ItemPowerpack extends ItemArmor implements ISpecialArmor, EnergyHelper.IIEEnergyItem
{
    public ItemPowerpack() {
        super(ItemArmor.ArmorMaterial.LEATHER, 0, EntityEquipmentSlot.CHEST);
        this.func_77656_e(0);
        final String name = "powerpack";
        this.func_77655_b("immersiveengineering." + name);
        this.func_77637_a(ImmersiveEngineering.creativeTab);
        IEContent.registeredIEItems.add((Item)this);
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return "immersiveengineering:textures/models/powerpack.png";
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped _default) {
        return ModelPowerpack.getModel();
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        final String stored = this.getEnergyStored(stack) + "/" + this.getMaxEnergyStored(stack);
        list.add(I18n.func_135052_a("desc.immersiveengineering.info.energyStored", new Object[] { stored }));
    }
    
    @SideOnly(Side.CLIENT)
    public FontRenderer getFontRenderer(final ItemStack stack) {
        return ClientProxy.itemFont;
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack itemStack) {
        int energy = this.getEnergyStored(itemStack);
        if (energy > 0) {
            final int pre = energy;
            for (final EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
                if (EnergyHelper.isFluxItem(player.func_184582_a(slot)) && !(player.func_184582_a(slot).func_77973_b() instanceof ItemPowerpack)) {
                    energy -= EnergyHelper.insertFlux(player.func_184582_a(slot), Math.min(energy, 256), false);
                }
            }
            if (pre != energy) {
                EnergyHelper.extractFlux(itemStack, pre - energy, false);
            }
        }
    }
    
    public Multimap<String, AttributeModifier> func_111205_h(final EntityEquipmentSlot equipmentSlot) {
        return (Multimap<String, AttributeModifier>)HashMultimap.create();
    }
    
    public ISpecialArmor.ArmorProperties getProperties(final EntityLivingBase player, final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        return new ISpecialArmor.ArmorProperties(0, 0.0, 0);
    }
    
    public int getArmorDisplay(final EntityPlayer player, final ItemStack armor, final int slot) {
        return 0;
    }
    
    public void damageArmor(final EntityLivingBase entity, final ItemStack stack, final DamageSource source, final int damage, final int slot) {
    }
    
    public int getMaxEnergyStored(final ItemStack container) {
        return 100000;
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        if (!stack.func_190926_b()) {
            return (ICapabilityProvider)new ICapabilityProvider() {
                final EnergyHelper.ItemEnergyStorage energyStorage = new EnergyHelper.ItemEnergyStorage(stack);
                
                public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
                    return capability == CapabilityEnergy.ENERGY;
                }
                
                @Nullable
                public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
                    return (T)((capability == CapabilityEnergy.ENERGY) ? this.energyStorage : null);
                }
            };
        }
        return super.initCapabilities(stack, nbt);
    }
}
