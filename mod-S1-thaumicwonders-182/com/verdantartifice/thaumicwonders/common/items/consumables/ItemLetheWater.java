// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.consumables;

import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import thaumcraft.api.research.ResearchCategories;
import thaumcraft.common.lib.utils.RandomItemChooser;
import java.util.ArrayList;
import thaumcraft.api.research.ResearchCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import thaumcraft.api.capabilities.IPlayerKnowledge;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketLocalizedMessage;
import com.verdantartifice.thaumicwonders.common.network.PacketHandler;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.EnumAction;
import javax.annotation.Nonnull;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import com.verdantartifice.thaumicwonders.common.items.base.ItemTW;

public class ItemLetheWater extends ItemTW
{
    public ItemLetheWater() {
        super("lethe_water");
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return true;
    }
    
    @Nonnull
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.DRINK;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 32;
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        playerIn.func_184598_c(handIn);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)playerIn.func_184586_b(handIn));
    }
    
    @Nonnull
    public ItemStack func_77654_b(final ItemStack stack, final World worldIn, final EntityLivingBase entityLiving) {
        if (!worldIn.field_72995_K && entityLiving instanceof EntityPlayerMP) {
            final EntityPlayerMP player = (EntityPlayerMP)entityLiving;
            final IPlayerKnowledge knowledge = ThaumcraftCapabilities.getKnowledge((EntityPlayer)player);
            final ResearchCategory category = this.selectCategory((EntityPlayer)player, knowledge);
            if (category == null) {
                PacketHandler.INSTANCE.sendTo((IMessage)new PacketLocalizedMessage("event.lethe_water.not_found"), player);
            }
            else {
                final boolean success = knowledge.addKnowledge(IPlayerKnowledge.EnumKnowledgeType.THEORY, category, -IPlayerKnowledge.EnumKnowledgeType.THEORY.getProgression());
                if (success) {
                    player.func_71023_q(25);
                    PacketHandler.INSTANCE.sendTo((IMessage)new PacketLocalizedMessage("event.lethe_water.forgot"), player);
                }
            }
            if (worldIn.field_73012_v.nextBoolean()) {
                worldIn.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187739_dZ, SoundCategory.PLAYERS, 1.0f, 1.0f);
            }
            player.func_184811_cZ().func_185145_a((Item)this, 20);
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_190918_g(1);
                final ItemStack bottle = new ItemStack(Items.field_151069_bo);
                if (!player.field_71071_by.func_70441_a(bottle)) {
                    worldIn.func_72838_d((Entity)new EntityItem(worldIn, player.field_70165_t, player.field_70163_u, player.field_70161_v, bottle));
                }
            }
        }
        return stack;
    }
    
    @Nullable
    protected ResearchCategory selectCategory(final EntityPlayer player, final IPlayerKnowledge knowledge) {
        final List<RandomItemChooser.Item> selectionList = new ArrayList<RandomItemChooser.Item>();
        for (final ResearchCategory category : ResearchCategories.researchCategories.values()) {
            final int count = knowledge.getKnowledge(IPlayerKnowledge.EnumKnowledgeType.THEORY, category);
            if (count > 0) {
                selectionList.add((RandomItemChooser.Item)new CategoryEntry(category, count));
            }
        }
        if (selectionList.size() <= 0) {
            return null;
        }
        final RandomItemChooser ric = new RandomItemChooser();
        final CategoryEntry selected = (CategoryEntry)ric.chooseOnWeight((List)selectionList);
        if (selected == null) {
            return null;
        }
        return selected.category;
    }
    
    protected static class CategoryEntry implements RandomItemChooser.Item
    {
        public ResearchCategory category;
        public int weight;
        
        protected CategoryEntry(final ResearchCategory category, final int weight) {
            this.category = category;
            this.weight = weight;
        }
        
        public double getWeight() {
            return this.weight;
        }
    }
}
