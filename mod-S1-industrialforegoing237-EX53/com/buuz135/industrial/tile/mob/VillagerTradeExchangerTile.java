// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.mob;

import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import net.ndrei.teslacorelib.netsync.SimpleNBTMessage;
import net.ndrei.teslacorelib.TeslaCoreLib;
import com.buuz135.industrial.proxy.client.infopiece.ArrowInfoPiece;
import net.ndrei.teslacorelib.gui.BasicRenderedGuiPiece;
import net.minecraft.util.ResourceLocation;
import com.buuz135.industrial.proxy.client.infopiece.VillagerTradeExchangerInfoPiece;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import java.util.List;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.minecraftforge.items.ItemHandlerHelper;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.entity.passive.EntityVillager;
import com.buuz135.industrial.proxy.ItemRegistry;
import com.buuz135.industrial.item.MobImprisonmentToolItem;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.village.MerchantRecipe;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.village.MerchantRecipeList;
import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.tile.CustomElectricMachine;

public class VillagerTradeExchangerTile extends CustomElectricMachine
{
    private static final String NBT_CURRENT = "Current";
    private ItemStackHandler villager;
    private MerchantRecipeList merchantRecipes;
    private int current;
    private IItemHandlerModifiable input;
    private IItemHandlerModifiable output;
    
    public VillagerTradeExchangerTile() {
        super(WorkingAreaElectricMachine.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.addInventoryToStorage(this.villager = new ItemStackHandler(1) {
            protected void onContentsChanged(final int slot) {
                super.onContentsChanged(slot);
                if (!VillagerTradeExchangerTile.this.villager.getStackInSlot(0).func_190926_b() && VillagerTradeExchangerTile.this.villager.getStackInSlot(0).func_77978_p().func_74764_b("Offers")) {
                    VillagerTradeExchangerTile.this.merchantRecipes = new MerchantRecipeList(VillagerTradeExchangerTile.this.villager.getStackInSlot(0).func_77978_p().func_74775_l("Offers"));
                    VillagerTradeExchangerTile.this.merchantRecipes.removeIf(MerchantRecipe::func_77398_c);
                }
                else {
                    VillagerTradeExchangerTile.this.merchantRecipes = null;
                    VillagerTradeExchangerTile.this.current = 0;
                }
            }
            
            public void deserializeNBT(final NBTTagCompound nbt) {
                super.deserializeNBT(nbt);
                this.onContentsChanged(0);
            }
        }, "villager");
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.villager, EnumDyeColor.BROWN, "Villager Mob Imprisonment Tool", 145, 61, 1, 1) {
            public boolean canInsertItem(final int slot, @NotNull final ItemStack stack) {
                return stack.func_77973_b() instanceof MobImprisonmentToolItem && ItemRegistry.mobImprisonmentToolItem.containsEntity(stack) && ItemRegistry.mobImprisonmentToolItem.getEntityFromStack(stack, VillagerTradeExchangerTile.this.field_145850_b, false) instanceof EntityVillager;
            }
            
            public boolean canExtractItem(final int slot) {
                return super.canExtractItem(slot);
            }
        });
        this.input = this.addSimpleInventory(1, "input", EnumDyeColor.BLUE, "Trade input", new BoundingRectangle(52, 61, 18, 18), (stack, integer) -> true, (stack, integer) -> false, false, (Integer)null);
        this.output = this.addSimpleInventory(1, "output", EnumDyeColor.ORANGE, "Trade output", new BoundingRectangle(112, 61, 18, 18), (stack, integer) -> false, (stack, integer) -> true, false, (Integer)null);
    }
    
    protected float performWork() {
        if (this.merchantRecipes != null && this.merchantRecipes.size() > this.current) {
            final MerchantRecipe recipe = (MerchantRecipe)this.merchantRecipes.get(this.current);
            if (ItemHandlerHelper.insertItem((IItemHandler)this.output, recipe.func_77397_d().func_77946_l(), true).func_190926_b() && recipe.func_77394_a().func_77969_a(this.input.getStackInSlot(0)) && this.input.getStackInSlot(0).func_190916_E() >= recipe.func_77394_a().func_190916_E()) {
                this.input.getStackInSlot(0).func_190918_g(recipe.func_77394_a().func_190916_E());
                ItemHandlerHelper.insertItem((IItemHandler)this.output, recipe.func_77397_d().func_77946_l(), false);
                return 1.0f;
            }
        }
        return 0.0f;
    }
    
    @NotNull
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        final NBTTagCompound compound2 = super.func_189515_b(compound);
        compound2.func_74768_a("Current", this.current);
        return compound2;
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.current = compound.func_74762_e("Current");
    }
    
    @NotNull
    @Override
    public List<IGuiContainerPiece> getGuiContainerPieces(final BasicTeslaGuiContainer<?> container) {
        final List<IGuiContainerPiece> pieces = super.getGuiContainerPieces(container);
        pieces.add((IGuiContainerPiece)new VillagerTradeExchangerInfoPiece(this));
        pieces.add((IGuiContainerPiece)new BasicRenderedGuiPiece(76, 61, 25, 18, new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 24, 5));
        pieces.add((IGuiContainerPiece)new ArrowInfoPiece(138, 28, 17, 56, "text.industrialforegoing.button.decrease_trade") {
            protected void clicked() {
                if (TeslaCoreLib.INSTANCE.isClientSide()) {
                    VillagerTradeExchangerTile.this.sendToServer(VillagerTradeExchangerTile.this.setupSpecialNBTMessage("TRADE_PREV"));
                }
            }
        });
        pieces.add((IGuiContainerPiece)new ArrowInfoPiece(156, 28, 33, 56, "text.industrialforegoing.button.increase_trade") {
            protected void clicked() {
                if (TeslaCoreLib.INSTANCE.isClientSide()) {
                    VillagerTradeExchangerTile.this.sendToServer(VillagerTradeExchangerTile.this.setupSpecialNBTMessage("TRADE_NEXT"));
                }
            }
        });
        return pieces;
    }
    
    @Nullable
    protected SimpleNBTMessage processClientMessage(final String messageType, final NBTTagCompound compound) {
        super.processClientMessage(messageType, compound);
        if (messageType.equals("TRADE_NEXT")) {
            this.nextTrade();
        }
        if (messageType.equals("TRADE_PREV")) {
            this.prevTrade();
        }
        return null;
    }
    
    public void nextTrade() {
        if (this.merchantRecipes == null || this.merchantRecipes.size() == 0) {
            return;
        }
        this.current = (this.current + 1) % this.merchantRecipes.size();
        this.forceSync();
    }
    
    public void prevTrade() {
        if (this.merchantRecipes == null || this.merchantRecipes.size() == 0) {
            return;
        }
        --this.current;
        if (this.current < 0) {
            this.current = this.merchantRecipes.size() - 1;
        }
        this.forceSync();
    }
    
    public MerchantRecipeList getMerchantRecipes() {
        return this.merchantRecipes;
    }
    
    public int getCurrent() {
        return this.current;
    }
}
