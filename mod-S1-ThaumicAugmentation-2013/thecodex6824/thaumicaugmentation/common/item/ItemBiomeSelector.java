// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import java.util.Iterator;
import net.minecraft.item.Item;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.biome.Biome;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.api.item.IBiomeSelector;
import thecodex6824.thaumicaugmentation.common.capability.provider.SimpleCapabilityProvider;
import thecodex6824.thaumicaugmentation.api.item.CapabilityBiomeSelector;
import thecodex6824.thaumicaugmentation.api.item.BiomeSelector;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemBiomeSelector extends ItemTABase
{
    public ItemBiomeSelector() {
        super(new String[0]);
        this.func_77627_a(true);
    }
    
    @Nullable
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        final SimpleCapabilityProvider<IBiomeSelector> provider = new SimpleCapabilityProvider<IBiomeSelector>(new BiomeSelector(), CapabilityBiomeSelector.BIOME_SELECTOR);
        if (nbt != null) {
            final NBTTagCompound data = nbt.func_74775_l("Parent");
            if (!data.func_82582_d()) {
                provider.deserializeNBT(nbt);
            }
        }
        return (ICapabilityProvider)provider;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        if (player != null && hand != null) {
            final ItemStack stack = player.func_184586_b(hand);
            final IBiomeSelector biome = (IBiomeSelector)stack.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null);
            if (biome != null) {
                if (biome.getBiomeID().equals((Object)IBiomeSelector.EMPTY)) {
                    biome.setBiomeID(world.func_180494_b(player.func_180425_c()).getRegistryName());
                    return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
                }
                if (player.func_70093_af() && !biome.getBiomeID().equals((Object)IBiomeSelector.EMPTY)) {
                    biome.setBiomeID(IBiomeSelector.EMPTY);
                    return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
                }
            }
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        final NBTTagCompound tag = new NBTTagCompound();
        if (stack.func_77942_o()) {
            tag.func_74782_a("item", (NBTBase)stack.func_77978_p().func_74737_b());
        }
        tag.func_74782_a("cap", (NBTBase)((BiomeSelector)stack.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null)).serializeNBT());
        return tag;
    }
    
    public void readNBTShareTag(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        if (nbt != null) {
            if (nbt.func_150297_b("cap", 10)) {
                ((BiomeSelector)stack.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null)).deserializeNBT(nbt.func_74775_l("cap"));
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
        super.func_77624_a(stack, world, (List)tooltip, flag);
        final IBiomeSelector selected = (IBiomeSelector)stack.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null);
        if (selected != null) {
            String biomeName = "";
            final ResourceLocation id = selected.getBiomeID();
            final Biome biome = (Biome)Biome.field_185377_q.func_82594_a((Object)id);
            if (id.equals((Object)IBiomeSelector.EMPTY)) {
                biomeName = new TextComponentTranslation("thaumicaugmentation.text.biome_empty", new Object[0]).func_150254_d();
            }
            else if (id.equals((Object)IBiomeSelector.RESET)) {
                biomeName = new TextComponentTranslation("thaumicaugmentation.text.biome_reset", new Object[0]).func_150254_d();
            }
            else if (biome != null) {
                biomeName = biome.func_185359_l();
            }
            else {
                biomeName = id.func_110623_a();
            }
            tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.selected_biome", new Object[] { biomeName }).func_150254_d());
        }
    }
    
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (tab == TAItems.BIOME_SELECTOR_CREATIVE_TAB || tab == CreativeTabs.field_78027_g) {
            final boolean capWorkaround = FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT && !ThaumicAugmentation.proxy.isSingleplayer();
            ItemStack stack = new ItemStack((Item)this);
            ((IBiomeSelector)stack.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null)).setBiomeID(IBiomeSelector.EMPTY);
            if (capWorkaround) {
                if (!stack.func_77942_o()) {
                    stack.func_77982_d(new NBTTagCompound());
                }
                stack.func_77978_p().func_74782_a("cap", (NBTBase)((BiomeSelector)stack.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null)).serializeNBT());
            }
            items.add((Object)stack);
            stack = new ItemStack((Item)this);
            ((IBiomeSelector)stack.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null)).setBiomeID(IBiomeSelector.RESET);
            if (capWorkaround) {
                if (!stack.func_77942_o()) {
                    stack.func_77982_d(new NBTTagCompound());
                }
                stack.func_77978_p().func_74782_a("cap", (NBTBase)((BiomeSelector)stack.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null)).serializeNBT());
            }
            items.add((Object)stack);
            for (final Biome b : Biome.field_185377_q) {
                stack = new ItemStack((Item)this);
                ((IBiomeSelector)stack.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null)).setBiomeID(b.getRegistryName());
                if (capWorkaround) {
                    if (!stack.func_77942_o()) {
                        stack.func_77982_d(new NBTTagCompound());
                    }
                    stack.func_77978_p().func_74782_a("cap", (NBTBase)((BiomeSelector)stack.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null)).serializeNBT());
                }
                items.add((Object)stack);
            }
        }
    }
}
