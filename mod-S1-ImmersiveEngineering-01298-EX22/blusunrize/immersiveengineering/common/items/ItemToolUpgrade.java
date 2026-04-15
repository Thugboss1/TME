// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import java.util.Locale;
import java.util.function.BiConsumer;
import com.google.common.collect.ImmutableSet;
import net.minecraft.nbt.NBTTagCompound;
import java.util.function.BiPredicate;
import blusunrize.immersiveengineering.api.tool.IUpgradeableTool;
import java.util.Set;
import net.minecraft.client.resources.I18n;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.tool.IUpgrade;

public class ItemToolUpgrade extends ItemIEBase implements IUpgrade
{
    public ItemToolUpgrade() {
        super("toolupgrade", 1, ToolUpgrades.parse());
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        if (stack.func_77952_i() < this.getSubNames().length) {
            final String[] splitStringOnWidth;
            final String[] flavour = splitStringOnWidth = ImmersiveEngineering.proxy.splitStringOnWidth(I18n.func_135052_a("desc.immersiveengineering.flavour.toolupgrade." + this.getSubNames()[stack.func_77952_i()], new Object[0]), 200);
            for (final String s : splitStringOnWidth) {
                list.add(s);
            }
        }
    }
    
    public int getItemStackLimit(final ItemStack stack) {
        return ToolUpgrades.get(stack.func_77960_j()).stackSize;
    }
    
    @Override
    public Set<String> getUpgradeTypes(final ItemStack upgrade) {
        return (Set<String>)ToolUpgrades.get(upgrade.func_77960_j()).toolset;
    }
    
    @Override
    public boolean canApplyUpgrades(final ItemStack target, final ItemStack upgrade) {
        final BiPredicate<ItemStack, ItemStack> check = ToolUpgrades.get(upgrade.func_77960_j()).applyCheck;
        return check == null || !(target.func_77973_b() instanceof IUpgradeableTool) || check.test(target, upgrade);
    }
    
    @Override
    public void applyUpgrades(final ItemStack target, final ItemStack upgrade, final NBTTagCompound modifications) {
        ToolUpgrades.get(upgrade.func_77960_j()).function.accept(upgrade, modifications);
    }
    
    public enum ToolUpgrades
    {
        DRILL_WATERPROOF((ImmutableSet<String>)ImmutableSet.of((Object)"DRILL"), (upgrade, modifications) -> modifications.func_74757_a("waterproof", true)), 
        DRILL_LUBE((ImmutableSet<String>)ImmutableSet.of((Object)"DRILL"), (upgrade, modifications) -> modifications.func_74757_a("oiled", true)), 
        DRILL_DAMAGE((ImmutableSet<String>)ImmutableSet.of((Object)"DRILL"), 3, (upgrade, modifications) -> {
            ItemNBTHelper.modifyFloat(modifications, "speed", upgrade.func_190916_E() * 2.0f);
            ItemNBTHelper.modifyInt(modifications, "damage", upgrade.func_190916_E());
            return;
        }), 
        DRILL_CAPACITY((ImmutableSet<String>)ImmutableSet.of((Object)"DRILL", (Object)"CHEMTHROWER"), 1, (target, upgrade) -> !((IUpgradeableTool)target.func_77973_b()).getUpgrades(target).func_74764_b("multitank"), (upgrade, modifications) -> ItemNBTHelper.modifyInt(modifications, "capacity", 2000)), 
        REVOLVER_BAYONET((ImmutableSet<String>)ImmutableSet.of((Object)"REVOLVER"), (upgrade, modifications) -> ItemNBTHelper.modifyFloat(modifications, "melee", 6.0f)), 
        REVOLVER_MAGAZINE((ImmutableSet<String>)ImmutableSet.of((Object)"REVOLVER"), 1, (target, upgrade) -> !((IUpgradeableTool)target.func_77973_b()).getUpgrades(target).func_74764_b("bullets"), (upgrade, modifications) -> ItemNBTHelper.modifyInt(modifications, "bullets", 6)), 
        REVOLVER_ELECTRO((ImmutableSet<String>)ImmutableSet.of((Object)"REVOLVER"), (upgrade, modifications) -> modifications.func_74757_a("electro", true)), 
        CHEMTHROWER_FOCUS((ImmutableSet<String>)ImmutableSet.of((Object)"CHEMTHROWER"), (upgrade, modifications) -> modifications.func_74757_a("focus", true)), 
        RAILGUN_SCOPE((ImmutableSet<String>)ImmutableSet.of((Object)"RAILGUN"), (upgrade, modifications) -> modifications.func_74757_a("scope", true)), 
        RAILGUN_CAPACITORS((ImmutableSet<String>)ImmutableSet.of((Object)"RAILGUN"), (upgrade, modifications) -> modifications.func_74776_a("speed", 1.0f)), 
        SHIELD_FLASH((ImmutableSet<String>)ImmutableSet.of((Object)"SHIELD"), (upgrade, modifications) -> modifications.func_74757_a("flash", true)), 
        SHIELD_SHOCK((ImmutableSet<String>)ImmutableSet.of((Object)"SHIELD"), (upgrade, modifications) -> modifications.func_74757_a("shock", true)), 
        SHIELD_MAGNET((ImmutableSet<String>)ImmutableSet.of((Object)"SHIELD"), (upgrade, modifications) -> modifications.func_74757_a("magnet", true)), 
        CHEMTHROWER_MULTITANK((ImmutableSet<String>)ImmutableSet.of((Object)"CHEMTHROWER"), 1, (target, upgrade) -> !((IUpgradeableTool)target.func_77973_b()).getUpgrades(target).func_74764_b("capacity"), (upgrade, modifications) -> modifications.func_74757_a("multitank", true));
        
        private ImmutableSet<String> toolset;
        private int stackSize;
        private BiPredicate<ItemStack, ItemStack> applyCheck;
        private BiConsumer<ItemStack, NBTTagCompound> function;
        
        private ToolUpgrades(final ImmutableSet<String> toolset, final BiConsumer<ItemStack, NBTTagCompound> function) {
            this(toolset, 1, function);
        }
        
        private ToolUpgrades(final ImmutableSet<String> toolset, final int stackSize, final BiConsumer<ItemStack, NBTTagCompound> function) {
            this(toolset, stackSize, null, function);
        }
        
        private ToolUpgrades(final ImmutableSet<String> toolset, final int stackSize, final BiPredicate<ItemStack, ItemStack> applyCheck, final BiConsumer<ItemStack, NBTTagCompound> function) {
            this.stackSize = 1;
            this.toolset = toolset;
            this.stackSize = stackSize;
            this.applyCheck = applyCheck;
            this.function = function;
        }
        
        static String[] parse() {
            final String[] ret = new String[values().length];
            for (int i = 0; i < ret.length; ++i) {
                ret[i] = values()[i].toString().toLowerCase(Locale.US);
            }
            return ret;
        }
        
        static ToolUpgrades get(final int meta) {
            if (meta >= 0 && meta < values().length) {
                return values()[meta];
            }
            return ToolUpgrades.DRILL_WATERPROOF;
        }
    }
}
