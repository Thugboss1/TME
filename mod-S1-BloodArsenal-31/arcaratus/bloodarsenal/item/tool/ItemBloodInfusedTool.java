// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.tool;

import net.minecraft.item.EnumRarity;
import arcaratus.bloodarsenal.ConfigHandler;
import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalItems;
import arcaratus.bloodarsenal.BloodArsenal;
import net.minecraft.block.Block;
import java.util.Set;
import net.minecraft.item.Item;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.ItemTool;

public abstract class ItemBloodInfusedTool extends ItemTool implements IVariantProvider
{
    protected final String tooltipBase;
    private final int enchantibility;
    private final int repairUpdate;
    private final int repairCost;
    
    public ItemBloodInfusedTool(final String type, final Item.ToolMaterial toolMaterial, final String name, final float damage, final Set<Block> effectiveBlocks, final int enchantibility, final int repairUpdate, final int repairCost) {
        super(damage, -2.8f, toolMaterial, (Set)effectiveBlocks);
        this.func_77655_b("bloodarsenal.blood_infused_" + type + "." + name);
        this.setRegistryName("blood_infused_" + type + "_" + name);
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.setHarvestLevel(name, (toolMaterial == RegistrarBloodArsenalItems.BLOOD_INFUSED_IRON) ? 3 : 1);
        this.tooltipBase = "tooltip.bloodarsenal.blood_infused" + type + "." + name + ".";
        this.enchantibility = enchantibility;
        this.repairUpdate = repairUpdate;
        this.repairCost = repairCost;
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (!world.field_72995_K && stack.func_77952_i() > 0 && world.func_72820_D() % this.repairUpdate == 0L && ItemBloodInfusedTool.field_77697_d.nextBoolean() && entity instanceof EntityPlayer) {
            int cost = this.repairCost;
            if (stack.func_77948_v()) {
                final NBTTagList enchants = stack.func_77986_q();
                if (enchants != null && enchants.func_74745_c() > 0) {
                    for (int i = 0; i <= enchants.func_74745_c(); ++i) {
                        final NBTTagCompound enchant = enchants.func_150305_b(i);
                        final short lvl = enchant.func_74765_d("lvl");
                        cost *= this.repairCost / 10 * lvl;
                    }
                }
            }
            NetworkHelper.getSoulNetwork((EntityPlayer)entity).syphonAndDamage((EntityPlayer)entity, SoulTicket.item(stack, world, entity, cost));
            stack.func_77964_b(stack.func_77952_i() - 2);
        }
    }
    
    public int func_77619_b() {
        return this.enchantibility;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (!stack.func_77942_o()) {
            return;
        }
        if (I18n.func_188566_a(this.tooltipBase + "desc")) {
            tooltip.add(TextHelper.localizeEffect(this.tooltipBase + "desc", new Object[0]));
        }
        super.func_77624_a(stack, world, (List)tooltip, flag);
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=normal");
    }
    
    public static class Wooden extends ItemBloodInfusedTool
    {
        public Wooden(final String name, final float damage, final Set<Block> effectiveBlocks) {
            super("wooden", RegistrarBloodArsenalItems.BLOOD_INFUSED_WOOD, name, damage, effectiveBlocks, 18, ConfigHandler.values.bloodInfusedWoodenToolsRepairUpdate, ConfigHandler.values.bloodInfusedWoodenToolsRepairCost);
        }
    }
    
    public static class Iron extends ItemBloodInfusedTool
    {
        public Iron(final String name, final float damage, final Set<Block> effectiveBlocks) {
            super("iron", RegistrarBloodArsenalItems.BLOOD_INFUSED_IRON, name, damage, effectiveBlocks, 18, ConfigHandler.values.bloodInfusedWoodenToolsRepairUpdate, ConfigHandler.values.bloodInfusedWoodenToolsRepairCost);
        }
        
        public EnumRarity func_77613_e(final ItemStack stack) {
            return EnumRarity.UNCOMMON;
        }
    }
}
