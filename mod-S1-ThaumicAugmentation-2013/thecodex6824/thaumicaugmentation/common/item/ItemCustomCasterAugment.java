// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextComponentTranslation;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.ICustomCasterAugment;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.CasterAugmentBuilder;
import net.minecraft.util.ResourceLocation;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;
import thecodex6824.thaumicaugmentation.common.capability.provider.SimpleCapabilityProvider;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import thecodex6824.thaumicaugmentation.common.capability.AugmentCasterCustom;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemCustomCasterAugment extends ItemTABase
{
    public ItemCustomCasterAugment() {
        super(new String[0]);
        this.func_77625_d(1);
        this.func_77627_a(true);
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        final AugmentCasterCustom augment = new AugmentCasterCustom();
        final SimpleCapabilityProvider<IAugment> provider = new SimpleCapabilityProvider<IAugment>(augment, CapabilityAugment.AUGMENT);
        if (nbt != null) {
            final NBTTagCompound data = nbt.func_74775_l("Parent");
            if (data.func_82582_d() || !data.func_150297_b("strength", 10) || !data.func_150297_b("effect", 10)) {
                if (data.func_82582_d() || !data.func_150297_b("strength", 10)) {
                    augment.setStrengthProvider(CasterAugmentBuilder.createStackForStrengthProvider(new ResourceLocation("thaumicaugmentation", "strength_elemental")));
                    if (stack.func_77942_o()) {
                        augment.getStrengthProvider().func_77978_p().func_74778_a("aspect", stack.func_77978_p().func_74779_i("aspect"));
                    }
                }
                if (data.func_82582_d() || !data.func_150297_b("effect", 10)) {
                    augment.setEffectProvider(CasterAugmentBuilder.createStackForEffectProvider(new ResourceLocation("thaumicaugmentation", "effect_power")));
                }
            }
            if (!data.func_82582_d()) {
                provider.deserializeNBT(nbt);
            }
        }
        return (ICapabilityProvider)provider;
    }
    
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        final NBTTagCompound tag = new NBTTagCompound();
        if (stack.func_77942_o()) {
            tag.func_74782_a("item", (NBTBase)stack.func_77978_p());
        }
        tag.func_74782_a("cap", (NBTBase)((AugmentCasterCustom)stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null)).serializeNBT());
        return tag;
    }
    
    public void readNBTShareTag(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        if (nbt != null) {
            if (nbt.func_150297_b("cap", 10)) {
                ((AugmentCasterCustom)stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null)).deserializeNBT(nbt.func_74775_l("cap"));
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
    
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null) instanceof ICustomCasterAugment) {
            final ICustomCasterAugment aug = (ICustomCasterAugment)stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug.getStrengthProvider().func_190926_b() && aug.getEffectProvider().func_190926_b()) {
                tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.strength_provider_any", new Object[0]).func_150254_d());
                tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.effect_provider_any", new Object[0]).func_150254_d());
            }
            else {
                tooltip.add(new TextComponentTranslation(aug.getStrengthProvider().func_77977_a(), new Object[0]).func_150254_d());
                CasterAugmentBuilder.getStrengthProvider(ItemCustomCasterStrengthProvider.getProviderID(aug.getStrengthProvider())).appendAdditionalTooltip(aug.getStrengthProvider(), tooltip);
                tooltip.add(new TextComponentTranslation(aug.getEffectProvider().func_77977_a(), new Object[0]).func_150254_d());
                CasterAugmentBuilder.getEffectProvider(ItemCustomCasterEffectProvider.getProviderID(aug.getEffectProvider())).appendAdditionalTooltip(aug.getEffectProvider(), tooltip);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("ta_special:custom_caster_augment", "inventory"));
    }
}
