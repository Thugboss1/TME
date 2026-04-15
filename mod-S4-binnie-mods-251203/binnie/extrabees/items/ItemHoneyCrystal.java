// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.items;

import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import binnie.core.util.I18N;
import ic2.api.item.ElectricItem;
import binnie.core.Mods;
import net.minecraft.item.ItemStack;
import forestry.api.core.Tabs;
import net.minecraftforge.fml.common.Optional;
import ic2.api.item.IItemHudInfo;
import ic2.api.item.IElectricItem;
import net.minecraft.item.Item;

@Optional.InterfaceList({ @Optional.Interface(modid = "ic2", iface = "ic2.api.item.IElectricItem"), @Optional.Interface(modid = "ic2", iface = "ic2.api.item.IItemHudInfo") })
public class ItemHoneyCrystal extends Item implements IElectricItem, IItemHudInfo, IItemModelProvider
{
    private static final int MAX_CHARGE = 8000;
    private static final int TRANSFER_LIMIT = 500;
    private static final int TIER = 1;
    
    public ItemHoneyCrystal() {
        this.func_77656_e(27);
        this.func_77625_d(16);
        this.func_77637_a(Tabs.tabApiculture);
        this.func_77655_b("honey_crystal");
        this.setRegistryName("honey_crystal");
    }
    
    public String func_77653_i(final ItemStack stack) {
        if (Mods.IC2.active()) {
            final double charge = ElectricItem.manager.getCharge(stack);
            if (charge <= 0.0) {
                return I18N.localise("extrabees.item.honeycrystal.empty");
            }
        }
        return I18N.localise("extrabees.item.honeycrystal");
    }
    
    @Optional.Method(modid = "ic2")
    public boolean showDurabilityBar(final ItemStack stack) {
        final double charge = ElectricItem.manager.getCharge(stack);
        final double maxCharge = ElectricItem.manager.getMaxCharge(stack);
        return charge != maxCharge;
    }
    
    @Optional.Method(modid = "ic2")
    public double getDurabilityForDisplay(final ItemStack stack) {
        final double charge = ElectricItem.manager.getCharge(stack);
        final double maxCharge = ElectricItem.manager.getMaxCharge(stack);
        return 1.0 - charge / maxCharge;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item) {
        ModelLoader.registerItemVariants(item, new ResourceLocation[] { (ResourceLocation)new ModelResourceLocation("extrabees:honey_crystal_full", "inventory"), (ResourceLocation)new ModelResourceLocation("extrabees:honey_crystal_empty", "inventory"), (ResourceLocation)new ModelResourceLocation("extrabees:honey_crystal", "inventory") });
        ModelLoader.setCustomMeshDefinition(item, (ItemMeshDefinition)new HoneyCrystalMeshDefinition());
    }
    
    @Optional.Method(modid = "ic2")
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!world.field_72995_K && stack.func_190916_E() == 1) {
            if (ElectricItem.manager.getCharge(stack) > 0.0) {
                boolean transferred = false;
                for (int i = 0; i < 9; ++i) {
                    final ItemStack target = (ItemStack)player.field_71071_by.field_70462_a.get(i);
                    if (target != null && target != stack && ElectricItem.manager.discharge(target, Double.POSITIVE_INFINITY, Integer.MAX_VALUE, true, true, true) <= 0.0) {
                        double transfer = ElectricItem.manager.discharge(stack, 1000.0, Integer.MAX_VALUE, true, true, true);
                        if (transfer > 0.0) {
                            transfer = ElectricItem.manager.charge(target, transfer, 1, true, false);
                            if (transfer > 0.0) {
                                ElectricItem.manager.discharge(stack, transfer, Integer.MAX_VALUE, true, true, false);
                                transferred = true;
                            }
                        }
                    }
                }
                if (transferred && !world.field_72995_K) {
                    player.field_71070_bA.func_75142_b();
                }
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    @Optional.Method(modid = "ic2")
    public boolean canProvideEnergy(final ItemStack stack) {
        return true;
    }
    
    @Optional.Method(modid = "ic2")
    public double getMaxCharge(final ItemStack stack) {
        return 8000.0;
    }
    
    @Optional.Method(modid = "ic2")
    public int getTier(final ItemStack stack) {
        return 1;
    }
    
    @Optional.Method(modid = "ic2")
    public double getTransferLimit(final ItemStack stack) {
        return 500.0;
    }
    
    @Optional.Method(modid = "ic2")
    public List<String> getHudInfo(final ItemStack stack, final boolean advanced) {
        final List<String> info = new LinkedList<String>();
        info.add(ElectricItem.manager.getToolTip(stack));
        return info;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (Mods.IC2.active() && this.func_194125_a(tab)) {
            items.add((Object)this.getCharged(0.0));
            items.add((Object)this.getCharged(8000.0));
        }
    }
    
    @Optional.Method(modid = "ic2")
    public ItemStack getCharged(final double charge) {
        final ItemStack ret = new ItemStack((Item)this);
        ElectricItem.manager.charge(ret, charge, 1, true, false);
        return ret;
    }
    
    private static class HoneyCrystalMeshDefinition implements ItemMeshDefinition
    {
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            final int damage = stack.func_77952_i();
            String name = "honey_crystal";
            if (damage == 0) {
                name = "honey_crystal_full";
            }
            else if (damage == 26) {
                name = "honey_crystal_empty";
            }
            return new ModelResourceLocation("extrabees:" + name, "inventory");
        }
    }
}
