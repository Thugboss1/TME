// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items;

import net.minecraft.item.Item;
import net.minecraft.stats.StatList;
import thaumcraft.api.research.ResearchCategories;
import thaumcraft.api.research.ResearchCategory;
import net.minecraft.util.math.MathHelper;
import com.zeitheron.thaumicadditions.TAReconstructed;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.capabilities.IPlayerKnowledge;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemZeithScale extends ItemMaterial
{
    public ItemZeithScale() {
        super("zeith_scale", new String[] { "scalesDragon", "scaleDragon" });
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        tooltip.add(I18n.func_135052_a("item.curio.text", new Object[0]));
        tooltip.add(I18n.func_135052_a(this.func_77658_a() + ".tip", new Object[0]));
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer player, final EnumHand hand) {
        worldIn.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundsTC.learn, SoundCategory.NEUTRAL, 0.5f, 0.4f / (ItemZeithScale.field_77697_d.nextFloat() * 0.4f + 0.8f));
        if (!worldIn.field_72995_K) {
            final int oProg = IPlayerKnowledge.EnumKnowledgeType.OBSERVATION.getProgression();
            final int tProg = IPlayerKnowledge.EnumKnowledgeType.THEORY.getProgression();
            ThaumcraftApi.internalMethods.addKnowledge(player, IPlayerKnowledge.EnumKnowledgeType.OBSERVATION, TAReconstructed.RES_CAT, MathHelper.func_76136_a(player.func_70681_au(), oProg / 3, oProg / 2));
            ThaumcraftApi.internalMethods.addKnowledge(player, IPlayerKnowledge.EnumKnowledgeType.THEORY, TAReconstructed.RES_CAT, MathHelper.func_76136_a(player.func_70681_au(), tProg / 5, tProg / 4));
            final ResearchCategory[] rc = (ResearchCategory[])ResearchCategories.researchCategories.values().toArray(new ResearchCategory[0]);
            ThaumcraftApi.internalMethods.addKnowledge(player, IPlayerKnowledge.EnumKnowledgeType.OBSERVATION, rc[player.func_70681_au().nextInt(rc.length)], MathHelper.func_76136_a(player.func_70681_au(), oProg / 5, oProg / 4));
            ThaumcraftApi.internalMethods.addKnowledge(player, IPlayerKnowledge.EnumKnowledgeType.THEORY, rc[player.func_70681_au().nextInt(rc.length)], MathHelper.func_76136_a(player.func_70681_au(), tProg / 10, tProg / 8));
            if (!player.field_71075_bZ.field_75098_d && !player.func_146103_bH().getName().equalsIgnoreCase("zeitheron")) {
                player.func_184586_b(hand).func_190918_g(1);
            }
        }
        player.func_71029_a(StatList.func_188057_b((Item)this));
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, player, hand);
    }
}
