// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting;

import com.rwtema.extrautils2.utils.helpers.ItemStackHelper;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import com.rwtema.extrautils2.compatibility.CompatHelper112;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketSetExperience;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import java.util.List;
import javax.annotation.Nullable;

public class EnchantRecipe extends PlayerSpecificCrafting
{
    private final int enchantLevel;
    @Nullable
    private final int[] dimensions;
    private List<List<ItemStack>> inputs;
    
    public EnchantRecipe(final ResourceLocation location, final IRecipe recipe, final int enchantLevel, final List<List<ItemStack>> inputs, @Nullable final int[] dimensions) {
        super(location, recipe);
        this.enchantLevel = enchantLevel;
        this.inputs = inputs;
        this.dimensions = dimensions;
        MinecraftForge.EVENT_BUS.register((Object)new EventHandler());
    }
    
    @Override
    protected void updatePlayer(final EntityPlayerMP foundPlayer) {
        foundPlayer.field_71135_a.func_147359_a((Packet)new SPacketSetExperience(foundPlayer.field_71106_cc, foundPlayer.field_71067_cb, foundPlayer.field_71068_ca));
    }
    
    @Override
    protected boolean isValidForCrafting(final EntityPlayer foundPlayer) {
        return foundPlayer.field_71068_ca >= this.enchantLevel;
    }
    
    @Override
    public String info() {
        return Lang.translateArgs("%s XP", this.enchantLevel);
    }
    
    @Override
    protected void finishedCrafting(final EntityPlayer player, final ItemStack recipeOutput) {
        CompatHelper112.drainExperience(player, this.enchantLevel, recipeOutput);
    }
    
    @Override
    protected void addTooltip(final ItemTooltipEvent event, final ItemStack itemStack) {
        if (this.enchantLevel == 1) {
            ItemStackHelper.addInfoWidth(event.getToolTip(), itemStack, Lang.translate("Requires 1 enchantment level to craft"));
        }
        else {
            ItemStackHelper.addInfoWidth(event.getToolTip(), itemStack, Lang.translateArgs("Requires %s enchantment levels to craft", this.enchantLevel));
        }
    }
    
    @Override
    public List<List<ItemStack>> getInputList() {
        return this.inputs;
    }
    
    @Nullable
    @Override
    public int[] getDimensions() {
        return this.dimensions;
    }
}
