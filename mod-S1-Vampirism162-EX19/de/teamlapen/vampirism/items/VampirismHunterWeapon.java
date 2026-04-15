// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.util.text.TextFormatting;
import de.teamlapen.vampirism.api.entity.factions.IFactionPlayerHandler;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import de.teamlapen.vampirism.api.items.IVampireFinisher;
import de.teamlapen.vampirism.api.items.IFactionSlayerItem;
import de.teamlapen.vampirism.api.items.IFactionLevelItem;

public abstract class VampirismHunterWeapon extends VampirismItemWeapon implements IFactionLevelItem, IFactionSlayerItem, IVampireFinisher
{
    public VampirismHunterWeapon(final String regName, final Item.ToolMaterial material) {
        super(regName, material);
    }
    
    public VampirismHunterWeapon(final String regName, final Item.ToolMaterial material, final float attackSpeedMod) {
        super(regName, material, attackSpeedMod);
    }
    
    public VampirismHunterWeapon(final String regName, final Item.ToolMaterial material, final float attackSpeedMod, final float attackDamage) {
        super(regName, material, attackSpeedMod, attackDamage);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (this.getUsingFaction(stack) != null || this.getMinLevel(stack) > 0 || this.getRequiredSkill(stack) != null) {
            final TextFormatting color = (Minecraft.func_71410_x().field_71439_g != null && Helper.canUseFactionItem(stack, this, FactionPlayerHandler.get((EntityPlayer)Minecraft.func_71410_x().field_71439_g))) ? TextFormatting.BLUE : TextFormatting.DARK_RED;
            tooltip.add(color + UtilLib.translateFormatted((this.getUsingFaction(stack) == null) ? "text.vampirism.all" : this.getUsingFaction(stack).getUnlocalizedNamePlural(), new Object[0]) + ": " + this.getMinLevel(stack) + "+");
            final ISkill reqSkill = this.getRequiredSkill(stack);
            if (reqSkill != null) {
                tooltip.add(color + UtilLib.translateFormatted("text.vampirism.required_skill", UtilLib.translate(reqSkill.getUnlocalizedName())));
            }
        }
    }
    
    @Nullable
    @Override
    public ISkill getRequiredSkill(@Nonnull final ItemStack stack) {
        return null;
    }
    
    @Override
    public IFaction getSlayedFaction() {
        return VReference.VAMPIRE_FACTION;
    }
    
    @Override
    public IPlayableFaction getUsingFaction(@Nonnull final ItemStack stack) {
        return VReference.HUNTER_FACTION;
    }
    
    public static class SimpleHunterSword extends VampirismHunterWeapon
    {
        private final int minLevel;
        private final float damageMult;
        
        public SimpleHunterSword(final String regName, final Item.ToolMaterial material, final int minLevel, final float damageMult) {
            super(regName, material);
            this.minLevel = minLevel;
            this.damageMult = damageMult;
        }
        
        @Override
        public float getDamageMultiplierForFaction(@Nonnull final ItemStack stack) {
            return this.damageMult;
        }
        
        public float func_150893_a(final ItemStack stack, final IBlockState state) {
            final Block block = state.func_177230_c();
            if (block == Blocks.field_150321_G) {
                return 15.0f;
            }
            final Material material = state.func_185904_a();
            return (material != Material.field_151585_k && material != Material.field_151582_l && material != Material.field_151589_v && material != Material.field_151584_j && material != Material.field_151572_C) ? 1.0f : 1.5f;
        }
        
        @Override
        public int getMinLevel(@Nonnull final ItemStack stack) {
            return this.minLevel;
        }
    }
}
