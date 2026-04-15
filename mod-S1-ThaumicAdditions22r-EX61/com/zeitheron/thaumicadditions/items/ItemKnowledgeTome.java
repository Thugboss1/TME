// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items;

import thaumcraft.api.research.ResearchEntry;
import thaumcraft.api.capabilities.IPlayerKnowledge;
import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.util.math.Vec3d;
import com.zeitheron.thaumicadditions.config.ConfigsTAR;
import com.zeitheron.hammercore.utils.SoundUtil;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.player.EntityPlayerMP;
import thaumcraft.common.lib.CommandThaumcraft;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.Date;
import java.time.Instant;
import net.minecraft.nbt.NBTBase;
import thaumcraft.api.research.ResearchCategories;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagList;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.text.SimpleDateFormat;
import net.minecraft.item.Item;

public class ItemKnowledgeTome extends Item
{
    final SimpleDateFormat sdf;
    
    public ItemKnowledgeTome() {
        this.sdf = new SimpleDateFormat("dd.MM.yy");
        this.func_77655_b("knowledge_tome");
        this.func_77625_d(1);
    }
    
    public void func_77624_a(final ItemStack held, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (held.func_77942_o() && held.func_77978_p().func_74764_b("KnowledgeOwner") && held.func_77978_p().func_74764_b("Knowledge")) {
            tooltip.add(I18n.func_135052_a(this.func_77658_a() + ".desc1", new Object[] { held.func_77978_p().func_74779_i("KnowledgeOwner"), held.func_77978_p().func_150295_c("Knowledge", 10).func_74745_c() }));
            tooltip.add(I18n.func_135052_a(this.func_77658_a() + ".desc2", new Object[] { held.func_77978_p().func_74779_i("KnowledgeTimestamp") }));
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack held = playerIn.func_184586_b(handIn);
        if (playerIn.func_70093_af() && (!held.func_77942_o() || !held.func_77978_p().func_74764_b("Knowledge") || !held.func_77978_p().func_74764_b("KnowledgeOwner"))) {
            NBTTagCompound nbt = held.func_77978_p();
            if (nbt == null) {
                nbt = new NBTTagCompound();
            }
            final IPlayerKnowledge know = ThaumcraftCapabilities.getKnowledge(playerIn);
            if (know != null) {
                final NBTTagList known = new NBTTagList();
                final List<String> research = new ArrayList<String>();
                final List<String> complete = new ArrayList<String>();
                final String k;
                know.getResearchList().stream().forEach(k -> {
                    final ResearchEntry re2 = ResearchCategories.getResearch(k);
                    final Object o;
                    if (o != null && re2.getStages() != null && know.isResearchComplete(k)) {
                        final NBTTagCompound tag2 = new NBTTagCompound();
                        tag2.func_74778_a("K", k);
                        tag2.func_74757_a("C", true);
                        known.func_74742_a((NBTBase)tag2);
                        complete.add(k);
                        research.add(k);
                    }
                    return;
                });
                nbt.func_74778_a("KnowledgeOwner", playerIn.func_146103_bH().getName());
                nbt.func_74778_a("KnowledgeTimestamp", this.sdf.format(Date.from(Instant.now())));
                nbt.func_74782_a("Knowledge", (NBTBase)known);
                if (!worldIn.field_72995_K) {
                    playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("gui.thaumadditions:knowledge_tome.store", new Object[] { String.format("%,d", research.size()), String.format("%,d", complete.size()) }));
                }
            }
            held.func_77982_d(nbt);
        }
        else if (!playerIn.func_70093_af() && held.func_77942_o() && held.func_77978_p().func_74764_b("KnowledgeOwner") && held.func_77978_p().func_74764_b("Knowledge")) {
            final IPlayerKnowledge know2 = ThaumcraftCapabilities.getKnowledge(playerIn);
            if (know2 != null) {
                final NBTTagList list = held.func_77978_p().func_150295_c("Knowledge", 10);
                for (int i = 0; i < list.func_74745_c(); ++i) {
                    final NBTTagCompound tag = list.func_150305_b(i);
                    final String k = tag.func_74779_i("K");
                    final ResearchEntry re = ResearchCategories.getResearch(k);
                    if (tag.func_74767_n("C") && re != null && re.getStages() != null) {
                        CommandThaumcraft.giveRecursiveResearch(playerIn, k);
                    }
                }
                if (playerIn instanceof EntityPlayerMP) {
                    know2.sync((EntityPlayerMP)playerIn);
                }
                if (!worldIn.field_72995_K) {
                    playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("gui.thaumadditions:knowledge_tome.restore", new Object[] { held.func_77978_p().func_74779_i("KnowledgeOwner"), held.func_77978_p().func_74779_i("KnowledgeTimestamp") }));
                    SoundUtil.playSoundEffect(worldIn, "thaumcraft:write", playerIn.func_180425_c(), 1.0f, 1.0f, SoundCategory.PLAYERS);
                    SoundUtil.playSoundEffect(worldIn, "thaumcraft:learn", playerIn.func_180425_c(), 1.0f, 1.0f, SoundCategory.PLAYERS);
                }
                else if (!ConfigsTAR.reusable) {
                    final Vec3d look = Vec3d.func_189986_a(0.0f, playerIn.field_70759_as + 20.0f);
                    final double x = playerIn.field_70165_t + look.field_72450_a * 0.8;
                    final double y = playerIn.field_70163_u + playerIn.func_70047_e() * 0.6;
                    final double z = playerIn.field_70161_v + look.field_72449_c * 0.8;
                    FXDispatcher.INSTANCE.burst(x, y, z, 8.0f);
                    SoundUtil.playSoundEffect(worldIn, "thaumcraft:wandfail", playerIn.func_180425_c(), 0.5f, 1.0f, SoundCategory.PLAYERS);
                }
                if (!ConfigsTAR.reusable) {
                    held.func_190918_g(1);
                }
            }
        }
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, handIn);
    }
}
