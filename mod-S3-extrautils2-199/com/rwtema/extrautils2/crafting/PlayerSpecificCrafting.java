// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraft.inventory.Container;
import net.minecraft.server.management.PlayerList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.backend.ISidedFunction;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import com.rwtema.extrautils2.gui.backend.WidgetCraftingMatrix;
import net.minecraft.world.World;
import com.rwtema.extrautils2.compatibility.StackHelper;
import java.util.Iterator;
import java.util.ArrayList;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import org.apache.commons.lang3.Validate;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.crafting.IRecipe;
import com.rwtema.extrautils2.api.recipes.IRecipeInfoWrapper;
import com.rwtema.extrautils2.compatibility.RecipeCompat;

public abstract class PlayerSpecificCrafting implements RecipeCompat, IRecipeInfoWrapper<IRecipe>
{
    public final IRecipe recipe;
    public final IItemMatcher matcher;
    ResourceLocation location;
    
    public PlayerSpecificCrafting(final ResourceLocation location, final IRecipe recipe) {
        this.location = location;
        this.recipe = recipe;
        Validate.notNull((Object)recipe.func_77571_b());
        this.matcher = ((recipe instanceof IItemMatcher) ? recipe : IItemMatcher.CRAFTING);
    }
    
    @Override
    public int getRecipeSize() {
        return RecipeCompat.getRecipeSize(this.recipe);
    }
    
    public ItemStack func_77571_b() {
        return this.recipe.func_77571_b();
    }
    
    @Nonnull
    @Override
    public ItemStack[] getRemainingItemsBase(@Nonnull final InventoryCrafting inv) {
        final ArrayList<ItemStack> stacks = new ArrayList<ItemStack>();
        for (final ItemStack itemStack : this.recipe.func_179532_b(inv)) {
            stacks.add(itemStack);
        }
        return stacks.toArray(new ItemStack[stacks.size()]);
    }
    
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting var1) {
        if (!this.isGoodForCrafting(var1)) {
            return StackHelper.empty();
        }
        return this.recipe.func_77572_b(var1);
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting inv, @Nonnull final World world) {
        return this.recipe.func_77569_a(inv, world);
    }
    
    public boolean isGoodForCrafting(final InventoryCrafting inv) {
        if (inv instanceof WidgetCraftingMatrix.XUInventoryCrafting) {
            final EntityPlayer player = ((WidgetCraftingMatrix.XUInventoryCrafting)inv).player;
            if (player == null) {
                return false;
            }
            if (player instanceof EntityPlayerMP) {
                this.updatePlayer((EntityPlayerMP)player);
            }
            return this.isValidForCrafting(player);
        }
        else {
            if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT) {
                return ExtraUtils2.proxy.apply((ISidedFunction<Object, Boolean>)new ClientIsGoodForCrafting(inv), null);
            }
            final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
            if (server != null) {
                final PlayerList manager = server.func_184103_al();
                if (manager != null) {
                    final Container container = inv.field_70465_c;
                    if (container == null) {
                        return false;
                    }
                    EntityPlayerMP foundPlayer = null;
                    for (final EntityPlayerMP entityPlayerMP : manager.func_181057_v()) {
                        if (entityPlayerMP.field_71070_bA == container && container.func_75145_c((EntityPlayer)entityPlayerMP) && container.func_75129_b((EntityPlayer)entityPlayerMP)) {
                            if (foundPlayer != null) {
                                return false;
                            }
                            foundPlayer = entityPlayerMP;
                        }
                    }
                    if (foundPlayer != null) {
                        this.updatePlayer(foundPlayer);
                        return this.isValidForCrafting((EntityPlayer)foundPlayer);
                    }
                }
            }
            return false;
        }
    }
    
    protected abstract void updatePlayer(final EntityPlayerMP p0);
    
    protected abstract boolean isValidForCrafting(final EntityPlayer p0);
    
    @Override
    public IRecipe getOriginalRecipe() {
        return this.recipe;
    }
    
    @Override
    public abstract String info();
    
    protected abstract void finishedCrafting(final EntityPlayer p0, final ItemStack p1);
    
    protected abstract void addTooltip(final ItemTooltipEvent p0, final ItemStack p1);
    
    public IRecipe setRegistryName(final ResourceLocation name) {
        this.location = name;
        return (IRecipe)this;
    }
    
    @Nullable
    public ResourceLocation getRegistryName() {
        return this.location;
    }
    
    public Class<IRecipe> getRegistryType() {
        return IRecipe.class;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return ((RecipeCompat)this.recipe).func_194133_a(width, height);
    }
    
    protected class EventHandler
    {
        @SideOnly(Side.CLIENT)
        @SubscribeEvent
        public void tooltip(final ItemTooltipEvent event) {
            final ItemStack itemStack = event.getItemStack();
            if (itemStack != PlayerSpecificCrafting.this.recipe.func_77571_b()) {
                return;
            }
            PlayerSpecificCrafting.this.addTooltip(event, itemStack);
        }
        
        @SubscribeEvent
        public void onCraft(final PlayerEvent.ItemCraftedEvent event) {
            final EntityPlayer player = event.player;
            if (player == null) {
                return;
            }
            final ItemStack crafting = event.crafting;
            final ItemStack recipeOutput = PlayerSpecificCrafting.this.recipe.func_77571_b();
            if (StackHelper.isNull(crafting) || !PlayerSpecificCrafting.this.matcher.itemsMatch(crafting, (ItemStack)Validate.notNull((Object)recipeOutput))) {
                return;
            }
            PlayerSpecificCrafting.this.finishedCrafting(player, recipeOutput);
        }
    }
    
    private class ClientIsGoodForCrafting implements ISidedFunction<Void, Boolean>
    {
        private final InventoryCrafting inv;
        
        public ClientIsGoodForCrafting(final InventoryCrafting inv) {
            this.inv = inv;
        }
        
        @SideOnly(Side.SERVER)
        @Override
        public Boolean applyServer(final Void input) {
            return false;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public Boolean applyClient(final Void input) {
            final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
            return player != null && PlayerSpecificCrafting.this.isValidForCrafting((EntityPlayer)player) && player.field_71070_bA == this.inv.field_70465_c;
        }
    }
}
