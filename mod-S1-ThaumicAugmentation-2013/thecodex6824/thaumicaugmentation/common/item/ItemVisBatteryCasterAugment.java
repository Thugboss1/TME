// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import thecodex6824.thaumicaugmentation.api.augment.Augment;
import net.minecraft.nbt.NBTBase;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import thaumcraft.api.aura.AuraHelper;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;
import thecodex6824.thaumicaugmentation.common.capability.provider.SimpleCapabilityProvider;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import thecodex6824.thaumicaugmentation.common.capability.AugmentCasterVisBattery;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemVisBatteryCasterAugment extends ItemTABase
{
    protected static final float MAX_VIS = 40.0f;
    
    public ItemVisBatteryCasterAugment() {
        super(new String[0]);
        this.func_77625_d(1);
    }
    
    public IRarity getForgeRarity(final ItemStack stack) {
        return TAMaterials.RARITY_ARCANE;
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        final SimpleCapabilityProvider<IAugment> storage = new SimpleCapabilityProvider<IAugment>(new AugmentCasterVisBattery(), CapabilityAugment.AUGMENT);
        if (nbt != null && nbt.func_150297_b("Parent", 10)) {
            storage.deserializeNBT(nbt.func_74775_l("Parent"));
        }
        return (ICapabilityProvider)storage;
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (!world.field_72995_K && world.func_82737_E() % 10L == 0L) {
            final IAugment augment = (IAugment)stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (augment instanceof AugmentCasterVisBattery) {
                final AugmentCasterVisBattery battery = (AugmentCasterVisBattery)augment;
                if (battery.getVis() < battery.getMaxVis()) {
                    final float inAura = AuraHelper.getVis(world, entity.func_180425_c());
                    if (inAura > AuraHelper.getAuraBase(world, entity.func_180425_c()) * 0.75f) {
                        final float input = Math.min(battery.getMaxVis() - battery.getVis(), Math.min(inAura, 1.0f));
                        battery.setVis(battery.getVis() + AuraHelper.drainVis(world, entity.func_180425_c(), input, false));
                    }
                }
            }
        }
    }
    
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        final NBTTagCompound tag = new NBTTagCompound();
        if (stack.func_77942_o()) {
            final NBTTagCompound item = stack.func_77978_p().func_74737_b();
            if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT && !ThaumicAugmentation.proxy.isSingleplayer()) {
                item.func_82580_o("cap");
            }
            tag.func_74782_a("item", (NBTBase)item);
        }
        tag.func_74782_a("cap", (NBTBase)((Augment)stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null)).serializeNBT());
        return tag;
    }
    
    public void readNBTShareTag(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        if (nbt != null) {
            if (nbt.func_150297_b("cap", 10)) {
                ((Augment)stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null)).deserializeNBT(nbt.func_74775_l("cap"));
            }
            if (nbt.func_150297_b("item", 10)) {
                stack.func_77982_d(nbt.func_74775_l("item"));
            }
            else if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
                nbt.func_82580_o("cap");
                if (!nbt.func_82582_d()) {
                    stack.func_77982_d(nbt);
                }
            }
            if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT && !ThaumicAugmentation.proxy.isSingleplayer()) {
                if (!stack.func_77942_o()) {
                    stack.func_77982_d(new NBTTagCompound());
                }
                stack.func_77978_p().func_74782_a("cap", (NBTBase)nbt.func_74775_l("cap"));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        final IAugment augment = (IAugment)stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
        if (augment instanceof AugmentCasterVisBattery) {
            tooltip.add(new TextComponentString(new TextComponentTranslation("tc.charge", new Object[0]).func_150254_d() + " " + Math.round(((AugmentCasterVisBattery)augment).getVis())).func_150255_a(new Style().func_150238_a(TextFormatting.YELLOW)).func_150254_d());
        }
    }
}
